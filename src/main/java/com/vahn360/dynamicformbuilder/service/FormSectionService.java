package com.vahn360.dynamicformbuilder.service;

import com.vahn360.dynamicformbuilder.entity.FormSection;
import com.vahn360.dynamicformbuilder.repository.FormSectionRepository;
import com.vahn360.dynamicformbuilder.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FormSectionService {

    private final FormSectionRepository sectionRepository;
    private final FormService formService;

    public FormSectionService(FormSectionRepository sectionRepository,
                              FormService formService) {
        this.sectionRepository = sectionRepository;
        this.formService = formService;
    }

    public FormSection createSection(Long formId, FormSection section) {
        validateSection(section);

        section.setId(null);
        section.setForm(formService.getFormById(formId));
        section.setActive(true);

        return sectionRepository.save(section);
    }

    public List<FormSection> getSections(Long formId) {
        formService.getFormById(formId);

        return sectionRepository
                .findByForm_IdAndActiveTrueOrderByDisplayOrderAsc(formId);
    }

    public FormSection getSectionById(Long id) {
        return sectionRepository.findById(id)
                .filter(FormSection::isActive)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Section not found"));
    }

    public FormSection updateSection(Long id, FormSection section) {
        validateSection(section);

        FormSection oldSection = getSectionById(id);

        oldSection.setTitle(section.getTitle());
        oldSection.setDisplayOrder(section.getDisplayOrder());

        return sectionRepository.save(oldSection);
    }

    public void deleteSection(Long id) {
        FormSection section = getSectionById(id);
        section.setActive(false);
        sectionRepository.save(section);
    }

    private void validateSection(FormSection section) {
        if (section.getTitle() == null || section.getTitle().isBlank()) {
            throw new IllegalArgumentException("Section title is required");
        }

        if (section.getDisplayOrder() == null || section.getDisplayOrder() < 0) {
            throw new IllegalArgumentException("Valid display order is required");
        }
    }
}
