package com.cnatii.mom.common.enums.lower;

import lombok.Getter;

/**
 * 按钮类型(1-页面按钮，2-行内按钮)
 *
 * @author WangY
 * @date 2023/09/01
 */
@Getter
public enum ButtonType {

    /**
     * 页面按钮
     */
    PAGE_BUTTON("页面按钮", 1),

    /**
     * 行内按钮
     */
    ROW_BUTTON("行内按钮", 2),

    /**
     * 组件按钮
     */
    COMPONENT("组件按钮", 3),

    /**
     * 子页面按钮
     */
    SON_PAGE_BUTTON("子页面按钮", 4),

    /**
     * 展示按钮
     */
    VIEW_BUTTON("展示按钮", 5),
    ;

    /**
     * 代码
     */
    private final Integer code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    ButtonType(String name, Integer code) {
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
        ButtonType[] values = values();

        for (ButtonType buttonTypeEnum : values) {
            if (buttonTypeEnum.getCode().equals(code)) {
                return buttonTypeEnum.getName();
            }
        }
        return null;
    }

}
