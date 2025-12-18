package com.cnatii.mom.common.enums.crop;

import lombok.Getter;

/**
 * 主身面料
 *
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum PartCodeStatus {
    /**
     * 主身
     */
    INDEX("主身", "A"),
    INDEX_NAME("#主身", "A");


    /**
     * code
     */
    private final String code;

    /**
     * value
     */
    private final String value;

    /**
     * 构造方法
     *
     * @param code  code
     * @param value value
     */
    PartCodeStatus(String code, String value) {
        this.code = code;
        this.value = value;
    }

    /**
     * 获取code
     *
     * @return code
     */
    public String getCode() {
        return code;
    }

    /**
     * 获取value
     *
     * @return value
     */
    public String getValue() {
        return value;
    }
}
