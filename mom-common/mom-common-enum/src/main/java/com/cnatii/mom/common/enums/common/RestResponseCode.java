package com.cnatii.mom.common.enums.common;

/**
 * The enum Rest response code.
 */
public enum RestResponseCode {

    /**
     * Req success rest response code.
     */
    REQ_SUCCESS("200", "请求成功"),
    /**
     * Req fail rest response code.
     */
    REQ_FAIL("500", "服务错误"),
    /**
     * Unauthorized rest response code.
     */
    UNAUTHORIZED("401", "认证失败"),
    /**
     * Forbidden rest response code.
     */
    FORBIDDEN("402", "没有访问权限"),
    /**
     * Not r ol e rest response code.
     */
    NOT_ROLE("403", "没有访问角色"),
    /**
     * Not data sets rest response code.
     */
    NOT_DATA_SETS("405", "没有权限访问数据集"),
    /**
     * The Unsupported media type.
     */
    UNSUPPORTED_MEDIA_TYPE("415", "Unsupported Media Type"),
    /**
     * The Method not allowed.
     */
    METHOD_NOT_ALLOWED("405", "Method Not Allowed"),
    /**
     * The Not found.
     */
    NOT_FOUND("404", "Not Found"),

    /**
     * Base exception rest response code.
     */
    BASE_EXCEPTION("501", "业务执行错误"),
    /**
     * Not permission rest response code.
     */
    NOT_PERMISSION("502", "没有对应权限"),
    /**
     * 已从其他地方登陆
     */
    USER_ALREADY_LOGGED_IN("401", "用户已在其他地方登录"),
    /**
     * App id empty rest response code.
     */
    APP_ID_EMPTY("40001", "appid 不能为空"),
    /**
     * Req id empty rest response code.
     */
    REQ_ID_EMPTY("40002", "reqid 不能为空"),
    /**
     * Sign empty rest response code.
     */
    SIGN_EMPTY("40003", "sign 不能为空"),
    /**
     * Api sign empty rest response code.
     */
    API_SIGN_EMPTY("40006", "apisign 不能为空"),
    /**
     * Sign error rest response code.
     */
    SIGN_ERROR("40004", "sign 签名错误"),
    /**
     * Timestamp empty rest response code.
     */
    TIMESTAMP_EMPTY("40005", "timestamp 不能为空"),
    /**
     * Exp data rest response code.
     */
    EXP_DATA("40006", "参数异常"),
    /**
     * Data out range rest response code.
     */
    DATA_OUT_RANGE("40007", "数据超出范围"),
    /**
     * Not found client rest response code.
     */
    NOT_FOUND_CLIENT("50001", "服务找不到配置信息"),
    /**
     * Not found token rest response code.
     */
    NOT_FOUND_TOKEN("50005", "Token配置不能空"),
    /**
     * Token error rest response code.
     */
    TOKEN_ERROR("50006", "Token 校验错误");

    private String code;

    private String msg;

    RestResponseCode(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    /**
     * Gets code.
     *
     * @return the code
     */
    public String getCode() {
        return code;
    }

    /**
     * Gets msg.
     *
     * @return the msg
     */
    public String getMsg() {
        return msg;
    }

}
