package com.cnatii.mom.hanger.api;

import cn.hutool.core.net.NetUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.HttpResponse;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.InaResult;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.core.utils.HttpApiUtil;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.hanger.InaApiUrlConstant;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.resource.client.ThirdApiLogClient;
import com.cnatii.mom.common.resource.dto.add.ThirdApiLogAddDto;
import com.cnatii.mom.hanger.ina.vo.TagInfo;
import com.cnatii.mom.hanger.properties.InaProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;

/**
 * 衣拿API对接
 *
 * @author admin
 */
@RequiredArgsConstructor
@Slf4j
@Component
public class InaApi {


    private final InaProperties inaProperties;

    private final ThirdApiLogClient thirdApiLogClient;


    /**
     * 通知衣拿有登陆信息
     *
     * @param lineCode     生产线号
     * @param stationCode  站位号
     * @param employeeCode 员工工号
     */
    @Async
    public void noticeInaLogin(String lineCode, String stationCode, String employeeCode) {
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            log.error("通知衣拿有登陆信息异常", e);
            Thread.currentThread().interrupt();
        }
        this.getInaData(InaApiUrlConstant.USER_LOGIN_NOTICE, null, this.buildLoginOrLogOutParam(lineCode, stationCode, employeeCode));
    }

    /**
     * 通知衣拿有登出信息
     *
     * @param lineCode     生产线号
     * @param stationCode  站位号
     * @param employeeCode 员工工号
     */
    @Async
    public void noticeInaLogout(String lineCode, String stationCode, String employeeCode) {
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            log.error("通知衣拿有登出信息异常", e);
            Thread.currentThread().interrupt();
        }
        this.getInaData(InaApiUrlConstant.USER_LOGOUT_NOTICE, null, this.buildLoginOrLogOutParam(lineCode, stationCode, employeeCode));
    }

    /**
     * 构建登陆或登出参数
     *
     * @param lineCode     生产线号
     * @param stationCode  站位号
     * @param employeeCode 员工工号
     * @return
     */
    private Map<String, Object> buildLoginOrLogOutParam(String lineCode, String stationCode, String employeeCode) {
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("seq", UUID.randomUUID().toString());
        paramMap.put("site", inaProperties.getSite());
        paramMap.put("line_code", lineCode);
        paramMap.put("station_code", stationCode);
        paramMap.put("employee_code", employeeCode);
        paramMap.put("token", this.getInaToken());
        return paramMap;
    }


    /**
     * 通知仓位开关
     *
     * @param lineCode    生产线号
     * @param stationCode 站位号
     * @param onoff       开关
     */
    public void storagePositionSwitch(String lineCode, String stationCode, boolean onoff) {
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("seq", UUID.randomUUID().toString());
        paramMap.put("site", inaProperties.getSite());
        paramMap.put("line_code", lineCode);
        paramMap.put("station_code", stationCode);
        paramMap.put("onoff", onoff);
        this.getInaData(InaApiUrlConstant.STORAGE_POSITION_SWITCH, null, paramMap);
    }

    /**
     * 修改载具目的地
     *
     * @param lineCode    生产线号
     * @param stationCode 站位号
     * @param carrierCode 载具号
     * @param infeedCode  进轨
     */
    public void carrierChangeDestination(String lineCode, String stationCode, String carrierCode, String infeedCode) {
        // 12/6/2023 调用方需要把修改后的目的地放入Redis中 String destinationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrier.getCode();
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("seq", UUID.randomUUID().toString());
        paramMap.put("carrier_code", carrierCode);
        paramMap.put("site", inaProperties.getSite());
        paramMap.put("line_code", lineCode);
        paramMap.put("station_code", stationCode);
        if (StrUtil.isNotBlank(infeedCode)) {
            paramMap.put("infeed_code", infeedCode);
        }
        paramMap.put("happen_time", CommonDateUtils.dateTimeNow(CommonDateUtils.YYYYMMDDHH_MM_SS_SSS));
        this.getInaData(InaApiUrlConstant.CARRIER_CHANGE_DESTINATION, null, paramMap);
    }

    /**
     * 上线绑定成功通知
     *
     * @param carrierCode 鸟勾载具号
     * @param list        标签信息列表
     */
    public void carrierOnlineDone(String carrierCode, List<TagInfo> list) {
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("Seq", UUID.randomUUID().toString());
        paramMap.put("CarrierId", carrierCode);
        paramMap.put("TagInfoList", list);
        this.iconGetInaData(InaApiUrlConstant.CARRIER_ONLINE, null, paramMap);
    }

    /**
     * 空中物流修改载具目的地（衣架呼出）
     *
     * @param lineCode    生产线号
     * @param stationCode 站位号
     * @param carrierCode 载具号
     * @param infeedCode  进轨
     */
    public void storageCarrierChangeDestination(String lineCode, String stationCode, String carrierCode, String infeedCode) {
        // 12/6/2023 调用方需要把修改后的目的地放入Redis中 String destinationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrier.getCode();
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("seq", UUID.randomUUID().toString());
        paramMap.put("carrier_code", carrierCode);
        paramMap.put("site", inaProperties.getSite());
        paramMap.put("line_code", lineCode);
        paramMap.put("station_code", stationCode);
        paramMap.put("infeed_code", infeedCode);
        //paramMap.put("happen_time", CommonDateUtils.dateTimeNow(CommonDateUtils.YYYYMMDDHH_MM_SS_SSS));
        this.storageGetInaData(InaApiUrlConstant.CARRIER_CHANGE_DESTINATION, null, paramMap);
    }

    /**
     * 获取衣拿token
     *
     * @return
     */
    public String getInaToken() {
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_TOKEN;
        String token = RedisUtils.getCacheObject(redisKey);
        if (CommonStringUtils.isEmpty(token)) {
            long utcTimestamp = Instant.now().toEpochMilli();
            String mac = NetUtil.getLocalMacAddress(), deviceId = "mom";// ip = NetUtil.getLocalhost().getHostAddress();
            Map<String, Object> paramMap = new HashMap<>();
            paramMap.put("seq", UUID.randomUUID().toString());
            paramMap.put("deviceid", "mom");
            paramMap.put("time", utcTimestamp + "");
            paramMap.put("mac", mac);
            AtomicReference<String> requestIp = new AtomicReference<>(inaProperties.getRequestIp());
            if (CommonStringUtils.isEmpty(requestIp.get())) {
                Set<String> ips = NetUtil.localIps();
                log.info("获取衣拿token, 无法获取请求ip, 所有的本机IP: {}", ips);
                ips.forEach(ip -> {
                    if (CommonStringUtils.isNotEmpty(ip) && ip.startsWith(inaProperties.getPrefixIp())) {
                        requestIp.set(ip);
                    }
                });
                if (CommonStringUtils.isEmpty(requestIp.get())) {
                    throw new ServiceException("获取衣拿token失败, 无法获取请求ip");
                }
                log.info("获取衣拿token, 无法获取请求ip, 使用本机ip: {}", requestIp);
            }
            paramMap.put("ip", requestIp);
            paramMap.put("keepalive", 3600);
            paramMap.put("signmethod", "md5");
            paramMap.put("sign", this.signData(utcTimestamp, mac, deviceId, requestIp.get()));
            Object a = this.getInaData(InaApiUrlConstant.AUTH_CONNECT, null, paramMap);
            if (Objects.isNull(a)) {
                throw new ServiceException("获取衣拿token失败");
            }
            token = a.toString();
            if (CommonStringUtils.isEmpty(token)) {
                throw new ServiceException("获取衣拿token失败");
            }
            RedisUtils.setCacheObject(redisKey, token, Duration.ofSeconds(3500));
        }
        return token;
    }


    /**
     * 获取衣拿api数据
     *
     * @param url
     * @param headerMap
     * @param paramMap
     * @return
     */
    public Object getInaData(String url, Map<String, String> headerMap, Map<String, Object> paramMap) {
        Long startTime = System.currentTimeMillis();
        url = inaProperties.getApiUrl() + url;
        log.info("请求衣拿api,请求地址:{},请求头:{},请求参数:{}", url, headerMap, paramMap);
        HttpResponse httpResponse = HttpApiUtil.postBody(url, JsonUtils.toJsonString(paramMap), headerMap);
        Long endTime = System.currentTimeMillis();
        String seq = paramMap.getOrDefault("seq", UUID.randomUUID().toString()).toString();
        ThirdApiLogAddDto addDto = this.buildThirdApiLog(url, JsonUtils.toJsonString(headerMap), JsonUtils.toJsonString(paramMap), httpResponse.body(),
                endTime - startTime, seq);
        thirdApiLogClient.asyncSaveThirdLog(addDto);
        if (httpResponse.isOk()) {
            log.info("请求衣拿api成功,{}", httpResponse.body());
        } else {
            log.error("请求衣拿api失败,{}", httpResponse.body());
            addDto.setStatus(1);
            addDto.setErrorMsg(httpResponse.body());
            thirdApiLogClient.asyncSaveThirdLog(addDto);
            throw new ServiceException("请求衣拿失败, 请联系管理员");
        }
        String body = httpResponse.body();
        InaResult result = JsonUtils.parseObject(body, InaResult.class);
        if (!Objects.isNull(result) && result.getCode() == InaResult.SUCCESS) {
            return result.getData();
        } else {
            log.error("衣拿api返回失败信息: {}", result);
            addDto.setStatus(1);
            addDto.setErrorMsg(httpResponse.body());
            thirdApiLogClient.asyncSaveThirdLog(addDto);
            throw new ServiceException("请求衣拿失败: " + result);
        }
    }

    /**
     * 后道上线绑定通知衣拿api数据
     *
     * @param url
     * @param headerMap
     * @param paramMap
     * @return
     */
    public Object iconGetInaData(String url, Map<String, String> headerMap, Map<String, Object> paramMap) {
        Long startTime = System.currentTimeMillis();
        url = inaProperties.getIconApiUrl() + url;
        log.info("后道请求衣拿api,请求地址:{},请求头:{},请求参数:{}", url, headerMap, paramMap);
        HttpResponse httpResponse = HttpApiUtil.postBody(url, JsonUtils.toJsonString(paramMap), headerMap);
        Long endTime = System.currentTimeMillis();
        String seq = paramMap.getOrDefault("seq", UUID.randomUUID().toString()).toString();
        ThirdApiLogAddDto addDto = this.buildThirdApiLog(url, JsonUtils.toJsonString(headerMap), JsonUtils.toJsonString(paramMap), httpResponse.body(),
                endTime - startTime, seq);
        thirdApiLogClient.asyncSaveThirdLog(addDto);
        if (httpResponse.isOk()) {
            log.info("请求衣拿api成功,{}", httpResponse.body());
        } else {
            log.error("请求衣拿api失败,{}", httpResponse.body());
            addDto.setStatus(1);
            addDto.setErrorMsg(httpResponse.body());
            thirdApiLogClient.asyncSaveThirdLog(addDto);
            throw new ServiceException("请求衣拿失败, 请联系管理员");
        }
        String body = httpResponse.body();
        InaResult result = JsonUtils.parseObject(body, InaResult.class);
        if (!Objects.isNull(result) && result.getCode() == InaResult.SUCCESS) {
            return result.getData();
        } else {
            log.error("衣拿api返回失败信息: {}", result);
            addDto.setStatus(1);
            addDto.setErrorMsg(httpResponse.body());
            thirdApiLogClient.asyncSaveThirdLog(addDto);
            throw new ServiceException("请求衣拿失败: " + result);
        }
    }

    /**
     * 获取衣拿api数据
     *
     * @param url
     * @param headerMap
     * @param paramMap
     * @return
     */
    public Object storageGetInaData(String url, Map<String, String> headerMap, Map<String, Object> paramMap) {
        Long startTime = System.currentTimeMillis();
        url = inaProperties.getStorageApiUrl() + url;
        log.info("空中物流请求衣拿api,请求地址:{},请求头:{},请求参数:{}", url, headerMap, paramMap);
        HttpResponse httpResponse = HttpApiUtil.postBody(url, JsonUtils.toJsonString(paramMap), headerMap);
        Long endTime = System.currentTimeMillis();
        String seq = paramMap.getOrDefault("seq", UUID.randomUUID().toString()).toString();
        ThirdApiLogAddDto addDto = this.buildThirdApiLog(url, JsonUtils.toJsonString(headerMap), JsonUtils.toJsonString(paramMap), httpResponse.body(),
                endTime - startTime, seq);
        thirdApiLogClient.asyncSaveThirdLog(addDto);
        if (httpResponse.isOk()) {
            log.info("请求衣拿api成功,{}", httpResponse.body());
        } else {
            log.error("请求衣拿api失败,{}", httpResponse.body());
            addDto.setStatus(1);
            addDto.setErrorMsg(httpResponse.body());
            thirdApiLogClient.asyncSaveThirdLog(addDto);
            throw new ServiceException("请求衣拿失败, 请联系管理员");
        }
        String body = httpResponse.body();
        InaResult result = JsonUtils.parseObject(body, InaResult.class);
        if (!Objects.isNull(result) && result.getCode() == InaResult.SUCCESS) {
            return result.getData();
        } else {
            log.error("衣拿api返回失败信息: {}", result);
            addDto.setStatus(1);
            addDto.setErrorMsg(httpResponse.body());
            thirdApiLogClient.asyncSaveThirdLog(addDto);
            throw new ServiceException("请求衣拿失败: " + result);
        }
    }

    /**
     * 签名数据
     *
     * @param utcTimestamp
     * @param mac
     * @param deviceId
     * @param ip
     * @return
     */
    private String signData(long utcTimestamp, String mac, String deviceId, String ip) {
        // 获取当前的UTC时间戳
        String data = "Time{utcTimestamp}MAC{mac}DeviceID{deviceId}IP{ip}";
        data = data.replace("utcTimestamp", utcTimestamp + "").replace("mac", mac).replace("deviceId", deviceId).replace("ip", ip);
        log.info("签名信息:{}", data);
        return SecureUtil.md5(data);
    }


    /**
     * 构建三方调用API日志
     *
     * @param url      url
     * @param header   header
     * @param param    参数
     * @param result   后果
     * @param costTime 成本时间
     * @param seq      seq
     * @return {@link ThirdApiLogAddDto }
     */
    private ThirdApiLogAddDto buildThirdApiLog(String url, String header, String param, String result, Long costTime, String seq) {
        ThirdApiLogAddDto addDto = new ThirdApiLogAddDto();
        addDto.setThirdSupply("INA");
        addDto.setRequestMethod("POST");
        addDto.setRequestUrl(url);
        addDto.setRequestIp(NetUtil.getLocalhost().getHostAddress());
        addDto.setHeaderParams(header);
        addDto.setQueryParams(param);
        addDto.setResultParams(result);
        addDto.setStatus(0);
        addDto.setErrorMsg("");
        addDto.setCreateTime(LocalDateTime.now());
        addDto.setCostTime(costTime);
        addDto.setRequestSource("MES");
        addDto.setSeq(seq);
        return addDto;
    }
}
