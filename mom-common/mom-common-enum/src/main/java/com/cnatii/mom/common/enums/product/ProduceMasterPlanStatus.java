package com.cnatii.mom.common.enums.product;

/**
 * 主计划执行状态枚举
 * @author hcy
 */
public enum ProduceMasterPlanStatus {
    //计划状态(1-计划中 2-执行中  4-完成)
    PLANNED("计划中", 1),
    EXECUTE("执行中", 2),
    COMPLETE("完成", 4);

    /**
     * code
     */
    private final Integer code;

    /**
     * name
     */
    private final String name;

    /**
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    ProduceMasterPlanStatus(String name, Integer code) {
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
        ProduceMasterPlanStatus[] values = values();

        for (ProduceMasterPlanStatus biweeklyPlanStatus : values) {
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
