package com.cnatii.mom.common.enums.product;

/**
 * 派工状态枚举
 *
 * @author leon
 * @date 2023/02/01
 */
public enum DispatchStatusEnum {
    /**
     * 未派工
     */
    NO_METE("未派工", (byte) 0),

    /**
     * 已派工
     */
    METED("已派工", (byte) 1);

    /**
     * 代码
     */
    private final Byte code;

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
    DispatchStatusEnum(String name, Byte code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Byte code) {
        DispatchStatusEnum[] values = values();

        for (DispatchStatusEnum userStatusEnum : values) {
            if (userStatusEnum.getCode().equals(code)) {
                return userStatusEnum.getName();
            }
        }
        return null;
    }

    /**
     * 获取代码
     *
     * @return {@link Byte}
     */
    public Byte getCode() {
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
