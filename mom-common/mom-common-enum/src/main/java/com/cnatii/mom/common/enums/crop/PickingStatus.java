package com.cnatii.mom.common.enums.crop;

import lombok.Getter;

/**
 * 领料状态
 *
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum PickingStatus {
    /**
     * 待领料
     */
    ONPICKING("待领料", 0),

    /**
     * 已领料
     */
    OFFPICKING("已领料", 1);


    /**
     * code
     */
    private final String code;

    /**
     * value
     */
    private final Integer value;

    /**
     * 构造方法
     *
     * @param code  code
     * @param value value
     */
    PickingStatus(String code, Integer value) {
        this.code = code;
        this.value = value;
    }

    /**
     * 根据code获取name
     *
     * @param value value
     * @return java.lang.String
     */
    public static String getNameByCode(Integer value) {
        PickingStatus[] values = values();

        for (PickingStatus pickingStatus : values) {
            if (pickingStatus.getValue().equals(value)) {
                return pickingStatus.getCode();
            }
        }
        return null;
    }

    /**
     * 获取code
     *
     * @return java.lang.String
     */
    public String getCode() {
        return code;
    }

    /**
     * 获取value
     *
     * @return java.lang.Integer
     */
    public Integer getValue() {
        return value;
    }
}
