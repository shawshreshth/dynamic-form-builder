package com.vahn360.dynamicformbuilder.service;

import com.vahn360.dynamicformbuilder.entity.FieldOption;
import com.vahn360.dynamicformbuilder.repository.FieldOptionRepository;
import com.vahn360.dynamicformbuilder.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FieldOptionService {

    private final FieldOptionRepository optionRepository;
    private final FormFieldService fieldService;

    public FieldOptionService(FieldOptionRepository optionRepository,
                              FormFieldService fieldService) {
        this.optionRepository = optionRepository;
        this.fieldService = fieldService;
    }

    public FieldOption createOption(Long fieldId, FieldOption option) {
        validateOption(option);

        option.setId(null);
        option.setField(fieldService.getFieldById(fieldId));
        option.setActive(true);

        return optionRepository.save(option);
    }

    public List<FieldOption> getOptions(Long fieldId) {
        fieldService.getFieldById(fieldId);

        return optionRepository
                .findByField_IdAndActiveTrueOrderByDisplayOrderAsc(fieldId);
    }

    public FieldOption getOptionById(Long id) {
        return optionRepository.findById(id)
                .filter(FieldOption::isActive)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Option not found"));
    }

    public FieldOption updateOption(Long id, FieldOption option) {
        validateOption(option);

        FieldOption oldOption = getOptionById(id);

        oldOption.setLabelEnglish(option.getLabelEnglish());
        oldOption.setLabelHindi(option.getLabelHindi());
        oldOption.setValue(option.getValue());
        oldOption.setDisplayOrder(option.getDisplayOrder());

        return optionRepository.save(oldOption);
    }

    public void deleteOption(Long id) {
        FieldOption option = getOptionById(id);
        option.setActive(false);
        optionRepository.save(option);
    }

    private void validateOption(FieldOption option) {
        if (option.getLabelEnglish() == null ||
                option.getLabelEnglish().isBlank()) {
            throw new IllegalArgumentException("English label is required");
        }

        if (option.getLabelHindi() == null ||
                option.getLabelHindi().isBlank()) {
            throw new IllegalArgumentException("Hindi label is required");
        }

        if (option.getValue() == null || option.getValue().isBlank()) {
            throw new IllegalArgumentException("Option value is required");
        }

        if (option.getDisplayOrder() == null ||
                option.getDisplayOrder() < 0) {
            throw new IllegalArgumentException("Valid display order is required");
        }
    }
}
