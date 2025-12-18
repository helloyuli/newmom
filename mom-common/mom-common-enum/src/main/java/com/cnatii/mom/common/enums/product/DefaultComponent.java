package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 默认部件
 *
 * @author WangY
 * @date 2024/10/19
 */
@Getter
public enum DefaultComponent implements EnumMessage {


    /**
     * Dg default work shop.
     */
    CR("充绒", "CR"),
    MB("模板机", "MB"),
    XW("线外", "XW")
    ;

    private final String code;
    private final String name;

    DefaultComponent(String name, String code) {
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
        DefaultComponent[] values = values();

        for (DefaultComponent data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    @Override
    public String buildName() {
        return this.name;
    }

}
