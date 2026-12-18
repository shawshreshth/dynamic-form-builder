package com.vahn360.dynamicformbuilder.service;

import com.vahn360.dynamicformbuilder.dto.NestedFormRequest;
import com.vahn360.dynamicformbuilder.entity.*;
import com.vahn360.dynamicformbuilder.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;

@Service
public class NestedFormService {

    private final FormService formService;
    private final FormSectionService sectionService;
    private final FormFieldService fieldService;
    private final FieldOptionService optionService;
    private final FormSnapshotService snapshotService;

    public NestedFormService(
            FormService formService,
            FormSectionService sectionService,
            FormFieldService fieldService,
            FieldOptionService optionService,
            FormSnapshotService snapshotService) {

        this.formService = formService;
        this.sectionService = sectionService;
        this.fieldService = fieldService;
        this.optionService = optionService;
        this.snapshotService = snapshotService;
    }

    @Transactional
    public Map<String, Object> createNestedForm(
            NestedFormRequest request) {

        Form form = new Form();
        form.setTitle(request.title);
        form.setDescription(request.description);

        form = formService.createForm(form);

        if (request.sections != null) {
            for (var sectionRequest : request.sections) {

                FormSection section = new FormSection();
                section.setTitle(sectionRequest.title);
                section.setDisplayOrder(sectionRequest.displayOrder);

                section = sectionService.createSection(
                        form.getId(), section);

                if (sectionRequest.questions == null) {
                    continue;
                }

                for (var question : sectionRequest.questions) {

                    FormField field = new FormField();

                    field.setLabel(question.getLabel());
                    field.setType(question.getType());
                    field.setAccessKey(question.getAccessKey());
                    field.setRequired(question.isRequired());
                    field.setEditable(question.isEditable());
                    field.setActive(question.isActive());
                    field.setUnit(question.getUnit());
                    field.setAutoCalculate(question.isAutoCalculate());
                    field.setCalculationFormula(
                            question.getCalculationFormula());

                    field = fieldService.addFieldToSection(
                            section.getId(), field);

                    if (question.options != null) {
                        for (FieldOption option : question.options) {
                            optionService.createOption(
                                    field.getId(), option);
                        }
                    }
                }
            }
        }

        return snapshotService.createSnapshot(form);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getActiveForm() {

        List<Form> forms = formService.getAllForms();

        if (forms.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No active form found");
        }

        return snapshotService.createSnapshot(forms.get(0));
    }
}
