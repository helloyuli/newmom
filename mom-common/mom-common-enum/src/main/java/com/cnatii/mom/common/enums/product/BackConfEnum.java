package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 退回设置
 *
 * @author WangY
 * @date 2024/10/25
 */
@Getter
public enum BackConfEnum implements EnumMessage {


    /**
     * 返回上一审批人
     */
    BACK_BEFORE("返回上一审批人", 1),
    /**
     * 返回创建人
     */
    BACK_START("返回创建人", 2);

    private final Integer code;
    private final String name;

    BackConfEnum(String name, Integer code) {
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
        BackConfEnum[] values = values();

        for (BackConfEnum value : values) {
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
