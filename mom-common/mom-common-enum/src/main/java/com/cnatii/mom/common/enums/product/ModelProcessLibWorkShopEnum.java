package com.cnatii.mom.common.enums.product;

import lombok.Getter;

/**
 * @author hcy
 */
@Getter
public enum ModelProcessLibWorkShopEnum {
    /**
     * 模型工艺库车间枚举
     */
    CROPPING("裁剪", "CJ"),
    SEWING("车缝", "CF"),
    PACKAGE("包装", "BZ");

    /**
     * name
     */
    private final String name;

    /**
     * code
     */
    private final String code;

    /**
     * 构造方法
     *
     * @param name name
     * @param code code
     */
    ModelProcessLibWorkShopEnum(String name, String code) {
        this.name = name;
        this.code = code;
    }
}
