package com.cnatii.mom.common.enums.wms;

import com.cnatii.mom.common.enums.util.EnumMessage;
import lombok.Getter;


/**
 * 调拨审核结果(0:不通过 1:通过)
 * <p>
 * 描述：调拨审核结果
 * 创建人: lifuhao
 * 创建时间: 2024/07/12 09:44:34
 */
@Getter
public enum TransferResultStatus implements EnumMessage {

    /**
     * Pass transfer result status.
     */
    PASS("通过", 1),
    /**
     * No pass transfer result status.
     */
    NO_PASS("不通过", 0);
    private final Integer code;
    private final String name;

    TransferResultStatus(String name, Integer code) {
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
        TransferResultStatus[] values = values();

        for (TransferResultStatus data : values) {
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
