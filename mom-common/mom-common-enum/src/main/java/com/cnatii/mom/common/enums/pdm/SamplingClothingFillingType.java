package com.cnatii.mom.common.enums.pdm;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 填充类型枚举
 * 根据物料编码判断填充材料类型
 */
@Getter
public enum SamplingClothingFillingType implements EnumMessage {

    /**
     * 羽绒填充类型
     */
    DOWN_FEATHER("羽绒", 0),

    /**
     * 棉填充类型
     */
    COTTON("棉", 1),

    /**
     * 其他填充类型
     */
    OTHER("其他", 2);

    private final Integer code;
    private final String name;

    SamplingClothingFillingType(String name, Integer code) {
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
        SamplingClothingFillingType[] values = values();

        for (SamplingClothingFillingType data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    /**
     * 通过code返回枚举
     *
     * @param code 代码
     * @return {@link SamplingClothingFillingType}
     */
    public static SamplingClothingFillingType getByCode(Integer code) {
        if (code == null) {
            return OTHER;
        }

        SamplingClothingFillingType[] values = values();
        for (SamplingClothingFillingType data : values) {
            if (data.getCode().equals(code)) {
                return data;
            }
        }
        return OTHER;
    }

    /**
     * 根据物料编码判断填充类型
     *
     * @param materialTexture 物料编码
     * @return 填充类型枚举
     */
    public static SamplingClothingFillingType getByMaterialTexture(String materialTexture) {
        if (materialTexture == null || materialTexture.trim().isEmpty()) {
            return OTHER;
        }

        String lowerCode = materialTexture.toLowerCase();

        // 先判断羽绒类型，避免包含"绒"字的其他材料被误判
        if (lowerCode.contains("羽绒") || lowerCode.contains("鸭绒") || lowerCode.contains("鹅绒")) {
            return DOWN_FEATHER;
        }

        // 再判断棉类型
        if (lowerCode.contains("棉") || lowerCode.contains("棉花")) {
            return COTTON;
        }

        // 其他情况归类为其他
        return OTHER;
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