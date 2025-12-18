package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.enums.product.DisableFlag;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisProcessAddDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessSimpleQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisBiz;
import com.cnatii.mom.product.biz.ModelAnalysisProcessBiz;
import com.cnatii.mom.product.entity.ModelAnalysis;
import com.cnatii.mom.product.entity.ModelAnalysisProcess;
import com.cnatii.mom.product.mapper.ModelAnalysisProcessMapper;
import com.cnatii.mom.product.service.ModelAnalysisProcessService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 款式工序分析远程调用接口
 *
 * @author WangY
 * @date 2024/07/10
 */
@RestController
@RequestMapping("/remote/product_model_analysis_process")
@Slf4j
public class ModelAnalysisProcessRemote {

    @Resource
    private ModelAnalysisBiz analysisBiz;
    @Resource
    private ModelAnalysisProcessBiz biz;

    @Resource
    private ModelAnalysisProcessService service;

    /**
     * @Description: 获取工价创建阶段的的工序数据
     * @Author: sxm
     * @Date: 2024/4/12 16:46
     */
    @PostMapping("/queryList")
    public List<ModelAnalysisProcessViewDto> queryList(@RequestBody List<String> modelIdList) {
        List<ModelAnalysis> modelAnalysisList = analysisBiz.queryList(ModelAnalysisQueryDto.builder().modelIdList(modelIdList).stage(AnalysisStage.WAGES_CREATE.getCode()).build());
        if (CollUtil.isEmpty(modelAnalysisList)) {
            return null;
        }
        List<String> analysisIdList = modelAnalysisList.stream().map(ModelAnalysis::getId).collect(Collectors.toList());
        List<ModelAnalysisProcess> modelAnalysisProcesses = biz.queryList(ModelAnalysisProcessQueryDto.builder().analysisIdList(analysisIdList).disableFlag(DisableFlag.ABLE.getCode()).build());
        return ModelAnalysisProcessMapper.INSTANCE.entityList2ViewDtoList(modelAnalysisProcesses);
    }

    @PostMapping("/queryModel")
    List<ModelAnalysisProcessViewDto> queryModel(@RequestBody ModelAnalysisQueryDto queryDto) {
        ModelAnalysis modelAnalysis = analysisBiz.queryByModel(queryDto.setStage(AnalysisStage.WAGES_CREATE.getCode()));
        if (modelAnalysis == null) {
            return null;
        }
        List<ModelAnalysisProcess> modelAnalysisProcesses = biz.queryList(ModelAnalysisProcessQueryDto.builder().analysisId(modelAnalysis.getId()).disableFlag(DisableFlag.ABLE.getCode()).build());
        return ModelAnalysisProcessMapper.INSTANCE.entityList2ViewDtoList(modelAnalysisProcesses);
    }

    /**
     * 查询款式工序列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelAnalysisProcessViewDto}>
     */
    @PostMapping("/queryProcessList")
    public List<ModelAnalysisProcessViewDto> queryProcessList(@RequestBody ModelAnalysisProcessQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getEqModelId())) {
            return null;
        }
        ModelAnalysis modelAnalysis = analysisBiz.queryByModel(ModelAnalysisQueryDto.builder()
                .eqModelId(queryDto.getEqModelId()).stage(AnalysisStage.PROCESS_ARRANGE.getCode()).build());
        if (modelAnalysis == null) {
            return null;
        }
        queryDto.setEqAnalysisId(modelAnalysis.getId());
        List<ModelAnalysisProcess> modelAnalysisProcesses = biz.queryList(queryDto);
        return ModelAnalysisProcessMapper.INSTANCE.entityList2ViewDtoList(modelAnalysisProcesses);
    }


    /**
     * 人机排位同步工序
     *
     * @param addDto 添加dto
     */
    @PostMapping("/rankSyncProcess")
    public void rankSyncProcess(@RequestBody ModelAnalysisAddDto addDto){
        //1. 查询出工序编排的主表信息
        ModelAnalysis modelAnalysis = analysisBiz.queryByModel(ModelAnalysisQueryDto.builder().eqModelId(addDto.getModelId()).stage(AnalysisStage.PROCESS_ARRANGE.getCode()).build());
        List<ModelAnalysisProcessAddDto> saveProcessList = addDto.getProcessList();
        //2. 添加工序
        if (CollUtil.isNotEmpty(saveProcessList)) {
            List<String> checkProcessCodeList = saveProcessList.stream().map(ModelAnalysisProcessAddDto::getProcessCode).toList();
            if (CollUtil.isNotEmpty(checkProcessCodeList)) {
                List<ModelAnalysisProcess> finalCheckResult = biz.queryList(ModelAnalysisProcessQueryDto.builder()
                        .processCodeList(checkProcessCodeList).articleNo(addDto.getArticleNo()).eqAnalysisId(modelAnalysis.getId()).build());
                List<String> checkCodeList;
                if (CollUtil.isNotEmpty(finalCheckResult)) {
                    checkCodeList = finalCheckResult.stream().map(ModelAnalysisProcess::getProcessCode).toList();
                    log.info("货号:"+addDto.getArticleNo()+"工序:" + finalCheckResult.stream().map(ModelAnalysisProcess::getProcessName).collect(Collectors.joining(",")) + " 在工序编排中已添加");
                } else {
                    checkCodeList = null;
                }
                if (CollUtil.isNotEmpty(checkCodeList)) {
                    saveProcessList = saveProcessList.stream().filter(i->!checkCodeList.contains(i.getProcessCode())).toList();
                }
            }
            for (ModelAnalysisProcessAddDto modelAnalysisProcessAddDto : saveProcessList) {
                modelAnalysisProcessAddDto.setAnalysisId(modelAnalysis.getId());
                modelAnalysisProcessAddDto.setDisableFlag(DisableFlag.DISABLE.getCode());
            }
            biz.batchAdd(saveProcessList);
        }

    }

    /**
     * 查询列表dto(简单的灵活根据条件查询)
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelAnalysisProcessViewDto}>
     */
    @PostMapping("/queryListDto")
    List<ModelAnalysisProcessViewDto> queryListDto(@RequestBody ModelAnalysisProcessQueryDto queryDto) {

        List<ModelAnalysisProcess> modelAnalysisProcesses = biz.queryList(queryDto);
        return ModelAnalysisProcessMapper.INSTANCE.entityList2ViewDtoList(modelAnalysisProcesses);
    }

    /**
     * 简单查询对应阶段工序列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisProcessViewDto }>
     */
    @PostMapping("/querySimpleList")
    public List<ModelAnalysisProcessViewDto> querySimpleList(@RequestBody ModelAnalysisProcessSimpleQueryDto queryDto){
        return biz.querySimpleList(queryDto);
    }

    @PostMapping("/queryAudited")
    List<ModelAnalysisProcessViewDto> queryAudited(@RequestBody ModelAnalysisProcessQueryDto queryDto){
        return service.queryAudited(queryDto);
    }


    /**
     *  工序工价查询
     *
     * @param queryDto 查询dto
     */
    @PostMapping("/queryProcessWages")
    public Map<String, BigDecimal> queryProcessWages(@RequestBody ModelAnalysisQueryDto queryDto) {
        // 查询工序分析
        List<ModelAnalysis> modelAnalysisList = analysisBiz.queryList(ModelAnalysisQueryDto.builder().modelIdList(queryDto.getModelIdList())
                .stage(AnalysisStage.WAGES_CREATE.getCode()).build());
        if (CollUtil.isEmpty(modelAnalysisList)) {
            return new HashMap<>();
        }
        List<String> analysisIdList = modelAnalysisList.stream().map(ModelAnalysis::getId).toList();
        List<ModelAnalysisProcess> modelAnalysisProcesses = biz.queryList(ModelAnalysisProcessQueryDto.builder()
                .analysisIdList(analysisIdList).build());

        return modelAnalysisProcesses.stream().filter(process -> process.getWages() != null).
                collect(Collectors.toMap(process -> process.getModelId() + "-" +
                process.getArticleNo() + "-" + process.getProcessCode(), ModelAnalysisProcess::getWages, (a, b) -> a));
    }

}
