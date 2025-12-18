package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.hanger.Status;
import com.cnatii.mom.common.hanger.dto.modify.RankStationProcessModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationProcessQueryDto;
import com.cnatii.mom.hanger.biz.RankStationBiz;
import com.cnatii.mom.hanger.biz.RankStationProcessBiz;
import com.cnatii.mom.hanger.entity.RankStation;
import com.cnatii.mom.hanger.entity.RankStationProcess;
import com.cnatii.mom.hanger.ina.service.InaService;
import com.cnatii.mom.hanger.ina.vo.DisableStationChangeParam;
import com.cnatii.mom.hanger.service.RankLogService;
import com.cnatii.mom.hanger.service.RankStationProcessService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.stream.Collectors;

/**
 * <p>
 * 人机排位站位工序表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Service
public class RankStationProcessServiceImpl implements RankStationProcessService {

    @Resource
    private RankStationProcessBiz rankStationProcessBiz;

    @Resource
    private RankStationBiz rankStationBiz;

    @Resource
    private RankLogService rankLogService;

    @Resource
    private InaService inaService;

    /**
     * 修改站位工序状态
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean modifyProcessStatus(RankStationProcessModifyDto modifyDto) {
        //1. 查询当前站位工序信息
        RankStationProcess rankStationProcess = rankStationProcessBiz.queryById(modifyDto.getId());
        if (rankStationProcess == null) {
            throw new CheckedException("查询不到指定的站位工序，请查验");
        }
        //2. 查询当前站位信息
        RankStation rankStation = rankStationBiz.queryById(rankStationProcess.getRankStationId());
        if (rankStation == null) {
            throw new CheckedException("当前站位信息存在异常，请查验");
        }
        //3. 更新数据
        rankStationProcessBiz.update(modifyDto);
        // 4. 记录log
        rankLogService.saveLog(rankStation.getRankId(), "站位(" + rankStation.getStationName() + ")-工序(" + rankStationProcess.getSortNum() + rankStationProcess.getProcessName() + ")修改状态", Status.getNameByCode(rankStationProcess.getStatus()), Status.getNameByCode(modifyDto.getStatus()));
        //5. 修改当前工序在轨衣架目的站
        if (Status.DISABLE.getCode().equals(modifyDto.getStatus())) {
            List<DisableStationChangeParam> paramList = new ArrayList<>();
            DisableStationChangeParam param = new DisableStationChangeParam();
            param.setStationid(rankStation.getStationId());
            param.setOprnsortnumlist(ListUtil.toList(rankStationProcess.getProcessCode()));
            paramList.add(param);
            inaService.changeDestinStation(paramList);
        }
        return true;
    }

    /**
     * 检查是否为最后一道工序
     *
     * @param queryDto 查询dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean checkFinalProcess(RankStationProcessQueryDto queryDto) {
        //1. 获取当前站位下工序的信息
        RankStationProcess rankStationProcess = rankStationProcessBiz.queryById(queryDto.getId());
        if (rankStationProcess == null) {
            throw new CheckedException("查询不到指定的站位工序，请查验");
        }
        //2. 校验其他站位下是否存在同工序
        List<RankStationProcess> rankStationProcesses = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().neId(queryDto.getId())
                .eqProcessId(rankStationProcess.getProcessId()).eqRankId(rankStationProcess.getRankId()).build());
        if (CollUtil.isNotEmpty(rankStationProcesses)) {
            return false;
        }
        return true;
    }

    /**
     * 检查是否为最后一道工序停用
     *
     * @param queryDto 查询dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean checkFinalStopProcess(RankStationProcessQueryDto queryDto) {
        //1. 获取当前站位下的工序信息
        RankStationProcess rankStationProcess = rankStationProcessBiz.queryById(queryDto.getId());
        //2. 校验其他站位下是否存在有效的同工序
        List<RankStationProcess> rankStationProcesses = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().neId(queryDto.getId())
                .eqProcessId(rankStationProcess.getProcessId()).eqRankId(rankStationProcess.getRankId()).status(Status.ABLE.getCode()).build());
        if (CollUtil.isNotEmpty(rankStationProcesses)) {
            return false;
        }
        return true;
    }

    /**
     * 站位工序删除接口
     *
     * @param removeDto 删除dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean removeProcess(RankStationProcessModifyDto removeDto) {
        //1. 查询当前站位工序信息
        RankStationProcess rankStationProcess = rankStationProcessBiz.queryById(removeDto.getId());
        if (rankStationProcess == null) {
            throw new CheckedException("查询不到指定的站位工序，请查验");
        }
        //2. 查询当前站位信息
        RankStation rankStation = rankStationBiz.queryById(rankStationProcess.getRankStationId());
        if (rankStation == null) {
            throw new CheckedException("当前站位信息存在异常，请查验");
        }
        //3. 删除数据
        rankStationProcessBiz.delete(removeDto.getId());
        //3.1 查询当前站位下的所有工序，更新关联顺序号以及标准时间
        if (StrUtil.isNotBlank(rankStation.getConnectProcessSortNumber())) {
            List<RankStationProcess> rankStationProcesses = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().eqRankStationId(rankStation.getId()).build());
            rankStation.setConnectProcessSortNumber(rankStationProcesses.stream().sorted(Comparator.comparingInt(RankStationProcess::getSortNum)).map(i -> String.valueOf(i.getSortNum())).collect(Collectors.joining(",")));
            rankStation.setConnectProcessCode(rankStationProcesses.stream().sorted(Comparator.comparingInt(RankStationProcess::getSortNum)).map(RankStationProcess::getProcessCode).collect(Collectors.joining(",")));
            rankStation.setStandTime(rankStationProcesses.stream().filter(i->i.getStandTime() != null).mapToInt(RankStationProcess::getStandTime).sum());
            rankStation.setLeadTime(rankStationProcesses.stream().filter(i->i.getLeadTime() != null).mapToInt(RankStationProcess::getLeadTime).sum());
            rankStationBiz.updateById(rankStation);
        }
        //4. 记录LOG
        rankLogService.saveLog(rankStation.getRankId(), "站位(" + rankStation.getStationName() + ")删除工序", "", "工序(" + rankStationProcess.getSortNum() + rankStationProcess.getProcessName() + ")删除");
        //5. 修改当前工序在轨衣架目的站
        List<DisableStationChangeParam> paramList = new ArrayList<>();
        DisableStationChangeParam param = new DisableStationChangeParam();
        param.setStationid(rankStation.getStationId());
        param.setOprnsortnumlist(ListUtil.toList(rankStationProcess.getProcessCode()));
        paramList.add(param);
        inaService.changeDestinStation(paramList);

        return true;
    }

    /**
     * 站位工序清空
     *
     * @param removeDto 删除dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean clearProcess(RankStationProcessModifyDto removeDto) {
        //1. 查询当前站位信息
        RankStation rankStation = rankStationBiz.queryById(removeDto.getRankStationId());
        if (rankStation == null) {
            throw new CheckedException("当前站位信息存在异常，请查验");
        }
        //2. 查询当前站位下工序信息
        List<RankStationProcess> processList = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().eqRankStationId(removeDto.getRankStationId()).build());
        if (CollUtil.isEmpty(processList)) {
            throw new CheckedException("当前站位下无工序，请查验");
        }
        //3. 清空工序
        rankStationProcessBiz.remove(new LambdaQueryWrapper<RankStationProcess>().eq(RankStationProcess::getRankStationId, removeDto.getRankStationId()));
        //4. 修改当前站位的标准时间以及站位下的工序顺序号。
        rankStationBiz.update(new LambdaUpdateWrapper<RankStation>().set(RankStation::getStandTime, 0)
                .set(RankStation::getLeadTime, 0)
                .set(RankStation::getConnectProcessSortNumber, null).set(RankStation::getConnectProcessCode, null).eq(RankStation::getId, rankStation.getId()));
        //5. 记录log
        String clearProcessStr = processList.stream().map(i -> i.getSortNum() + "-" + i.getProcessName()).collect(Collectors.joining(","));
        rankLogService.saveLog(rankStation.getRankId(), "站位(" + rankStation.getStationName() + ")清空工序", "", "工序(" + clearProcessStr + ")清空");
        //6. 修改当前工序在轨衣架目的站
        List<DisableStationChangeParam> paramList = new ArrayList<>();
        DisableStationChangeParam param = new DisableStationChangeParam();
        param.setStationid(rankStation.getStationId());
        param.setOprnsortnumlist(processList.stream().map(RankStationProcess::getProcessCode).toList());
        paramList.add(param);
        inaService.changeDestinStation(paramList);
        return true;
    }
}
