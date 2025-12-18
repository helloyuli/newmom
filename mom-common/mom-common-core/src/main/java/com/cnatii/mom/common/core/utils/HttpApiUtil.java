package com.cnatii.mom.common.core.utils;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;

import java.util.Map;

/**
 * @ClassName OpenApiUtil
 * @Description openapi访问工具类
 * @Author fyname
 * @Date 2023-09-18 10:25
 * @Version 1.0
 */

public class HttpApiUtil {

    private static int timeout = 20000000;

    public static HttpResponse get(String url, Map<String, String> headers) {
        HttpResponse response = null;
        response = HttpRequest.get(url).timeout(timeout)
                .header("Content-Type", "application/json")
                .headerMap(headers, false).execute();
        return response;
    }


    /**
     * 发送post请求
     *
     * @param urlString 网址
     * @param paramMap  post表单数据
     * @return 返回数据
     */
    public static HttpResponse postForm(String urlString, Map<String, String> headers, Map<String, Object> paramMap) {
        return HttpRequest.post(urlString).form(paramMap)
                .headerMap(headers, false).execute();
    }

    /**
     * post请求
     *
     * @param json
     * @param url
     * @return
     */
    public static HttpResponse postBody(String url, String json, Map<String, String> headers) {
        /**
         ** headerMap是添加的请求头，
         body是传入的参数，这里选择json，后端使用@RequestBody接收
         */
        HttpResponse response = null;
        response = HttpRequest.post(url)
                .headerMap(headers, false)
                .body(json)
                .timeout(timeout)
                .execute();

        return response;
    }

}
