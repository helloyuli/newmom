package com.cnatii.mom.common.enums.system;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 警告规则
 *
 * @author WangY
 * @date 2024 /08/05
 */
@Getter
public enum WarningRoleEnum implements EnumMessage {

    /**
     * Group warning warning role enum.
     */
    GROUP_WARNING("班组品质预警", "group_warning"),
    /**
     * Process warning warning role enum.
     */
    PROCESS_WARNING("工序品质预警", "process_warning"),
    /**
     * Group finish warning warning role enum.
     */
    GROUP_FINISH_WARNING("班组达成率预警", "group_finish_warning");
    private final String code;
    private final String name;

    WarningRoleEnum(String name, String code) {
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
        WarningRoleEnum[] values = values();

        for (WarningRoleEnum warningRole : values) {
            if (warningRole.getCode().equals(code)) {
                return warningRole.getName();
            }
        }
        return null;
    }

    @Override
    public String getValue() {
        return this.code;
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
