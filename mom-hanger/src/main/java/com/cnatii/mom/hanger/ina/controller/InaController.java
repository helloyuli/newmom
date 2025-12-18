package com.cnatii.mom.hanger.ina.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONObject;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.InaResult;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.ServletUtils;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.LogType;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.hanger.api.InaApi;
import com.cnatii.mom.hanger.ina.service.InaNewService;
import com.cnatii.mom.hanger.ina.service.InaService;
import com.cnatii.mom.hanger.ina.vo.*;
import com.cnatii.mom.hanger.service.DoneLogService;
import com.cnatii.mom.hanger.service.StationService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 衣拿API对接控制器
 *
 * @author liyang
 */
@SuppressWarnings("ALL")
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/ina")
public class InaController {

    private final InaService inaService;
    private final InaNewService inaNewService;
    private final InaApi inaApi;
    private final DoneLogService doneLogService;
    private final StationService stationService;

    /**
     * 测验
     *
     * @return {@link InaResult }
     */
    @GetMapping("/test")
    public InaResult test() {
        return InaResult.success("test", inaApi.getInaToken());
    }

    /**
     * 衣拿上位机端用户登录上报mes \ 用户登陆
     *
     * @param param 载具参数
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/user_login")
    public InaResult userLogin(@RequestBody InaLoginParam param) {
        log.info("衣拿上位机端用户登录上报mes 用户登陆: {}", param);
        return InaResult.success(param.getSeq(), inaService.userLogin(param));
    }

    /**
     * 衣拿上位机端用户登出上报mes \ 用户登出
     *
     * @param param
     * @return
     * @throws UnsupportedEncodingException 不支持编码异常
     */
    @Log(logType = LogType.INA)
    @PostMapping("/user_logout")
    public InaResult userLogout(@RequestBody InaLoginParam param) throws UnsupportedEncodingException {
        log.info("衣拿上位机端用户登出上报mes 用户登出: {}", param);
        String token = ServletUtils.getHeader(ServletUtils.getRequest(), "Token");
        log.info("衣拿上位机端用户登出上报mes 用户登出,token: {}", token);
        inaService.userLogout(token);
        return InaResult.success(param.getSeq(), new HashMap<>());
    }

    /**
     * 载具进站
     *
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/carrier_in")
    public InaResult carrierIn(@RequestBody InaCarrierParam param) {
        log.info("载具进站: {}", param);
        if (inaNewService.checkLineChange(param.getCarrier_code(), param.getLine_code())) {
            inaNewService.carrierIn(param);
        } else {
            inaService.carrierIn(param);
        }
        return InaResult.success(param.getSeq(), param);
    }

    /**
     * 载具进操作点
     *
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/carrier_do")
    public InaResult carrierDo(@RequestBody InaCarrierParam param) {
        log.info("载具进操作点: {}", param);
        if (inaNewService.checkLineChange(param.getCarrier_code(), param.getLine_code())) {
            inaNewService.carrierDo(param);
        } else {
            inaService.carrierDo(param);
        }
        return InaResult.success(param.getSeq(), param);
    }

    /**
     * 载具等待出站
     *
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/carrier_out")
    public InaResult carrierOut(@RequestBody InaCarrierParam param) {
        log.info("载具等待出站: {}", param);
        Map<String, Object> map = null;
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_OUT_REPEAT + param.getStation_code() + ":" + param.getCarrier_code();
        if (RedisUtils.isExistsObject(redisKey)) {
            log.info("ina重复请求out接口, redisKey: {}", redisKey);
            map = RedisUtils.getCacheObject(redisKey);
        } else {
            if (inaNewService.checkLineChange(param.getCarrier_code(), param.getLine_code())) {
                map = inaNewService.carrierOut(param);
            } else {
                map = inaService.carrierOut(param);
            }
            if (CollUtil.isNotEmpty(map)) {
                // 防止ina重复请求out接口, 导致多次出站计算 数据不准
                RedisUtils.setCacheObject(redisKey, map, Duration.ofSeconds(35));
            }
        }
        log.info("载具等待出站返回: {}", map);
        return InaResult.success(param.getSeq(), map);
    }

    /**
     * 载具位置上报
     *
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/carrier_reader_report")
    public InaResult carrierReaderReport(@RequestBody InaCarrierParam param) {
        log.info("载具位置上报: {}", param);
        if (inaNewService.checkLineChange(param.getCarrier_code(), param.getLine_code())) {
            inaNewService.carrierReaderReport(param);
        } else {
            inaService.carrierReaderReport(param);
        }
        return InaResult.success(param.getSeq(), new HashMap<>());
    }


    /**
     * 载具出站许可
     *
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/carrier_exitrequest")
    public InaResult carrierExitrequest(@RequestBody InaCarrierParam param) {
        log.info("载具出站许可: {}", param);
        Map<String, Object> map = inaService.carrierExitrequest(param);
        log.info("载具出站许可返回: {}", map);
        return InaResult.success(param.getSeq(), map);
    }


    /**
     * 载具重定位
     *
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/carrier_relocation")
    public InaResult carrierRelocation(@RequestBody InaCarrierParam param) {
        log.info("载具重定位: {}", param);
        HangerLocation location = inaService.carrierRelocation(param);
        log.info("载具重定位返回: {}", location);
        return InaResult.success(param.getSeq(), location);
    }

    /**
     * 载具替换
     *
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/carrier_replace")
    public InaResult carrierReplace(@RequestBody InaCarrierParam param) {
        log.info("载具替换: {}", param);
        return InaResult.success(param.getSeq(), new HashMap<>());
    }


    /**
     * 当前线载具信息查询
     *
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/carrier_query")
    public InaResult carrierQuery(@RequestBody InaCarrierParam param) {
        log.info("当前线载具信息查询: {}", param);
        List<HangerQuery> list = inaService.carrierQuery(param);
        log.info("当前线载具信息返回: {}", list);
        return InaResult.success(param.getSeq(), list);
    }


    /**
     * 单个载具信息查询
     *
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/carrier_query_single")
    public InaResult carrierQuerySingle(@RequestBody InaCarrierParam param) {
        log.info("单个载具信息查询: {}", param);
        HangerQuery query = inaService.carrierQuerySingle(param.getCarrier_code());
        log.info("单个载具信息返回: {}", query);
        return InaResult.success(param.getSeq(), query);
    }


    /**
     * 查询站位员工登陆信息
     *
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/station_employee_single")
    public InaResult stationEmployeeSingle(@RequestBody InaCarrierParam param) {
        log.info("查询站位员工登陆信息: {}", param);
        Map<String, Object> map = inaService.stationEmployeeSingle(param);
        log.info("查询站位员工登陆信息-返回: {}", map);
        return InaResult.success(param.getSeq(), map);
    }

    /**
     * 查询当前线所有在线用户
     *
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/station_employee")
    public InaResult stationEmployee(@RequestBody InaCarrierParam param) {
        log.info("查询当前线所有在线用户: {}", param);
        List<Map<String, Object>> mapList = inaService.stationEmployee(param);
        log.info("查询当前线所有在线用户-返回: {}", mapList);
        return InaResult.success(param.getSeq(), mapList);
    }

    /**
     * KP工序返工
     *
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/kp_quality_operation")
    public InaResult kpQualityOperation(@RequestBody InaCarrierParam param) {
        log.info("KP工序返工: {}", param);
        List<Receive> list = inaService.kpQualityOperation(param);
        log.info("KP工序返工-返回: {}", list);
        return InaResult.success(param.getSeq(), list);
    }

    /**
     * KP按站位返工
     *
     * @param param 参数
     * @return {@link InaResult }
     */
    @Log(logType = LogType.INA)
    @PostMapping("/kp_quality_station")
    public InaResult kpQualityStation(@RequestBody InaCarrierParam param) {
        log.info("KP按站位返工: {}", param);
        inaService.kpQualityStation(param);
        log.info("KP按站位返工-返回");
        return InaResult.success(param.getSeq());
    }

    /**
     * 根据吊挂完工流水表信息ID查询吊挂完工流水表信息详情
     *
     * @param date 日期
     * @return {@link RestResult }<{@link ? }>
     */
    @PutMapping("/putQuantity/{date}")
    @Operation(summary = "根据吊挂完工流水表信息ID查询吊挂完工流水表信息详情")
    public RestResult<String> putQuantity(@PathVariable("date") String date) {

        return doneLogService.putQuantity(date) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 删除的redis
     *
     * @param key 键值
     * @return {@link InaResult }
     */
    @PostMapping("/delKey")
    public InaResult delKey(@RequestBody String key) {
        log.info("删除的redis key: {}", key);
        return InaResult.success("abc", inaService.delRedisKey(key));
    }

    /**
     * 新增的redis
     *
     * @param jo jo
     * @return {@link InaResult }
     * @throws ClassNotFoundException 未找到类异常
     */
    @PostMapping("/addKey")
    public InaResult addKey(@RequestBody JSONObject jo) throws ClassNotFoundException {
        log.info("新增的redis info: {}", jo.toString());
        String key = jo.getStr("key");
        String type = jo.getStr("type");
        Object value = jo.get("value");
        return InaResult.success("abc", inaService.addKey(key, type, value));
    }

    /**
     * 清理衣架redis流水信息
     *
     * @param carrierCode
     * @return
     */
    @GetMapping("/delRedisInfoByCarrierCode/{carrierCode}")
    public InaResult delRedisInfoByCarrierCode(@PathVariable("carrierCode") String carrierCode) {
        log.info("清理衣架redis info: {}", carrierCode);
        inaService.delRedisInfoByCarrierCode(carrierCode);
        return InaResult.success("清理成功");
    }

    /**
     * 设备属性更新
     *
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/device_attribute")
    public InaResult deviceAttribute(@RequestBody DeviceAttributeParam param) {
        log.info("设备属性更新: {}", param);
        inaService.deviceAttribute(param);
        return InaResult.success(param.getSeq(), new HashMap<>());
    }

    /**
     * 后道鸟勾衣架载具感应
     *
     * @param param
     * @return
     */
    @Log(logType = LogType.INA)
    @PostMapping("/carrier_induction")
    public InaResult carrierInduction(@RequestBody InaIronBhookParam param) {
        log.info("后道鸟勾衣架载具感应: {}", param);
        inaService.carrierIronBhookInduction(param);
        return InaResult.success(param.getSeq(), new HashMap<>());
    }


    /**
     * 清除登录
     *
     * @param map 地图
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/clear-login")
    public RestResult<String> clearLogin(@RequestBody Map<String, String> map) {
        String stationCode = map.get("stationCode");
        if (CommonStringUtils.isEmpty(stationCode)) {
            return RestResult.fail("stationCode不能为空");
        }
        log.info("清除站位登陆信息: {}", stationCode);
        stationService.clearStationCurrentUser(stationCode);
        return RestResult.success();
    }
}
