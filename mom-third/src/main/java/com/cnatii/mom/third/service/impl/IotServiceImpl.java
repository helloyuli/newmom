package com.cnatii.mom.third.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataBasicInfoConfigClient;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.common.enums.data.BasicInfoConfigCodeEnum;
import com.cnatii.mom.common.enums.third.ThirdApiCode;
import com.cnatii.mom.common.enums.third.ThirdAppId;
import com.cnatii.mom.common.log.dto.ThirdApiLogEntity;
import com.cnatii.mom.common.log.service.EsThirdApiLogService;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.dto.iot.IotDeviceEnergyDto;
import com.cnatii.mom.common.third.dto.iot.IotDeviceEnergyParam;
import com.cnatii.mom.third.biz.ThirdSystemIntegratorBiz;
import com.cnatii.mom.third.config.DSKeyConfig;
import com.cnatii.mom.third.dao.iot.IIotDao;
import com.cnatii.mom.third.entity.ThirdSystemIntegrator;
import com.cnatii.mom.third.service.IotService;
import com.cnatii.mom.third.thirdparty.ApiFlagConstant;
import com.cnatii.mom.third.thirdparty.iot.IotDeviceNowEnergyItemVO;
import com.cnatii.mom.third.thirdparty.iot.IotDeviceNowEnergyVO;
import com.cnatii.mom.third.thirdparty.iot.IotResVO;
import com.cnatii.mom.third.thirdparty.iot.IotTokenVO;
import com.cnatii.mom.third.util.HttpUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * @author 吴友彬
 */
@Service
@Slf4j
@DS(DSKeyConfig.IOT)
public class IotServiceImpl implements IotService {
    @Resource
    private ThirdSystemIntegratorBiz biz;
    @Resource
    private IIotDao iIotDao;
    @Resource
    private EsThirdApiLogService esThirdApiLogService;
    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;
    private String appId = "MES";

    @Override
    public List<IotDeviceEnergyDto> getIotDeviceEnergy(IotDeviceEnergyParam param) {
        param.setNamePath(initNamePath(param.getNamePath()));
        return iIotDao.getIotDeviceEnergy(param.getMonitorName(), param.getNamePath(), param.getQueryDate().getYear(), param.getQueryDate().getMonthValue(), param.getMonitorIds());
    }

    private String initNamePath(String namePath) {
        List<BasicInfoConfigDto> parkList = dataBasicInfoConfigClient.queryListByParentCode(LoginHelper.getTenantId(), BasicInfoConfigCodeEnum.IOT_PARK.getCode());
        if (CollUtil.isEmpty(parkList)) {
            throw new ServiceException("IOT园区信息未配置");
        }
        List<String> parkNames = parkList.stream().map(BasicInfoConfigDto::getCode).toList();
        if (StringUtils.isEmpty(namePath)) {
            namePath = parkList.get(0).getCode();
        } else if (!parkNames.contains(namePath)) {
            throw new ServiceException("IOT园区信息不正确，请重新选择");
        }
        return namePath;
    }

    @Override
    public List<IotDeviceEnergyDto> getIotDeviceNowTotalEnergy(IotDeviceEnergyParam param) {
        param.setNamePath(initNamePath(param.getNamePath()));
        List<IotDeviceEnergyDto> list = iIotDao.getIotDeviceNowTotalEnergy(param.getMonitorName(), param.getNamePath());
        for (IotDeviceEnergyDto item : list) {
            IotResVO<IotDeviceNowEnergyVO> res = sendGet(
                    ThirdApiCode.IOTPOWERCONSUMPTION,
                    String.format("/device/api/device/operating/data/getAttrs?deviceCode=%s&bomId=&pageSize=999&currentPage=1", item.getDeviceCode()),
                    new TypeReference<>() {
                    });
            if (res.getCode() != 0) {
                throw new ServiceException("获取当前实时总耗电量异常:" + res.getMsg());
            }
            List<IotDeviceNowEnergyItemVO> modelAttrs = res.getData().getModelAttrs();
            if (modelAttrs == null) {
                continue;
            }
            IotDeviceNowEnergyItemVO iotDeviceNowEnergyItemVO = modelAttrs
                    .stream()
                    .filter(a -> "实际总电能".equals(a.getName()))
                    .findFirst()
                    .orElse(null);
            if (iotDeviceNowEnergyItemVO != null) {
                item.setMaxUsed(new BigDecimal(iotDeviceNowEnergyItemVO.getDefaultValue()));
            }
        }

        return list;
    }

    private <T> IotResVO<T> sendGet(ThirdApiCode apiCode, String url, TypeReference<IotResVO<T>> type) {
        ThirdSystemIntegrator systemIntegrator = biz.queryByAppId(ThirdAppId.IOT, null);
        if (systemIntegrator == null) {
            throw new ServiceException("IOT应用信息未配置");
        }
        ThirdApiLogEntity thirdApiLogEntity = new ThirdApiLogEntity(ApiFlagConstant.IOT_FLAG)
                .setServerName(apiCode.name())
                .setMethod(apiCode.getCode());
        thirdApiLogEntity.setRequestTime(LocalDateTime.now()).setRequestMessage("");
        try {
            String envUrl = systemIntegrator.getAppHost() + url;
            HashMap<String, String> headMaps = MapUtil.newHashMap(10);
            headMaps.put("Content-Type", "application/json");
            headMaps.put("Authorization", "Bearer " + getIotToken(systemIntegrator));
            headMaps.put("appId", appId);
            String strResult = cn.hutool.http.HttpUtil.createGet(envUrl).addHeaders(headMaps).execute().body();

            thirdApiLogEntity.setUrl(envUrl);
            thirdApiLogEntity.setRequestTime(LocalDateTime.now());
            thirdApiLogEntity.setResponseMessage(strResult);
            esThirdApiLogService.infoLog(thirdApiLogEntity);
            return JSON.parseObject(strResult, type);
        } catch (Exception e) {
            log.error("请求IOT异常 :{}", e.getMessage());
            thirdApiLogEntity.setResponseMessage(e.getMessage());
            esThirdApiLogService.errorLog(thirdApiLogEntity);
            throw new ServiceException("IOT获取错误：" + e.getMessage());
        }
    }

    /**
     * 获取IOT token
     */
    private String getIotToken(ThirdSystemIntegrator systemIntegrator) {
        String action = "/device/api/admin/login";
        ThirdApiLogEntity thirdApiLogEntity = new ThirdApiLogEntity(ApiFlagConstant.IOT_FLAG).setUrl(action)
                .setServerName(action)
                .setMethod(action);
        try {
            String key = "iot_user_token_" + systemIntegrator.getAppKey();
            if (RedisUtils.isExistsObject(key)) {
                return RedisUtils.getCacheObject(key);
            }

            Map<String, String> body = MapUtil.newHashMap(10);
            body.put("username", systemIntegrator.getAppKey());
            body.put("password", systemIntegrator.getAppSecret());
            Map<String, String> headMaps = MapUtil.newHashMap(10);
            headMaps.put("Content-Type", "application/json");
            headMaps.put("appId", appId);
            String requestBody = JSON.toJSONString(body);

            thirdApiLogEntity.setRequestTime(LocalDateTime.now()).setRequestMessage(requestBody);

            String strResult = HttpUtil.doPost(systemIntegrator.getAppHost() + action, requestBody, headMaps);
            IotResVO<IotTokenVO> res = JSON.parseObject(strResult, new TypeReference<IotResVO<IotTokenVO>>() {
            });
            if (res.getCode() != 0) {
                throw new ServiceException("IOT获取token异常:" + res.getMsg());
            }
            if (res.getData() == null || StringUtils.isEmpty(res.getData().getAccessToken())) {
                throw new ServiceException("IOT获取token异常:" + strResult);
            }
            String token = res.getData().getAccessToken();
            RedisUtils.setCacheObject(key, token, Duration.ofHours(1));
            thirdApiLogEntity.setResponseMessage(strResult);
            esThirdApiLogService.infoLog(thirdApiLogEntity);
            return res.getData().getAccessToken();
        } catch (Exception e) {
            log.error("请求IOT异常 :{}", e.getMessage());
            thirdApiLogEntity.setResponseMessage(e.getMessage());
            esThirdApiLogService.errorLog(thirdApiLogEntity);
            throw new ServiceException("IOT获取错误：" + e.getMessage());
        }
    }
}
