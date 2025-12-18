package com.cnatii.mom.third.thirdparty.sap;


import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.HttpApiUtil;
import com.cnatii.mom.common.log.dto.ThirdApiLogEntity;
import com.cnatii.mom.common.log.service.EsThirdApiLogService;
import com.cnatii.mom.third.thirdparty.ApiFlagConstant;
import com.cnatii.mom.third.thirdparty.sap.model.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * @className: SapClient
 * @description: SAP 客户端
 * @author: zhuangwj
 * @date: 2021/7/13
 **/

@Component
@Slf4j
public class SapClient {

    private static final String BUSINESS_KEY = "E_RESPONSE";
    private static final String REQUEST_ERR_MSG = "请求异常 :{}";

    @Autowired
    private SapConfig config;
    @Autowired
    private EsThirdApiLogService esThirdApiLogService;

    /**
     * mes  sap 业务请求
     *
     * @param methodName  方法名
     * @param serviceName 服务名
     * @param params      参数
     * @param <T>         返回数据类型
     * @return
     */
    public <T> SapResponseMessageDetail<T> businessPostHq(String methodName, String serviceName, Object params) {


        Map<String, SapResponseResult<T>> resultMap = post(methodName, serviceName, params, false);
        if (resultMap == null || resultMap.get(BUSINESS_KEY) == null) {
            return null;
        }
        SapResponseResult<T> sapResponse = resultMap.get(BUSINESS_KEY);
        return Optional.of(sapResponse.getMessage().getRspItem()).orElse(null);
    }

    /**
     * mes  sap 业务请求
     *
     * @param methodName  方法名
     * @param serviceName 服务名
     * @param params      参数
     * @param <T>         返回数据类型
     * @return
     */
    public <T> SapResponseMessageDetail<T> businessPost(String methodName, String serviceName, Object params) {
        Map<String, SapResponseResult<T>> resultMap = post(methodName, serviceName, params, true);
        if (resultMap == null || resultMap.get(BUSINESS_KEY) == null) {
            return null;
        }
        SapResponseResult<T> sapResponse = resultMap.get(BUSINESS_KEY);
        return Optional.ofNullable(sapResponse.getMessage().getRspItem()).orElse(null);
    }

    /**
     * mes  sap 业务请求
     *
     * @param methodName  方法名
     * @param serviceName 服务名
     * @param params      参数
     * @param <T>         返回数据类型
     * @return
     */
    public <T> List<SapResponseMessageDetail<T>> businessPostNew(String methodName, String serviceName, Object params) {
        Map<String, SapResponseSetResult<T>> resultMap = postNew(methodName, serviceName, params, true);
        if (resultMap == null || resultMap.get(BUSINESS_KEY) == null) {
            return null;
        }
        SapResponseSetResult<T> sapResponse = resultMap.get(BUSINESS_KEY);
        return Optional.ofNullable(sapResponse.getMessage().getRspItem()).orElse(null);
    }

    /**
     * sap 接口基础调用
     *
     * @param methodName  方法名
     * @param serviceName 服务名
     * @param params      参数
     * @param <T>         返回数据类型
     * @return
     */
    public <T> Map<String, SapResponseResult<T>> post(String methodName, String serviceName, Object params, boolean isMes) {

        SapRequestBase base = SapRequestBase.create(config, serviceName, isMes);
        SapRequestMessage<Object> sapRequestMessage = new SapRequestMessage<>(params);
        SapRequest<Object> sapRequest = new SapRequest<>(base, sapRequestMessage);
        Map<String, SapResponseResult<T>> result = null;
        String json = toJsonString(sapRequest);
        String url = config.getUrl() + methodName;

        log.info("回传sap请求request json :{}", json);
        log.info("回传sap请求request url :{}", url);

        ThirdApiLogEntity thirdApiLogEntity = new ThirdApiLogEntity(ApiFlagConstant.SAP_FLAG).setUrl(url)
                .setServerName(serviceName)
                .setMethod(methodName);
        thirdApiLogEntity.setRequestTime(LocalDateTime.now()).setRequestMessage(json);

        try {
            HttpResponse httpResponse = HttpApiUtil.postBody(url, json, null);

            if (!httpResponse.isOk()) {
                log.error(REQUEST_ERR_MSG, httpResponse.getStatus());
                throw new ServiceException("请求Sap异常");
            } else {
                String body = httpResponse.body();
                result = JSON.parseObject(body, new TypeReference<HashMap<String, SapResponseResult<T>>>() {
                });
                thirdApiLogEntity.setResponseMessage(body);
                esThirdApiLogService.infoLog(thirdApiLogEntity);

                log.info("回传sap响应body:{}", body);
            }

        } catch (Exception e) {
            log.error(REQUEST_ERR_MSG, e.getMessage());
            thirdApiLogEntity.setMessage(e.getMessage());
            esThirdApiLogService.errorLog(thirdApiLogEntity);
            throw new ServiceException(e.getMessage());
        }
        return result;
    }

    /**
     * sap 接口基础调用
     *
     * @param methodName  方法名
     * @param serviceName 服务名
     * @param params      参数
     * @param <T>         返回数据类型
     * @return
     */
    public <T> Map<String, SapResponseSetResult<T>> postNew(String methodName, String serviceName, Object params, boolean isMes) {

        SapRequestBase base = SapRequestBase.create(config, serviceName, isMes);
        SapRequestMessage<Object> sapRequestMessage = new SapRequestMessage<>(params);
        SapRequest<Object> sapRequest = new SapRequest<>(base, sapRequestMessage);
        Map<String, SapResponseSetResult<T>> result = null;
        String json = toJsonString(sapRequest);
        String url = config.getUrl() + methodName;

        log.info("回传sap请求request json :{}", json);
        log.info("回传sap请求request url :{}", url);

        ThirdApiLogEntity thirdApiLogEntity = new ThirdApiLogEntity(ApiFlagConstant.SAP_FLAG).setUrl(url)
                .setServerName(serviceName)
                .setMethod(methodName);
        thirdApiLogEntity.setRequestTime(LocalDateTime.now()).setRequestMessage(json);

        try {
            HttpResponse httpResponse = HttpApiUtil.postBody(url, json, null);

            if (!httpResponse.isOk()) {
                log.error(REQUEST_ERR_MSG, httpResponse.getStatus());
                throw new ServiceException("请求Sap异常");
            } else {
                String body = httpResponse.body();
                result = JSON.parseObject(body, new TypeReference<HashMap<String, SapResponseSetResult<T>>>() {
                });
                thirdApiLogEntity.setResponseMessage(body);
                esThirdApiLogService.infoLog(thirdApiLogEntity);

                log.info("回传sap响应body:{}", body);
            }

        } catch (Exception e) {
            log.error(REQUEST_ERR_MSG, e.getMessage());
            thirdApiLogEntity.setMessage(e.getMessage());
            esThirdApiLogService.errorLog(thirdApiLogEntity);
            throw new ServiceException(e.getMessage());
        }
        return result;
    }

    /**
     * mes  sap 业务请求--RSP_ITEM为数组结构体
     *
     * @param methodName  方法名
     * @param serviceName 服务名
     * @param params      参数
     * @param <T>         返回数据类型
     * @return
     */
    public <T> SapResponseArrMessage<T> businessPostArr(String methodName, String serviceName, Object params) {
        Map<String, SapResponseArrResult<T>> resultMap = postArr(methodName, serviceName, params, true);
        if (resultMap == null || resultMap.get(BUSINESS_KEY) == null) {
            return null;
        }
        SapResponseArrResult<T> sapResponse = resultMap.get(BUSINESS_KEY);
        return Optional.ofNullable(sapResponse.getMessage()).orElse(null);
    }

    /**
     * sap 接口基础调用--RSP_ITEM为数组结构体
     *
     * @param methodName  方法名
     * @param serviceName 服务名
     * @param params      参数
     * @param <T>         返回数据类型
     * @return
     */
    public <T> Map<String, SapResponseArrResult<T>> postArr(String methodName, String serviceName, Object params, boolean isMes) {

        SapRequestBase base = SapRequestBase.create(config, serviceName, isMes);
        SapRequestMessage<Object> sapRequestMessage = new SapRequestMessage<>(params);
        SapRequest<Object> sapRequest = new SapRequest<>(base, sapRequestMessage);
        Map<String, SapResponseArrResult<T>> result = null;
        String json = toJsonString(sapRequest);
        String url = config.getUrl() + methodName;
        log.info("request json :{}", json);

        ThirdApiLogEntity thirdApiLogEntity = new ThirdApiLogEntity(ApiFlagConstant.SAP_FLAG).setUrl(url)
                .setServerName(serviceName)
                .setMethod(methodName);
        thirdApiLogEntity.setRequestTime(LocalDateTime.now()).setRequestMessage(json);
        try {
            HttpResponse httpResponse = HttpApiUtil.postBody(url, json, null);
            if (!httpResponse.isOk()) {
                log.error(REQUEST_ERR_MSG, httpResponse.getStatus());
            } else {
                String body = httpResponse.body();
                result = JSON.parseObject(body, new TypeReference<HashMap<String, SapResponseArrResult<T>>>() {
                });
                thirdApiLogEntity.setResponseMessage(body);
                esThirdApiLogService.infoLog(thirdApiLogEntity);
            }
        } catch (Exception e) {
            log.error(REQUEST_ERR_MSG, e.getMessage());
            thirdApiLogEntity.setMessage(e.getMessage());
            esThirdApiLogService.errorLog(thirdApiLogEntity);
        }
        return result;
    }

    /**
     * sap参数转json
     *
     * @param sapRequest
     * @return
     */
    private String toJsonString(SapRequest<Object> sapRequest) {
        HashMap<String, SapRequest<Object>> map = new HashMap<>(1);
        map.put("I_REQUEST", sapRequest);
        return JSON.toJSONString(map);//, pascalCasSerializeConfig, SerializerFeature.WriteMapNullValue
    }

    /**
     * mes  sap 业务请求--RSP_ITEM为数组结构体
     *
     * @param methodName  方法名
     * @param serviceName 服务名
     * @param params      参数
     * @param <T>         返回数据类型
     * @return
     */
    public <T> SapResponseMessageItem<T> businessPostItemArr(String methodName, String serviceName, Object params) {
        Map<String, SapResponseItemArrResult<T>> resultMap = businessPostItemArr(methodName, serviceName, params, true);
        if (resultMap == null || resultMap.get(BUSINESS_KEY) == null) {
            return null;
        }
        SapResponseItemArrResult<T> sapResponse = resultMap.get(BUSINESS_KEY);
        return Optional.ofNullable(sapResponse.getMessage()).orElse(null);
    }

    /**
     * sap 接口基础调用--RSP_ITEM为数组结构体
     *
     * @param methodName  方法名
     * @param serviceName 服务名
     * @param params      参数
     * @param <T>         返回数据类型
     * @return
     */
    public <T> Map<String, SapResponseItemArrResult<T>> businessPostItemArr(String methodName, String serviceName, Object params, boolean isMes) {

        SapRequestBase base = SapRequestBase.create(config, serviceName, isMes);
        SapRequestSimple sapRequest = new SapRequestSimple(base, params);
        Map<String, SapResponseItemArrResult<T>> result = null;
        HashMap<String, SapRequestSimple> map = new HashMap<>(1);
        map.put("I_REQUEST", sapRequest);
        JSON.toJSONString(map);
        String json = JSON.toJSONString(map);
        String url = config.getUrl() + methodName;
        log.info("request json :{}", json);

        try {
            HttpResponse httpResponse = HttpApiUtil.postBody(url, json, null);
            if (!httpResponse.isOk()) {
                log.error(REQUEST_ERR_MSG, httpResponse.getStatus());
            } else {
                String body = httpResponse.body();
                result = JSON.parseObject(body, new TypeReference<HashMap<String, SapResponseItemArrResult<T>>>() {
                });
            }
        } catch (Exception e) {
            log.error(REQUEST_ERR_MSG, e.getMessage());
        }
        return result;
    }

}
