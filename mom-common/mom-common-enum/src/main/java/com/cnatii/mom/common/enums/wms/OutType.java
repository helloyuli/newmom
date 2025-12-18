package com.cnatii.mom.common.enums.wms;


import com.cnatii.mom.common.enums.product.CropPlanBtnsStatus;
import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 面料领料单
 *
 * @author fyname
 * @date 2023/10/14
 */
@Getter
public enum OutType {
    /**
     * 领料单
     */
    PICKING("面料领料单", 1);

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
     * @param code
     * @param value
     */
    OutType(String code, Integer value) {
        this.code = code;
        this.value = value;
    }

    /**
     * 根据code获取name
     *
     * @param value
     * @return
     */
    public static String getNameByCode(Integer value) {
        OutType[] values = values();

        for (OutType outType : values) {
            if (outType.getValue().equals(value)) {
                return outType.getCode();
            }
        }
        return null;
    }

    /**
     * 获取value
     *
     * @return
     */
    public Integer getValue() {
        return this.value;
    }

    /**
     * 获取code
     *
     * @return
     */
    public String getCode() {
        return this.code;
    }
}
