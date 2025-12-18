package com.cnatii.mom.common.core.constant;

/**
 * 全局的key常量 (业务无关的key)
 *
 * @author Lion Li
 */
public final class GlobalConstants {


    /**
     * 三方公共接口租户ID
     */
    public static final String THIRD_TENANT_ID = "third_tenant_id";


    /**
     * 默认租户ID
     */
    public static final String DEFAULT_TENANT_ID = "default_tenant_id";

    /**
     * 任务租户ID
     */
    public static final String JOB_TENANT_ID = "job_tenant_id";
    /**
     * 系统内部接口路由
     */
    public static final String REMOTE_ROUTE = "/remote";
    /**
     * 内网api路由
     */
    public static final String INNER_API_ROUTE = "/api";
    /**
     * 对外APP接口路由
     */
    public static final String PUB_APP_ROUTE = "/pubApp";
    /**
     * 对外WEB接口路由
     */
    public static final String PUB_WEB_ROUTE = "/pubWeb";
    /**
     * 对外api路由
     */
    public static final String PUB_API_ROUTE = "/pubApi";

    /**
     * 全局 redis key (业务无关的key)
     */
    public static final String GLOBAL_REDIS_KEY = "global:";

    /**
     * 验证码 redis key
     */
    public static final String CAPTCHA_CODE_KEY = GLOBAL_REDIS_KEY + "captcha_codes:";

    /**
     * 防重提交 redis key
     */
    public static final String REPEAT_SUBMIT_KEY = GLOBAL_REDIS_KEY + "repeat_submit:";

    /**
     * 限流 redis key
     */
    public static final String RATE_LIMIT_KEY = GLOBAL_REDIS_KEY + "rate_limit:";

    /**
     * 登录错误次数 redis key
     */
    public static final String LOGIN_ERR_CNT_KEY = GLOBAL_REDIS_KEY + "login_err_cnt:";

    /**
     * 三方认证 redis key
     */
    public static final String SOCIAL_AUTH_CODE_KEY = GLOBAL_REDIS_KEY + "social_auth_codes:";
}
