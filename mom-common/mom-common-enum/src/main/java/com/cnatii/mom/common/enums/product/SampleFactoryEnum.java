package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 样衣工厂枚举
 */
@Getter
public enum SampleFactoryEnum implements EnumMessage {

    /**
     * 样衣细码：品牌名称包含“赞助” ？ “安踏体育” ： “安踏实体”
     */
    ANTA_SPORTS("安踏体育", 1),
    ANTA_ENTITY("安踏实业", 2);

    private final Integer code;
    private final String name;

    SampleFactoryEnum(String name, Integer code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Integer code) {
        SampleFactoryEnum[] values = values();

        for (SampleFactoryEnum value : values) {
            if (value.getCode().equals(code)) {
                return value.getName();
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
