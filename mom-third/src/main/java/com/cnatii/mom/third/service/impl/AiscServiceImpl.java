package com.cnatii.mom.third.service.impl;

import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.cnatii.mom.common.core.exception.FeignCatchException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.HttpApiUtil;
import com.cnatii.mom.common.enums.third.ThirdApiCode;
import com.cnatii.mom.common.enums.third.ThirdAppId;
import com.cnatii.mom.common.log.dto.ThirdApiLogEntity;
import com.cnatii.mom.common.log.service.EsThirdApiLogService;
import com.cnatii.mom.common.third.dto.aisc.*;
import com.cnatii.mom.third.biz.ThirdSystemIntegratorBiz;
import com.cnatii.mom.third.entity.ThirdSystemIntegrator;
import com.cnatii.mom.third.service.AiscService;
import com.cnatii.mom.third.thirdparty.ApiFlagConstant;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-22
 */
@Service
@Slf4j
public class AiscServiceImpl implements AiscService {
    @Resource
    private ThirdSystemIntegratorBiz biz;
    @Resource
    private EsThirdApiLogService esThirdApiLogService;


    @Override
    public List<ThirdAiscOrderDto> getOrderInfo(ThirdAiscQueryOrderParam queryDto) {
        String json = postAisc("/pubApi/pubThirdApi/zUtilsApi/outApiBus/fetch?apiKey=400AT-1048", ThirdApiCode.GETORDERINFOBYAISC, queryDto);
        //反系列化
        List<ThirdAiscOrderDto> list = JSON.parseObject(json, new TypeReference<>() {
        });
        //todo 获取国家代码不知道为什么会是空的，所以这里再次赋值一次
        JSONArray objects = JSON.parseArray(json);
        for (int i = 0; i < objects.size(); i++) {
            JSONObject jsonObject = objects.getJSONObject(i);
            list.stream().filter(s -> s.getEscmId().equals(jsonObject.getString("escmId"))).findFirst().ifPresent(thirdAiscOrderDto -> {
                if (CommonStringUtils.isBlank(thirdAiscOrderDto.getCountryCode())) {
                    String countryCodeData = jsonObject.getString("countryCode");
                    thirdAiscOrderDto.setCountryCode(countryCodeData);
                }
            });
        }
        return list;
    }


    /**
     * 获取（预下单，最终订单）信息
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ThirdAiscOrderDto }>
     * @author lifuhao
     * @date 2024/12/05 10:29:11
     */
    @Override
    public List<ThirdAiscOrderDto> getFinalOrderInfo(ThirdAiscQueryOrderParam queryDto) {
        String json = postAisc("/pubApi/pubThirdApi/zUtilsApi/outApiBus/fetch?apiKey=400AT-1102", ThirdApiCode.FACTORYPREORDERDATABYAISC, queryDto);
        //反系列化
        List<ThirdAiscOrderDto> list = JSON.parseObject(json, new TypeReference<>() {
        });
        JSONArray objects = JSON.parseArray(json);
        for (int i = 0; i < objects.size(); i++) {
            JSONObject jsonObject = objects.getJSONObject(i);
            list.stream().filter(s -> s.getEscmId().equals(jsonObject.getString("escmId"))).findFirst().ifPresent(thirdAiscOrderDto -> {
                if (CommonStringUtils.isBlank(thirdAiscOrderDto.getCountryCode())) {
                    String countryCodeData = jsonObject.getString("countryCode");
                    thirdAiscOrderDto.setCountryCode(countryCodeData);
                }
            });
        }
        return list;
    }

    @Override
    public List<ThirdAiscOrderFobDto> getOrderFob(ThirdAiscQueryOrderFobParam queryDto) {
        String json = postAisc("/pubApi/pubThirdApi/zUtilsApi/outApiBus/fetch?apiKey=400AT-1105", ThirdApiCode.GETORDERFOB, queryDto);
        return JSON.parseObject(json, new TypeReference<>() {
        });
    }

    @Override
    public void receiveOrderData(List<ThirdAiscReceiveOrderDataParam> param) {
//        postAisc("/pubApi/pubThirdApi/zUtilsApi/inApiBus/receiveData?apiKey=400AT-1049", ThirdApiCode.RECEIVEORDERDATABYAISC, param);
    }

    private String postAisc(String url, ThirdApiCode apiCode, Object queryDto) {
        String json;
        String envUrl;
        ThirdApiLogEntity thirdApiLogEntity = new ThirdApiLogEntity(ApiFlagConstant.AISC_FLAG)
                .setServerName(apiCode.name())
                .setMethod(apiCode.getCode());
        ThirdSystemIntegrator systemIntegrator = biz.queryByAppId(ThirdAppId.AISC, null);
        if (systemIntegrator == null) {
            throw new ServiceException("AISC应用信息未配置");
        }
        try {
            envUrl = systemIntegrator.getAppHost() + url;

            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/json; charset=UTF-8");
            headers.put("sf-inapi-app-key", systemIntegrator.getAppKey());
            long timestamp = System.currentTimeMillis() / 1000;
            headers.put("sf-inapi-timestamp", Long.toString(timestamp));
            String signature = DigestUtils.md5Hex("appkey=" + systemIntegrator.getAppKey() + "&appsecret=" + systemIntegrator.getAppSecret() + "&timestamp=" + timestamp).toUpperCase();
            headers.put("sf-inapi-signature", signature);

            String param = JSON.toJSONString(queryDto);

            thirdApiLogEntity.setUrl(envUrl);
            thirdApiLogEntity.setRequestTime(LocalDateTime.now()).setRequestMessage(param);

            HttpResponse httpResponse = HttpApiUtil.postBody(envUrl, param, headers);
            log.info("请求AISC{}参数:{}", apiCode.getValue(), param);
            if (httpResponse.isOk()) {
                log.info("请求AISC{}返回:{}", apiCode.getValue(), httpResponse.body());
            } else {
                log.error("获取AISC{}信息失败", apiCode.getValue());
                throw new FeignCatchException("AISC 获取" + apiCode.getValue() + "异常,网络请求失败");
            }

            String body = httpResponse.body();
            cn.hutool.json.JSONObject jsonObject = JSONUtil.toBean(body, cn.hutool.json.JSONObject.class);
            int success = jsonObject.getInt("code");
            if (success == 200) {
                json = jsonObject.getJSONObject("data").getStr("results");
                thirdApiLogEntity.setResponseMessage(body);
                esThirdApiLogService.infoLog(thirdApiLogEntity);
            } else {
                String message = jsonObject.getJSONObject("data").getStr("errors");
                log.warn("aisc 获取{}异常:{}", apiCode.getValue(), message);
                thirdApiLogEntity.setMessage(message);
                esThirdApiLogService.errorLog(thirdApiLogEntity);
                throw new FeignCatchException("aisc 获取" + apiCode.getValue() + "异常:" + message);
            }
        } catch (Exception e) {
            if (e instanceof FeignCatchException) {
                throw e;
            }
            log.error("aisc 获取{}异常，参数:{}", apiCode.getValue(), JSON.toJSONString(queryDto), e);
            thirdApiLogEntity.setMessage(e.getMessage());
            esThirdApiLogService.errorLog(thirdApiLogEntity);
            throw new FeignCatchException("aisc 获取" + apiCode.getValue() + "异常，请联系管理员");
        }


        return json;
    }
}
