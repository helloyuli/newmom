package com.cnatii.mom.common.enums.wms;

import lombok.Getter;

/**
 * 发货明细，发货状态
 *
 * @author fyname
 * @date 2023/10/14
 */
@Getter
public enum SendStatus {
    /**
     * 已发货
     */
    ONSEND("已发货", 2),
    /**
     * 正在发货
     */
    GOSEND("正在发货", 1),
    /**
     * 未发货
     */
    OFFSEND("未发货", 0);

    /**
     * 状态码
     */
    private final String code;

    /**
     * 状态值
     */
    private final Integer value;

    /**
     * 构造方法
     *
     * @param code  状态码
     * @param value 状态值
     */
    SendStatus(String code, Integer value) {
        this.code = code;
        this.value = value;
    }

    /**
     * 根据状态值获取状态码
     *
     * @param value 状态值
     * @return 状态码
     */
    public static String getNameByCode(Integer value) {
        SendStatus[] values = values();

        for (SendStatus sendStatus : values) {
            if (sendStatus.getValue().equals(value)) {
                return sendStatus.getCode();
            }
        }
        return null;
    }

}
