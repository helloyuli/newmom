package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 童装 mes尺寸枚举
 *

 */
@Getter
public enum TzMesSizeEnum implements EnumMessage {

    SIZE01("SIZE01", "F"),
    SIZE02("SIZE02", "80"),
    SIZE03("SIZE03", "90"),
    SIZE04("SIZE04", "100"),
    SIZE05("SIZE05", "101"),
    SIZE06("SIZE06", "105"),
    SIZE07("SIZE07", "110"),
    SIZE08("SIZE08", "120"),
    SIZE09("SIZE09", "130"),
    SIZE10("SIZE10", "140"),
    SIZE11("SIZE11", "150"),
    SIZE12("SIZE12", "155"),
    SIZE13("SIZE13", "160"),
    SIZE14("SIZE14", "165"),
    SIZE15("SIZE15", "170"),
    SIZE16("SIZE16", "175"),
    SIZE17("SIZE17", "180"),
    SIZE18("SIZE18", "185"),
    SIZE19("SIZE19", "190");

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
    TzMesSizeEnum(String name, String code) {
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
        TzMesSizeEnum[] values = values();

        for (TzMesSizeEnum materialType : values) {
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
        TzMesSizeEnum[] values = values();

        for (TzMesSizeEnum materialType : values) {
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
