package com.cnatii.mom.common.enums.product;

import lombok.Getter;

/**
 * 指令单使用未使用
 *
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum UsedStatus {

    /**
     * 使用
     */
    USED("使用", 1),
    /**
     * 未使用
     */
    NOTUSED("未使用", 0);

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
     * @param code 状态码
     * @param value 状态值
     */
    UsedStatus(String code, Integer value) {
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
        UsedStatus[] values = values();

        for (UsedStatus instructStatus : values) {
            if (instructStatus.getValue().equals(value)) {
                return instructStatus.getCode();
            }
        }
        return null;
    }

}
