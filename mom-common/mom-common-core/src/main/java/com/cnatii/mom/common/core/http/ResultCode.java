package com.cnatii.mom.common.core.http;


/**
 * 统一Rest响应结果类型
 *
 * @author linyuan
 * @version 1.0.0
 */
public enum ResultCode {

    /**
     * 操作成功
     * 用于标记响应结果成功
     */
    SUCCESS(0, "success"),

    /**
     * 操作失败
     * 用于标记响应结果失败
     */
    FAIL(2, "fail"),

    /**
     * 无结果集
     * 用于标记响应无结果集
     */
    @Deprecated
    NON_DATA(3, "nonData"),

    /**
     * 地址不存在
     * 用于标记请求访问的地址不存在
     */
    NOT_FOUND(4, "notFound"),

    /**
     * 系统异常
     * 用于标记系统异常
     */
    ERROR(5, "error"),

    /**
     * 入参错误
     * 用于标记请求入参数据错误
     */
    PARAM(6, "param"),


    /**
     * 授权错误
     * 用于标记请求未获取授权
     */
    AUTH(7, "auth"),


    /**
     * 服务忙
     * 用于标记系统繁忙，用来响应服务降级、熔断
     */
    BUSY(8, "系统繁忙，请稍后再试！"),


    /**
     * 未知错误
     * 用于标记系统未处理到的未知异常
     */
    UNKNOWN(9, "unknown");


    private final Integer value;
    private final String dpssage;

    ResultCode(int value, String dpssage) {
        this.value = value;
        this.dpssage = dpssage;
    }

    public static ResultCode valueOf(int value) {
        switch (value) {
            case 1:
                return SUCCESS;
            case 2:
                return FAIL;
            case 3:
                return NON_DATA;
            case 4:
                return NOT_FOUND;
            case 5:
                return ERROR;
            case 6:
                return PARAM;
            case 7:
                return AUTH;
            case 8:
                return BUSY;
            case 9:
                return UNKNOWN;
            default:
                return null;
        }
    }

    public Boolean isEqualToVal(Integer num) {
        if (null == num) {
            return false;
        }

        return value.equals(num.intValue());
    }

    public int getValue() {
        return value;
    }

    public String getMessage() {
        return dpssage;
    }
}
