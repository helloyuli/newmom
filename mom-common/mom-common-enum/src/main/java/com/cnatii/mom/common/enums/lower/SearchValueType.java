package com.cnatii.mom.common.enums.lower;

import lombok.Getter;

/**
 * 选项属性类型枚举
 *
 * @author WangY
 * @date 2023/09/04
 */
@Getter
public enum SearchValueType {

    /**
     * 普通文本输入框
     */
    TEXT("普通文本输入框", "text"),

    /**
     * 数字输入框
     */
    NUMBER("数字输入框", "number"),

    /**
     * 多行文本输入框
     */
    TEXTAREA("多行文本输入框", "textarea"),

    /**
     * 密码输入框
     */
    PASSWORD("密码输入框", "password"),

    /**
     * 下拉选择器
     */
    SELECT("下拉选择器", "select"),

    /**
     * 下拉多选选择器
     */
    MULTIPLE_SELECT("下拉多选选择器", "multipleSelect"),

    /**
     * 日期选择框
     */
    DATE_PICKER("日期选择框", "datePicker"),

    /**
     * 单选框
     */
    RADIO("单选框", "radio"),

    /**
     * 多选框
     */
    CHECKBOX("多选框", "checkbox"),

    /**
     * 多级联动选择器
     */
    CASCADER("多级联动选择器", "cascader"),

    /**
     * 开关
     */
    SWITCH("开关", "switch"),

    /**
     * 上传
     */
    UPLOAD("上传", "upload"),

    /**
     * 树形选择器
     */
    TREE_SELECT("树形选择器", "treeSelect");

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
    SearchValueType(String name, String code) {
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
        SearchValueType[] values = values();

        for (SearchValueType searchValueType : values) {
            if (searchValueType.getCode().equals(code)) {
                return searchValueType.getName();
            }
        }
        return null;
    }

}
