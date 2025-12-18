package com.cnatii.mom.hanger.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.hanger.dto.add.RankLogBatchAddDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationQueryDto;
import com.cnatii.mom.hanger.biz.RankStationBiz;
import com.cnatii.mom.hanger.biz.RankStationProcessBiz;
import com.cnatii.mom.hanger.entity.RankStation;
import com.cnatii.mom.hanger.entity.RankStationProcess;
import com.cnatii.mom.hanger.service.RankLogService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author admin
 */
@RestController
@Slf4j
@RequestMapping("/remote/hanger_rank_station_process")
public class RankStationProcessRemote {

    @Resource
    private RankStationProcessBiz rankStationProcessBiz;

    @Resource
    private RankLogService rankLogService;

    @Resource
    private RankStationBiz rankStationBiz;

    /**
     * 删除指定记录
     *
     * @param queryDto 查询dto
     */
    @PostMapping("/remove")
    public void remove(@RequestBody RankStationProcessQueryDto queryDto){
        List<RankStationProcess> stationProcessList = rankStationProcessBiz.queryList(queryDto);
        if (CollUtil.isNotEmpty(stationProcessList)) {
            List<String> stationProcessIdList = stationProcessList.stream().map(RankStationProcess::getId).toList();
            rankStationProcessBiz.removeBatchByIds(stationProcessIdList);
            //重新查询修改后的人机排位站位工序信息，并分组更新
            List<String> rankStationIdList = stationProcessList.stream().map(RankStationProcess::getRankStationId).distinct().toList();
            List<RankStationProcess> afterRankStationProcess = rankStationProcessBiz.queryList(RankStationProcessQueryDto.builder().rankStationIdList(rankStationIdList).build());
            Map<String, List<RankStationProcess>> afterRankStationProcessMap = null;
            if (CollUtil.isNotEmpty(afterRankStationProcess)) {
                afterRankStationProcessMap = afterRankStationProcess.stream().collect(Collectors.groupingBy(RankStationProcess::getRankStationId));
            }
            //站位映射键值对
            Map<String, RankStation> rankStationMap = null;
            if (CollUtil.isNotEmpty(rankStationIdList)) {
                List<RankStation> rankStationList = rankStationBiz.queryList(RankStationQueryDto.builder().idList(rankStationIdList).build());
                if (CollUtil.isNotEmpty(rankStationList)) {
                    rankStationMap = rankStationList.stream().collect(Collectors.toMap(RankStation::getId, Function.identity()));
                }
            }
            //记录人机排位日志, 并更新冗余字段
            List<RankStation> modifyRankStationList = new ArrayList<>();
            List<RankLogBatchAddDto> batchAddDtoList = new ArrayList<>();
            Map<String, RankStation> finalRankStationMap = rankStationMap;
            Map<String, List<RankStationProcess>> finalAfterRankStationProcessMap = afterRankStationProcessMap;
            stationProcessList.stream().collect(Collectors.groupingBy(RankStationProcess::getRankId)).forEach((rankId, allProcessList)->{
                allProcessList.stream().collect(Collectors.groupingBy(RankStationProcess::getRankStationId)).forEach((rankStationId, tmpStationProcessList)->{
                    if (CollUtil.isNotEmpty(finalRankStationMap) && finalRankStationMap.containsKey(rankStationId)) {
                        RankStation rankStation = finalRankStationMap.get(rankStationId);
                        if (CollUtil.isNotEmpty(finalAfterRankStationProcessMap) && finalAfterRankStationProcessMap.containsKey(rankStationId)) {
                            List<RankStationProcess> tmpAfterStationProcess = finalAfterRankStationProcessMap.get(rankStationId);
                            rankStation.setConnectProcessSortNumber(tmpAfterStationProcess.stream().filter(i->i.getSortNum() != null).sorted(Comparator.comparing(RankStationProcess::getSortNum)).map(i->String.valueOf(i.getSortNum())).collect(Collectors.joining(",")));
                            rankStation.setConnectProcessCode(tmpAfterStationProcess.stream().filter(i->i.getSortNum() != null).sorted(Comparator.comparing(RankStationProcess::getSortNum)).map(i->String.valueOf(i.getProcessCode())).collect(Collectors.joining(",")));
                            modifyRankStationList.add(rankStation);
                        }
                        RankLogBatchAddDto tmpAdd = new RankLogBatchAddDto();
                        tmpAdd.setRankId(rankId);
                        tmpAdd.setChangeField("工序分析删除工序，关联删除站位("+rankStation.getStationName()+")下工序");
                        tmpAdd.setChangeAfter(tmpStationProcessList.stream().map(i->i.getProcessCode() + "("+i.getProcessName()+")").collect(Collectors.joining(",")));
                        batchAddDtoList.add(tmpAdd);
                    }

                });
            });
            //更新冗余字段
            if (CollUtil.isNotEmpty(modifyRankStationList)) {
                rankStationBiz.updateBatchById(modifyRankStationList);
            }
            //更新日志
            if (CollUtil.isNotEmpty(batchAddDtoList)) {
                rankLogService.batchSaveLog(batchAddDtoList);
            }
        }
    }
}
