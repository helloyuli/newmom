package com.cnatii.mom.hanger.ina.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.InaResult;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.LogType;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.hanger.api.InaApi;
import com.cnatii.mom.hanger.ina.service.InaStorageService;
import com.cnatii.mom.hanger.ina.vo.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 衣拿空中物流API对接控制器
 * @author zhangyu
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/ina_storage")
public class InaStorageController {
	
    private final InaStorageService inaService;
    private final InaApi inaApi;
    
    /**
     * 鸟勾载具重定位
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/carrier_relocation_storage")
    public InaResult carrierRelocation(@RequestBody InaCarrierParam param) {
        log.info("鸟勾载具重定位: {}", param);
        HangerStorageLocation location = inaService.carrierRelocation(param);
        log.info("鸟勾载具重定位返回: {}", location);
        return InaResult.success(param.getSeq(), location);
    }
    
    /**
     * 鸟勾载具进站
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/carrier_in_storage")
    public InaResult carrierIn(@RequestBody InaCarrierParam param) {
        log.info("鸟勾载具进站: {}", param);
        inaService.carrierIn(param);
        return InaResult.success(param.getSeq(), param);
    }
    
    /**
     * 鸟勾载具等待出站
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/carrier_out_storage")
    public InaResult carrierOut(@RequestBody InaCarrierParam param) {
        log.info("鸟勾载具等待出站: {}", param);
        Map<String, Object> map = null;
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_OUT_REPEAT + param.getStation_code() + ":" + param.getCarrier_code();
        if (RedisUtils.isExistsObject(redisKey)) {
            log.error("ina重复请求out接口, redisKey: {}", redisKey);
            map = RedisUtils.getCacheObject(redisKey);
        } else {
            map = inaService.carrierOut(param);
            if (CollUtil.isNotEmpty(map)) {
                // 防止ina重复请求out接口, 导致多次出站计算 数据不准
                RedisUtils.setCacheObject(redisKey, map, Duration.ofSeconds(36));
            }
        }
        log.info("鸟勾载具等待出站返回: {}", map);
        return InaResult.success(param.getSeq(), map);
    }
    
    /**
     * 设备属性更新（硬满）
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/set_hardware_full")
    public InaResult deviceAttribute(@RequestBody DeviceAttributeParam param) {
        log.info("鸟勾设备属性更新: {}", param);
        inaService.deviceAttribute(param);
        return InaResult.success(param.getSeq(), new HashMap<>());
    }
    
    /**
     * 当前线载具信息查询
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/carrier_query_storage")
    public InaResult carrierQuery(@RequestBody InaCarrierParam param) {
        log.info("鸟勾线当前线载具信息查询: {}", param);
        List<HangerQuery> list = inaService.carrierQuery(param);
        //log.info("鸟勾线当前线载具信息返回: {}", list);
        return InaResult.success(param.getSeq(), list);
    }
    
    /**
     * 单个载具信息查询
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/carrier_query_single_storage")
    public InaResult carrierQuerySingle(@RequestBody InaCarrierParam param) {
        log.info("鸟勾线单个载具信息查询: {}", param);
        HangerQuery query = inaService.carrierQuerySingle(param.getCarrier_code());
        log.info("鸟勾线单个载具信息返回: {}", query);
        return InaResult.success(param.getSeq(), query);
    }
    
    /**
     * 鸟勾载具完工补偿
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/comp_operation_storage")
    public InaResult compOperationStorage(@RequestBody CompOperationParam param) {
        log.info("鸟勾载具完工补偿: {}", param);
        HangerStorageLocation location = inaService.compOperation(param);
        log.info("鸟勾载具完工补偿返回: {}", location);
        return InaResult.success(param.getSeq(), location);
    }

}
