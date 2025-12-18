package com.cnatii.mom.common.enums.common;

/**
 * 用户账号类型枚举
 *
 * @author zhuangwj
 * @date 2023/12/11
 */
public enum StatusEnum {
    /**
     * 未完成
     */
    INIT("未完成", 0),
    /**
     * 已完成
     */
    COMPLETE("已完成", 99);;
    private final Integer code;
    private final String name;

    StatusEnum(String name, Integer code) {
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
        StatusEnum[] values = values();

        for (StatusEnum userStatusEnum : values) {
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
