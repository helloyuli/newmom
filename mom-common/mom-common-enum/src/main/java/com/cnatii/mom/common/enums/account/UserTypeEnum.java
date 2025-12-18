package com.cnatii.mom.common.enums.account;

/**
 * 用户账号类型枚举
 *
 * @author zhuangwj
 * @date 2023/12/11
 */
public enum UserTypeEnum {
    /**
     * 域账号
     */
    DOMAIN("域账号", 0),
    /**
     * 普通账号
     */
    NORMAL("普通账号", 1),
    /**
     * 外部账号
     */
    EXTERNAL("外部账号", 2);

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
    UserTypeEnum(String name, Integer code) {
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
        UserTypeEnum[] values = values();

        for (UserTypeEnum userStatusEnum : values) {
            if (userStatusEnum.getCode().equals(code)) {
                return userStatusEnum.getName();
            }
        }
        return null;
    }

    /**
     * 获取code
     *
     * @return {@link Integer}
     */
    public Integer getCode() {
        return code;
    }

    /**
     * 获取name
     *
     * @return {@link String}
     */
    public String getName() {
        return name;
    }

}
