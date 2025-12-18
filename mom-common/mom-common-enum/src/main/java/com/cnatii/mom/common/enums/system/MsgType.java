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
public enum MsgType implements EnumMessage {

    /**
     * Notice msg type.
     */
    NOTICE("通知", 0),
    /**
     * Warning msg type.
     */
    WARNING("预警", 1),
    /**
     * Talk msg type.
     */
    TALK("互动", 2),;
    private final Integer code;
    private final String name;

    MsgType(String name, Integer code) {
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
        MsgType[] values = values();

        for (MsgType msgType : values) {
            if (msgType.getCode().equals(code)) {
                return msgType.getName();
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
