package com.cnatii.mom.common.enums.product;

/**
 * 主计划执行状态枚举
 * @author hcy
 */
public enum ProduceWaitOrderStatus {
    //生产排查状态 1-待排 2-计划中 3-执行  4-已完成
    WAIT_SCHEDULING("待排", 1),
    PLANNED("计划中", 2),
    EXECUTE("执行中", 3),
    COMPLETE("已完成", 4);

    /**
     * 状态码
     */
    private final Integer code;

    /**
     * 状态名称
     */
    private final String name;

    /**
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    ProduceWaitOrderStatus(String name, Integer code) {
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
        ProduceWaitOrderStatus[] values = values();

        for (ProduceWaitOrderStatus biweeklyPlanStatus : values) {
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
