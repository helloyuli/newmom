package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 订单发货    订单状态(0:待发货 1:已发货 2:发货中)
 *
 * @author lfh
 * @date 2024/05/14 15:30
 */
@Getter
public enum ShippingOrderStatusEnum implements EnumMessage {
    /**
     * 待发货
     */
    TO_BE_SHIPPED("待发货", 0),

    /**
     * 已发货
     */
    SHIPPED_PASS("已发货", 1),

    /**
     * 发货中
     */
    SHIPPING_IN_PROGRESS("发货中", 2);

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
    ShippingOrderStatusEnum(String name, Integer code) {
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
        ShippingOrderStatusEnum[] values = values();

        for (ShippingOrderStatusEnum data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    /**
     * 获取值
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 构建代码
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 构建名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
