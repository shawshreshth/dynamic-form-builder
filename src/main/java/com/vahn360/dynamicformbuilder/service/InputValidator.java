package com.vahn360.dynamicformbuilder.service;

import com.vahn360.dynamicformbuilder.entity.Form;
import com.vahn360.dynamicformbuilder.entity.FormField;
import java.util.Set;
import java.util.Locale;

public class InputValidator {

    private static final Set<String> ALLOWED_TYPES = Set.of(
        "TEXT", "NUMBER", "DROPDOWN",
        "RADIO", "CHECKBOX", "DATE"
    );

    public static void validateForm(Form form) {
        if (form.getTitle() == null || form.getTitle().isBlank()) {
            throw new IllegalArgumentException(
                "Form title is required");
        }
    }

    public static void validateField(FormField field) {

        if (field.getLabel() == null || field.getLabel().isBlank()) {
            throw new IllegalArgumentException(
                "Field label is required");
        }

        if (field.getType() == null || field.getType().isBlank()) {
            throw new IllegalArgumentException(
                "Field type is required");
        }

        String type = field.getType()
                .trim().toUpperCase(Locale.ROOT);

        if (!ALLOWED_TYPES.contains(type)) {
            throw new IllegalArgumentException(
                "Unsupported field type: " + type);
        }

        field.setType(type);

        String key = field.getAccessKey();

        if (key == null || key.isBlank()) {
            throw new IllegalArgumentException(
                "Access key is required");
        }

        if (!key.matches("[a-zA-Z0-9_]+")) {
            throw new IllegalArgumentException(
                "Access key must contain only letters, numbers and underscores");
        }
    }
}
