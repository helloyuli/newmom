package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 领用类型
 *
 * @author WangY
 * @date 2024 /08/28
 */
@Getter
public enum ReceiveType implements EnumMessage {

    /**
     * Machine model receive type.
     */
    MACHINE_MODEL("自动机模板", "machine_model"),
    /**
     * Model receive type.
     */
    MODEL("平车模板", "model"),

    /**
     * 花样机模板
     */
    PATTERN_MODEL("花样机模板", "pattern_model"),

    /**
     * 花样机模板
     */
    OTHER_MODEL("其他模板", "other_model"),
    ;

    private final String code;
    private final String name;


    ReceiveType(String name, String code) {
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
        ReceiveType[] values = values();

        for (ReceiveType receiveType : values) {
            if (receiveType.getCode().equals(code)) {
                return receiveType.getName();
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
