package com.cnatii.mom.common.enums.wms;


import lombok.Getter;


/**
 * 类名称：WMS单号类型枚举类
 * <p>
 * 描述：数字类型
 * 创建人: lifuhao
 * 创建时间: 2024/08/29 09:57:19
 */
@Getter
public enum NumberType {

    /**
     * Sh number type.
     */
    SH("收货单号", "SH"),
    /**
     * Rk number type.
     */
    RK("入库单号", "RK"),
    /**
     * Zj number type.
     */
    ZJ("质检单号", "ZJ"),
    /**
     * Db number type.
     */
    DB("调拨单号", "DB"),
    /**
     * Ck number type.
     */
    CK("出库单号", "CK"),
    /**
     * RT number type.
     */
    RT("退货单号", "RT"),
    /**
     * RO number type.
     */
    RO("退货明细单号", "RO");
    private final String name;
    private final String code;

    NumberType(String name, String code) {
        this.code = code;
        this.name = name;
    }

    /**
     * Gets name by code.
     *
     * @param value the value
     * @return the name by code
     */
    public static String getNameByCode(String value) {
        NumberType[] values = values();

        for (NumberType outType : values) {
            if (outType.getValue().equals(value)) {
                return outType.getCode();
            }
        }
        return null;
    }

    /**
     * Gets value.
     *
     * @return the value
     */
    public String getValue() {
        return this.name;
    }


    /**
     * Gets code.
     *
     * @return the code
     */
    public String getCode() {
        return this.code;
    }
}
