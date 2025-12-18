package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.pdm.SeamingReportUserSummaryWagesType;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportUserSummaryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportUserSummaryViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.service.SeamingReportUserSummaryService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 缝制报工用户汇总表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@Service

public class SeamingReportUserSummaryServiceImpl implements SeamingReportUserSummaryService {

    @Resource
    private SeamingReportUserSummaryBiz biz;

    @Resource
    private ProductModelClient modelClient;

    @Resource
    private ModelSamplingTaskBiz modelSamplingTaskBiz;

    @Resource
    private ModelDetailSizeBiz modelDetailSizeBiz;

    @Resource
    private ModelSamplingTaskQualityMeasureBiz qualityMeasureBiz;
    @Resource
    private SeamingReportUserSummaryHoursWagesBiz summaryHoursWagesBiz;
    @Resource
    private SeamingReportBiz seamingReportBiz;

    @Resource
    private ModelBarcodeBiz modelBarcodeBiz;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private  WorkTeamPersonBiz workTeamPersonBiz;
    @Resource
    private  WorkTeamBiz workTeamBiz;

    @Override
    public PageInfo<SeamingReportUserSummaryViewDto> queryPage(SeamingReportUserSummaryQueryDto summaryQueryDto) {

        if (StrUtil.isNotBlank(summaryQueryDto.getModelCode())){
            summaryQueryDto.setLikeModelCode(summaryQueryDto.getModelCode());
            summaryQueryDto.setModelCode(null);
        }
        PageInfo<SeamingReportUserSummaryViewDto> viewDtoPageInfo = biz.querySeamingReportUserSummaryPage(summaryQueryDto);
        if (viewDtoPageInfo == null){
            return null;
        }

        List<SeamingReportUserSummaryViewDto> pageInfoList = viewDtoPageInfo.getList();


        //查询款式
        Map<String, ModelViewDto> modelViewDtoMap;
        List<ModelViewDto> modelViewDtos = modelClient.queryList(ModelQueryDto.builder().idList(pageInfoList.stream().map(SeamingReportUserSummaryViewDto::getModelId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(modelViewDtos)){
            modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }else {
            modelViewDtoMap = new HashMap<>();
        }

        //查询任务
        List<String> taskIdList = pageInfoList.stream().map(SeamingReportUserSummaryViewDto::getSampleingTaskId).distinct().toList();
        //查询任务数据
        Map<String, ModelSamplingTask> samplingTaskMap;
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().idList(taskIdList).build());
        if (CollUtil.isNotEmpty(modelSamplingTasks)){
            samplingTaskMap = modelSamplingTasks.stream().collect(Collectors.toMap(ModelSamplingTask::getId, Function.identity()));
        }else {
            samplingTaskMap = new HashMap<>();
        }

        //查询总件数
        Map<String, Integer> taskIdAndQuantityMap;
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskIdList(taskIdList).build());
        if (CollUtil.isNotEmpty(modelDetailSizes)){
            taskIdAndQuantityMap = modelDetailSizes.stream().collect(Collectors.groupingBy(ModelDetailSize::getSampleingTaskId, Collectors.summingInt(ModelDetailSize::getQuantity)));
        }else {
            taskIdAndQuantityMap = new HashMap<>();
        }

        //查询品检报工数 (这里查询对应任务下全部的质检报工样衣数据，再进行分组处理) 注：样衣数据应该不会很大，后期大再看怎么拆分
        Map<String, Long> qualityMeasureCountMap;
        List<ModelSamplingTaskQualityMeasure> qualityMeasures = qualityMeasureBiz.queryList(ModelSamplingTaskQualityMeasureQueryDto.builder().sampleingTaskIdList(taskIdList).build());
        if (CollUtil.isNotEmpty(qualityMeasures)){
            qualityMeasureCountMap = qualityMeasures.stream().collect(Collectors.groupingBy(g -> g.getSampleingTaskId() , Collectors.counting()));
        }else {
            qualityMeasureCountMap = new HashMap<>();
        }
        //协助数据
        Map<String, List<SeamingReportUserSummaryHoursWages>> hoursWagesGroup;
        List<SeamingReportUserSummaryHoursWages> summaryHoursWages = summaryHoursWagesBiz.queryList(SeamingReportUserSummaryHoursWagesQueryDto.builder()
                .seamingReportUserSummaryIdList(pageInfoList.stream().map(SeamingReportUserSummaryViewDto::getId).toList())
                .build());
        if (CollUtil.isNotEmpty(summaryHoursWages)){
            hoursWagesGroup = summaryHoursWages.stream().collect(Collectors.groupingBy(SeamingReportUserSummaryHoursWages::getSeamingReportUserSummaryId));
        }else {
            hoursWagesGroup = new HashMap<>();
        }

        //查询报工数据
        List<SeamingReport> seamingReports = seamingReportBiz.queryList(SeamingReportQueryDto.builder().sampleingTaskIdList(taskIdList).build());
        Map<String, List<SeamingReport>> seamingReportGroup = seamingReports.stream().peek(f -> f.setSuit(StringUtils.defaultString(f.getSuit())))
                .collect(Collectors.groupingBy(g -> g.getSuit() + "_" + g.getReportPersonId() + "_" + g.getSampleingTaskId()));

        //查询报工的条形码
        List<String> modelBarcodeIdList = seamingReports.stream().map(SeamingReport::getModelBarcodeId).distinct().toList();
        List<ModelBarcode> modelBarcodes = modelBarcodeBiz.queryList(ModelBarcodeQueryDto.builder().idList(modelBarcodeIdList).build());
        Map<String, String> barcodeIdAndMeasureMap = modelBarcodes.stream().collect(Collectors.toMap(ModelBarcode::getId, ModelBarcode::getMeasure));

        pageInfoList.forEach(summaryDto -> {
            //总件数
            summaryDto.setTotalTaskNum(taskIdAndQuantityMap.get(summaryDto.getSampleingTaskId()));
            //品检件数
            //summaryDto.setQualitySampleNum(qualityMeasureCountMap.get(summaryDto.getSampleingTaskId()+"_"+summaryDto.getReportPersonId()));
            summaryDto.setQualitySampleNum(qualityMeasureCountMap.get(summaryDto.getSampleingTaskId()));
            //协助人、协助工时、异常工时
            List<SeamingReportUserSummaryHoursWages> userSummaryHoursWages = hoursWagesGroup.get(summaryDto.getId());
            if (CollUtil.isNotEmpty(userSummaryHoursWages)){
                //协助工时
                List<SeamingReportUserSummaryHoursWages> assistHoursWages = userSummaryHoursWages.stream().filter(f -> f.getWagesType().equals(SeamingReportUserSummaryWagesType.ASSIST.getCode())).toList();
                if (CollUtil.isNotEmpty(assistHoursWages)){
                    //协助工时
                    BigDecimal hoursSum = assistHoursWages.stream().map(SeamingReportUserSummaryHoursWages::getHours).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
                    summaryDto.setAssistHours(hoursSum);
                    //协助人
                    String assistUserNameJoin = assistHoursWages.stream().map(SeamingReportUserSummaryHoursWages::getAssistUserName).distinct().collect(Collectors.joining(","));
                    summaryDto.setAssistUserNameJoin(assistUserNameJoin);
                }
                //异常工时
                List<SeamingReportUserSummaryHoursWages> problemHoursWages = userSummaryHoursWages.stream().filter(f -> f.getWagesType().equals(SeamingReportUserSummaryWagesType.PROBLEM.getCode())).toList();
                //异常工时
                if (CollUtil.isNotEmpty(problemHoursWages)){
                    BigDecimal hoursSum = problemHoursWages.stream().map(SeamingReportUserSummaryHoursWages::getHours).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
                    summaryDto.setProblemHours(hoursSum);
                    //协助人
                    String sampleingTaskUserNameJoin = problemHoursWages.stream().map(SeamingReportUserSummaryHoursWages::getTargetUserName)
                            .filter(StrUtil::isNotBlank)
                            .distinct().collect(Collectors.joining(","));
                    summaryDto.setSampleingTaskUserNameJoin(sampleingTaskUserNameJoin);
                }
            }

            //款式数据
            ModelViewDto modelViewDto = modelViewDtoMap.get(summaryDto.getModelId());
            if (modelViewDto != null){
                summaryDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                summaryDto.setBrandName(modelViewDto.getBrandName());
                summaryDto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                summaryDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                summaryDto.setBusinessPieceName(modelViewDto.getBusinessPieceName());
                summaryDto.setKnitWovenDictionaryDetailName(modelViewDto.getKnitWovenDictionaryDetailName());
            }
            //阶段次数
            ModelSamplingTask modelSamplingTask = samplingTaskMap.get(summaryDto.getSampleingTaskId());
            if (modelSamplingTask != null){
                summaryDto.setStageDictionaryDetailName(summaryDto.getStageDictionaryDetailName() + Optional.ofNullable(modelSamplingTask.getFrequency()).filter(of -> of != null && --of > 0).map(om -> "(" + --om + ")").orElse(""));
            }


            //尺码
            List<SeamingReport> seamingReportList = seamingReportGroup.get(summaryDto.getSuit() + "_" + summaryDto.getReportPersonId() + "_" + summaryDto.getSampleingTaskId());
            if (CollUtil.isNotEmpty(seamingReportList)){
                String measureJoin = seamingReportList.stream().map(m -> barcodeIdAndMeasureMap.get(m.getModelBarcodeId())).distinct().collect(Collectors.joining(","));
                summaryDto.setMeasureJoin(measureJoin);
            }
        });

        return viewDtoPageInfo;
    }

    @Override
    public List<SeamingReportUserSummaryViewDto> init(SeamingReportUserSummary seamingReportUserSummary) {
        List<SeamingReport> seamingReports = seamingReportBiz.queryList(SeamingReportQueryDto.builder().modelId(seamingReportUserSummary.getModelId())
                .reportPersonId(seamingReportUserSummary.getReportPersonId())
                .sampleingTaskId(seamingReportUserSummary.getSampleingTaskId())
                .suit(seamingReportUserSummary.getSuit())
                .build());
        // 创建返回的 DTO 列表
        List<SeamingReportUserSummaryViewDto> detailDtos = new ArrayList<>();

        // 处理每个 SeamingReport 并填充到 DTO 中
        if (seamingReports != null) {
            for (SeamingReport report : seamingReports) {
                SeamingReportUserSummaryViewDto detailDto = new SeamingReportUserSummaryViewDto();

                // 报工时间
                detailDto.setReportTime(report.getCreateTime());

                // 报工数量
                detailDto.setReportNum(report.getReportNum());

                // 状态
                String statusDescription = "";
                if (report.getReportStatus() == 0) {
                    statusDescription = "待审核";
                } else if (report.getReportStatus() == 1) {
                    statusDescription = "审核通过";
                } else if (report.getReportStatus() == 2) {
                    statusDescription = "审核不通过";
                }
                detailDto.setReportStatus(report.getReportStatus());
                detailDto.setReportStatusName(statusDescription);


                // 审核时间
                LocalDateTime suditTime = null;
                if (report.getReportStatus() == 1 || report.getReportStatus() == 2) {
                    suditTime = report.getUpdateTime();
                }
                detailDto.setAuditTime(suditTime);

                // 审核人
                detailDto.setAuditPersonName(report.getAuditPersonName());

                // 审核数量
                detailDto.setAuditQuantity(report.getAuditQuantity());

                // 添加到 DTO 列表
                detailDtos.add(detailDto);
            }
        }

        return detailDtos;
    }

    /**
     * 修改报工人
     *
     * @param summaryModifyDto
     * @return
     */
    @Override
    public Boolean updateReportPerson(SeamingReportUserSummaryModifyDto summaryModifyDto) {

        //校验
        if (StrUtil.isBlank(summaryModifyDto.getId()) || StrUtil.isBlank(summaryModifyDto.getReportPersonId())){
            throw new ServiceException("报工人ID为空:reportPersonId");
        }
        //查询主数据
        SeamingReportUserSummary seamingReportUserSummary = biz.queryById(summaryModifyDto.getId());
        if (seamingReportUserSummary == null){
            throw new ServiceException("报工人数据不存在");
        }

        if (seamingReportUserSummary.getReportPersonId().equals(summaryModifyDto.getReportPersonId())){
            throw new ServiceException("报工人未改变");
        }


        //查询报工数据
        List<SeamingReport> seamingReports = seamingReportBiz.queryList(SeamingReportQueryDto.builder()
                .sampleingTaskId(summaryModifyDto.getSampleingTaskId())
                .reportPersonId(seamingReportUserSummary.getReportPersonId())
                .suit(seamingReportUserSummary.getSuit()).build());

        if (CollUtil.isEmpty(seamingReports)){
            throw new ServiceException("没有找到该用户报工数据");
        }

        Map<String, String> workTeamPersonMap = new HashMap<>();
        Map<String, String> teamIdAndNameMap = new HashMap<>();
        handlePersonTeam(summaryModifyDto, workTeamPersonMap, teamIdAndNameMap);
        AccountUserViewDto userViewDto = accountUserClient.getUserById(summaryModifyDto.getReportPersonId());
        SeamingReportUserSummary reportUserSummary = SeamingReportUserSummary.builder()
                .id(summaryModifyDto.getId())
                .reportPersonId(summaryModifyDto.getReportPersonId())
                .reportPersonName(userViewDto.getName()).reportPersonWorkNo(userViewDto.getWorkNo())
                .workTeamId(workTeamPersonMap.get(summaryModifyDto.getReportPersonId()))
                .workTeamName(teamIdAndNameMap.get(summaryModifyDto.getWorkTeamId()))
                .build();
        reportUserSummary.setWorkTeamId(workTeamPersonMap.get(summaryModifyDto.getReportPersonId()));
        reportUserSummary.setWorkTeamName(teamIdAndNameMap.get(reportUserSummary.getWorkTeamId()));
        boolean updateSummaryFlag = biz.updateById(reportUserSummary);

        //更新报工数据
        seamingReports.forEach(f -> {
            f.setReportPersonId(reportUserSummary.getReportPersonId());
            f.setReportPersonName(reportUserSummary.getReportPersonId());
        });
        seamingReportBiz.updateBatchById(seamingReports);

        return updateSummaryFlag;
    }

    private void handlePersonTeam(SeamingReportUserSummaryModifyDto summaryModifyDto, Map<String, String> workTeamPersonMap, Map<String, String> teamIdAndNameMap) {
        List<WorkTeamPerson> teamPersonList = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().personId(summaryModifyDto.getReportPersonId()).build());
        if (CollUtil.isNotEmpty(teamPersonList)) {
            Map<String, String> map = teamPersonList.stream().collect(Collectors.toMap(WorkTeamPerson::getPersonId, WorkTeamPerson::getWorkTeamId, (k1, k2) -> k2));
            workTeamPersonMap.putAll(map);

            List<WorkTeam> workTeams = workTeamBiz.queryList(WorkTeamQueryDto.builder().idList(teamPersonList.stream().map(WorkTeamPerson::getWorkTeamId).distinct().toList()).build());
            Map<String, String> teamMap = workTeams.stream().collect(Collectors.toMap(WorkTeam::getId, WorkTeam::getTeamName));
            teamIdAndNameMap.putAll(teamMap);
        }
    }
}
