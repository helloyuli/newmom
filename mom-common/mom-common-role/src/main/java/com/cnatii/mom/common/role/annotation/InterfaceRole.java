package com.cnatii.mom.common.role.annotation;

import java.lang.annotation.*;

/**
 * 接口权限
 *
 * @author WangY
 * @date 2024/11/28
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface InterfaceRole {
    /**
     * 跳过接口权限检查
     *
     * @return {@link String }
     */
    boolean isSkip() default false;
    /**
     * 角色标签
     *
     * @return {@link String }
     */
    String roleTag() default "";
}
