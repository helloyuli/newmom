package com.cnatii.mom.common.enums.hanger;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 检查类型(1-组检，2-总检)
 *
 * @author WangY
 * @date 2025/03/22
 */
@Getter
public enum CheckType implements EnumMessage {


    /**
     * 组件
     */
    GROUP_CHECK("组检", 1),
    /**
     * 总检
     */
    FINAL_CHECK("总检", 2);
    private final Integer code;
    private final String name;

    CheckType(String name, Integer code) {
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
        CheckType[] values = values();

        for (CheckType data : values) {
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
