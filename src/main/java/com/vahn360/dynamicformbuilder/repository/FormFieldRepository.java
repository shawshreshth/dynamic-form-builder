package com.vahn360.dynamicformbuilder.repository;

import com.vahn360.dynamicformbuilder.entity.FormField;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FormFieldRepository extends JpaRepository<FormField, Long> {

    List<FormField> findByForm_Id(Long formId);

    List<FormField> findBySection_Id(Long sectionId);
}
