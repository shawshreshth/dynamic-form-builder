package com.vahn360.dynamicformbuilder.service;

import com.vahn360.dynamicformbuilder.entity.Form;
import com.vahn360.dynamicformbuilder.entity.FormField;
import com.vahn360.dynamicformbuilder.entity.FormSection;
import com.vahn360.dynamicformbuilder.repository.FormFieldRepository;
import com.vahn360.dynamicformbuilder.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FormFieldService {

    private final FormFieldRepository fieldRepository;
    private final FormService formService;
    private final FormSectionService sectionService;

    public FormFieldService(FormFieldRepository fieldRepository,
                            FormService formService,
                            FormSectionService sectionService) {
        this.fieldRepository = fieldRepository;
        this.formService = formService;
        this.sectionService = sectionService;
    }

    private void validateAccessKey(Long formId, FormField field, Long currentId) {

        String key = field.getAccessKey();

        if (key == null || key.isBlank()) {
            throw new IllegalArgumentException(
                    "Access key is required");
        }

        key = key.trim();
        field.setAccessKey(key);

        for (FormField existing :
                fieldRepository.findByForm_Id(formId)) {

            if (existing.getId().equals(currentId)) {
                continue;
            }

            if (key.equals(existing.getAccessKey())) {
                throw new IllegalArgumentException(
                        "Access key already exists: " + key);
            }
        }
    }

    public FormField addField(Long formId, FormField field) {
        InputValidator.validateField(field);

        Form form = formService.getFormById(formId);

        field.setId(null);
        field.setForm(form);
        field.setSection(null);
        validateAccessKey(formId, field, null);

        return fieldRepository.save(field);
    }

    public FormField addFieldToSection(Long sectionId, FormField field) {
        InputValidator.validateField(field);

        FormSection section = sectionService.getSectionById(sectionId);

        field.setId(null);
        field.setSection(section);
        field.setForm(section.getForm());
        validateAccessKey(section.getForm().getId(), field, null);

        return fieldRepository.save(field);
    }

    public List<FormField> getAllFields() {
        return fieldRepository.findAll().stream().filter(this::isVisible).toList();
    }

    public FormField getFieldById(Long id) {
        return fieldRepository.findById(id).filter(this::isVisible)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Field not found"));
    }

    public List<FormField> getFieldsByFormId(Long formId) {
        formService.getFormById(formId);
        return fieldRepository.findByForm_Id(formId).stream().filter(this::isVisible).toList();
    }

    public List<FormField> getFieldsBySectionId(Long sectionId) {
        sectionService.getSectionById(sectionId);
        return fieldRepository.findBySection_Id(sectionId).stream().filter(this::isVisible).toList();
    }

    public FormField updateField(Long id, FormField field) {
        InputValidator.validateField(field);

        FormField oldField = getFieldById(id);
        validateAccessKey(oldField.getForm().getId(), field, id);

        oldField.setLabel(field.getLabel());
        oldField.setType(field.getType());
        oldField.setRequired(field.isRequired());
        oldField.setAccessKey(field.getAccessKey());
        oldField.setUnit(field.getUnit());
        oldField.setEditable(field.isEditable());
        oldField.setActive(field.isActive());
        oldField.setAutoCalculate(field.isAutoCalculate());
        oldField.setCalculationFormula(field.getCalculationFormula());

        return fieldRepository.save(oldField);
    }

    private boolean isVisible(FormField field) {
        return field.isActive()
                && field.getForm().isActive()
                && (field.getSection() == null
                || field.getSection().isActive());
    }

    public void deleteField(Long id) {
        FormField field = getFieldById(id);
        field.setActive(false);
        fieldRepository.save(field);
    }
}





