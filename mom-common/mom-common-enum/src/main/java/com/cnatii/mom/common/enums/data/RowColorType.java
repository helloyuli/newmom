package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 数据行颜色枚举
 *
 * @author WangY
 * @date 2025/04/19
 */
@Getter
public enum RowColorType implements EnumMessage {


    /**
     * 红色
     */
    RED("红色", 1),
    /**
     * 绿色
     */
    GREEN("绿色", 2),
    /**
     * 黄色
     */
    YELLOW("黄色", 3),
    /**
     * 白色
     */
    WHITE("白色", 4),
    /**
     * 银色
     */
    SILVER("银色", 5);
    private final Integer code;
    private final String name;

    RowColorType(String name, Integer code) {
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
        RowColorType[] values = values();

        for (RowColorType data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByByteCode(Byte code) {
        RowColorType[] values = values();

        for (RowColorType data : values) {
            if (data.getCode().equals(code.intValue())) {
                return data.getName();
            }
        }
        return null;
    }


    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    public Byte getByteCode(){
        return this.code.byteValue();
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
