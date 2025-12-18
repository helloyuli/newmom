package com.cnatii.mom.third.thirdparty.aop;

import com.alibaba.fastjson.TypeReference;

public interface IAopClient {
    /**
     * 发送一个post请求
     * @param reqUrl
     * @param params
     * @return
     * @param <T>
     */
    <T> T post(String reqUrl, Object params, TypeReference<T> type);
}
