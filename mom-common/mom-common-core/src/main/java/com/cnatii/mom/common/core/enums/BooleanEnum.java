package com.cnatii.mom.common.core.enums;


/**
 * 布尔枚举
 *
 * @author leon
 * @date 2023/01/10
 */
public enum BooleanEnum {
    /**
     * 是
     */
    YES("是", (byte) 1),
    /**
     * 否
     */
    NO("否", (byte) 0);

    /**
     * 代码
     */
    private final Byte code;
    /**
     * 名称
     */
    private final String name;

    /**
     * 布尔枚举
     *
     * @param name 名称
     * @param code 代码
     */
    BooleanEnum(String name, Byte code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Byte code) {
        BooleanEnum[] values = values();

        for (BooleanEnum booleanEnum : values) {
            if (booleanEnum.getCode().equals(code)) {
                return booleanEnum.getName();
            }
        }
        return null;
    }

    public static String getNameByIntCode(Integer code) {
        BooleanEnum[] values = values();

        for (BooleanEnum booleanEnum : values) {
            if (booleanEnum.getCode().equals(code.byteValue())) {
                return booleanEnum.getName();
            }
        }
        return null;
    }

    /**
     * 获取代码
     *
     * @return {@link Byte }
     */
    public Byte getCode() {
        return code;
    }

    /**
     * 获取int代码
     *
     * @return {@link Integer }
     */
    public Integer getIntCode() {
        return code.intValue();
    }

    /**
     * 获取布尔代码
     *
     * @return {@link Boolean }
     */
    public Boolean getBooleanCode(){
        if (code == 1) {
            return true;
        }
        return false;
    }

    /**
     * 获取姓名
     *
     * @return {@link String }
     */
    public String getName() {
        return name;
    }


}
