package com.cnatii.mom.common.enums.report;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 套装枚举
 *
 * @author WangY
 * @date 2024/10/15
 */
@Getter
public enum Suit implements EnumMessage {


    /**
     * 内
     */
    INSIDE("内", "inside"),
    /**
     * 外
     */
    OUTSIDE("外", "outside"),
    UP("上", "up"),
    DOWN("下", "down");
    private final String code;
    private final String name;

    Suit(String name, String code) {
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
        Suit[] values = values();

        for (Suit suit : values) {
            if (suit.getCode().equals(code)) {
                return suit.getName();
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
