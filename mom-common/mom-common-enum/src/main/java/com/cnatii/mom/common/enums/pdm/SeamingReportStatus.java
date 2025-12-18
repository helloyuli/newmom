package com.cnatii.mom.common.enums.pdm;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;

/**
 * 缝制报工审核状态
 */
@Getter
public enum SeamingReportStatus implements EnumMessage {


    /**
     * Wait seaming report status.
     */
    WAIT("待审核", (byte)0),
    /**
     * Adopt seaming report status.
     */
    ADOPT("审核通过", (byte)1),
    /**
     * Not adopt seaming report status.
     */
    NOT_ADOPT("审核不通过", (byte)2);
    private final Byte code;
    private final String name;

    SeamingReportStatus(String name, Byte code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Byte code) {
        SeamingReportStatus[] values = values();

        for (SeamingReportStatus data : values) {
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
