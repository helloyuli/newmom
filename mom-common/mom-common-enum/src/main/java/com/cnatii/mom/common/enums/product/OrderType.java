package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 订单类型
 *
 * @author WangY
 * @date 2024/06/29
 */
@Getter
public enum OrderType implements EnumMessage {


    /**
     * Z021
     */
    Z021("品牌订单", "Z021"),
    /**
     * Z022
     */
    Z022("品牌订单-赞助", "Z022"),
    /**
     * Z023
     */
    Z023("退货订单-品牌赞助", "Z023"),
    /**
     * Z024
     */
    Z024("退货订单", "Z024"),
    /**
     * Z032
     */
    Z032("服工厂外部订单", "Z032"),
    /**
     * Z033
     */
    Z033("服工厂材料销售订单", "Z033"),
    /**
     * Z041
     */
    Z041("内部销售订单", "Z041"),
    ;

    /**
     * 代码
     */
    private final String code;
    /**
     * 名称
     */
    private final String name;

    /**
     * 订单类型
     *
     * @param name 名称
     * @param code 代码
     */
    OrderType(String name, String code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(String code) {
        OrderType[] values = values();

        for (OrderType orderType : values) {
            if (orderType.getCode().equals(code)) {
                return orderType.getName();
            }
        }
        return null;
    }

    /**
     * 获取code
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return this.code;
    }

    /**
     * 目前不用
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 目前不用
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
