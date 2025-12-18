package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 默认针布类别
 *
 * @author WangY
 * @date 2024/05/30
 */
@Getter
public enum DefaultClothingType implements EnumMessage {

    /**
     * 车缝
     */
    CF("车缝", "CF"),
    /**
     * 合缝
     * */
    HF("合缝", "HF");

    /**
     * 代码
     */
    private final String code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造函数
     * @param name
     * @param code
     */
    DefaultClothingType(String name, String code) {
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
        DefaultClothingType[] values = values();

        for (DefaultClothingType defaultClothingType : values) {
            if (defaultClothingType.getCode().equals(code)) {
                return defaultClothingType.getName();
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
        return this.code;
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return this.code;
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
