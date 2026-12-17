package com.vahn360.dynamicformbuilder.controller;

import com.vahn360.dynamicformbuilder.entity.FormSubmission;
import com.vahn360.dynamicformbuilder.service.FormSubmissionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/submissions")
public class FormSubmissionController {

    private final FormSubmissionService submissionService;

    public FormSubmissionController(
            FormSubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    @PostMapping("/form/{formId}")
    public FormSubmission submitForm(
            @PathVariable Long formId,
            @RequestBody Map<Long, String> answers) {

        return submissionService.submitForm(formId, answers);
    }

    @GetMapping("/form/{formId}")
    public List<FormSubmission> getSubmissions(
            @PathVariable Long formId) {

        return submissionService.getSubmissions(formId);
    }

    @GetMapping("/{id}")
    public FormSubmission getSubmissionById(
            @PathVariable Long id) {

        return submissionService.getSubmissionById(id);
    }
}
