package com.cnatii.mom.common.enums.product;

/**
 * 加工方案状态枚举
 * @author hcy
 */
public enum WorkSchemeStatusEnum {
    // 包类型:1小包次,2裁片部件包
    IMPROVING("完善中", 1),
    COMPLETED_FOR_REVIEW("已完善待审核", 2),
    AUDITED("已审核", 3);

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
    WorkSchemeStatusEnum(String name, Integer code) {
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
        WorkSchemeStatusEnum[] values = values();

        for (WorkSchemeStatusEnum workSchemeStatusEnum : values) {
            if (workSchemeStatusEnum.getCode().equals(code)) {
                return workSchemeStatusEnum.getName();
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
