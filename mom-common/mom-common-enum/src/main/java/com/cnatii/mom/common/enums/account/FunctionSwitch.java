package com.cnatii.mom.common.enums.account;

import lombok.Getter;

/**
 * 功能开关枚举
 *
 * @author WangY
 * @date 2024/03/12
 */
@Getter
public enum FunctionSwitch {

    /**
     * 接口角色
     */
    INTERFACE_ROLE("接口鉴权", "interface_role");

    /**
     * 密码
     */
    private final String code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 功能开关
     *
     * @param name 名称
     * @param code 密码
     */
    FunctionSwitch(String name, String code) {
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
        FunctionSwitch[] values = values();

        for (FunctionSwitch fanctionSwitch : values) {
            if (fanctionSwitch.getCode().equals(code)) {
                return fanctionSwitch.getName();
            }
        }
        return null;
    }

    /**
     * 获取代码
     *
     * @return {@link String }
     */
    public String getCode() {
        return code;
    }

    /**
     * 获取名称
     *
     * @return {@link String }
     */
    public String getName() {
        return name;
    }

}
