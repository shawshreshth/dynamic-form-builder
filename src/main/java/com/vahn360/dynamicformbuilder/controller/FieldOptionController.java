package com.vahn360.dynamicformbuilder.controller;

import com.vahn360.dynamicformbuilder.entity.FieldOption;
import com.vahn360.dynamicformbuilder.service.FieldOptionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/options")
public class FieldOptionController {

    private final FieldOptionService optionService;

    public FieldOptionController(FieldOptionService optionService) {
        this.optionService = optionService;
    }

    @PostMapping("/field/{fieldId}")
    public FieldOption createOption(@PathVariable Long fieldId,
                                    @RequestBody FieldOption option) {
        return optionService.createOption(fieldId, option);
    }

    @GetMapping("/field/{fieldId}")
    public List<FieldOption> getOptions(@PathVariable Long fieldId) {
        return optionService.getOptions(fieldId);
    }

    @GetMapping("/{id}")
    public FieldOption getOptionById(@PathVariable Long id) {
        return optionService.getOptionById(id);
    }

    @PutMapping("/{id}")
    public FieldOption updateOption(@PathVariable Long id,
                                    @RequestBody FieldOption option) {
        return optionService.updateOption(id, option);
    }

    @DeleteMapping("/{id}")
    public void deleteOption(@PathVariable Long id) {
        optionService.deleteOption(id);
    }
}
