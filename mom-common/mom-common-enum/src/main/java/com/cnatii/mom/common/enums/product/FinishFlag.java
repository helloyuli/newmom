package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 完成标志(0-未完成,1-已完成)
 *
 * @author WangY
 * @date 2024/10/17
 */
@Getter
public enum FinishFlag implements EnumMessage {


    /**
     * 未完成
     */
    UN_FINISH("未完成", 0),
    /**
     * Return lend type.
     */
    FINISH("已完成", 1)
    ;

    private final Integer code;
    private final String name;

    FinishFlag(String name, Integer code) {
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
        FinishFlag[] values = values();

        for (FinishFlag finishFlag : values) {
            if (finishFlag.getCode().equals(code)) {
                return finishFlag.getName();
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
