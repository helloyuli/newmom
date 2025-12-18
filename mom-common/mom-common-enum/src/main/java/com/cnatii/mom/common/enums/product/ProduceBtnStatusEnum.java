package com.cnatii.mom.common.enums.product;

/**
 * 待排产
 * @author hcy
 */
public enum ProduceBtnStatusEnum {
    //0-不显示按钮
    //1-绑定
    //2-绑定、拆合交期
    //3-生产合并
    //4-生产合并、拆合交期
    //5-生产合并、解除绑定
    //6-生产合并、解除合并订单
    //7-生产合并、拆合交期、解除绑定
    //8-生产合并、拆合交期、解除合并
    //9-生产合并、解除绑定、解除合并
    //10-生产合并、拆合交期

    ZERO("不显示按钮", 0),
    ONE("绑定", 1),
    TWO("绑定、拆合交期", 2),
    THREE("生产合并", 3),
    FOUR("生产合并、拆合交期", 4),
    FIVE("生产合并、解除绑定", 5),
    SIX("生产合并、解除合并订单", 6),
    SEVEN("生产合并、拆合交期、解除绑定", 7),
    EIGHT("生产合并、拆合交期、解除合并", 8),
    NINE("生产合并、解除绑定、解除合并", 9),
    TEN("生产合并、拆合交期、解除绑定、解除合并", 10);

    /**
     * 代码
     */
    private final Integer code;

    /**
     * 描述
     */
    private final String name;

    /**
     * 构造方法
     *
     * @param name 描述
     * @param code 代码
     */
    ProduceBtnStatusEnum(String name, Integer code) {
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
        ProduceBtnStatusEnum[] values = values();

        for (ProduceBtnStatusEnum biweeklyPlanStatus : values) {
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
