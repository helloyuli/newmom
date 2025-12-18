package com.cnatii.mom.common.enums.product;

/**
 * 派工状态枚举
 *
 * @author leon
 * @date 2023/02/01
 */
public enum ReportStatusEnum {

    /**
     * 状态:0待组长审核,1待课长审核,2审核通过,3已上传
     */
    GROUP_AUDIT("组长审核", (byte) 0),
    CLASS_AUDIT("课长审核", (byte) -1),
    AUDITED("审核通过", (byte) 1),
    FINISHED("已上传", (byte) 99);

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
