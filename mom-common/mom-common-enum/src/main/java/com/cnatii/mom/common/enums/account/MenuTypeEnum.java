package com.cnatii.mom.common.enums.account;

/**
 * 菜单类型枚举
 *
 * @author zhuangwj
 * @date 2023/12/11
 */
public enum MenuTypeEnum {
    /**
     * 无
     */
    NONE("无", 0),
    /**
     * 功能
     */
    FUNCTION("功能", 10),
    /**
     * 报表
     */
    REPORT("报表", 11),
    /**
     * 管理报表
     */
    MANAGEREPORT("管理报表", 12),
    /**
     * 系统配置
     */
    CONFIG("系统配置", 20),
    /**
     * 系统管理
     */
    MANAGE("系统管理", 21);
    private final Integer code;
    private final String name;

    MenuTypeEnum(String name, Integer code) {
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
        if (code == null) {
            return null;
        }
        MenuTypeEnum[] values = values();

        for (MenuTypeEnum userStatusEnum : values) {
            if (userStatusEnum.getCode().equals(code)) {
                return userStatusEnum.getName();
            }
        }
        return null;
    }

    public Integer getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

}
