package com.cnatii.mom.common.enums.wms;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 收货状态枚举
 *
 * @author lfh
 * @date 2024/04/16 15:30
 */
@Getter
public enum DeliveryStatus implements EnumMessage {

    /**
     * 已收货
     */
    RECEIVED_GOODS_TYPE("已收货", true),
    /**
     * 待收货
     */
    WAITING_FOR_RECEIVING_GOODS_TYPE("待收货", false);

    /**
     * 代码
     */
    private final Boolean code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造函数
     *
     * @param name 名称
     * @param code 代码
     */
    DeliveryStatus(String name, Boolean code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Boolean code) {
        DeliveryStatus[] values = values();

        for (DeliveryStatus data : values) {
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
     * 获取名称
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
