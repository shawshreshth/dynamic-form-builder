package com.vahn360.dynamicformbuilder.repository;

import com.vahn360.dynamicformbuilder.entity.Form;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FormRepository extends JpaRepository<Form, Long> {

    List<Form> findByActiveTrue();

    boolean existsByActiveTrue();
}
