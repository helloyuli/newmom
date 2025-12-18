package com.cnatii.mom.common.enums.crop;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 质量类型代码
 *
 * @author WangY
 * @date 2025/03/22
 */
@Getter
public enum QualityTypeCode implements EnumMessage {

    /**
     * Analysis time compute column.
     */
    CLOTHING_CHECK("yyzj", "样衣质检"),
    /**
     * Analysis time compute column.
     */
    CROP_CP("cp", "裁片验片"),
    /**
     * Analysis time compute column.
     */
    CROP_YXH("yxh", "印绣花验片"),
    /**
     * Analysis time compute column.
     */
    CROP_CHECK("dgzj", "吊挂质检");
    private final String code;
    private final String name;

    QualityTypeCode(String code, String name) {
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
        QualityTypeCode[] values = values();

        for (QualityTypeCode qualityTypeCode : values) {
            if (qualityTypeCode.getCode().equals(code)) {
                return qualityTypeCode.getName();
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
