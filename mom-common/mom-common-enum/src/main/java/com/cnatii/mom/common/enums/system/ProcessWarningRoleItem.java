package com.cnatii.mom.common.enums.system;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 工序品质预警规则项
 *
 * @author WangY
 * @date 2024 /08/09
 */
@Getter
public enum ProcessWarningRoleItem implements EnumMessage {

    /**
     * Rework count process warning role item.
     */
    REWORK_COUNT("待处理返工次数前", "reworkCount");
    private final String code;
    private final String name;

    ProcessWarningRoleItem(String name, String code) {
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
        ProcessWarningRoleItem[] values = values();

        for (ProcessWarningRoleItem processWarningRoleItem : values) {
            if (processWarningRoleItem.getCode().equals(code)) {
                return processWarningRoleItem.getName();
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
