package com.vahn360.dynamicformbuilder.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "field_options")
public class FieldOption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String labelEnglish;
    private String labelHindi;
    private String value;
    private Integer displayOrder;
    private boolean active = true;

    @ManyToOne
    @JoinColumn(name = "field_id", nullable = false)
    private FormField field;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLabelEnglish() {
        return labelEnglish;
    }

    public void setLabelEnglish(String labelEnglish) {
        this.labelEnglish = labelEnglish;
    }

    public String getLabelHindi() {
        return labelHindi;
    }

    public void setLabelHindi(String labelHindi) {
        this.labelHindi = labelHindi;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public FormField getField() {
        return field;
    }

    public void setField(FormField field) {
        this.field = field;
    }
}
