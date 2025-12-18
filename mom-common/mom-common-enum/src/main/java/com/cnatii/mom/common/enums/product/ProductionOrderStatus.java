package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 生产订单状态
 *
 * @author WangY
 * @date 2025/06/23
 */
@Getter
public enum ProductionOrderStatus implements EnumMessage {

    /**
     * 准备生产
     */
    READY_PRODUCTION("准备生产", 0),

    /**
     * 生产中
     */
    PRODUCTION("生产中", 1),

    /**
     * 生产完成
     */
    FINISH_PRODUCTION("生产完成", 2);

    /**
     * 代码
     */
    private final Integer code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造函数
     *
     * @param name 名称
     * @param code 代码
     */
    ProductionOrderStatus(String name, Integer code) {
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
        ProductionOrderStatus[] values = values();

        for (ProductionOrderStatus data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }


    /**
     * 获取枚举值
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 构建枚举值
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 构建枚举名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
