package com.vahn360.dynamicformbuilder.service;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import com.vahn360.dynamicformbuilder.entity.FormField;

@Service
public class CalculationService {

    public void applyCalculations(
            List<FormField> fields,
            Map<Long, String> answers) {

        Map<String, FormField> fieldMap = new HashMap<>();

        for (FormField field : fields) {

            if (field.getAccessKey() != null &&
                    !field.getAccessKey().isBlank()) {

                if (fieldMap.putIfAbsent(
                        field.getAccessKey(), field) != null) {
                    throw new IllegalArgumentException(
                            "Duplicate access key");
                }
            }
        }

        for (FormField field : fields) {

            if (!field.isAutoCalculate()) {
                continue;
            }

            String formula = field.getCalculationFormula();

            if (formula == null) {
                throw new IllegalArgumentException(
                        "Calculation formula is required");
            }

            String expression = formula.replaceAll("\\s+", "");

            if (!expression.equals("(obtainedMarks/totalMarks)*100")) {
                throw new IllegalArgumentException(
                        "Unsupported calculation formula");
            }

            FormField obtained = fieldMap.get("obtainedMarks");
            FormField total = fieldMap.get("totalMarks");

            if (obtained == null || total == null ||
                    obtained.isAutoCalculate() ||
                    total.isAutoCalculate()) {
                throw new IllegalArgumentException(
                        "Invalid calculation fields");
            }

            String obtainedValue = answers.get(obtained.getId());
            String totalValue = answers.get(total.getId());

            if (obtainedValue == null || totalValue == null) {
                throw new IllegalArgumentException(
                        "Calculation inputs are required");
            }

            BigDecimal result = calculatePercentage(
                    new BigDecimal(obtainedValue),
                    new BigDecimal(totalValue));

            answers.put(field.getId(), result.toPlainString());
        }
    }

    public BigDecimal calculatePercentage(
            BigDecimal obtainedMarks,
            BigDecimal totalMarks) {

        if (obtainedMarks == null || totalMarks == null) {
            throw new IllegalArgumentException("Marks are required");
        }

        if (totalMarks.signum() <= 0) {
            throw new IllegalArgumentException(
                    "Total marks must be greater than zero");
        }

        if (obtainedMarks.signum() < 0 ||
                obtainedMarks.compareTo(totalMarks) > 0) {
            throw new IllegalArgumentException("Invalid obtained marks");
        }

        return obtainedMarks
                .multiply(BigDecimal.valueOf(100))
                .divide(totalMarks, 2, RoundingMode.HALF_UP);
    }
}

