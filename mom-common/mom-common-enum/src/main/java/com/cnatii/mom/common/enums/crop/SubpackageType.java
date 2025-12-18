
package com.cnatii.mom.common.enums.crop;

import lombok.Getter;

/**
 * 大小包码
 *
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum SubpackageType {
    /**
     * 未分包
     */
    NOTSUBPACKAGE("未分包", 0),

    /**
     * 已分包
     */
    TSUBPACKAGE("已分包", 1);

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
    SubpackageType(String code, Integer value) {
        this.code = code;
        this.value = value;
    }

    /**
     * 根据状态值获取状态码
     *
     * @param value 状态值
     * @return 状态码
     */
    public static String getNameByCode(Integer value) {
        SubpackageType[] values = values();

        for (SubpackageType cropStatus : values) {
            if (cropStatus.getValue().equals(value)) {
                return cropStatus.getCode();
            }
        }
        return null;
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
