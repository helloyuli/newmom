package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;


/**
 * 模板完成日期类型（已逾期，即将到期）
 *
 * @author WangY
 * @date 2024 /08/29
 */
@Getter
public enum TemplateFinishDateType implements EnumMessage {

    /**
     * To be finished template finish date type.
     */
    TO_BE_FINISHED("即将到期",  0),
    /**
     * Finished template finish date type.
     */
    FINISHED("已逾期", 1);
    private final Integer code;
    private final String name;

    TemplateFinishDateType(String name, Integer code) {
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
        TemplateFinishDateType[] values = values();

        for (TemplateFinishDateType data : values) {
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
