package com.cnatii.mom.common.enums.pdm;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 开发订单状态(1-正常 2-暂停  3-中止 4-急单 5-完成)
 */
@Getter
public enum DevelopOrderStatus implements EnumMessage {

    NORMAL("正常", 1,"#108ee9"),
    PAUSE("暂停", 2,"#f49731"),
    DISCONTINUE("中止", 3,"#7f7f7f"),
    URGENT_ORDER("急单", 4,"#f50"),
    COMPLETE("完成", 5,"");

    /**
     * 状态码
     */
    private final Integer code;

    /**
     * 颜色
     */
    private final String color;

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
    DevelopOrderStatus(String name, Integer code,String color) {
        this.code = code;
        this.name = name;
        this.color = color;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Integer code) {
        DevelopOrderStatus[] values = values();

        for (DevelopOrderStatus data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    public static String getColorByCode(Integer code) {
        DevelopOrderStatus[] values = values();

        for (DevelopOrderStatus data : values) {
            if (data.getCode().equals(code)) {
                return data.getColor();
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
