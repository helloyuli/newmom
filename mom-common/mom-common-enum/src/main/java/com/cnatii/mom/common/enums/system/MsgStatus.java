package com.cnatii.mom.common.enums.system;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 消息状态
 *
 * @author WangY
 * @date 2024 /06/26
 */
@Getter
public enum MsgStatus implements EnumMessage {

    /**
     * No read msg status.
     */
    NO_READ("未读", 0),
    /**
     * Read msg status.
     */
    READ("已读", 1),
    /**
     * Recall msg status.
     */
    RECALL("撤回", 2),
    /**
     * Sent msg status.
     */
    SENT("已发送", 3);
    private final Integer code;
    private final String name;

    MsgStatus(String name, Integer code) {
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
        MsgStatus[] values = values();

        for (MsgStatus msgType : values) {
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
