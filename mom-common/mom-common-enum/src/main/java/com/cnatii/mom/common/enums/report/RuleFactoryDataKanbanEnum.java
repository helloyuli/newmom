package com.cnatii.mom.common.enums.report;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 工厂数据看板规则枚举
 */
@Getter
public enum RuleFactoryDataKanbanEnum implements EnumMessage {

    /**
     * 本年度数据
     */
    SUMMARY_ORDER_NUM("累计接单数量", 101),
    /**
     * Summary delivery num rule factory data kanban enum.
     */
    YEAR_SUMMARY_DELIVERY_NUM("年累计交货数量", 102),
    /**
     * Year target num rule factory data kanban enum.
     */
    YEAR_TARGET_NUM("年目标交货量", 103),
    /**
     * Delivery complete efficiency rule factory data kanban enum.
     */
    DELIVERY_COMPLETE_EFFICIENCY("交货达成率", 104),

    /**
     * 季度数据
     */
    QUARTER_ORDER_COMPLETE_NUM("季度订单完成数", 201),
    /**
     * Relevant date delivery num rule factory data kanban enum.
     */
    RELEVANT_DATE_DELIVERY_NUM("同期交货量", 202),
    /**
     * Relevant date increase rule factory data kanban enum.
     */
    RELEVANT_DATE_INCREASE("同比增长", 203),
    /**
     * Chain base increase rule factory data kanban enum.
     */
    CHAIN_BASE_INCREASE("环比增长", 204),
    /**
     * Quarter brand complete rule factory data kanban enum.
     */
    QUARTER_BRAND_COMPLETE("季度品牌完成情况总览", 205),

    /**
     * 季度
     */
    QUARTER_CODE("季度", 206),

    /**
     * 数据监控
     */
    ORDER_COMPLETE_TOAL("订单总完成数量", 301),
    /**
     * Today worker num rule factory data kanban enum.
     */
    TODAY_WORKER_NUM("今日生产人数", 302),
    /**
     * Year punctual deliver rule factory data kanban enum.
     */
    YEAR_PUNCTUAL_DELIVER("年准时交付率", 303),
    /**
     * Month punctual deliver rule factory data kanban enum.
     */
    QUARTER_PUNCTUAL_DELIVER("季度准时交付率", 304),
    /**
     * Year inspect num rule factory data kanban enum.
     */
    YEAR_INSPECT_NUM("年检验数", 305),


    /**
     * Month inspect num rule factory data kanban enum.
     */
    MONTH_INSPECT_NUM("月检验数", 306),
    /**
     * Month inspect pass num rule factory data kanban enum.
     */
    MONTH_INSPECT_PASS_NUM("月检验合格数", 307),
    /**
     * Quarter brand monitor rule factory data kanban enum.
     */
    QUARTER_BRAND_MONITOR("季度品牌监控", 308),


    /**
     * Month inspect num rule factory data kanban enum.
     */
    YEAR_INSPECT_PASS_NUM("年检验合格数", 309),

    /**
     * 今日概览
     */
    PRODUCE_QUALITY_ANALYSIS("生产质量分析", 401);

    private final Integer code;
    private final String name;

    RuleFactoryDataKanbanEnum(String name, Integer code) {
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
        RuleFactoryDataKanbanEnum[] values = values();

        for (RuleFactoryDataKanbanEnum cropPlanStatus : values) {
            if (cropPlanStatus.getCode().equals(code)) {
                return cropPlanStatus.getName();
            }
        }
        return null;
    }


    @Override
    public String getValue() {
        return null;
    }

    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    @Override
    public String buildName() {
        return String.valueOf(this.name);
    }
}
