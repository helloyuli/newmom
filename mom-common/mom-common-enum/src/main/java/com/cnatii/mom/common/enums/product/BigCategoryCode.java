package com.cnatii.mom.common.enums.product;

/**
 * 大类代码
 *
 * @author WangY
 * @date 2024/05/13
 */
public enum BigCategoryCode {
    /**
     * 面料
     */
    FABRIC("面料", "ZF01"),

    /**
     * 辅料
     */
    ACCESSORIES("辅料", "ZF02");

    /**
     * 代码
     */
    private final String code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 大类代码
     *
     * @param name 名称
     * @param code 代码
     */
    BigCategoryCode(String name, String code) {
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
        BigCategoryCode[] values = values();

        for (BigCategoryCode bigCategoryCode : values) {
            if (bigCategoryCode.getCode().equals(code)) {
                return bigCategoryCode.getName();
            }
        }
        return null;
    }

    /**
     * 获取代码
     *
     * @return {@link String}
     */
    public String getCode() {
        return code;
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    public String getName() {
        return name;
    }

}
