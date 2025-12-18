package com.cnatii.mom.common.mybatis.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 忽略租户
 *
 * @author WangY
 * @date 2025/03/13
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD, ElementType.TYPE})
public @interface IgnoreTenant {


    /**
     * 被忽略
     *
     * @return boolean
     */
    boolean isIgnore() default true;
}
