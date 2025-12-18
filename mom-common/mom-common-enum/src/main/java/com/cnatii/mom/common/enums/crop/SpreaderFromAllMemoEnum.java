package com.cnatii.mom.common.enums.crop;

import lombok.Getter;

/**
 * 拉布指令单备注
 *
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum SpreaderFromAllMemoEnum {

    /**
     * 拉布备注 (1-短码 2-改版 3-超耗)
     */
    /**
     * 短码
     */
    SHORT_CODE("短码", 1),

    /**
     * 改版
     */
    REVAMP("改版", 2),

    /**
     * 超耗
     */
    EXCEED_LOSS("超耗", 3);


    /**
     * 状态码
     */
    private final String code;

    /**
     * 状态值
     */
    private final Integer value;

    /**
     * 构造方法
     *
     * @param code  状态码
     * @param value 状态值
     */
    SpreaderFromAllMemoEnum(String code, Integer value) {
        this.code = code;
        this.value = value;
    }

    /**
     * 根据状态值获取状态码
     *
     * @param value 状态值
     * @return 状态码
     */
    public static String getNameByCode(Integer value) {
        SpreaderFromAllMemoEnum[] values = values();

        for (SpreaderFromAllMemoEnum spreaderStatus : values) {
            if (spreaderStatus.getValue().equals(value)) {
                return spreaderStatus.getCode();
            }
        }
        return null;
    }

    /**
     * 获取代码
     *
     * @return {@link String }
     */
    public String getCode() {
        return code;
    }

    /**
     * 获取值
     *
     * @return {@link Integer }
     */
    public Integer getValue() {
        return value;
    }
}
