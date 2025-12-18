package com.cnatii.mom.common.core.enums;

import com.cnatii.mom.common.core.utils.CommonStringUtils;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 设备类型
 * 针对多套 用户体系
 *
 * @author Lion Li
 */
@Getter
@AllArgsConstructor
public enum UserClientType {

    /**
     * pc端
     */
    SYS_USER("sys_user"),

    /**
     * app端
     */
    APP_USER("app_user");

    private final String userClientType;

    public static UserClientType getUserClientType(String str) {
        for (UserClientType value : values()) {
            if (CommonStringUtils.contains(str, value.getUserClientType())) {
                return value;
            }
        }
        return SYS_USER;
    }
}
