package com.cnatii.mom.common.enums.wms;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 退货状态(0:待开始 1:进行中 2:已完成 3:已取消)
 *
 * @author lfh
 * @date 2024 /04/16 15:30
 */
@Getter
public enum ReturnTaskStatus implements EnumMessage {

    /**
     * TO_BEGIN
     */
    TO_BEGIN("待开始", 0),
    /**
     * IN_PROGRESS
     */
    IN_PROGRESS("进行中", 1),
    /**
     * COMPLETED
     */
    COMPLETED("已完成", 2),
    /**
     * CANCELLED
     */
    CANCELLED("已取消", 3);

    private final Integer code;
    private final String name;

    ReturnTaskStatus(String name, Integer code) {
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
        ReturnTaskStatus[] values = values();

        for (ReturnTaskStatus data : values) {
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
