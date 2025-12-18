package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 默认的字典
 *
 * @author WangY
 * @date 2024/11/25
 */
@Getter
public enum DefaultDictionary implements EnumMessage {


    /**
     * 性别
     */
    GENDER("性别", "Gender"),
    /**
     * 针梭织
     */
    KNITTING("针梭织", "knitting"),
    /**
     * 季度
     * */
    QUARTER("季度", "Quarter"),
    /**
     * 季度
     * */
    DEVELOPMENT_PHASE("阶段", "DevelopmentPhase"),
    ;

    private final String code;
    private final String name;


    DefaultDictionary(String name, String code) {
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
        DefaultDictionary[] values = values();

        for (DefaultDictionary defaultDictionary : values) {
            if (defaultDictionary.getCode().equals(code)) {
                return defaultDictionary.getName();
            }
        }
        return null;
    }


    @Override
    public String getValue() {
        return this.code;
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
