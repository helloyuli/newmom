package com.cnatii.mom.common.enums.system;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 时间间隔
 *
 * @author WangY
 * @date 2024 /08/07
 */
@Getter
public enum TimeSpace implements EnumMessage {


    /**
     * Hour time space.
     */
    HOUR("小时", "hour"),
    /**
     * Day time space.
     */
    DAY("天", "day");
    private final String code;
    private final String name;

    TimeSpace(String name, String code) {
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
        TimeSpace[] values = values();

        for (TimeSpace timeSpace : values) {
            if (timeSpace.getCode().equals(code)) {
                return timeSpace.getName();
            }
        }
        return null;
    }

    @Override
    public String getValue() {
        return this.code;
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
