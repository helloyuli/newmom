package com.cnatii.mom.third.thirdparty.aop;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.log.dto.ThirdApiLogEntity;
import com.cnatii.mom.common.log.service.EsThirdApiLogService;
import com.cnatii.mom.third.thirdparty.ApiFlagConstant;
import com.cnatii.mom.third.util.HttpUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;

import java.time.LocalDateTime;
import java.util.HashMap;

/**
 * @className: CscmClient
 * @description: CscmClient
 * @author: laiweifeng
 * @date: 2021/8/31
 **/
@Slf4j
@Component
public class DefaultAopClient implements IAopClient {

    @Resource
    private EsThirdApiLogService esThirdApiLogService;

    @Autowired
    private AopConfig aopConfig;

    /**
     * 发送一个post请求
     *
     * @param reqUrl
     * @param params
     * @param <T>
     * @return
     */
    public <T> T post(String reqUrl, Object params, TypeReference<T> type) {
        String fullUrl = aopConfig.getUrl() + "/" + reqUrl;
        String json = JSON.toJSONString(params);
        HashMap<String, String> header = getHeader();
        log.info("request json :{}", json);
        log.info("request head :{}", header);

        ThirdApiLogEntity thirdApiLogEntity = new ThirdApiLogEntity(ApiFlagConstant.MDM_FLAG).setUrl(fullUrl)
                .setMethod(reqUrl);
        thirdApiLogEntity.setRequestTime(LocalDateTime.now()).setRequestMessage(json);
        try {
            String strResult = HttpUtil.doPost(fullUrl, json, header);
            log.info("response result长度 :{}", strResult.length());
            thirdApiLogEntity.setResponseMessage(strResult);
            esThirdApiLogService.infoLog(thirdApiLogEntity);
            return JSON.parseObject(strResult, type);
        } catch (Exception e) {
            log.error("请求异常 :{}", e.getMessage());
            esThirdApiLogService.errorLog(thirdApiLogEntity.setMethod(e.getMessage()));
            throw new ServiceException(e.getMessage());
        }
    }

    private HashMap<String, String> getHeader() {
        String timestamp = String.valueOf(System.currentTimeMillis());
        HashMap<String, String> header = new HashMap<>();
        header.put("op-api-key", aopConfig.getAppKey());
        header.put("op-api-timestamp", timestamp);
        header.put("op-api-sign", DigestUtils.md5DigestAsHex(String.format("%s%s%s", aopConfig.getAppKey(), aopConfig.getAppSecret(), timestamp).getBytes()));
        return header;
    }
}
