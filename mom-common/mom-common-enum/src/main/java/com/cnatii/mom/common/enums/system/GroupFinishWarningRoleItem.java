package com.cnatii.mom.common.enums.system;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 班组达成率预警规则项
 *
 * @author WangY
 * @date 2024 /08/09
 */
@Getter
public enum GroupFinishWarningRoleItem implements EnumMessage {

    /**
     * Finish rate group finish warning role item.
     */
    FINISH_RATE("达成率低于", "finishRate");
    private final String code;
    private final String name;

    GroupFinishWarningRoleItem(String name, String code) {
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
        GroupFinishWarningRoleItem[] values = values();

        for (GroupFinishWarningRoleItem groupFinishWarningRoleItem : values) {
            if (groupFinishWarningRoleItem.getCode().equals(code)) {
                return groupFinishWarningRoleItem.getName();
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
