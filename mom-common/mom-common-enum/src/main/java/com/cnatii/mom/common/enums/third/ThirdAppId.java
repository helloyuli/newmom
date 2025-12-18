package com.cnatii.mom.common.enums.third;

import lombok.Getter;

/**
 * 三方系统ID
 *
 * @author zhuangwj
 * @date 2025 /03/04
 */
@Getter
public enum ThirdAppId {
    /**
     * Username third api header.
     */
    ESCM("ESCM", "ESCM"),
    /**
     * Username third api header.
     */
    IOT("IOT", "IOT"),
    /**
     * Userpassword third api header.
     */
    AISC("AISC", "AISC5"),
    /**
     * Userpassword third api header.
     */
    GMOM("GMOM", "GMOM"),

    /**
     * 同安圣瑞斯吊挂appID配置
     */
    SUNRISE("SUNRISE", "SUNRISE");
    private final String code;
    private final String value;

    ThirdAppId(String code, String value) {
        this.code = code;
        this.value = value;
    }

}
