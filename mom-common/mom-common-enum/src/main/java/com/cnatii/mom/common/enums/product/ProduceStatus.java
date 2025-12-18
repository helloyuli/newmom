package com.cnatii.mom.common.enums.product;

import lombok.Getter;

/**
 * @ClassName ProduceStatus
 * @Description 裁剪是否排期
 * @Author fyname
 * @Date 2023-10-11 12:50
 * @Version 1.0
 */
@Getter
public enum ProduceStatus {
    /**
     * 已排计划
     */
    ARRANGED("已排计划", 1),

    /**
     * 待排计划
     */
    BEARRANGED("待排计划", 0),

    /**
     * 草稿
     */
    DRAFT("草稿", 2);

    /**
     * 状态码
     */
    private final String code;

    /**
     * 状态值
     */
    private final Integer value;

    /**
     * 构造方法
     *
     * @param code  状态码
     * @param value 状态值
     */
    ProduceStatus(String code, Integer value) {
        this.code = code;
        this.value = value;
    }
}
