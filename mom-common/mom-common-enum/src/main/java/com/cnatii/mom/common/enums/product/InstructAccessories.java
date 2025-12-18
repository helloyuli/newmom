package com.cnatii.mom.common.enums.product;

import lombok.Getter;

/**
 * 指令单辅料信息
 *
 * @author fyname
 * @date 2023/10/09
 */
@Getter
public enum InstructAccessories {

    /**
     * 顺序号
     */
    SERIALNUMBER("serialNumber", "顺序号"),
    /**
     * 颜色
     */
    COLOR("color", "颜色"),
    /**
     * 尺码
     */
    MEASURES("measures", "尺码"),
    /**
     * 件数
     */
    QUALITY("quality", "件数"),
    /**
     * 品名
     */
    MATERIALNAME("materialName", "品名"),
    /**
     * 规格
     */
    SPECS("specs", "规格"),
    /**
     * 部位
     */
    PART("part","部位"),
    /**
     * 核配
     */
    USED("used", "核配");

    /**
     * 枚举值
     */
    private final String code;

    /**
     * 枚举描述
     */
    private final String value;

    /**
     * 构造方法
     *
     * @param code 枚举值
     * @param value 枚举描述
     */
    InstructAccessories(String code, String value) {
        this.code = code;
        this.value = value;
    }

}
