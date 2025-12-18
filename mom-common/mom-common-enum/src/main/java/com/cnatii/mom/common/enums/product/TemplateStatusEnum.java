package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 采购销售订单审批状态枚举  0:待提交 1:待审批 2:已通过 3:已取消 4:驳回
 *
 * @author lfh
 * @date 2024 /05/10 15:30
 */
@Getter
public enum TemplateStatusEnum implements EnumMessage{

    /**
     * To be designed template status enum.
     */
    TO_BE_DESIGNED("待设计",  0),
    /**
     * Plate to be made template status enum.
     */
    PLATE_TO_BE_MADE("待制版", 1),
    /**
     * Waiting to be claimed template status enum.
     */
    WAITING_TO_BE_CLAIMED("待领用", 2),
    /**
     * Completed template status enum.
     */
    COMPLETED("已完成", 3),
    /**
     * Recovered template status enum.
     */
    RECOVERED("已回收", 4);
    private final Integer code;
    private final String name;

    TemplateStatusEnum(String name, Integer code) {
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
        TemplateStatusEnum[] values = values();

        for (TemplateStatusEnum data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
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
