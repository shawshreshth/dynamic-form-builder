package com.vahn360.dynamicformbuilder.controller;

import com.vahn360.dynamicformbuilder.entity.FormSection;
import com.vahn360.dynamicformbuilder.service.FormSectionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sections")
public class FormSectionController {

    private final FormSectionService sectionService;

    public FormSectionController(FormSectionService sectionService) {
        this.sectionService = sectionService;
    }

    @PostMapping("/form/{formId}")
    public FormSection createSection(@PathVariable Long formId,
                                     @RequestBody FormSection section) {
        return sectionService.createSection(formId, section);
    }

    @GetMapping("/form/{formId}")
    public List<FormSection> getSections(@PathVariable Long formId) {
        return sectionService.getSections(formId);
    }

    @GetMapping("/{id}")
    public FormSection getSectionById(@PathVariable Long id) {
        return sectionService.getSectionById(id);
    }

    @PutMapping("/{id}")
    public FormSection updateSection(@PathVariable Long id,
                                     @RequestBody FormSection section) {
        return sectionService.updateSection(id, section);
    }

    @DeleteMapping("/{id}")
    public void deleteSection(@PathVariable Long id) {
        sectionService.deleteSection(id);
    }
}
