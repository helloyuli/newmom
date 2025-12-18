package com.cnatii.mom.common.enums.report;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * @author zhuangwj
 * @date 2023/11/29
 * 0，无工序，1有工序，11裁剪*
 */
@Getter
public enum WorkshopType implements EnumMessage {

    /**
     * 工段
     */
    WORKSHOP("工段", 0),
    /**
     * 工序
     */
    PROCESS("工序", 1);

    /**
     * 代码
     */
    private final Integer code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造
     *
     * @param name 名称
     * @param code 代码
     */
    WorkshopType(String name, Integer code) {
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
        WorkshopType[] values = values();

        for (WorkshopType cropPlanStatus : values) {
            if (cropPlanStatus.getCode().equals(code)) {
                return cropPlanStatus.getName();
            }
        }
        return null;
    }

    /**
     * 获取值
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return null;
    }

    /**
     * 获取代码
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 获取名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return String.valueOf(this.name);
    }
}
