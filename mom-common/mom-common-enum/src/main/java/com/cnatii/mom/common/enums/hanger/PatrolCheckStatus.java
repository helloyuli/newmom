package com.cnatii.mom.common.enums.hanger;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * The enum Class room.
 *
 * @Description: 巡检状态
 * @Author: zhuangwj
 * @Date: 2025 /6/14 16:24
 */
@Getter
@AllArgsConstructor
public enum PatrolCheckStatus implements EnumMessage {
    /**
     * No overhaul status.
     */
    INIT("未提交", 0),
    /**
     * No overhaul status.
     */
    REVIEW("审核中", 1),
    /**
     * Approve yield approve status.
     */
    APPROVE("已审核", 99);
    private final Integer code;
    private final String name;

    PatrolCheckStatus(String name, Integer code) {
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
        PatrolCheckStatus[] values = values();

        for (PatrolCheckStatus data : values) {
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
