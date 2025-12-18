
package com.cnatii.mom.common.enums.crop;

import lombok.Getter;

/**
 * 大小包码
 *
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum CropPrintType {

    /**
     * 小包码
     */
    MIN("小包码", 0),
    /**
     * 大包不使用了
     * 大包码
     */
    MAX("大包码", 1),
    /**
     * "卷包菲票"
     */
    CLOTH_PRINT("卷包菲票", 2),

    /**
     * 补裁菲票
     */
    REPAIR_PRINT("补裁菲票", 3);


    private final String code;
    private final Integer value;

    CropPrintType(String code, Integer value) {
        this.code = code;
        this.value = value;
    }


    public static String getNameByCode(Integer value) {
        CropPrintType[] values = values();

        for (CropPrintType cropStatus : values) {
            if (cropStatus.getValue().equals(value)) {
                return cropStatus.getCode();
            }
        }
        return null;
    }
    public String getCode() {
        return code;
    }

    public Integer getValue() {
        return value;
    }
}
