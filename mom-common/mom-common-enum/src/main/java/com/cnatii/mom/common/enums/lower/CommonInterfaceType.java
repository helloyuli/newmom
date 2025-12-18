package com.cnatii.mom.common.enums.lower;

import lombok.Getter;

/**
 * 通用接口类型枚举
 *
 * @author WangY
 * @date 2023/09/01
 */
@Getter
public enum CommonInterfaceType {
    /**
     * 表单新增
     */
    FORM_INSERT("表单新增", "insert"),

    /**
     * 表单编辑
     */
    FORM_UPDATE("表单编辑", "update"),

    /**
     * 表单详情
     */
    FORM_DETAIL("表单详情", "detail"),

    /**
     * 表格
     */
    TABLE("表格", "table");

    /**
     * 代码
     */
    private final String code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造函数
     *
     * @param name 名称
     * @param code 代码
     */
    CommonInterfaceType(String name, String code) {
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
        CommonInterfaceType[] values = values();

        for (CommonInterfaceType commonInterfaceTypeEnum : values) {
            if (commonInterfaceTypeEnum.getCode().equals(code)) {
                return commonInterfaceTypeEnum.getName();
            }
        }
        return null;
    }

}
