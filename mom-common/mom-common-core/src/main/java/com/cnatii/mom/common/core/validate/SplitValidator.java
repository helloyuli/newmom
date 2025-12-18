package com.cnatii.mom.common.core.validate;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.extern.slf4j.Slf4j;

/**
 * @ClassName SplitValidator
 * @Description
 * @Author fyname
 * @Date 2023-11-08 14:35
 * @Version 1.0
 */
@Slf4j
public class SplitValidator implements ConstraintValidator<Split, Integer> {

    private static final String PASSWORD_PATTERN = "^[1-9]\\d*$";

    @Override
    public void initialize(Split constraintAnnotation) {
        log.info("to do initialize");
    }

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        if (value == null) {
            return false;
        }
        return String.valueOf(value).matches(PASSWORD_PATTERN);
    }
}