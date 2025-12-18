package com.cnatii.mom.common.log.enums;

/**
 * 日志类型
 * 内部日志/外部日志(INA衣拿)
 *
 * @author liyang
 */
public enum LogType {
    /**
     * Inner log type.
     */
    INNER("内部", "INNER"),
    /**
     * Ina log type.
     */
    INA("衣拿", "INA");
    private final String code;
    private final String name;

    LogType(String name, String code) {
        this.code = code;
        this.name = name;
    }


    /**
     * Gets code.
     *
     * @return the code
     */
    public String getCode() {
        return code;
    }

    /**
     * Gets name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

}
