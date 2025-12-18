package com.cnatii.mom.common.enums.account;

/**
 * 用户账号状态枚举
 *
 * @author leon
 * @date 2023/02/01
 */
public enum UserStatusEnum {

    /**
     * 正常
     */
    NORMAL("正常", 0),

    /**
     * 禁用
     */
    FORBID("禁用", 1),

    /**
     * 冻结
     */
    FREEZE("冻结", 2);

    /**
     * 代码
     */
    private final Integer code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    UserStatusEnum(String name, Integer code) {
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
        UserStatusEnum[] values = values();

        for (UserStatusEnum userStatusEnum : values) {
            if (userStatusEnum.getCode().equals(code)) {
                return userStatusEnum.getName();
            }
        }
        return null;
    }

    /**
     * 获取代码
     *
     * @return {@link Integer}
     */
    public Integer getCode() {
        return code;
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    public String getName() {
        return name;
    }

}
