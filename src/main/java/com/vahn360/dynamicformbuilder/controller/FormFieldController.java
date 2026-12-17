package com.vahn360.dynamicformbuilder.controller;

import com.vahn360.dynamicformbuilder.entity.FormField;
import com.vahn360.dynamicformbuilder.service.FormFieldService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/fields")
public class FormFieldController {

    private final FormFieldService fieldService;

    public FormFieldController(FormFieldService fieldService) {
        this.fieldService = fieldService;
    }

    @PostMapping("/form/{formId}")
    public FormField addField(@PathVariable Long formId,
                              @RequestBody FormField field) {
        return fieldService.addField(formId, field);
    }

    @GetMapping
    public List<FormField> getAllFields() {
        return fieldService.getAllFields();
    }

    @GetMapping("/{id}")
    public FormField getFieldById(@PathVariable Long id) {
        return fieldService.getFieldById(id);
    }

    @PutMapping("/{id}")
    public FormField updateField(@PathVariable Long id,
                                 @RequestBody FormField field) {
        return fieldService.updateField(id, field);
    }

    @DeleteMapping("/{id}")
    public void deleteField(@PathVariable Long id) {
        fieldService.deleteField(id);
    }

    @GetMapping("/form/{formId}")
    public List<FormField> getFieldsByFormId(@PathVariable Long formId) {
        return fieldService.getFieldsByFormId(formId);
    }

    @PostMapping("/section/{sectionId}")
    public FormField addFieldToSection(@PathVariable Long sectionId,
                                       @RequestBody FormField field) {
        return fieldService.addFieldToSection(sectionId, field);
    }

    @GetMapping("/section/{sectionId}")
    public List<FormField> getFieldsBySectionId(@PathVariable Long sectionId) {
        return fieldService.getFieldsBySectionId(sectionId);
    }
}
