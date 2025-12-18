package com.cnatii.mom.common.core.validate;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * @ClassName Split
 * @Description 输入非0正整数
 * @Author fyname
 * @Date 2023-11-08 14:36
 * @Version 1.0
 */

@Documented
@Constraint(validatedBy = SplitValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface Split {

    String message() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
