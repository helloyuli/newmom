package com.cnatii.mom.common.tenant.annotation;

import com.cnatii.mom.common.enums.account.TenantEnum;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 默认租户注解
 * <p>
 * 用于在类或方法上指定默认租户ID，当无法从LoginHelper或请求头获取租户ID时，
 * 将使用注解指定的租户。方法级注解优先级高于类级注解。
 * </p>
 *
 * @author WangY
 * @date 2025/12/17
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface DefaultTenant {

    /**
     * 默认租户枚举
     *
     * @return 租户枚举
     */
    TenantEnum value();
}
