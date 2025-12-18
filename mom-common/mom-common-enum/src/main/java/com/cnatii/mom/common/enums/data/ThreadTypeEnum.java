package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 线程类型枚举
 *
 * @author csy
 * @date 2025-11-14
 */
@Getter
public enum ThreadTypeEnum implements EnumMessage {

    /**
     * 面线
     */
    FACE("面线", "face"),

    /**
     * 底线
     */
    BOTTOM("底线", "bottom");

    /**
     * 名称
     */
    private final String name;

    /**
     * 代码
     */
    private final String code;

    /**
     * 构造函数
     *
     * @param name 名称
     * @param code 代码
     */
    ThreadTypeEnum(String name, String code) {
        this.name = name;
        this.code = code;
    }

    /**
     * 通过code获取枚举
     *
     * @param code 代码
     * @return {@link ThreadTypeEnum}
     */
    public static ThreadTypeEnum getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (ThreadTypeEnum value : values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return null;
    }

    /**
     * 通过code获取名称
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(String code) {
        ThreadTypeEnum enumValue = getByCode(code);
        return enumValue != null ? enumValue.getName() : null;
    }

    /**
     * 获取值
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return this.code;
    }

    /**
     * 构建代码
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return this.code;
    }

    /**
     * 构建名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
