package com.cnatii.mom.common.enums.system;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 班组品质预警规则项
 *
 * @author WangY
 * @date 2024 /08/06
 */
@Getter
public enum GroupWarningRoleItem implements EnumMessage {

    /**
     * Inverse pass rate group warning role item.
     */
    INVERSE_PASS_RATE("合格率倒数", "inversePassRate");
    private final String code;
    private final String name;

    GroupWarningRoleItem(String name, String code) {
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
        GroupWarningRoleItem[] values = values();

        for (GroupWarningRoleItem groupWarningRoleItem : values) {
            if (groupWarningRoleItem.getCode().equals(code)) {
                return groupWarningRoleItem.getName();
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
