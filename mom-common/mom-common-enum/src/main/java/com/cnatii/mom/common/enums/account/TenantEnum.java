package com.cnatii.mom.common.enums.account;

/**
 * 租户枚举
 *
 * @author zhuangwj
 * @date 2023/02/01
 */
public enum TenantEnum {
    /**
     * 长汀
     */
    CHANGTING("长汀", "1501"),
    /**
     * 同安
     */
    TONGAN("同安", "1C00");

    /**
     * 代码
     */
    private final String code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造
     *
     * @param name 名称
     * @param code 代码
     */
    TenantEnum(String name, String code) {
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
        TenantEnum[] values = values();

        for (TenantEnum userStatusEnum : values) {
            if (userStatusEnum.getCode().equals(code)) {
                return userStatusEnum.getName();
            }
        }
        return null;
    }

    /**
     * 获取代码
     *
     * @return {@link String}
     */
    public String getCode() {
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
