package com.cnatii.mom.common.enums.crop;

/**
 * 报工状态枚举
 *
 * @author leon
 * @date 2023/02/01
 */
public enum ReportStatusEnum {
    /**
     * 未报工
     */
    NO_REPORT("未报工", (byte) 0),

    /**
     * 已报工
     */
    REPORTED("已报工", (byte) 1);

    /**
     * 代码
     */
    private final Byte code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造函数
     *
     * @param name 名称
     * @param code 代码
     */
    ReportStatusEnum(String name, Byte code) {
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
        ReportStatusEnum[] values = values();

        for (ReportStatusEnum userStatusEnum : values) {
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
