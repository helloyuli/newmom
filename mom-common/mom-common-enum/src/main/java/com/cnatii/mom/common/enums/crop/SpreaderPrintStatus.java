package com.cnatii.mom.common.enums.crop;

import lombok.Getter;

/**
 * 拉布打印状态
 * 未拉布、已拉布未打菲(部分打菲也算)  、已拉布以打菲(全部打菲)
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum SpreaderPrintStatus {
    /**
     * 未拉布
     */
    WAITALLOCATION("未拉布", 1),

    /**
     * 已拉布未打菲
     */
    WAITSPREADER("已拉布未打菲", 2),

    /**
     * 已拉布已打菲
     */
    ONSPREADER("已拉布已打菲", 3);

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
     * @param code 状态码
     * @param value 状态值
     */
    SpreaderPrintStatus(String code, Integer value) {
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
        SpreaderPrintStatus[] values = values();

        for (SpreaderPrintStatus spreaderPrintStatus : values) {
            if (spreaderPrintStatus.getValue().equals(value)) {
                return spreaderPrintStatus.getCode();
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
