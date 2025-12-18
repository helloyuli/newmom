package com.cnatii.mom.common.enums.crop;

import lombok.Getter;

/**
 * 拉布打印状态
 * 未拉布、已拉布未打菲(部分打菲也算)  、已拉布以打菲(全部打菲)
 * @author fyname
 * @date 2023/09/22
 */
@Getter
public enum TicketPrintStatus {

    /**
     * 未打印
     */
    UNPRINTED("未打印", 1),

    /**
     * 部分打印
     */
    PARTIAL_PRINTING("部分打印", 2),

    /**
     * 全部打印
     */
    PRINT_ALL("全部打印", 3);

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
     * @param code 状态码
     * @param value 状态值
     */
    TicketPrintStatus(String code, Integer value) {
        this.code = code;
        this.value = value;
    }

    /**
     * 根据状态值获取状态码
     * @param value 状态值
     * @return 状态码
     */
    public static String getNameByCode(Integer value) {
        TicketPrintStatus[] values = values();

        for (TicketPrintStatus ticketPrintStatus : values) {
            if (ticketPrintStatus.getValue().equals(value)) {
                return ticketPrintStatus.getCode();
            }
        }
        return null;
    }

    /**
     * 获取状态值
     * @return 状态值
     */
    public String getCode() {
        return code;
    }

    /**
     * 获取状态值
     * @return 状态值
     */
    public Integer getValue() {
        return value;
    }
}
