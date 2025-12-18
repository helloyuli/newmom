package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 模板申请类型枚举  0:大货申请 1:研发申请 2:补充申请
 *
 * @author lfh
 * @date 2024 /05/10 15:30
 */
@Getter
public enum TemplateApplyStatusEnum implements EnumMessage {

    /**
     * Bulk application template apply status enum.
     */
    BULK_APPLICATION("大货申请", 0),
    /**
     * Research application template apply status enum.
     */
    RESEARCH_APPLICATION("研发申请", 1),
    /**
     * Supplementary application template apply status enum.
     */
    SUPPLEMENTARY_APPLICATION("补充申请", 2),
    /**
     *  Prenatal application template application status enumeration
     */
    PRENATAL_APPLICATION("产前申请", 3),
    /**
     *  Template for Sample Return Application - Enumeration of Application Status
     */
    SAMPLE_RETURN_APPLICATION("销样申请", 4);
    private final Integer code;
    private final String name;

    TemplateApplyStatusEnum(String name, Integer code) {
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
        TemplateApplyStatusEnum[] values = values();

        for (TemplateApplyStatusEnum data : values) {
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
