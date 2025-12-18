package com.cnatii.mom.common.enums.third;

import lombok.Getter;

/**
 * 三方接口请求header
 *
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum ThirdApiHeader {

    /**
     * 用户名
     */
    USERNAME("UserName", "changting"),

    /**
     * 密码
     */
    USERPASSWORD("UserPassword", "changting.0915");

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
     * @param code  枚举值
     * @param value 枚举描述
     */
    ThirdApiHeader(String code, String value) {
        this.code = code;
        this.value = value;
    }

}
