package com.cnatii.mom.common.enums.product;

/**
 * 报工类型枚举
 *
 * @author leon
 * @date 2023/02/01
 */
public enum ReportTypeEnum {
    // 包类型:1小包次,2裁片部件包
    SMALL_BAG("小包次", (byte) 1),
    CROP_BAG("裁片部件包", (byte) 2);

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
    ReportTypeEnum(String name, Byte code) {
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
        ReportTypeEnum[] values = values();

        for (ReportTypeEnum userStatusEnum : values) {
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
     * 获取name
     *
     * @return {@link String}
     */
    public String getName() {
        return name;
    }

}
