package com.cnatii.mom.pdm.service.impl;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.pdm.SamplingTaskStatus;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.ModelDetailSizeBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskProocessBiz;
import com.cnatii.mom.pdm.entity.ModelDetailSize;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskProocess;
import com.cnatii.mom.pdm.service.ModelSamplingSummaryService;
import com.cnatii.mom.pdm.vo.output.ModelSamplingSummaryGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskGetVo;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.URLEncoder;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ModelSamplingSummaryServiceImpl implements ModelSamplingSummaryService {

    private final ModelSamplingTaskBiz samplingTaskBiz;
    private final ModelDetailSizeBiz modelDetailSizeBiz;
    private final ModelSamplingTaskProocessBiz modelSamplingTaskProocessBiz;
    @Resource
    private final ProductModelClient productModelClient;
    @Resource
    private final DataDictionaryDetailClient dataDictionaryDetailClient;
    @Resource
    private final DataBrandClient dataBrandClient;

    /**
     * 根据条件查询款式样衣汇总表
     *
     * @param queryDto 查询dto
     * @return {@link RestResult }<{@link List }<{@link ModelSamplingTaskGetVo }>>
     * @author lifuhao
     * @date 2025/08/14 20:49:19
     */
    @Override
    public List<ModelSamplingSummaryGetVo> queryModelSamplingSummary(ModelQueryDto queryDto) {

        // 查询最近的两个季度
        // 判断 如果季度为空 则默认查询 开发管理已确认款式季度 默认取前两个
        if (CollUtil.isEmpty(queryDto.getQuarterDictionaryDetailCodeList())) {
            defultQuarter(queryDto);
        }

        // 季度键值对
        Map<String, String> quarterMap = getDictionaryMap(SelectDataSource.QUARTER.getCode());
        // 品牌键值对
        Map<String, String> brandMap = getBrandMap();

        // 查询打样任务
        List<ModelSamplingTask> modelSamplingTasks = samplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder()
                .quarterDictionaryDetailCodeList(queryDto.getQuarterDictionaryDetailCodeList())
                .brandIdList(queryDto.getBrandIdList())
                .build());

        // 获取打样任务节点和款式尺码信息
        Result result = getResult(modelSamplingTasks);

        // 默认展示列
        List<String> statusList = Arrays.asList("订单数", "完成数", "差异数");
        List<ModelSamplingSummaryGetVo> resultList = new ArrayList<>();
        Map<String, List<ModelDetailSize>> finalModelDetailSizeMap = result.modelDetailSizeMap();
        Map<String, List<ModelSamplingTaskProocess>> finalModelSamplingTaskProocessMap = result.modelSamplingTaskProocessMap();

        // 处理响应数据
        for (String quarterCode : result.modelSamplingTaskMap().keySet()) {
            boolean isFirstCount = Boolean.TRUE;
            Map<String, List<ModelSamplingTask>> brandModelSamplingTaskMap = result.modelSamplingTaskMap().get(quarterCode)
                    .stream()
                    .filter(s -> StrUtil.isNotBlank(s.getBrandId()))
                    .collect(Collectors.groupingBy(ModelSamplingTask::getBrandId));
            int rowSpan = brandModelSamplingTaskMap.keySet().size();
            AtomicInteger sizeNumber = new AtomicInteger(0);
            for (String brandId : brandModelSamplingTaskMap.keySet()) {
                List<ModelSamplingTask> brandSamplingTasks = brandModelSamplingTaskMap.get(brandId);
                // 材料配套 差异数量
                int clptCyQuantity = 0;
                // 材料配套 差异sku 数量
                int clptCySkuQuantity = 0;
                // 材料配套 差异款式数量
                int clptCyModelQuantity = 0;
                // 生产数量 差异件数
                int scCyQuantity = 0;
                // 生产数量 差异sku 数量
                int scCySkuQuantity = 0;
                // 生产数量 差异款数
                int scCyModelQuantity = 0;

                for (int i = 0; i < statusList.size(); i++) {
                    ModelSamplingSummaryGetVo summaryGetVo = new ModelSamplingSummaryGetVo();
                    Map<String, Integer> quarterCountMap = new HashMap<>();
                    Map<String, Integer> brandCountMap = new HashMap<>();
                    isFirstCount = isFirstCount(isFirstCount, quarterCountMap, rowSpan, sizeNumber, brandCountMap);
                    summaryGetVo.setQuarter(quarterMap.getOrDefault(quarterCode, quarterCode));
                    summaryGetVo.setQuarterDictionaryDetailCode(quarterCode);
                    summaryGetVo.setQuarter_cellConfig(quarterCountMap);
                    summaryGetVo.setBrandName(brandMap.getOrDefault(brandId, ""));
                    summaryGetVo.setBrandId(brandId);
                    summaryGetVo.setBrandName_cellConfig(brandCountMap);
                    summaryGetVo.setBrandName_danger(Boolean.FALSE);
                    summaryGetVo.setStatus(statusList.get(i));
                    resultList.add(summaryGetVo);
                    sizeNumber.addAndGet(1);


                    // 材料配套 数量
                    AtomicInteger clptQuantity = new AtomicInteger(0);
                    // 材料配套 sku 数量
                    Set<String> clptSkuQuantity = new HashSet<>();
                    // 材料配套 款式数量
                    Set<String> clptModelQuantity = new HashSet<>();
                    // 生产数量 件数
                    AtomicInteger scQuantity = new AtomicInteger(0);
                    // 生产数量 sku 数量
                    Set<String> scSkuQuantity = new HashSet<>();
                    // 生产数量 款数
                    AtomicInteger scModelQuantity = new AtomicInteger(0);

                    if(i == 0){
                        // 执行计算数量方法
                        getResultQuantity(brandSamplingTasks, finalModelSamplingTaskProocessMap,finalModelDetailSizeMap, clptModelQuantity,
                                clptSkuQuantity, clptQuantity, scModelQuantity, scSkuQuantity, scQuantity,false);
                        summaryGetVo.setScQuantity(scQuantity.get());
                        summaryGetVo.setScModelQuantity(scModelQuantity.get());
                        summaryGetVo.setScSkuQuantity(scSkuQuantity.size());
                        summaryGetVo.setClptModelQuantity(scModelQuantity.get());
                        summaryGetVo.setClptSkuQuantity(scSkuQuantity.size());
                        summaryGetVo.setClptQuantity(scQuantity.get());

                        // 保存差异数量
                        clptCyQuantity = scQuantity.get();
                        clptCySkuQuantity = scSkuQuantity.size();
                        clptCyModelQuantity = scModelQuantity.get();
                        scCyQuantity = scQuantity.get();
                        scCySkuQuantity = scSkuQuantity.size();
                        scCyModelQuantity = scModelQuantity.get();
                    }else if (i == 1){
                         // 执行计算数量方法
                         getResultQuantity(brandSamplingTasks, finalModelSamplingTaskProocessMap,finalModelDetailSizeMap, clptModelQuantity,
                                 clptSkuQuantity, clptQuantity, scModelQuantity, scSkuQuantity, scQuantity,true);

                        summaryGetVo.setScQuantity(scQuantity.get());
                        summaryGetVo.setScModelQuantity(scModelQuantity.get());
                        summaryGetVo.setScSkuQuantity(scSkuQuantity.size());
                        summaryGetVo.setClptModelQuantity(clptModelQuantity.size());
                        summaryGetVo.setClptSkuQuantity(clptSkuQuantity.size());
                        summaryGetVo.setClptQuantity(clptQuantity.get());

                        // 差异值计算
                        clptCyQuantity = clptCyQuantity - clptQuantity.get();
                        clptCySkuQuantity = clptCySkuQuantity - clptSkuQuantity.size();
                        clptCyModelQuantity = clptCyModelQuantity - clptModelQuantity.size();
                        scCyQuantity = scCyQuantity - scQuantity.get();
                        scCySkuQuantity = scCySkuQuantity - scSkuQuantity.size();
                        scCyModelQuantity = scCyModelQuantity - scModelQuantity.get();

                     }else if (i == 2){
                        // 差异数
                        summaryGetVo.setScQuantity(scCyQuantity);
                        summaryGetVo.setScModelQuantity(scCyModelQuantity);
                        summaryGetVo.setScSkuQuantity(scCySkuQuantity);
                        summaryGetVo.setClptModelQuantity(clptCyModelQuantity);
                        summaryGetVo.setClptSkuQuantity(clptCySkuQuantity);
                        summaryGetVo.setClptQuantity(clptCyQuantity);
                    }
                }
                sizeNumber.set(0);
            }
        }
        return resultList;
    }

    /**
     *  获取品牌名称
     *
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getBrandMap() {
        List<DataBrandViewDto> dataBrandViewDtoList = dataBrandClient.queryList(DataBrandQueryDto.builder().build());
        if (CollUtil.isEmpty(dataBrandViewDtoList)) {
            return new HashMap<>();
        }
        return dataBrandViewDtoList.stream().collect(Collectors.toMap(DataBrandViewDto::getId, DataBrandViewDto::getBrandName));
    }

    private void getResultQuantity(List<ModelSamplingTask> stageSamplingTasks, Map<String, List<ModelSamplingTaskProocess>> finalModelSamplingTaskProocessMap,
                                   Map<String, List<ModelDetailSize>> finalModelDetailSizeMap, Set<String> clptModelQuantity, Set<String> clptSkuQuantity,
                                   AtomicInteger clptQuantity, AtomicInteger scModelQuantity, Set<String> scSkuQuantity, AtomicInteger scQuantity,Boolean complete) {
        clptMaterial(stageSamplingTasks, finalModelSamplingTaskProocessMap, clptModelQuantity, finalModelDetailSizeMap, clptSkuQuantity, clptQuantity);
        if (complete){
            // 完成数
            stageSamplingTasks = stageSamplingTasks.stream().filter(modelSamplingTask -> SamplingTaskStatus.COMPLETE.getCode()
                    .equals(modelSamplingTask.getSamplingStatus())).toList();
        }
        // 生产数量 款式数量
        List<String> modelIdList = stageSamplingTasks.stream().map(ModelSamplingTask::getModelId).distinct().toList();
        List<String> modelCodeList = stageSamplingTasks.stream().map(ModelSamplingTask::getModelCode).distinct().toList();
        scModelQuantity.addAndGet(modelCodeList.size());
        modelIdList.forEach(modelId -> {
            if (finalModelDetailSizeMap.containsKey(modelId)) {
                List<ModelDetailSize> modelDetailSizes = finalModelDetailSizeMap.get(modelId);
                modelDetailSizes.forEach(modelDetailSize -> {
                    scSkuQuantity.add(modelDetailSize.getColorGroupId());
                    scQuantity.addAndGet(modelDetailSize.getQuantity());
                });
            }
        });
    }

    private static boolean isFirstCount(boolean isFirstCount, Map<String, Integer> quarterCountMap, int rowSpan, AtomicInteger sizeNumber, Map<String, Integer> stageCountMap) {
        if (isFirstCount) {
            quarterCountMap.put("rowSpan", rowSpan * 3);
            isFirstCount = false;
        } else {
            quarterCountMap.put("rowSpan", 0);
        }
        if (sizeNumber.get() == 0) {
            stageCountMap.put("rowSpan", 3);
        } else {
            stageCountMap.put("rowSpan", 0);
        }
        return isFirstCount;
    }

    /**
     * 默认获取季度信息
     * @param queryDto
     */
    private void defultQuarter(ModelQueryDto queryDto) {
        ModelQueryDto modelQueryDto = ModelQueryDto.builder().modelStatus(Boolean.TRUE).build();
        modelQueryDto.setSortColumn("-createTime");
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode())
                .memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            modelQueryDto.setStageDictionaryDetailCodeList(dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList());
        }
        PageInfo<ModelViewDto> modelViewDtoPageInfo = productModelClient.queryModelPage(modelQueryDto);
        List<String> quarterCodeList = modelViewDtoPageInfo.getList().stream().map(ModelViewDto::getQuarterDictionaryDetailCode).distinct().limit(2).toList();
        queryDto.setQuarterDictionaryDetailCodeList(quarterCodeList);
    }

    /**
     *  查询数据字典表
     * @param dictionaryCode
     * @return
     */
    private Map<String, String> getDictionaryMap(String dictionaryCode) {
        Map<String, String> dictionaryMap = new HashMap<>();
        List<DataDictionaryDetailViewDto> quarterDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(dictionaryCode).build());
        if (CollUtil.isNotEmpty(quarterDictionaryDetailViewDtos)) {
            dictionaryMap = quarterDictionaryDetailViewDtos.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName, (k1, k2) -> k1));
        }
        return dictionaryMap;
    }

    private Result getResult(List<ModelSamplingTask> modelSamplingTasks) {
        Map<String, List<ModelDetailSize>> modelDetailSizeMap = new HashMap<>();
        Map<String, List<ModelSamplingTask>> modelSamplingTaskMap = new HashMap<>();
        Map<String, List<ModelSamplingTaskProocess>> modelSamplingTaskProocessMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelSamplingTasks)) {

            // 获取打样任务节点确认信息表
            ModelSamplingTaskProocessQueryDto proocessQueryDto = ModelSamplingTaskProocessQueryDto.builder()
                    .sampleingTaskIdList(modelSamplingTasks.stream().map(ModelSamplingTask::getId).toList()).build();
            proocessQueryDto.setSortColumn("+sortNum");
            List<ModelSamplingTaskProocess> samplingTaskProocessList = modelSamplingTaskProocessBiz.queryList(proocessQueryDto);
            if (CollUtil.isNotEmpty(samplingTaskProocessList)) {
                modelSamplingTaskProocessMap = samplingTaskProocessList.stream().collect(Collectors.groupingBy(ModelSamplingTaskProocess::getSampleingTaskId));
            }

            // 获取款式尺码信息
            modelSamplingTaskMap = modelSamplingTasks.stream().collect(Collectors.groupingBy(ModelSamplingTask::getQuarterDictionaryDetailCode));
            List<String> modelIdList = modelSamplingTasks.stream().map(ModelSamplingTask::getModelId).distinct().toList();
            List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().modelIdList(modelIdList).build());
            if (CollUtil.isNotEmpty(modelDetailSizes)) {
                modelDetailSizeMap = modelDetailSizes.stream().collect(Collectors.groupingBy(ModelDetailSize::getModelId));
            }
        }
        return new Result(modelDetailSizeMap, modelSamplingTaskMap, modelSamplingTaskProocessMap);
    }

    private record Result(Map<String, List<ModelDetailSize>> modelDetailSizeMap, Map<String, List<ModelSamplingTask>> modelSamplingTaskMap, Map<String, List<ModelSamplingTaskProocess>> modelSamplingTaskProocessMap) {
    }

    /**
     * 查询款式样衣汇总明细表
     *
     * @param queryDto 查询dto
     * @return {@link RestResult }<{@link List }<{@link ModelSamplingSummaryGetVo }>>
     * @author lifuhao
     * @date 2025/08/19 17:41:26
     */
    @Override
    public List<ModelSamplingSummaryGetVo> queryModelSamplingSummaryDetail(ModelQueryDto queryDto) {
        // 二级页面 季度和品牌必传
        String quarterDictionaryDetailCode = queryDto.getQuarterDictionaryDetailCode();
        String brandId = queryDto.getBrandId();
        if (StrUtil.isBlank(quarterDictionaryDetailCode) || StrUtil.isBlank(brandId)) {
            throw new CheckedException("季度和品牌不能为空");
        }
        // 查询打样任务
        List<ModelSamplingTask> modelSamplingTasks = samplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder()
                .quarterDictionaryDetailCode(quarterDictionaryDetailCode).brandId(brandId).build());
        // 根据阶段进行分组
        Map<String, List<ModelSamplingTask>> bradModelSamplingTaskMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelSamplingTasks)) {
            bradModelSamplingTaskMap = modelSamplingTasks.stream().collect(Collectors.groupingBy(ModelSamplingTask::getStageDictionaryDetailCode));
        }

        // 季度键值对
        Map<String, String> quarterMap = getDictionaryMap(SelectDataSource.QUARTER.getCode());
        // 阶段键值对
        Map<String, String> stageMap = getDictionaryMap(SelectDataSource.DEVELOPMENT_PHASE.getCode());
        // 获取品牌数据
        DataBrandViewDto dataBrandViewDto = dataBrandClient.queryById(brandId);
        if (dataBrandViewDto == null) {
            throw new CheckedException("品牌不存在");
        }

        // 品牌名称
        String brandName = dataBrandViewDto.getBrandName();

        Result result = getResult(modelSamplingTasks);
        // 默认展示列
        List<String> statusList = Arrays.asList("订单数", "完成数", "差异数");
        List<ModelSamplingSummaryGetVo> resultList = new ArrayList<>();
        Map<String, List<ModelDetailSize>> finalModelDetailSizeMap = result.modelDetailSizeMap();
        Map<String, List<ModelSamplingTaskProocess>> finalModelSamplingTaskProocessMap = result.modelSamplingTaskProocessMap();
        AtomicInteger sizeNumber = new AtomicInteger(0);
        int rowSpan = bradModelSamplingTaskMap.keySet().size();

        // 处理响应数据
        bradModelSamplingTaskMap.forEach((stage, samplingTasks) -> {
            // 材料配套 数量
            AtomicInteger clptQuantity = new AtomicInteger(0);
            // 材料配套 sku 数量
            Set<String> clptSkuQuantity = new HashSet<>();
            // 材料配套 款式数量
            Set<String> clptModelQuantity = new HashSet<>();
            clptMaterial(samplingTasks, finalModelSamplingTaskProocessMap, clptModelQuantity, finalModelDetailSizeMap, clptSkuQuantity, clptQuantity);

            // 生产数量 件数
            AtomicInteger scQuantity = new AtomicInteger(0);
            // 生产数量 sku 数量
            Set<String> scSkuQuantity = new HashSet<>();
            // 生产数量 款式数量
            List<String> modelIdList = samplingTasks.stream().map(ModelSamplingTask::getModelId).distinct().toList();
            List<String> modelCodeList = samplingTasks.stream().map(ModelSamplingTask::getModelCode).distinct().toList();
            modelIdList.forEach(modelId -> {
                if (finalModelDetailSizeMap.containsKey(modelId)) {
                    List<ModelDetailSize> modelDetailSizes = finalModelDetailSizeMap.get(modelId);
                    modelDetailSizes.forEach(modelDetailSize -> {
                        scSkuQuantity.add(modelDetailSize.getColorGroupId());
                        scQuantity.addAndGet(modelDetailSize.getQuantity());
                    });
                }
            });

            // 生产数量 件数
            AtomicInteger scCompleteQuantity = new AtomicInteger(0);
            // 生产数量 sku 数量
            Set<String> scCompleteSkuQuantity = new HashSet<>();
            // 生产数量 款式数量
            Integer scModelQuantity = 0;

            boolean isFirst = true;
            for (int i = 0; i < statusList.size(); i++) {
                Map<String, Integer> quarterCountMap = new HashMap<>();
                Map<String, Integer> stageCountMap = new HashMap<>();
                Map<String, Integer> brandCountMap = new HashMap<>();
                ModelSamplingSummaryGetVo summaryGetVo = new ModelSamplingSummaryGetVo();
                isFirst = isFirst(isFirst, brandCountMap, sizeNumber, stageCountMap, rowSpan, quarterCountMap);
                summaryGetVo.setQuarter(quarterMap.getOrDefault(quarterDictionaryDetailCode, quarterDictionaryDetailCode));
                summaryGetVo.setQuarterDictionaryDetailCode(quarterDictionaryDetailCode);
                summaryGetVo.setQuarterDictionaryDetailCodeList(Collections.singletonList(quarterDictionaryDetailCode));
                summaryGetVo.setQuarter_cellConfig(quarterCountMap);
                summaryGetVo.setStage(stageMap.getOrDefault(stage, ""));
                summaryGetVo.setStageDictionaryDetailCode(stage);
                summaryGetVo.setStageDictionaryDetailCodeList(Collections.singletonList(stage));
                summaryGetVo.setStage_cellConfig(stageCountMap);
                summaryGetVo.setBrandName(brandName);
                summaryGetVo.setBrandId(brandId);
                summaryGetVo.setBrandIdList(Collections.singletonList(brandId));
                summaryGetVo.setBrandName_danger(Boolean.FALSE);
                summaryGetVo.setBrandName_cellConfig(brandCountMap);
                summaryGetVo.setStatus(statusList.get(i));
                if (i == 0) {
                    // 订单数
                    summaryGetVo.setScQuantity(scQuantity.get());
                    summaryGetVo.setScModelQuantity(modelCodeList.size());
                    summaryGetVo.setScSkuQuantity(scSkuQuantity.size());
                    summaryGetVo.setClptModelQuantity(modelCodeList.size());
                    summaryGetVo.setClptSkuQuantity(scSkuQuantity.size());
                    summaryGetVo.setClptQuantity(scQuantity.get());
                } else if (i == 1) {
                    // 完成数
                    List<ModelSamplingTask> completeSamplingTasks = samplingTasks.stream()
                            .filter(modelSamplingTask -> SamplingTaskStatus.COMPLETE.getCode().equals(modelSamplingTask.getSamplingStatus())).toList();
                    // 生产数量 款式数量
                    List<String> completeModelIdList = completeSamplingTasks.stream().map(ModelSamplingTask::getModelId).distinct().toList();
                    List<String> completeModelCodeList = completeSamplingTasks.stream().map(ModelSamplingTask::getModelCode).distinct().toList();
                    scModelQuantity = completeModelCodeList.size();
                    if (CollUtil.isNotEmpty(completeModelIdList)) {
                        completeModelIdList.forEach(modelId -> {
                            if (finalModelDetailSizeMap.containsKey(modelId)) {
                                List<ModelDetailSize> modelDetailSizes = finalModelDetailSizeMap.get(modelId);
                                modelDetailSizes.forEach(modelDetailSize -> {
                                    scCompleteSkuQuantity.add(modelDetailSize.getColorGroupId());
                                    scCompleteQuantity.addAndGet(modelDetailSize.getQuantity());
                                });
                            }
                        });
                    }

                    summaryGetVo.setScQuantity(scCompleteQuantity.get());
                    summaryGetVo.setScModelQuantity(scModelQuantity);
                    summaryGetVo.setScSkuQuantity(scCompleteSkuQuantity.size());
                    summaryGetVo.setClptModelQuantity(clptModelQuantity.size());
                    summaryGetVo.setClptSkuQuantity(clptSkuQuantity.size());
                    summaryGetVo.setClptQuantity(clptQuantity.get());
                } else if (i == 2) {
                    // 差异数
                    summaryGetVo.setScQuantity(scQuantity.get() - scCompleteQuantity.get());
                    summaryGetVo.setScModelQuantity(modelCodeList.size() - scModelQuantity);
                    summaryGetVo.setScSkuQuantity(scSkuQuantity.size() - scCompleteSkuQuantity.size());
                    summaryGetVo.setClptModelQuantity(modelCodeList.size() - clptModelQuantity.size());
                    summaryGetVo.setClptSkuQuantity(scSkuQuantity.size() - clptSkuQuantity.size());
                    summaryGetVo.setClptQuantity(scQuantity.get() - clptQuantity.get());
                }
                resultList.add(summaryGetVo);
                sizeNumber.addAndGet(1);
            }

//            for (String s : statusList) {
//                Map<String, Integer> quarterCountMap = new HashMap<>();
//                Map<String, Integer> stageCountMap = new HashMap<>();
//                Map<String, Integer> brandCountMap = new HashMap<>();
//                ModelSamplingSummaryGetVo summaryGetVo = new ModelSamplingSummaryGetVo();
//                isFirst = isFirst(isFirst, brandCountMap, sizeNumber, stageCountMap, rowSpan, quarterCountMap);
//                summaryGetVo.setQuarter(quarterMap.getOrDefault(queryDto.getQuarterDictionaryDetailCode(), queryDto.getQuarterDictionaryDetailCode()));
//                summaryGetVo.setQuarterDictionaryDetailCode(queryDto.getQuarterDictionaryDetailCode());
//                summaryGetVo.setQuarterDictionaryDetailCodeList(Collections.singletonList(queryDto.getQuarterDictionaryDetailCode()));
//                summaryGetVo.setQuarter_cellConfig(quarterCountMap);
//                summaryGetVo.setStage(stageMap.getOrDefault(queryDto.getStageDictionaryDetailCode(), ""));
//                summaryGetVo.setStageDictionaryDetailCode(queryDto.getStageDictionaryDetailCode());
//                summaryGetVo.setStageDictionaryDetailCodeList(Collections.singletonList(queryDto.getStageDictionaryDetailCode()));
//                summaryGetVo.setStage_cellConfig(stageCountMap);
//                summaryGetVo.setBrandName(finalBrandNameMap.getOrDefault(brandId, ""));
//                summaryGetVo.setBrandId(brandId);
//                summaryGetVo.setBrandIdList(Collections.singletonList(brandId));
//                summaryGetVo.setBrandName_danger(Boolean.FALSE);
//                summaryGetVo.setBrandName_cellConfig(brandCountMap);
//                summaryGetVo.setStatus(s);
//                summaryGetVo.setScQuantity(scQuantity.get());
//                summaryGetVo.setScModelQuantity(modelIdList.size());
//                summaryGetVo.setScSkuQuantity(scSkuQuantity.size());
//                summaryGetVo.setClptModelQuantity(clptModelQuantity.size());
//                summaryGetVo.setClptSkuQuantity(clptSkuQuantity.size());
//                summaryGetVo.setClptQuantity(clptQuantity.get());
//                resultList.add(summaryGetVo);
//                sizeNumber.addAndGet(1);
//            }
        });
        return resultList;
    }

    private static boolean isFirst(boolean isFirst, Map<String, Integer> brandCountMap, AtomicInteger sizeNumber, Map<String, Integer> stageCountMap, int rowSpan, Map<String, Integer> quarterCountMap) {
        if (isFirst) {
            // 原来是品牌占用3行，现在改为阶段占用3行
            stageCountMap.put("rowSpan", 3);
            isFirst = false;
        } else {
            stageCountMap.put("rowSpan", 0);
        }
        if (sizeNumber.get() == 0) {
            // 原来是阶段和季度占用rowSpan*3行，现在改为品牌和季度占用rowSpan*3行
            brandCountMap.put("rowSpan", rowSpan * 3);
            quarterCountMap.put("rowSpan", rowSpan * 3);
        } else {
            quarterCountMap.put("rowSpan", 0);
            brandCountMap.put("rowSpan", 0);
        }
        return isFirst;
    }

    /**
     * 查询款式样衣汇总明细版师汇总信息 （三级菜单）
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelSamplingSummaryGetVo }>
     * @author lifuhao
     * @date 2025/08/19 20:16:09
     */
    @Override
    public List<ModelSamplingSummaryGetVo> queryModelSamplingPatternMakerSummary(ModelQueryDto queryDto) {
        // 默认查询最近两个季度
        defultQuarter(queryDto);
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(queryDto);
        // 获取数据字典信息
        Map<String, String> quarterMap = getDictionaryMap(SelectDataSource.QUARTER.getCode());
        Map<String, String> stageMap = getDictionaryMap(SelectDataSource.DEVELOPMENT_PHASE.getCode());
        // 获取品牌数据
        List<DataBrandViewDto> dataBrandViewDtos = dataBrandClient.queryList(DataBrandQueryDto.builder().idList(modelViewDtos.stream().map(ModelViewDto::getBrandId).distinct().toList()).build());
        Map<String, String> brandNameMap = new HashMap<>();
        if (CollUtil.isNotEmpty(dataBrandViewDtos)) {
            brandNameMap = dataBrandViewDtos.stream().collect(Collectors.toMap(DataBrandViewDto::getId, DataBrandViewDto::getBrandName, (k1, k2) -> k1));
        }
        List<ModelSamplingSummaryGetVo> resultList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelViewDtos)){
            Map<String, List<ModelViewDto>> patternMakerModelViewMap = modelViewDtos.stream().filter(s -> StrUtil.isNotBlank(s.getPatternMakerName()))
                    .collect(Collectors.groupingBy(s -> s.getPatternMakerName()+"-"+s.getQuarterDictionaryDetailCode()+"-"+s.getStageDictionaryDetailCode()+"-"+s.getBrandId()));
            Map<String, String> finalBrandNameMap = brandNameMap;
            patternMakerModelViewMap.forEach((key, modelViewDtoList) -> {
                ModelViewDto modelViewDto = modelViewDtoList.get(0);
                resultList.add(ModelSamplingSummaryGetVo.builder()
                        .quarter(quarterMap.getOrDefault(modelViewDto.getQuarterDictionaryDetailCode(), queryDto.getQuarterDictionaryDetailCode()))
                        .quarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode())
                        .stage(stageMap.getOrDefault(modelViewDto.getStageDictionaryDetailCode(), ""))
                        .stageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode())
                        .brandName(finalBrandNameMap.getOrDefault(modelViewDto.getBrandId(), ""))
                        .brandId(modelViewDto.getBrandId())
                        .patternMakerName(modelViewDto.getPatternMakerName())
                        .likePatternMakerName(modelViewDto.getPatternMakerName())
                        .scModelQuantity(modelViewDtoList.size())
                        .scModelQuantity_danger(Boolean.FALSE)
                        .build());
            });
        }
        return resultList;
    }

    /**
     * 样衣汇总表-导出
     * @param queryDto
     * @param response
     */
    @Override
    public void modelSamplingSummaryExport(ModelQueryDto queryDto, HttpServletResponse response) {

        // 固定父表头
        String[] headTitle = {"季度", "阶段", "状态", "生产数量", "材料配套数"};
        String[] headCode = {"quarter","stage","status","sc", "clpt"};

        // 固定子表头
        String[] childHeadTitle = {"款数", "SKU数", "件数"};
        String[] childHeadCode = {"modelQuantity", "skuQuantity", "quantity"};

        List<ExcelExportEntity> headList = new ArrayList<>();
        for (int i = 0; i < headTitle.length; i++) {
            ExcelExportEntity exportEntity = new ExcelExportEntity(headTitle[i], headCode[i]);
            exportEntity.setWidth(14);
            if (3 == i || 4 == i){
                List<ExcelExportEntity> deliColList = new ArrayList<ExcelExportEntity>();
                for (int j = 0; j < childHeadTitle.length; j++) {
                    deliColList.add(new ExcelExportEntity(childHeadTitle[j], childHeadCode[j]));
                }
                exportEntity.setList(deliColList);
            }
            headList.add(exportEntity);
        }


        List<ModelSamplingSummaryGetVo> modelSamplingSummaryGetVos = this.queryModelSamplingSummary(queryDto);
        List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
        for (ModelSamplingSummaryGetVo modelSamplingSummaryGetVo : modelSamplingSummaryGetVos) {
            Map<String, Object> lineMap = new HashMap<String, Object>();
            lineMap.put("quarter",modelSamplingSummaryGetVo.getQuarter());
            lineMap.put("stage",modelSamplingSummaryGetVo.getStage());
            lineMap.put("status",modelSamplingSummaryGetVo.getStatus());

            Map<String, Object> deliValMap = new HashMap<String, Object>();
            List<Map<String, Object>> deliDetailList = new ArrayList<Map<String, Object>>();
            deliValMap.put("modelQuantity",modelSamplingSummaryGetVo.getScModelQuantity());
            deliValMap.put("skuQuantity",modelSamplingSummaryGetVo.getScSkuQuantity());
            deliValMap.put("quantity",modelSamplingSummaryGetVo.getScQuantity());
            deliDetailList.add(deliValMap);
            lineMap.put("sc",deliDetailList);

            deliValMap = new HashMap<>();
            deliDetailList = new ArrayList<>();
            deliValMap.put("modelQuantity",modelSamplingSummaryGetVo.getClptModelQuantity());
            deliValMap.put("skuQuantity",modelSamplingSummaryGetVo.getClptSkuQuantity());
            deliValMap.put("quantity",modelSamplingSummaryGetVo.getClptQuantity());
            deliDetailList.add(deliValMap);
            lineMap.put("clpt",deliDetailList);
            list.add(lineMap);
        }

        try {
            ExportParams exportParams = new ExportParams();
            Workbook workbook = ExcelExportUtil.exportExcel(exportParams, headList, list);
            Sheet sheet = workbook.sheetIterator().next();
            //所有行设置自适应行高
            Iterator<Row> it = sheet.rowIterator();
            while (it.hasNext()) {
                Row row = it.next();
                row.setHeight((short) -1);
                CellStyle cellStyle = workbook.createCellStyle();
                cellStyle.setWrapText(true);
                row.setRowStyle(cellStyle);
            }

            String fileName = "样衣生产汇总表导出.xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "utf-8"));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            throw new ServiceException("导出文件异常");
        }
    }

    /**
     * 材料配套汇总
     * @param stageSamplingTasks
     * @param finalModelSamplingTaskProocessMap
     * @param clptModelQuantity
     * @param finalModelDetailSizeMap
     * @param clptSkuQuantity
     * @param clptQuantity
     */
    private static void clptMaterial(List<ModelSamplingTask> stageSamplingTasks, Map<String, List<ModelSamplingTaskProocess>> finalModelSamplingTaskProocessMap, Set<String> clptModelQuantity, Map<String, List<ModelDetailSize>> finalModelDetailSizeMap, Set<String> clptSkuQuantity, AtomicInteger clptQuantity) {
        Set<String> modelIdList = new HashSet<>();
        for (ModelSamplingTask stageSamplingTask : stageSamplingTasks) {
            if (!finalModelSamplingTaskProocessMap.containsKey(stageSamplingTask.getId())) {
                continue;
            }
            // 是否符合条件
            AtomicReference<Boolean> isQualified = new AtomicReference<>(false);
            finalModelSamplingTaskProocessMap.get(stageSamplingTask.getId()).forEach(modelSamplingTaskProocess -> {
                if ("面料收货".equals(modelSamplingTaskProocess.getProcessName())) {
                    if (modelSamplingTaskProocess.getActualFinishTime() != null) {
                        isQualified.set(true);
                    } else {
                        isQualified.set(false);
                    }
                }
                if ("辅料收货".equals(modelSamplingTaskProocess.getProcessName())) {
                    if (modelSamplingTaskProocess.getActualFinishTime() != null) {
                        isQualified.set(true);
                    } else {
                        isQualified.set(false);
                    }
                }
            });

            if (isQualified.get()) {
                modelIdList.add(stageSamplingTask.getModelId());
                clptModelQuantity.add(stageSamplingTask.getModelCode());
            }
        }

        // 材料配套
        modelIdList.forEach(modelId -> {
            if (finalModelDetailSizeMap.containsKey(modelId)) {
                List<ModelDetailSize> modelDetailSizes = finalModelDetailSizeMap.get(modelId);
                modelDetailSizes.forEach(modelDetailSize -> {
                    clptSkuQuantity.add(modelDetailSize.getColorGroupId());
                    clptQuantity.addAndGet(modelDetailSize.getQuantity());
                });
            }
        });
    }
}
