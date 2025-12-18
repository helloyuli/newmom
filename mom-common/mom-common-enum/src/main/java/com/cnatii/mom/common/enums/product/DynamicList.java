package com.cnatii.mom.common.enums.product;

import lombok.Getter;

/**
 * 指令单订单列表信息
 *
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum DynamicList {

    /**
     * 订单数量
     */
    ORDERNUMBER("ordernumber", "订单数量"),
    /**
     * 已排数量
     */
    EXITORDER("exitorder", "已排数量"),
    /**
     * 差异数量
     */
    DIFFORDER("difforder", "差异数量"),
    /**
     * 加裁数量
     */
    CUTNUM("cutNum", "加裁数量"),
    /**
     * 培训样数量
     */
    TRAINNUM("trainNum", "培训样数量"),
    /**
     * 补裁数量
     */
    RESTOCKCROP("restockCrop", "补裁数量"),
    /**
     * 合计数量
     */
    SUMNUM("sumNum", "合计数量");

    /**
     * code
     */
    private final String code;

    /**
     * value
     */
    private final String value;

    /**
     * 构造函数
     *
     * @param code code
     * @param value value
     */
    DynamicList(String code, String value) {
        this.code = code;
        this.value = value;
    }

}
