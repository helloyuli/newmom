package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 回传SAP使用的订单类型code
 *
 * @author lfh
 * @date 2025/05/21
 */
@Getter
public enum KvgrOrderType implements EnumMessage {


    /**
     * 大货订单
     */
    KVGRORDER_DHDD("大货订单", "10"),
    /**
     * 补单订单
     */
    KVGRORDER_BDDD("补单订单", "20"),
    /**
     * 补款订单
     */
    KVGRORDER_BKDD("补款订单", "30"),
    /**
     * OEM订单
     */
    KVGRORDER_OEM("OEM订单", "40");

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
    KvgrOrderType(String name, String code) {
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
        KvgrOrderType[] values = values();

        for (KvgrOrderType orderType : values) {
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
