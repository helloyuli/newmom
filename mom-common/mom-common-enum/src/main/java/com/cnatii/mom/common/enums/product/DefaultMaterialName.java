package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 默认的面料名称
 *
 * @author WangY
 * @date 2024 /08/02
 */
@Getter
public enum DefaultMaterialName implements EnumMessage {
    /**
     * Main default material name.
     */
    MAIN("棉", "cotton"),
    /**
     * Yu default material name.
     */
    YU("羽", "feather"),
    /**
     * Chen default material name.
     */
    CHEN("衬", "accentuate"),
    /**
     * Rong default material name.
     */
    RONG("绒", "velvet"),
    /**
     * Pu default material name.
     */
    PU("朴", "plain");
    private final String code;
    private final String name;

    DefaultMaterialName(String name, String code) {
        this.code = code;
        this.name = name;
    }

    @Override
    public String getValue() {
        return null;
    }

    public String buildCode() {
        return this.code;
    }

    public String buildName() {
        return this.name;
    }

    /**
     * Gets name by code.
     *
     * @param code the code
     * @return the name by code
     */
    public static String getNameByCode(String code) {
        for (DefaultMaterialName defaultMaterialName : DefaultMaterialName.values()) {
            if (defaultMaterialName.code.equals(code)) {
                return defaultMaterialName.name;
            }
        }
        return null;
    }
}
