package com.cnatii.mom.hanger.ina.service.impl;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.InaException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.AesUtil;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.hanger.*;
import com.cnatii.mom.common.hanger.dto.add.DoneLogAddDto;
import com.cnatii.mom.common.hanger.dto.add.HangerCarrierAddDto;
import com.cnatii.mom.common.hanger.dto.modify.AssignGoalModifyDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerCarrierModifyDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerStationModifyDto;
import com.cnatii.mom.common.hanger.dto.modify.StationOrbitModifyDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.hanger.api.InaApi;
import com.cnatii.mom.hanger.api.MesApi;
import com.cnatii.mom.hanger.async.HangerAsync;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.ina.service.InaService;
import com.cnatii.mom.hanger.ina.vo.*;
import com.cnatii.mom.hanger.mqtt.service.MqttService;
import com.cnatii.mom.hanger.mqtt.vo.MqttPublishVo;
import com.cnatii.mom.hanger.properties.InaProperties;
import com.cnatii.mom.hanger.service.*;
import com.cnatii.mom.hanger.vo.input.YieldDaySumVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.UnsupportedEncodingException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author liyang
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class InaServiceImpl implements InaService {


    private final InaProperties inaProperties;
    private final MqttService mqttService;

    private final HangerAsync hangerAsync;

    private final CarrierBiz carrierBiz;
    private final StationBiz stationBiz;
    private final LineBiz lineBiz;
    private final RankStationBiz rankStationBiz;
    private final RankStationProcessBiz rankStationProcessBiz;
    private final DoneLogBiz doneLogBiz;
    private final RankBiz rankBiz;
    private final CutPiecePutOnService cutPiecePutOnService;
    private final MesApi mesApi;
    private final InaApi inaApi;
    private final StationService stationService;
    private final RankProcessFlowBiz rankProcessFlowBiz;
    private final SingleFlowBiz singleFlowBiz;
    private final OverhaulBiz overhaulBiz;
    private final OverhaulFlawBiz overhaulFlawBiz;
    private final OverhaulService overhaulService;
    private final CarrierService carrierService;
    private final StationOrbitBiz stationOrbitBiz;
    private final YieldDayService yieldDayService;
    private final RefreshCycleService refreshCycleService;
    private final AssignGoalBiz assignGoalBiz;


    @Override
    public Map<String, Object> userLogin(InaLoginParam param) {
        if (CommonStringUtils.isEmpty(param.getUser_name())) {
            throw new InaException("用户名不能为空");
        }

        AccountUserViewDto userViewDto = mesApi.getUserInfo(TenantEnum.CHANGTING.getCode(), param.getUser_name());
        if (Objects.isNull(userViewDto)) {
            throw new InaException("用户不存在");
        }

        Station station = this.getStationByCode(param.getPostion_code());
        Line line = lineBiz.queryById(station.getLineId());
        if (Objects.isNull(line)) {
            throw new InaException("不存在的产线");
        }

        Map<String, Object> map = new HashMap<>();
        if (StrUtil.isNotBlank(userViewDto.getPresentNum())) {
            map.put("user_info", InaUserInfo.builder()
                    .image_url("https://atpri-az1.obs.cn-east-273.antacloud.com/GMOM/test/2023/10/27/67080e75c3c34319a825cbe7a45be9a6.png")
                    .user_name(userViewDto.getName())
                    .employee_name(userViewDto.getName())
                    .employee_code(userViewDto.getPresentNum())
                    .attendanceid(userViewDto.getPresentNum())
                    .build());
        } else {
            map.put("user_info", InaUserInfo.builder()
                    .image_url("https://atpri-az1.obs.cn-east-273.antacloud.com/GMOM/test/2023/10/27/67080e75c3c34319a825cbe7a45be9a6.png")
                    .user_name(userViewDto.getName())
                    .employee_name(userViewDto.getName())
                    .employee_code(userViewDto.getWorkNo())
                    .attendanceid(userViewDto.getWorkNo())
                    .build());
        }

        map.put("station_info", InaStationInfo.builder()
                .site(inaProperties.getSite())
                .line_code(line.getLineCode())
                .station_code(station.getStationCode())
                .station_type(Integer.valueOf(station.getStationTypeCode()))
                .station_state(Integer.valueOf(station.getStationStatus()))
                .build());
        map.put("token", this.login(userViewDto, station.getStationCode()));
        // 吊挂工位机登录成功回写当前用户信息
        Boolean flag = stationService.backStationCurrentUser(station.getId(), userViewDto.getId(), userViewDto.getName(),
                userViewDto.getWorkNo(), userViewDto.getPresentNum());
        if (!flag) {
            throw new InaException("站位登录失败");
        }
        // 清除redis缓存
        this.clearRedisStation(station.getStationCode());
        // 通知衣拿有登陆信息
        inaApi.noticeInaLogin(line.getLineCode(), station.getStationCode(), userViewDto.getPresentNum());
        // 通知平板登录
        this.noticePadLogin(userViewDto.getPresentNum(), station);
        return map;
    }

    /**
     * 通知平板登录
     *
     * @param presentNum
     * @param station
     */
    private void noticePadLogin(String presentNum, Station station) {
        if (CommonStringUtils.isEmpty(station.getDeviceExternalCode())) {
            log.info("该站位没有配置topic, 无法通知pad登录: {}", station.getStationCode());
            return;
        }
        String code = UUID.randomUUID().toString();
        String loginInfo = TenantEnum.CHANGTING.getCode() + "," + presentNum + "," + code;
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + TenantEnum.CHANGTING.getCode() + ":" + presentNum;
        RedisUtils.setCacheObject(redisKey, code, Duration.ofMinutes(3));
        // 4.发送MQTT消息返回前端对应衣架号(设备MAC地址作为主题内容)
        MqttPublishVo mqttPublishVo = MqttPublishVo.builder()
                .val(loginInfo)
                .st(MqttPublishType.PUB_LOGIN.getCode())
                .build();
        // 发送MQTT消息
        mqttService.publishMessage(station.getDeviceExternalCode(), JsonUtils.toJsonString(mqttPublishVo));
    }

    /**
     * 通知平板登出
     *
     * @param station
     */
    private void noticePadLogout(Station station) {
        if (CommonStringUtils.isEmpty(station.getDeviceExternalCode())) {
            log.info("该站位没有配置topic, 无法通知pad登出: {}", station.getStationCode());
            return;
        }
        // 4.发送MQTT消息返回前端对应衣架号(设备MAC地址作为主题内容)
        MqttPublishVo mqttPublishVo = MqttPublishVo.builder()
                .val("")
                .st(MqttPublishType.PUB_LOGOUT.getCode())
                .build();
        // 发送MQTT消息
        mqttService.publishMessage(station.getDeviceExternalCode(), JsonUtils.toJsonString(mqttPublishVo));
    }

    private String login(AccountUserViewDto userVo, String stationCode) {
        RedisUtils.setCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.USER_INFO + userVo.getId(), userVo);
        String str = userVo.getId() + "&" + stationCode;
        log.info("要生成token的STR: {}", str);
        String token = AesUtil.encryptAes(str, "1630475010379000");
        token = Base64.encode(token);
        log.info("返回给INA登录的token: {}", token);
        RedisUtils.setCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.USER_INA_TOKEN + userVo.getId() + ":" + stationCode, token);
        return token;
    }

    @Override
    public void userLogout(String token) throws UnsupportedEncodingException {
        token = Base64.decodeStr(token);
        String str = AesUtil.decryptAesByIna(token, "1630475010379000");
        log.info("解密后的STR: {}", str);
        String[] split = str.split("&");
        if (split.length != 2) {
            throw new InaException("token解析失败");
        }
        String userId = split[0];
        String stationCode = split[1];
        if (CommonStringUtils.isEmpty(userId)) {
            throw new InaException("不存在的登录用户");
        }
        if (CommonStringUtils.isEmpty(stationCode)) {
            throw new InaException("生成的token没有stationCode");
        }
        Station station = this.getStationByCode(stationCode);
        // 吊挂工位机登出删除站位上的用户信息
        stationService.removeStationCurrentUser(station.getId());
        Line line = lineBiz.queryById(station.getLineId());
        if (Objects.isNull(line)) {
            throw new InaException("不存在的生产线id");
        }
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.USER_INFO + userId;
        AccountUserViewDto user = RedisUtils.getCacheObject(redisKey);
        if (Objects.isNull(user)) {
            log.error("Redis里不存在的登录用户, redisKey: {}", redisKey);
            throw new InaException("Redis里不存在的登录用户");
        }
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.USER_INA_TOKEN + userId + ":" + stationCode);
        // 清除redis缓存
        this.clearRedisStation(stationCode);
        // 通知衣拿有登出信息
        inaApi.noticeInaLogout(line.getLineCode(), station.getStationCode(), user.getPresentNum());
        // 通知平板登出
        this.noticePadLogout(station);
    }

    private void clearRedisStation(String stationCode) {
        String stationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.STATION_INFO + stationCode;
        if (RedisUtils.isExistsObject(stationRedisKey)) {
            RedisUtils.deleteObject(stationRedisKey);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void carrierReaderReport(InaCarrierParam param) {
        Line line = this.getLineByCode(param.getLine_code());
        Station station = stationBiz.queryByModel(HangerStationQueryDto.builder().eqStationCode(param.getStation_code()).build());
        if (Objects.isNull(station)) {
            throw new InaException("站位编码不存在:" + param.getStation_code());
        }
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
        if (Objects.isNull(carrier)) {
            throw new InaException("衣架编码不存在:" + param.getCarrier_code());
        }
        //查询该衣架下一站是否满站
        String nextstationid = carrier.getNextStationId();
        String nextorbitcode = carrier.getNextOrbitCode(); //编号
        if (CommonStringUtils.isNotEmpty(nextstationid) && CommonStringUtils.isNotEmpty(nextorbitcode)) {
            Station prevstation = stationBiz.queryById(nextstationid);
            StationOrbit nextstationorbit = stationOrbitBiz.queryByModel(StationOrbitQueryDto.builder().eqInOrbitCode(nextorbitcode).build());
            //如果下一站进轨满站或停用去找该站位的相同工序站
            if (CommonStringUtils.equals(nextstationorbit.getOrbitStatus(), "2")
                    || CommonStringUtils.equals(prevstation.getStationStatus(), "2")
                    || CommonStringUtils.equals(prevstation.getStationStatus(), "0")) {
                String changeDestinationFlagRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_CHANGE_DESTINATION_FLAG + carrier.getCode();
                if (RedisUtils.isExistsObject(changeDestinationFlagRedis)) { //可更改衣架
                    log.info(param.getCarrier_code() + "可更改衣架，下一站" + nextorbitcode + "满站或者停用，重新计算同工序站，下一工序：" + carrier.getNextOprnSortnum());
                    if (!Objects.isNull(carrier.getNextOprnSortnum())) {
                        //人机排位信息
                        String rankId = this.getRankId(carrier);
                        //查询该工序对应工序
                        List<Station> nextStationList = this.getStationListByNextSortNum(carrier.getNextOprnSortnum(), rankId, carrier.getArticleNo());
                        if (CollUtil.isNotEmpty(nextStationList)) {
                            log.info("计算出的下一站集合为：{}", nextStationList);
                            //查询是否包含下一站（不包含属于不在这到工序中的工位）
                            boolean continsnextid = false;
                            for (Station nextstation : nextStationList) {
                                if (nextstationid.equals(nextstation.getId())) {
                                    continsnextid = true;
                                }
                            }
                            if (continsnextid) {
                                List<StationOrbit> allstationOrbitList = new ArrayList<>();
                                for (Station nextstation : nextStationList) {
                                    List<StationOrbit> stationOrbitList = stationOrbitBiz.queryList(StationOrbitQueryDto.builder().eqStationId(nextstation.getId()).build());
                                    for (StationOrbit stationorbit : stationOrbitList) {
                                        if ("1".equals(stationorbit.getOrbitStatus()) && !"1".equals(stationorbit.getOrbitHardFullStatus())) {
                                            allstationOrbitList.add(stationorbit);
                                        }
                                    }
                                }
                                if (allstationOrbitList.size() > 0) {
                                    //筛选出最小进轨
                                    StationOrbit stationorbit = Collections.min(allstationOrbitList, Comparator.comparingInt(StationOrbit::getCurrentVolume));
                                    if (!nextorbitcode.equals(stationorbit.getInOrbitCode())) {
                                        //通知ina更改目的站
                                        Station noticstation = stationBiz.queryById(stationorbit.getStationId());
                                        Line noticline = lineBiz.queryById(noticstation.getLineId());
                                        try {
                                            inaApi.carrierChangeDestination(noticline.getLineCode(), stationorbit.getStationCode(), carrier.getCode(), stationorbit.getInOrbitCode());
                                        } catch (Exception e) {
                                            throw new InaException("调用衣拿更改目的站接口失败：" + e.getMessage());
                                        }
                                        //更新衣架下一站
                                        carrierService.removeCarrierOrbit(carrier, noticstation.getId(), stationorbit.getInOrbitCode());
                                        String destinationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrier.getCode();
                                        RedisUtils.setCacheObject(destinationRedisKey, noticstation, Duration.ofDays(20));

                                        // 异步更新衣架数量
                                        hangerAsync.asyncDealWithCarrierReport(carrier.getCode(), prevstation, noticstation, nextstationorbit, stationorbit);
                                    }
                                }
                            }
                        }

                    }
                }
            }
        }
    }

    /**
     * 产线信息放入缓存里
     *
     * @param lineCode
     * @return
     */
    private Line getLineByCode(String lineCode) {
        String lineRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.LINE_INFO + lineCode;
        Line line = RedisUtils.getCacheObject(lineRedisKey);
        if (Objects.nonNull(line)) {
            return line;
        }
        line = lineBiz.queryByModel(HangerLineQueryDto.builder().eqLineCode(lineCode).build());
        if (Objects.isNull(line)) {
            throw new InaException("产线code不存在:" + lineCode);
        }
        RedisUtils.setCacheObject(lineRedisKey, line, Duration.ofHours(12));
        return line;
    }

    private Station getStationByCode(String stationCode) {
        String stationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.STATION_INFO + stationCode;
        Station station = RedisUtils.getCacheObject(stationRedisKey);
        if (Objects.nonNull(station)) {
            return station;
        }
        station = stationBiz.queryByModel(HangerStationQueryDto.builder().eqStationCode(stationCode).build());
        if (Objects.isNull(station)) {
            throw new InaException("站位编码不存在:" + stationCode);
        }
        RedisUtils.setCacheObject(stationRedisKey, station, Duration.ofHours(1));
        return station;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void carrierIn(InaCarrierParam param) {
        Line line = this.getLineByCode(param.getLine_code());
        Station station = this.getStationByCode(param.getStation_code());
        StationOrbit orbit = stationOrbitBiz.queryByModel(StationOrbitQueryDto.builder().eqInOrbitCode(param.getInfeed_code()).build());
        if (Objects.isNull(orbit)) {
            throw new InaException("站位进轨号不存在:" + param.getInfeed_code());
        }
        // 新增衣架
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
        if (Objects.isNull(carrier)) {
            // 新增衣架
            this.addCarrier(param.getCarrier_code(), line.getId(), station.getId());
            return;
        }
        // 更新衣架信息
        Carrier newCarrier = this.updateCarrierInfo(line.getId(), station.getId(), carrier, orbit);
        // 如果是上裁站位, 只更新衣架状态
        if (Objects.equals(station.getStationTypeCode(), StationType.SHANG_CAI.getCode())) {
            // 清除衣架的redis信息
            this.delRedisInfoByCarrierCode(param.getCarrier_code());
            // 清除衣架信息
            carrierService.removeCarrierSingleFlow(param.getCarrier_code());
            return;
        }
        // 如果是进来的指定打站的衣架, in点标记 进站完成
        String assignGoalStationCode = this.updateAssignGoal(carrier, station);

        // 异步更新衣架数量
        hangerAsync.asyncDealWithCarrierIn(orbit.getId(), station.getId());
        // 异步新增衣架流水记录
        hangerAsync.asyncAddCarrierLog(newCarrier, station.getStationCode(), assignGoalStationCode);

        // 如果是 桥接站 站位, 不参与计算, 直接返回下一站
        if (!Objects.equals(station.getStationTypeCode(), StationType.QIAO_JIE.getCode())) {
            //人机排位信息
            String rankId = this.getRankId(newCarrier);
            RankStation rankStation = rankStationBiz.innerJoinQuery(rankId, carrier.getArticleNo(), station.getId());
            if (Objects.isNull(rankStation)) {
                return;
            }
            // 放入当前衣架在当前站位要做的工序
            String todoProcessRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STATION_CARRIER_TODO_PROCESS + param.getStation_code()
                    + ":" + param.getCarrier_code();
            RedisUtils.setCacheObject(todoProcessRedis, rankStation.getConnectProcessSortNumber(), Duration.ofDays(20));
        }
    }

    /**
     * 给双要使用 记录当前线体的上裁站的下一站是否满站
     */
    private void recordShangCaiNextStationFullMark(String lineId, String stationId, boolean delFlag) {
        String shangcaiNextStationRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.LINE_SHANGCAI_NEXT_STATION + lineId;
        if (RedisUtils.isExistsObject(shangcaiNextStationRedis)) {
            // 当前线体上裁站的 下一站
            Station abc = RedisUtils.getCacheObject(shangcaiNextStationRedis);
            // 如果该站是当前线体 上裁站的下一站
            if (Objects.equals(stationId, abc.getId())) {
                String fullMarkRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.LINE_SHANGCAI_NEXT_STATION_FULL_MARK + lineId;
                if (delFlag) {
                    // 删除满站的标记
                    RedisUtils.deleteObject(fullMarkRedis);
                } else {
                    // 标记已经满站了
                    RedisUtils.incrAtomicValue(fullMarkRedis);
                }
            }
        }
    }

    private Carrier updateCarrierInfo(String lineId, String stationId, Carrier carrier, StationOrbit orbit) {
        // 更新衣架状态
        HangerCarrierModifyDto dto = new HangerCarrierModifyDto();
        dto.setCurrentLineId(lineId);
        dto.setStatus(CarrierStatus.CITY.getCode());
        dto.setCurrentStationId(stationId);
        dto.setPrevStationId(carrier.getCurrentStationId());
        dto.setUpdateTime(LocalDateTime.now());
        dto.setId(carrier.getId());
        dto.setStationOrbitId(orbit.getId());
        dto.setInOrbitCode(orbit.getInOrbitCode());
        //清空下一站
        dto.setNextStationId("");
        dto.setNextOrbitCode("");
        carrierBiz.update(dto);
        return carrierBiz.queryById(carrier.getId());
    }


    private Carrier addCarrier(String carrierCode, String lineId, String stationId) {
        HangerCarrierAddDto addDto = new HangerCarrierAddDto();
        addDto.setTenantId(TenantEnum.CHANGTING.getCode());
        addDto.setCode(carrierCode);
        addDto.setCurrentLineId(lineId);
        addDto.setStatus(CarrierStatus.CITY.getCode());
        addDto.setCurrentStationId(stationId);
        addDto.setPrevStationId(null);
        addDto.setNextStationId(null);
        addDto.setIsAutoFillSpecial(true);
        String id = carrierBiz.add(addDto);
        if (CommonStringUtils.isEmpty(id)) {
            throw new InaException("新增衣架失败:" + carrierCode);
        }
        return carrierBiz.queryById(id);
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public Map<String, Object> carrierOut(InaCarrierParam param) {

        Line line = this.getLineByCode(param.getLine_code());
        Station station = stationBiz.queryByModel(HangerStationQueryDto.builder().eqStationCode(param.getStation_code()).build());
        if (Objects.isNull(station)) {
            throw new InaException("站位编码不存在: " + param.getStation_code());
        }
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
        if (Objects.isNull(carrier)) {
            throw new InaException("衣架编码不存在-out: " + param.getCarrier_code());
        }
        if (CommonStringUtils.isEmpty(carrier.getSingleFlowId()) || CommonStringUtils.isEmpty(carrier.getArticleNo())) {
            throw new InaException("没有绑定单件流不允许出站, 衣架号: " + param.getCarrier_code() + " ; 站位号: " + param.getStation_code());
        }
        //人机排位信息
        String rankId = this.getRankId(carrier);
        Rank rank = rankBiz.queryById(rankId);
        // 如果没有登录 并且不是桥接站的
        if (CommonStringUtils.isEmpty(station.getCurrentUserId()) && !Objects.equals(station.getStationTypeCode(), StationType.QIAO_JIE.getCode())) {
            // 工序 被删除 也允许出站
            RankStation rs = rankStationBiz.innerJoinQuery(rankId, carrier.getArticleNo(), station.getId());
            if (Objects.isNull(rs) || CommonStringUtils.isEmpty(rs.getConnectProcessSortNumber())) {

            } else {
                // 如果没有登录不允许他提升
                throw new InaException("该站位无人登录: " + param.getStation_code());
            }
        }
        String destinationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrier.getCode();
        Station destination = null;

        // 如果是 桥接站 站位, 不参与计算, 直接返回下一站
        if (Objects.equals(station.getStationTypeCode(), StationType.QIAO_JIE.getCode())) {
            log.info(" 桥接站 站位 衣架: {}", carrier.getCode());
            destination = RedisUtils.getCacheObject(destinationRedisKey);
            if (Objects.isNull(destination)) {
                log.error("桥接站位过来的衣架没有下一站: {}", carrier.getCode());
                throw new InaException("桥接站位过来的衣架没有下一站: " + carrier.getCode());
            }
            return this.buildReturnInfo(carrier, destination, station, Boolean.FALSE);
        }

        // 如果是 KP站位返修的 衣架
        Map<String, Object> map = this.calculateRepairCarrier(carrier, station,
                GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION + carrier.getCode(), "KP站位返修");
        if (CollUtil.isNotEmpty(map)) {
            return map;
        }

        // 如果是 总检站位返修的 衣架
        map = this.calculateRepairCarrier(carrier, station,
                GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_FINAL_CHECK + carrier.getCode(), "总检站位返修");
        if (CollUtil.isNotEmpty(map)) {
            return map;
        }

        // 如果是 中检站位返修的 衣架
        map = this.calculateRepairCarrier(carrier, station,
                GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_MIDDLE_CHECK + carrier.getCode(), "中检站位返修");
        if (CollUtil.isNotEmpty(map)) {
            return map;
        }

        // 如果是 组检站位返修的 衣架
        map = this.calculateRepairCarrier(carrier, station,
                GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_GROUP_CHECK + carrier.getCode(), "组检站位返修");
        if (CollUtil.isNotEmpty(map)) {
            return map;
        }

        // 如果是 KP工序返修 衣架
        map = this.calculateRepairCarrier(carrier, station,
                GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_OPERATION + carrier.getCode(), "KP工序返修");
        if (CollUtil.isNotEmpty(map)) {
            return map;
        }

        // 如果是指定打站的衣架 改成查表不走redis
        map = this.checkAssignGoal(carrier, station);
        if (CollUtil.isNotEmpty(map)) {
            return map;
        }

        // 报工记录数据
        DoneLogAddDto logAddDto = this.addDoneLog(line, carrier, station, rank);
        List<DoneLogAddDto> addDtoList = new ArrayList<>();
        // 计算下一站逻辑
        destination = this.calculateNextStationInfo(rank, station, carrier, logAddDto, addDtoList);
        // add done_log
        if (CollUtil.isNotEmpty(addDtoList)) {
            doneLogBiz.batchAdd(addDtoList);
            // 如果是上裁站的出站, 记录下一个站位是在哪里
            if (Objects.equals(station.getStationTypeCode(), StationType.SHANG_CAI.getCode())) {
                String shangcaiNextStationRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.LINE_SHANGCAI_NEXT_STATION + line.getId();
                RedisUtils.setCacheObject(shangcaiNextStationRedis, destination, Duration.ofDays(1));
            }
            // 判断衣架在主轨上是否可以更改目的站标识
            String changeDestinationFlagRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_CHANGE_DESTINATION_FLAG + carrier.getCode();
            RedisUtils.setCacheObject(changeDestinationFlagRedis, "1", Duration.ofDays(20));
        }
        Map<String, Object> result = this.buildReturnInfo(carrier, destination, station, Boolean.TRUE);
        if (CollUtil.isNotEmpty(addDtoList) && CollUtil.isNotEmpty(result)) {
            // 双要数据统计用, 异步调用方法,放到最后处理
            this.gatherDayYield(addDtoList, line, station, rank.getLineId());
            // 异步更新衣架流水记录
            hangerAsync.asyncUpdateCarrierLog(addDtoList);
        }
        return result;
    }

    private Map<String, Object> checkAssignGoal(Carrier carrier, Station current) {
        AssignGoal goal = assignGoalBiz.queryByModel(AssignGoalQueryDto.builder().eqCarrierId(carrier.getId()).eqSingleFlowId(carrier.getSingleFlowId())
                .eqCurrentStationId(current.getId()).finishStatus(OverhaulFinishStatus.NOT.getCode()).build());
        if (Objects.isNull(goal)) {
            return null;
        }
        Station destination = stationBiz.queryById(goal.getGoalStationId());
        log.info("指定打站的衣架: {}, 下一个站位: {}", carrier.getCode(), destination.getStationCode());
        Map<String, Object> map = this.buildReturnInfo(carrier, destination, current, Boolean.TRUE);
        // 如果是返修的就不能更改目的站
        String changeDestinationFlagRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_CHANGE_DESTINATION_FLAG + carrier.getCode();
        RedisUtils.deleteObject(changeDestinationFlagRedis);
        return map;
    }

    private String updateAssignGoal(Carrier carrier, Station current) {
        AssignGoal goal = assignGoalBiz.queryByModel(AssignGoalQueryDto.builder().eqCarrierId(carrier.getId()).eqSingleFlowId(carrier.getSingleFlowId())
                .eqGoalStationId(current.getId()).finishStatus(OverhaulFinishStatus.NOT.getCode()).build());
        if (Objects.isNull(goal)) {
            return null;
        }
        log.info("指定打站的衣架: {}, 更新为进站状态", carrier.getCode());
        AssignGoalModifyDto dto = new AssignGoalModifyDto();
        dto.setId(goal.getId());
        dto.setFinishStatus(OverhaulFinishStatus.YES.getCode());
        dto.setUpdateTime(LocalDateTime.now());
        assignGoalBiz.update(dto);
        return goal.getCurrentStationCode();
    }


    private void gatherDayYield(List<DoneLogAddDto> addDtoList, Line line, Station station, String rankLineId) {
        addDtoList.forEach(i -> {
            YieldDaySumVo vo = new YieldDaySumVo();
            vo.setUserId(i.getUserId());
            vo.setRankId(i.getRankId());
            vo.setRankLineId(rankLineId);
            vo.setUserName(i.getUserName());
            vo.setWorkNo(i.getWorkNo());
            vo.setLineId(i.getCurrentLineId());
            vo.setStationId(i.getCurrentStationId());
            vo.setSingleFlowId(i.getSingleFlowId());
            vo.setProcessLibId(i.getProcessLibId());
            vo.setProcessLibCode(i.getProcessLibCode());
            vo.setProcessLibName(i.getProcessLibName());
            hangerAsync.asyncGatherDayYield(vo, line, station);
        });
    }

    /**
     * 处理站位信息
     *
     * @param carrier
     * @param destination
     * @param current
     * @param checkFull   是否需要检验满战
     * @return
     */
    private Map<String, Object> buildReturnInfo(Carrier carrier, Station destination, Station current, Boolean checkFull) {
        // 如果当前站是 组检站位 or 返修站位 or 总检站位, 则不需要检验满站
        if (Objects.equals(current.getStationTypeCode(), StationType.QC.getCode())
                || Objects.equals(current.getStationTypeCode(), StationType.WEI_XIU.getCode())
                || Objects.equals(current.getStationTypeCode(), StationType.PEI_DUI.getCode())
                || Objects.equals(current.getStationTypeCode(), StationType.QIAO_JIE.getCode())) {
            checkFull = false;
        }
        //组检站位跨线校验满站
        if (Objects.equals(current.getStationTypeCode(), StationType.QC.getCode())) {
            if (!current.getLineId().equals(destination.getLineId())) {
                checkFull = true;
            }
        }

        StationOrbit currentOrbit = this.getCurrentInOrbit(carrier.getCode(), carrier.getInOrbitCode(), current);
        StationOrbit nextOrbit = this.getInOrbitCode(carrier.getCode(), destination.getId(), checkFull);
        // 更新衣架相关的信息 (出站把进轨编号清空,放入衣架的下一站)
        carrierService.removeCarrierOrbit(carrier, destination.getId(), nextOrbit.getInOrbitCode());
        // 当衣架out时，更改站位和轨道衣架数量 (异步导致站位衣架分配不平衡, 先改为同步)
        hangerAsync.asyncDealWithCarrierOut(carrier.getCode(), current, destination, currentOrbit, nextOrbit);

        Map<String, Object> map = new HashMap<>();
        map.put("carrier_code", carrier.getCode());
        map.put("site", inaProperties.getSite());
        Line line = lineBiz.queryById(destination.getLineId());
        map.put("line_code", line.getLineCode());
        map.put("station_code", destination.getStationCode());
        map.put("infeed_code", nextOrbit.getInOrbitCode());
        map.put("permission_in", true);
        String todoProcessRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STATION_CARRIER_TODO_PROCESS + current.getStationCode()
                + ":" + carrier.getCode();
        // 删除当前衣架在当前站位 in 点要做的工序
        if (RedisUtils.isExistsObject(todoProcessRedis)) {
            RedisUtils.deleteObject(todoProcessRedis);
        }
        //衣架目的站放入redis
        String destinationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrier.getCode();
        RedisUtils.setCacheObject(destinationRedisKey, destination, Duration.ofDays(20));
        return map;
    }

    private StationOrbit getCurrentInOrbit(String carrierCode, String inOrbitCode, Station current) {
        List<StationOrbit> stationOrbitList = stationOrbitBiz.queryList(StationOrbitQueryDto.builder().eqStationId(current.getId()).build());
        if (CollUtil.isEmpty(stationOrbitList)) {
            throw new InaException("该站位未配置入站轨道:" + current.getStationCode());
        }

        boolean insignal = false;
        if (CommonStringUtils.isEmpty(inOrbitCode)) {
            if (stationOrbitList.size() > 1) {
                log.error("该站位有多轨道 && 该衣架没有in信号, 所以不知道该取哪个轨道号: 衣架号:{}, 站位号:{}", carrierCode, current.getStationCode());
                throw new InaException("该站位有多轨道 and 该衣架没有in信号");
            }
        } else {
            //如果手拿衣架以第一个轨道计算
            if (!inOrbitCode.startsWith(current.getStationCode()) && stationOrbitList.size() > 1) {
                log.info("该站位有多轨道 && 该衣架没有in信号, 所以不知道该取哪个轨道号: 衣架号:{}, 站位号:{}, 轨道号:{}", carrierCode,
                        current.getStationCode(), inOrbitCode);
                insignal = true;
            }
        }
        StationOrbit orbit = stationOrbitList.iterator().next();
        // 如果是多轨, 则取衣架in 点的进轨号
        if (stationOrbitList.size() > 1) {
            if (insignal) {
                orbit = stationOrbitList.iterator().next();
            } else {
                orbit = stationOrbitBiz.queryByModel(StationOrbitQueryDto.builder().eqInOrbitCode(inOrbitCode).build());
            }
        }
        return orbit;
    }

    private String getUpdateTime() {
        Integer days = RedisUtils.getCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.REFRESH_CYCLE_DAY);
        if (Objects.isNull(days)) {
            RefreshCycleQueryDto queryDto = RefreshCycleQueryDto.builder().build();
            RefreshCycle cycle = refreshCycleService.queryByModel(queryDto);
            if (Objects.isNull(cycle)) {
                throw new InaException("没有配置周期信息, 请联系管理员");
            }
            days = cycle.getCycleDays();
            RedisUtils.setCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.REFRESH_CYCLE_DAY, days, Duration.ofHours(4));
        }
        //当前时间往前天数
        LocalDateTime dateTime = LocalDateTime.now().minusDays(days);
        return CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD, dateTime) + " 00:00:00";
    }

    /**
     * 处理站位信息
     *
     * @param carrier
     * @param destination
     * @param current
     * @param checkFull   是否需要检验满战
     * @return
     */
    private Map<String, Object> qcBuildReturnInfo(Carrier carrier, Station destination, Station current, Boolean checkFull) {
        // 如果当前站是 组检站位 or 返修站位 or 总检站位, 则不需要检验满站
        if (Objects.equals(current.getStationTypeCode(), StationType.QC.getCode())
                || Objects.equals(current.getStationTypeCode(), StationType.WEI_XIU.getCode())
                || Objects.equals(current.getStationTypeCode(), StationType.PEI_DUI.getCode())
                || Objects.equals(current.getStationTypeCode(), StationType.QIAO_JIE.getCode())) {
            checkFull = false;
        }

        StationOrbit currentOrbit = this.getCurrentInOrbit(carrier.getCode(), carrier.getInOrbitCode(), current);
        StationOrbit nextOrbit = this.getInOrbitCode(carrier.getCode(), destination.getId(), checkFull);

        // 更新衣架相关的信息 (出站把进轨编号清空,放入衣架的下一站)
        carrierService.removeCarrierOrbit(carrier, destination.getId(), nextOrbit.getInOrbitCode());
        // 当衣架out时，更改站位和轨道衣架数量 改为同步
        hangerAsync.asyncDealWithCarrierOut(carrier.getCode(), current, destination, currentOrbit, nextOrbit);

        Map<String, Object> map = new HashMap<>();
        map.put("carrier_code", carrier.getCode());
        map.put("site", inaProperties.getSite());
        Line line = lineBiz.queryById(destination.getLineId());
        map.put("line_code", line.getLineCode());
        map.put("station_code", destination.getStationCode());
        map.put("infeed_code", nextOrbit.getInOrbitCode());
        map.put("permission_in", true);
        String todoProcessRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STATION_CARRIER_TODO_PROCESS + current.getStationCode()
                + ":" + carrier.getCode();
        // 删除当前衣架在当前站位 in 点要做的工序
        if (RedisUtils.isExistsObject(todoProcessRedis)) {
            RedisUtils.deleteObject(todoProcessRedis);
        }
        return map;
    }


    /**
     * 计算最优的轨道号
     *
     * @param stationId
     * @return
     */
    private StationOrbit getInOrbitCode(String carrierCode, String stationId, boolean checkFull) {
        List<StationOrbit> stationOrbitList = stationOrbitBiz.queryList(StationOrbitQueryDto.builder()
                .eqStationId(stationId)
                /*.orbitHardLoadStatus("0")*/
                .build()
        );
        if (CollUtil.isEmpty(stationOrbitList)) {
            throw new InaException("该站位未配置入站轨道:" + stationId);
        }

        List<StationOrbit> filterList = null;
        if (checkFull) {
            // 排除满载和停用的轨道编号
            filterList = stationOrbitList.stream().filter(i -> CommonStringUtils.equals(i.getOrbitStatus(), "1")
                    && !CommonStringUtils.equals(i.getOrbitHardFullStatus(), "1")).toList();
            if (CollUtil.isEmpty(filterList)) {
                String a = stationOrbitList.stream().map(StationOrbit::getInOrbitCode).collect(Collectors.joining(","));
                throw new InaException(carrierCode + ": 没有可用的轨道号, 所有的轨道号都已经软满,满载.轨道号:" + a);
            }
        } else {
            // 排除停用的轨道编号
            filterList = stationOrbitList.stream().filter(i -> (CommonStringUtils.equals(i.getOrbitStatus(), "1")
                    || CommonStringUtils.equals(i.getOrbitStatus(), "2"))
                    && !CommonStringUtils.equals(i.getOrbitHardFullStatus(), "1")).toList();
            if (CollUtil.isEmpty(filterList)) {
                String a = stationOrbitList.stream().map(StationOrbit::getInOrbitCode).collect(Collectors.joining(","));
                throw new InaException(carrierCode + ":没有可用的轨道号, 所有的轨道号都已经软满,满载.轨道号:" + a);
            }
        }

        return Collections.min(filterList, Comparator.comparingInt(StationOrbit::getCurrentVolume));
    }

    private void buildDoneLogByProcessFlow(DoneLogAddDto addDoneLogDto, String articleNo, String processLidId) {
        RankProcessFlow processFlow = rankProcessFlowBiz.queryByModel(RankProcessFlowQueryDto.builder().articleNo(articleNo)
                .rankId(addDoneLogDto.getRankId()).processId(processLidId).build());
        addDoneLogDto.setProcessLibId(processFlow.getProcessId());
        addDoneLogDto.setProcessLibCode(processFlow.getProcessCode());
        addDoneLogDto.setProcessLibName(processFlow.getProcessName());
        addDoneLogDto.setProcessStandTime(processFlow.getStandTime());
        addDoneLogDto.setWorkshopId(processFlow.getWorkshopId());
        addDoneLogDto.setWorkshopCode(processFlow.getWorkshopName());
        addDoneLogDto.setWorkshopName(processFlow.getWorkshopName());
        addDoneLogDto.setComponentId(processFlow.getComponentId());
        //     addDoneLogDto.setComponentCode();
        addDoneLogDto.setComponentName(processFlow.getComponentName());

    }

    private void buildDoneLogBySingleFlow(DoneLogAddDto addDoneLogDto, String singleFlowId) {
        SingleFlow singleFlow = singleFlowBiz.queryById(singleFlowId);
        if (Objects.isNull(singleFlow)) {
            throw new InaException("不存在的单件流id:" + singleFlowId);
        }
        addDoneLogDto.setModelCode(singleFlow.getModelCode());
        addDoneLogDto.setSingleFlowId(singleFlow.getId());
        addDoneLogDto.setSingleFlowCode(singleFlow.getSingleFlowCode());
        addDoneLogDto.setModelPartId(singleFlow.getModelPartId());
        addDoneLogDto.setModelPartCode(singleFlow.getModelPartCode());
        addDoneLogDto.setModelPartName(singleFlow.getModelPartName());
        addDoneLogDto.setMinPackageId(singleFlow.getMinPackageId());
        addDoneLogDto.setMaxPackageId(singleFlow.getMaxPackageId());
        addDoneLogDto.setMeasures(singleFlow.getMeasures());
        addDoneLogDto.setCropTimes(singleFlow.getCropTimes());
        addDoneLogDto.setPartCode(singleFlow.getPartCode());
        addDoneLogDto.setMaterialCode(singleFlow.getMaterialCode());
        addDoneLogDto.setMaterialName(singleFlow.getMaterialName());
        //    addDoneLogDto.setStyleClassifyId(singleFlow.getStyleClassifyId());
        addDoneLogDto.setStyleClassifyName(singleFlow.getStyleClassifyName());
        addDoneLogDto.setBedNumber(singleFlow.getBedNumber());
        addDoneLogDto.setNextId(singleFlow.getNextId());
        addDoneLogDto.setPackageNumber(singleFlow.getPackageNumber());
        addDoneLogDto.setPiecesCopy(singleFlow.getPiecesCopy());
        addDoneLogDto.setPgNumber(singleFlow.getPgNumber());
        addDoneLogDto.setNumber(singleFlow.getNumber());
        addDoneLogDto.setSort(singleFlow.getSort());
        addDoneLogDto.setCode(singleFlow.getCode());
        addDoneLogDto.setColor(singleFlow.getColor());
    }

    private DoneLogAddDto addDoneLog(Line line, Carrier carrier, Station station, Rank rank) {
        DoneLogAddDto addDoneLogDto = new DoneLogAddDto();
        addDoneLogDto.setTenantId(TenantEnum.CHANGTING.getCode());
        addDoneLogDto.setCarrierId(carrier.getId());
        addDoneLogDto.setCarrierCode(carrier.getCode());
        addDoneLogDto.setCurrentLineId(carrier.getCurrentLineId());

        addDoneLogDto.setCurrentLineCode(line.getLineCode());
        addDoneLogDto.setCurrentStationId(station.getId());
        addDoneLogDto.setCurrentStationCode(station.getStationCode());
        addDoneLogDto.setPrevStationId(carrier.getPrevStationId());
        addDoneLogDto.setNextStationId(carrier.getNextStationId());
        addDoneLogDto.setUserId(station.getCurrentUserId());
        addDoneLogDto.setWorkNo(station.getCurrentWorkNo());
        addDoneLogDto.setUserName(station.getCurrentUserName());
        addDoneLogDto.setPresentNum(station.getCurrentPresentNum());
        addDoneLogDto.setDoneCount(1);
        addDoneLogDto.setDoneDate(CommonDateUtils.getDate());
        addDoneLogDto.setHangerBrandCode(carrier.getHangerBrandCode());
        addDoneLogDto.setHangerBrandName(carrier.getHangerBrandName());
        addDoneLogDto.setRankId(rank.getId());
        addDoneLogDto.setDeptId(rank.getDeptId());
        addDoneLogDto.setDeptName(rank.getDeptName());
        return addDoneLogDto;
    }

    private void buildDoneLogByStationProcess(DoneLogAddDto addDoneLogDto, RankStationProcess process) {
        addDoneLogDto.setModelId(process.getModelId());
        addDoneLogDto.setArticleNo(process.getArticleNo());
        addDoneLogDto.setLineType(process.getLineType().byteValue());
        addDoneLogDto.setSortNum(process.getSortNum());
        addDoneLogDto.setBeforeProcessId(process.getBeforeProcessId());
        addDoneLogDto.setNextProcessId(process.getNextProcessId());
    }

    @Override
    public Map<String, Object> carrierExitrequest(InaCarrierParam param) {
        Line line = this.getLineByCode(param.getLine_code());
        Station station = stationBiz.queryByModel(HangerStationQueryDto.builder().eqStationCode(param.getStation_code()).build());
        if (Objects.isNull(station)) {
            throw new InaException("站位编码不存在");
        }
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
        if (Objects.isNull(carrier)) {
            throw new InaException("衣架编码不存在-exitrequest:" + param.getCarrier_code());
        }

        boolean can = true;
        // 如果是上裁站位, 进行裁片绑定操作
        if (Objects.equals(station.getStationTypeCode(), StationType.SHANG_CAI.getCode()) && CommonStringUtils.isNotEmpty(param.getCarrier_code())) {
            // 裁片绑定操作校验(调 双要 的接口)
            can = cutPiecePutOnService.bindCarrierIsSuccess(param.getCarrier_code(), station.getId());
            if (!can) {
                // 如果第一个没有裁片绑定, 在请求一次
                cutPiecePutOnService.noticeAllowBindCarrier(param.getCarrier_code(), station.getId());
                log.info("裁片绑定失败, 重新请求裁片绑定接口, 衣架号:{}", param.getCarrier_code());
            }
        }

        Map<String, Object> map = new HashMap<>();
        map.put("carrier_code", param.getCarrier_code());
        map.put("site", param.getSite());
        map.put("line_code", param.getLine_code());
        map.put("station_code", param.getStation_code());
        map.put("can", can);
        return map;
    }

    @Override
    public List<HangerQuery> carrierQuery(InaCarrierParam param) {
        List<HangerQuery> list = new ArrayList<>();
/*        Position currentPosition = Position.builder().site().line_code().station_code().infeed_code().type().permission_in().pushrod_index().track_code().build();
        Position destinationPosition = Position.builder().site().line_code().station_code().infeed_code().type().permission_in().pushrod_index().track_code().build();
        HangerQuery.builder().carrier_code("1234").current_position(currentPosition).destination_position(currentPosition).build();
        HangerQuery.builder().carrier_code("1234").current_position(currentPosition).destination_position(destinationPosition).build();
        list.add();*/

        return list;
    }

    @Override
    public HangerQuery carrierQuerySingle(String carrierCode) {
        //新增衣架
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(carrierCode).build());
        if (Objects.isNull(carrier)) {
            throw new InaException("衣架编码不存在-carrierQuerySingle:" + carrierCode);
        }
        if (CommonStringUtils.isEmpty(carrier.getCurrentStationId())) {
            throw new InaException("衣架当前站位信息为空: " + carrierCode);
        }
        Station current = stationBiz.queryById(carrier.getCurrentStationId());
        Line currentLine = lineBiz.queryById(current.getLineId());
        Position currentPosition = Position.builder().site(inaProperties.getSite()).line_code(currentLine.getLineCode()).station_code(current.getStationCode())
                .infeed_code(this.getInOrbitCode(carrierCode, current.getId(), false).getInOrbitCode()).type(1).permission_in(true)
                .build();
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrier.getCode();
        Station destination = RedisUtils.getCacheObject(redisKey);
        if (Objects.isNull(destination)) {
            if (CommonStringUtils.isEmpty(carrier.getNextStationId())) {
                throw new InaException("当前衣架目的站信息为空: " + carrierCode);
            }
            destination = stationBiz.queryById(carrier.getNextStationId());
        }
        if (Objects.isNull(destination)) {
            log.error("不存在站位信息: carrier.getNextStationId:{}", carrier.getNextStationId());
            throw new InaException("不存在站位信息");
        }
        String orbitCode = carrier.getNextOrbitCode();
        if (CommonStringUtils.isEmpty(orbitCode)) {
            orbitCode = this.getInOrbitCode(carrierCode, destination.getId(), false).getInOrbitCode();
        }
        Line destinationLine = lineBiz.queryById(destination.getLineId());
        Position destinationPosition = Position.builder().site(inaProperties.getSite()).line_code(destinationLine.getLineCode()).station_code(destination.getStationCode())
                .infeed_code(orbitCode).type(0).permission_in(true)
                .build();
        return HangerQuery.builder().carrier_code(carrierCode).current_position(currentPosition).destination_position(destinationPosition).build();
    }

    @Override
    public HangerLocation carrierRelocation(InaCarrierParam param) {
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
        if (Objects.isNull(carrier)) {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                log.error(e.getMessage(), e);
                throw new ServiceException(e.getMessage());
            }
            carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
        }
        String orbitCode = null;
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + param.getCarrier_code();
        Station destination = RedisUtils.getCacheObject(redisKey);
        if (Objects.isNull(destination)) {
            if (!Objects.isNull(carrier) && CommonStringUtils.isNotEmpty(carrier.getNextStationId())) {
                destination = stationBiz.queryById(carrier.getNextStationId());
                orbitCode = carrier.getNextOrbitCode();
            } else {
                destination = stationBiz.queryByModel(HangerStationQueryDto.builder().eqStationCode(param.getStation_code()).build());
            }
        }
        if (Objects.isNull(destination)) {
            log.error("数据异常导致不存在站位信息: stationCode:{}, carrier.getNextStationId:{}", param.getStation_code(), carrier.getNextStationId());
            throw new InaException("不存在站位信息");
        }
        if (CommonStringUtils.isEmpty(orbitCode)) {
            orbitCode = this.getInOrbitCode(carrier.getCode(), destination.getId(), false).getInOrbitCode();
        }

        Line destinationLine = lineBiz.queryById(destination.getLineId());
        return HangerLocation.builder().carrier_code(param.getCarrier_code()).site(inaProperties.getSite())
                .line_code(destinationLine.getLineCode()).station_code(destination.getStationCode()).infeed_code(orbitCode)
                .permission_in(true).build();
    }

    /**
     * 计算 衣架的下一站逻辑
     *
     * @param station
     * @param carrier
     * @param addDoneLogDto
     * @param addDtoList
     * @return
     */
    private Station calculateNextStationInfo(Rank rank, Station station, Carrier carrier, DoneLogAddDto addDoneLogDto, List<DoneLogAddDto> addDtoList) {

        // 该条产线工序流的所有工序信息
        RankStationProcessQueryDto queryDto = RankStationProcessQueryDto.builder().eqRankId(rank.getId()).eqArticleNo(carrier.getArticleNo())
                .build();
        queryDto.setSortColumn("+sortNum");
        List<RankStationProcess> allRankStationProcessesList = rankStationProcessBiz.queryList(queryDto);
        // 所有的工序顺序号和工序id
        Map<Integer, String> allProcessSortNumberMap = new LinkedHashMap<>();
        // 所有的工序顺序号
        Set<Integer> allProcessSortNumberSet = new LinkedHashSet<>();
        // 所有的工序号 和 排位信息
        Map<String, RankStationProcess> allProcessMap = new LinkedHashMap<>();
        allRankStationProcessesList.forEach(rankStationProcess -> {
            allProcessSortNumberMap.put(rankStationProcess.getSortNum(), rankStationProcess.getProcessId());
            allProcessMap.put(rankStationProcess.getProcessId(), rankStationProcess);
            if (Objects.equals(rankStationProcess.getStatus(), Status.ABLE.getCode())) {
                allProcessSortNumberSet.add(rankStationProcess.getSortNum());
            }
        });
        log.info("衣架: {}, 所有的工序顺序号: {}", carrier.getCode(), allProcessSortNumberSet);

        // 查询这个衣架所有 已经做的工序
        DoneLogQueryDto queryDtoA = DoneLogQueryDto.builder().eqCarrierId(carrier.getId())
                .eqArticleNo(carrier.getArticleNo()).singleFlowId(carrier.getSingleFlowId())
                .build();
        queryDtoA.setSortColumn("+sortNum");
        List<DoneLog> doneLogListA = doneLogBiz.queryList(queryDtoA);
        // 已经做的工序
        List<Integer> doneSortNumList = doneLogListA.stream().map(DoneLog::getSortNum).toList();
        log.info("衣架: {}, 当前衣架已经做的工序:{}", carrier.getCode(), doneSortNumList);
        // 还需要做的工序
        List<Integer> todoSortNumList = allProcessSortNumberSet.stream().filter(i -> !doneSortNumList.contains(i)).toList();
        log.info("衣架: {}, 当前衣架还需要做的工序:{}", carrier.getCode(), todoSortNumList);

        RankStation rankStation = rankStationBiz.innerJoinQuery(rank.getId(), carrier.getArticleNo(), station.getId());
        // 该站位在 out点 要做的所有工序
        String connectProcessSortNumber = null;
        if (Objects.isNull(rankStation)) {
            rankStation = rankStationBiz.queryByModel(RankStationQueryDto.builder().eqRankId(rank.getId()).eqStationId(station.getId())
                    .eqArticleNo(carrier.getArticleNo()).build());
        } else {
            connectProcessSortNumber = rankStation.getConnectProcessSortNumber();
        }

        String todoProcessRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STATION_CARRIER_TODO_PROCESS + station.getStationCode()
                + ":" + carrier.getCode();
        // 该站位在 in点 要做的所有工序
        String todoProcessSortNumber = RedisUtils.getCacheObject(todoProcessRedis);
        // 如果 该站位 没有配置工序
        if (CommonStringUtils.isEmpty(connectProcessSortNumber)) {
            if (CommonStringUtils.isEmpty(todoProcessSortNumber)) {
                String rankStationId = null;
                if (Optional.ofNullable(rankStation).isPresent()) {
                    rankStationId = rankStation.getId();
                }
                // 如果该站位没有配置过工序, 则出站找它接下来要做的工序
                log.info("衣架号: {} 该站位没有配置过工序: RankStationId:{}, stationCode:{}", carrier.getCode(), rankStationId, station.getStationCode());
                if (CollUtil.isEmpty(todoSortNumList)) {
                    log.info("衣架号: {}, 该站位没有配置过工序stationCode:{}, 所有工序已经做完所以回挂片站", carrier.getCode(), station.getStationCode());
                    // 如果要做的工序为空, 证明所有的工序已经做完了,回挂片站
                    return this.firstStation(allRankStationProcessesList.iterator().next().getRankStationId());
                } else {
                    // 去它下一个要做的工序
                    Integer nextSortNum = todoSortNumList.iterator().next();
                    log.info("衣架号: {}, 该站位没有配置过工序stationCode:{}, 下一道工序:{}", carrier.getCode(), station.getStationCode(), nextSortNum);
                    //下一个工序所属的站位
                    List<Station> nextStationList = this.getStationListByNextSortNum(nextSortNum, rank.getId(), carrier.getArticleNo());
                    log.info("衣架号: {}, 该站位没有配置过工序stationCode: {}, 下一道工序所属的站位: {}", carrier.getCode(), station.getStationCode(), nextStationList);
                    //找到最优的站位, 判断该站位是否可用, 该站位是否满站, 站位是否有员工登录
                    return this.calculateStation(carrier.getCode(), nextStationList, station);
                }
            } else {
                log.info("衣架号: {} 该站位的工序已经被删除 in点存在的工序:{}, out点的工序:{}", carrier.getCode(), todoProcessSortNumber, connectProcessSortNumber);
                // 出站去同工序的另一站, 如果同工序没有另一站, 则直接报错 (该站位的所有工序都被删除)
                return this.delProcessConditionA(carrier.getCode(), todoProcessSortNumber, rank.getId(), carrier.getArticleNo(), station,
                        allProcessSortNumberSet, todoSortNumList);
            }
        } else { // 该站位有 工序
            if (CommonStringUtils.isEmpty(todoProcessSortNumber)) {
                // 有可能是上裁站
                log.info("衣架号: {} 该站位没有 in 信号, stationCode:{}, stationTypeName:{}", carrier.getCode(), station.getStationCode(), station.getStationTypeName());
            } else {
                // 如果该站位被删除过工序
                if (!Objects.equals(connectProcessSortNumber, todoProcessSortNumber)) {
                    log.info("衣架号: {} 该站位被 删除过工序: in点存在的工序:{}, out点的工序:{}", carrier.getCode(), todoProcessSortNumber, connectProcessSortNumber);
                    // 出站去同工序的另一站, 如果同工序没有另一站, 则直接报错 (该站的部分工序被删除)
                    Station a = this.delProcessConditionB(todoProcessSortNumber, connectProcessSortNumber, rank.getId(), carrier, station,
                            doneSortNumList, todoSortNumList);
                    if (!Objects.isNull(a)) {
                        return a;
                    }
                }
            }
        }
        //该站位要做的所有工序 的顺序号
        List<Integer> stationProcessSortNumberList = Arrays.stream(connectProcessSortNumber.split(",")).map(Integer::valueOf).toList();
        log.info("衣架号: {}, 该站位要做的所有工序顺序号: {}", carrier.getCode(), stationProcessSortNumberList);
        queryDto = RankStationProcessQueryDto.builder().eqRankStationId(rankStation.getId()).status(Status.ABLE.getCode())
                .eqArticleNo(carrier.getArticleNo()).sortNumList(stationProcessSortNumberList).build();
        queryDto.setSortColumn("+sortNum");
        List<RankStationProcess> rankStationProcessesList = rankStationProcessBiz.queryList(queryDto);
        // 所有要做的工序号
        List<Integer> allProcessSortNumberList = new ArrayList<>(allProcessSortNumberSet);
        // 如果站位内的工序被停用
        if (CollUtil.isEmpty(rankStationProcessesList)) {
            queryDto.setStatus(null);
            rankStationProcessesList = rankStationProcessBiz.queryList(queryDto);
            if (CollUtil.isEmpty(rankStationProcessesList)) {
                throw new InaException("该站位没有关联工序: RankStationId:" + rankStation.getId());
            }
            allProcessSortNumberSet.addAll(stationProcessSortNumberList);
            List<Integer> aaa = new ArrayList<>(allProcessSortNumberSet);
            Collections.sort(aaa);
            allProcessSortNumberList = aaa;
            log.info("衣架: {}, 所有的工序顺序号(包括停用的): {}", carrier.getCode(), allProcessSortNumberList);
        }
        // 组装报工数据
        addDoneLogDto.setRankStationId(rankStation.getStationId());
        this.buildDoneLogBySingleFlow(addDoneLogDto, carrier.getSingleFlowId());
        // 当前站位要做的工序(剔除已经做过的)
        List<Integer> doneProcessSortList = stationProcessSortNumberList.stream().filter(i -> !doneSortNumList.contains(i)).toList();
        if (doneProcessSortList.size() > 1) {
            // 如果是多个工序的话,判断是否回流的情况
            doneProcessSortList = this.calculateBackStream(doneProcessSortList, todoSortNumList);
        }
        // 当前站位做的工序id
        List<String> doneProcessIdList = new ArrayList<>();
        doneProcessSortList.forEach(i -> doneProcessIdList.add(allProcessSortNumberMap.get(i)));
        List<Integer> finalDoneProcessSortList = doneProcessSortList;
        // 未来还要做的工序
        List<Integer> futureToDoSortList = todoSortNumList.stream().filter(i -> !finalDoneProcessSortList.contains(i)).toList();
        //下一道工序 序号
        Integer nextSortNum = null;
        if (CollUtil.isNotEmpty(futureToDoSortList)) {
            nextSortNum = futureToDoSortList.iterator().next();
        }
        log.info("衣架号:{}, 即将记工的工序:{}, 下一道工序:{}", carrier.getCode(), doneProcessSortList, nextSortNum);
        // 如果要记工的工序,已经是做过的,则重新计算下一站
        List<Integer> abcList = doneProcessSortList.stream().filter(doneSortNumList::contains).toList();
        if (CollUtil.isNotEmpty(abcList)) {
            log.info("衣架号: {}, 当前站位的衣架有问题: 已经做过的工序重复返回, 将要记工的工序:{}", carrier.getCode(), doneProcessSortList);
            nextSortNum = null;
        }
        // 如果即将完成的工序确实是正好要做的
        if (CollUtil.isNotEmpty(todoSortNumList) && CollUtil.isNotEmpty(doneProcessSortList) && Objects.equals(todoSortNumList.get(0), doneProcessSortList.get(0))) {
            log.info("衣架号:{} 如果即将完成的工序确实是正好要做的", carrier.getCode());
        } else {
            nextSortNum = null;
        }
        boolean flag = false;
        // 目的站位
        Station destination = null;
        /* 根据下一个工序, 查询下一个站位, 如果下个站位有多个, 则需要判断哪个站位是最优的 */
        if (Objects.isNull(nextSortNum)) {
            // 重新计算下一个站位(防止衣架乱跑导致下一站不知道在哪里而回01站位)
            nextSortNum = this.calculateNextSortNum(allProcessSortNumberList, doneProcessSortList, doneSortNumList, carrier, todoSortNumList);
            if (Objects.isNull(nextSortNum)) {
                flag = true;
                // 回到裁片站位
                destination = this.firstStation(allRankStationProcessesList.iterator().next().getRankStationId());
            } else if (nextSortNum == -1) {
                // 回到裁片站位
                destination = this.firstStation(allRankStationProcessesList.iterator().next().getRankStationId());
            } else {
                //下一个工序所属的站位
                List<Station> nextStationList = this.getStationListByNextSortNum(nextSortNum, rank.getId(), carrier.getArticleNo());
                //找到最优的站位, 判断该站位是否可用, 该站位是否满站, 站位是否有员工登录
                destination = this.calculateStation(carrier.getCode(), nextStationList, station);
            }
        } else {
            flag = true;
            //下一个工序所属的站位
            List<Station> nextStationList = this.getStationListByNextSortNum(nextSortNum, rank.getId(), carrier.getArticleNo());
            //找到最优的站位, 判断该站位是否可用, 该站位是否满站, 站位是否有员工登录
            destination = this.calculateStation(carrier.getCode(), nextStationList, station);
        }
        log.info("当前衣架:{} 下一道工序: {}", carrier.getCode(), nextSortNum);
        //更新衣架下一工序
        if (nextSortNum != null) {
            carrierService.upCarrierOprn(carrier.getId(), nextSortNum);
        }
        if (flag) {
            // 报工记录数据 放入 下一个站位
            addDoneLogDto.setNextStationId(destination.getId());
            List<String> operationsList = new ArrayList<>();
            doneProcessIdList.forEach(i -> {
                DoneLogAddDto addDto = new DoneLogAddDto();
                BeanUtils.copyProperties(addDoneLogDto, addDto);
                this.buildDoneLogByProcessFlow(addDto, carrier.getArticleNo(), i);
                this.buildDoneLogByStationProcess(addDto, allProcessMap.get(i));
                addDtoList.add(addDto);
                operationsList.add(allProcessMap.get(i).getProcessName());
            });
            // 放入当前要做的工序
            String operationsRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STATION_TODO_PROCESS + station.getStationCode();
            RedisUtils.setCacheObject(operationsRedis, operationsList, Duration.ofDays(1));
        }
        return destination;
    }

    private List<Integer> calculateBackStream(List<Integer> a, List<Integer> b) {
        List<Integer> c = new ArrayList<>();
        for (int i = 0; i < a.size() && i < b.size(); i++) {
            if (Objects.equals(a.get(i), b.get(i))) {
                c.add(a.get(i));
            }
        }
        return c;
    }

    private Integer calculateNextSortNum(List<Integer> allProcessSortNumberList, List<Integer> doneProcessSortList, List<Integer> doneSortNumList,
                                         Carrier carrier, List<Integer> todoSortNumList) {
        /**
         * 0. 如果确实是最后一道工序,则不处理
         * 1. 拿出所有要做的工序
         * 2. 拿到所有已经做的工序
         * 3. 拿到当前站位做的工序
         * 4. 如果是之前已经做过的工序, 则不计件并且定位到最新应该要返回的站位
         * 5. 如果是未来的工序, 则定位到应该要回的站位并且不计件
         */
        // 还需要做的工序
        log.info("当前衣架还需要做的工序:{}, 衣架号:{}", todoSortNumList, carrier.getCode());
        if (CollUtil.isEmpty(todoSortNumList)) {
            return -1;
        }
        boolean isEqual = new HashSet<>(todoSortNumList).equals(new HashSet<>(doneProcessSortList));
        // 如果确实是最后一道工序,则不处理
        if (CollUtil.isNotEmpty(allProcessSortNumberList) && CollUtil.isNotEmpty(doneProcessSortList)
                && Objects.equals(allProcessSortNumberList.get(allProcessSortNumberList.size() - 1), doneProcessSortList.get(doneProcessSortList.size() - 1))
                && isEqual) {
            return null;
        }
        log.info("重新计算下一个站位(防止衣架乱跑导致下一站不知道在哪里而回01站位)");
        log.info("2当前衣架准备记工的工序:{}, 衣架号:{}", doneProcessSortList, carrier.getCode());
        // 如果要记工的工序, 在之前已经做过了
        List<Integer> abcList = doneProcessSortList.stream().filter(doneSortNumList::contains).toList();
        // 如果是之前已经做过的工序, 则不计件并且定位到最新应该要返回的站位
        if (CollUtil.isNotEmpty(abcList)) {
            log.info("如果是之前已经做过的工序, 则不计件并且定位到最新应该要返回工序号:{}, 衣架号:{}", todoSortNumList.get(0), carrier.getCode());
            return todoSortNumList.iterator().next();
        }
        // 如果即将完成的工序确实是正好要做的
        if (CollUtil.isNotEmpty(doneProcessSortList) && Objects.equals(todoSortNumList.get(0), doneProcessSortList.get(0))) {
            log.info("如果即将完成的工序确实是正好要做的");
            throw new InaException("该衣架不应该出现在这里:" + carrier.getCode());
        } else {
            log.info("即将完成的工序不是按顺序要做的工序号,返回没做的下一道工序号:{}, 衣架号:{}", todoSortNumList.get(0), carrier.getCode());
            return todoSortNumList.iterator().next();
        }
    }

    private List<Station> getStationListByNextSortNum(Integer nextSortNum, String rankId, String articleNo) {
        RankStationProcessQueryDto queryDto = RankStationProcessQueryDto.builder().eqRankId(rankId).eqArticleNo(articleNo)
                .status(Status.ABLE.getCode()).sortNum(nextSortNum).build();
        //下一个工序所属的站位
        List<RankStationProcess> nextRankStationProcessesList = rankStationProcessBiz.queryList(queryDto);
        if (CollUtil.isEmpty(nextRankStationProcessesList)) {
            log.warn("工序已被删除 or 人机排位数据异常RankStationProcess: queryDto:{}", queryDto);
            throw new InaException("工序已被删除 or 人机排位数据异常RankStationProcess");
        }
        List<String> list = nextRankStationProcessesList.stream().map(RankStationProcess::getRankStationId).toList();
        RankStationQueryDto rankStationQueryDto = RankStationQueryDto.builder().idList(list).status(Status.ABLE.getCode()).build();
        List<RankStation> nextRankStationList = rankStationBiz.queryList(rankStationQueryDto);
        if (CollUtil.isEmpty(nextRankStationList)) {
            log.warn("下一道工序的所有站位都已经停用, 请检查人机排位:rankId{}", rankId);
            throw new InaException("下一道工序的所有站位都已经停用, 请检查人机排位: rankId:" + rankId);
        }
        return stationBiz.queryList(HangerStationQueryDto.builder().idList(nextRankStationList.stream().map(RankStation::getStationId).toList()).build());
    }

    private Station delProcessConditionB(String todoProcessSortNumber, String connectProcessSortNumber, String rankId, Carrier carrier, Station station,
                                         List<Integer> doneSortNumList, List<Integer> todoSortNumList) {
        /**
         *  1. 查询这个衣架所有 已经做的工序
         *  2. 和他在in点要做的工序进行对比, 找到被删除的工序 要去哪里
         *  3.
         */
        List<Integer> inProcessSortNumberList = Arrays.stream(todoProcessSortNumber.split(",")).map(Integer::valueOf).toList();
        List<Integer> outProcessSortNumberList = Arrays.stream(connectProcessSortNumber.split(",")).map(Integer::valueOf).toList();
        // 被删除的工序
        List<Integer> different = inProcessSortNumberList.stream().filter(i -> !outProcessSortNumberList.contains(i)).toList();
        // 计算得出哪个删除的工序没做
        Integer nextSortNum = this.findElement(different, doneSortNumList);
        if (Objects.isNull(nextSortNum)) {
            log.info("衣架号: {}, 计算哪个工序删除时的结果, 被删除的工序different:{}, 做过的工序doneSortNumList:{}", carrier.getCode(), different, doneSortNumList);
            return null;
        }
        if (CollUtil.isNotEmpty(todoSortNumList) && !Objects.equals(nextSortNum, todoSortNumList.get(0))) {
            log.info("衣架号: {}, 删除的工序和即将记工的工序无关, 被删除的工序different:{}, 未做的工序todoSortNumList:{}", carrier.getCode(), different, todoSortNumList);
            return null;
        }
        log.info("衣架号: {}, 被删除的工序正好是要记工的different:{}", carrier.getCode(), different);
        //下一个工序所属的站位
        List<Station> nextStationList = this.getStationListByNextSortNum(nextSortNum, rankId, carrier.getArticleNo());
        //找到最优的站位, 判断该站位是否可用, 该站位是否满站, 站位是否有员工登录
        return this.calculateStation(carrier.getCode(), nextStationList, station);
    }

    /**
     * 计算是哪个工序删除了
     *
     * @param a
     * @param b
     * @return
     */
    private Integer findElement(List<Integer> a, List<Integer> b) {
        for (Integer elementA : a) {
            boolean allLess = true;
            for (Integer elementB : b) {
                if (elementB >= elementA) {
                    allLess = false;
                    break;
                }
            }
            if (allLess) {
                return elementA;
            }
        }
        return null;  // 如果没有找到符合条件的元素
    }

    private Station delProcessConditionA(String carrierCode, String todoProcessSortNumber, String rankId, String articleNo, Station station,
                                         Set<Integer> allProcessSortNumberSet, List<Integer> todoSortNumList) {
        // List<Integer> todoProcessSortNumberList = Arrays.stream(todoProcessSortNumber.split(",")).map(Integer::valueOf).toList();
        // Integer sortNum = todoProcessSortNumberList.iterator().next();
        Integer sortNum = null;
        // 返回下一个要做的工序
        if (CollUtil.isNotEmpty(todoSortNumList)) {
            sortNum = todoSortNumList.iterator().next();
        } else {    // 返回第一个工序
            sortNum = allProcessSortNumberSet.iterator().next();
        }
        //下一个工序所属的站位
        List<Station> nextStationList = this.getStationListByNextSortNum(sortNum, rankId, articleNo);
        //找到最优的站位, 判断该站位是否可用, 该站位是否满站, 站位是否有员工登录
        return this.calculateStation(carrierCode, nextStationList, station);
    }

    private Station firstStation(String rankStationId) {
        RankStation rankStation = rankStationBiz.queryById(rankStationId);
        return stationBiz.queryById(rankStation.getStationId());
    }

    /**
     * 计算最优的站位(判断该站位是否可用, 该站位是否满站, 站位是否有员工登录)
     *
     * @param stationList
     * @param current     是否校验满站
     * @return
     */
    private Station calculateStation(String carrierCode, List<Station> stationList, Station current) {
        if (CollUtil.isEmpty(stationList)) {
            throw new InaException("没有可用的站位");
        }
        log.info("衣架号: {}, 站位满站信息: {}", carrierCode, stationList);
        boolean checkFull = true;
        // 如果当前站是 组检站位 or 返修站位 or 总检站位, 则不需要检验满站
        if (Objects.equals(current.getStationTypeCode(), StationType.QC.getCode())
                || Objects.equals(current.getStationTypeCode(), StationType.WEI_XIU.getCode())
                || Objects.equals(current.getStationTypeCode(), StationType.PEI_DUI.getCode())) {
            checkFull = false;
        }

        /**
         * 组检站位跨线校验满站
         */
        if (Objects.equals(current.getStationTypeCode(), StationType.QC.getCode())) {
            for (Station station : stationList) {
                if (!station.getLineId().equals(current.getLineId())) {
                    checkFull = true;
                    break;
                }
            }
        }

        /**
         * 查询是否比例分配
         */
        if (stationList.size() > 1) {
            // 总系数大小
            Integer yingzTotal = 0;
            // 总衣架数
            Integer countTotal = 0;
            // 每个工位一共有几个衣架 {1221:30, 1222:50}
            Map<String, Integer> stationCount = new HashMap<String, Integer>();
            // 每个工位进站系数值 {1221:1, 1222:2}
            Map<String, Integer> stationYingz = new HashMap<String, Integer>();
            for (Station station : stationList) {
                if (!Objects.isNull(station.getProPortion()) && station.getProPortion() > 0) {
                    stationYingz.put(station.getStationCode(), station.getProPortion());
                    stationCount.put(station.getStationCode(), station.getCurrentVolume());
                    yingzTotal += station.getProPortion();
                    countTotal += station.getCurrentVolume();
                }
            }
            if (stationYingz.size() == stationList.size() && countTotal > 0) {
                //根据比例排序
                Collections.sort(stationList, new Comparator<Station>() {
                    public int compare(Station o1, Station o2) {
                        return o1.getProPortion() - o2.getProPortion();
                    }
                });
                log.info(carrierCode + "站位按比例分配: {}", stationYingz);
                log.info(carrierCode + "站位按比例分配数量: {}", stationCount);
                for (Station station : stationList) {
                    String stationcode = station.getStationCode();
                    //衣架当前占比
                    double countRate = Double.valueOf(stationCount.get(stationcode)) / countTotal;
                    //要求的占比
                    double yingzRate = Double.valueOf(stationYingz.get(stationcode)) / yingzTotal;
                    if (countRate <= yingzRate) {
                        if (!checkFull) {
                            if (CommonStringUtils.equals(station.getStationStatus(), "0") ||
                                    CommonStringUtils.equals(station.getStationHardFullStatus(), "1")) {
                                throw new InaException(carrierCode + ":所有的站位都已经停用或者软满,满载.站位号:" + station.getStationCode());
                            }
                        } else {
                            if (!CommonStringUtils.equals(station.getStationStatus(), "1") ||
                                    CommonStringUtils.equals(station.getStationHardFullStatus(), "1")) {
                                throw new InaException(carrierCode + ":所有的站位都已经停用或者软满,满载.站位号:" + station.getStationCode());
                            }
                        }
                        return station;
                    }
                }
            }
        }

        String tostationids = stationList.stream().map(Station::getId).collect(Collectors.joining(","));
        String fullstaionKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.STATION_FULLSTATION_LABEL + tostationids;
        String tostaionKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.STATION_TOSTATION_FROM + tostationids;

        List<Station> filterList = null;
        if (!checkFull) {
            //排除已经停用的站位, 排除非登录的站位(zu)
            filterList = stationList.stream().filter(i -> (CommonStringUtils.equals(i.getStationStatus(), "1")
                    || Objects.equals(i.getStationStatus(), "2"))
                    && !CommonStringUtils.equals(i.getStationHardFullStatus(), "1")).toList();
            if (CollUtil.isEmpty(filterList)) {
                //锁定该站位为满站,要去往的站集合
                List<String> fromStationIds = RedisUtils.getCacheObject(fullstaionKey);
                if (CollUtil.isEmpty(fromStationIds)) {
                    fromStationIds = new ArrayList<>();
                    fromStationIds.add(current.getId());
                    RedisUtils.setCacheObject(fullstaionKey, fromStationIds, Duration.ofSeconds(35));
                } else {
                    if (!fromStationIds.contains(current.getId())) {
                        fromStationIds.add(current.getId());
                        RedisUtils.setCacheObject(fullstaionKey, fromStationIds, Duration.ofSeconds(35));
                    }
                }

                String a = stationList.stream().map(Station::getStationCode).collect(Collectors.joining(","));
                throw new InaException(carrierCode + ":所有的站位都已经停用或者软满,满载.站位号:" + a);
            }
        } else {
            //排除已经停用的站位, 排除非登录的站位, 排除满站的站位
            filterList = stationList.stream().filter(i -> CommonStringUtils.equals(i.getStationStatus(), "1")
                    && !CommonStringUtils.equals(i.getStationHardFullStatus(), "1")).toList();
            if (CollUtil.isEmpty(filterList)) {
                //锁定该站位为满站,要去往的站集合
                List<String> fromStationIds = RedisUtils.getCacheObject(fullstaionKey);
                if (CollUtil.isEmpty(fromStationIds)) {
                    fromStationIds = new ArrayList<>();
                    fromStationIds.add(current.getId());
                    RedisUtils.setCacheObject(fullstaionKey, fromStationIds, Duration.ofSeconds(35));
                } else {
                    if (!fromStationIds.contains(current.getId())) {
                        fromStationIds.add(current.getId());
                        RedisUtils.setCacheObject(fullstaionKey, fromStationIds, Duration.ofSeconds(35));
                    }
                }
                String a = stationList.stream().map(Station::getStationCode).collect(Collectors.joining(","));
                throw new InaException(carrierCode + ":所有的站位都已经停用或者软满,满载.站位号:" + a);
            }
        }
        //出站解除满站限制值
        if (RedisUtils.isExistsObject(fullstaionKey)) {
            List<String> fromStationIds = RedisUtils.getCacheObject(fullstaionKey);
            //判断是否还有其他站位去往同一目的站，上次是本站去的需等另一站出站
            if (RedisUtils.isExistsObject(tostaionKey)) {
                String currnid = RedisUtils.getCacheObject(tostaionKey);
                List<String> nocontinsIds = fromStationIds.stream().filter(i -> !CommonStringUtils.equals(i, current.getId())).toList();
                if (CollUtil.isNotEmpty(nocontinsIds) && CommonStringUtils.equals(current.getId(), currnid)) {
                    String a = String.join(",", nocontinsIds);
                    throw new InaException(carrierCode + ":该站位需等待另一站:" + a + "出站后才可放行");
                }
            }
            if (fromStationIds.contains(current.getId())) {
                fromStationIds.remove(current.getId());
            }
            if (CollUtil.isEmpty(fromStationIds)) {
                RedisUtils.deleteObject(fullstaionKey);
            } else {
                RedisUtils.setCacheObject(fullstaionKey, fromStationIds, Duration.ofSeconds(35));
            }
            //下一站tostationid是从current.getId()去往
            RedisUtils.setCacheObject(tostaionKey, current.getId(), Duration.ofSeconds(42));
        }
        if (filterList.size() > 1) {
            // 判断所有站位的衣架数量是否相等
            Set<Integer> set = filterList.stream().map(Station::getCurrentVolume).collect(Collectors.toSet());
            if (set.size() == 1) {
                // 如果站位内的衣架数量相等, 则取更新时间最早的那个
                log.info("衣架号: {}, 站位内衣架数量相等", carrierCode);
                return Collections.min(filterList, Comparator.comparing(Station::getUpdateTime));
            }
            return Collections.min(filterList, Comparator.comparingInt(Station::getCurrentVolume));
        }
        return filterList.iterator().next();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void carrierDo(InaCarrierParam param) {
        Station station = this.getStationByCode(param.getStation_code());
        // 如果是上裁站位
        if (Objects.equals(station.getStationTypeCode(), StationType.SHANG_CAI.getCode())) {
            // 判断当前衣架是否已锁定(已绑过裁片未出站,只要出站就会更新成未锁定)
            Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
            if (Optional.ofNullable(carrier).isPresent() && carrier.getLockStatus()) {
                return;
            }
            // 上裁站可能没有in信号, do点 没有轨道号 所以手动放入一个轨道号
            param.setInfeed_code(station.getStationCode() + "01");
            // 走一遍 in 操作
            this.carrierIn(param);
            // 衣架要体现在平板上
            cutPiecePutOnService.noticeAllowBindCarrier(param.getCarrier_code(), station.getId());
        }

        //如果是 组检 站位 or 返修站位, 则 通知平板
        if (Objects.equals(station.getStationTypeCode(), StationType.QC.getCode())
                || Objects.equals(station.getStationTypeCode(), StationType.WEI_XIU.getCode())
                || Objects.equals(station.getStationTypeCode(), StationType.PEI_DUI.getCode())) {
            // 通知前端平板返回检修衣架信息
            overhaulService.noticeAllowOverhaul(param.getCarrier_code(), station.getId());
        }

        // 如果是返修站位, 判断当前衣架有没有返修的信息, 如果没有返修信息, 则手动补一个返修的信息
        if (Objects.equals(station.getStationTypeCode(), StationType.WEI_XIU.getCode())) {
            handleFanXiu(param);
        }

        //终检站更新当前站位滚轮衣架号
        if (Objects.equals(station.getStationTypeCode(), StationType.PEI_DUI.getCode())) {
            HangerStationModifyDto stationdto = new HangerStationModifyDto();
            stationdto.setId(station.getId());
            stationdto.setIrocnCarrierCode(param.getCarrier_code());
            stationdto.setUpdateTime(LocalDateTime.now());
            stationBiz.update(stationdto);
        }

        /**
         * 手拿衣架从一个站到另一个站，从主轨直接拿到站位(TODO 暂不考虑真实缺失in信号)
         */
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
        if (Objects.isNull(carrier)) {
            log.error("当前衣架号不存在-carrierDo, 衣架号:{}", param.getCarrier_code());
            throw new InaException("衣架号不存在");
        }
        String id = station.getId(); //当前站
        if (!id.equals(carrier.getCurrentStationId())) {
            List<StationOrbit> stationOrbitList = stationOrbitBiz.queryList
                    (StationOrbitQueryDto.builder().eqStationId(id).build());
            StationOrbit stationorbit = stationOrbitList.get(0);
            //修改当前站位为当前站
            HangerCarrierModifyDto carrierdto = new HangerCarrierModifyDto();
            carrierdto.setId(carrier.getId());
            carrierdto.setCurrentLineId(station.getLineId());
            carrierdto.setCurrentStationId(id);
            carrierdto.setUpdateTime(LocalDateTime.now());
            carrierdto.setStationOrbitId(stationorbit.getId());
            carrierdto.setInOrbitCode(stationorbit.getInOrbitCode());
            carrierBiz.update(carrierdto);
        } else {
            HangerCarrierModifyDto carrierdto = new HangerCarrierModifyDto();
            carrierdto.setId(carrier.getId());
            carrierdto.setUpdateTime(LocalDateTime.now());
            carrierBiz.update(carrierdto);
        }
    }

    private void handleFanXiu(InaCarrierParam param) {
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
        if (Objects.isNull(carrier)) {
            log.error("返修中的衣架号不存在-carrierDo, 衣架号:{}", param.getCarrier_code());
            throw new InaException("衣架号不存在");
        }
        String finalRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_FINAL_CHECK + param.getCarrier_code();
        String middleRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_MIDDLE_CHECK + param.getCarrier_code();
        String groupRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_GROUP_CHECK + param.getCarrier_code();
        String kpStationRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION + param.getCarrier_code();
        // 如果 不是总检打到返修站位的 and 不是组检打到返修站位的 and 不是KP打战打到返修站的 and 不是组检打到返修站的(老的处理方式)
        if (!RedisUtils.isExistsObject(finalRedis) && !RedisUtils.isExistsObject(groupRedis) && !RedisUtils.isExistsObject(kpStationRedis)
                && !RedisUtils.isExistsObject(middleRedis)) {
            // 处理手动拿到返修站位的衣架
            this.handleErrorCarrier(carrier);
        }
        // 判断是否返修中的返修
        this.repairInRepair(carrier);
    }

    private void repairInRepair(Carrier carrier) {
        Map<String, Object> map = null;
        String kpQualityStationBackRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_BACK + carrier.getCode();
        if (RedisUtils.isExistsObject(kpQualityStationBackRedis)) {
            log.info("返修中返修的衣架号:{}", carrier.getCode());
            map = RedisUtils.getCacheObject(kpQualityStationBackRedis);
        } else {
            map = this.queryBackRepairIn(carrier, null);
        }
    }

    private void handleErrorCarrier(Carrier carrier) {
        // 查询这些工序是哪个站位做的
        DoneLogQueryDto doneLogQueryDto = DoneLogQueryDto.builder().eqCarrierId(carrier.getId()).eqCarrierCode(carrier.getCode())
                .eqArticleNo(carrier.getArticleNo()).singleFlowId(carrier.getSingleFlowId())
                .build();
        doneLogQueryDto.setSortColumn("-sortNum");
        DoneLog doneLog = doneLogBiz.queryByModel(doneLogQueryDto);
        if (Objects.isNull(doneLog)) {
            log.error("当前衣架到了返修站位还没有做过工序: DoneLogQueryDto:{}", doneLogQueryDto);
            throw new InaException("当前衣架还没有做过工序");
        }
        // 把当前衣架的下一站当作这个衣架返修完成后要去的站位
        String nextStationId = doneLog.getNextStationId();
        if (CommonStringUtils.isEmpty(nextStationId)) {
            log.info("如果当前衣架的下一站是空, 则把当前衣架的最后一个做工站位当作这个衣架返修完成后要去的站位, 衣架号:{}", carrier.getCode());
            // 如果当前衣架的下一站是空, 则把当前衣架的最后一个做工站位当作这个衣架返修完成后要去的站位
            nextStationId = doneLog.getCurrentStationId();
        }
        log.info("处理手动拿到返修站位的衣架: 衣架号:{}, 下一个站位id:{}", carrier.getCode(), nextStationId);
        // 使用 先进后出的队列 记录当前衣架将要去哪些站位
        Deque<Station> a = new ArrayDeque<>();
        Station s = stationBiz.queryById(nextStationId);
        if (Objects.nonNull(s) && !Objects.equals(s.getStationTypeCode(), StationType.QIAO_JIE.getCode())) {
            a.push(s);
            // 把需要返修的站位 放到redis中
            String kpStationRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION + carrier.getCode();
            RedisUtils.setCacheObject(kpStationRedis, a, Duration.ofDays(20));
        }
    }

    @Override
    public void delRedisInfoByCarrierCode(String carrierCode) {
        // 清除上一个流程的衣架目的站
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrierCode);
        // 清除 衣架 上一个裁片的人机排位信息
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_RANK + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_SPECIFIED + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_OVERHAUL + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_FINAL_CHECK + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_GROUP_CHECK + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_MIDDLE_CHECK + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_OVERHAUL_FLAW + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_CHANGE_DESTINATION_FLAG + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_BACK + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_OPERATION + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_LOG_ID + carrierCode);
    }

    @Override
    public Map<String, Object> stationEmployeeSingle(InaCarrierParam param) {
        Station station = stationBiz.queryByModel(HangerStationQueryDto.builder().eqStationCode(param.getStation_code()).build());
        if (Objects.isNull(station)) {
            throw new InaException("站位编码不存在: " + param.getStation_code());
        }
        if (CommonStringUtils.isEmpty(station.getCurrentUserId())) {
            log.info("该站位无人登录, userId为空: stationCode:{}", param.getStation_code());
            throw new InaException("userid为空, 该站位无人登录: stationCode:" + param.getStation_code());
        }
        String token = RedisUtils.getCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.USER_INA_TOKEN +
                station.getCurrentUserId() + ":" + station.getStationCode());
        if (CommonStringUtils.isEmpty(token)) {
            log.info("该站位无人登录, token为空: stationCode:{}", param.getStation_code());
            throw new InaException("token为空, 该站位无人登录: stationCode:" + param.getStation_code());
        }
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.USER_INFO + station.getCurrentUserId();
        AccountUserViewDto user = RedisUtils.getCacheObject(redisKey);
        if (Objects.isNull(user)) {
            log.error("Redis里不存在的登录用户, redisKey: {}", redisKey);
            throw new InaException("Redis里不存在的登录用户");
        }
        Map<String, Object> map = new HashMap<>();
        map.put("token", token);
        map.put("user_name", user.getWorkNo());
        map.put("employee_name", user.getName());
        map.put("employee_code", user.getPresentNum());
        Line line = lineBiz.queryById(station.getLineId());
        map.put("line_code", line.getLineCode());
        map.put("station_code", station.getStationCode());
        map.put("attendance_code", user.getPresentNum());

        // 产量取当日产量表
        int quantity = yieldDayService.sumYieldDayByUserId(user.getId());

        map.put("quantity", (long) quantity);
        // TODO: 12/7/2023 当日实时效率
        double efficiency = 0.8;
        map.put("efficiency", efficiency);
        map.put("operations", "");
        String operationsRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STATION_TODO_PROCESS + param.getStation_code();
        if (RedisUtils.isExistsObject(operationsRedis)) {
            List<String> operationsList = RedisUtils.getCacheObject(operationsRedis);
            if (CollUtil.isNotEmpty(operationsList)) {
                map.put("operations", String.join(",", operationsList));
            }
        }
        return map;
    }

    @Override
    public List<Receive> kpQualityOperation(InaCarrierParam param) {
        if (CollUtil.isEmpty(param.getQualities())) {
            throw new InaException("质检信息 不能为空");
        }
        Station station = stationBiz.queryByModel(HangerStationQueryDto.builder().eqStationCode(param.getStation_code()).build());
        if (Objects.isNull(station)) {
            throw new InaException("站位编码不存在");
        }
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
        if (Objects.isNull(carrier)) {
            throw new InaException("衣架编码不存在-kpQualityOperation:" + param.getCarrier_code());
        }
        // 查询哪些工序需要返工
        List<Integer> processSortNumList = param.getQualities().stream().map(Quality::getOperation_index).toList();

        // 查询这些工序是哪个站位做的
        DoneLogQueryDto doneLogQueryDto = DoneLogQueryDto.builder().eqCarrierId(carrier.getId())
                .eqArticleNo(carrier.getArticleNo()).singleFlowId(carrier.getSingleFlowId())
                .sortNumList(processSortNumList)
                .build();
        doneLogQueryDto.setSortColumn("+sortNum");
        List<DoneLog> doneLogList = doneLogBiz.queryList(doneLogQueryDto);
        if (CollUtil.isEmpty(doneLogList)) {
            log.error("衣架号: {}, 所选的工序 都未 记工: {}", carrier.getCode(), doneLogQueryDto);
            throw new InaException("所选的工序 都未 记工");
        }
        List<Receive> receiveList = new ArrayList<>();
        // 让衣架 依次 走这些返修 站位
        Set<String> set = new LinkedHashSet<>();
        doneLogList.forEach(i -> {
            if (CommonStringUtils.isNotEmpty(i.getCurrentStationId())) {
                set.add(i.getCurrentStationId());
                receiveList.add(this.buildReceive(i));
            }
        });
        if (CollUtil.isEmpty(set)) {
            log.error("数据异常,所选的工序序号都没有记录站位id: doneLogList:{}, param:{}", doneLogList, param);
            throw new InaException("数据异常,所选的工序序号都没有记录站位");
        }
        // 使用 先进后出的队列 记录当前衣架将要去哪些站位
        Deque<Station> a = new ArrayDeque<>();
        a.push(station);
        set.forEach(i -> {
            Station s = stationBiz.queryById(i);
            if (Objects.equals(s.getStationTypeCode(), StationType.SHANG_CAI.getCode()) || Objects.equals(s.getStationTypeCode(), StationType.QIAO_JIE.getCode())) {
                log.error("上裁站或桥接站不能作为KP工序返修站位: 衣架号:{}, stationCode:{}", carrier.getCode(), station.getStationCode());
                throw new InaException("上裁站位不能作为返修站位");
            }
            a.push(s);
        });
        // 把需要返修的站位 放到redis中
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_OPERATION + carrier.getCode();
        RedisUtils.setCacheObject(redisKey, a, Duration.ofDays(20));

        // 如果是返修的就不能更改目的站
        String changeDestinationFlagRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_CHANGE_DESTINATION_FLAG + carrier.getCode();
        RedisUtils.deleteObject(changeDestinationFlagRedis);
        return receiveList;
    }

    private Receive buildReceive(DoneLog i) {
        Receive e = new Receive();
        e.setOperation_index(i.getSortNum());
        e.setOperation_name(i.getProcessLibName());
        e.setOperation_code(i.getProcessLibCode());
        e.setReceive_name(i.getUserName());
        e.setReceive_code(i.getWorkNo());
        e.setReceive_code(i.getPresentNum());
        e.setReceive_station_code(i.getCurrentStationCode());
        return e;
    }

    @Override
    public Boolean delRedisKey(String key) {
        if (RedisUtils.isExistsObject(key)) {
            return RedisUtils.deleteObject(key);
        }
        throw new ServiceException("不存在的key");
    }

    @Override
    public void kpQualityStation(InaCarrierParam param) {
        Station station = stationBiz.queryByModel(HangerStationQueryDto.builder().eqStationCode(param.getStation_code()).build());
        if (Objects.isNull(station)) {
            throw new InaException("站位编码不存在-kpQualityStation:" + param.getStation_code());
        }
        Station receive = stationBiz.queryByModel(HangerStationQueryDto.builder().eqStationCode(param.getReceive_station_code()).build());
        if (Objects.isNull(receive)) {
            throw new InaException("接收站位编号不存在-kpQualityStation:" + param.getReceive_station_code());
        }
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
        if (Objects.isNull(carrier)) {
            throw new InaException("衣架编码不存在-kpQualityStation:" + param.getCarrier_code());
        }
        if (Objects.equals(receive.getStationTypeCode(), StationType.SHANG_CAI.getCode()) || Objects.equals(receive.getStationTypeCode(), StationType.QIAO_JIE.getCode())) {
            log.error("上裁站或桥接站不能作为KP站位返修: 衣架号:{}, stationCode:{}", carrier.getCode(), station.getStationCode());
            throw new InaException("上裁站或桥接站不能作为返修站位");
        }

        // 处理 返修中的衣架 又要进行返修
        this.queryBackRepairIn(carrier, station);
        // 使用 先进后出的队列 记录当前衣架将要去哪些站位
        Deque<Station> a = new ArrayDeque<>();
        a.push(station);
        a.push(receive);
        // 把需要返修的站位 放到redis中
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION + carrier.getCode();
        RedisUtils.setCacheObject(redisKey, a, Duration.ofDays(20));
        // 如果是返修的就不能更改目的站
        String changeDestinationFlagRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_CHANGE_DESTINATION_FLAG + carrier.getCode();
        RedisUtils.deleteObject(changeDestinationFlagRedis);
    }

    /**
     * 查询是否返修中的返修衣架
     */
    private Map<String, Object> queryBackRepairIn(Carrier carrier, Station station) {
        Deque<Station> a = null;
        String redisKey = null;
        if (RedisUtils.isExistsObject(redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION + carrier.getCode())) {
            log.info("当前衣架存在KP打战的返修信息, 衣架号:{}", carrier.getCode());
            a = RedisUtils.getCacheObject(redisKey);
        } else if (RedisUtils.isExistsObject(redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_MIDDLE_CHECK + carrier.getCode())) {
            log.info("当前衣架存在中检的返修信息, 衣架号:{}", carrier.getCode());
            a = RedisUtils.getCacheObject(redisKey);
        } else if (RedisUtils.isExistsObject(redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_GROUP_CHECK + carrier.getCode())) {
            log.info("当前衣架存在组检的返修信息, 衣架号:{}", carrier.getCode());
            a = RedisUtils.getCacheObject(redisKey);
        } else if (RedisUtils.isExistsObject(redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_FINAL_CHECK + carrier.getCode())) {
            log.info("当前衣架存在总检的返修信息, 衣架号:{}", carrier.getCode());
            a = RedisUtils.getCacheObject(redisKey);
        } else if (RedisUtils.isExistsObject(redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_OPERATION + carrier.getCode())) {
            log.info("当前衣架存在KP工序返修信息, 衣架号:{}", carrier.getCode());
            a = RedisUtils.getCacheObject(redisKey);
        } else {
            return null;
        }
        if (CollUtil.isEmpty(a)) {
            log.info("当前衣架不存在返修信息, 衣架号:{}", carrier.getCode());
            return null;
        }
        log.info("当前返修中的返修衣架, 衣架号:{}, 返修站位信息:{}", carrier.getCode(), a);
        // 如果使用KP打战 进行返修的时候, 查询当前衣架是否有已经有在返修中的数据
        OverhaulQueryDto queryDto = OverhaulQueryDto.builder().eqCarrierCode(carrier.getCode()).eqSingleFlowId(carrier.getSingleFlowId())
                .overhaulTypeList(List.of(OverhaulType.GROP.getCode(), OverhaulType.REPAIR.getCode(), OverhaulType.FINAL.getCode()))
                .finishStatus(OverhaulFinishStatus.NOT.getCode()).lineType(LineType.IN_LINE.getCode())
                .overhaulStatus(Boolean.FALSE).build();
        Overhaul overhaul = overhaulBiz.queryByModel(queryDto);
        if (Objects.isNull(overhaul)) {
            return null;
        }
        log.info("当前衣架已经在返修中, 衣架号:{}, 返修信息:{}", carrier.getCode(), overhaul);
        // 查询正在返修中的工序
        OverhaulFlawQueryDto flawQueryDto = OverhaulFlawQueryDto.builder().eqOverhaulId(overhaul.getId())
                .finishStatus(Boolean.FALSE).build();
        if (Objects.nonNull(station)) {
            flawQueryDto.setEqStationId(station.getId());
        }
        flawQueryDto.setSortColumn("+sortNum");
        OverhaulFlaw flaw = overhaulFlawBiz.queryByModel(flawQueryDto);
        if (Objects.isNull(flaw)) {
            return null;
        }
        if (Objects.isNull(station)) {
            station = a.getLast();
        }
        // 把还未返修成功的第一个工序放到redis中
        Map<String, Object> map = new HashMap<>();
        map.put("sortNum", flaw.getSortNum());
        map.put("processLibName", flaw.getProcessLibName());
        // 返修来源的站位
        map.put("stationCode", station.getStationCode());
        // 未返修完成的质检id
        map.put("overhaulId", overhaul.getId());
        // 返修完成的最终站位
        map.put("firstStationId", a.getLast().getId());
        log.info("当前衣架已经在返修中, 衣架号:{}, 返修工序信息:{}", carrier.getCode(), map);
        String kpQualityStationBackRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_BACK + carrier.getCode();
        RedisUtils.setCacheObject(kpQualityStationBackRedis, map, Duration.ofDays(20));

        String stationOverhaulRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_OVERHAUL + carrier.getCode();
        String stationOverhaulFlawRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_OVERHAUL_FLAW + carrier.getCode();
        // 把之前需要返修的数据删除
        RedisUtils.deleteObject(stationOverhaulRedis);
        RedisUtils.deleteObject(stationOverhaulFlawRedis);
        // 把之前的返修redis信息删掉, 都用KP打战的redis
        RedisUtils.deleteObject(redisKey);
        return map;
    }

    @Override
    public Boolean addKey(String key, String type, Object value) throws ClassNotFoundException {
        if (Objects.equals(type, "station")) {
            List<String> list = JsonUtils.parseObject(JsonUtils.toJsonString(value), List.class);
            if (CollUtil.isNotEmpty(list)) {
                Deque<Station> a = new ArrayDeque<>();
                list.forEach(i -> {
                    Station receive = stationBiz.queryByModel(HangerStationQueryDto.builder().eqStationCode(i).build());
                    a.add(receive);
                });
                RedisUtils.setCacheObject(key, a, Duration.ofDays(20));
            }
        } else {
            Class<?> clazz = Class.forName(type);
            log.info("写入redis的数据: {}", JsonUtils.parseObject(JsonUtils.toJsonString(value), clazz));
            RedisUtils.setCacheObject(key, JsonUtils.parseObject(JsonUtils.toJsonString(value), clazz), Duration.ofDays(20));
        }

        return true;
    }

    /**
     * 计算 返修的衣架
     *
     * @param carrier
     * @return
     */
    private Map<String, Object> calculateRepairCarrier(Carrier carrier, Station current, String redisKey, String type) {
        // 该衣架 是否是 返修的衣架
        if (!RedisUtils.isExistsObject(redisKey)) {
            return null;
        }
        // 如果是 返修 站位
        if (Objects.equals(current.getStationTypeCode(), StationType.WEI_XIU.getCode())) {
            // 如果有线外的工序要修, 返修站出站的时候,则直接改为完成
            overhaulService.doneOutLineProcess(carrier.getCode());
        }
        log.info("需要返修的衣架: {}, type: {} redisKey: {}", carrier.getCode(), type, redisKey);
        Deque<Station> a = RedisUtils.getCacheObject(redisKey);
        // 取出栈顶的站位
        Station destination = a.pop();
        Map<String, Object> map = this.qcBuildReturnInfo(carrier, destination, current, Boolean.TRUE);
        String stationOverhaulRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_OVERHAUL + carrier.getCode();
        if (CollUtil.isNotEmpty(a)) {
            String stationOverhaulFlawRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_OVERHAUL_FLAW + carrier.getCode();
            if (RedisUtils.isExistsObject(stationOverhaulRedis) && RedisUtils.isExistsObject(stationOverhaulFlawRedis)) {
                Map<String, List<String>> overhaulFlawMap = RedisUtils.getCacheObject(stationOverhaulFlawRedis);
                String overhaulId = RedisUtils.getCacheObject(stationOverhaulRedis);
                // 出站时, 更新当前站位的 工序为已完成
                overhaulService.doneProcessId(overhaulId, overhaulFlawMap.get(current.getStationCode()));
            }
            RedisUtils.setCacheObject(redisKey, a, Duration.ofDays(20));
        } else {
            if (RedisUtils.isExistsObject(stationOverhaulRedis)) {
                String overhaulId = RedisUtils.getCacheObject(stationOverhaulRedis);
                // 返修站完成后, 更新工序为已完成
                overhaulService.doneBackRepair(overhaulId);
                RedisUtils.deleteObject(stationOverhaulRedis);
            }
            RedisUtils.deleteObject(redisKey);
        }
        String destinationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrier.getCode();
        RedisUtils.setCacheObject(destinationRedisKey, destination, Duration.ofDays(20));
        return map;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deviceAttribute(DeviceAttributeParam param) {
        log.info("INA硬满更新传入值:" + param.getDdi_code() + ":" + param.getAttribute());
        String ddicode = param.getDdi_code();
        if (CommonStringUtils.isEmpty(ddicode)) {
            throw new ServiceException("INA硬满更新传入编号为空!");
        }

        // 属性值"True"  ||  "False"
        String attribute = param.getAttribute();
        if (CommonStringUtils.isEmpty(attribute)) {
            throw new ServiceException("INA硬满更新传入属性值为空!");
        }
        if (!"True".equals(attribute) && !"False".equals(attribute)) {
            throw new ServiceException("INA硬满更新传入属性值不规范!");
        }

        // 可能是站，也可能是进轨
        StationOrbit orbit = stationOrbitBiz.queryByModel(StationOrbitQueryDto.builder().eqInOrbitCode(ddicode).build());
        if (Optional.ofNullable(orbit).isPresent()) {
            // 硬满:属性值是个“True”;不满:是“False”。
            String fullStatus = "0";
            if ("True".equals(attribute)) {
                fullStatus = "1";
            }

            if (!fullStatus.equals(orbit.getOrbitHardLoadStatus())) {
                stationOrbitBiz.stationOrbitUpHandLoadstatus(orbit.getId(), fullStatus);
            }
        }
    }

    /**
     * 停用站位更改目的站
     *
     * @param disableStationChangeList 禁用的站位ID
     * @return 处理结果
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    @Async("asyncTaskExecutor")
    public void changeDestinStation(List<DisableStationChangeParam> disableStationChangeList) {
        log.info("需要更改下一站停用站位集合为：" + disableStationChangeList.toString());
        String updateTime = this.getUpdateTime();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime parsedDate = LocalDateTime.parse(updateTime, formatter);

        for (DisableStationChangeParam disableStation : disableStationChangeList) {
            String stationid = disableStation.getStationid();
            List<String> stoprnsortnumList = disableStation.getOprnsortnumlist();
            Station prevstation = stationBiz.queryById(stationid);
            List<StationOrbit> prevstationOrbitList = stationOrbitBiz.queryList(StationOrbitQueryDto.builder().eqStationId(stationid).build());
            //查询下一站为停用站的衣架列表
            List<Carrier> allcarrierList = carrierBiz.queryList(HangerCarrierQueryDto.builder().eqNextStationId(stationid).build());
            if (CollUtil.isNotEmpty(allcarrierList)) {
                Map<String, List<Carrier>> nextoprnsortnumMap = new HashMap<>();
                if (CollUtil.isNotEmpty(stoprnsortnumList)) {
                    for (Carrier carrier : allcarrierList) {
                        LocalDateTime updatetime = carrier.getUpdateTime();
                        if (parsedDate.isAfter(updatetime)) {
                            continue;
                        }
                        if (stoprnsortnumList.contains(carrier.getNextProcessCode())) {
                            if (nextoprnsortnumMap.containsKey(carrier.getNextProcessCode())) {
                                nextoprnsortnumMap.get(carrier.getNextProcessCode()).add(carrier);
                            } else {
                                List<Carrier> newcarrierList = new ArrayList<>();
                                newcarrierList.add(carrier);
                                nextoprnsortnumMap.put(carrier.getNextProcessCode(), newcarrierList);
                            }
                        }
                    }
                } else {
                    for (Carrier carrier : allcarrierList) {
                        LocalDateTime updatetime = carrier.getUpdateTime();
                        if (parsedDate.isAfter(updatetime)) {
                            continue;
                        }
                        if (Objects.isNull(carrier.getNextProcessCode())) {
                            continue;
                        }
                        if (nextoprnsortnumMap.containsKey(carrier.getNextProcessCode())) {
                            nextoprnsortnumMap.get(carrier.getNextProcessCode()).add(carrier);
                        } else {
                            List<Carrier> newcarrierList = new ArrayList<>();
                            newcarrierList.add(carrier);
                            nextoprnsortnumMap.put(carrier.getNextProcessCode(), newcarrierList);
                        }
                    }
                }
                log.info(prevstation.getStationCode() + "计算出的工序对应衣架集合：" + nextoprnsortnumMap.toString());
                for (String nextOprnSortnum : nextoprnsortnumMap.keySet()) {
                    List<Carrier> carrierList = nextoprnsortnumMap.get(nextOprnSortnum);
                    Carrier carrier = carrierList.get(0);
                    log.info(prevstation.getStationCode() + "," + nextOprnSortnum + "计算出的第一个衣架：" + carrier.getCode() + ",下一工序：" + carrier.getNextProcessCode());
                    //查询该站位对应同工序站

                    String rankId = this.getRankId(carrier);
                    List<Station> nextStationList = this.getStationListByNextProcessCode(carrier.getNextProcessCode(), rankId, carrier.getArticleNo());
                    if (CollUtil.isNotEmpty(nextStationList)) {
                        log.info(prevstation.getStationCode() + "," + carrier.getCode() + "," + carrier.getNextProcessCode() + "计算出的同工序站集合为：" + nextStationList.toString());
                        //筛选出所有轨道
                        List<StationOrbit> allstationOrbitList = new ArrayList<>();
                        Map<String, StationOrbit> stationOrbitMap = new HashMap<>(); //进轨id对应进轨
                        Map<String, Station> stationMap = new HashMap<>(); //进轨id对应工位
                        boolean continsother = false;
                        for (Station nextstation : nextStationList) {
                            if ("0".equals(nextstation.getStationStatus())) {
                                continue;
                            }
                            if (!stationid.equals(nextstation.getId())) {
                                continsother = true;
                                List<StationOrbit> stationOrbitList = stationOrbitBiz.queryList(StationOrbitQueryDto.builder().eqStationId(nextstation.getId()).build());
                                for (StationOrbit stationorbit : stationOrbitList) {
                                    allstationOrbitList.add(stationorbit);
                                    stationOrbitMap.put(stationorbit.getId(), stationorbit);
                                    stationMap.put(stationorbit.getId(), nextstation);
                                }
                            }
                        }
                        if (continsother && allstationOrbitList.size() > 0) {
                            /** TODO 效率比例分配01
                             //从小到大排序
                             Collections.sort(allstationOrbitList, new Comparator<StationOrbit>() {
                             public int compare(StationOrbit o1, StationOrbit o2) {
                             return o1.getCurrentVolume()-o2.getCurrentVolume();
                             }
                             });
                             //按照比例分配站位
                             int curriernum=carrierList.size();
                             int allcurrvolme=0;
                             for (StationOrbit stationOrbit:allstationOrbitList) {
                             int currentvolume=stationOrbit.getCurrentVolume();
                             allcurrvolme=allcurrvolme+currentvolume;
                             }
                             allcurrvolme=allcurrvolme+curriernum;
                             int avergvolme=allcurrvolme/allstationOrbitList.size();

                             int temp=0;
                             for (StationOrbit stationOrbit:allstationOrbitList) {
                             int currentvolume=stationOrbit.getCurrentVolume();
                             int subvolume=avergvolme-currentvolume;
                             if (subvolume>0) {
                             if (subvolume>=curriernum) {
                             //进完衣架
                             List<Carrier> subList=carrierList.subList(temp, temp+curriernum);
                             temp=temp+curriernum;
                             break;
                             } else {
                             List<Carrier> subList=carrierList.subList(temp, temp+subvolume);
                             curriernum=curriernum-subvolume;
                             temp=temp+subvolume;
                             }
                             } else {
                             List<Carrier> subList=carrierList.subList(temp, temp+curriernum);
                             temp=temp+curriernum;
                             break;
                             }
                             }
                             if (temp<=carrierList.size()) {
                             List<Carrier> subList=carrierList.subList(temp, carrierList.size());
                             }**/

                            /**
                             * 按进满规则
                             */
                            //每个站分配衣架
                            Map<String, List<Carrier>> allocationMap = new HashMap<>();
                            //从小到大排序
                            Collections.sort(allstationOrbitList, new Comparator<StationOrbit>() {
                                public int compare(StationOrbit o1, StationOrbit o2) {
                                    return o1.getCurrentVolume() - o2.getCurrentVolume();
                                }
                            });
                            int curriernum = carrierList.size();
                            int temp = 0;
                            for (StationOrbit stationOrbit : allstationOrbitList) {
                                int currentvolume = stationOrbit.getCurrentVolume();
                                int maxvolume = stationOrbit.getMaxVolume();
                                int subvolume = maxvolume - currentvolume;
                                if (subvolume > 0) {
                                    if (curriernum > subvolume) {
                                        List<Carrier> subList = carrierList.subList(temp, temp + subvolume);
                                        curriernum = curriernum - subvolume;
                                        temp = temp + subvolume;
                                        allocationMap.put(stationOrbit.getId(), subList);
                                    } else {
                                        List<Carrier> subList = carrierList.subList(temp, temp + curriernum);
                                        temp = temp + curriernum;
                                        allocationMap.put(stationOrbit.getId(), subList);
                                        break;
                                    }
                                }
                            }
                            //剩余全分配给第一个站
                            if (temp < carrierList.size()) {
                                List<Carrier> subList = carrierList.subList(temp, carrierList.size());
                                StationOrbit stationorbit = allstationOrbitList.get(0);
                                if (allocationMap.containsKey(stationorbit.getId())) {
                                    allocationMap.get(stationorbit.getId()).addAll(subList);
                                } else {
                                    allocationMap.put(stationorbit.getId(), subList);
                                }
                            }
                            log.info(prevstation.getStationCode() + "计算出来的分配值：" + allocationMap.toString());
                            //筛选出最小进轨
                            //StationOrbit stationorbit=Collections.min(allstationOrbitList, Comparator.comparingInt(StationOrbit::getCurrentVolume));
                            try {
                                for (String orbitid : allocationMap.keySet()) {
                                    StationOrbit stationorbit = stationOrbitMap.get(orbitid);
                                    Station noticstation = stationMap.get(orbitid);
                                    //通知ina更改目的站
                                    //Station noticstation=stationBiz.queryById(stationorbit.getStationId());
                                    Line noticline = lineBiz.queryById(noticstation.getLineId());
                                    /**
                                     * 所有衣架更改目的站
                                     */
                                    for (Carrier cgcarrier : allocationMap.get(orbitid)) {
                                        inaApi.carrierChangeDestination(noticline.getLineCode(), stationorbit.getStationCode(), cgcarrier.getCode(), stationorbit.getInOrbitCode());
                                        //更新衣架下一站
                                        carrierService.removeCarrierOrbit(cgcarrier, noticstation.getId(), stationorbit.getInOrbitCode());
                                        String destinationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + cgcarrier.getCode();
                                        RedisUtils.setCacheObject(destinationRedisKey, noticstation, Duration.ofDays(14));
                                    }
                                }
                            } catch (Exception e) {
                                throw new InaException("调用衣拿更改目的站接口失败：" + e.getMessage());
                            }

                            //更改上一站及下一站总计衣架数
                            //更新站位
                            //this.updateStationVolumeAtOut(prevstation,noticstation,updateTime);
                            this.updateStationVolume(prevstation, updateTime);
                            //查询在途在轨数
                            for (StationOrbit nextstationorbit : prevstationOrbitList) {
                                String nextorbitcode = nextstationorbit.getInOrbitCode();
                                int orbitontrckvlom = stationOrbitBiz.queryOrbitOntrckVolm(nextorbitcode, updateTime);
                                int orbitontransitvlom = stationOrbitBiz.queryOrbitOntransitVolm(nextorbitcode, updateTime);
                                StationOrbitModifyDto dto = new StationOrbitModifyDto();
                                dto.setId(nextstationorbit.getId());
                                dto.setOnTrackVolume(orbitontrckvlom); //在轨
                                dto.setOnTransitVolume(orbitontransitvlom); //在途
                                dto.setCurrentVolume(orbitontrckvlom + orbitontransitvlom); //总计衣架数
                                if (dto.getCurrentVolume() >= nextstationorbit.getMaxVolume()) {
                                    dto.setOrbitStatus("2");
                                    dto.setOrbitStatusName("满站");
                                } else {
                                    dto.setOrbitStatus("1");
                                    dto.setOrbitStatusName("正常");
                                }
                                stationOrbitBiz.update(dto);
                            }
                            for (String orbitid : allocationMap.keySet()) {
                                StationOrbit stationorbit = stationOrbitMap.get(orbitid);
                                Station noticstation = stationMap.get(orbitid);
                                this.updateStationVolume(noticstation, updateTime);
                                //也刷新下一站总计衣架
                                int nextorbitontrckvlom = stationOrbitBiz.queryOrbitOntrckVolm(stationorbit.getInOrbitCode(), updateTime);
                                int nextorbitontransitvlom = stationOrbitBiz.queryOrbitOntransitVolm(stationorbit.getInOrbitCode(), updateTime);
                                StationOrbitModifyDto nextdto = new StationOrbitModifyDto();
                                nextdto.setId(stationorbit.getId());
                                nextdto.setOnTrackVolume(nextorbitontrckvlom);
                                nextdto.setOnTransitVolume(nextorbitontransitvlom);
                                nextdto.setCurrentVolume(nextorbitontrckvlom + nextorbitontransitvlom);
                                if (nextdto.getCurrentVolume() >= stationorbit.getMaxVolume()) {
                                    nextdto.setOrbitStatus("2");
                                    nextdto.setOrbitStatusName("满站");
                                } else {
                                    nextdto.setOrbitStatus("1");
                                    nextdto.setOrbitStatusName("正常");
                                }
                                stationOrbitBiz.update(nextdto);
                            }
                        }
                    }
                }
            }
        }
    }

    /**
     * 查询当前线所有在线用户
     *
     * @param param 参数
     * @return {@link Map }<{@link String }, {@link Object }>
     */
    @Override
    public List<Map<String, Object>> stationEmployee(InaCarrierParam param) {
        // 1.根据产线编码查询产线信息
        Line line = lineBiz.queryByModel(HangerLineQueryDto.builder().eqLineCode(param.getLine_code()).build());

        if (line == null || Optional.ofNullable(line).isEmpty()) {
            throw new InaException("产线编码不存在: " + param.getLine_code());
        }

        // 2.根据产线ID查询所有对应站位信息
        List<Station> stationList = stationBiz.queryList(HangerStationQueryDto.builder().eqLineId(line.getId()).build());

        if (CollUtil.isEmpty(stationList)) {
            throw new InaException("该产线对应的站位不存在: " + param.getLine_code());
        }

        // 3.获取登录站位的用户信息
        List<Map<String, Object>> mapList = new ArrayList<>();
        for (Station station : stationList) {
            // 过滤掉没有登录的站位
            if (CommonStringUtils.isEmpty(station.getCurrentUserId())) {
                continue;
            }

            // 获取用户登录的token
            String token = RedisUtils.getCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.USER_INA_TOKEN +
                    station.getCurrentUserId() + ":" + station.getStationCode());

            if (CommonStringUtils.isEmpty(token)) {
                continue;
            }

            // 获取用户登录信息
            String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.USER_INFO + station.getCurrentUserId();
            AccountUserViewDto user = RedisUtils.getCacheObject(redisKey);

            if (user == null || Optional.ofNullable(user).isEmpty()) {
                continue;
            }

            // 封装返回结构参数
            Map<String, Object> map = new HashMap<>();
            map.put("token", token);
            map.put("user_name", user.getWorkNo());
            map.put("employee_name", user.getName());
            map.put("employee_code", user.getPresentNum());
            map.put("line_code", line.getLineCode());
            map.put("station_code", station.getStationCode());
            map.put("attendance_code", user.getPresentNum());

            // 产量取当日产量表
            map.put("quantity", (long) yieldDayService.sumYieldDayByUserId(user.getId()));
            map.put("efficiency", 0.8);

            map.put("operations", "");
            String operationsRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STATION_TODO_PROCESS + param.getStation_code();
            if (RedisUtils.isExistsObject(operationsRedis)) {
                List<String> operationsList = RedisUtils.getCacheObject(operationsRedis);
                if (CollUtil.isNotEmpty(operationsList)) {
                    map.put("operations", String.join(",", operationsList));
                }
            }

            mapList.add(map);
        }

        return mapList;
    }

    private void updateStationVolume(Station station, String updateTime) {
        int ontrckvolm = stationBiz.queryOntrckVolm(station.getId(), updateTime);
        int ontransitvolm = stationBiz.queryOntransitVolm(station.getId(), updateTime);
        HangerStationModifyDto dto = new HangerStationModifyDto();
        dto.setId(station.getId());
        dto.setOnTrackVolume(ontrckvolm);
        dto.setOnTransitVolume(ontransitvolm);
        dto.setCurrentVolume(ontrckvolm + ontransitvolm);
        if (dto.getCurrentVolume() >= station.getMaxVolume()) {
            dto.setStationStatus("2");
            dto.setStationStatusName("满站");
        } else {
            this.recordShangCaiNextStationFullMark(station.getLineId(), station.getId(), true);
            dto.setStationStatus("1");
            dto.setStationStatusName("正常");
        }
        dto.setUpdateTime(LocalDateTime.now());
        stationBiz.update(dto);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void carrierIronBhookInduction(InaIronBhookParam param) {
        String carriercode = param.getCarrier_code();
        log.info("后道鸟勾衣架载具感应接收数据：" + carriercode + "," + param.getStation_code());
        Line line = this.getLineByCode(param.getLine_code());
        Station station = stationBiz.queryByModel(HangerStationQueryDto.builder().eqStationCode(param.getStation_code()).build());
        if (Objects.isNull(station)) {
            log.error(carriercode + "站位编码不存在:" + param.getStation_code());
            throw new InaException(carriercode + "站位编码不存在:" + param.getStation_code());
        }
        String rollercarriercode = station.getIrocnCarrierCode(); //滚轮衣架编号
        if (CommonStringUtils.isEmpty(rollercarriercode)) {
            log.error(carriercode + "该站位未有滚轮衣架到操作点:" + station.getStationCode());
            throw new InaException(carriercode + "该站位未有滚轮衣架到操作点:" + station.getStationCode());
        }
        Carrier rollercarrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().code(rollercarriercode).build());
        if (Objects.isNull(rollercarrier)) {
            log.error(carriercode + "该滚轮衣架不存在:" + rollercarriercode);
            throw new InaException(carriercode + "该滚轮衣架不存在:" + rollercarriercode);
        }

        StationOrbit orbit = null;
        List<StationOrbit> stationOrbitList = stationOrbitBiz.queryList
                (StationOrbitQueryDto.builder().eqStationId(station.getId()).build());
        if (!Objects.isNull(stationOrbitList) && stationOrbitList.size() > 0) {
            orbit = stationOrbitList.get(0);
        }
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().code(param.getCarrier_code()).build());
        if (Objects.isNull(carrier)) {
            //新增衣架
            String id = this.iconAddCarrier(param.getCarrier_code(), line.getId(), station.getId(), orbit);
            carrier = carrierBiz.queryById(id);
            if (Objects.isNull(carrier)) {
                log.error(carriercode + "衣架编码不存在:" + param.getCarrier_code());
                throw new InaException(carriercode + "衣架编码不存在:" + param.getCarrier_code());
            }
        }

        /**
         * 半控发送衣拿绑定成功通知（TODO 全控无需发送，后续对接工序流）
         */
        String flowid = rollercarrier.getSingleFlowId(); //单件流id
        SingleFlow singlefolw = singleFlowBiz.queryById(flowid);
        if (Objects.isNull(singlefolw)) {
            log.error(carriercode + "单件流id不存在:" + flowid);
            throw new InaException(carriercode + "单件流id不存在:" + flowid);
        }
        String modelid = singlefolw.getModelId(); //款式id
        Rank rank = rankBiz.queryByModel(RankQueryDto.builder().eqLineId(singlefolw.getLineId()).eqArticleNo(singlefolw.getArticleNo()).build());
        if (Objects.isNull(rank)) {
            log.error(carriercode + "款式不存在,单件流信息:{}", singlefolw);
            throw new InaException(carriercode + "款式不存在:" + modelid);
        }
        String stylename = rank.getStyleClassifyName(); //款式名称
        String modelcode = rank.getModelCode(); //款式编号
        String articleno = singlefolw.getArticleNo(); //货号-颜色编码
        String color = singlefolw.getColor(); //颜色
        String measures = singlefolw.getMeasures(); //尺码
        log.info("开始下发ina鸟勾衣架数据：" + carriercode + "," + stylename + "," + modelcode + "," + articleno + "," + color + "," + measures);
        List<TagAttribute> attributeList = new ArrayList<>();
        TagAttribute stytagattribute = new TagAttribute();
        stytagattribute.setAttribute("Style");
        stytagattribute.setAttributeName("款式");
        stytagattribute.setAttributeDetailName(stylename);
        stytagattribute.setAttributeDetailValue(modelcode + "-" + singlefolw.getLineCode());
        attributeList.add(stytagattribute);
        TagAttribute clotagattribute = new TagAttribute();
        clotagattribute.setAttribute("Color");
        clotagattribute.setAttributeName("颜色");
        clotagattribute.setAttributeDetailName(color);
        clotagattribute.setAttributeDetailValue(articleno);
        attributeList.add(clotagattribute);
        TagAttribute sizetagattribute = new TagAttribute();
        sizetagattribute.setAttribute("Size");
        sizetagattribute.setAttributeName("尺码");
        sizetagattribute.setAttributeDetailName(measures);
        sizetagattribute.setAttributeDetailValue(measures);
        attributeList.add(sizetagattribute);

        TagInfo taginfo = new TagInfo();
        taginfo.setTagAttributeList(attributeList);
        taginfo.setExternalId(rollercarriercode);
        taginfo.setBindingQuantity(1);

        List<TagInfo> tagList = new ArrayList<>();
        tagList.add(taginfo);
        inaApi.carrierOnlineDone(carriercode, tagList);
        /**
         * 鸟勾衣架绑定数据
         */
        // 张雨要求注释
/*        HangerCarrierModifyDto dto = new HangerCarrierModifyDto();
        dto.setId(carrier.getId());
        dto.setCurrentLineId(line.getId());
        dto.setCurrentStationId(rollercarriercode);
        dto.setPrevStationId(station.getId());
        dto.setStyle(rollercarrier.getStyle());
        dto.setArticleNo(rollercarrier.getArticleNo());
        dto.setUpdateTime(LocalDateTime.now());
    	dto.setStationOrbitId(color);
    	dto.setInOrbitCode(measures);
        dto.setNextStationId("");
        dto.setNextOrbitCode("");
        carrierBiz.update(dto);*/

    }

    private String iconAddCarrier(String carrierCode, String lineId, String stationId, StationOrbit orbit) {
        HangerCarrierAddDto addDto = new HangerCarrierAddDto();
        addDto.setTenantId(TenantEnum.CHANGTING.getCode());
        addDto.setCode(carrierCode);
        addDto.setCurrentLineId(lineId);
        addDto.setStatus(CarrierStatus.CITY.getCode());
        addDto.setCurrentStationId("");
        addDto.setPrevStationId(stationId);
        addDto.setNextStationId(null);
        addDto.setIsAutoFillSpecial(true);
        addDto.setUpdateTime(LocalDateTime.now());
        //if (!Objects.isNull(orbit)) {
        addDto.setStationOrbitId(carrierCode);
        addDto.setInOrbitCode(carrierCode);
        // }
        String id = carrierBiz.add(addDto);
        if (CommonStringUtils.isEmpty(id)) {
            throw new InaException("后道新增衣架失败:" + carrierCode);
        }
        return id;
    }

    private String getRankId(Carrier r) {
        if (CommonStringUtils.isNotEmpty(r.getRankId())) {
            return r.getRankId();
        }
        /* 兼容切线的老数据, 后续弃用*/
        String carrierCode = r.getCode();
        if (CommonStringUtils.isEmpty(r.getSingleFlowId())) {
            log.error("该衣架号没有绑定单件流; carrierCode: {}", carrierCode);
            throw new InaException("该衣架没有绑定单件流:" + carrierCode);
        }
        //人机排位信息
        String rankRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_RANK + carrierCode;
        Rank rank = RedisUtils.getCacheObject(rankRedisKey);
        if (Objects.isNull(rank)) {
            SingleFlow singleFlow = singleFlowBiz.queryById(r.getSingleFlowId());
            if (Objects.isNull(singleFlow)) {
                throw new ServiceException("衣架对应的单件流信息不存在");
            }
            rank = rankBiz.queryByModel(RankQueryDto.builder().eqLineId(singleFlow.getLineId()).eqArticleNo(singleFlow.getArticleNo()).build());
            if (Objects.isNull(rank)) {
                log.error("单件流没有配置人机排位; SingleFlowId: {}", singleFlow.getId());
                throw new InaException("单件流没有配置人机排位");
            }
            RedisUtils.setCacheObject(rankRedisKey, rank, Duration.ofDays(20));
        }
        return rank.getId();
    }

    private List<Station> getStationListByNextProcessCode(String nextProcessCode, String rankId, String articleNo) {
        RankStationProcessQueryDto queryDto = RankStationProcessQueryDto.builder().eqRankId(rankId).eqArticleNo(articleNo)
                .status(Status.ABLE.getCode()).processCode(nextProcessCode).build();
        //下一个工序所属的站位
        List<RankStationProcess> nextRankStationProcessesList = rankStationProcessBiz.queryList(queryDto);
        if (CollUtil.isEmpty(nextRankStationProcessesList)) {
            log.warn("工序已被删除 or 人机排位数据异常RankStationProcess: queryDto:{}", queryDto);
            throw new InaException("工序已被删除 or 人机排位数据异常RankStationProcess");
        }
        List<String> list = nextRankStationProcessesList.stream().map(RankStationProcess::getRankStationId).toList();
        RankStationQueryDto rankStationQueryDto = RankStationQueryDto.builder().idList(list).status(Status.ABLE.getCode()).build();
        List<RankStation> nextRankStationList = rankStationBiz.queryList(rankStationQueryDto);
        if (CollUtil.isEmpty(nextRankStationList)) {
            log.warn("下一道工序的所有站位都已经停用, 请检查人机排位:rankId{}", rankId);
            throw new InaException("下一道工序的所有站位都已经停用, 请检查人机排位: rankId:" + rankId);
        }
        return stationBiz.queryList(HangerStationQueryDto.builder().idList(nextRankStationList.stream().map(RankStation::getStationId).toList()).build());
    }

}
