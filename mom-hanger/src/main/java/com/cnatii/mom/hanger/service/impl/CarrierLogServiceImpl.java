package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.hanger.LineType;
import com.cnatii.mom.common.enums.hanger.RankStatus;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.enums.hanger.Status;
import com.cnatii.mom.common.hanger.dto.add.CarrierLogAddDto;
import com.cnatii.mom.common.hanger.dto.add.DoneLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.CarrierLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.CarrierLogViewDto;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.service.CarrierLogService;
import com.cnatii.mom.hanger.service.OverhaulFlawService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

/**
 * <p>
 * 吊挂衣架流水表信息 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-04
 */
@Slf4j
@Service
public class CarrierLogServiceImpl implements CarrierLogService {
    @Resource
    private CarrierLogBiz biz;

    @Resource
    private CarrierBiz carrierBiz;

    @Resource
    private StationBiz stationBiz;

    @Resource
    private RankBiz rankBiz;

    @Resource
    private OverhaulFlawService overhaulFlawService;

    @Resource
    private RankStationProcessBiz rankStationProcessBiz;

    @Resource
    private RankStationBiz rankStationBiz;

    @Resource
    private DoneLogBiz doneLogBiz;


    /**
     * 分页查询衣架流水日志信息
     *
     * @param queryDto
     * @return
     */
    @Override
    public PageInfo<CarrierLogViewDto> queryCarrierLogPage(CarrierLogQueryDto queryDto) {
        // 1.查询衣架信息
        Carrier carrier = Carrier.builder().build();

        if (StrUtil.isNotBlank(queryDto.getCarrierCode()) || StrUtil.isNotBlank(queryDto.getCarrierId())) {
            HangerCarrierQueryDto queryCarrierDto = HangerCarrierQueryDto.builder()
                    .eqCode(queryDto.getCarrierCode())
                    .id(queryDto.getCarrierId())
                    .build();
            carrier = carrierBiz.queryByModel(queryCarrierDto);
        }

        if (carrier == null) {
            throw new ServiceException("找不到该衣架信息：" + queryDto.getCarrierId());
        }

        // 衣架单件流信息为空 衣架回上架点 衣架流水返回空
        if (StrUtil.isBlank(carrier.getSingleFlowId())) {
            return null;
        }

        // 2.查询衣架日志流水
        queryDto.setSingleFlowId(carrier.getSingleFlowId());
        PageInfo<CarrierLogViewDto> carrierLogPage = biz.queryCarrierLogPage(queryDto);

        if (!Optional.ofNullable(carrierLogPage).isPresent() || CollUtil.isEmpty(carrierLogPage.getList())) {
            return carrierLogPage;
        }

        // 3.重新组装显示数据
        for (CarrierLogViewDto viewDto : carrierLogPage.getList()) {
            // 当前站位信息
            Station currentStation = stationBiz.queryById(viewDto.getCurrentStationId());

            if (Optional.ofNullable(currentStation).isPresent()) {
                viewDto.setCurrentStationName(currentStation.getStationName());
                viewDto.setCurrentStationCode(currentStation.getStationCode());
            }

            // 下一站站位信息
            Station nextStation = stationBiz.queryById(viewDto.getNextStationId());

            if (Optional.ofNullable(nextStation).isPresent()) {
                //    viewDto.setNextStationCode(nextStation.getStationCode());
                viewDto.setNextStationName(nextStation.getStationName());
            }
        }

        return carrierLogPage;
    }

    /**
     * 异步更新衣架流水日志和对应的人机流转状态
     *
     * @param carrierCode
     * @param singleFlowCode
     * @param singleFlowId
     * @param rank
     */
    @Override
    @Async("asyncTaskExecutor")
    public void asyncUpdateCarrierLog(String carrierCode, String singleFlowCode, String singleFlowId, Rank rank) {
        log.info("上裁绑定衣架异步执行开始#asyncUpdateCarrierLog => start");

        // 更新衣架日志log表信息(回写对应单件流信息,只有上裁站需要补录)
        CarrierLog carrierLog = biz.queryLatestByCarrierCode(carrierCode);

        if (Optional.ofNullable(carrierLog).isPresent()) {
            carrierLog.setSingleFlowCode(singleFlowCode);
            carrierLog.setSingleFlowId(singleFlowId);

            biz.updateById(carrierLog);
        }

        // 更新人机对应状态(如果绑定成功则更新人机为生产中)
        if (Objects.equals(rank.getStatus(), RankStatus.ALLOCATION.getCode())
                || Objects.equals(rank.getStatus(), RankStatus.WAIT_ALLOCATION.getCode())) {
            rank.setStatus(RankStatus.IN_PRODUCTION.getCode());
            rank.setProductDate(LocalDate.now());
            rankBiz.updateById(rank);
        }

        log.info("上裁绑定衣架异步执行结束#asyncUpdateCarrierLog => end");
    }

    /**
     * 新增衣架流水信息
     *
     * @param r                     衣架信息
     * @param stationCode           站位编码
     * @param assignGoalStationCode 指定打站站位编号
     */
    @Override
    public void addCarrierLog(Carrier r, String stationCode, String assignGoalStationCode) {
        CarrierLogAddDto addDto = new CarrierLogAddDto();
        BeanUtils.copyProperties(r, addDto);
        addDto.setCarrierId(r.getId());
        addDto.setCarrierCode(r.getCode());
        addDto.setSingleFlowId(r.getSingleFlowId());
        if (CommonStringUtils.isNotEmpty(assignGoalStationCode)) {
            addDto.setRemarks("指定打战的衣架; 来源站位: " + assignGoalStationCode);
        }
        String logId = biz.add(addDto);
        if (CommonStringUtils.isNotEmpty(logId)) {
            String carrierLogIdRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_LOG_ID + r.getCode();
            RedisUtils.setCacheObject(carrierLogIdRedis, logId, Duration.ofDays(20));
        }
        // 指定打战的衣架, 不用在判断返修的逻辑
        if (CommonStringUtils.isNotEmpty(assignGoalStationCode)) {
            return;
        }

        /*判断是否返修的衣架, 如果是返修的衣架 在in点就把返修的相关信息放到衣架流水表里*/
        // 如果是 KP站位返修的 衣架
        CarrierLogModifyDto dto = this.updateRepairCarrierLog(r.getCode(), stationCode,
                GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION, "KP站位返修", logId);
        if (Objects.nonNull(dto)) {
            biz.update(dto);
            return;
        }

        // 如果是 总检站位返修的 衣架
        dto = this.updateRepairCarrierLog(r.getCode(), stationCode,
                GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_FINAL_CHECK, "总检站位返修", logId);
        if (Objects.nonNull(dto)) {
            biz.update(dto);
            return;
        }

        // 如果是 组检站位返修的 衣架
        dto = this.updateRepairCarrierLog(r.getCode(), stationCode,
                GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_GROUP_CHECK, "组检站位返修", logId);
        if (Objects.nonNull(dto)) {
            biz.update(dto);
            return;
        }

        // 如果是 中检站位返修的 衣架
        dto = this.updateRepairCarrierLog(r.getCode(), stationCode,
                GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_MIDDLE_CHECK, "中检站位返修", logId);
        if (Objects.nonNull(dto)) {
            biz.update(dto);
            return;
        }

        // 如果是 KP工序返修 衣架
        dto = this.updateRepairCarrierLog(r.getCode(), stationCode,
                GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_OPERATION, "KP工序返修", logId);
        if (Objects.nonNull(dto)) {
            biz.update(dto);
        }
    }

    private CarrierLogModifyDto updateRepairCarrierLog(String carrierCode, String stationCode, String redisKey, String type, String logId) {
        redisKey = redisKey + carrierCode;
        // 该衣架 是否是 返修的衣架
        if (!RedisUtils.isExistsObject(redisKey)) {
            return null;
        }
        Deque<Station> a = RedisUtils.getCacheObject(redisKey);
        if (CollUtil.isEmpty(a)) {
            return null;
        }
        // 取出第一个元素
        Station source = a.peekLast();
        if (Objects.isNull(source)) {
            return null;
        }
        CarrierLogModifyDto dto = new CarrierLogModifyDto();
        dto.setId(logId);
        dto.setRemarks(type + "; 原始站位: " + source.getStationCode());

        String stationOverhaulRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_OVERHAUL + carrierCode;
        String stationOverhaulFlawRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_OVERHAUL_FLAW + carrierCode;
        if (RedisUtils.isExistsObject(stationOverhaulRedis) && RedisUtils.isExistsObject(stationOverhaulFlawRedis)) {
            Map<String, List<String>> overhaulFlawMap = RedisUtils.getCacheObject(stationOverhaulFlawRedis);
            String overhaulId = RedisUtils.getCacheObject(stationOverhaulRedis);
            List<String> processIdList = overhaulFlawMap.get(stationCode);
            if (CollUtil.isEmpty(processIdList)) {
                return dto;
            }
            List<OverhaulFlaw> list = overhaulFlawService.queryList(OverhaulFlawQueryDto.builder()
                    .overhaulId(overhaulId)
                    .lineType(LineType.IN_LINE.getCode())
                    .processLibIdList(processIdList)
                    .finishStatus(Boolean.FALSE)
                    .build());
            if (CollUtil.isEmpty(list)) {
                return dto;
            }
            List<String> processNameList = new ArrayList<>();
            List<String> sortNumList = new ArrayList<>();
            List<String> processCodeList = new ArrayList<>();
            list.forEach(i -> {
                processCodeList.add(i.getProcessLibCode());
                processNameList.add(i.getProcessLibName());
                sortNumList.add(i.getSortNum() + "");
            });
            dto.setProcessLibId(String.join(",", processIdList));
            dto.setProcessLibCode(String.join(",", processCodeList));
            dto.setProcessLibName(String.join(",", processNameList));
            dto.setSortNum(String.join(",", sortNumList));
        }
        return dto;
    }

    @Override
    public void updateCarrierLogDo(List<DoneLogAddDto> addDtoList, Carrier r) {
        String carrierCode = r.getCode();
        String carrierLogIdRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_LOG_ID + carrierCode;
        if (RedisUtils.isExistsObject(carrierLogIdRedis)) {
            String id = RedisUtils.getCacheObject(carrierLogIdRedis);
            List<String> processLibIdList = new ArrayList<>();
            List<String> processNameList = new ArrayList<>();
            List<String> processCodeList = new ArrayList<>();
            List<String> sortNumList = new ArrayList<>();
            addDtoList.forEach(i -> {
                processLibIdList.add(i.getProcessLibId());
                processNameList.add(i.getProcessLibName());
                processCodeList.add(i.getProcessLibCode());
                sortNumList.add(i.getSortNum() + "");
            });
            CarrierLog carrierLog = new CarrierLog();
            carrierLog.setId(id);
            carrierLog.setProcessLibId(String.join(",", processLibIdList));
            carrierLog.setProcessLibName(String.join(",", processNameList));
            carrierLog.setProcessLibCode(String.join(",", processCodeList));
            carrierLog.setSortNum(String.join(",", sortNumList));
            carrierLog.setUserId(addDtoList.iterator().next().getUserId());
            carrierLog.setUserName(addDtoList.iterator().next().getUserName());
            carrierLog.setWorkNo(addDtoList.iterator().next().getWorkNo());
            carrierLog.setDoTime(LocalDateTime.now());
            // 衣架流水中补充下一道工序信息, 以及下一站位信息
            this.getStationListByNextSortNum(r, carrierLog);
            biz.updateById(carrierLog);
        }
    }

    private void getStationListByNextSortNum(Carrier r, CarrierLog carrierLog) {
        RankStationProcessQueryDto queryDto = RankStationProcessQueryDto.builder().eqRankId(r.getRankId())
                .status(Status.ABLE.getCode()).processCode(r.getNextProcessCode()).build();
        //下一个工序所属的站位
        List<RankStationProcess> nextRankStationProcessesList = rankStationProcessBiz.queryList(queryDto);
        if (CollUtil.isEmpty(nextRankStationProcessesList)) {
            log.warn("工序已被删除 or 人机排位数据异常RankStationProcess: queryDto:{}", queryDto);
            return;
        }
        RankStationProcess nextRankStationProcess = nextRankStationProcessesList.iterator().next();
        carrierLog.setNextProcess(nextRankStationProcess.getProcessName() + "," + nextRankStationProcess.getProcessCode());

        List<String> list = nextRankStationProcessesList.stream().map(RankStationProcess::getRankStationId).toList();
        RankStationQueryDto rankStationQueryDto = RankStationQueryDto.builder().idList(list).status(Status.ABLE.getCode()).build();
        List<RankStation> nextRankStationList = rankStationBiz.queryList(rankStationQueryDto);
        if (CollUtil.isEmpty(nextRankStationList)) {
            log.warn("下一道工序的所有站位都已经停用, 请检查人机排位:rankId{}", r.getRankId());
            return;
        }
        List<Station> stationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(nextRankStationList.stream().map(RankStation::getStationId).toList()).build());
        String code = stationList.stream().map(Station::getStationCode).reduce((a, b) -> a + "," + b).orElse("");
        carrierLog.setNextStationCode(code);
    }

    @Override
    public void updateCarrierLogOut(String carrierCode, String stationCode, Station destination) {
        String carrierLogIdRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_LOG_ID + carrierCode;
        if (RedisUtils.isExistsObject(carrierLogIdRedis)) {
            String id = RedisUtils.getCacheObject(carrierLogIdRedis);
            CarrierLog carrierLog = new CarrierLog();
            carrierLog.setId(id);
            carrierLog.setUpdateTime(LocalDateTime.now());
            biz.updateById(carrierLog);
            RedisUtils.deleteObject(carrierLogIdRedis);
        }
        String doneLogIdRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_DONE_LOG + stationCode + ":" + carrierCode;
        if (RedisUtils.isExistsObject(doneLogIdRedis)) {
            List<String> idList = RedisUtils.getCacheList(doneLogIdRedis);
            LambdaUpdateWrapper<DoneLog> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
            lambdaUpdateWrapper.in(DoneLog::getId, idList)
                    .set(DoneLog::getNextStationId, destination.getId());
            doneLogBiz.update(lambdaUpdateWrapper);
            RedisUtils.deleteObject(doneLogIdRedis);
        }
    }

    @Override
    public void updateCarrierLog(List<DoneLogAddDto> addDtoList) {
        String carrierCode = addDtoList.iterator().next().getCarrierCode();
        String carrierLogIdRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_LOG_ID + carrierCode;
        if (RedisUtils.isExistsObject(carrierLogIdRedis)) {
            String id = RedisUtils.getCacheObject(carrierLogIdRedis);
            List<String> processLibIdList = new ArrayList<>();
            List<String> processNameList = new ArrayList<>();
            List<String> processCodeList = new ArrayList<>();
            List<String> sortNumList = new ArrayList<>();
            addDtoList.forEach(i -> {
                processLibIdList.add(i.getProcessLibId());
                processNameList.add(i.getProcessLibName());
                processCodeList.add(i.getProcessLibCode());
                sortNumList.add(i.getSortNum() + "");
            });
            CarrierLog carrierLog = new CarrierLog();
            carrierLog.setId(id);
            carrierLog.setProcessLibId(String.join(",", processLibIdList));
            carrierLog.setProcessLibName(String.join(",", processNameList));
            carrierLog.setProcessLibCode(String.join(",", processCodeList));
            carrierLog.setSortNum(String.join(",", sortNumList));
            carrierLog.setUserId(addDtoList.iterator().next().getUserId());
            carrierLog.setUserName(addDtoList.iterator().next().getUserName());
            carrierLog.setWorkNo(addDtoList.iterator().next().getWorkNo());
            carrierLog.setUpdateTime(LocalDateTime.now());
            biz.updateById(carrierLog);
            RedisUtils.deleteObject(carrierLogIdRedis);
        }
    }

}
