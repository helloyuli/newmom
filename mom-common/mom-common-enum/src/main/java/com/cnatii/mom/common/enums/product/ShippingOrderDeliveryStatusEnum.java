package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 收货状态(1:已收货 0:待收货 2:待发货)
 *
 * @author hcy
 */
@Getter
public enum ShippingOrderDeliveryStatusEnum implements EnumMessage {


    /**
     * Pending reeeipt of goods shipping order delivery status enum.
     */
    PENDING_REEEIPT_OF_GOODS("待收货", 0),
    /**
     * Received goods shipping order delivery status enum.
     */
    RECEIVED_GOODS("已收货", 1),
    /**
     * Pending shipment shipping order delivery status enum.
     */
    PENDING_SHIPMENT("待发货", 2);

    private final Integer code;
    private final String name;

    ShippingOrderDeliveryStatusEnum(String name, Integer code) {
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
        ShippingOrderDeliveryStatusEnum[] values = values();

        for (ShippingOrderDeliveryStatusEnum analysisStage : values) {
            if (analysisStage.getCode().equals(code)) {
                return analysisStage.getName();
            }
        }
        return null;
    }

    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    @Override
    public String buildName() {
        return this.name;
    }
}
