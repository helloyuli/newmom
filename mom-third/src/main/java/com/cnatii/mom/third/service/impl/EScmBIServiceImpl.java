package com.cnatii.mom.third.service.impl;

import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.cnatii.mom.common.core.exception.FeignCatchException;
import com.cnatii.mom.common.core.utils.HttpApiUtil;
import com.cnatii.mom.common.enums.third.ThirdApiCode;
import com.cnatii.mom.common.log.dto.ThirdApiLogEntity;
import com.cnatii.mom.common.log.service.EsThirdApiLogService;
import com.cnatii.mom.common.third.dto.escm.*;
import com.cnatii.mom.third.entity.ThirdTransferSummary;
import com.cnatii.mom.third.service.EScmBIService;
import com.cnatii.mom.third.thirdparty.ApiFlagConstant;
import com.cnatii.mom.third.thirdparty.escm.EscmBIConfig;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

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
public class EScmBIServiceImpl implements EScmBIService {
    @Resource
    private EscmBIConfig config;
    @Resource
    private EsThirdApiLogService esThirdApiLogService;

    @Override
    public List<ThirdTransferSummary> getTransferSummaryList() {
        List<String> seasonList = new ArrayList<>();
        //获取季度
        for (int i = 0; i < config.getYearNum(); i++) {
            String year = String.valueOf(LocalDateTime.now().minusYears(i).getYear()).substring(2);
            seasonList.add(year + "q1");
            seasonList.add(year + "q2");
            seasonList.add(year + "q3");
            seasonList.add(year + "q4");
        }
        String[] brandList = config.getBrandList().split(",");
        List<ThirdTransferSummary> dataList = new ArrayList<>();
        for (String brand : brandList) {
            for (String season : seasonList) {
                ThirdEScmTransferSummaryQueryDto queryDto = ThirdEScmTransferSummaryQueryDto
                        .builder()
                        .brand(brand)
                        .season(season)
                        .build();
                List<ThirdTransferSummary> list = JSON.parseObject(getThirdEScmBIData(ThirdApiCode.DEVFACTOBI, queryDto), new TypeReference<>() {
                });
                dataList.addAll(list);
            }
        }
        return dataList;
    }

    private String getThirdEScmBIData(ThirdApiCode apiCode, Object queryDto) {
        String json;
        String envUrl;
        ThirdApiLogEntity thirdApiLogEntity = new ThirdApiLogEntity(ApiFlagConstant.ESCM_FLAG)
                .setServerName(apiCode.name())
                .setMethod(apiCode.getCode());
        try {
            envUrl = config.getUrl() + apiCode.getCode();
            String param = JSON.toJSONString(queryDto);
            thirdApiLogEntity.setUrl(envUrl);
            thirdApiLogEntity.setRequestTime(LocalDateTime.now()).setRequestMessage(param);
            //设置超时时间
            HttpResponse httpResponse = HttpApiUtil.postBody(envUrl, param, new HashMap<>());
            if (httpResponse.isOk()) {
                log.info(httpResponse.body());
            } else {
                log.error("获取ESCM{}信息失败", apiCode.getValue());
                throw new FeignCatchException("escm 获取" + apiCode.getValue() + "异常,网络请求失败");
            }
            String body = httpResponse.body();
            JSONObject jsonObject = JSON.parseObject(body);
            Integer success = jsonObject.getInteger("ResponseType");

            if (success.equals(1)) {
                json = jsonObject.getString("Content");
                thirdApiLogEntity.setResponseMessage(body);
                esThirdApiLogService.infoLog(thirdApiLogEntity);
            } else {
                String message = jsonObject.getString("Message");
                log.error("escm 获取{}异常:{}", apiCode.getValue(), message);
                thirdApiLogEntity.setMessage(message);
                esThirdApiLogService.errorLog(thirdApiLogEntity);
                throw new FeignCatchException("escm 获取" + apiCode.getValue() + "异常:" + message);
            }
        } catch (Exception e) {
            if (e instanceof FeignCatchException) {
                throw e;
            }
            log.error("escm 获取{}异常，参数:", apiCode.getValue(), JSON.toJSONString(queryDto), e);
            thirdApiLogEntity.setMessage(e.getMessage());
            esThirdApiLogService.errorLog(thirdApiLogEntity);
            throw new FeignCatchException("escm 获取" + apiCode.getValue() + "异常");
        }


        return json;
    }
}
