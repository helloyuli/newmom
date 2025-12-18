package com.cnatii.mom.product.remote;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.enums.product.AnalysisStatus;
import com.cnatii.mom.common.enums.product.SyncStatus;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisBiz;
import com.cnatii.mom.product.biz.ModelAnalysisProcessBiz;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.ModelColourGroupBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelAnalysis;
import com.cnatii.mom.product.entity.ModelAnalysisProcess;
import com.cnatii.mom.product.entity.ModelColourGroup;
import com.cnatii.mom.product.mapper.ModelAnalysisMapper;
import com.cnatii.mom.product.service.ModelAnalysisService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 模型分析远程
 *
 * @author WangY
 * @date 2024/07/18
 */
@Slf4j
@RestController
@RequestMapping("/remote/product_model_analysis")
public class ModelAnalysisRemote {

    @Resource
    private ModelAnalysisBiz biz;

    @Resource
    private ModelAnalysisProcessBiz analysisProcessBiz;

    @Resource
    private ModelAnalysisService service;

    @Resource
    private ModelBiz modelBiz;

    private final String OVERSEAS = "海外";
    private static final List<Character> REPLACEMENT_LETTERS = Arrays.asList('A', 'B', 'C', 'D');


    /**
     * 查询模型
     *
     * @param queryDto 查询dto
     * @return {@link ModelAnalysis }
     */
    @PostMapping("/queryModel")
    public ModelAnalysisViewDto queryModel(@RequestBody ModelAnalysisQueryDto queryDto){
        ModelAnalysis modelAnalysis = biz.queryByModel(queryDto);
        return ModelAnalysisMapper.INSTANCE.entity2ViewDto(modelAnalysis);
    }

    /**
     * 查询列表
     * @param queryDto
     * @return
     */
    @PostMapping("/queryList")
    List<ModelAnalysisViewDto> queryList(@RequestBody ModelAnalysisQueryDto queryDto){
        List<ModelAnalysis> modelAnalyses = biz.queryList(queryDto);
        List<ModelAnalysisViewDto> viewDtoList = ModelAnalysisMapper.INSTANCE.entityList2ViewDtoList(modelAnalyses);
        if (CollUtil.isNotEmpty(viewDtoList)) {
            Map<String, Model> modelMap = null;
            List<String> modelIdList = viewDtoList.stream().map(ModelAnalysisViewDto::getModelId).distinct().toList();
            if (CollUtil.isNotEmpty(modelIdList)) {
                List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
                if (CollUtil.isNotEmpty(models)) {
                    modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
                }
            }
            for (ModelAnalysisViewDto viewDto : viewDtoList) {
                if (CollUtil.isNotEmpty(modelMap) && modelMap.containsKey(viewDto.getModelId())) {
                    viewDto.setModelCode(modelMap.get(viewDto.getModelId()).getModelCode());
                }
            }
        }
        return viewDtoList;
    }

    /**
     * 修改工序编排的是否存在人机的状态字段
     *
     * @param modifyDto 修改数据
     */
    @PostMapping("/modifyExistRankFlag")
    public void modifyExistRankFlag(@RequestBody ModelAnalysisModifyDto modifyDto){
        ModelAnalysis modelAnalysis = biz.queryByModel(ModelAnalysisQueryDto.builder().eqModelId(modifyDto.getModelId())
                .stage(AnalysisStage.PROCESS_ARRANGE.getCode()).build());
        if (!Objects.equals(modifyDto.getExistRankFlag(), modelAnalysis.getExistRankFlag())) {
            biz.update(new LambdaUpdateWrapper<ModelAnalysis>()
                    .set(ModelAnalysis::getExistRankFlag, modifyDto.getExistRankFlag())
                    .eq(ModelAnalysis::getModelId, modifyDto.getId())
                    .eq(ModelAnalysis::getStage, AnalysisStage.PROCESS_ARRANGE.getCode()));
        }
    }

    /**
     * 批量初始化工价创建任务
     *
     * @param modifyDto 修改数据
     */
    @PostMapping("/batchInitExamine")
    public void batchInitExamine(@RequestBody ModelAnalysisModifyDto modifyDto){
        if (CollUtil.isEmpty(modifyDto.getModelIdList())) {
            return ;
        }
        List<ModelAnalysis> modelAnalyses = biz.queryList(ModelAnalysisQueryDto.builder().modelIdList(modifyDto.getModelIdList()).stage(AnalysisStage.PROCESS_ARRANGE.getCode()).build());
        if (CollUtil.isNotEmpty(modelAnalyses)) {
            for (ModelAnalysis modelAnalysis : modelAnalyses) {
                service.examine(ModelAnalysisModifyDto.builder().id(modelAnalysis.getId())
                        .status(AnalysisStatus.APPROVED.getCode())
                        .jobFlag(Boolean.TRUE).build());
            }
        }
    }


    /**
     * 批量初始化工价创建任务(按照款对货号的概念)
     *
     * @param modifyDtoList 修改数据
     */
    @PostMapping("/batchArticleNoInitExamine")
    void batchArticleNoInitExamine(@RequestBody List<ModelAnalysisModifyDto> modifyDtoList){
        if (CollUtil.isEmpty(modifyDtoList) || modifyDtoList.isEmpty()){
            return;
        }
        for (ModelAnalysisModifyDto modelAnalysis : modifyDtoList) {
            try {
                modelAnalysis.setJobFlag(Boolean.TRUE);
                modelAnalysis.setStatus(AnalysisStatus.APPROVED.getCode());
                service.examine(modelAnalysis);
            } catch (Exception e) {
                log.error("批量初始化工价创建任务异常,工序id:{},,款id:{},货号：{}", modelAnalysis.getId(),modelAnalysis.getModelId(),modelAnalysis.getArticleNoList());
                log.error("批量初始化工价创建任务异常：{}", modelAnalysis.getModelId(), e);
            }
        }
    }
    /**
     * 批量修改状态
     * @param analysisModifyDtos
     */
    @PostMapping("/updateBatchStatus")
    void updateBatchStatus(@RequestBody List<ModelAnalysisModifyDto> analysisModifyDtos){
        List<ModelAnalysis> modelAnalyses = BeanUtil.copyToList(analysisModifyDtos, ModelAnalysis.class);
        biz.updateBatchById(modelAnalyses);

        // 按照更新的一并复制外单工序
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(analysisModifyDtos.stream().map(ModelAnalysisModifyDto::getModelId).distinct().toList()).build());
        //过滤掉外单
        List<Model> filterModelList = modelList.stream().filter(f -> !f.getBusinessPieceName().contains(OVERSEAS)).toList();
        if (CollUtil.isEmpty(filterModelList)){
            return;
        }
        //内单款对应的外单款
        HashMap<String, List<String>> hashMap = new HashMap<>();

        //查询所有的外单款式
        List<String> overseasModelCodeList = new ArrayList<>();
        filterModelList.forEach( model -> {
            List<String> codeList = matchingModelCode(model.getModelCode());
            overseasModelCodeList.addAll(codeList);
            hashMap.put(model.getId(), codeList);
        });

        //查询外单款式，并查询工序
        List<Model> overseasModelList = modelBiz.queryList(ModelQueryDto.builder().modelCodeList(overseasModelCodeList).build());
        if (CollUtil.isEmpty(overseasModelList)){
            return;
        }
        Map<String, String> modelCodeToIdMap = overseasModelList.stream().collect(Collectors.toMap(Model::getModelCode, Model::getId, (k1, k2) -> k2));

        //查询工序编排工序
        List<String> modelIdList = new ArrayList<>();
        modelIdList.addAll(modelList.stream().map(Model::getId).toList());
        modelIdList.addAll(overseasModelList.stream().map(Model::getId).toList());
        List<ModelAnalysis> analysisList = biz.queryList(ModelAnalysisQueryDto.builder().stage(AnalysisStage.PROCESS_ARRANGE.getCode()).modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(analysisList)){
            return;
        }
        Map<String, String> modelIdToAnalysisMap = analysisList.stream().collect(Collectors.toMap(ModelAnalysis::getModelId, ModelAnalysis::getId, (k1, k2) -> k2));

        //工序编排工序(只查询吊挂)
        List<ModelAnalysisProcess> analysisProcesses = analysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder().workshopNo(WorkshopCodeEnum.DG.getCode()).analysisIdList(analysisList.stream().map(ModelAnalysis::getId).toList()).build());
        Map<String, List<ModelAnalysisProcess>> modelProcessGroup;
        if (CollUtil.isNotEmpty(analysisProcesses)){
            modelProcessGroup = analysisProcesses.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getModelId));
        }else {
            modelProcessGroup = new HashMap<>();
        }


        List<ModelAnalysisProcessAddDto> dtoArrayList = new ArrayList<>();
        //处理外单工序数据
        handleOverseasAnalysisProcess(hashMap, modelProcessGroup, modelCodeToIdMap, modelIdToAnalysisMap, dtoArrayList);


        if (CollUtil.isNotEmpty(dtoArrayList)){
            //外单吊挂工序自动复制
            analysisProcessBiz.batchAdd(dtoArrayList);
        }



    }

    /**
     * 处理外单工序数据
     * @param hashMap
     * @param modelProcessGroup
     * @param modelCodeToIdMap
     * @param modelIdToAnalysisMap
     * @param dtoArrayList
     */
    private static void handleOverseasAnalysisProcess(HashMap<String, List<String>> hashMap, Map<String, List<ModelAnalysisProcess>> modelProcessGroup, Map<String, String> modelCodeToIdMap, Map<String, String> modelIdToAnalysisMap, List<ModelAnalysisProcessAddDto> dtoArrayList) {
        //遍历内单与 内单对应的外单数据
        hashMap.forEach((modelId, modelCodeList) -> {
            if (!modelProcessGroup.containsKey(modelId)){
                return;
            }
            //内单工序
            List<ModelAnalysisProcess> analysisProcessList = modelProcessGroup.get(modelId);
            modelCodeList.forEach(modelCode -> {
                if (!modelCodeToIdMap.containsKey(modelCode)){
                    //没有对应外单款号
                    return;
                }
                //外单对应的款号
                String overseasModelId = modelCodeToIdMap.get(modelCode);
                if (modelProcessGroup.containsKey(overseasModelId)){
                    //外单已有吊挂工序
                    return;
                }
                //查询外单款式对应的工序编排id
                if (!modelIdToAnalysisMap.containsKey(overseasModelId)){
                    return;
                }
                String overseasAnalysisId = modelIdToAnalysisMap.get(overseasModelId);

                List<ModelAnalysisProcessAddDto> processAddDtos = BeanUtil.copyToList(analysisProcessList, ModelAnalysisProcessAddDto.class);
                processAddDtos.forEach(f-> {
                    f.setId(null);
                    f.setModelId(overseasModelId);
                    f.setAnalysisId(overseasAnalysisId);
                    dtoArrayList.addAll(processAddDtos);
                });
            });
        });
    }


    /**
     * 检查款号是否可以通过修改第5位或第1位匹配数据库中的款号
     *
     * @param modelCode 原始款号
     * @return 匹配到的款号列表
     */
    public List<String> matchingModelCode(String modelCode) {
        // 用于存储匹配到的款号
        List<String> matches = new ArrayList<>();

        if (StrUtil.isNotBlank(modelCode) && modelCode.length() >= 5) {
            // 规则1：更换第5位为A/B/C/D字母
            for (char c : REPLACEMENT_LETTERS) {
                String modifiedStyleNumber = modelCode.substring(0, 4) + c + modelCode.substring(5);
                matches.add(modifiedStyleNumber);
            }
            // 规则2：第一位改成8
            String modifiedStyleNumber = "8" + modelCode.substring(1);
            matches.add(modifiedStyleNumber);
        }

        return matches;
    }


    /**
     * 修改分析标识
     *
     * @param modifyDto 修改参数
     */
    @PostMapping("/modifyAnalysisFlag")
    public void modifyAnalysisFlag(@RequestBody ModelAnalysisModifyDto modifyDto) {
        service.modifyAnalysisFlag(modifyDto);
    }
}
