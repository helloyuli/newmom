package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 阶段
 *
 * @author WangY
 * @date 2025/03/10
 */
@Getter
public enum Stage implements EnumMessage {

    /**
     * Machine model receive type.
     */
    SEALED_SAMPLE("封样", "66"),
    BULK_PRODUCTION("大货", "06"),
    DAH_YY_SAMPLE("大货样衣", "24"),
    SALES_SAMPLE("销样", "05");

    private final String code;
    private final String name;


    Stage(String name, String code) {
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
        Stage[] values = values();

        for (Stage data : values) {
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
