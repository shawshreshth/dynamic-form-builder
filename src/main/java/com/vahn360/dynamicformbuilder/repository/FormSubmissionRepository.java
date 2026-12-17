package com.vahn360.dynamicformbuilder.repository;

import com.vahn360.dynamicformbuilder.entity.FormSubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FormSubmissionRepository
        extends JpaRepository<FormSubmission, Long> {

    List<FormSubmission> findByForm_Id(Long formId);

    Optional<FormSubmission> findFirstByForm_IdOrderByIdDesc(Long formId);
}
