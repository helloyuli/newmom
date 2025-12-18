package com.cnatii.mom.common.enums.product;

import lombok.Getter;

/**
 * @Description 裁剪指令单类型
 * 裁剪指令单类型(1-销售订单 2-补裁 3-培训样)
 */
@Getter
public enum ProductInstructCropType {

    /**
     * 销售订单
     */
    ORDER("销售订单", 1),
    /**
     * 补裁
     */
    RESTOCK_CROP("补裁", 2),
    /**
     * 培训样
     */
    TRAIN("培训样", 3);

    /**
     * 状态码
     */
    private final String name;

    /**
     * 状态值
     */
    private final Integer value;

    /**
     * 构造方法
     *
     * @param name  状态名称
     * @param value 状态值
     */
    ProductInstructCropType(String name, Integer value) {
        this.name = name;
        this.value = value;
    }


    public String getName() {
        return name;
    }

    public Integer getValue() {
        return value;
    }

    public static String getNameByValue(Integer value) {
        if (value == null){
            return null;
        }
        for (ProductInstructCropType status : ProductInstructCropType.values()) {
            if (status.getValue().equals(value)) {
                return status.name;
            }
        }
        return null;
    }
}
