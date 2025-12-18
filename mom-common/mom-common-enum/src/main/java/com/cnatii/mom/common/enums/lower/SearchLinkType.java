package com.cnatii.mom.common.enums.lower;

import lombok.Getter;

/**
 * 选项框中如果需要获取数据，数据来源类型(1-接口调用,2-枚举加载)
 *
 * @author WangY
 * @date 2023/09/06
 */
@Getter
public enum SearchLinkType {

    /**
     * 枚举获取
     */
    ENUMS("枚举获取", 2),

    /**
     * 接口获取
     */
    INTERFACES("接口获取", 1);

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
    SearchLinkType(String name, Integer code) {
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
        SearchLinkType[] values = values();

        for (SearchLinkType searchValueType : values) {
            if (searchValueType.getCode().equals(code)) {
                return searchValueType.getName();
            }
        }
        return null;
    }

}
