package com.cnatii.mom.common.enums.hanger;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 转款效率指定时间表 (0-选择时间范围，1-单选天)
 *
 * @author lifuhao
 * @date 2024 /08/19
 */
@Getter
public enum TransferEfficiencyTime implements EnumMessage {


    /**
     * Range transfer efficiency time.
     */
    RANGE("选择时间范围", 0),
    /**
     * Day transfer efficiency time.
     */
    DAY("单选天", 1);
    private final Integer code;
    private final String name;

    TransferEfficiencyTime(String name, Integer code) {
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
        TransferEfficiencyTime[] values = values();

        for (TransferEfficiencyTime data : values) {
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
