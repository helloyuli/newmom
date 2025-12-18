package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 按钮是否可用(0:显示编辑,作废按钮 1:显示编辑 2.重构 3:无按钮)
 *
 * @author lfh
 * @date 2024 /05/10 15:30
 */
@Getter
public enum ProcurementOrderBtnStausEnum implements EnumMessage {

    /**
     * Zero procurement order btn staus enum.
     */
    ZERO("显示编辑,作废按钮", 0),
    /**
     * One procurement order btn staus enum.
     */
    ONE("显示编辑", 1),
    /**
     * Two procurement order btn staus enum.
     */
    TWO("显示重构", 2),
    /**
     * Three procurement order btn staus enum.
     */
    THREE("无按钮", 3);
    private final Integer code;
    private final String name;

    ProcurementOrderBtnStausEnum(String name, Integer code) {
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
        ProcurementOrderBtnStausEnum[] values = values();

        for (ProcurementOrderBtnStausEnum data : values) {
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
