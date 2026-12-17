package com.vahn360.dynamicformbuilder.repository;

import com.vahn360.dynamicformbuilder.entity.FieldOption;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FieldOptionRepository
        extends JpaRepository<FieldOption, Long> {

    List<FieldOption> findByField_IdAndActiveTrueOrderByDisplayOrderAsc(Long fieldId);
}
