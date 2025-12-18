package com.cnatii.mom.common.enums.product;

import lombok.Getter;

/**
 * @Description 裁剪指令单状态
 */
@Getter
public enum ProductInstructCropStatus {

    /**
     * 待唛架
     */
    WAIT_MARKER("待唛架", 1),
    /**
     * 待下发
     */
    WAIT_PUSH("待下发", 2),
    /**
     * 部分下发
     */
    PART_PUSH("部分下发", 3),
    /**
     * 已下发
     */
    COMPLETE_PUSH("已下发", 4);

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
    ProductInstructCropStatus(String name, Integer value) {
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
        for (ProductInstructCropStatus status : ProductInstructCropStatus.values()) {
            if (status.getValue().equals(value)) {
                return status.name;
            }
        }
        return null;
    }
}
