package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 设备类型枚举
 *
 * @author hcy
 */
@Getter
public enum DeviceTypeEnum implements EnumMessage {


    /**
     * 拉布机
     */
    SPREADER("拉布机", "001"),

    /**
     * 裁床
     */
    CUT_BED("裁床", "002"),
    //设备类型枚举(后续用了再新增)
    ;


    private final String code;
    private final String name;


    DeviceTypeEnum(String name, String code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(String code) {
        DeviceTypeEnum[] values = values();

        for (DeviceTypeEnum defaultDictionary : values) {
            if (defaultDictionary.getCode().equals(code)) {
                return defaultDictionary.getName();
            }
        }
        return null;
    }


    @Override
    public String getValue() {
        return this.code;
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
