package com.cnatii.mom.common.enums.crop;

/**
 * 分配状态枚举
 *
 * @author leon
 * @date 2023/02/01
 */
public enum MeteStatusEnum {
    /**
     * 未分配
     */
    NO_METE("未分配", (byte) 0),

    /**
     * 已分配
     */
    METED("已分配", (byte) 1);

    /**
     * 代码
     */
    private final Byte code;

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
    MeteStatusEnum(String name, Byte code) {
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
        MeteStatusEnum[] values = values();

        for (MeteStatusEnum userStatusEnum : values) {
            if (userStatusEnum.getCode().equals(code)) {
                return userStatusEnum.getName();
            }
        }
        return null;
    }

    /**
     * 获取code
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
