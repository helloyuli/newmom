package com.cnatii.mom.pdm.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelPrintEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPrintEmbroideryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.product.client.ProductModelBomClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomItemViewDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.third.client.ThirdEScmClient;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmBomDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmBomYxhDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmQueryStyleDto;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.mapper.ModelPrintEmbroideryMapper;
import com.cnatii.mom.pdm.service.ModelPrintEmbroideryService;
import com.cnatii.mom.pdm.vo.input.ModelPrintEmbroideryCopyPostVo;
import com.cnatii.mom.pdm.vo.input.ModelPrintEmbroideryPostVo;
import com.cnatii.mom.pdm.vo.poi.ExportModelPrintEmbroideryVo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.collections4.SetUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式印绣花表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Log4j2
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class ModelPrintEmbroideryServiceImpl implements ModelPrintEmbroideryService {
    @Resource
    private ModelPrintEmbroideryBiz biz;

    @Resource
    private ProductModelClient modelClient;

    @Resource
    private ModelSamplingTaskBiz modelSamplingTaskBiz;

    @Resource
    private ProductModelBomClient productModelBomClient;

    @Resource
    private ModelSamplingTaskEmbroideryBiz modelSamplingTaskEmbroideryBiz;

    @Resource
    private ThirdEScmClient thirdEScmClient;

    @Resource
    private ModelSamplingTaskBomBiz taskBomBiz;

    private final static String IGNORE_PRINT_EMBROIDERY_NO = "PT000";
    @Autowired
    private ModelDetailSizeBiz modelDetailSizeBiz;

    /**
     * 印绣花导出
     *
     * @param response
     * @param queryDto
     */
    @Override
    public void exportXls(HttpServletResponse response, ModelPrintEmbroideryQueryDto queryDto) {
        if (queryDto == null || StrUtil.isBlank(queryDto.getModelId())) {
            throw new ServiceException("请选择要导出的印绣花款式信息");
        }

        List<ModelPrintEmbroidery> viewDtoList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            throw new ServiceException("该款式暂无印绣花可导出数据");
        }

        List<ExportModelPrintEmbroideryVo> getVoList = BeanUtil.copyToList(viewDtoList, ExportModelPrintEmbroideryVo.class);

        //获取款式编码
        String modelCode = getVoList.get(0).getModelCode();
        ExcelUtil.exportExcel(getVoList, modelCode + "印绣花数据", ExportModelPrintEmbroideryVo.class, response);

    }

    /**
     * 导入印绣花数据
     *
     * @param file
     * @param modelId
     * @return
     */
    @Override
    public Boolean importPrintEmbroidery(MultipartFile file, String modelId) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }

        //1.获取印绣花导入数据转换
        ImportParams params = new ImportParams();
        List<ModelPrintEmbroideryPostVo> importMapList;
        try {
            importMapList = ExcelImportUtil.importExcel(fileStream, ModelPrintEmbroideryPostVo.class, params);
        } catch (Exception e) {
            throw new ServiceException("导入Excel出错");
        }

        //2.校验印绣花导入数据
        checkDuplicateEmbroideryNo(importMapList, modelId);

        //3.保存款式印绣花数据
        ModelViewDto modelViewDto = modelClient.queryById(modelId);
        if (modelViewDto == null) {
            throw new ServiceException("未找到印绣花对应的款式信息");
        }

        //赋值印绣花对应的款式ID和款式编码
        List<ModelPrintEmbroideryAddDto> embroideryAddDtos = ModelPrintEmbroideryMapper.INSTANCE.postVoList2Dto(importMapList);
        embroideryAddDtos.forEach(f -> {
            f.setModelCode(modelViewDto.getModelCode());
            f.setModelId(modelId);
        });

        //保存对应的印绣花数据
        Boolean batchAddFlag = biz.batchAdd(embroideryAddDtos);
        if (!batchAddFlag) {
            throw new ServiceException("导入印绣花数据失败");
        }

        //4.修改同步印绣花数据并同步bom到任务数据
        return syncPrintEmbroidery(modelViewDto, embroideryAddDtos);
    }

    /**
     * 同步印绣花数据
     *
     * @param embroideryAddDtos
     * @param modelViewDto
     * @return
     */
    private Boolean syncPrintEmbroidery(ModelViewDto modelViewDto, List<ModelPrintEmbroideryAddDto> embroideryAddDtos) {
        //查询需要同步的任务信息(没有任务不同步)
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder()
                .modelId(modelViewDto.getId())
                .build());
        if (CollUtil.isEmpty(modelSamplingTasks)) {
            return Boolean.TRUE;
        }

        //查询需要同步的bom(没有bom不同步)
        List<ModelBomViewDto> bomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder()
                .modelId(modelViewDto.getId())
                .build());
        if (CollUtil.isEmpty(bomViewDtoList)) {
            return Boolean.TRUE;
        }

        //查询需要同步印绣花任务的货号数据
        Map<String, List<String>> taskIdAndArticleGroup = new HashMap<>();
        List<String> taskIdList = modelSamplingTasks.stream().map(ModelSamplingTask::getId).toList();
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskIdList(taskIdList).build());
        if (CollUtil.isNotEmpty(modelDetailSizes)){
            Map<String, List<String>> group = modelDetailSizes.stream().collect(Collectors.groupingBy(ModelDetailSize::getSampleingTaskId, Collectors.mapping(ModelDetailSize::getArticleNo, Collectors.toList())));
            taskIdAndArticleGroup.putAll( group);
        }


        //初始化需要同步的印绣花数据
        List<ModelSamplingTaskEmbroideryAddDto> printEmbroideryList = new ArrayList<>();

        //查询任务印绣花数据
        Set<String> taskEmbroideryKey = getTaskEmbroideryKey(modelSamplingTasks);

        for (ModelSamplingTask modelSamplingTask : modelSamplingTasks) {

            //需要过滤的货号新增印绣花
            List<String> filterArticleList = taskIdAndArticleGroup.get(modelSamplingTask.getId());

            //款式印绣花数据
            Map<String, List<ModelPrintEmbroideryAddDto>> partCodeAndColorEmbroideryGroup = embroideryAddDtos.stream()
                    .filter(f -> StrUtil.isNotBlank(f.getPartCode()))
                    .collect(Collectors.groupingBy(ModelPrintEmbroideryAddDto::getPartCode));

            //查询bom(处理打样任务bom、印绣花数据)
            bomViewDtoList.forEach(f -> {

                if (StrUtil.isBlank(f.getPartCode()) || !partCodeAndColorEmbroideryGroup.containsKey(f.getPartCode())) {
                    return;
                }

                List<ModelBomItemViewDto> modelBomItemList = f.getModelBomItemList();
                if (CollUtil.isEmpty(modelBomItemList)) {
                    return;
                }

                for (ModelBomItemViewDto itemViewDto : modelBomItemList) {
                    //生成印绣花数据(有需要印绣花的数据)
                    List<ModelPrintEmbroideryAddDto> embroideries = partCodeAndColorEmbroideryGroup.get(f.getPartCode());
                    if (CollUtil.isEmpty(embroideries)) {
                        continue;
                    }

                    //如果当前任务没有订单细码数据不处理印绣花数据
                    if (filterArticleList == null || !filterArticleList.contains(f.getArticleNo())){
                        continue;
                    }

                    //印绣花数据
                    for (ModelPrintEmbroideryAddDto printEmbroidery : embroideries) {
                        ModelSamplingTaskEmbroideryAddDto embroideryAddDto = ModelSamplingTaskEmbroideryAddDto
                                .builder()
                                .sampleingTaskId(modelSamplingTask.getId())
                                .modelId(modelSamplingTask.getModelId())
                                .modelCode(modelSamplingTask.getModelCode())
                                .colorGroupId(f.getModelColorGroupId())
                                .articleNo(itemViewDto.getColourArticleNo())
                                .colorName(itemViewDto.getColourDetails())
                                .materialId(f.getMaterialId())
                                .materialCode(f.getMaterialCode())
                                .materialName(f.getMaterialName())
                                .itemColor(itemViewDto.getItemColour())
                                .bigCategoryCode(f.getBigCategoryCode())
                                .bigCategoryName(f.getBigCategoryName())
                                .printEmbroideryType(printEmbroidery.getPrintEmbroideryType())
                                .printEmbroideryNo(printEmbroidery.getPrintEmbroideryNo())
                                .printEmbroiderySpecification(printEmbroidery.getPrintEmbroiderySpecification())
                                .printEmbroiderySize(printEmbroidery.getPrintEmbroiderySize())
                                .usePart(printEmbroidery.getUsePart())
                                .partCode(printEmbroidery.getPartCode())
                                .unit(printEmbroidery.getUnit())
                                .number(printEmbroidery.getNumber())
                                .customerName(printEmbroidery.getCustomerName())
                                .temperature(printEmbroidery.getTemperature())
                                .quarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName())
                                .quarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode())
                                .stageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName())
                                .stageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode())
                                .brandId(modelViewDto.getBrandId())
                                .brandName(modelViewDto.getBrandName())
                                .knitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode())
                                .knitWovenName(modelViewDto.getKnitWovenDictionaryDetailName())
                                .businessPieceName(modelViewDto.getBusinessPieceName())
                                .businessPieceId(modelViewDto.getBusinessPieceId())
                                .seriesName(modelViewDto.getSeriesName())
                                .seriesId(modelViewDto.getSeriesId())
                                .productLine(modelViewDto.getProductLine())
                                .repeatType(modelSamplingTask.getRepeatType())
                                .build();

                        //历史有的数据不做新增
                        String embroideryKey = embroideryAddDto.getSampleingTaskId() +
                                "_" + embroideryAddDto.getArticleNo() +
                                "_" + embroideryAddDto.getMaterialCode() +
                                "_" + embroideryAddDto.getMaterialName() +
                                "_" + embroideryAddDto.getPartCode() +
                                "_" + embroideryAddDto.getPrintEmbroideryNo() +
                                "_" + embroideryAddDto.getPrintEmbroiderySpecification();
                        if (!taskEmbroideryKey.contains(embroideryKey)) {
                            printEmbroideryList.add(embroideryAddDto);
                            taskEmbroideryKey.add(embroideryKey);
                        }
                    }
                }
            });
        }

        //没有印绣花数据不同步
        if (CollUtil.isEmpty(printEmbroideryList)) {
            return Boolean.TRUE;
        }

        //印绣花数据
        return modelSamplingTaskEmbroideryBiz.batchAdd(printEmbroideryList);
    }

    /**
     *  获取模型采样任务印绣花数据
     *
     * @param modelSamplingTasks 模型采样任务
     * @return {@link Set }<{@link String }>
     */
    private Set<String> getTaskEmbroideryKey(List<ModelSamplingTask> modelSamplingTasks) {
        List<String> samplingTaskIdList = modelSamplingTasks.stream().map(ModelSamplingTask::getId).distinct().toList();
        List<ModelSamplingTaskEmbroidery> samplingTaskEmbroideries = modelSamplingTaskEmbroideryBiz.queryList(ModelSamplingTaskEmbroideryQueryDto
                .builder().sampleingTaskIdList(samplingTaskIdList).build());
        if (CollUtil.isEmpty(samplingTaskEmbroideries)) {
            return new HashSet<>();
        }
        return samplingTaskEmbroideries.stream().map(m ->
                m.getSampleingTaskId() +
                        "_" + m.getArticleNo() +
                        "_" + m.getMaterialCode() +
                        "_" + m.getMaterialName() +
                        "_" + m.getPartCode() +
                        "_" + m.getPrintEmbroideryNo() +
                        "_" + m.getPrintEmbroiderySpecification()).collect(Collectors.toSet());
    }

    /**
     * 批量保存
     *
     * @param tableData
     * @return
     */
    @Override
    public Boolean batchSaveOrUpdate(List<ModelPrintEmbroideryPostVo> tableData) {

        List<ModelPrintEmbroideryAddDto> embroideryAddDtos = new ArrayList<>();
        List<ModelPrintEmbroidery> embroideryUpdateDtos = new ArrayList<>();
        //有id则更新，没有则新增
        tableData.forEach(f -> {
            if (StrUtil.isBlank(f.getId())) {
                embroideryAddDtos.add(BeanUtil.copyProperties(f, ModelPrintEmbroideryAddDto.class));
            } else {
                embroideryUpdateDtos.add(BeanUtil.copyProperties(f, ModelPrintEmbroidery.class));
            }

        });

        boolean addFlg = true;
        boolean updateFlg = true;
        if (CollUtil.isNotEmpty(embroideryAddDtos) && embroideryAddDtos.size() > 0) {
            addFlg = biz.batchAdd(embroideryAddDtos);
        }
        if (CollUtil.isNotEmpty(embroideryUpdateDtos) && embroideryUpdateDtos.size() > 0) {
            updateFlg = biz.updateBatchById(embroideryUpdateDtos);
        }

        return addFlg && updateFlg;
    }

    /**
     * 新增
     *
     * @param addDto
     * @return
     */
    @Override
    public Boolean add(ModelPrintEmbroideryAddDto addDto) {
        if (StrUtil.isBlank(addDto.getModelId())) {
            throw new ServiceException("请选择需要新增的印绣花款式信息");
        }

        //1.查询款式信息
        ModelViewDto modelViewDto = modelClient.queryById(addDto.getModelId());
        if (modelViewDto == null) {
            throw new ServiceException("没有找到对应的款式信息");
        }

        //2.校验印绣花是否存在重复数据(印绣花编码|类型|部位代码|使用部位|供应商组合唯一)
        List<ModelPrintEmbroidery> modelPrintEmbroideryList = biz.queryList(ModelPrintEmbroideryQueryDto.builder()
                .modelId(addDto.getModelId())
                .printEmbroideryNo(addDto.getPrintEmbroideryNo())
                .printEmbroideryType(addDto.getPrintEmbroideryType())
                .partCode(addDto.getPartCode())
                .usePart(addDto.getUsePart())
                .customerName(addDto.getCustomerName())
                .build());
        if (CollUtil.isNotEmpty(modelPrintEmbroideryList)) {
            throw new ServiceException("该款式下已存在(印绣花编码|类型|部位代码|使用部位|印绣花厂)组合唯一印绣花数据");
        }

        //3.保存印绣花数据
        addDto.setModelCode(modelViewDto.getModelCode());
        addDto.setModelId(modelViewDto.getId());
        Boolean addflag = biz.add(addDto);
        if (!addflag) {
            return Boolean.FALSE;
        }

        //4.同步印绣花数据
        return syncPrintEmbroidery(modelViewDto, List.of(addDto));
    }

    @Override
    public Boolean copy(ModelPrintEmbroideryCopyPostVo copyVo) {
        // 1. Validate target model
        ModelViewDto targetModel = modelClient.queryById(copyVo.getTargetModelId());
        if (targetModel == null) {
            throw new ServiceException("目标款式不存在");
        }

        List<ModelPrintEmbroideryAddDto> itemsToCreate = new ArrayList<>();

        // 2. Iterate through each source model
        for (String sourceModelId : copyVo.getSourceModelIds()) {
            List<ModelPrintEmbroidery> sourceItems = biz.queryList(ModelPrintEmbroideryQueryDto.builder().modelId(sourceModelId).build());
            if (CollUtil.isEmpty(sourceItems)) {
                // If a source model has no items, just skip it
                continue;
            }

            // 3. Transform and validate each item from the current source model
            for (ModelPrintEmbroidery sourceItem : sourceItems) {
                // 3a. Check for duplicates in target model
                List<ModelPrintEmbroidery> existingTargetItems = biz.queryList(ModelPrintEmbroideryQueryDto.builder()
                        .modelId(copyVo.getTargetModelId())
                        .printEmbroideryNo(sourceItem.getPrintEmbroideryNo())
                        .printEmbroideryType(sourceItem.getPrintEmbroideryType())
                        .partCode(sourceItem.getPartCode())
                        .usePart(sourceItem.getUsePart())
                        .customerName(sourceItem.getCustomerName())
                        .build());

                if (CollUtil.isNotEmpty(existingTargetItems)) {
                    log.warn("Skipping duplicate print/embroidery item: {}", sourceItem.getPrintEmbroideryNo());
                    continue;
                }

                // 3b. Create new AddDto
                ModelPrintEmbroideryAddDto newItem = ModelPrintEmbroideryMapper.INSTANCE.entity2AddDto(sourceItem);

                // 3c. Set target model info
                newItem.setModelId(targetModel.getId());
                newItem.setModelCode(targetModel.getModelCode());
                itemsToCreate.add(newItem);
            }
        }

        // 4. Batch add and sync all collected items
        if (CollUtil.isNotEmpty(itemsToCreate)) {
            biz.batchAdd(itemsToCreate);
            return syncPrintEmbroidery(targetModel, itemsToCreate);
        }

        return true;
    }


    /**
     * 修改
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean update(ModelPrintEmbroideryModifyDto modifyDto) {
        //1.根据ID查询印绣花信息
        ModelPrintEmbroidery modelPrintEmbroidery = biz.queryById(modifyDto.getId());
        if (modelPrintEmbroidery == null) {
            throw new ServiceException("没有找到对应的印绣花信息");
        }

        //2.校验印绣花是否存在重复数据(印绣花编码|类型|部位代码|使用部位|印绣花厂组合唯一)
        List<ModelPrintEmbroidery> modelPrintEmbroideryList = biz.queryList(ModelPrintEmbroideryQueryDto.builder()
                .modelId(modifyDto.getModelId())
                .printEmbroideryNo(modifyDto.getPrintEmbroideryNo())
                .printEmbroideryType(modifyDto.getPrintEmbroideryType())
                .partCode(modifyDto.getPartCode())
                .usePart(modifyDto.getUsePart())
                .customerName(modifyDto.getCustomerName())
                .neId(modifyDto.getId())
                .build());
        if (CollUtil.isNotEmpty(modelPrintEmbroideryList)) {
            throw new ServiceException("已存在(印绣花编码|类型|部位代码|使用部位|印绣花厂)组合唯一印绣花数据");
        }

        //3.更新印绣花数据
        Boolean updateFlg = biz.update(modifyDto);
        if (!updateFlg) {
            return Boolean.FALSE;
        }

        //4.同步更新印绣花任务数据
        List<ModelSamplingTaskEmbroidery> taskEmbroideryList = modelSamplingTaskEmbroideryBiz.queryList(
                ModelSamplingTaskEmbroideryQueryDto.builder()
                        .modelId(modelPrintEmbroidery.getModelId())
                        .printEmbroideryNo(modelPrintEmbroidery.getPrintEmbroideryNo())
                        .printEmbroideryType(modelPrintEmbroidery.getPrintEmbroideryType())
                        .partCode(modelPrintEmbroidery.getPartCode())
                        .usePart(modelPrintEmbroidery.getUsePart())
                        .customerName(modelPrintEmbroidery.getCustomerName())
                        .build()
        );

        if (CollUtil.isEmpty(taskEmbroideryList)) {
            return Boolean.TRUE;
        }

        //批量更新需要修改的印绣花数据
        taskEmbroideryList.forEach(f -> {
            f.setPrintEmbroideryType(modifyDto.getPrintEmbroideryType());
            f.setPrintEmbroideryNo(modifyDto.getPrintEmbroideryNo());
            f.setPrintEmbroiderySpecification(modifyDto.getPrintEmbroiderySpecification());
            f.setPrintEmbroiderySize(modifyDto.getPrintEmbroiderySize());
            f.setUsePart(modifyDto.getUsePart());
            f.setPartCode(modifyDto.getPartCode());
            f.setUnit(modifyDto.getUnit());
            f.setCustomerName(modifyDto.getCustomerName());
            f.setTemperature(modifyDto.getTemperature());
            f.setNumber(modifyDto.getNumber());
        });

        return modelSamplingTaskEmbroideryBiz.updateBatchById(taskEmbroideryList);
    }

    /**
     * 根据ID删除印绣花数据
     *
     * @param id
     * @return
     */
    @Override
    public Boolean delete(String id) {
        //1.查询印绣花数据
        ModelPrintEmbroidery modelPrintEmbroidery = biz.queryById(id);
        if (modelPrintEmbroidery == null) {
            return Boolean.TRUE;
        }

        //2.删除印绣花数据
        Boolean deleteFlg = biz.delete(id);
        if (!deleteFlg) {
            return false;
        }

        //3.同步删除印绣花任务数据
        ModelSamplingTaskEmbroideryQueryDto queryDto = ModelSamplingTaskEmbroideryQueryDto.builder()
                .modelId(modelPrintEmbroidery.getModelId())
                .printEmbroideryNo(modelPrintEmbroidery.getPrintEmbroideryNo())
                .printEmbroideryType(modelPrintEmbroidery.getPrintEmbroideryType())
                .partCode(modelPrintEmbroidery.getPartCode())
                .usePart(modelPrintEmbroidery.getUsePart())
                .customerName(modelPrintEmbroidery.getCustomerName())
                .build();
        List<ModelSamplingTaskEmbroidery> taskEmbroideryList = modelSamplingTaskEmbroideryBiz.queryList(queryDto);

        if (CollUtil.isEmpty(taskEmbroideryList)) {
            return Boolean.TRUE;
        }

        //根据ID批量删除数据
        List<String> ids = taskEmbroideryList.stream()
                .map(ModelSamplingTaskEmbroidery::getId)
                .collect(Collectors.toList());
        return modelSamplingTaskEmbroideryBiz.removeByIds(ids);
    }

    /**
     * 校验导入数据
     *
     * @param importMapList
     * @param modelId
     */
    private void checkDuplicateEmbroideryNo(List<ModelPrintEmbroideryPostVo> importMapList, String modelId) {
        //1.校验本次导入数据内部重复(印绣花编号|类型|使用部位|部位代码|印绣花厂组合唯一)
        Set<String> embroideryNoSet = new HashSet<>();
        importMapList.forEach(f -> {
            if (StrUtil.isBlank(f.getPrintEmbroideryNo())
                    || StrUtil.isBlank(f.getPrintEmbroideryType())
                    || StrUtil.isBlank(f.getUsePart())
                    || StrUtil.isBlank(f.getPartCode())
                    || StrUtil.isBlank(f.getCustomerName())) {
                throw new ServiceException("印绣花导入(印绣花编号|类型|使用部位|部位代码|印绣花厂)数据必填");
            }

            embroideryNoSet.add(f.getPrintEmbroideryNo() + "-" + f.getPrintEmbroideryType() + "-"
                    + f.getUsePart() + "-" + f.getPartCode() + "-" + f.getCustomerName());
        });

        if (CollUtil.isEmpty(embroideryNoSet) || embroideryNoSet.size() != importMapList.size()) {
            throw new ServiceException("印绣花导入(印绣花编号|类型|使用部位|部位代码|印绣花厂)组合唯一重复数据");
        }

        //2.校验数据库中重复(印绣花编号|类型|使用部位|部位代码|印绣花厂组合唯一)
        List<ModelPrintEmbroidery> modelPrintEmbroideryList = biz.queryList(ModelPrintEmbroideryQueryDto.builder()
                .modelId(modelId)
                .build());
        if (CollUtil.isEmpty(modelPrintEmbroideryList)) {
            return;
        }

        Set<String> modelPrintEmbroiderySet = modelPrintEmbroideryList.stream()
                .map(f -> f.getPrintEmbroideryNo() + "-"
                        + f.getPrintEmbroideryType() + "-"
                        + f.getUsePart() + "-"
                        + f.getPartCode() + "-"
                        + f.getCustomerName())
                .collect(Collectors.toSet());

        //导入数据与数据库中重复校验(两个集合存在交集证明存在重复数据)
        Set<String> intersection = SetUtils.intersection(embroideryNoSet, modelPrintEmbroiderySet);
        if (CollUtil.isNotEmpty(intersection)) {
            throw new ServiceException("库中已存在(印绣花编号|类型|使用部位|部位代码|印绣花厂)组合唯一印绣花数据:" + intersection);
        }
    }
    @Override
    public Boolean compareEmbroidery(List<ModelPrintEmbroidery> viewDtoList,ModelPrintEmbroideryQueryDto queryModelPrintEmbroideryDto) {
        ModelViewDto modelViewDto = modelClient.queryById(queryModelPrintEmbroideryDto.getModelId());
        ThirdEScmQueryStyleDto queryEscm = new ThirdEScmQueryStyleDto();
        queryEscm.setStage(modelViewDto.getStageDictionaryDetailName());
        queryEscm.setSeason(modelViewDto.getQuarterDictionaryDetailName());
        queryEscm.setStyleNo(modelViewDto.getModelCode());

        List<ThirdEScmBomDto> escmBomList = getThirdEScmBomDtos(queryEscm);

        // 解析 getYxhInfo 数据
        List<ModelPrintEmbroidery> escmEmbroideryList = getModelPrintEmbroideries(escmBomList, modelViewDto);
        if (CollUtil.isEmpty(escmEmbroideryList)) {
            throw new ServiceException("ESCM接口未返回有效的印绣花数据，无法进行比对。");
        }

        // 构建 viewDtoList 和 escmEmbroideryList 的唯一键映射
        Map<String, ModelPrintEmbroidery> viewDtoMap = viewDtoList.stream()
                .collect(Collectors.toMap(this::buildUniqueKey, e -> e, (existing, replacement) -> existing));
        Map<String, ModelPrintEmbroidery> escmDtoMap = escmEmbroideryList.stream()
                .collect(Collectors.toMap(this::buildUniqueKey, e -> e, (existing, replacement) -> existing));

        // 找到 viewDtoMap 和 escmDtoMap 的交集键
        Set<String> commonKeys = new HashSet<>(viewDtoMap.keySet());
        commonKeys.addAll(escmDtoMap.keySet());

        if (CollUtil.isEmpty(commonKeys)) {
            throw new ServiceException("该款式在本地与ESCM系统中没有匹配的印绣花数据，无法进行比对更新。");
        }
        // 比对交集键对应的值并找出有变化的数据
        boolean isUpdated = false;
        for (String key : commonKeys) {

            ModelPrintEmbroidery viewEmbroidery = viewDtoMap.get(key);
            ModelPrintEmbroidery escmEmbroidery = escmDtoMap.get(key);

            if (viewEmbroidery == null &&  escmEmbroidery != null){
                //新增印绣花数据
                biz.save(escmEmbroidery);
                //新增任务印绣花数据
                isUpdated = true;
                continue;
            }else if (viewEmbroidery != null && escmEmbroidery == null){
                //删除印绣花数据
                biz.removeById(viewEmbroidery.getId());
                //删除任务印绣花数据
                isUpdated = true;
                continue;
            }

            // 比对字段
                boolean isChanged = isIsChanged(viewEmbroidery, escmEmbroidery);
            if (isChanged) {
                isUpdated = true;
                // 更新 viewEmbroidery 的字段
                viewEmbroidery.setPrintEmbroideryNo(escmEmbroidery.getPrintEmbroideryNo());
                viewEmbroidery.setPrintEmbroideryType(escmEmbroidery.getPrintEmbroideryType());
                viewEmbroidery.setEmbroideryProperties(escmEmbroidery.getEmbroideryProperties());
                viewEmbroidery.setPrintEmbroiderySpecification(escmEmbroidery.getPrintEmbroiderySpecification());
                viewEmbroidery.setPrintEmbroiderySize(escmEmbroidery.getPrintEmbroiderySize());
                viewEmbroidery.setUsePart(escmEmbroidery.getUsePart());
                viewEmbroidery.setUnit(escmEmbroidery.getUnit());
                viewEmbroidery.setNumber(escmEmbroidery.getNumber());
                viewEmbroidery.setCustomerName(escmEmbroidery.getCustomerName());
                viewEmbroidery.setTemperature(escmEmbroidery.getTemperature());
                viewEmbroidery.setPartCode(escmEmbroidery.getPartCode());


                // 执行更新操作，只更新有变动的字段手动赋值
                ModelPrintEmbroideryModifyDto modifyDto = new ModelPrintEmbroideryModifyDto();
                modifyDto.setId(viewEmbroidery.getId());
                modifyDto.setPrintEmbroideryNo(viewEmbroidery.getPrintEmbroideryNo());
                modifyDto.setPrintEmbroideryType(viewEmbroidery.getPrintEmbroideryType());
                modifyDto.setEmbroideryProperties(viewEmbroidery.getEmbroideryProperties());
                modifyDto.setPrintEmbroiderySpecification(viewEmbroidery.getPrintEmbroiderySpecification());
                modifyDto.setPrintEmbroiderySize(viewEmbroidery.getPrintEmbroiderySize());
                modifyDto.setUsePart(viewEmbroidery.getUsePart());
                modifyDto.setPartCode(viewEmbroidery.getPartCode());
                modifyDto.setUnit(viewEmbroidery.getUnit());
                modifyDto.setNumber(viewEmbroidery.getNumber());
                modifyDto.setCustomerName(viewEmbroidery.getCustomerName());
                modifyDto.setTemperature(viewEmbroidery.getTemperature());
                boolean updateResult = biz.update(modifyDto);
                if (!updateResult) {
                    throw new ServiceException("更新印绣花记录失败，ID: " + viewEmbroidery.getId());
                }
            }
        }

        return isUpdated;
    }

    private static boolean isIsChanged(ModelPrintEmbroidery viewEmbroidery, ModelPrintEmbroidery escmEmbroidery) {
        return !Objects.equals(viewEmbroidery.getPrintEmbroideryNo(), escmEmbroidery.getPrintEmbroideryNo()) ||
                !Objects.equals(viewEmbroidery.getPrintEmbroideryType(), escmEmbroidery.getPrintEmbroideryType()) ||
                !Objects.equals(viewEmbroidery.getEmbroideryProperties(), escmEmbroidery.getEmbroideryProperties()) ||
                !Objects.equals(viewEmbroidery.getPrintEmbroiderySpecification(), escmEmbroidery.getPrintEmbroiderySpecification()) ||
                !Objects.equals(viewEmbroidery.getPrintEmbroiderySize(), escmEmbroidery.getPrintEmbroiderySize()) ||
                !Objects.equals(viewEmbroidery.getUsePart(), escmEmbroidery.getUsePart()) ||
                !Objects.equals(viewEmbroidery.getUnit(), escmEmbroidery.getUnit()) ||
                !Objects.equals(viewEmbroidery.getNumber(), escmEmbroidery.getNumber()) ||
                !Objects.equals(viewEmbroidery.getCustomerName(), escmEmbroidery.getCustomerName()) ||
                !Objects.equals(viewEmbroidery.getTemperature(), escmEmbroidery.getTemperature()) ||
                !Objects.equals(viewEmbroidery.getPartCode(), escmEmbroidery.getPartCode());
    }

    private static List<ModelPrintEmbroidery> getModelPrintEmbroideries(List<ThirdEScmBomDto> escmBomList, ModelViewDto modelViewDto) {
        List<ModelPrintEmbroidery> escmEmbroideryList = new ArrayList<>();
        for (ThirdEScmBomDto bomDto : escmBomList) {
            for (ThirdEScmBomYxhDto yxhInfo : bomDto.getYxhInfo()) { // 修改此处类型
                if (IGNORE_PRINT_EMBROIDERY_NO.equals(yxhInfo.getIndEmbNo())) {
                    // 忽略印绣花编号 DP
                    continue;
                }
                ModelPrintEmbroidery embroidery = new ModelPrintEmbroidery();

                // 设置每个字段
                embroidery.setPrintEmbroideryNo(yxhInfo.getIndEmbNo());
                embroidery.setPrintEmbroideryType(yxhInfo.getIndEmbType()); // 印花类型
                embroidery.setEmbroideryProperties(yxhInfo.getIndEmbPro()); // 印花性质
                embroidery.setPrintEmbroiderySpecification(yxhInfo.getTecRequirement()); // 工艺要求
                embroidery.setPrintEmbroiderySize(yxhInfo.getSize()); // 印花尺寸
                embroidery.setUsePart(yxhInfo.getAppPart()); // 使用部位
                embroidery.setUnit(yxhInfo.getIndEmbUnit()); // 单位
                embroidery.setNumber(Integer.valueOf(yxhInfo.getIndEmbNum())); // 个数
                embroidery.setCustomerName(yxhInfo.getSupplierYH()); // 供应商
                String highestTemp = yxhInfo.getHighestTemp();
                if (StrUtil.isNotBlank(highestTemp)) {
                    embroidery.setTemperature(new BigDecimal(highestTemp));
                } else {
                    embroidery.setTemperature(null); // 或者 null，根据业务需求决定
                }
                embroidery.setPartCode(yxhInfo.getPartCode()); // 部位代码
                embroidery.setModelCode(modelViewDto.getModelCode());
                embroidery.setModelId(modelViewDto.getId());

                escmEmbroideryList.add(embroidery);
            }
        }
        return escmEmbroideryList;
    }

    private List<ThirdEScmBomDto> getThirdEScmBomDtos(ThirdEScmQueryStyleDto queryEscm) {
        List<ThirdEScmBomDto> escmBomList = thirdEScmClient.getBomByStyleNo(queryEscm);
        if (escmBomList == null || escmBomList.isEmpty()) {
            throw new CheckedException("获取Bom信息为空");
        }
        return escmBomList;
    }

    // 定义 buildUniqueKey 方法
    private String buildUniqueKey(ModelPrintEmbroidery embroidery) {
        return String.join("-",
                embroidery.getPrintEmbroideryNo(),
                embroidery.getPrintEmbroideryType(),
                embroidery.getPartCode(),
                embroidery.getUsePart(),
                embroidery.getCustomerName()
        );
    }

    /**
     * 下达任务生成绣印花任务
     *
     * @param modifyDto 模型印绣花修改
     * @return {@link Boolean }
     */
    @Override
    public Boolean releaseTask(ModelPrintEmbroideryModifyDto modifyDto) {
        // 查询款式信息
        ModelViewDto modelViewDto = modelClient.queryById(modifyDto.getModelId());
        if (modelViewDto == null) {
            throw new ServiceException("查询款式失败");
        }
        // 查询当前的绣印花数据
        ModelPrintEmbroidery embroidery = biz.queryById(modifyDto.getId());
        if (embroidery == null) {
            throw new ServiceException("查询绣印花数据失败");
        }

        // 查询当前阶段对应的打样任务
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryByModel(ModelSamplingTaskQueryDto.builder()
                .modelId(modifyDto.getModelId()).frequency(modifyDto.getFrequency()).build());
        if (modelSamplingTask == null) {
            throw new ServiceException("查询打样任务失败:数据查询为空");
        }

        // 查询印绣花任务表
        List<ModelSamplingTaskEmbroidery> taskEmbroideryList = modelSamplingTaskEmbroideryBiz.queryList(ModelSamplingTaskEmbroideryQueryDto
                .builder().sampleingTaskId(modelSamplingTask.getId())
                .printEmbroideryNo(embroidery.getPrintEmbroideryNo())
                .partCode(embroidery.getPartCode()).build());
        Set<String> taskEmbroideryKey = new HashSet<>();
        if (CollUtil.isNotEmpty(taskEmbroideryList)) {
            taskEmbroideryKey = taskEmbroideryList.stream().map(m ->
                    m.getArticleNo() +
                            "_" + m.getMaterialCode() +
                            "_" + m.getMaterialName() +
                            "_" + m.getPartCode() +
                            "_" + m.getPrintEmbroideryNo() +
                            "_" + m.getPrintEmbroiderySpecification()
            ).collect(Collectors.toSet());
        }

        //查询需要同步印绣花任务的货号数据
        List<String> filterArticleNoList = new ArrayList<>();
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskId(modelSamplingTask.getId()).build());
        if (CollUtil.isNotEmpty(modelDetailSizes)){
            filterArticleNoList.addAll(modelDetailSizes.stream().map(ModelDetailSize::getArticleNo).distinct().toList());
        }


        // 查询打样任务BOM表
        List<ModelSamplingTaskBom> modelSamplingTaskBomList = taskBomBiz.queryList(ModelSamplingTaskBomQueryDto.builder().modelId(modelViewDto.getModelId())
                .sampleingTaskId(modelSamplingTask.getId()).partCode(embroidery.getPartCode()).build());
        if (CollUtil.isEmpty(modelSamplingTaskBomList)) {
            throw new ServiceException("查询打样任务BOM表数据为空,不发下推印绣花任务！");
        }
        List<ModelSamplingTaskEmbroideryAddDto> taskEmbroideryAddDtoList = new ArrayList<>();
        for (ModelSamplingTaskBom taskBom : modelSamplingTaskBomList) {
            if (taskEmbroideryKey.contains(taskBom.getArticleNo() +
                    "_" + taskBom.getMaterialCode() +
                    "_" + taskBom.getMaterialName() +
                    "_" + taskBom.getPartCode() +
                    "_" + embroidery.getPrintEmbroideryNo() +
                    "_" + embroidery.getPrintEmbroiderySpecification())) {
                continue;
            }

            //过滤没有订单细码的货号
            if (!filterArticleNoList.contains(taskBom.getArticleNo())){
                continue;
            }

            ModelSamplingTaskEmbroideryAddDto embroideryAddDto = ModelSamplingTaskEmbroideryAddDto
                    .builder()
                    .sampleingTaskId(modelSamplingTask.getId())
                    .modelId(modelViewDto.getId())
                    .modelCode(modelViewDto.getModelCode())
                    .colorGroupId(taskBom.getColorGroupId())
                    .articleNo(taskBom.getArticleNo())
                    .colorName(taskBom.getColorName())
                    .materialId(taskBom.getMaterialId())
                    .materialCode(taskBom.getMaterialCode())
                    .materialName(taskBom.getMaterialName())
                    .itemColor(taskBom.getItemColor())
                    .bigCategoryCode(taskBom.getBigCategoryCode())
                    .bigCategoryName(taskBom.getBigCategoryName())
                    .printEmbroideryType(embroidery.getPrintEmbroideryType())
                    .printEmbroideryNo(embroidery.getPrintEmbroideryNo())
                    .printEmbroiderySpecification(embroidery.getPrintEmbroiderySpecification())
                    .printEmbroiderySize(embroidery.getPrintEmbroiderySize())
                    .usePart(embroidery.getUsePart())
                    .partCode(embroidery.getPartCode())
                    .unit(embroidery.getUnit())
                    .number(embroidery.getNumber())
                    .customerName(embroidery.getCustomerName())
                    .temperature(embroidery.getTemperature())
                    .quarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName())
                    .quarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode())
                    .stageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName())
                    .stageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode())
                    .brandId(modelViewDto.getBrandId())
                    .brandName(modelViewDto.getBrandName())
                    .knitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode())
                    .knitWovenName(modelViewDto.getKnitWovenDictionaryDetailName())
                    .seriesId(modelViewDto.getSeriesId())
                    .seriesName(modelViewDto.getSeriesName())
                    .businessPieceId(modelViewDto.getBusinessPieceId())
                    .businessPieceName(modelViewDto.getBusinessPieceName())
                    .productLine(modelViewDto.getProductLine())
                    .repeatType(modelSamplingTask.getRepeatType())
                    .build();
            taskEmbroideryAddDtoList.add(embroideryAddDto);
        }
        if (CollUtil.isEmpty(taskEmbroideryAddDtoList)) {
            return true;
        }

        return modelSamplingTaskEmbroideryBiz.batchAdd(taskEmbroideryAddDtoList);
    }

    @Override
    public boolean copyModelEmbroidery(String sourceModelId, String targetModelId) {
        if (StrUtil.isBlank(sourceModelId) || StrUtil.isBlank(targetModelId)) {
            throw new ServiceException("源和目标款式ID都不能为空");
        }
        if (sourceModelId.equals(targetModelId)) {
            throw new ServiceException("源和目标款式ID不能相同");
        }

        // 1. Validate models
        ModelViewDto sourceModel = modelClient.queryById(sourceModelId);
        if (sourceModel == null) {
            throw new ServiceException("源款式不存在");
        }
        ModelViewDto targetModel = modelClient.queryById(targetModelId);
        if (targetModel == null) {
            throw new ServiceException("目标款式不存在");
        }

        // 2. Get source items
        List<ModelPrintEmbroidery> sourceItems = biz.queryList(ModelPrintEmbroideryQueryDto.builder().modelId(sourceModelId).build());
        if (CollUtil.isEmpty(sourceItems)) {
            log.info("源款式 [{}] 下没有印绣花数据，无需复制。", sourceModel.getModelCode());
            return true;
        }

        List<ModelPrintEmbroideryAddDto> itemsToCreate = new ArrayList<>();

        // 3. Transform and validate each item
        for (ModelPrintEmbroidery sourceItem : sourceItems) {
            // 3a. Check for duplicates in target model
            List<ModelPrintEmbroidery> existingTargetItems = biz.queryList(ModelPrintEmbroideryQueryDto.builder()
                    .modelId(targetModelId)
                    .printEmbroideryNo(sourceItem.getPrintEmbroideryNo())
                    .printEmbroideryType(sourceItem.getPrintEmbroideryType())
                    .partCode(sourceItem.getPartCode())
                    .usePart(sourceItem.getUsePart())
                    .customerName(sourceItem.getCustomerName())
                    .build());

            if (CollUtil.isNotEmpty(existingTargetItems)) {
                log.warn("目标款式 [{}] 已存在相同的印绣花数据，跳过复制: {}", targetModel.getModelCode(), sourceItem.getPrintEmbroideryNo());
                continue;
            }

            // 3b. Create new AddDto
            ModelPrintEmbroideryAddDto newItem = ModelPrintEmbroideryMapper.INSTANCE.entity2AddDto(sourceItem);

            // 3c. Set target model info
            newItem.setModelId(targetModel.getId());
            newItem.setModelCode(targetModel.getModelCode());
            itemsToCreate.add(newItem);
        }

        // 4. Batch add and sync all collected items
        if (CollUtil.isNotEmpty(itemsToCreate)) {
            biz.batchAdd(itemsToCreate);
            return syncPrintEmbroidery(targetModel, itemsToCreate);
        }

        return true;
    }
}
