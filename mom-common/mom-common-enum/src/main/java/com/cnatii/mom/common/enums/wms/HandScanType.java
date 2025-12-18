package com.cnatii.mom.common.enums.wms;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;


/**
 * 类名称：$CLASSNAME$
 * <p>
 * 描述：扫描类型  类型 1-收货 2-入库 3-松布 4-出库
 * 创建人: lifuhao
 * 创建时间: 2024/07/25 20:49:32
 */
@Getter
public enum HandScanType implements EnumMessage {

    /**
     * Delivery hand scan type.
     */
    DELIVERY("收货", 1),
    /**
     * In hand scan type.
     */
    IN("入库", 2),
    /**
     * Relaxcloth hand scan type.
     */
    RELAXCLOTH("松布", 3),
    /**
     * Out hand scan type.
     */
    OUT("出库", 4),

    /**
     * Return hand scan type.
     */
    RETURN("退货", 5);
    private final Integer code;
    private final String name;

    HandScanType(String name, Integer code) {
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
        HandScanType[] values = values();

        for (HandScanType data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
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
