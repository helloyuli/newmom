package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 产前会流程类型
 *
 * @author WangY
 * @date 2024/12/12
 */
@Getter
public enum PrePlanProcessType implements EnumMessage {

    /**
     * 待检查
     */
    PRE_PLAN_BEFORE("产前会前", 2),
    PRE_PLAN("产前会", 3),;
    /**
     * 名称
     */
    private final String name;
    /**
     * 代码
     */
    private final Integer code;

    /**
     * 预计划检查类型
     *
     * @param name 名称
     * @param code 代码
     */
    PrePlanProcessType(String name, Integer code) {
        this.name = name;
        this.code = code;
    }


    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Integer code) {
        PrePlanProcessType[] values = values();

        for (PrePlanProcessType data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }


    /**
     * 获取价值
     *
     * @return {@link String }
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 构建代码
     *
     * @return {@link String }
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 构建名称
     *
     * @return {@link String }
     */
    @Override
    public String buildName() {
        return this.name;
    }


}
