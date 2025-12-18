package com.cnatii.mom.gateway.constant;

/**
 * @className: GatewayConstant
 * @description: 常量
 * @author: laiweifeng
 * @date: 2023/6/29
 **/
public class GatewayConstant {

    private GatewayConstant() {
    }

    /**
     * 租户编号
     */
    public static final String HEADER_TENANT_ID = "tenant-id";

    /**
     * token
     */
    public static final String HEADER_TOKEN = "Authorization";

    /**
     * 平台
     */
    public static final String HEADER_PLATFORM = "ATPlatform";

    /**
     * 客户端
     */
    public static final String HEADER_CLIENT = "ATClient";

    /**
     * 工厂编号
     */
    public static final String REQUEST_FACTORY_CODE = "factoryCode";

    /**
     * 工厂编号
     */
    public static final String REQUEST_FACTORY_NO = "factoryNo";

    /**
     * 响应码
     */
    public static final String RESPONSE_HTTP_CODE = "code";

    /**
     * api
     */
    public static final String USER_SECURITY_TYPE_API = "api";

    /**
     * dataSet
     */
    public static final String USER_SECURITY_TYPE_DATA_SET = "dataSet";

    /**
     * PASSWORD
     */
    public static final String PASSWORD = "password";

    /**
     * 请求来源
     */
    public static final String SOURCE_PATH = "Source-Path";

    /**
     * 缓存请求体
     */
    public static final String CUSTOM_CACHED_REQUEST_BODY_ATTR = "customCachedRequestBody";

}
