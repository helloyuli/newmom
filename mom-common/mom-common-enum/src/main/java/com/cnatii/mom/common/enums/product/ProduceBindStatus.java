package com.cnatii.mom.common.enums.product;

/**
 * 主计划绑定状态枚举
 * @author hcy
 */
public enum ProduceBindStatus {
    //1-未绑定  2-已绑定  4-合并
    NOT_BIND("未绑定", 1),
    BIND("已绑定", 2),
    //BIND_OTHER("绑定其他", 3),
    MERGE("合并", 4);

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
    ProduceBindStatus(String name, Integer code) {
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
        ProduceBindStatus[] values = values();

        for (ProduceBindStatus biweeklyPlanStatus : values) {
            if (biweeklyPlanStatus.getCode().equals(code)) {
                return biweeklyPlanStatus.getName();
            }
        }
        return null;
    }

    /**
     * 获取状态码
     *
     * @return {@link Integer}
     */
    public Integer getCode() {
        return code;
    }

    /**
     * 获取状态名称
     *
     * @return {@link String}
     */
    public String getName() {
        return name;
    }

}
