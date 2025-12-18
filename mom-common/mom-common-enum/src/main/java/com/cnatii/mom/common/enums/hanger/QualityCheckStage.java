package com.cnatii.mom.common.enums.hanger;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * The enum Class room.
 *
 * @Description: 质检阶段
 * @Author: zhuangwj
 * @Date: 2025 /6/14 16:24
 */
@Getter
@AllArgsConstructor
public enum QualityCheckStage implements EnumMessage {
    /**
     * No overhaul status.
     */
    EARLY ("前期", 0),
    /**
     * No overhaul status.
     */
    MIDDLE ("中期", 1),
    /**
     * Approve yield approve status.
     */
    LATE ("后期", 2);
    private final Integer code;
    private final String name;

    QualityCheckStage(String name, Integer code) {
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
        QualityCheckStage[] values = values();

        for (QualityCheckStage data : values) {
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
