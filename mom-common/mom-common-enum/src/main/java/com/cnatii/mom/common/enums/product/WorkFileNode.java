package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 文件表，节点键值对
 *
 * @author WangY
 * @date 2023/12/06
 */
@Getter
public enum WorkFileNode implements EnumMessage {

    /**
     * 款式图片
     */
    MODEL("款式图片", "model"),

    /**
     * 工序分析
     */
    PROCESS_ANALYSIS("工序分析", "process_analysis"),

    /**
     * 款式信息图片
     */
    MODEL_MESSAGE("款式信息图片", "model_message"),


    PRE_PLAN_CONF_ATTACHMENT("产前计划配置流程附件", "pre_plan_conf_attachment"),
    PRE_PLAN_MEETING_MATERIALS("产前会-会议记录-会前资料", "pre_plan_meeting_materials"),
    PRE_PLAN_MEETING_ATTACHMENT("产前会-会议记录-会议附件", "pre_plan_meeting_attachment"),
    PRE_PLAN_INSPECT_INTERNAL("产前计划-封样品检内检附件", "product_pre_plan_inspect_internal"),
    PRE_PLAN_INSPECT_EXTERNAL("产前计划-封样品检外检附件", "product_pre_plan_inspect_external"),

    /**
     * 充绒表工艺图
     */
    PROCESS_DRAWING("充绒表工艺图", "process_drawing");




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
    WorkFileNode(String name, String code) {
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
        WorkFileNode[] values = values();

        for (WorkFileNode workFileNode : values) {
            if (workFileNode.getCode().equals(code)) {
                return workFileNode.getName();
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
        return String.valueOf(this.code);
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
