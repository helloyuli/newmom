package com.cnatii.mom.common.enums.system;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 系统文件节点
 *
 * @author WangY
 * @date 2024 /07/04
 */
@Getter
public enum SystemFileNode implements EnumMessage {

    /**
     * Message system file node.
     */
    MESSAGE("消息", "message");
    private final String code;
    private final String name;

    SystemFileNode(String name, String code) {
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
        SystemFileNode[] values = values();

        for (SystemFileNode msgType : values) {
            if (msgType.getCode().equals(code)) {
                return msgType.getName();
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
