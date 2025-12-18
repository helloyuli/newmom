package com.cnatii.mom.common.enums.crop;

import lombok.Getter;

/**
 * 裁片出入库类型
 *
 * @author csy
 * @date 2023/09/13
 */
@Getter
public enum SupermarketInOutType {
    /**
     * 出库
     */
    OUT("出库", 0),

    /**
     * 入库
     */
    IN("入库", 1);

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
    SupermarketInOutType(String name, Integer code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link Integer}
     */
    public static String getNameByCode(Integer code) {
        SupermarketInOutType[] values = values();

        for (SupermarketInOutType areaLevel : values) {
            if (areaLevel.getCode().equals(code)) {
                return areaLevel.getName();
            }
        }
        return null;
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    public String getName() {
        return name;
    }

    /**
     * 获取代码
     *
     * @return {@link Integer}
     */
    public Integer getCode() {
        return code;
    }
}
