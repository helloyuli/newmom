package com.cnatii.mom.common.enums.account;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 普通按钮类型(1-页面按钮,2-行内按钮)
 *
 * @author WangY
 * @date 2024/03/06
 */
@Getter
public enum CommonButtonType implements EnumMessage {

    /**
     * 页面按钮
     */
    PAGE_BUTTON("页面按钮", 1),

    /**
     * 行按钮
     */
    ROW_BUTTON("行内按钮", 2);

    /**
     * 代码
     */
    private final Integer code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 普通按钮类型
     *
     * @param name 名称
     * @param code 密码
     */
    CommonButtonType(String name, Integer code) {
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
        CommonButtonType[] values = values();

        for (CommonButtonType commonButtonType : values) {
            if (commonButtonType.getCode().equals(code)) {
                return commonButtonType.getName();
            }
        }
        return null;
    }

    /**
     * 获取值
     *
     * @return {@link String }
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 生成代码
     *
     * @return {@link String }
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 生成名称
     *
     * @return {@link String }
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
