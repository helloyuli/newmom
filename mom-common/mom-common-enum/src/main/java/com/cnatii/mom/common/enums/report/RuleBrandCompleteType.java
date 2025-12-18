package com.cnatii.mom.common.enums.report;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 品牌完成情况总览-汇总类型
 */
@Getter
public enum RuleBrandCompleteType implements EnumMessage {

    /**
     * Material matching rule brand complete type.
     */
    MATERIAL_MATCHING("材料配套", 0),
    /**
     * Crop complete rule brand complete type.
     */
    CROP_COMPLETE("裁剪完成", 1),
    /**
     * Sewing complete rule brand complete type.
     */
    SEWING_COMPLETE("车缝完成", 2);


    private final Integer code;
    private final String name;

    RuleBrandCompleteType(String name, Integer code) {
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
        RuleBrandCompleteType[] values = values();

        for (RuleBrandCompleteType cropPlanStatus : values) {
            if (cropPlanStatus.getCode().equals(code)) {
                return cropPlanStatus.getName();
            }
        }
        return null;
    }


    @Override
    public String getValue() {
        return null;
    }

    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    @Override
    public String buildName() {
        return String.valueOf(this.name);
    }
}
