package com.cnatii.mom.common.enums.product;

import lombok.Getter;

/**
 * 指令单设置添加，修改
 *
 * @author fyname
 * @date 2023 /09/22
 */
@Getter
public enum UpdateStatus {


    /**
     * Add update status.
     */
    ADD("add", 1),
    /**
     * Update update status.
     */
    UPDATE("update", 0);
    private final String code;
    private final Integer value;

    UpdateStatus(String code, Integer value) {
        this.code = code;
        this.value = value;
    }

}
