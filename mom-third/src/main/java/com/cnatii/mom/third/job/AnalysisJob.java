package com.cnatii.mom.third.job;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.enums.hanger.RankStatus;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.hanger.client.RankClient;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import com.cnatii.mom.common.product.client.ModelAnalysisClient;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisViewDto;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

/**
 * 工序分析定时任务 ---->   废弃掉了，因为后面写了一个类似的，安装货号来的
 *
 * @author WangY
 * @date 2024/10/23
 */
@Component
@Slf4j
public class AnalysisJob {

    @Resource
    private RankClient rankClient;

    @Resource
    private ModelAnalysisClient modelAnalysisClient;

    @XxlJob("initBuildWagesHandleJob")
    public void initBuildWagesHandleJob(){
        LocalDate queryDate = LocalDate.now().minusDays(3);
        //查询对应的人机排位记录
        List<RankViewDto> rankList = rankClient.queryList(RankQueryDto.builder().status(RankStatus.IN_PRODUCTION.getCode())
                .endProductDate(queryDate).build());
        if (CollUtil.isEmpty(rankList)) {
            XxlJobHelper.log("没有查询到对应进入人机生产中的记录。无需生成对应的工价创建的任务");
            return;
        }
        List<String> modelIdList = rankList.stream().map(RankViewDto::getModelId).distinct().toList();
        //获取以上款对应的工价创建的记录
        List<ModelAnalysisViewDto> analysisList = modelAnalysisClient.queryList(ModelAnalysisQueryDto.builder().modelIdList(modelIdList).stage(AnalysisStage.WAGES_CREATE.getCode()).build());
        if (CollUtil.isNotEmpty(analysisList)) {
            List<String> analysisModelIdList = analysisList.stream().map(ModelAnalysisViewDto::getModelId).distinct().toList();
            modelIdList = modelIdList.stream().filter(modelId -> !analysisModelIdList.contains(modelId)).toList();
        }
        if (CollUtil.isEmpty(modelIdList)) {
            XxlJobHelper.log("没有查询到对应未生成工价创建的记录。无需生成对应的工价创建的任务");
            return ;
        }
        modelAnalysisClient.batchInitExamine(ModelAnalysisModifyDto.builder().modelIdList(modelIdList).build());
    }
}
