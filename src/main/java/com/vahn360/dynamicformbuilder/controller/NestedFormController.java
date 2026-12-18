package com.vahn360.dynamicformbuilder.controller;

import com.vahn360.dynamicformbuilder.dto.NestedFormRequest;
import com.vahn360.dynamicformbuilder.service.NestedFormService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.Map;

@RestController
@RequestMapping("/api/forms")
public class NestedFormController {

    private final NestedFormService nestedFormService;

    public NestedFormController(
            NestedFormService nestedFormService) {
        this.nestedFormService = nestedFormService;
    }

    @PostMapping("/nested")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> createNestedForm(
            @RequestBody NestedFormRequest request) {

        return nestedFormService.createNestedForm(request);
    }

    @GetMapping("/active")
    public Map<String, Object> getActiveForm() {
        return nestedFormService.getActiveForm();
    }
}
