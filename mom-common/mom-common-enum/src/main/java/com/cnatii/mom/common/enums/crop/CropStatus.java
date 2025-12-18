package com.cnatii.mom.common.enums.crop;

import com.cnatii.mom.common.enums.wms.OutType;
import lombok.Getter;

/**
 * 裁剪状态
 *
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum CropStatus {
    /**
     * 待裁剪
     */
    WAITCROP("待裁剪", 0),

    /**
     * 已裁剪
     */
    ONCROP("已裁剪", 1),

    /**
     * 部分裁剪
     */
    PARTCROP("部分裁剪", 2);

    /**
     * 状态码
     */
    private final String code;

    /**
     * 状态值
     */
    private final Integer value;

    /**
     * 构造方法
     *
     * @param code 状态码
     * @param value 状态值
     */
    CropStatus(String code, Integer value) {
        this.code = code;
        this.value = value;
    }

    /**
     * 根据状态码获取状态值
     *
     * @param value 状态码
     * @return 状态值
     */
    public static String getNameByCode(Integer value) {
        CropStatus[] values = values();

        for (CropStatus cropStatus : values) {
            if (cropStatus.getValue().equals(value)) {
                return cropStatus.getCode();
            }
        }
        return null;
    }


    /**
     * 获取代码
     *
     * @return {@link String }
     */
    public String getCode() {
        return code;
    }

    /**
     * 获取值
     *
     * @return {@link Integer }
     */
    public Integer getValue() {
        return value;
    }
}
