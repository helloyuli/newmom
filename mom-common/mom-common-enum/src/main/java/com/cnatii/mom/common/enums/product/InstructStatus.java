package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.wms.OutType;
import lombok.Getter;

/**
 * 指令单订单启用禁用
 *
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum InstructStatus {

    /**
     * 启用
     */
    ON("on", 1),
    /**
     * 禁用
     */
    OFF("off", 0);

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
    InstructStatus(String code, Integer value) {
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
        InstructStatus[] values = values();

        for (InstructStatus instructStatus : values) {
            if (instructStatus.getValue().equals(value)) {
                return instructStatus.getCode();
            }
        }
        return null;
    }

}
