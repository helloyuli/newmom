package com.cnatii.mom.third.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.enums.hanger.DispatchStatus;
import com.cnatii.mom.common.enums.hanger.RankStatus;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.enums.product.AnalysisStatus;
import com.cnatii.mom.common.hanger.client.HangerDispatchClient;
import com.cnatii.mom.common.hanger.client.RankClient;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import com.cnatii.mom.common.product.client.ModelAnalysisClient;
import com.cnatii.mom.common.product.client.ModelAnalysisOperateAuditClient;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisModifyDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisOperateAuditModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisOperateAuditQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisOperateAuditViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisViewDto;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 工序任务
 * @author hcy
 * @date 2025/05/09
 */
@Component
public class ProcessJob {

    @Resource
    private ModelAnalysisClient modelAnalysisClient;
    @Resource
    private RankClient rankClient;
    @Resource
    private HangerDispatchClient hangerDispatchClient;
    @Resource
    private ModelAnalysisOperateAuditClient modelAnalysisOperateAuditClient;

    /**
     * 同步更新工序编排状态为审核通过
     */
    @XxlJob("syncUpdateProcessArrangeStatus")
    public void syncUpdateProcessArrangeStatus() {

        XxlJobHelper.log("同步更新工序编排状态为审核通过");
        //获取定时任务时间
        LocalDate countDate = getCountDate();
        //转换localDateTime (小于3天才统计)
        LocalDateTime localDateTime = countDate.atStartOfDay();
        //查询工序编排(维护中、部分审核状态数据)
        ModelAnalysisQueryDto analysisQueryDto = ModelAnalysisQueryDto.builder()
                .stage(AnalysisStage.PROCESS_ARRANGE.getCode())
                .statusList(List.of(AnalysisStatus.MAINTENANCE.getCode(), AnalysisStatus.PART_APPROVED.getCode()))
                .endCreateTime(localDateTime)
                .build();
        List<ModelAnalysisViewDto> modelAnalysisViewDtos = modelAnalysisClient.queryList(analysisQueryDto);
        if (CollUtil.isEmpty(modelAnalysisViewDtos)){
            XxlJobHelper.log("查询不到生产中以及部分审核的工序编排");
            return;
        }

        //获取工序编排审核信息
        Map<String, List<ModelAnalysisOperateAuditViewDto>> analysisIdGroup = getAnalysisIdGroup(modelAnalysisViewDtos);
        if (analysisIdGroup == null) {
            XxlJobHelper.log("查询不到待审核的工序编排信息");
            return;
        }
        //查询人机排位生产中数据
        Map<String, RankViewDto> rankViewDtoMap = getRankViewDtoMap(countDate);
        //查询老厂已派工的数据
        Map<String, DispatchViewDto> dispatchViewDtoMap = getDispatchViewDtoMap(localDateTime);
        //没有需要处理的数据，需要返回
        if (CollUtil.isEmpty(rankViewDtoMap) && CollUtil.isEmpty(dispatchViewDtoMap)){
            XxlJobHelper.log("人机排位或者老厂派工查询不到生产中的数据");
            return;
        }
        //更新工序编排信息
        List<ModelAnalysisModifyDto> analysisModifyDtos = new ArrayList<>();

        //处理更新工序编排状态
        handleStatus(modelAnalysisViewDtos, analysisIdGroup, rankViewDtoMap,  dispatchViewDtoMap, analysisModifyDtos);

        //更新工序编排状态
        if (CollUtil.isNotEmpty(analysisModifyDtos)){
            modelAnalysisClient.batchArticleNoInitExamine(analysisModifyDtos);
        }

    }

    /**
     * 处理更新工序编排状态
     */
    private static void handleStatus(List<ModelAnalysisViewDto> modelAnalysisViewDtos,
                                     Map<String, List<ModelAnalysisOperateAuditViewDto>> analysisIdGroup,
                                     Map<String, RankViewDto> rankViewDtoMap,
                                     Map<String, DispatchViewDto> dispatchViewDtoMap,
                                     List<ModelAnalysisModifyDto> analysisModifyDtos) {
        //遍历校验处理
        modelAnalysisViewDtos.forEach(analysisDto -> {
            List<ModelAnalysisOperateAuditViewDto> auditViewDtos = analysisIdGroup.get(analysisDto.getId());
            if (CollUtil.isEmpty(auditViewDtos)){
                return;
            }

            //记录更新的货号数量
            List<String> articleNoList = new ArrayList<>();
            //遍历需要审核的数据进行处理
            auditViewDtos.forEach(auditDto -> {
                String key = auditDto.getModelId() + "-" + auditDto.getArticleNo();
                //更新审核状态
                if (rankViewDtoMap.containsKey(key)){
                    articleNoList.add(auditDto.getArticleNo());
                }else if (dispatchViewDtoMap.containsKey(key)){
                    articleNoList.add(auditDto.getArticleNo());
                }
            });

            if (CollUtil.isEmpty(articleNoList)){
                return;
            }

            //需更新的工序编排信息
            ModelAnalysisModifyDto analysisModifyDto = ModelAnalysisModifyDto.builder()
                    .id(analysisDto.getId())
                    .modelId(analysisDto.getModelId())
                    .articleNoList(articleNoList)
                    .status(AnalysisStatus.APPROVED.getCode())
                    .jobFlag(true)
                    .build();
            analysisModifyDtos.add(analysisModifyDto);
        });
    }

    /**
     * 获取定时任务时间
     * @return
     */
    private static LocalDate getCountDate() {
        //获取参数
        LocalDate countDate;
        String jobParam = XxlJobHelper.getJobParam();
        if (StrUtil.isNotBlank(jobParam)){
            countDate = LocalDate.now();
            JSONObject parseObject = JSON.parseObject(jobParam);
            if (parseObject.containsKey("countDate")){
                //自定义时间
                countDate = LocalDate.parse(parseObject.getString("countDate"), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            }
            if (parseObject.containsKey("minusDays")){
                //自定义设置上线时间
                Integer minusDays = parseObject.getInteger("minusDays");
                countDate = countDate.minusDays(minusDays);
            }
        }else {
            countDate = LocalDate.now().minusDays(3);
        }
        return countDate;
    }

    /**
     * 获取工序编排审核信息
     * @param modelAnalysisViewDtos
     * @return
     */
    private Map<String, List<ModelAnalysisOperateAuditViewDto>> getAnalysisIdGroup(List<ModelAnalysisViewDto> modelAnalysisViewDtos) {
        //查询编排审核记录表工序明细
        ModelAnalysisOperateAuditQueryDto auditQueryDto = ModelAnalysisOperateAuditQueryDto.builder()
                .analysisIdList(modelAnalysisViewDtos.stream().map(ModelAnalysisViewDto::getId).toList())
                .stage(AnalysisStage.PROCESS_ARRANGE.getCode())
                .auditStatus(BooleanEnum.NO.getIntCode())
                .build();
        List<ModelAnalysisOperateAuditViewDto> operateAuditViewDtos = modelAnalysisOperateAuditClient.queryList(auditQueryDto);
        if (CollUtil.isEmpty(operateAuditViewDtos)){
            return null;
        }
        Map<String, List<ModelAnalysisOperateAuditViewDto>> analysisIdGroup = operateAuditViewDtos.stream().collect(Collectors.groupingBy(ModelAnalysisOperateAuditViewDto::getAnalysisId));
        return analysisIdGroup;
    }

    /**
     * 查询人机排位生产中数据
     * @param countDate
     * @return
     */
    private Map<String, RankViewDto> getRankViewDtoMap(LocalDate countDate) {
        Map<String, RankViewDto> rankViewDtoMap;
        List<RankViewDto> rankViewDtos = rankClient.queryList(RankQueryDto.builder().endProductDate(countDate).status(RankStatus.IN_PRODUCTION.getCode()).build());
        if (CollUtil.isNotEmpty(rankViewDtos)){
            rankViewDtoMap = rankViewDtos.stream().collect(Collectors.toMap(m -> m.getModelId() + "-" + m.getArticleNo(), Function.identity(), (k1, k2) -> k1));
        }else {
            rankViewDtoMap = new HashMap<>();
        }
        return rankViewDtoMap;
    }

    /**
     * 查询老厂已派工的数据
     * @param localDateTime
     * @return
     */
    private Map<String, DispatchViewDto> getDispatchViewDtoMap(LocalDateTime localDateTime) {
        Map<String, DispatchViewDto> dispatchViewDtoMap;
        List<DispatchViewDto> dispatchViewDtos = hangerDispatchClient.queryList(DispatchQueryDto.builder().leProductStartDate(localDateTime).status(DispatchStatus.ASSIGNED.getCode()).build());
        if (CollUtil.isNotEmpty(dispatchViewDtos)){
            dispatchViewDtoMap = dispatchViewDtos.stream().collect(Collectors.toMap(m -> m.getModelId() + "-" + m.getArticleNo(), Function.identity(), (k1, k2) -> k1));
        }else {
            dispatchViewDtoMap = new HashMap<>();
        }
        return dispatchViewDtoMap;
    }
}
