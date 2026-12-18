package com.vahn360.dynamicformbuilder.dto;

import com.vahn360.dynamicformbuilder.entity.*;
import java.util.List;

public class NestedFormRequest {

    public String title;
    public String description;
    public List<SectionRequest> sections;

    public static class SectionRequest {
        public String title;
        public Integer displayOrder;
        public List<QuestionRequest> questions;
    }

    public static class QuestionRequest extends FormField {
        public List<FieldOption> options;
    }
}
