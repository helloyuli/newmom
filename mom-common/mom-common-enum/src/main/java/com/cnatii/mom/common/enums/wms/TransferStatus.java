package com.cnatii.mom.common.enums.wms;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;


/**
 * 调拨审核状态(0:待审核 1:已审核)
 * <p>
 * 描述：调拨状态
 * 创建人: lifuhao
 * 创建时间: 2024/07/12 09:44:34
 */
@Getter
public enum TransferStatus implements EnumMessage {

    /**
     * Audit ok transfer status.
     */
    AUDIT_OK("已审核", 1),
    /**
     * Audit transfer status.
     */
    AUDIT("待审核", 0);
    private final Integer code;
    private final String name;

    TransferStatus(String name, Integer code) {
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
        TransferStatus[] values = values();

        for (TransferStatus data : values) {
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
