package com.cnatii.mom.common.enums.wms;

import lombok.Getter;

/**
 * 库存单位
 *
 * @author fyname
 * @date 2023/10/14
 */
@Getter
public enum Unit {

    /**
     * 码
     */
    UNIT("unit", "码");

    /**
     * code
     */
    private final String code;

    /**
     * value
     */
    private final String value;

    /**
     * 构造方法
     *
     * @param code  code
     * @param value value
     */
    Unit(String code, String value) {
        this.code = code;
        this.value = value;
    }

}
