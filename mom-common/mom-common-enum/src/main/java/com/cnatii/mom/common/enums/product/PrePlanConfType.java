package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 类名称：产前计划流程配置
 * <p>
 * 描述：预计划配置文件类型
 * 创建人: lifuhao
 * 创建时间: 2024/10/16 10:43:02
 */
@Getter
public enum PrePlanConfType implements EnumMessage {

    /**
     * 预案文件
     */
    PREPLAN_DOCUMENTATION("跟单", "0", 1),
    /**
     * 预案样本设计器
     */
    PREPLAN_SAMPLE_DESIGNER("版师", "1", 1),
    /**
     * 预先计划标记
     */
    PREPLAN_MARKER("唛架", "2", 1),
    /**
     * 预计划种植
     */
    PREPLAN_CROPPING("裁剪", "3", 1),
    /**
     * 预印刺绣
     */
    PREPLAN_PRINTING_EMBROIDERY("印绣花", "4", 1),
    /**
     * 预先计划密封样品
     */
    PREPLAN_SEALED_SAMPLE("封样", "5",1),
    /**
     * 预计划预生产样品
     */
    PREPLAN_PRE_PRODUCTION_SAMPLE("产前样", "6", 1),
    /**
     * 产前预计划会议
     */
    PREPLAN_PRENATAL_MEETING("产前会", "7", 2),
    /**
     * 预规划夹具
     */
    PREPLAN_FIXTURE("工装夹具准备", "8", 2),
    /**
     * 预案模板
     */
    PREPLAN_TEMPLATE("模板准备", "9", 2),
    /**
     * 预先计划人机图
     */
    PREPLAN_HUMAN_MACHINE_DIAGRAM("人机图", "10", 2),
    /**
     * 预先计划设备数量
     */
    PREPLAN_EQUIPMENT_QUANTITY("所需设备数量准备", "11", 2),
    /**
     * 预先计划辅助材料
     */
    PREPLAN_AUXILIARY_MATERIALS("辅料到位", "12", 2),
    /**
     * 预计划件匹配
     */
    PREPLAN_PIECE_MATCHING("裁片配套", "13", 2),
    /**
     * 预先计划培训进度
     */
    PREPLAN_TRAINING_PROGRESS("培训进度", "14", 2),

    /**
     * 仓储备料
     */
    PREPLAN_WAREHOUSE_MATERIAL_PREPARATION("仓储备料", "15", 1),
    /**
     * 封样衣完成
     */
    PREPLAN_SEALED_SAMPLE_COMPLETION("封样衣完成", "16", 1),
    /**
     * 封样
     */
    PREPLAN_SEALED("封样", "17", 1),
    /**
     * 内检
     */
    PREPLAN_INTERNAL_INSPECTION("内检", "18", 1);;


    /**
     * 代码
     */
    private final String code;
    /**
     * 名称
     */
    private final String name;

    private final Integer type;

    /**
     * 预计划配置文件类型
     *
     * @param name 名称
     * @param code 代码
     * @param type
     */
    PrePlanConfType(String name, String code, Integer type) {
        this.code = code;
        this.name = name;
        this.type = type;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(String code) {
        PrePlanConfType[] values = values();

        for (PrePlanConfType data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    public static PrePlanConfType getEnumByCode(String code){
        PrePlanConfType[] values = values();

        for (PrePlanConfType data : values) {
            if (data.getCode().equals(code)) {
                return data;
            }
        }
        return null;
    }

    /**
     * 通过code 排序后 获取下一个code
     * @return
     */
    public static String getNextCode(String code) {
        PrePlanConfType[] values = values();
        for (PrePlanConfType data : values) {
            if (data.getCode().equals(code)) {
                if (Integer.parseInt(code)+1 >= values.length){
                    return null;
                }
                return values[Integer.parseInt(code)+1].getCode();
            }
        }
        return null;
    }

    /**
     * 通过code 排序后 获取上一个code
     * @return
     */
    public static String getUpCode(String code) {
        PrePlanConfType[] values = values();
        for (PrePlanConfType data : values) {
            if (data.getCode().equals(code)) {
                return values[Integer.parseInt(code)-1].getCode();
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
