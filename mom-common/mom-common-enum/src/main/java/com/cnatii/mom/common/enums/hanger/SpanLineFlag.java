package com.cnatii.mom.common.enums.hanger;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Data;
import lombok.Getter;

/**
 * 是否为跨线站位标志(0-非跨线,1-跨线)
 *
 * @author wangy
 * @date 2024/01/31
 */
@Getter
public enum SpanLineFlag implements EnumMessage {

    /**
     * 非跨线
     */
    UN_SPAN_LINE("非跨线", 0),

    /**
     * 跨线
     */
    SPAN_LINE("跨线", 1);

    /**
     * 代码
     */
    private final Integer code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    SpanLineFlag(String name, Integer code) {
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
        SpanLineFlag[] values = values();

        for (SpanLineFlag data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    /**
     * 获取值
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 构建代码
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 构建名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }

}
