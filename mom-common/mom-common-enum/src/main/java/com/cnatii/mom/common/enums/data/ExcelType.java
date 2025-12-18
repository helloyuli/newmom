package com.cnatii.mom.common.enums.data;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * excel表格后缀名类型
 *
 * @author hcy
 */
@Getter
public enum ExcelType implements EnumMessage {

    /**
     * xls
     */
    XLS("xls", "xls"),

    /**
     * xlsx
     */
    XLSX("xlsx", "xlsx"),

    /**
     * csv
     */
    CSV("csv", "csv");

    /**
     * code
     */
    private final String code;

    /**
     * name
     */
    private final String name;

    /**
     * 构造方法
     *
     * @param name 名称
     * @param code 代码
     */
    ExcelType(String name, String code) {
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
        ExcelType[] values = values();

        for (ExcelType fileType : values) {
            if (fileType.getCode().equals(code)) {
                return fileType.getName();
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
        return this.code;
    }

    /**
     * 获取name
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
