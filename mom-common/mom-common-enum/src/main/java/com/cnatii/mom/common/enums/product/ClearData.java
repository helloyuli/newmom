package com.cnatii.mom.common.enums.product;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 清空数据的类型：1-基准时间,2-异常时间,3-测定时间,4-异常单价,5-工序等级
 *
 * @author WangY
 * @date 2024 /07/24
 */
@Getter
public enum ClearData implements EnumMessage {

    /**
     * Basic time clear data.
     */
    BASIC_TIME(1, "基准时间"),

    /**
     * Abnormal time clear data.
     */
    ABNORMAL_TIME(2, "异常时间"),

    /**
     * Measure time clear data.
     */
    MEASURE_TIME(3, "测定时间"),

    /**
     * Abnormal price clear data.
     */
    ABNORMAL_PRICE(4, "异常单价"),

    /**
     * Process level clear data.
     */
    PROCESS_LEVEL(5, "工序等级");

    private final Integer code;
    private final String name;

    ClearData(Integer code, String name) {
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
        ClearData[] values = values();

        for (ClearData clearData : values) {
            if (clearData.getCode().equals(code)) {
                return clearData.getName();
            }
        }
        return null;
    }

    /**
     * Gets code.
     *
     * @return the code
     */
    public Integer getCode() {
        return code;
    }

    @Override
    public String getValue() {
        return null;
    }

    public String getName() {
        return name;
    }

    @Override
    public String buildCode() {
        return String.valueOf(this.code);
    }

    @Override
    public String buildName() {
        return this.name;
    }

}
