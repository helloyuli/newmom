package com.cnatii.mom.common.entity.annotation;


import com.cnatii.mom.common.enums.common.QueryWrapperEnum;

import java.lang.annotation.*;

/**
 * The interface Query wrapper.
 *
 * @Author: zhuangwj
 * @Date: 2025 -06-18
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface QueryWrapperConfig {

    /**
     * 忽略查询手动拼接处理
     */
    boolean ignore() default false;

    /**
     * 数据库字段名
     *
     * @return the string
     */
    String field() default "";

    /**
     * 类型
     */
    QueryWrapperEnum queryWrapperEnum() default QueryWrapperEnum.EQ;

}