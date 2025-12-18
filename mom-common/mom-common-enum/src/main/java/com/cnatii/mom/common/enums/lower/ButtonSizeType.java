package com.cnatii.mom.common.enums.lower;

import lombok.Getter;

/**
 * 按钮大小类型枚举
 *
 * @author WangY
 * @date 2023/09/01
 */
@Getter
public enum ButtonSizeType {
    /**
     * 小
     */
    PAGE_DRILL_DOWN("小", "small"),

    /**
     * 中
     */
    PAGE_MODAL("中", "middle"),

    /**
     * 大
     */
    PAGE_MODAL_TABLE("大", "large");

    /**
     * 代码
     */
    private final String code;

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
    ButtonSizeType(String name, String code) {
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
        ButtonSizeType[] values = values();

        for (ButtonSizeType buttonSizeType : values) {
            if (buttonSizeType.getCode().equals(code)) {
                return buttonSizeType.getName();
            }
        }
        return null;
    }
}
