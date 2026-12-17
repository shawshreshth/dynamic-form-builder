package com.vahn360.dynamicformbuilder.controller;

import com.vahn360.dynamicformbuilder.service.CalculationService;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/calculations")
public class CalculationController {

    private final CalculationService calculationService;

    public CalculationController(
            CalculationService calculationService) {
        this.calculationService = calculationService;
    }

    @PostMapping("/percentage")
    public Map<String, BigDecimal> calculatePercentage(
            @RequestBody Map<String, BigDecimal> marks) {

        BigDecimal percentage =
                calculationService.calculatePercentage(
                        marks.get("obtainedMarks"),
                        marks.get("totalMarks"));

        return Map.of("percentage", percentage);
    }
}
