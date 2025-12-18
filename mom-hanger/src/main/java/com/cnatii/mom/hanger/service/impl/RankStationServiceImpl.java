package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.hanger.SpanLineFlag;
import com.cnatii.mom.common.enums.hanger.Status;
import com.cnatii.mom.common.enums.product.DisableFlag;
import com.cnatii.mom.common.hanger.dto.add.RankStationAddDto;
import com.cnatii.mom.common.hanger.dto.add.RankStationProcessAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationModifyDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.hanger.dto.query.HangerStationQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationProcessViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationViewDto;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.ina.service.InaService;
import com.cnatii.mom.hanger.ina.vo.DisableStationChangeParam;
import com.cnatii.mom.hanger.biz.RankStationBiz;
import com.cnatii.mom.hanger.biz.RankStationProcessBiz;
import com.cnatii.mom.hanger.biz.StationBiz;
import com.cnatii.mom.hanger.entity.RankStation;
import com.cnatii.mom.hanger.entity.RankStationProcess;
import com.cnatii.mom.hanger.entity.Station;
import com.cnatii.mom.hanger.mapper.RankStationMapper;
import com.cnatii.mom.hanger.mapper.RankStationProcessMapper;
import com.cnatii.mom.hanger.service.RankLogService;
import com.cnatii.mom.hanger.service.RankStationService;
import com.github.pagehelper.PageInfo;
import com.cnatii.mom.hanger.vo.output.RankStationByProcessFlowGetVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.Executors;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 人机排位站位表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Service
public class RankStationServiceImpl implements RankStationService {

    private final RankStationBiz biz;

    private final RankStationProcessBiz rankStationProcessBiz;

    private final StationBiz stationBiz;

    private final RankBiz rankBiz;


    private final LineBiz lineBiz;

    private final RankLogService rankLogService;

    private final InaService inaService;

    private final RankProcessFlowBiz rankProcessFlowBiz;


    @Autowired
    public RankStationServiceImpl(RankStationBiz biz, RankStationProcessBiz rankStationProcessBiz, StationBiz stationBiz, RankBiz rankBiz, LineBiz lineBiz, RankLogService rankLogService, InaService inaService, RankProcessFlowBiz rankProcessFlowBiz) {
        this.biz = biz;
        this.rankStationProcessBiz = rankStationProcessBiz;
        this.stationBiz = stationBiz;
        this.rankBiz = rankBiz;
        this.lineBiz = lineBiz;
        this.rankLogService = rankLogService;
        this.inaService = inaService;
        this.rankProcessFlowBiz = rankProcessFlowBiz;
    }

    /**
     * 查询人机排位站位表   实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link RankStationViewDto}>
     */
    @Override
    public List<RankStationViewDto> queryList(RankStationQueryDto queryDto) {

        List<RankStation> rankStations = biz.queryList(queryDto);
        if (CollUtil.isEmpty(rankStations)) {
            return null;
        }
        List<RankStationViewDto> viewDtoList = RankStationMapper.INSTANCE.entityList2ViewDtoList(rankStations);
        initListResult(viewDtoList);
        //对返回数据根据动态显示字段做筛选
        if (CollUtil.isNotEmpty(viewDtoList)) {
            viewDtoList = viewDtoList.stream().filter(i -> !Boolean.FALSE.equals(i.getDisplayStatus())).toList();
        }
        return viewDtoList;
    }

    /**
     * 分页查询人机排位站位列表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link RankStationViewDto}>
     */
    @Override
    public PageInfo<RankStationViewDto> queryPage(RankStationQueryDto queryDto) {

        return biz.queryRankStationPage(queryDto);
    }

    /**
     * 人机排位站位新增工序
     *
     * @param rankStationModifyDto 秩站修改dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean addProcess(RankStationModifyDto rankStationModifyDto) {
        //1. 查询人机排位主表记录
        Rank rank = rankBiz.queryById(rankStationModifyDto.getRankId());
        if (rank == null) {
            throw new CheckedException("人机排位主表查询不到对应记录，请查验");
        }
        //1.1 查询人机排位站位记录
        RankStation rankStation = biz.queryById(rankStationModifyDto.getRankStationId());
        if (rankStation == null) {
            throw new CheckedException("人机排位站位查不到对应记录，请查验");
        }
        //1.2 查询当前站位下的所有工序
        List<RankStationProcess> rankStationProcesses = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().eqRankStationId(rankStationModifyDto.getRankStationId()).build());
        if (CollUtil.isNotEmpty(rankStationProcesses)) {
            List<RankStationProcess> existProcessList = rankStationProcesses.stream().filter(i -> i.getProcessId().equals(rankStationModifyDto.getProcessId())).toList();
            if (CollUtil.isNotEmpty(existProcessList)) {
                throw new CheckedException("当前添加的工序在站位下已存在");
            }
        }
        //2. 查询对应的款式工序流
        List<RankProcessFlow> rankProcessFlows = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().eqRankId(rank.getId()).eqArticleNo(rank.getArticleNo()).build());
        if (CollUtil.isEmpty(rankProcessFlows)) {
            throw new CheckedException("找不到指定的人机排位工序流记录，请查验");
        }
        //3. 通过款式工序流获取指定的工序以及上下级工序
        RankProcessFlow processFlow = rankProcessFlows.stream().filter(i -> i.getProcessId().equals(rankStationModifyDto.getProcessId())).findFirst().orElse(null);
        if (processFlow == null) {
            throw new CheckedException("找不到指定的工序记录，请查验");
        }
        if (DisableFlag.DISABLE.getCode().equals(processFlow.getDisableFlag())) {
            throw new CheckedException("停用工序无法加入到站位下");
        }
        //5. 确认上级工序和下级工序
        Map<Integer, List<RankProcessFlow>> sortNumMap = rankProcessFlows.stream().collect(Collectors.groupingBy(RankProcessFlow::getSortNum));
        RankProcessFlow beforeProcess = null;
        RankProcessFlow nextProcess = null;
        List<RankProcessFlow> beforeProcessList = sortNumMap.get(processFlow.getSortNum() - 1);
        if (CollUtil.isNotEmpty(beforeProcessList)) {
            if (beforeProcessList.size() > 1) {
                throw new CheckedException("当前款式工序流存在顺序号重复，请重新排款式工序流");
            }
            beforeProcess = beforeProcessList.get(0);
        }
        List<RankProcessFlow> afterProcessList = sortNumMap.get(processFlow.getSortNum() + 1);
        if (CollUtil.isNotEmpty(afterProcessList)) {
            if (afterProcessList.size() > 1) {
                throw new CheckedException("当前款式工序流存在顺序号重复，请重新排款式工序流");
            }
            nextProcess = afterProcessList.get(0);
        }
        //6. 添加工序
        saveProcess(rankStationModifyDto, rank, processFlow, nextProcess, beforeProcess);
        //查询当前站位工序，重新更新标准时间，重新更新关联工序的顺序号
        List<RankStationProcess> allStationProcess = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().eqRankId(rank.getId()).eqRankStationId(rankStationModifyDto.getRankStationId()).build());
        if (CollUtil.isNotEmpty(allStationProcess)) {
            int standTimeSum = allStationProcess.stream().filter(i -> Status.ABLE.getCode().equals(i.getStatus())).mapToInt(RankStationProcess::getStandTime).filter(ObjectUtil::isNotNull).sum();
            int leadTimeSum = allStationProcess.stream().filter(i -> Status.ABLE.getCode().equals(i.getStatus())).filter(i->i.getLeadTime() != null).mapToInt(RankStationProcess::getLeadTime).sum();
            String sortNum = allStationProcess.stream().sorted(Comparator.comparingInt(RankStationProcess::getSortNum)).map(i -> String.valueOf(i.getSortNum())).collect(Collectors.joining(","));
            String connectProcessCode = allStationProcess.stream().sorted(Comparator.comparingInt(RankStationProcess::getSortNum)).map(RankStationProcess::getProcessCode).collect(Collectors.joining(","));
            biz.update(new LambdaUpdateWrapper<RankStation>().set(RankStation::getStandTime, standTimeSum)
                    .set(RankStation::getLeadTime, leadTimeSum)
                    .set(RankStation::getConnectProcessCode, connectProcessCode)
                    .set(RankStation::getConnectProcessSortNumber, sortNum)
                    .eq(RankStation::getId, rankStationModifyDto.getRankStationId()));
        }

        rankLogService.saveLog(rank.getId(), "站位(" + rankStation.getStationName() + ")添加工序", "", processFlow.getSortNum() + "-" + processFlow.getProcessName());

        return true;
    }

    /**
     * 修改站位信息
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean modifyStation(RankStationModifyDto modifyDto) {
        //1. 获取人机排位站位信息
        RankStation rankStation = biz.queryById(modifyDto.getId());
        if (rankStation == null) {
            throw new CheckedException("人机排位站位查不到对应记录，请查验");
        }

        boolean userNullFlag = false;
        boolean deviceNullFlag = false;
        if (StrUtil.isBlank(modifyDto.getStationUserId()) || StrUtil.isBlank(modifyDto.getStationUserName())) {
            userNullFlag = true;
        }
        if (StrUtil.isBlank(modifyDto.getStationDeviceId()) || StrUtil.isBlank(modifyDto.getStationDeviceName())) {
            deviceNullFlag = true;
        }
        if (userNullFlag && deviceNullFlag) {
            throw new CheckedException("需要更新的数据存在空值，请查验");
        }

        biz.update(modifyDto);
        //记录log
        if (!userNullFlag) {
            rankLogService.saveLog(rankStation.getRankId(), "站位(" + rankStation.getStationName() + ")修改人员", rankStation.getStationUserName(), modifyDto.getStationUserName());
        }
        if (!deviceNullFlag) {
            rankLogService.saveLog(rankStation.getRankId(), "站位(" + rankStation.getStationName() + ")修改设备", rankStation.getStationDeviceName(), modifyDto.getStationDeviceName());
        }
        return true;
    }

    /**
     * 复制站位
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean copyStation(RankStationModifyDto modifyDto) {
        //1. 获取拷贝站位下的所有工序
        if (CollUtil.isEmpty(modifyDto.getCopyRankStationIdList())) {
            throw new CheckedException("请选择需要拷贝的站位记录");
        }
        List<RankStationProcess> currentStationProcess = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().eqRankStationId(modifyDto.getId()).status(Status.ABLE.getCode()).build());
        if (CollUtil.isEmpty(currentStationProcess)) {
            throw new CheckedException("当前站位下无工序，请查验");
        }
        List<String> currentProcessIdList = currentStationProcess.stream().map(RankStationProcess::getProcessId).toList();
        //如果拷贝站位包含当前站位，则报错
        if (modifyDto.getCopyRankStationIdList().contains(modifyDto.getId())) {
            throw new CheckedException("拷贝的站位列表包含当前站位，请重新选择");
        }
        //1.1 拷贝的站位信息
        RankStation currentRankStation = biz.queryById(modifyDto.getId());
        //2. 查询拷贝的站位的所有信息
        List<RankStation> copyRankStationList = biz.queryList(RankStationQueryDto.builder().idList(modifyDto.getCopyRankStationIdList()).build());
        //3 查询拷贝站位下的所有工序并做成map
        List<RankStationProcess> copyStationProcess = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().rankStationIdList(modifyDto.getCopyRankStationIdList()).build());
        Map<String, List<RankStationProcess>> rankStationMap = null;
        if (CollUtil.isNotEmpty(copyStationProcess)) {
            rankStationMap = copyStationProcess.stream().collect(Collectors.groupingBy(RankStationProcess::getRankStationId));
        }
        //3. 对拷贝的站位进行校验并复制
        List<RankStationProcess> allSaveRankProcess = new ArrayList<>();
        for (RankStation rankStation : copyRankStationList) {
            //校验之前是否存在工序，并对工序重复性进行校验
            if (CollUtil.isNotEmpty(rankStationMap)) {
                List<RankStationProcess> rankStationProcesses = rankStationMap.get(rankStation.getId());
                if (CollUtil.isNotEmpty(rankStationProcesses)) {
                    for (RankStationProcess rankStationProcess : rankStationProcesses) {
                        if (currentProcessIdList.contains(rankStationProcess.getProcessId())) {
                            throw new CheckedException("站位:" + rankStation.getStationName() + ",工序:" + rankStationProcess.getProcessName() + ",和复制站位下的工序重复，请查验");
                        }
                    }
                }
            }
            //工序复制
            List<RankStationProcess> copyProcess = RankStationProcessMapper.INSTANCE.entityList2EntityList(currentStationProcess);
            for (RankStationProcess rankStationProcess : copyProcess) {
                rankStationProcess.setId(null);
                rankStationProcess.setRankStationId(rankStation.getId());
                rankStationProcess.setCreator(null);
                rankStationProcess.setCreateName(null);
                rankStationProcess.setUpdater(null);
                rankStationProcess.setUpdateName(null);
                rankStationProcess.setCreateTime(LocalDateTime.now());
                rankStationProcess.setUpdateTime(LocalDateTime.now());
            }
            allSaveRankProcess.addAll(copyProcess);
            //站位下的顺序号重新统计
            List<Integer> beforeSorNumList = new ArrayList<>();
            if (StrUtil.isNotBlank(rankStation.getConnectProcessSortNumber())) {
                beforeSorNumList = Arrays.stream(rankStation.getConnectProcessSortNumber().split(",")).map(Integer::parseInt).toList();
            }
            List<Integer> sortNumList = new ArrayList<>(copyProcess.stream().map(RankStationProcess::getSortNum).toList());
            sortNumList.addAll(beforeSorNumList);
            rankStation.setConnectProcessSortNumber(sortNumList.stream().sorted().map(String::valueOf).collect(Collectors.joining(",")));
            //站位下的标准时间重新统计
            Integer beforeStandTime = 0;
            Integer beforeLeadTime = 0;
            if (rankStation.getStandTime() != null) {
                beforeStandTime = rankStation.getStandTime();
            }
            if (rankStation.getLeadTime() != null) {
                beforeLeadTime = rankStation.getLeadTime();
            }
            rankStation.setStandTime(beforeStandTime + copyProcess.stream().mapToInt(RankStationProcess::getStandTime).sum());
            rankStation.setLeadTime(beforeLeadTime + copyProcess.stream().mapToInt(RankStationProcess::getLeadTime).sum());
        }
        rankStationProcessBiz.saveBatch(allSaveRankProcess);
        //4. 更新当前站位的标准工时
        biz.updateBatchById(copyRankStationList);

        //5. 记录log
        rankLogService.saveLog(currentRankStation.getRankId(),
                "站位(" + currentRankStation.getStationName() + ")复制到(站位:" + copyRankStationList.stream().map(RankStation::getStationName).collect(Collectors.joining(",")) + ")",
                "", "拷贝的工序:" + currentStationProcess.stream().map(RankStationProcess::getProcessName).collect(Collectors.joining(",")));

        return true;
    }

    /**
     * 修改站位状态
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean modifyStationStatus(RankStationModifyDto modifyDto) {
        //1. 查询当前站位信息
        RankStation rankStation = biz.queryById(modifyDto.getId());
        if (rankStation == null) {
            throw new CheckedException("人机排位站位查不到对应记录，请查验");
        }
        //2. 更新状态
        biz.update(new LambdaUpdateWrapper<RankStation>().set(RankStation::getStatus, modifyDto.getStatus()).eq(RankStation::getId, modifyDto.getId()));
        //3. 更新站位下的状态
        rankStationProcessBiz.update(new LambdaUpdateWrapper<RankStationProcess>().set(RankStationProcess::getStatus, modifyDto.getStatus()).eq(RankStationProcess::getRankStationId, modifyDto.getId()));
        //4. 记录LOG
        rankLogService.saveLog(rankStation.getRankId(), "站位(" + rankStation.getStationName() + ")修改站位状态", Status.getNameByCode(rankStation.getStatus()), Status.getNameByCode(modifyDto.getStatus()));
        //5. 站位停用后，在轨衣架修改目的站
        if (Status.DISABLE.getCode().equals(modifyDto.getStatus())) {
            List<DisableStationChangeParam> paramList = new ArrayList<>();
            DisableStationChangeParam param = new DisableStationChangeParam();
            param.setStationid(rankStation.getStationId());
            paramList.add(param);
            inaService.changeDestinStation(paramList);
        }
        return true;
    }

    /**
     * 添加跨线站位
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean addSpanStation(RankStationAddDto addDto) {
        //1. 查询人机排位主表信息
        Rank rank = rankBiz.queryById(addDto.getRankId());
        if (rank == null) {
            throw new CheckedException("人机排位主表查询不到对应记录，请查验");
        }
        //2. 查询产线信息
        Line line = lineBiz.queryById(addDto.getStationLineId());
        if (line == null) {
            throw new CheckedException("产线查不到对应记录，请查验");
        }
        //3. 查询站位信息
        Station station = stationBiz.queryById(addDto.getStationId());
        if (station == null) {
            throw new CheckedException("站位查不到对应记录，请查验");
        }
        //校验跨线站位重复添加问题
        List<RankStation> rankStations = biz.queryList(RankStationQueryDto.builder().eqRankId(rank.getId()).eqStationId(station.getId()).build());
        if (CollUtil.isNotEmpty(rankStations)) {
            throw new CheckedException("当前选择的跨线站位已经添加过了，请勿重复添加。");
        }

        //4. 添加站位
        saveStation(addDto, rank, station, line);
        //5. 记录Log
        rankLogService.saveLog(rank.getId(), "添加跨线站位", "", "添加产线:" + line.getLineName() + ",站位:" + station.getStationName() + ",站位操作人:" + addDto.getStationUserName());
        return true;
    }

    /**
     * 检查站位停用前，站位下的工序是否是唯一工序
     *
     * @param queryDto 查询dto
     * @return {@link Boolean}
     */
    @Override
    public String checkStationStatus(RankStationQueryDto queryDto) {
        //1. 获取站位的信息
        RankStation rankStation = biz.queryById(queryDto.getId());
        //2. 获取站位下工序的信息
        List<RankStationProcess> rankStationProcesses = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().eqRankStationId(rankStation.getId()).status(Status.ABLE.getCode()).build());
        //3. 查询站位下的工序是否存在唯一工序
        if (CollUtil.isNotEmpty(rankStationProcesses)) {
            List<String> processIdList = rankStationProcesses.stream().map(RankStationProcess::getProcessId).toList();
            //获取不是当前站位的工序主键列表
            List<RankStationProcess> processes = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().eqRankId(rankStation.getRankId()).processIdList(processIdList).neRankStationId(rankStation.getId()).status(Status.ABLE.getCode()).build());
            if (CollUtil.isNotEmpty(processes)) {
                List<String> otherStationProcessIdList = processes.stream().map(RankStationProcess::getProcessId).toList();
                List<RankStationProcess> onlyProcess = rankStationProcesses.stream().filter(i -> !otherStationProcessIdList.contains(i.getProcessId())).toList();
                if (CollUtil.isNotEmpty(onlyProcess)) {
                    return "工序:" + onlyProcess.stream().map(RankStationProcess::getProcessName).collect(Collectors.joining(",")) + " 是当前人机排位的唯一工序，当前站位请谨慎停用";
                }
            } else {
                return "工序:" + rankStationProcesses.stream().map(RankStationProcess::getProcessName).collect(Collectors.joining(",")) + " 是当前人机排位的唯一工序，当前站位请谨慎停用";
            }
        }
        return "";
    }

    /**
     * 保存站位
     *
     * @param addDto  添加dto
     * @param rank    等级
     * @param station 火车站
     * @param line    线
     */
    private void saveStation(RankStationAddDto addDto, Rank rank, Station station, Line line) {
        RankStationAddDto stationAddDto = new RankStationAddDto();
        stationAddDto.setRankId(rank.getId());
        stationAddDto.setModelId(rank.getModelId());
        stationAddDto.setModelCode(rank.getModelCode());
        stationAddDto.setArticleNo(rank.getArticleNo());
        stationAddDto.setStationId(station.getId());
        stationAddDto.setStationUserId(addDto.getStationUserId());
        stationAddDto.setStationUserName(addDto.getStationUserName());
        stationAddDto.setStationLineId(line.getId());
        stationAddDto.setStationLineName(line.getLineName());
        stationAddDto.setStatus(Status.ABLE.getCode());
        stationAddDto.setStationCode(station.getStationCode());
        stationAddDto.setStationName(station.getStationName());
        //默认设置添加的站位为跨线站位。
        stationAddDto.setSpanLineFlag(SpanLineFlag.SPAN_LINE.getCode());
        biz.add(stationAddDto);
    }

    /**
     * 保存zhan
     *
     * @param rankStationModifyDto 秩站修改dto
     * @param rank                 等级
     * @param rankProcessFlow      排序过程
     * @param nextProcess          下一个过程
     * @param beforeProcess        加工前
     */
    private void saveProcess(RankStationModifyDto rankStationModifyDto, Rank rank, RankProcessFlow rankProcessFlow, RankProcessFlow nextProcess, RankProcessFlow beforeProcess) {
        RankStationProcessAddDto processAddDto = new RankStationProcessAddDto();
        processAddDto.setRankId(rank.getId());
        processAddDto.setRankStationId(rankStationModifyDto.getRankStationId());
        processAddDto.setModelId(rank.getModelId());
        processAddDto.setModelCode(rank.getModelCode());
        processAddDto.setArticleNo(rank.getArticleNo());
        processAddDto.setProcessId(rankStationModifyDto.getProcessId());
        processAddDto.setProcessCode(rankProcessFlow.getProcessCode());
        processAddDto.setProcessName(rankProcessFlow.getProcessName());
        processAddDto.setLineType(rankProcessFlow.getLineType().intValue());
        processAddDto.setSortNum(rankProcessFlow.getSortNum());
        processAddDto.setStandTime(rankProcessFlow.getStandTime());
        processAddDto.setLeadTime(rankProcessFlow.getLeadTime());
        processAddDto.setStatus(Status.ABLE.getCode());
        if (nextProcess != null) {
            processAddDto.setNextProcessId(nextProcess.getProcessId());
            processAddDto.setNextProcessCode(nextProcess.getProcessCode());
        }
        if (beforeProcess != null) {
            processAddDto.setBeforeProcessId(beforeProcess.getProcessId());
            processAddDto.setBeforeProcessCode(beforeProcess.getProcessCode());
        }
        rankStationProcessBiz.add(processAddDto);
    }


    /**
     * @describe 人机排位站位视图
     * @author sxm
     * @date 2024/1/29 16:01
     **//*
    @Override
    public List<RankStationByProcessFlowGetVo> rankStationView(RankStationQueryDto queryDto) {
        queryDto.setSortColumn("+sortNum");
        List<RankStation> rankStations = biz.queryList(queryDto);
        if (CollUtil.isEmpty(rankStations)) {
            return null;
        }
        List<RankStationProcess> rankStationProcessList = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().rankId(queryDto.getRankId()).build());
        if (CollUtil.isEmpty(rankStationProcessList)) {
            throw new ServiceException("站位下无工序");
        }
        // 吊挂站位map
        Map<String, Station> stationMap = new HashMap<>();
        if (CollUtil.isNotEmpty(rankStations)) {
            List<String> stationIdList = rankStations.stream().map(RankStation::getStationId).collect(Collectors.toList());
            // 吊挂站位表
            List<Station> stationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(stationIdList).build());
            if (CollUtil.isNotEmpty(stationList)) {
                stationMap = stationList.stream().collect(Collectors.toMap(Station::getId, Function.identity()));
            }
        }

        Map<String, List<RankStationProcess>> rankStationProcessMap = rankStationProcessList.stream().collect(Collectors.groupingBy(RankStationProcess::getRankStationId));

        List<RankStationByProcessFlowGetVo> voList = new ArrayList<>();
        for (RankStation rankStation : rankStations) {
            RankStationByProcessFlowGetVo vo = new RankStationByProcessFlowGetVo();
            vo.setId(IdUtil.nanoId());
            vo.setStationId(rankStation.getStationId());
            vo.setStationCode(rankStation.getStationCode());
            vo.setStationName(rankStation.getStationName());
            // 工序名称以及工序的顺序号
            if (rankStationProcessMap.containsKey(rankStation.getId())) {
                List<RankStationProcess> rankStationProcesses = rankStationProcessMap.get(rankStation.getId());
                String processStr = rankStationProcesses.stream().map(RankStationProcess::getProcessName).collect(Collectors.joining(","));
                int minSortNum = rankStationProcesses.stream().mapToInt(RankStationProcess::getSortNum).min().orElse(0);
                vo.setProcessName(processStr);
                vo.setSortNum(minSortNum);
            }
            // 吊挂站位
            if (stationMap.containsKey(rankStation.getStationId())) {
                Station station = stationMap.get(rankStation.getStationId());
                vo.setStationStatus(station.getStationStatus());
                vo.setStationStatusName(station.getStationStatusName());
                vo.setMaxVolume(station.getMaxVolume());
                vo.setOnTransitVolume(station.getOnTransitVolume());
                vo.setOnTrackVolume(station.getOnTrackVolume());
                vo.setCurrentVolume(station.getCurrentVolume());
            }
            voList.add(vo);
        }

        if (CollUtil.isEmpty(voList)) {
            return null;
        }

        // 过滤没有分配工序的站位
        voList = voList.stream().filter(item -> StrUtil.isNotBlank(item.getProcessName())).collect(Collectors.toList());
        // 通过工序名称分组
        Map<String, List<RankStationByProcessFlowGetVo>> map = voList.stream().collect(Collectors.groupingBy(RankStationByProcessFlowGetVo::getProcessName));

        List<RankStationByProcessFlowGetVo> responseVoList = new ArrayList<>();
        map.forEach((processStr, list) -> {
            // 工序的角度出发，这些工序只有对应的一个站位
            if (list.size() == 1) {
                responseVoList.add(list.iterator().next());
            } else {
                // 对应多个站位则将这些站位放置在substationList中
                RankStationByProcessFlowGetVo vo = new RankStationByProcessFlowGetVo();
                vo.setProcessName(processStr);
                vo.setId(IdUtil.nanoId());
                vo.setSortNum(list.iterator().next().getSortNum());
                vo.setSubstationList(list);
                responseVoList.add(vo);
            }
        });
        // 按站位顺序号进行升序
        Comparator<RankStationByProcessFlowGetVo> comparator = Comparator.comparingInt(RankStationByProcessFlowGetVo::getSortNum);
        Collections.sort(responseVoList, comparator);
        return responseVoList;
    }*/

    /**
     * @describe 人机排位站位视图（新格式）
     * @author sxm
     * @date 2024/1/29 16:01
     **/
    @Override
    public List<RankStationByProcessFlowGetVo> rankStationView(String rankId) {
        // 该排位下站位
        List<RankStation> rankStations = biz.queryList(RankStationQueryDto.builder().eqRankId(rankId).build());
        if (CollUtil.isEmpty(rankStations)) {
            return null;
        }
        List<String> stationIdList = rankStations.stream().map(RankStation::getStationId).collect(Collectors.toList());
        // 吊挂站位表
        Map<String, Station> stationMap = new HashMap<>();
        List<Station> stationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(stationIdList).build());
        if (CollUtil.isNotEmpty(stationList)) {
            stationMap = stationList.stream().collect(Collectors.toMap(Station::getId, Function.identity()));
        }

        List<RankStationProcess> rankStationProcessList = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().rankId(rankId).build());
        if (CollUtil.isEmpty(rankStationProcessList)) {
            throw new ServiceException("站位下无工序");
        }
        List<RankStationByProcessFlowGetVo> voList = new ArrayList<>();
        Map<String, List<RankStationProcess>> rankStationProcessMap = rankStationProcessList.stream().collect(Collectors.groupingBy(RankStationProcess::getProcessId));
        // 组装返回数据
        Map<String, Station> finalStationMap = stationMap;
        List<RankStationByProcessFlowGetVo> finalVoList = voList;
        rankStationProcessMap.forEach((processId, list) -> {
            RankStationProcess process = list.iterator().next();
            RankStationByProcessFlowGetVo outerVo = new RankStationByProcessFlowGetVo();
            outerVo.setId(IdUtil.nanoId());
            outerVo.setProcessName(process.getProcessName());
            outerVo.setSortNum(process.getSortNum());
            List<String> thisStationIdList = list.stream().map(RankStationProcess::getRankStationId).distinct().toList();
            List<RankStation> thisStationList = rankStations.stream().filter(item -> thisStationIdList.contains(item.getId())).collect(Collectors.toList());

            List<RankStationByProcessFlowGetVo> innerVoList = new ArrayList<>();
            for (RankStation rankStation : thisStationList) {
                RankStationByProcessFlowGetVo innerVo = new RankStationByProcessFlowGetVo();
                innerVo.setId(IdUtil.nanoId());
                innerVo.setStationCode(rankStation.getStationCode());
                innerVo.setStationName(rankStation.getStationName());
                // 吊挂站位
                if (finalStationMap.containsKey(rankStation.getStationId())) {
                    Station station = finalStationMap.get(rankStation.getStationId());
                    innerVo.setStationStatus(station.getStationStatus());
                    innerVo.setStationStatusName(station.getStationStatusName());
                    innerVo.setMaxVolume(station.getMaxVolume());
                    innerVo.setOnTransitVolume(station.getOnTransitVolume());
                    innerVo.setOnTrackVolume(station.getOnTrackVolume());
                    innerVo.setCurrentVolume(station.getCurrentVolume());
                    innerVo.setDisplayStatus(station.getDisplayStatus());
                }
                //隐藏的站位不显示
                if (!Boolean.FALSE.equals(innerVo.getDisplayStatus())) {
                    innerVoList.add(innerVo);
                }
            }
            outerVo.setSubstationList(innerVoList);
            finalVoList.add(outerVo);
        });

        if (CollUtil.isEmpty(voList)) {
            return null;
        }

        // 按站位顺序号进行升序
        Comparator<RankStationByProcessFlowGetVo> comparator = Comparator.comparingInt(RankStationByProcessFlowGetVo::getSortNum);
        Collections.sort(voList, comparator);
        return voList;
    }

    /**
     * 修复人机排位站位下关联字段的历史数据
     *
     * @return {@link Boolean}
     */
    @Override
    public Boolean fixData(RankStationQueryDto rankStationQueryDto) {
        //获取站位下顺序号有值，新增字段无值的数据
        List<RankStation> rankStations = biz.queryList(RankStationQueryDto.builder()
                .eqRankId(rankStationQueryDto.getRankId())
                .rankIdList(rankStationQueryDto.getRankIdList())
                .fixData(Boolean.TRUE).build());
        if (CollUtil.isEmpty(rankStations)) {
            return Boolean.TRUE;
        }
        //获取所有关联人机排位的工序流
        List<String> rankIdList = rankStations.stream().map(RankStation::getRankId).filter(StrUtil::isNotBlank).distinct().toList();
        Map<String, List<RankProcessFlow>> processMap = null;
        if (CollUtil.isNotEmpty(rankIdList)) {
            List<RankProcessFlow> processList = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().rankIdList(rankIdList).build());
            if (CollUtil.isNotEmpty(processList)) {
                processMap = processList.stream().collect(Collectors.groupingBy(RankProcessFlow::getRankId));
            }
        }
        List<RankStation> updateList = new ArrayList<>();
        Map<String, List<RankProcessFlow>> finalProcessMap = processMap;
        rankStations.stream().collect(Collectors.groupingBy(RankStation::getRankId)).forEach((rankId, stationList) -> {
            Map<Integer, String> tmpProcessMap = null;
            if (CollUtil.isNotEmpty(finalProcessMap)) {
                List<RankProcessFlow> tmpProcessList = finalProcessMap.get(rankId);
                if (CollUtil.isNotEmpty(tmpProcessList)) {
                    tmpProcessMap = tmpProcessList.stream().collect(Collectors.toMap(RankProcessFlow::getSortNum, RankProcessFlow::getProcessCode));
                }
            }
            if (CollUtil.isNotEmpty(tmpProcessMap)) {
                for (RankStation rankStation : stationList) {
                    List<String> tmpProcessCodeList = new ArrayList<>();
                    for (String tmpSortNum : rankStation.getConnectProcessSortNumber().split(",")) {
                        tmpProcessCodeList.add(tmpProcessMap.get(Integer.valueOf(tmpSortNum)));
                    }
                    if (CollUtil.isNotEmpty(tmpProcessCodeList)) {
                        rankStation.setConnectProcessCode(String.join(",", tmpProcessCodeList));
                        updateList.add(rankStation);
                    }
                }
            }
        });
        if (CollUtil.isNotEmpty(updateList)) {
            return biz.updateBatchById(updateList);
        }
        return Boolean.TRUE;
    }

    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<RankStationViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            //获得站位工序的键值对
            List<String> idList = viewDtoList.stream().map(RankStationViewDto::getId).toList();
            Map<String, List<RankStationProcess>> processMap = null;
            if (CollUtil.isNotEmpty(idList)) {
                List<RankStationProcess> processList = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().rankStationIdList(idList).build());
                if (CollUtil.isNotEmpty(processList)) {
                    processMap = processList.stream().collect(Collectors.groupingBy(RankStationProcess::getRankStationId));
                }
            }
            Map<String, Station> stationIdMap = null;
            List<String> stationIdList = viewDtoList.stream().map(RankStationViewDto::getStationId).distinct().toList();
            List<Station> stationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(stationIdList).build());
            if (CollUtil.isNotEmpty(stationList)) {
                stationIdMap = stationList.stream().collect(Collectors.toMap(Station::getId, Function.identity()));
            }


            for (RankStationViewDto rankStationViewDto : viewDtoList) {
                if (CollUtil.isNotEmpty(processMap)) {
                    List<RankStationProcess> rankStationProcesses = processMap.get(rankStationViewDto.getId());
                    if (CollUtil.isNotEmpty(rankStationProcesses)) {
                        List<RankStationProcessViewDto> processViewDtoList = RankStationProcessMapper.INSTANCE.entityList2ViewDtoList(rankStationProcesses);
                        rankStationViewDto.setStationProcessList(processViewDtoList);
                        rankStationViewDto.setStandTime(rankStationProcesses.stream().filter(i -> i.getStandTime() != null).mapToInt(RankStationProcess::getStandTime).sum());
                    }
                }

                //满站、状态、在轨数
                if (CollUtil.isNotEmpty(stationIdMap)) {
                    Station station = stationIdMap.get(rankStationViewDto.getStationId());
                    if (ObjectUtil.isNotEmpty(station)) {
                        rankStationViewDto.setStationStatus(station.getStationStatus());
                        rankStationViewDto.setMaxVolume(station.getMaxVolume());
                        rankStationViewDto.setOnTrackVolume(station.getOnTrackVolume());
                        rankStationViewDto.setCurrentVolume(station.getCurrentVolume());
                        rankStationViewDto.setOnTransitVolume(station.getOnTransitVolume());
                        rankStationViewDto.setDisplayStatus(station.getDisplayStatus());
                    }

                }
            }
        }
    }
}
