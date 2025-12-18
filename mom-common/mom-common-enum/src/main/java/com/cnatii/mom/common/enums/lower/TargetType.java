package com.cnatii.mom.common.enums.lower;

import lombok.Getter;

/**
 * 跳转类型(1-普通API调用,2-跳转具体页面)
 *
 * @author WangY
 * @date 2023/09/01
 */
@Getter
public enum TargetType {
    /**
     * 普通API调用
     */
    API("普通API调用", 1),

    /**
     * 跳转具体页面
     */
    PAGE("跳转具体页面", 2);

    /**
     * 代码
     */
    private final Integer code;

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
    TargetType(String name, Integer code) {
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
        TargetType[] values = values();

        for (TargetType targetType : values) {
            if (targetType.getCode().equals(code)) {
                return targetType.getName();
            }
        }
        return null;
    }


}
