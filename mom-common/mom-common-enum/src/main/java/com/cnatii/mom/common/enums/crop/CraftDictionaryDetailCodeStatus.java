package com.cnatii.mom.common.enums.crop;

import lombok.Getter;

/**
 * 工艺code状态
 *
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum CraftDictionaryDetailCodeStatus {

    /**
     * 印花
     */
    YH("印花", 1,"1"),
    /**
     * 绣花
     */
    XH("绣花", 2,"2"),
    /**
     * 烫画
     */
    TH("烫画", 3,"3"),
    /**
     * 激/切胶冲孔
     */
    QJCK("激/切胶冲孔", 5,"5"),
    /**
     * 贴合
     */
    TH1("贴合", 4,"4");
    private final String code;
    private final Integer value;
    private final String valueName;

    CraftDictionaryDetailCodeStatus(String code, Integer value,String valueName) {
        this.code = code;
        this.value = value;
        this.valueName = valueName;
    }


    public static String getNameByCode(Integer value) {
        CraftDictionaryDetailCodeStatus[] values = values();

        for (CraftDictionaryDetailCodeStatus cropStatus : values) {
            if (cropStatus.getValue().equals(value)) {
                return cropStatus.getCode();
            }
        }
        return null;
    }
    public static String getNameByValueName(String valueName) {
        CraftDictionaryDetailCodeStatus[] values = values();

        for (CraftDictionaryDetailCodeStatus cropStatus : values) {
            if (cropStatus.getValueName().equals(valueName)) {
                return cropStatus.getCode();
            }
        }
        return null;
    }
    public String getCode() {
        return code;
    }

    public Integer getValue() {
        return value;
    }

    public String getValueName() {
        return valueName;
    }
}
