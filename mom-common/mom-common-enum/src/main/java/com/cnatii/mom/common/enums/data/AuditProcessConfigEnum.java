package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 审核流程配置类型枚举
 *
 * @author hcy
 * @date 2025/07/15
 */
@Getter
public enum AuditProcessConfigEnum implements EnumMessage {


    /**
     * 工价创建
     */
    PRICE_CREATION("工价创建", "1"),

    /**
     * 车缝巡检
     */
    PATROL_CHECK("车缝巡检", "2"),

    /**
     * 车缝质检
     */
    QUALITY_CHECK("车缝质检", "3"),

    /**
     * 配套交接
     */
    MATING_DELIVER("配套交接", "4"),

    /**
     * 模板审核
     */
    TEMPLATE_REVIEW("模板审核", "5"),

    /**
     * 模板审核
     */
    TEMPLATE_EXPEDITED_REVIEW("模板加急审核", "6"),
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
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    AuditProcessConfigEnum(String name, String code) {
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
        AuditProcessConfigEnum[] values = values();

        for (AuditProcessConfigEnum source : values) {
            if (source.getCode().equals(code)) {
                return source.getName();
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
        return this.code;
    }

    /**
     * 获取名称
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
        return this.name;
    }
}
