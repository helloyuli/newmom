package com.cnatii.mom.common.enums.hanger;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 产线类型(1-线内,2-线外)
 *
 * @author WangY
 * @date 2023/11/28
 */
@Getter
public enum LineType implements EnumMessage {

    /**
     * 线内
     */
    IN_LINE("线内", 1),

    /**
     * 线外
     */
    OUT_LINE("线外", 2);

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
    LineType(String name, Integer code) {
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
        LineType[] values = values();

        for (LineType data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    public Byte getByteCode(){
        return this.code.byteValue();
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
     * 获取名称
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
