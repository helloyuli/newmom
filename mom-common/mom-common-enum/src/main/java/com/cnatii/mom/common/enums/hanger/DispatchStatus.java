package com.cnatii.mom.common.enums.hanger;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 派工主表状态(0-未派工,1-已派工,2-已完成)
 *
 * @author WangY
 * @date 2025/03/13
 */
@Getter
public enum DispatchStatus implements EnumMessage {


    /**
     * 未派工
     */
    UNASSIGNED("未派工", 0),
    /**
     * 已派工
     */
    ASSIGNED("已派工", 1),
    /**
     * 已完成
     */
    FINISH("已完成", 2),
    ;
    private final Integer code;
    private final String name;

    DispatchStatus(String name, Integer code) {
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
        DispatchStatus[] values = values();

        for (DispatchStatus data : values) {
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
