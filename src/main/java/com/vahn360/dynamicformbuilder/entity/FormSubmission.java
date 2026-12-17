package com.vahn360.dynamicformbuilder.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "form_submissions")
public class FormSubmission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "form_id", nullable = false)
    private Form form;

    private LocalDateTime submittedAt;

    @Column(columnDefinition = "TEXT")
    private String formSnapshot;

    private Integer formVersion;

    public Integer getFormVersion() {
        return formVersion;
    }

    public void setFormVersion(Integer formVersion) {
        this.formVersion = formVersion;
    }

    public String getFormSnapshot() {
        return formSnapshot;
    }

    public void setFormSnapshot(String formSnapshot) {
        this.formSnapshot = formSnapshot;
    }

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "form_answers",
            joinColumns = @JoinColumn(name = "submission_id"))
    @MapKeyColumn(name = "field_id")
    @Column(name = "answer")
    private Map<Long, String> answers = new HashMap<>();

    public Long getId() {
        return id;
    }

    public Form getForm() {
        return form;
    }

    public void setForm(Form form) {
        this.form = form;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public Map<Long, String> getAnswers() {
        return answers;
    }

    public void setAnswers(Map<Long, String> answers) {
        this.answers = answers;
    }
}


