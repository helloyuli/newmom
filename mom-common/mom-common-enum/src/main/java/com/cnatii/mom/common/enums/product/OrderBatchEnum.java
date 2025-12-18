package com.cnatii.mom.common.enums.product;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 订单
 *
 * @author WangY
 * @date 2024/06/29
 */
@Getter
public enum OrderBatchEnum implements EnumMessage {

    ADVANCE_ORDER("预下单", "YXD",1),
    INITIAL_ORDER("初始订单", "CSDD",2),
    FINAL_ORDER("最终订单", "40", 3),
    OFFICIAL_ORDER("正式订单", "ZSDD",4),
    FILA_PREPARE_MATERIAL_ORDER("斐乐备料订单", "FLBLDD", -1)
    ;

    /**
     * 代码
     */
    private final String code;
    /**
     * 名称
     */
    private final String name;

    /**
     * 排序
     */
    private final Integer sort;
    /**
     * 订单工厂
     *
     * @param name 名称
     * @param code 代码
     */
    OrderBatchEnum(String name, String code, Integer sort) {
        this.code = code;
        this.name = name;
        this.sort = sort;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(String code) {
        OrderBatchEnum[] values = values();

        for (OrderBatchEnum orderFactory : values) {
            if (orderFactory.getCode().equals(code)) {
                return orderFactory.getName();
            }
        }
        return null;
    }
    public static Integer getSortByName(String name) {
        if (StrUtil.isBlank(name)) {
            return 0;
        }
        OrderBatchEnum[] values = values();
        for (OrderBatchEnum orderBatchEnum : values) {
            if (orderBatchEnum.getName().equals(name)) {
                return orderBatchEnum.getSort();
            }
        }
        return 0;
    }


    /**
     * 获取code
     *
     * @return {@link String }
     */
    @Override
    public String getValue() {
        return this.code;
    }

    /**
     * 目前不用
     *
     * @return {@link String }
     */
    @Override
    public String buildCode() {
        return this.code;
    }

    /**
     * 目前不用
     *
     * @return {@link String }
     */

    @Override
    public String buildName() {
        return this.name;
    }
}
