package com.vahn360.dynamicformbuilder.service;

import com.vahn360.dynamicformbuilder.entity.Form;
import com.vahn360.dynamicformbuilder.entity.FormField;
import com.vahn360.dynamicformbuilder.entity.FormSubmission;
import com.vahn360.dynamicformbuilder.repository.FormSubmissionRepository;
import com.vahn360.dynamicformbuilder.repository.FieldOptionRepository;
import com.vahn360.dynamicformbuilder.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;
import tools.jackson.databind.ObjectMapper;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FormSubmissionService {

    private final FormSubmissionRepository submissionRepository;
    private final FormService formService;
    private final FormFieldService fieldService;
    private final FormSnapshotService snapshotService;
    private final ObjectMapper objectMapper;
    private final CalculationService calculationService;
    private final FieldOptionRepository optionRepository;

    public FormSubmissionService(
            FormSubmissionRepository submissionRepository,
            FormService formService,
            FormFieldService fieldService,
            FormSnapshotService snapshotService,
            ObjectMapper objectMapper,
            CalculationService calculationService, FieldOptionRepository optionRepository) {

        this.submissionRepository = submissionRepository;
        this.formService = formService;
        this.fieldService = fieldService;
        this.snapshotService = snapshotService;
        this.objectMapper = objectMapper;
        this.calculationService = calculationService;
        this.optionRepository = optionRepository;
    }

    @Transactional
    public FormSubmission submitForm(Long formId,
                                     Map<Long, String> answers) {

        Form form = formService.getFormById(formId);

        if (answers == null) {
            throw new IllegalArgumentException("Answers are required");
        }

        answers = new HashMap<>(answers);

        List<FormField> fields = fieldService
                .getFieldsByFormId(formId)
                .stream()
                .filter(FormField::isActive)
                .filter(field -> field.getSection() == null ||
                        field.getSection().isActive())
                .toList();

        for (FormField field : fields) {
            if (!field.isEditable() &&
                    !field.isAutoCalculate() &&
                    answers.containsKey(field.getId())) {
                throw new IllegalArgumentException(
                        field.getLabel() + " is not editable");
            }
        }

        calculationService.applyCalculations(fields, answers);
        Set<Long> validIds = new HashSet<>();

        for (FormField field : fields) {

            if (field.getSection() != null &&
                    !field.getSection().isActive()) {
                continue;
            }

            validIds.add(field.getId());

            String answer = answers.get(field.getId());

            if ("NUMBER".equalsIgnoreCase(field.getType())
                    && answer != null && !answer.isBlank()) {
                try {
                    new java.math.BigDecimal(answer.trim());
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException(
                            field.getLabel() + " must be a valid number");
                }
            }

            if (("DROPDOWN".equalsIgnoreCase(field.getType()) || "RADIO".equalsIgnoreCase(field.getType()))
                    && answer != null && !answer.isBlank()) {

                boolean validOption = optionRepository
                        .findByField_IdAndActiveTrueOrderByDisplayOrderAsc(field.getId())
                        .stream()
                        .anyMatch(option -> answer.equals(option.getValue()));

                if (!validOption) {
                    throw new IllegalArgumentException(
                            "Invalid option value for " + field.getLabel());
                }
            }

            if ("DATE".equalsIgnoreCase(field.getType())
                    && answer != null && !answer.isBlank()) {
                try {
                    java.time.LocalDate.parse(answer.trim());
                } catch (java.time.format.DateTimeParseException ex) {
                    throw new IllegalArgumentException(
                            field.getLabel() + " must be a valid date (YYYY-MM-DD)");
                }
            }

            if ("CHECKBOX".equalsIgnoreCase(field.getType())
                    && answer != null && !answer.isBlank()) {

                Set<String> allowed = optionRepository
                        .findByField_IdAndActiveTrueOrderByDisplayOrderAsc(field.getId())
                        .stream()
                        .map(option -> option.getValue())
                        .collect(java.util.stream.Collectors.toSet());

                for (String value : answer.split(",", -1)) {
                    if (!allowed.contains(value.trim())) {
                        throw new IllegalArgumentException(
                                "Invalid checkbox value for " + field.getLabel());
                    }
                }
            }

            if (field.isRequired() &&
                    (answer == null || answer.isBlank())) {
                throw new IllegalArgumentException(
                        field.getLabel() + " is required");
            }
        }

        for (Long fieldId : answers.keySet()) {
            if (!validIds.contains(fieldId)) {
                throw new IllegalArgumentException("Invalid field ID");
            }
        }

        FormSubmission submission = new FormSubmission();

        submission.setForm(form);
        submission.setAnswers(new HashMap<>(answers));
        submission.setSubmittedAt(LocalDateTime.now());

        String snapshot = objectMapper.writeValueAsString(
                snapshotService.createSnapshot(form));

        submission.setFormSnapshot(snapshot);

        FormSubmission previous = submissionRepository
                .findFirstByForm_IdOrderByIdDesc(formId)
                .orElse(null);

        int version = 1;

        if (previous != null && previous.getFormVersion() != null) {
            version = previous.getFormVersion();

            if (!snapshot.equals(previous.getFormSnapshot())) {
                version++;
            }
        }

        submission.setFormVersion(version);

        return submissionRepository.save(submission);
    }

    public List<FormSubmission> getSubmissions(Long formId) {
        formService.getFormById(formId);
        return submissionRepository.findByForm_Id(formId);
    }

    public FormSubmission getSubmissionById(Long id) {
        return submissionRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException("Submission not found"));
    }
}
