package com.cnatii.mom.common.enums.product;

/**
 * 裁片设置 状态名称
 * @author
 */
public enum SeparatePackStatusEnum {
    /**
     * 待设置
     */
    NO_INSTALL("待设置", (byte) 0),

    /**
     * 已设置
     */
    YES_INSTALL("已设置", (byte) 1);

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
    SeparatePackStatusEnum(String name, Byte code) {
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
        SeparatePackStatusEnum[] values = values();

        for (SeparatePackStatusEnum separatePackStatusEnum : values) {
            if (separatePackStatusEnum.getCode().equals(code)) {
                return separatePackStatusEnum.getName();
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
     * 获取name
     *
     * @return {@link String}
     */
    public String getName() {
        return name;
    }
}
