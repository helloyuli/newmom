package com.cnatii.mom.common.enums.product;

/**
 * 双周配送状态
 * 配送状态(0-待模板配送,1-待车间配送,2-已配送)
 *
 * @author hcy
 */
public enum BiweeklyDeliveryStatusStatus {
    /**
     * Mb delivery biweekly delivery status status.
     */
    MB_DELIVERY("模板配送", 0),
    /**
     * Workshop delivery biweekly delivery status status.
     */
    WORKSHOP_DELIVERY("车间配送", 1),
    /**
     * Delivery biweekly delivery status status.
     */
    DELIVERY("已配送", 2);

    private final Integer code;
    private final String name;

    BiweeklyDeliveryStatusStatus(String name, Integer code) {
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
        BiweeklyDeliveryStatusStatus[] values = values();

        for (BiweeklyDeliveryStatusStatus biweeklyPlanStatus : values) {
            if (biweeklyPlanStatus.getCode().equals(code)) {
                return biweeklyPlanStatus.getName();
            }
        }
        return null;
    }

    /**
     * Gets code.
     *
     * @return the code
     */
    public Integer getCode() {
        return code;
    }

    /**
     * Gets name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

}
