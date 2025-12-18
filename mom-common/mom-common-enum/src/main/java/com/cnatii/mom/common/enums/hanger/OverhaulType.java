package com.cnatii.mom.common.enums.hanger;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * MQTT消息发送类型
 *
 * @author csy
 * @date 2023 /11/30
 */
@Getter
public enum OverhaulType implements EnumMessage {


    /**
     * Grop overhaul type.
     */
    GROP("组检", 1),
    /**
     * Repair overhaul type.
     */
    REPAIR("返修", 2),
    /**
     * Fin al overhaul type.
     */
    FINAL("终检", 3),
    /**
     * Middle overhaul type.
     */
    MIDDLE("中检", 4),


    ;
    private final Integer code;
    private final String name;

    OverhaulType(String name, Integer code) {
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
        OverhaulType[] values = values();

        for (OverhaulType data : values) {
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
