package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 星期枚举
 *
 * @author hcy
 */
@Getter
public enum WeekEnum implements EnumMessage {

    /**
     * 星期
     */
    MONDAY("星期一", "一",1),
    TUESDAY("星期二", "二",2),
    WEDNESDAY("星期三", "三",3),
    THURSDAY("星期四", "四",4),
    FRIDAY("星期五", "五",5),
    SATURDAY("星期六", "六",6),
    SUNDAY("星期天", "七",7);

    /**
     * 代码
     */
    private final Integer code;
    private final String codeName;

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
    WeekEnum(String name,String codeName, Integer code) {
        this.code = code;
        this.codeName = codeName;
        this.name = name;
    }


    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Integer code) {
        WeekEnum[] values = values();

        for (WeekEnum analysisStage : values) {
            if (analysisStage.getCode().equals(code)) {
                return analysisStage.getName();
            }
        }
        return null;
    }

    public static String getCodeNameByCode(Integer code) {
        WeekEnum[] values = values();

        for (WeekEnum analysisStage : values) {
            if (analysisStage.getCode().equals(code)) {
                return analysisStage.getCodeName();
            }
        }
        return null;
    }

    /**
     * 获取枚举值
     *
     * @return {@link String}
     */
    @Override
    public String getValue() {
        return String.valueOf(this.code);
    }

    /**
     * 获取枚举名称
     *
     * @return {@link String}
     */
    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    /**
     * 获取枚举名称
     *
     * @return {@link String}
     */
    @Override
    public String buildName() {
        return this.name;
    }
}
