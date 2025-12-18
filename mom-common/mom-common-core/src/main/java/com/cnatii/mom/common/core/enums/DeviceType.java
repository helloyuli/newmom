package com.cnatii.mom.common.core.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 设备类型
 * 针对一套 用户体系
 *
 * @author Lion Li
 */
@Getter
@AllArgsConstructor
public enum DeviceType {

    /**
     * pc端
     */
    PC("pc"),

    /**
     * app端
     */
    MOBILE("mobile"),

    /**
     * 平板
     */
    PAD("pad"),

    /**
     * 手持
     */
    PDA("pda");

    private final String device;
}
