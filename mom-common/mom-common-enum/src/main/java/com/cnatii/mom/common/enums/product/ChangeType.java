package com.cnatii.mom.common.enums.product;

import lombok.Getter;

/**
 * 修改类型
 *
 * @author WangY
 * @date 2025/07/18
 */
@Getter
public enum ChangeType {

    /**
     * 新增
     */
    INSERT("新增", 1),
    /**
     * 更新
     */
    UPDATE("更新", 2);

    private final Integer code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造
     *
     * @param name 名称
     * @param code 代码
     */
    ChangeType(String name, Integer code) {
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
        ChangeType[] values = values();

        for (ChangeType data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    /**
     * 获取code
     *
     * @return {@link Integer}
     */
    public Integer getCode() {
        return code;
    }

    /**
     * 获取name
     *
     * @return {@link String}
     */
    public String getName() {
        return name;
    }
}
