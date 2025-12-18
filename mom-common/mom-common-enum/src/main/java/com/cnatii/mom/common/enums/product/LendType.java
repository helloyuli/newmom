package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 借出类型
 *
 * @author WangY
 * @date 2024 /08/28
 */
@Getter
public enum LendType implements EnumMessage {


    /**
     * Lend lend type.
     */
    LEND("出借", 0),
    /**
     * Return lend type.
     */
    RETURN("归还", 1)
    ;

    private final Integer code;
    private final String name;

    LendType(String name, Integer code) {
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
        LendType[] values = values();

        for (LendType lineType : values) {
            if (lineType.getCode().equals(code)) {
                return lineType.getName();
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
