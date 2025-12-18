package com.cnatii.mom.common.enums.product;

import lombok.Getter;

/**
 * 公共料率键值对
 *
 * @author WangY
 * @date 2024/05/18
 */
@Getter
public enum CommonRate {


    /**
     * 系统料率
     */
    SYSTEM("系统料率", "rate_system"),

    /**
     * OK料率
     */
    OK("OK料率", "rate_ok");

    /**
     * 代码
     */
    private final String code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 公共料率
     *
     * @param name 名称
     * @param code 代码
     */
    CommonRate(String name, String code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(String code) {
        CommonRate[] values = values();

        for (CommonRate commonRate : values) {
            if (commonRate.getCode().equals(code)) {
                return commonRate.getName();
            }
        }
        return null;
    }

}
