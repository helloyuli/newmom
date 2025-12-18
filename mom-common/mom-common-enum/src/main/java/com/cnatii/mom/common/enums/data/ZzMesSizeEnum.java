package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 赞助mes尺寸枚举
 *

 */
@Getter
public enum ZzMesSizeEnum implements EnumMessage {


    SIZE01("SIZE01", "F"),
    SIZE02("SIZE02", "10XS"),
    SIZE03("SIZE03", "9XS"),
    SIZE04("SIZE04", "8XS"),
    SIZE05("SIZE05", "7XS"),
    SIZE06("SIZE06", "6XS"),
    SIZE07("SIZE07", "5XS"),
    SIZE08("SIZE08", "4XS"),
    SIZE09("SIZE09", "3XS"),
    SIZE10("SIZE10", "XXS"),
    SIZE11("SIZE11", "XS"),
    SIZE12("SIZE12", "S"),
    SIZE13("SIZE13", "M"),
    SIZE14("SIZE14", "L"),
    SIZE15("SIZE15", "XL"),
    SIZE16("SIZE16", "2XL"),
    SIZE17("SIZE17", "3XL"),
    SIZE18("SIZE18", "4XL"),
    SIZE19("SIZE19", "5Xl"),
    SIZE20("SIZE20", "6XL"),
    SIZE21("SIZE21", "7XL"),
    SIZE22("SIZE22", "8XL"),
    SIZE23("SIZE23", "9XL"),
    SIZE24("SIZE24", "10XL"),
    SIZE25("SIZE25", "11XL"),
    SIZE26("SIZE26", "12XL"),
    SIZE27("SIZE27", "13XL"),
    SIZE28("SIZE28", "14XL"),
    SIZE29("SIZE29", "15XL"),
    SIZE30("SIZE30", "YS"),
    SIZE31("SIZE31", "YM"),
    SIZE32("SIZE32", "YL");

    /**
     * 尺码
     */
    private final String code;

    /**
     * 赞助mes尺码
     */
    private final String name;

    /**
     * 构造函数
     *
     * @param name 名称
     * @param code 代码
     */
    ZzMesSizeEnum(String name, String code) {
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
        ZzMesSizeEnum[] values = values();

        for (ZzMesSizeEnum materialType : values) {
            if (materialType.getCode().equals(code)) {
                return materialType.getName();
            }
        }
        return null;
    }


    /**
     * 通过code返回Name
     *
     * @param name name
     * @return {@link String}
     */
    public static String getCodeByName(String name) {
        ZzMesSizeEnum[] values = values();

        for (ZzMesSizeEnum materialType : values) {
            if (materialType.getName().equals(name)) {
                return materialType.getCode();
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
