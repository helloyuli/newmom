
package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 产前会任务 类型枚举
 *
 * @author WangY
 * @date 2024/10/25
 */
@Getter
public enum TaskTypeEnum implements EnumMessage {

    /**
     * 封样
     */
    FY("封样", 0),

    /**
     * 产前样
     */
    CCY("产前样", 1);

    private final Integer code;
    private final String name;

    TaskTypeEnum(String name, Integer code) {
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
        TaskTypeEnum[] values = values();

        for (TaskTypeEnum value : values) {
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
