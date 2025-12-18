package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 采购申请审批状态枚举  审批流按钮是否可用(0:显示取消按钮 1:显示通过，驳回按钮 2:不显示通过，驳回按钮)
 *
 * @author lfh
 * @date 2024/05/22 11:30
 */
@Getter
public enum RequestBtnsStatusEnum implements EnumMessage {
    /**
     * 显示取消按钮
     */
    CANCEL_BUTTON("显示取消按钮", 0),

    /**
     * 显示通过，驳回按钮
     */
    YES_BUTTON("显示通过，驳回按钮", 1),

    /**
     * 不显示通过，驳回按钮
     */
    NO_BUTTON("不显示通过，驳回按钮", 2);

    /**
     * 代码
     */
    private final Integer code;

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
    RequestBtnsStatusEnum(String name, Integer code) {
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
        RequestBtnsStatusEnum[] values = values();

        for (RequestBtnsStatusEnum data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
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
