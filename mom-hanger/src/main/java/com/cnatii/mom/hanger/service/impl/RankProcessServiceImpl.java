package com.cnatii.mom.hanger.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.hanger.LineType;
import com.cnatii.mom.common.hanger.dto.add.RankProcessAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessQueryDto;
import com.cnatii.mom.hanger.biz.ProcessFlowBiz;
import com.cnatii.mom.hanger.biz.RankBiz;
import com.cnatii.mom.hanger.biz.RankProcessBiz;
import com.cnatii.mom.hanger.biz.RankStationProcessBiz;
import com.cnatii.mom.hanger.entity.ProcessFlow;
import com.cnatii.mom.hanger.entity.Rank;
import com.cnatii.mom.hanger.entity.RankProcess;
import com.cnatii.mom.hanger.entity.RankStationProcess;
import com.cnatii.mom.hanger.service.RankLogService;
import com.cnatii.mom.hanger.service.RankProcessService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 人机排位工序表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Service
@Slf4j
public class RankProcessServiceImpl implements RankProcessService {

    @Resource
    private RankProcessBiz rankProcessBiz;

    @Resource
    private RankBiz rankBiz;

    @Resource
    private ProcessFlowBiz processFlowBiz;

    @Resource
    private RankStationProcessBiz rankStationProcessBiz;

    @Resource
    private RankLogService rankLogService;

    /**
     * 修改人机排位工序线内线外类型
     *
     * @param rankProcessModifyDto 排序过程修改dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean changeLineType(RankProcessModifyDto rankProcessModifyDto) {
        //1. 查询人机排位主表数据
        Rank rank = rankBiz.queryById(rankProcessModifyDto.getRankId());
        if (rank == null) {
            throw new CheckedException("人机排位主键异常，找不到对应数据, 请查验");
        }
        //2. 查询款式工序流
        ProcessFlow processFlow = processFlowBiz.queryByModel(ProcessFlowQueryDto.builder().eqProcessId(rankProcessModifyDto.getProcessId()).eqModelId(rank.getModelId()).articleNo(rank.getArticleNo()).build());
        if (processFlow == null) {
            throw new CheckedException("当前款式工序流没有对应工序，请查验");
        }
        //3. 查询人机排位工序表数据，如果为空则添加，如果不为空，则做更新
        RankProcess rankProcess = rankProcessBiz.queryByModel(RankProcessQueryDto.builder().eqRankId(rank.getId()).eqProcessId(rankProcessModifyDto.getProcessId()).build());
        if (rankProcess == null) {
            rankProcessBiz.add(getRankProcessAddDto(rankProcessModifyDto, rank, processFlow));
        }else {
            rankProcessBiz.update(new LambdaUpdateWrapper<RankProcess>().set(RankProcess::getLineType, rankProcessModifyDto.getLineType()).eq(RankProcess::getId, rankProcess.getId()));
        }
        //4. 更新站位工序下所有当前工序的产线类型
        rankStationProcessBiz.update(new LambdaUpdateWrapper<RankStationProcess>().set(RankStationProcess::getLineType, rankProcessModifyDto.getLineType())
                .eq(RankStationProcess::getRankId, rank.getId()).eq(RankStationProcess::getProcessId, processFlow.getProcessId()));

        rankLogService.saveLog(rank.getId(), "工序("+processFlow.getProcessName()+")修改站位类型", LineType.getNameByCode(processFlow.getLineType()),LineType.getNameByCode(rankProcessModifyDto.getLineType()));

        return true;
    }


    private static RankProcessAddDto getRankProcessAddDto(RankProcessModifyDto rankProcessModifyDto, Rank rank, ProcessFlow processFlow) {
        RankProcessAddDto addDto = new RankProcessAddDto();
        addDto.setModelId(rank.getModelId());
        addDto.setModelCode(rank.getModelCode());
        addDto.setArticleNo(rank.getArticleNo());
        addDto.setRankId(rank.getId());
        addDto.setProcessId(processFlow.getProcessId());
        addDto.setProcessName(processFlow.getProcessName());
        addDto.setProcessStandTime(processFlow.getStandTime());
        addDto.setLineType(rankProcessModifyDto.getLineType());
        return addDto;
    }




}
