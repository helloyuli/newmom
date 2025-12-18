package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 计算列
 *
 * @author WangY
 * @date 2024 /07/25
 */
@Getter
public enum ComputeColumn implements EnumMessage {

    /**
     * Analysis time compute column.
     */
    ANALYSIS_TIME("analysisTime", "基准时间"),
    /**
     * Abnormal time compute column.
     */
    ABNORMAL_TIME("abnormalTime", "异常时间"),
    /**
     * Time allowance compute column.
     */
    TIME_ALLOWANCE("timeAllowance", "款宽放"),
    /**
     * Process level compute column.
     */
    PROCESS_LEVEL("processLevel", "工序等级"),
    /**
     * Order coefficient compute column.
     */
    ORDER_COEFFICIENT("orderCoefficient", "订单系数"),
    /**
     * Second stand price compute column.
     */
    SECOND_STAND_PRICE("secondStandPrice", "秒标准工价"),
    /**
     * Abnormal price compute column.
     */
    ABNORMAL_PRICE("abnormalPrice", "异常单价"),
    /**
     * Stand time compute column.
     */
    STAND_TIME("standTime", "标准时间"),
    /**
     * Measure time compute column.
     */
    MEASURE_TIME("measureTime", "测定时间"),
    /**
     * Wages compute column.
     */
    WAGES("wages", "工价");
    private final String code;
    private final String name;

    ComputeColumn(String code, String name) {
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
        ComputeColumn[] values = values();

        for (ComputeColumn cropPlanStatus : values) {
            if (cropPlanStatus.getCode().equals(code)) {
                return cropPlanStatus.getName();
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
