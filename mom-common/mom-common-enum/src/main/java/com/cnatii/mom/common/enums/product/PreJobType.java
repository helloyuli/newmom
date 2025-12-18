package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;


/**
 * 类名称：产前任务类型  和 菲票类型共用枚举类
 * <p>
 * 描述：产前任务类型
 * 创建人: lifuhao
 * 创建时间: 2024/10/16 10:42:44
 */
@Getter
public enum PreJobType implements EnumMessage {

    /**
     * 预先计划密封样品
     */
    PREPLAN_SEALED_SAMPLE("封样", "0"),
    /**
     * 预计划生产样品
     */
    PREPLAN_PRODUCTION_SAMPLE("产前样", "1"),
    /**
     * 预案训练样本
     */
    PREPLAN_TRAINING_SAMPLES("培训样", "2"),
    /**
     * 预先计划内部检查
     */
    PREPLAN_INTERNAL_INSPEC("内检", "3"),
    /**
     * 预先计划外部检查
     */
    PREPLAN_EXTERNAL_INSPEC("外检", "4");
    /**
     * 名称
     */
    private final String name;
    /**
     * 代码
     */
    private final String code;

    /**
     * 预作业类型
     *
     * @param name 名称
     * @param code 代码
     */
    PreJobType(String name, String code) {
        this.name = name;
        this.code = code;
    }


    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(String code) {
        PreJobType[] values = values();

        for (PreJobType data : values) {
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
