package com.cnatii.mom.common.enums.lower;

import lombok.Getter;

/**
 * 按钮方法类型
 *
 * @author WangY
 * @date 2023/09/01
 */
@Getter
public enum ButtonFunType {
    /**
     * 跳转⼦⻚⾯（可以是任意组件）
     */
    PAGE_DRILL_DOWN("跳转⼦⻚⾯（可以是任意组件）", "page_drilldown"),

    /**
     * 弹出表单⻚
     */
    PAGE_MODAL("弹出表单⻚", "page_modal"),

    /**
     * 弹出普通表格⻚
     */
    PAGE_MODAL_TABLE("弹出普通表格⻚", "page_modal_table"),

    /**
     * 删除操作（例：删除表格某⼀⾏等）
     */
    PAGE_DELETE("删除操作（例：删除表格某⼀⾏等）", "page_delete"),

    /**
     * 导⼊操作
     */
    PAGE_EXPORT("导⼊操作", "page_export"),

    /**
     * 打印操作
     */
    PAGE_PRINT("打印操作", "page_print"),

    /**
     * 下载操作
     */
    PAGE_DOWNLOAD("下载操作", "page_download"),

    /**
     * 保存操作
     */
    PAGE_SAVE("保存操作", "page_save"),

    /**
     * 取消操作
     */
    PAGE_CANCEL("取消操作", "page_cancel"),

    /**
     * 跳转外链
     */
    PAGE_LINK("跳转外链", "page_link");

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
    ButtonFunType(String name, String code) {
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
        ButtonFunType[] values = values();

        for (ButtonFunType buttonFunType : values) {
            if (buttonFunType.getCode().equals(code)) {
                return buttonFunType.getName();
            }
        }
        return null;
    }

}
