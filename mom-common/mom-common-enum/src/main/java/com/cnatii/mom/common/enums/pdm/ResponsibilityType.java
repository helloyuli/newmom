package com.cnatii.mom.common.enums.pdm;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 打样流程配置对应岗位名称 默认责任人类型 1-跟单员  2-版师 3-指定人员 4-工艺师 5-唛架师
 */
@Getter
public enum ResponsibilityType implements EnumMessage {


    /**
     * 跟单员
     */
    ORDERTRACK("跟单员", 1),
    /**
     * 版师
     */
    PRINTMAKER("版师", 2),
    /**
     * 指定人员
     */
    APPOINT("指定人员", 3),
    /**
     * 工艺师
     */
    CRAFT("工艺师", 4),
    /**
     * 唛架师
     */
    MARKER("唛架师", 5);
    /**
     * 状态码
     */
    private final Integer code;

    /**
     * 状态名称
     */
    private final String name;

    /**
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    ResponsibilityType(String name, Integer code) {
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
        ResponsibilityType[] values = values();

        for (ResponsibilityType data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    /**
     * 获取code
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 获取code
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 获取name
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
