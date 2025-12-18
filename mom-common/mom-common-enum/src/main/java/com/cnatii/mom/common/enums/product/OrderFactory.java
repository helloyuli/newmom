package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 订单工厂
 *
 * @author WangY
 * @date 2024/06/29
 */
@Getter
public enum OrderFactory implements EnumMessage {


    /**
     * 长汀安踏体育用品有限公司
     */
    CHANG_TING("长汀安踏体育用品有限公司", "1501"),
    /**
     * 厦门安踏体育用品有限公司
     */
    ANTA("厦门安踏体育用品有限公司", "1601"),
    /**
     * 厦门安踏实业有限公司
     */
    ANTA_SHI_YE("厦门安踏实业有限公司", "1C01");

    /**
     * 代码
     */
    private final String code;
    /**
     * 名称
     */
    private final String name;

    /**
     * 订单工厂
     *
     * @param name 名称
     * @param code 代码
     */
    OrderFactory(String name, String code) {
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
        OrderFactory[] values = values();

        for (OrderFactory orderFactory : values) {
            if (orderFactory.getCode().equals(code)) {
                return orderFactory.getName();
            }
        }
        return null;
    }


    /**
     * 获取code
     *
     * @return {@link String }
     */
    @Override
    public String getValue() {
        return this.code;
    }

    /**
     * 目前不用
     *
     * @return {@link String }
     */
    @Override
    public String buildCode() {
        return this.code;
    }

    /**
     * 目前不用
     *
     * @return {@link String }
     */

    @Override
    public String buildName() {
        return this.name;
    }
}
