package com.cnatii.mom.common.enums.crop;

import lombok.Getter;

/**
 * 显示菲票打印状态
 *
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum PrintStatus {
    /**
     * 显示
     */
    ON("显示", 0),

    /**
     * 不显示
     */
    OFF("不显示", 1);

    /**
     * 枚举值
     */
    private final String code;

    /**
     * 枚举值
     */
    private final Integer value;

    /**
     * 构造方法
     *
     * @param code  枚举值
     * @param value 枚举值
     */
    PrintStatus(String code, Integer value) {
        this.code = code;
        this.value = value;
    }

    /**
     * 获取代码
     *
     * @return {@link String }
     */
    public String getCode() {
        return code;
    }

    /**
     * 获取值
     *
     * @return {@link Integer }
     */
    public Integer getValue() {
        return value;
    }
}
