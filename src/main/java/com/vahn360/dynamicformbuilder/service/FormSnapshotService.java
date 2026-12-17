package com.vahn360.dynamicformbuilder.service;

import com.vahn360.dynamicformbuilder.entity.Form;
import com.vahn360.dynamicformbuilder.entity.FormField;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class FormSnapshotService {

    private final FormSectionService sectionService;
    private final FormFieldService fieldService;
    private final FieldOptionService optionService;

    public FormSnapshotService(
            FormSectionService sectionService,
            FormFieldService fieldService,
            FieldOptionService optionService) {

        this.sectionService = sectionService;
        this.fieldService = fieldService;
        this.optionService = optionService;
    }

    public Map<String, Object> createSnapshot(Form form) {

        Map<String, Object> snapshot = new LinkedHashMap<>();

        snapshot.put("formId", form.getId());
        snapshot.put("title", form.getTitle());
        snapshot.put("description", form.getDescription());
        snapshot.put("sections",
                sectionService.getSections(form.getId()));

        List<Map<String, Object>> questions = new ArrayList<>();

        for (FormField field :
                fieldService.getFieldsByFormId(form.getId())) {

            if (field.getSection() != null &&
                    !field.getSection().isActive()) {
                continue;
            }

            Map<String, Object> question = new LinkedHashMap<>();

            question.put("id", field.getId());
            question.put("label", field.getLabel());
            question.put("type", field.getType());
            question.put("required", field.isRequired());
            question.put("accessKey", field.getAccessKey());
            question.put("unit", field.getUnit());
            question.put("editable", field.isEditable());
            question.put("active", field.isActive());
            question.put("autoCalculate", field.isAutoCalculate());
            question.put("calculationFormula",
                    field.getCalculationFormula());
            question.put("sectionId",
                    field.getSection() == null
                    ? null : field.getSection().getId());

            question.put("options",
                    optionService.getOptions(field.getId()));

            questions.add(question);
        }

        snapshot.put("questions", questions);

        return snapshot;
    }
}

