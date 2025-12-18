package com.cnatii.mom.common.enums.product;

import lombok.Getter;

/**
 * 指令单订单新新动态表格
 *
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum DynamicTable {

    /**
     * 颜色
     */
    COLOUR("颜色", "colour"),
    /**
     * 货号
     */
    ARTICLENO("货号", "articleNo"),
    /**
     * 数量合计
     */
    COUNT("数量合计", "count");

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
     * @param code code
     * @param value value
     */
    DynamicTable(String code, String value) {
        this.code = code;
        this.value = value;
    }

}
