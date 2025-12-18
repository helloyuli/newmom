package com.cnatii.mom.common.enums.product;

/**
 * 加工方案状态枚举
 * @author hcy
 */
public enum BiweeklyPlanStatus {
    /**
     * 待排
     */
    WAIT_SCHEDULING("待排", 1),
    /**
     * 已排
     */
    ALREADY_SCHEDULING("已排", 2),
    /**
     * 已做
     */
    ALREADY_PRODUCE("已做", 3),

    /**
     * 已做未排
     */
    ALREADY_PRODUCE_NOT_SCHEDULING("已做未排", 4);

    private final Integer code;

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
    BiweeklyPlanStatus(String name, Integer code) {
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
        BiweeklyPlanStatus[] values = values();

        for (BiweeklyPlanStatus biweeklyPlanStatus : values) {
            if (biweeklyPlanStatus.getCode().equals(code)) {
                return biweeklyPlanStatus.getName();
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
