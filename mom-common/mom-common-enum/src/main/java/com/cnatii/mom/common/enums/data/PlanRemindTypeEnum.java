package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 计划提醒类型
 *
 * @author zhuangwj
 * @date 2023/10/20
 */
@Getter
public enum PlanRemindTypeEnum implements EnumMessage {


    /**
     * 创建订单后
     */
    CREATE_ORDRE_AFTER("创建订单后", 1),
    /**
     * 流程开发后
     */
    PROCESS_DEVELOP_AFTER( "流程开始后", 2),
    /**
     * 交期提前
     */
    DELIVERY_TIME_BEFORE("交期提前", 3);

    private final Integer code;
    private final String name;


    PlanRemindTypeEnum(String name, Integer code) {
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
        PlanRemindTypeEnum[] values = values();

        for (PlanRemindTypeEnum materialType : values) {
            if (materialType.getCode().equals(code)) {
                return materialType.getName();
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
