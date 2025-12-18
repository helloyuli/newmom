package com.cnatii.mom.common.enums.system;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

@Getter
public enum UmsTopic implements EnumMessage {
    /**
     * 长汀消息通道（邮箱）
     */
    CHANG_TING_EMAIL("长汀邮箱消息通道", "MT202503270006"),
    /**
     * 同安消息通道（邮箱）
     */
    TONG_AN_EMAIL("同安邮箱消息通道", "MT202507180002"),
    /**
     * 钉钉Link消息
     */
    DING_TALK_LINK("钉钉Link消息", "MT202506100003"),
    /**
     * 钉钉Markdown消息
     */
    DING_TALK_MARKDOWN("钉钉Markdown消息", "MT202506100002"),
    /**
     *钉钉文本消息
     */
    DING_TALK_LINK_TEXT("钉钉文本消息", "MT202506100001");
    private final String code;
    private final String name;

    UmsTopic(String name, String code) {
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
        UmsTopic[] values = values();

        for (UmsTopic data : values) {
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
