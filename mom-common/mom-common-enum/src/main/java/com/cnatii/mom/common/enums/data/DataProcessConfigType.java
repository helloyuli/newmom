package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 扫描码类型
 *
 * @author csy
 * @date 2023/09/13
 */
@Getter
public enum DataProcessConfigType implements EnumMessage {

    /**
     * 确认开发订单
     */
    DEVELOP_ORDER("确认开发订单", "001"),
    /**
     * 版师打版
     */
    PATTERN_MAKER("版师打版", "002"),
    /**
     * 排唛架
     */
    MARKER("排唛架", "003"),
    /**
     * 物料配套
     */
    MATING("物料配套", "004"),
    /**
     * 裁剪
     */
    CROP("裁剪", "005"),
    /**
     * 生产齐套
     */
    KITTING("生产齐套", "006"),
    /**
     * 缝制
     */
    SEWING("缝制", "007"),
    /**
     * 签收
     */
    SIGN_FOR("签收", "008");

    private final String code;
    private final String name;

    DataProcessConfigType(String name, String code) {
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
        DataProcessConfigType[] values = values();

        for (DataProcessConfigType areaLevel : values) {
            if (areaLevel.getCode().equals(code)) {
                return areaLevel.getName();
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
