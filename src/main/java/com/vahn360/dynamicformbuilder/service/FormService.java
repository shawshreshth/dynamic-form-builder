package com.vahn360.dynamicformbuilder.service;

import com.vahn360.dynamicformbuilder.entity.Form;
import com.vahn360.dynamicformbuilder.repository.FormRepository;
import com.vahn360.dynamicformbuilder.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FormService {

    private final FormRepository formRepository;

    public FormService(FormRepository formRepository) {
        this.formRepository = formRepository;
    }

    public Form createForm(Form form) {
        InputValidator.validateForm(form);

        if (formRepository.existsByActiveTrue()) {
            throw new IllegalArgumentException(
                    "Only one active form is allowed");
        }

        form.setId(null);
        form.setActive(true);

        return formRepository.save(form);
    }

    public List<Form> getAllForms() {
        return formRepository.findByActiveTrue();
    }

    public Form getFormById(Long id) {
        return formRepository.findById(id)
                .filter(Form::isActive)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Form not found"));
    }

    public Form updateForm(Long id, Form form) {
        InputValidator.validateForm(form);

        Form oldForm = getFormById(id);

        oldForm.setTitle(form.getTitle());
        oldForm.setDescription(form.getDescription());

        return formRepository.save(oldForm);
    }

    public void deleteForm(Long id) {
        Form form = getFormById(id);
        form.setActive(false);
        formRepository.save(form);
    }
}

