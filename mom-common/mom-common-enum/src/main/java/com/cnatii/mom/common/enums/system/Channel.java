package com.cnatii.mom.common.enums.system;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 消息类型
 *
 * @author WangY
 * @date 2024 /06/26
 */
@Getter
public enum Channel implements EnumMessage {

    /**
     * Station mail channel.
     */
    STATION_MAIL("站内信", 1),
    /**
     * Ding talk channel.
     */
    DING_TALK("钉钉", 2),
    /**
     * Mail channel.
     */
    MAIL("邮件", 3);
    private final Integer code;
    private final String name;

    Channel(String name, Integer code) {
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
        Channel[] values = values();

        for (Channel channel : values) {
            if (channel.getCode().equals(code)) {
                return channel.getName();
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
