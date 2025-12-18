package com.cnatii.mom.common.enums.third;

import lombok.Getter;

/**
 * 当前运行环境
 *
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum RunEnvCode {

    /**
     * 开发环境
     */
    DEV("dev", "dev"),

    /**
     * 测试环境
     */
    TEST("test", "test"),

    /**
     * 预发布环境
     */
    BETA("beta", "beta"),

    /**
     * 生产环境
     */
    PROD("prod", "prod");

    /**
     * 枚举值
     */
    private final String code;

    /**
     * 枚举描述
     */
    private final String value;

    /**
     * 构造方法
     *
     * @param code 枚举值
     * @param value 枚举描述
     */
    RunEnvCode(String code, String value) {
        this.code = code;
        this.value = value;
    }

}
