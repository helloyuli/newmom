package com.cnatii.mom.common.enums.data;

import lombok.Getter;

/**
 * 方法类型
 *
 * @author WangY
 * @date 2025/04/19
 */
@Getter
public enum FunctionType {

    /**
     * 红色
     */
    EDIT("编辑", 1),
    /**
     * 绿色
     */
    VIEW("查看", 2);
    private final Integer code;
    private final String name;

    FunctionType(String name, Integer code) {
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
        FunctionType[] values = values();

        for (FunctionType data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

}
