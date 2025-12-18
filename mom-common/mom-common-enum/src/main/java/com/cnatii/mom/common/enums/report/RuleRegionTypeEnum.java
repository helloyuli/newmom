package com.cnatii.mom.common.enums.report;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 工厂数据看板规则-区域枚举
 */
@Getter
public enum RuleRegionTypeEnum implements EnumMessage {

    /**
     * Year data rule region type enum.
     */
    YEAR_DATA("本年度数据", 1),
    /**
     * Quarter data rule region type enum.
     */
    QUARTER_DATA("季度数据", 2),
    /**
     * Monitor data rule region type enum.
     */
    MONITOR_DATA("数据监控", 3),
    /**
     * Today overview rule region type enum.
     */
    TODAY_OVERVIEW("今日概览", 4);


    private final Integer code;
    private final String name;

    RuleRegionTypeEnum(String name, Integer code) {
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
        RuleRegionTypeEnum[] values = values();

        for (RuleRegionTypeEnum cropPlanStatus : values) {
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
