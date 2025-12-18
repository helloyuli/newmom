package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

import java.util.List;

/**
 * 员工类型
 *
 * @author WangY
 * @date 2024/11/25
 */
@Getter
public enum DevicePersonType implements EnumMessage {


    /**
     * 拉布操作员
     */
    SPREADER_PERSON("拉布操作员", "spreaderPerson"),
    /**
     * 裁剪操作员
     */
    CROP_PERSON("裁剪操作员", "cropPerson"),
    /**
     * 其他通知人员
     */
    OTHER_PERSON("其他通知人员", "otherPerson"),
    /**
     * 分包操作员
     */
    SUB_PACKAGE_PERSON("分包操作员", "subPackagePerson"),
    ;


    private final String code;
    private final String name;


    DevicePersonType(String name, String code) {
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
        DevicePersonType[] values = values();

        for (DevicePersonType defaultDictionary : values) {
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
