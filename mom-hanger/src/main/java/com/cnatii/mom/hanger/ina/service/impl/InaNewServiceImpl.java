package com.cnatii.mom.hanger.ina.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.InaException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.hanger.*;
import com.cnatii.mom.common.hanger.dto.add.DoneLogAddDto;
import com.cnatii.mom.common.hanger.dto.add.HangerCarrierAddDto;
import com.cnatii.mom.common.hanger.dto.modify.AssignGoalModifyDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerCarrierModifyDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerStationModifyDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.hanger.api.InaApi;
import com.cnatii.mom.hanger.async.HangerAsync;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.ina.service.InaNewService;
import com.cnatii.mom.hanger.ina.vo.InaCarrierParam;
import com.cnatii.mom.hanger.properties.InaProperties;
import com.cnatii.mom.hanger.service.CarrierService;
import com.cnatii.mom.hanger.service.CutPiecePutOnService;
import com.cnatii.mom.hanger.service.OverhaulService;
import com.cnatii.mom.hanger.service.YieldDayService;
import com.cnatii.mom.hanger.vo.input.YieldDaySumVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author liyang
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class InaNewServiceImpl implements InaNewService {
    private final InaProperties inaProperties;
    private final HangerAsync hangerAsync;
    private final InaApi inaApi;
    private final CarrierBiz carrierBiz;
    private final StationBiz stationBiz;
    private final LineBiz lineBiz;
    private final RankStationBiz rankStationBiz;
    private final RankStationProcessBiz rankStationProcessBiz;
    private final DoneLogBiz doneLogBiz;
    private final RankBiz rankBiz;
    private final CutPiecePutOnService cutPiecePutOnService;
    private final RankProcessFlowBiz rankProcessFlowBiz;
    private final SingleFlowBiz singleFlowBiz;
    private final OverhaulBiz overhaulBiz;
    private final OverhaulFlawBiz overhaulFlawBiz;
    private final OverhaulService overhaulService;
    private final CarrierService carrierService;
    private final StationOrbitBiz stationOrbitBiz;
    private final AssignGoalBiz assignGoalBiz;
    private final YieldDayService yieldDayService;

    /**
     * 质检站位类型
     */
    private final static List<String> CHECK_STATION_TYPE_LIST = List.of(StationType.QC.getCode(), StationType.WEI_XIU.getCode(),
            StationType.PEI_DUI.getCode(), StationType.MC.getCode());

    /**
     * 产线信息放入缓存里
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

    /**
     * 按代码获取站点
     *
     * @param stationCode 车站代码
     * @return {@link Station }
     */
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

    /**
     * 衣架进站in
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void carrierIn(InaCarrierParam param) {
        Line line = this.getLineByCode(param.getLine_code());
        Station station = this.getStationByCode(param.getStation_code());
        // 如果是 桥接站 站位, 不参与计算, 直接返回下一站
        if (Objects.equals(station.getStationTypeCode(), StationType.QIAO_JIE.getCode())) {
            return;
        }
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
        // 如果进来的是指定打站的衣架, in点标记 进站完成
        String assignGoalStationCode = this.updateAssignGoal(carrier, station);

        // 异步更新衣架数量
        hangerAsync.asyncDealWithCarrierIn(orbit.getId(), station.getId());
        // 异步新增衣架流水记录
        hangerAsync.asyncAddCarrierLog(newCarrier, station.getStationCode(), assignGoalStationCode);

        //人机排位信息
        String rankId = this.getRankId(carrier);
        RankStation rankStation = rankStationBiz.innerJoinQuery(rankId, carrier.getArticleNo(), station.getId());
        if (Objects.isNull(rankStation)) {
            return;
        }

        // 新版改版 新增 connectProcessCode 类型
        // 放入当前衣架在当前站位要做的工序code
        String todoProcessRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STATION_CARRIER_TODO_PROCESS_CODE + station.getStationCode()
                + ":" + carrier.getCode();
        RedisUtils.setCacheObject(todoProcessRedis, rankStation.getConnectProcessCode(), Duration.ofDays(20));
    }

    /**
     * 更新衣架信息
     *
     * @param carrier   衣架
     * @param stationId 站位ID
     * @param orbit     站位轨道
     * @return {@link Carrier }
     */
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
    public void carrierDo(InaCarrierParam param) {

        Line line = this.getLineByCode(param.getLine_code());
        Station station = this.getStationByCode(param.getStation_code());

        // 桥接站位
        if (Objects.equals(station.getStationTypeCode(), StationType.QIAO_JIE.getCode())) {
            return;
        }
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
        // 如果是上裁站位
        if (Objects.equals(station.getStationTypeCode(), StationType.SHANG_CAI.getCode())) {
            // 判断当前衣架是否已锁定(已绑过裁片未出站,只要出站就会更新成未锁定)
            if (Objects.nonNull(carrier) && carrier.getLockStatus()) {
                return;
            }
            // 上裁站可能没有in信号, do点 没有轨道号 所以手动放入一个轨道号
            param.setInfeed_code(station.getStationCode() + "01");
            // 走一遍 in 操作
            this.carrierIn(param);
            // 衣架要体现在平板上
            cutPiecePutOnService.noticeAllowBindCarrier(param.getCarrier_code(), station.getId());
            carrier = Objects.nonNull(carrier) ? carrier : carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(param.getCarrier_code()).build());
            if (Objects.isNull(carrier)) {
                log.warn("上裁站衣架号不存在-carrierDo, 衣架号:{}", param.getCarrier_code());
                throw new InaException("衣架号不存在");
            }

            // 手拿衣架从一个站到另一个站，从主轨直接拿到站位 (暂不考虑真实缺失in信号)
            hangerAsync.asyncUpdateCarrierDo(carrier, station);
            return;
        }

        if (Objects.isNull(carrier)) {
            log.warn("衣架号不存在-carrierDo, 衣架号:{}", param.getCarrier_code());
            throw new InaException("衣架号不存在");
        }

        //如果是 组检站位 返修站位 总检站位, 通知平板
        if (CHECK_STATION_TYPE_LIST.contains(station.getStationTypeCode())) {
            // 通知前端平板返回检修衣架信息
            overhaulService.noticeAllowOverhaul(carrier.getCode(), station.getId());
        }

        // 手拿衣架从一个站到另一个站，从主轨直接拿到站位 (暂不考虑真实缺失in信号)
        hangerAsync.asyncUpdateCarrierDo(carrier, station);

        String finalRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_FINAL_CHECK + param.getCarrier_code();
        String groupRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_GROUP_CHECK + param.getCarrier_code();
        String middleRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_MIDDLE_CHECK + param.getCarrier_code();
        String kpStationRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION + param.getCarrier_code();
        String kpOperationRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_OPERATION + param.getCarrier_code();
        // 如果是返修站位, 判断当前衣架有没有返修的信息, 如果没有返修信息, 则手动补一个返修的信息
        if (Objects.equals(station.getStationTypeCode(), StationType.WEI_XIU.getCode())) {
            // 如果 不是总检打到返修站位的 and 不是组检打到返修站位的 and 不是KP打战打到返修站的
            if (!RedisUtils.isExistsObject(finalRedis) && !RedisUtils.isExistsObject(groupRedis) && !RedisUtils.isExistsObject(kpStationRedis) &&
                    !RedisUtils.isExistsObject(middleRedis)) {
                // 处理手动拿到返修站位的衣架
                this.handleErrorCarrier(carrier);
            }
            // 判断是否返修中的返修
            this.repairInRepair(carrier);
            return;
        }

        //终检站更新当前站位滚轮衣架号
        if (Objects.equals(station.getStationTypeCode(), StationType.PEI_DUI.getCode())) {
            HangerStationModifyDto stationdto = new HangerStationModifyDto();
            stationdto.setId(station.getId());
            stationdto.setIrocnCarrierCode(param.getCarrier_code());
            stationdto.setUpdateTime(LocalDateTime.now());
            stationBiz.update(stationdto);
        }

        // 如果该衣架在返修中 or 指定打战的, 也不需要计算下一道工序
        if (RedisUtils.isExistsObject(finalRedis) || RedisUtils.isExistsObject(groupRedis) || RedisUtils.isExistsObject(middleRedis)
                || RedisUtils.isExistsObject(kpStationRedis) || RedisUtils.isExistsObject(kpOperationRedis)
                || Objects.nonNull(this.getAssignGoal(carrier, station))) {
            return;
        }

        //如果是 质检站位类型
        if (CHECK_STATION_TYPE_LIST.contains(station.getStationTypeCode())) {
            // do点不计算, out点计算下一站
            return;
        }
        // 新版改版 do点计算下一道工序 and 记账
        String nextProcessCode = this.calculateNextProcessAtDo(line, station, carrier);
        //更新衣架下一工序
        if (CommonStringUtils.isNotEmpty(nextProcessCode)) {
            // 放入redis标记, 表明计算下一工序成功
            String nextProcessRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STATION_CARRIER_NEXT_PROCESS_FLAG + station.getStationCode() + ":" + carrier.getCode();
            RedisUtils.setCacheObject(nextProcessRedis, nextProcessCode, Duration.ofDays(20));
            carrierService.updateNextProcessCode(carrier.getId(), nextProcessCode);
        }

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
                log.warn("桥接站位过来的衣架没有下一站: {}", carrier.getCode());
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

        String nextProcessCode = carrier.getNextProcessCode();
        // 新版改版 计算一下道工序放在do点来做, 记账也放到do点做, out只判断出站去哪个站位, 如果do点计算下一道工序失败, 在out点重新计算衣架下一道工序
        String nextProcessRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STATION_CARRIER_NEXT_PROCESS_FLAG + station.getStationCode() + ":" + carrier.getCode();
        // 如果没有下一道工序的标记则重新计算
        if (!RedisUtils.isExistsObject(nextProcessRedis)) {
            // 新版改版 do点计算下一道工序 and 记账
            nextProcessCode = this.calculateNextProcessAtDo(line, station, carrier);
            //更新衣架下一工序
            if (CommonStringUtils.isEmpty(nextProcessCode)) {
                log.warn("衣架号: {}, 站位号: {}, 计算衣架下一道工序失败", carrier.getCode(), station.getStationCode());
                throw new InaException("计算衣架下一站失败 : " + carrier.getCode());
            }
            carrierService.updateNextProcessCode(carrier.getId(), nextProcessCode);
        }

        // 计算下一站逻辑
        List<Station> nextStationList = this.getStationListByNextProcessCode(nextProcessCode, rankId, carrier.getArticleNo(), line, station, carrier);
        //找到最优的站位, 判断该站位是否可用, 该站位是否满站, 站位是否有员工登录
        destination = this.calculateStation(carrier.getCode(), nextStationList, station);
        Map<String, Object> result = this.buildReturnInfo(carrier, destination, station, Boolean.TRUE);

        // 异步更新衣架流水记录
        hangerAsync.asyncUpdateCarrierLogOut(carrier.getCode(), station.getStationCode(), destination);

        // 如果是上裁站的出站, 记录下一个站位是在哪里
        if (Objects.equals(station.getStationTypeCode(), StationType.SHANG_CAI.getCode())) {
            String shangcaiNextStationRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.LINE_SHANGCAI_NEXT_STATION + line.getId();
            RedisUtils.setCacheObject(shangcaiNextStationRedis, destination, Duration.ofDays(1));
        }
        // 判断衣架在主轨上是否可以更改目的站标识
        String changeDestinationFlagRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_CHANGE_DESTINATION_FLAG + carrier.getCode();
        RedisUtils.setCacheObject(changeDestinationFlagRedis, "1", Duration.ofDays(20));

        // 出站后删除计算衣架下一站的标记
        RedisUtils.deleteObject(nextProcessRedis);

        return result;
    }

    private Map<String, Object> checkAssignGoal(Carrier carrier, Station current) {
        AssignGoal goal = this.getAssignGoal(carrier, current);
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

    private AssignGoal getAssignGoal(Carrier carrier, Station current) {
        return assignGoalBiz.queryByModel(AssignGoalQueryDto.builder().eqCarrierId(carrier.getId()).eqSingleFlowId(carrier.getSingleFlowId())
                .eqCurrentStationId(current.getId()).finishStatus(OverhaulFinishStatus.NOT.getCode()).build());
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
            log.info("统计的衣架信息: {}, stationCode: {}", i.getCarrierCode(), station.getStationCode());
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
            yieldDayService.gatherDayYield(vo, line, station);
        });
    }


    /**
     * 处理站位信息
     * @param checkFull   是否需要检验满战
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

        String todoProcessRedisOld = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STATION_CARRIER_TODO_PROCESS + current.getStationCode()
                + ":" + carrier.getCode();
        RedisUtils.deleteObject(todoProcessRedisOld);

        String todoProcessRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STATION_CARRIER_TODO_PROCESS_CODE + current.getStationCode()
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
                log.warn("该站位有多轨道 && 该衣架没有in信号, 所以不知道该取哪个轨道号: 衣架号:{}, 站位号:{}", carrierCode, current.getStationCode());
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


    /**
     * 处理站位信息
     *
     * @param checkFull   是否需要检验满战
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
        String todoProcessRedisOld = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STATION_CARRIER_TODO_PROCESS + current.getStationCode() + ":" + carrier.getCode();
        RedisUtils.deleteObject(todoProcessRedisOld);

        String todoProcessRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STATION_CARRIER_TODO_PROCESS_CODE + current.getStationCode() + ":" + carrier.getCode();
        // 删除当前衣架在当前站位 in 点要做的工序
        if (RedisUtils.isExistsObject(todoProcessRedis)) {
            RedisUtils.deleteObject(todoProcessRedis);
        }
        return map;
    }


    /**
     * 计算最优的轨道号
     *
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
                throw new InaException(carrierCode + ": 没有可用的轨道号, 所有的轨道号都已经软满,硬满,满载.轨道号:" + a);
            }
        } else {
            // 排除停用的轨道编号
            filterList = stationOrbitList.stream().filter(i -> (CommonStringUtils.equals(i.getOrbitStatus(), "1")
                    || CommonStringUtils.equals(i.getOrbitStatus(), "2"))
                    && !CommonStringUtils.equals(i.getOrbitHardFullStatus(), "1")).toList();
            if (CollUtil.isEmpty(filterList)) {
                String a = stationOrbitList.stream().map(StationOrbit::getInOrbitCode).collect(Collectors.joining(","));
                throw new InaException(carrierCode + ":没有可用的轨道号, 所有的轨道号都已经软满,硬满,满载.轨道号:" + a);
            }
        }

        return Collections.min(filterList, Comparator.comparingInt(StationOrbit::getCurrentVolume));
    }

    private void buildDoneLogByProcessFlow(DoneLogAddDto addDoneLogDto, String articleNo, String processCode) {
        RankProcessFlow processFlow = rankProcessFlowBiz.queryByModel(RankProcessFlowQueryDto.builder().articleNo(articleNo)
                .rankId(addDoneLogDto.getRankId()).eqProcessCode(processCode).build());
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
        if (CommonStringUtils.isEmpty(station.getCurrentUserId())) {
            log.warn("该站位无人登录不能记账, stationCode: {}", station.getStationCode());
            throw new InaException("该站位无人登录不能记账, stationCode: " + station.getStationCode());
        }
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
        this.buildDoneLogBySingleFlow(addDoneLogDto, carrier.getSingleFlowId());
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


    private List<String> calculateBackStream(List<String> a, List<String> b) {
        List<String> c = new ArrayList<>();
        for (int i = 0; i < a.size() && i < b.size(); i++) {
            if (Objects.equals(a.get(i), b.get(i))) {
                c.add(a.get(i));
            }
        }
        return c;
    }

    private List<Station> getStationListByNextProcessCode(String nextProcessCode, String rankId, String articleNo, Line line, Station station, Carrier carrier) {
        RankStationProcessQueryDto queryDto = RankStationProcessQueryDto.builder().eqRankId(rankId).eqArticleNo(articleNo)
                .status(Status.ABLE.getCode()).processCode(nextProcessCode).build();
        //下一个工序所属的站位
        List<RankStationProcess> nextRankStationProcessesList = rankStationProcessBiz.queryList(queryDto);
        if (CollUtil.isEmpty(nextRankStationProcessesList)) {
            log.info("衣架号: {}, 站位号: {}, 衣架在do点计算好的下一道工序被删除, 重新计算下一站", carrier.getCode(), station.getStationCode());
            nextProcessCode = this.calculateNextProcessAtDo(line, station, carrier);
            if (CommonStringUtils.isEmpty(nextProcessCode)) {
                log.warn("衣架号: {}, 站位号: {}, 衣架在do点计算好的下一道工序被删除, 计算衣架下一站失败", carrier.getCode(), station.getStationCode());
                throw new InaException("衣架在do点计算好的下一道工序被删除, 计算衣架下一站失败 : " + carrier.getCode());
            }
            // 更新衣架下一道工序
            carrierService.updateNextProcessCode(carrier.getId(), nextProcessCode);
            queryDto = RankStationProcessQueryDto.builder().eqRankId(rankId).eqArticleNo(articleNo)
                    .status(Status.ABLE.getCode()).processCode(nextProcessCode).build();
            nextRankStationProcessesList = rankStationProcessBiz.queryList(queryDto);
            if (CollUtil.isEmpty(nextRankStationProcessesList)) {
                log.warn("工序已被删除 or 人机排位数据异常RankStationProcess: queryDto:{}", queryDto);
                throw new InaException("工序已被删除 or 人机排位数据异常RankStationProcess");
            }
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

    private String delProcessConditionB(String todoProcessSortNumber, String connectProcessSortNumber, Carrier carrier, List<String> doneSortNumList, List<String> todoSortNumList) {
        List<String> inProcessSortNumberList = Arrays.stream(todoProcessSortNumber.split(",")).map(String::valueOf).toList();
        List<String> outProcessSortNumberList = Arrays.stream(connectProcessSortNumber.split(",")).map(String::valueOf).toList();
        // 被删除的工序
        List<String> different = inProcessSortNumberList.stream().filter(i -> !outProcessSortNumberList.contains(i)).toList();
        log.info("衣架号: {}, 计算哪个工序删除时的结果, 被删除的工序different:{}, 做过的工序doneSortNumList:{}", carrier.getCode(), different, doneSortNumList);
        if (CollUtil.isEmpty(different)) {
            return null;
        }
        // 剔除已经做过的工序
        List<String> delProcessUnDoList = different.stream().filter(i -> !doneSortNumList.contains(i)).toList();
        if (CollUtil.isEmpty(delProcessUnDoList)) {
            return null;
        }
        String nextSortNum = delProcessUnDoList.iterator().next();
        if (CommonStringUtils.isEmpty(nextSortNum)) {
            return null;
        }
        if (!Objects.equals(nextSortNum, todoSortNumList.get(0))) {
            log.info("衣架号: {}, 删除的工序和即将记工的工序无关, 被删除的工序different:{}, 未做的工序todoSortNumList:{}", carrier.getCode(), different, todoSortNumList);
            return null;
        }
        log.info("衣架号: {}, 被删除的工序正好是要记工的different:{}", carrier.getCode(), different);
        return nextSortNum;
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


    /**
     * 在do点计算该衣架的下一个工序
     */
    private String calculateNextProcessAtDo(Line line, Station current, Carrier carrier) {
        String rankId = this.getRankId(carrier);
        Rank rank = rankBiz.queryById(rankId);

        String nextProcessCode = null;
        // 该条产线工序流的所有工序信息
        RankStationProcessQueryDto queryDto = RankStationProcessQueryDto.builder().eqRankId(rank.getId()).eqArticleNo(carrier.getArticleNo()).build();
        queryDto.setSortColumn("+sortNum");
        List<RankStationProcess> allRankStationProcessesList = rankStationProcessBiz.queryList(queryDto);
        // 所有的工序code
        Set<String> allProcessCodeSet = new LinkedHashSet<>();
        // 所有的工序号 和 排位信息
        Map<String, RankStationProcess> allProcessMap = new LinkedHashMap<>();
        allRankStationProcessesList.forEach(rankStationProcess -> {
            allProcessMap.put(rankStationProcess.getProcessCode(), rankStationProcess);
            if (Objects.equals(rankStationProcess.getStatus(), Status.ABLE.getCode())) {
                allProcessCodeSet.add(rankStationProcess.getProcessCode());
            }
        });
        if (CollUtil.isEmpty(allProcessCodeSet)) {
            log.warn("衣架号:{}, 该衣架的人机排位工序为空, 货号:{}", carrier.getCode(), carrier.getArticleNo());
            throw new InaException("该衣架的人机排位工序为空, 衣架号:" + carrier.getCode());
        }
        log.info("衣架: {}, 所有的工序code: {}", carrier.getCode(), allProcessCodeSet);

        // 查询这个衣架所有 已经做的工序
        DoneLogQueryDto queryDtoA = DoneLogQueryDto.builder().eqCarrierId(carrier.getId())
                .eqArticleNo(carrier.getArticleNo()).singleFlowId(carrier.getSingleFlowId())
                .build();
        queryDtoA.setSortColumn("+id");
        List<DoneLog> doneLogListA = doneLogBiz.queryList(queryDtoA);
        // 已经做的工序
        List<String> doneProcessList = doneLogListA.stream().map(DoneLog::getProcessLibCode).toList();
        log.info("衣架: {}, 当前衣架已经做的工序:{}", carrier.getCode(), doneProcessList);
        // 还需要做的工序
        List<String> todoProcessList = allProcessCodeSet.stream().filter(i -> !doneProcessList.contains(i)).toList();
        log.info("衣架: {}, 当前衣架还需要做的工序:{}", carrier.getCode(), todoProcessList);
        if (CollUtil.isEmpty(todoProcessList)) {
            log.info("衣架号: {}, stationCode:{}, 所有工序已经做完所以回挂片站", carrier.getCode(), current.getStationCode());
            // 如果要做的工序为空, 证明所有的工序已经做完了,回挂片站
            return allProcessCodeSet.iterator().next();
        }

        // 查询配置了不需要回流的工序
        List<RankProcessFlow> rankProcessFlowList = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().rankId(rankId).processCodeList(allProcessCodeSet.stream().toList()).reflowFlag(0).build());
        if (CollUtil.isNotEmpty(rankProcessFlowList) && CollUtil.isNotEmpty(doneProcessList)) {
            List<String> notReturnProcess = rankProcessFlowList.stream().map(RankProcessFlow::getProcessCode).toList();
            todoProcessList = this.checkReturnProcess(allProcessCodeSet.stream().toList(), doneProcessList.get(doneProcessList.size() - 1), todoProcessList, notReturnProcess, carrier.getCode());
            log.info("衣架号: {}, 剔除掉不需要回流的工序后还需要做的工序: {}", carrier.getCode(), todoProcessList);
            if (CollUtil.isEmpty(todoProcessList)) {
                log.info("衣架号: {}, stationCode:{}, 所有工序已经做完所以回挂片站", carrier.getCode(), current.getStationCode());
                // 如果要做的工序为空, 证明所有的工序已经做完了,回挂片站
                return allProcessCodeSet.iterator().next();
            }
        }

        RankStation rankStation = rankStationBiz.innerJoinQuery(rank.getId(), carrier.getArticleNo(), current.getId());
        // 该站位在 out点 要做的所有工序
        String connectProcessCodeAtOut = null;
        if (Objects.isNull(rankStation)) {
            rankStation = rankStationBiz.queryByModel(RankStationQueryDto.builder().eqRankId(rank.getId()).eqStationId(current.getId())
                    .eqArticleNo(carrier.getArticleNo()).build());
        } else {
            connectProcessCodeAtOut = rankStation.getConnectProcessCode();
        }

        String todoProcessRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STATION_CARRIER_TODO_PROCESS_CODE + current.getStationCode()
                + ":" + carrier.getCode();
        // 该站位在 in点 要做的所有工序
        String connectProcessCodeAtIn = RedisUtils.getCacheObject(todoProcessRedis);
        // 如果 该站位 没有配置工序
        if (CommonStringUtils.isEmpty(connectProcessCodeAtOut)) {
            if (CommonStringUtils.isEmpty(connectProcessCodeAtIn)) {
                // 如果该站位没有配置过工序, 则出站找它接下来要做的工序
                log.info("衣架号: {} 该站位没有配置过工序: stationCode:{}", carrier.getCode(), current.getStationCode());
                // 去它下一个要做的工序
                nextProcessCode = todoProcessList.iterator().next();
                log.info("衣架号: {}, 该站位没有配置过工序,stationCode:{}, 下一道工序:{}", carrier.getCode(), current.getStationCode(), nextProcessCode);
                return nextProcessCode;
            } else {
                log.info("衣架号: {} 该站位的工序已经被删除 in点存在的工序:{}, out点的工序:{}", carrier.getCode(), connectProcessCodeAtIn, connectProcessCodeAtOut);
                // 出站去同工序的另一站, 如果同工序没有另一站, 则直接报错 (该站位的所有工序都被删除)
                nextProcessCode = todoProcessList.iterator().next();
                log.info("衣架号: {}, 出站去同工序的另一站, 同工序code: {}", carrier.getCode(), nextProcessCode);
                return nextProcessCode;
            }
        } else { // 该站位有 出站工序
            if (CommonStringUtils.isEmpty(connectProcessCodeAtIn)) {
                // 有可能是上裁站
                log.info("衣架号: {} 该站位没有 in 信号, stationCode:{}", carrier.getCode(), current.getStationCode());
            } else {
                // 如果该站位被删除过工序
                if (!Objects.equals(connectProcessCodeAtOut, connectProcessCodeAtIn)) {
                    log.info("衣架号: {} 该站位被删除过工序: in点存在的工序:{}, out点的工序:{}", carrier.getCode(), connectProcessCodeAtIn, connectProcessCodeAtOut);
                    // 出站去同工序的另一站, 如果同工序没有另一站, 则直接报错 (该站的部分工序被删除)
                    nextProcessCode = this.delProcessConditionB(connectProcessCodeAtIn, connectProcessCodeAtOut, carrier, doneProcessList, todoProcessList);
                    if (CommonStringUtils.isNotEmpty(nextProcessCode)) {
                        log.info("衣架号: {} , 该站位被删除过工序,nextProcessCode:{}", carrier.getCode(), nextProcessCode);
                        return nextProcessCode;
                    }
                }
            }
        }
        //该站位要做的所有工序 的顺序号
        List<String> stationProcessSortNumberList = Arrays.stream(connectProcessCodeAtOut.split(",")).toList();
        log.info("衣架号: {}, 该站位要做的所有工序顺序号: {}", carrier.getCode(), stationProcessSortNumberList);

        // 当前站位要记账的工序(剔除已经做过的)
        List<String> reportProcessList = stationProcessSortNumberList.stream().filter(i -> !doneProcessList.contains(i)).toList();
        if (reportProcessList.size() > 1) {
            // 如果是多个工序的话,判断是否回流的情况
            reportProcessList = this.calculateBackStream(reportProcessList, todoProcessList);
        }
        if (CollUtil.isEmpty(reportProcessList)) {
            log.info("衣架号: {}, stationCode:{}, 当前站位要记账的工序为空", carrier.getCode(), current.getStationCode());
            return todoProcessList.iterator().next();
        }
        log.info("衣架号:{}, 即将记工的工序:{}", carrier.getCode(), reportProcessList);
        if (!Objects.equals(reportProcessList.iterator().next(), todoProcessList.iterator().next())) {
            log.info("衣架号: {}, stationCode:{}, 即将记工的工序和应该要做的工序不匹配", carrier.getCode(), current.getStationCode());
            return todoProcessList.iterator().next();
        }
        List<String> finalReportProcessList = reportProcessList;
        // 未来还要做的工序
        List<String> futureDoProcessList = todoProcessList.stream().filter(i -> !finalReportProcessList.contains(i)).toList();
        if (CollUtil.isNotEmpty(futureDoProcessList)) {
            nextProcessCode = futureDoProcessList.iterator().next();
        } else {
            nextProcessCode = allProcessCodeSet.iterator().next();
        }
        log.info("衣架号:{}, 即将记工的工序:{}, 下一道工序:{}, 未来还要做的工序:{}", carrier.getCode(), reportProcessList, nextProcessCode, futureDoProcessList);

        // 报工记录数据, 组装报工数据
        DoneLogAddDto logAddDto = this.addDoneLog(line, carrier, current, rank);
        logAddDto.setRankStationId(rankStation.getStationId());

        List<DoneLogAddDto> addDtoList = new ArrayList<>();
        List<String> operationsList = new ArrayList<>();
        reportProcessList.forEach(i -> {
            DoneLogAddDto addDto = new DoneLogAddDto();
            BeanUtils.copyProperties(logAddDto, addDto);
            this.buildDoneLogByProcessFlow(addDto, carrier.getArticleNo(), i);
            this.buildDoneLogByStationProcess(addDto, allProcessMap.get(i));
            addDtoList.add(addDto);
            operationsList.add(allProcessMap.get(i).getProcessName());
        });
        // insert done_log 记账
        List<String> doneLogIdList = doneLogBiz.batchAdd(addDtoList);
        if (CollUtil.isNotEmpty(doneLogIdList)) {
            // 用来更新 done_log表里的下一站
            RedisUtils.setCacheList(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DONE_LOG + current.getStationCode() + ":" + carrier.getCode(), doneLogIdList);
            // 数据统计用, 异步调用方法,放到最后处理
            this.gatherDayYield(addDtoList, line, current, rank.getLineId());

            carrier.setNextProcessCode(nextProcessCode);
            // 异步更新衣架流水记录
            hangerAsync.asyncUpdateCarrierLogDo(addDtoList, carrier);
        }
        // 放入当前要做的工序
        String operationsRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_STATION_TODO_PROCESS + current.getStationCode();
        RedisUtils.setCacheObject(operationsRedis, operationsList, Duration.ofDays(1));
        return nextProcessCode;
    }

    /**
     * 新增工序会, 是否需要回流的逻辑判断
     */
    private List<String> checkReturnProcess(List<String> allProcessCode, String lastDoneProcess, List<String> todoProcessList, List<String> notReturnProcess, String carrierCode) {
        // 所有工序的下标
        Map<String, Integer> processIndexMap = new HashMap<>();
        for (int i = 0; i < allProcessCode.size(); i++) {
            processIndexMap.put(allProcessCode.get(i), i);
        }
        // 已经做的最后一道工序的下标
        Integer lastDoneProcessIndex = processIndexMap.get(lastDoneProcess);
        if (Objects.isNull(lastDoneProcessIndex)) {
            return todoProcessList;
        }
        // 不需要回流的工序
        List<String> list = new ArrayList<>();
        // 遍历所有还要做的工序,判断哪些工序不需要回流
        todoProcessList.forEach(i -> {
            // 还要做的工序下标
            Integer a = processIndexMap.get(i);
            // 如果还要做的工序是不需要回流的 and 还要做的工序在已经做过的最后一道工序之前,那么这个工序就不回流
            if (notReturnProcess.contains(i) && Objects.nonNull(a) && a < lastDoneProcessIndex) {
                list.add(i);
            }
        });
        if (CollUtil.isEmpty(list)) {
            return todoProcessList;
        }
        log.info("衣架号: {}, 不需要回流的工序: {}", carrierCode, list);
        // 剔除不需要回流的工序
        return todoProcessList.stream().filter(i -> !list.contains(i)).toList();
    }

    private String getRankId(Carrier r) {
        if (CommonStringUtils.isNotEmpty(r.getRankId())) {
            return r.getRankId();
        }
        /* 兼容切线的老数据, 后续弃用*/
        String carrierCode = r.getCode();
        if (CommonStringUtils.isEmpty(r.getSingleFlowId())) {
            log.info("该衣架号没有绑定单件流; carrierCode: {}", carrierCode);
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
                log.warn("单件流没有配置人机排位; SingleFlowId: {}", singleFlow.getId());
                throw new InaException("单件流没有配置人机排位");
            }
            RedisUtils.setCacheObject(rankRedisKey, rank, Duration.ofDays(20));
        }
        return rank.getId();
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
            log.warn("当前衣架到了返修站位还没有做过工序: DoneLogQueryDto:{}", doneLogQueryDto);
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

    /**
     * 计算 返修的衣架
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
        String destinationRedisKey;
        if (CollUtil.isNotEmpty(a)) {
            destinationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_OVERHAUL_FLAW + carrier.getCode();
            if (RedisUtils.isExistsObject(stationOverhaulRedis) && RedisUtils.isExistsObject(destinationRedisKey)) {
                Map<String, List<String>> overhaulFlawMap = RedisUtils.getCacheObject(destinationRedisKey);
                String overhaulId = RedisUtils.getCacheObject(stationOverhaulRedis);
                // 出站时, 更新当前站位的 工序为已完成
                overhaulService.doneProcessId(overhaulId, overhaulFlawMap.get(current.getStationCode()));
            }
            RedisUtils.setCacheObject(redisKey, a, Duration.ofDays(20));
        } else {
            if (RedisUtils.isExistsObject(stationOverhaulRedis)) {
                destinationRedisKey = RedisUtils.getCacheObject(stationOverhaulRedis);
                // 返修站完成后, 更新工序为已完成
                overhaulService.doneBackRepair(destinationRedisKey);
                RedisUtils.deleteObject(stationOverhaulRedis);
            }
            RedisUtils.deleteObject(redisKey);
        }
        destinationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrier.getCode();
        RedisUtils.setCacheObject(destinationRedisKey, destination, Duration.ofDays(20));
        return map;
    }

    private void delRedisInfoByCarrierCode(String carrierCode) {
        // 清除上一个流程的衣架目的站
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DESTINATION_STATION + carrierCode);
        // 清除 衣架 上一个裁片的人机排位信息
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_RANK + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_SPECIFIED + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_OVERHAUL + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_FINAL_CHECK + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_MIDDLE_CHECK + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_GROUP_CHECK + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_OVERHAUL_FLAW + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_CHANGE_DESTINATION_FLAG + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_BACK + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_OPERATION + carrierCode);
        RedisUtils.deleteObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_LOG_ID + carrierCode);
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
        String nextorbitcode = carrier.getNextOrbitCode();
        if (CommonStringUtils.isNotEmpty(nextstationid) && CommonStringUtils.isNotEmpty(nextorbitcode)) {
            Station prevstation = stationBiz.queryById(nextstationid);
            StationOrbit nextstationorbit = stationOrbitBiz.queryByModel(StationOrbitQueryDto.builder().eqInOrbitCode(nextorbitcode).build());
            //如果下一站进轨满站或停用去找该站位的相同工序站
            if (CommonStringUtils.equals(nextstationorbit.getOrbitStatus(), "2")
                    || CommonStringUtils.equals(prevstation.getStationStatus(), "2")
                    || CommonStringUtils.equals(prevstation.getStationStatus(), "0")) {
                String changeDestinationFlagRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_CHANGE_DESTINATION_FLAG + carrier.getCode();
                //可更改衣架
                if (RedisUtils.isExistsObject(changeDestinationFlagRedis) && CommonStringUtils.isNotEmpty(carrier.getNextProcessCode())) {
                    log.info("{}可更改衣架，下一站{} 满站或者停用，重新计算同工序站，下一工序：{}", param.getCarrier_code(), nextorbitcode, carrier.getNextProcessCode());
                    //人机排位信息
                    String rankId = this.getRankId(carrier);
                    //查询该工序对应工序
                    List<Station> nextStationList = this.getStationListByNextProcessCode(carrier.getNextProcessCode(), rankId, carrier.getArticleNo(),
                            line, station, carrier);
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
                            if (CollUtil.isNotEmpty(allstationOrbitList)) {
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

    /**
     * 检验该衣架是走新逻辑还是新逻辑
     */
    @Override
    public boolean checkLineChange(String carrierCode, String lineCode) {
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(carrierCode).build());
        if (Objects.isNull(carrier)) {
            return this.getLineChangeFlag(lineCode);
        }
        String rankId = null;
        try {
            rankId = this.getRankId(carrier);
        } catch (Exception e) {
            return this.getLineChangeFlag(lineCode);
        }
        Rank rank = rankBiz.queryById(rankId);
        Line line = lineBiz.queryById(rank.getLineId());
        if (line.getChangeFlag() == 1) {
            return true;
        }
        return this.getLineChangeFlag(lineCode);
    }
    private boolean getLineChangeFlag(String lineCode) {
        Line line = this.getLineByCode(lineCode);
        if (line.getChangeFlag() == 1) {
            return true;
        }
        return false;
    }

}
