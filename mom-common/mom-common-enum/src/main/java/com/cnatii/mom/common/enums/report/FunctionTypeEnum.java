package com.cnatii.mom.common.enums.report;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 工厂数据看板规则-区域枚举
 */
@Getter
public enum FunctionTypeEnum implements EnumMessage {

    /**
     * 功能
     */
    FUNCTION("功能", 0),
    /**
     * 报表
     */
    REPORT("报表", 1);


    private final Integer code;
    private final String name;

    FunctionTypeEnum(String name, Integer code) {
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
        FunctionTypeEnum[] values = values();

        for (FunctionTypeEnum cropPlanStatus : values) {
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
