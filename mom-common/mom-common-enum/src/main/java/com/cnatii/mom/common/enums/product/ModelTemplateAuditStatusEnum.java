package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 模板审核状态枚举(0-待审核 1-审核中 2-审核通过 3-审核驳回)
 *
 * @author hucj
 * @date 2025/11/25
 */
@Getter
public enum ModelTemplateAuditStatusEnum implements EnumMessage {

    /**
     * 待审核
     */
    PENDING("待审核", 0),

    /**
     * 审核中
     */
    IN_REVIEW("审核中", 1),

    /**
     * 审核通过
     */
    APPROVED("审核通过", 2),

    /**
     * 审核驳回
     */
    REJECTED("审核驳回", 3);

    private final Integer code;
    private final String name;

    ModelTemplateAuditStatusEnum(String name, Integer code) {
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
        ModelTemplateAuditStatusEnum[] values = values();

        for (ModelTemplateAuditStatusEnum value : values) {
            if (value.getCode().equals(code)) {
                return value.getName();
            }
        }
        return null;
    }

    /**
     * 根据code获取枚举
     *
     * @param code 代码
     * @return {@link ModelTemplateAuditStatusEnum}
     */
    public static ModelTemplateAuditStatusEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }

        for (ModelTemplateAuditStatusEnum value : values()) {
            if (value.getCode().equals(code)) {
                return value;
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