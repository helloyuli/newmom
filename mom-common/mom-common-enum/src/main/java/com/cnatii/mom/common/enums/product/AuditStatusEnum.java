package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 审核状态(0-待审核,1-审核中,2-已审核,3-已驳回)
 *
 * @author WangY
 * @date 2024/10/25
 */
@Getter
public enum AuditStatusEnum implements EnumMessage {

    /**
     * 通过
     */
    PENDING("待审核", 0),
    /**
     * 驳回
     */
    REJECTED("审核中", 1),
    /**
     * 已审核
     */
    APPROVED("已审核", 2),
    /**
     * 已驳回
     */
    REJECT("已驳回", 3);

    private final Integer code;
    private final String name;

    AuditStatusEnum(String name, Integer code) {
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
        AuditStatusEnum[] values = values();

        for (AuditStatusEnum value : values) {
            if (value.getCode().equals(code)) {
                return value.getName();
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
