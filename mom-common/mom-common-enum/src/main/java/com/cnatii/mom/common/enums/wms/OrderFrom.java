package com.cnatii.mom.common.enums.wms;

import com.cnatii.mom.common.enums.crop.PickingStatus;
import lombok.Getter;

/**
 * 领料单来源
 *
 * @author fyname
 * @date 2023/10/14
 */
@Getter
public enum OrderFrom {
    /**
     * 自动
     */
    AUTO("自动", 1),
    /**
     * 手动
     */
    NOTAUTO("手动", 0);

    /**
     * code
     */
    private final String code;

    /**
     * value
     */
    private final Integer value;

    /**
     * 构造方法
     *
     * @param code code
     * @param value value
     */
    OrderFrom(String code, Integer value) {
        this.code = code;
        this.value = value;
    }

    /**
     * 根据code获取name
     *
     * @param value value
     * @return java.lang.String
     */
    public static String getNameByCode(Integer value) {
        OrderFrom[] values = values();

        for (OrderFrom orderFrom : values) {
            if (orderFrom.getValue().equals(value)) {
                return orderFrom.getCode();
            }
        }
        return null;
    }

}
