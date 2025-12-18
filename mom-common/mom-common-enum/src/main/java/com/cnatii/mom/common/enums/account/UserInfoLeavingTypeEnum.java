package com.cnatii.mom.common.enums.account;

/**
 * 用户账号类型枚举
 *
 * @author zhuangwj
 * @date 2023/12/11
 */
public enum UserInfoLeavingTypeEnum {
    /**
     * 在职
     */
    IN_SERVICE("在职", "0"),
    /**
     * 辞职
     */
    RESIGNED("辞职", "1"),
    /**
     * 晋升
     */
    UPGRADED("晋升", "5"),
    /**
     * 自离
     */
    DEPARTURE("自离", "4");
    private final String code;
    private final String name;

    UserInfoLeavingTypeEnum(String name, String code) {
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
        UserInfoLeavingTypeEnum[] values = values();

        for (UserInfoLeavingTypeEnum userStatusEnum : values) {
            if (userStatusEnum.getCode().equals(code)) {
                return userStatusEnum.getName();
            }
        }
        return null;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

}
