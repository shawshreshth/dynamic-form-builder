package com.vahn360.dynamicformbuilder.repository;

import com.vahn360.dynamicformbuilder.entity.FormSection;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FormSectionRepository
        extends JpaRepository<FormSection, Long> {

    List<FormSection> findByForm_IdAndActiveTrueOrderByDisplayOrderAsc(Long formId);
}
