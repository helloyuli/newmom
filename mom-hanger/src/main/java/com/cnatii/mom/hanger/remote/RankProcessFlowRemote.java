package com.cnatii.mom.hanger.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.hanger.dto.add.RankLogBatchAddDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.cnatii.mom.hanger.biz.DispatchBiz;
import com.cnatii.mom.hanger.biz.RankProcessFlowBiz;
import com.cnatii.mom.hanger.entity.RankProcessFlow;
import com.cnatii.mom.hanger.service.RankLogService;
import com.cnatii.mom.hanger.service.RankProcessFlowService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author admin
 */
@RestController
@Slf4j
@RequestMapping("/remote/rankProcessFlow")
public class RankProcessFlowRemote {

    @Resource
    private RankProcessFlowService processFlowService;

    @Resource
    private RankProcessFlowBiz rankProcessFlowBiz;

    @Resource
    private RankLogService  rankLogService;

    @Resource
    private DispatchBiz dispatchBiz;

    /**
     * 查询人机排位工序流列表（不分页）
     *
     * @param queryDto 查询人机排位工序流vo
     * @return 人机排位工序流列表
     */
    @PostMapping("/queryList")
    public List<RankProcessFlowViewDto> queryList(@RequestBody RankProcessFlowQueryDto queryDto) {
        return processFlowService.queryList(queryDto);
    }


    /**
     * 查询人机排位工序流列表（分页）
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link RankProcessFlowViewDto }>
     */
    @PostMapping("/queryPage")
    public PageInfo<RankProcessFlowViewDto> queryPage(@RequestBody RankProcessFlowQueryDto queryDto){
        return processFlowService.queryPage(queryDto);
    }

    /**
     * 删除指定记录
     *
     * @param queryDto 查询dto
     */
    @PostMapping("/remove")
    public void remove(@RequestBody RankProcessFlowQueryDto queryDto){
        List<RankProcessFlow> flowList = rankProcessFlowBiz.queryList(queryDto);
        if (CollUtil.isNotEmpty(flowList)) {
            List<String> removeIdList = flowList.stream().map(RankProcessFlow::getId).toList();
            rankProcessFlowBiz.removeBatchByIds(removeIdList);
            //记录人机排位日志
            List<RankLogBatchAddDto> batchList = new ArrayList<>();
            flowList.stream().collect(Collectors.groupingBy(RankProcessFlow::getRankId)).forEach((rankId, processList)->{
                RankLogBatchAddDto tmpAdd = new RankLogBatchAddDto();
                tmpAdd.setRankId(rankId);
                tmpAdd.setChangeField("工序分析同步删除工序流工序");
                tmpAdd.setChangeAfter(processList.stream().map(i->i.getProcessCode() + "("+i.getProcessName()+")").collect(Collectors.joining(",")));
                batchList.add(tmpAdd);
            });
            rankLogService.batchSaveLog(batchList);
        }
    }

    /**
     * 查询派工详细信息
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DispatchViewDto }>
     */
    @PostMapping("/queryDispatchList")
    public List<DispatchViewDto> queryDispatchList(@RequestBody DispatchQueryDto queryDto){
        return dispatchBiz.queryReportList(queryDto);
    }
}
