package com.cnatii.mom.common.enums.hanger;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 报工类型(1-单件流,2-包流)
 *
 * @author WangY
 * @date 2025/03/20
 */
@Getter
public enum ReportType implements EnumMessage {


    /**
     * 单件流
     */
    SINGLE("单件流", 1),
    /**
     * 包流
     */
    PACKAGE("包流", 2);
    private final Integer code;
    private final String name;

    ReportType(String name, Integer code) {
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
        ReportType[] values = values();

        for (ReportType data : values) {
            if (data.getCode().equals(code)) {
                return data.getName();
            }
        }
        return null;
    }

    @Override
    public String getValue() {
        return String.valueOf(this.code);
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
