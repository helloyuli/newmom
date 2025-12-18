package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleStatusQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleStatusViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisArticleStatusBiz;
import com.cnatii.mom.product.biz.ModelAnalysisProcessBiz;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelAnalysisArticleStatus;
import com.cnatii.mom.product.entity.ModelAnalysisProcess;
import com.cnatii.mom.product.mapper.ModelAnalysisArticleStatusMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisProcessMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 工价创建货号表feign接口
 *
 * @author WangY
 * @date 2024/08/21
 */
@RestController
@RequestMapping("/remote/product_model_analysis_article_status")
public class ModelAnalysisArticleStatusRemote {

    @Resource
    private ModelAnalysisArticleStatusBiz modelAnalysisArticleStatusBiz;

    @Resource
    private ModelAnalysisProcessBiz modelAnalysisProcessBiz;

    @Resource
    private ModelBiz modelBiz;

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisArticleStatusViewDto }>
     */
    @PostMapping("/queryList")
    public List<ModelAnalysisArticleStatusViewDto> queryList(@RequestBody ModelAnalysisArticleStatusQueryDto queryDto){
        List<ModelAnalysisArticleStatus> modelAnalysisArticleStatuses = modelAnalysisArticleStatusBiz.queryList(queryDto);
        List<ModelAnalysisArticleStatusViewDto> analysisArticleStatusViewDtoList = ModelAnalysisArticleStatusMapper.INSTANCE.entityList2ViewDtoList(modelAnalysisArticleStatuses);
        if (CollUtil.isNotEmpty(analysisArticleStatusViewDtoList)) {
            List<String> analysisIdList = analysisArticleStatusViewDtoList.stream().map(ModelAnalysisArticleStatusViewDto::getAnalysisId).distinct().toList();
            List<String> articleNoList = analysisArticleStatusViewDtoList.stream().map(ModelAnalysisArticleStatusViewDto::getArticleNo).distinct().toList();
            List<String> modelIdList = analysisArticleStatusViewDtoList.stream().map(ModelAnalysisArticleStatusViewDto::getModelId).distinct().toList();
            List<ModelAnalysisProcess> processList = modelAnalysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder().analysisIdList(analysisIdList)
                    .articleNoList(articleNoList).build());
            List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            Map<String, List<ModelAnalysisProcess>> processMap = null;
            Map<String, Model> modelMap = null;
            if (CollUtil.isNotEmpty(processList)) {
                processMap = processList.stream().collect(Collectors.groupingBy(i -> i.getAnalysisId() + i.getArticleNo()));
            }
            if (CollUtil.isNotEmpty(modelList)) {
                modelMap = modelList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
            }
            for (ModelAnalysisArticleStatusViewDto viewDto : analysisArticleStatusViewDtoList) {
                if (CollUtil.isNotEmpty(processMap) && processMap.containsKey(viewDto.getAnalysisId() + viewDto.getArticleNo())) {
                    List<ModelAnalysisProcess> tmpProcessList = processMap.get(viewDto.getAnalysisId() + viewDto.getArticleNo());
                    viewDto.setProcessList(ModelAnalysisProcessMapper.INSTANCE.entityList2ViewDtoList(tmpProcessList));
                }
                if (CollUtil.isNotEmpty(modelMap) && modelMap.containsKey(viewDto.getModelId())) {
                    Model model = modelMap.get(viewDto.getModelId());
                    viewDto.setModelCode(model.getModelCode());
                }
            }
        }
        return analysisArticleStatusViewDtoList;
    }

    /**
     * 查询各个货号工价的列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisArticleStatusViewDto }>
     */
    @PostMapping("/queryArticleWagesList")
    public List<ModelAnalysisArticleStatusViewDto> queryArticleWagesList(@RequestBody ModelAnalysisArticleStatusQueryDto queryDto){
        return modelAnalysisArticleStatusBiz.queryArticleWagesList(queryDto);
    }

}
