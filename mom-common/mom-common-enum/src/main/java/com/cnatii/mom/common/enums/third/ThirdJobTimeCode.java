package com.cnatii.mom.common.enums.third;

import lombok.Getter;

/**
 * @author zhuangwj
 * @date 2023/11/22
 */
@Getter
public enum ThirdJobTimeCode {
    /**
     * 枚举值
     */
    SYNCWAGEROUTE("WageRoute", "同步工序"),
    MATINGSTATISTICBYWORK("MatingStatisticByWork", "配套线外报工"),
    MATINGSTATISTICBYCJ("MatingStatisticByCJ", "裁剪报工"),
    MATINGSTATISTICBYDISPATCH("MatingStatisticByDispatch", "配套外发"),
    DELIVERYSTATISTICANALYSIS("DeliveryStatisticAnalysis", "配送统计"),
    MATINGSTATISTICANALYSIS("MatingStatisticAnalysis", "配套统计"),
    TAHANGERWORKDETAILSYNC("TaHangerWorkDetailSync", "同步同安吊挂产量数据"),
    TAHANGERWORKDETAILSUMMARIZE("TaHangerWorkDetailSummarize", "汇总同安吊挂产量数据");

    /**
     * 枚举值
     */
    private final String code;

    /**
     * 枚举值
     */
    private final String value;

    /**
     * 构造方法
     *
     * @param code  枚举值
     * @param value 枚举值
     */
    ThirdJobTimeCode(String code, String value) {
        this.code = code;
        this.value = value;
    }

}
