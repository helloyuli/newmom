package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 公共审核枚举
 *
 * @author WangY
 * @date 2024/10/25
 */
@Getter
public enum AuditEnum implements EnumMessage {

    /**
     * 通过
     */
    PASS("通过", 1),
    /**
     * 驳回
     */
    BACK("驳回", 2);

    private final Integer code;
    private final String name;

    AuditEnum(String name, Integer code) {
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
        AuditEnum[] values = values();

        for (AuditEnum value : values) {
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
