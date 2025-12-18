package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 主计划状态枚举
 *
 * @author WangY
 * @date 2025/10/15
 */
@Getter
public enum MasterPlanStatusEnum implements EnumMessage {

    WAIT("待排产", 1),

    DOING("排产中", 2),

    COMPLETED("已排产", 3),
    ;

    private final Integer code;
    private final String name;

    MasterPlanStatusEnum(String name, Integer code) {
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
        MasterPlanStatusEnum[] values = values();

        for (MasterPlanStatusEnum value : values) {
            if (value.getCode().equals(code)) {
                return value.getName();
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
