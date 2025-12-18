package com.cnatii.mom.common.core.constant;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

/**
 * 通用常量信息
 *
 * @author ruoyi
 */
public final class Constants {

    /**
     * UTF-8 字符集
     */
    public static final String UTF8 = "UTF-8";

    /**
     * GBK 字符集
     */
    public static final String GBK = "GBK";

    /**
     * www主域
     */
    public static final String WWW = "www.";

    /**
     * http请求
     */
    public static final String HTTP = "http://";

    /**
     * https请求
     */
    public static final String HTTPS = "https://";

    /**
     * 通用成功标识
     */
    public static final String SUCCESS = "0";

    /**
     * 通用失败标识
     */
    public static final String FAIL = "1";

    /**
     * 登录成功
     */
    public static final String LOGIN_SUCCESS = "Success";

    /**
     * 注销
     */
    public static final String LOGOUT = "Logout";

    /**
     * 注册
     */
    public static final String REGISTER = "Register";

    /**
     * 登录失败
     */
    public static final String LOGIN_FAIL = "Error";

    /**
     * 验证码有效期（分钟）
     */
    public static final Integer CAPTCHA_EXPIRATION = 2;

    /**
     * 令牌
     */
    public static final String TOKEN = "token";

    /**
     * 顶级部门id
     */
    public static final Long TOP_PARENT_ID = 0L;

    /**
     * 网关swagger放行地址
     */
    public static final List<String> SWAGGER_GATEWAY = Arrays.asList("/favicon.ico", "/actuator/**", "/doc.html", "/webjars/**", "/swagger-resources", "/v3/**", "/account/v3/**", "/auth/v3/**", "/system/v3/**", "/monitor/v3/**", "/resource/v3/**", "/data/v3/**", "/third/v3/**", "/product/v3/**", "/swagger-ui.html", "/swagger-resources/configuration/ui", "/swagger-resources/configuration/security");

    /**
     * app swagger放行地址
     */
    public static final List<String> SWAGGER_APP = Arrays.asList("/favicon.ico", "/actuator/**", "/doc.html", "/webjars/**", "/swagger-resources", "/v3/**", "/swagger-ui.html", "/swagger-resources/configuration/ui", "/swagger-resources/configuration/security");


    /**
     * 裁次计划下发
     */
    public static final String TOPIC_CROP_PLAN = "cropPlan";


    /**
     * 菲票打印下发
     */
    public static final String TOPIC_CROP_PRINT = "cropPrint";


    /**
     * 分析系数
     */
    public static final BigDecimal PROCESS_LIB = new BigDecimal("0.7");
}

