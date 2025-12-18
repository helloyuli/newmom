package com.cnatii.mom.common.enums.pdm;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 款式确认类型
 * 确认类型(1-款式 2-细码 3-尺寸 4-bom详情 5-印绣花  6-充绒)
 */
@Getter
public enum ModelConfirmType implements EnumMessage {


    /**
     * Model model confirm type.
     */
//在库、入库
    MODEL("款式", 1),
    /**
     * Model detail size model confirm type.
     */
    MODEL_DETAIL_SIZE("细码", 2),
    /**
     * Size group model confirm type.
     */
    SIZE_GROUP("尺寸", 3),
    /**
     * Bom model confirm type.
     */
    BOM("bom详情", 4),
    /**
     * Model print embroidery model confirm type.
     */
    MODEL_PRINT_EMBROIDERY("印绣花", 5),
    /**
     * Model plush filling model confirm type.
     */
    MODEL_PLUSH_FILLING("充绒", 6);
    private final Integer code;
    private final String name;

    ModelConfirmType(String name, Integer code) {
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
        ModelConfirmType[] values = values();

        for (ModelConfirmType data : values) {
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
