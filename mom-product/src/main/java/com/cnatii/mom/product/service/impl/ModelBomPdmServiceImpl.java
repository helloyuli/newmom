package com.cnatii.mom.product.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.pdm.PdmModelBomImportType;
import com.cnatii.mom.common.pdm.client.ModelSamplingTaskBomClient;
import com.cnatii.mom.common.pdm.client.PdmMaterialClient;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskBomModifyDto;
import com.cnatii.mom.common.pdm.dto.query.MaterialQueryDto;
import com.cnatii.mom.common.pdm.dto.view.MaterialViewDto;
import com.cnatii.mom.common.product.dto.add.ModelBomAddDto;
import com.cnatii.mom.common.product.dto.add.ModelBomItemAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelBomItemModifyDto;
import com.cnatii.mom.common.product.dto.modify.ModelBomModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelBomItemQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.sap.ThirdSapCreateBomDto;
import com.cnatii.mom.common.third.dto.sap.ThirdSapCreateBomParam;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.ModelBomBiz;
import com.cnatii.mom.product.biz.ModelBomItemBiz;
import com.cnatii.mom.product.biz.ModelColourGroupBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelBom;
import com.cnatii.mom.product.entity.ModelBomItem;
import com.cnatii.mom.product.entity.ModelColourGroup;
import com.cnatii.mom.product.mapper.ModelBomMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelBomPdmService;
import com.cnatii.mom.product.service.ModelBomService;
import com.cnatii.mom.product.service.ModelPdmService;
import com.cnatii.mom.product.vo.input.ModelBomCopyPostVo;
import com.cnatii.mom.product.vo.input.ModelBomPostVo;
import com.cnatii.mom.product.vo.input.ModelBomPutVo;
import com.cnatii.mom.product.vo.output.ModelBomPdmGetVo;
import com.cnatii.mom.product.vo.output.ModelColourGroupSampleGetVo;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.query.ModelBomQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 款式基础信息-BOM表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Service
@Slf4j
public class ModelBomPdmServiceImpl implements ModelBomPdmService {

    @Resource
    private ModelBomService modelBomService;

    @Resource
    private ModelBomItemBiz modelBomItemBiz;

    @Resource
    private PdmMaterialClient pdmMaterialClient;

    @Resource
    private ModelBomBiz modelBomBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private ThirdSapClient thirdSapClient;

    @Resource
    private ModelPdmService modelPdmService;
    @Resource
    private ModelSamplingTaskBomClient modelSamplingTaskBomClient;
    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    /**
     * 根据条件查询款式基础信息-BOM表列表(按照颜色进行tab切换)
     *
     * @param queryModelBomVo
     * @return
     */
    @Override
    public RestResult<List<ModelBomPdmGetVo>> queryModelColourGroupList(ModelBomQueryVo queryModelBomVo) {

        ModelBomQueryDto queryModelBomDto = ModelBomMapper.INSTANCE.queryVo2Dto(queryModelBomVo);

        //1、信息转换处理
        queryModelBomDto.setSortColumn("+createTime");
        if (StrUtil.isNotBlank(queryModelBomVo.getStyleId())) {
            queryModelBomDto.setModelId(queryModelBomVo.getStyleId());
        }
        if (StrUtil.isNotBlank(queryModelBomVo.getArticleNo())) {
            queryModelBomDto.setColourArticleNo(queryModelBomVo.getArticleNo());
        }
        queryModelBomDto.setId(null);
        //3、查询处理
        List<ModelBomViewDto> modelBomViewDtoList = modelBomService.queryModelColourGroupList(queryModelBomDto);
        if (CollUtil.isEmpty(modelBomViewDtoList)) {
            return RestResult.success(null);
        }

        // 查询款式信息
        ModelGetVo modelGetVo = modelPdmService.queryById(queryModelBomVo.getModelId());
        if (modelGetVo == null) {
            return RestResult.success(null);
        }


        //物料统计
        Map<String, MaterialViewDto> materialViewDtoMap = new HashMap<>();
        List<MaterialViewDto> materialViewDtos = pdmMaterialClient.queryList(MaterialQueryDto.builder().materialCodeList(modelBomViewDtoList.stream().map(ModelBomViewDto::getMaterialCode).collect(Collectors.toList())).build());
        if (CollUtil.isNotEmpty(materialViewDtos)) {
            materialViewDtoMap = materialViewDtos.stream().collect(Collectors.toMap(m -> m.getMaterialCode() + "_" + m.getColor(), Function.identity(), (m1, m2) -> m1));
        }

        //数据转换
        List<ModelBomPdmGetVo> modelBomPdmGetVos = BeanUtil.copyToList(modelBomViewDtoList, ModelBomPdmGetVo.class);

        Map<String, MaterialViewDto> finalMaterialViewDtoMap = materialViewDtoMap;
        modelBomPdmGetVos.forEach(f -> {
            f.setKey(f.getId());
            //物料库存赋值
            MaterialViewDto materialViewDto = finalMaterialViewDtoMap.get(f.getMaterialCode() + "_" + f.getItemColour());
            if (ObjectUtil.isNotEmpty(materialViewDto)) {
                f.setInventoryNumber(materialViewDto.getInventoryNumber());
            }

            // 预计用量 =任务件数*单件用量
            if (f.getExpectedQty() == null) {
                if (modelGetVo.getOrderNum() != null && f.getOneAmountUsed() != null) {
                    f.setExpectedQty(new BigDecimal(modelGetVo.getOrderNum()).multiply(f.getOneAmountUsed()));
                } else {
                    f.setExpectedQty(BigDecimal.ZERO);
                }
            } else {
                f.setExpectedQty(f.getExpectedQty());
            }

            // 默认=预计用量
            if (f.getDeliveryQty() == null) {
                f.setDeliveryQty(f.getExpectedQty());
            } else {
                f.setDeliveryQty(f.getDeliveryQty());
            }
            // 默认当天
            if (f.getDeliveryDate() == null) {
                f.setDeliveryDate(LocalDate.now());
            } else {
                f.setDeliveryDate(f.getDeliveryDate());
            }
            // 出库数量 默认=0
            if (f.getOutboundQty() == null) {
                f.setOutboundQty(BigDecimal.ZERO);
            } else {
                f.setOutboundQty(f.getOutboundQty());
            }
            // 剩余数量 =收货数量-出库数量
            if (f.getSurplusQty() == null) {
                f.setSurplusQty(f.getDeliveryQty().subtract(f.getOutboundQty()));
            } else {
                f.setSurplusQty(f.getSurplusQty());
            }
        });

        return RestResult.success(modelBomPdmGetVos);

    }

    @Override
    public RestResult<List<ModelColourGroupSampleGetVo>> queryModelColourGroupPage(ModelBomQueryVo queryModelBomVo) {
        ModelColourGroupQueryDto queryModelBomDto = ModelColourGroupQueryDto.builder()
                .index(queryModelBomVo.getIndex())
                .size(queryModelBomVo.getSize())
                .build();

        List<String> modelIds = buildModelIdListForQuery(queryModelBomVo);
        if (modelIds == null) { // Indicates that the initial model query returned no results
            return RestResult.success(null);
        }
        queryModelBomDto.setModelIdList(modelIds);
        //sql注入
        queryModelBomDto.setSortColumn(queryModelBomVo.getSortColumn());
        queryModelBomDto.setNeModelId(queryModelBomVo.getExcludeModelId());

        PageInfo<ModelColourGroupViewDto> pageInfo = modelColourGroupBiz.queryModelColourGroupPage(queryModelBomDto);
        List<ModelColourGroupSampleGetVo> getVoList = Optional.ofNullable(pageInfo.getList()).orElseGet(List::of).stream()
                .map(dto -> ModelColourGroupSampleGetVo.builder()
                        .id(dto.getId())
                        .modelId(dto.getModelId())
                        .modelCode(dto.getModelCode())
                        .colourArticleNo(dto.getColourArticleNo())
                        .itemColour(dto.getColourDetails())
                        .createName(dto.getCreateName())
                        .createTime(dto.getCreateTime())
                        .build())
                .toList();

        enrichResultWithModelData(getVoList);
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    private List<String> buildModelIdListForQuery(ModelBomQueryVo queryVo) {
        List<String> modelIds = new ArrayList<>();
        if (StrUtil.isNotBlank(queryVo.getQuarterDictionaryDetailCode()) ||
                StrUtil.isNotBlank(queryVo.getBrandId()) ||
                StrUtil.isNotBlank(queryVo.getStageDictionaryDetailCode()) ||
                StrUtil.isNotBlank(queryVo.getLikeModelCode())) {

            List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder()
                    .likeModelCode(queryVo.getLikeModelCode())
                    .eqBrandId(queryVo.getBrandId())
                    .eqQuarterDictionaryDetailCode(queryVo.getQuarterDictionaryDetailCode())
                    .eqStageDictionaryDetailCode(queryVo.getStageDictionaryDetailCode())
                    .build());

            if (CollUtil.isEmpty(modelList)) {
                return null; // Return null to signify no models found
            }
            modelIds.addAll(modelList.stream().map(Model::getId).toList());
        }

        modelIds.add(queryVo.getStyleId());
        return modelIds.stream().filter(StrUtil::isNotBlank).distinct().toList();
    }

    private void enrichResultWithModelData(List<ModelColourGroupSampleGetVo> voList) {
        if (CollUtil.isEmpty(voList)) {
            return;
        }

        List<String> modelIds = voList.stream().map(ModelColourGroupSampleGetVo::getModelId).distinct().toList();
        Map<String, Model> modelMap = Optional.ofNullable(modelBiz.queryList(ModelQueryDto.builder().idList(modelIds).build()))
                .orElseGet(List::of)
                .stream().collect(Collectors.toMap(Model::getId, Function.identity()));

        if (CollectionUtil.isNotEmpty(modelMap)) {
            voList.forEach(getVo -> {
                Model model = modelMap.get(getVo.getModelId());
                if (model != null) {
                    getVo.setModelCode(model.getModelCode());
                    getVo.setBrandName(model.getBrandName());
                    getVo.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
                    getVo.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
                }
            });
        }
    }


    /**
     * 款式BOM新增单条数据
     *
     * @param postModelBomVo 新增数据
     * @return
     */
    @Override
    public Boolean insertModelBom(ModelBomPostVo postModelBomVo) {
        ModelBomAddDto addDto = ModelBomMapper.INSTANCE.postVo2Dto(postModelBomVo);

        addDto.setId(IdUtil.getSnowflakeNextIdStr());
        //新增处理
        Boolean insertModelBom = modelBomService.insertModelBom(addDto);

        //判断开发订单是否有创建，如果有把新增的任务传过去
        try {
            Boolean syncFlag = modelSamplingTaskBomClient.syncTaskBom(ModelSamplingTaskBomModifyDto.builder()
                    .bomIdList(addDto.getAddBomIdList())
                    .modelId(postModelBomVo.getModelId())
                    .build());
        } catch (Exception e) {
            //不能影响其他新增
        }

        return insertModelBom;
    }

    /**
     * 删除
     *
     * @param id
     * @return
     */
    @Override
    public Boolean delete(String id) {
        return modelBomService.delete(id);
    }

    /**
     * 修改
     *
     * @param putModelBomVo
     * @return
     */
    @Override
    public Boolean updateModelBom(ModelBomPutVo putModelBomVo) {
        ModelBomModifyDto modelBomModifyDto = ModelBomMapper.INSTANCE.putVo2Dto(putModelBomVo);
        return modelBomService.updateModelBom(modelBomModifyDto);
    }

    /**
     * 批量修改
     *
     * @param putVoList
     * @return
     */
    @Override
    public Boolean batchUpdateModelBom(List<ModelBomPutVo> putVoList) {

        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        putVoList.forEach(f -> {
            Boolean updateFlg = this.updateModelBom(f);
            if (!updateFlg) {
                atomicBoolean.set(false);
            }
        });

        return atomicBoolean.get();
    }

    /**
     * 导入
     *
     * @param file
     * @param modelId
     * @return
     */
    @Override
    public RestResult<String> importExcel(MultipartFile file, String modelId, PdmModelBomImportType importType) {
        return modelBomService.importExcel(file, modelId, true, importType);
    }

    @Override
    public void exportExcel(String modelId, HttpServletResponse response) {
        modelBomService.exportBomExcel(modelId, response);
    }

    /**
     * 分配数量
     *
     * @param putModelBomVo
     * @return
     */
    @Override
    public Boolean allocationNumber(ModelBomPutVo putModelBomVo) {

        ModelBomItem modelBomItem = modelBomItemBiz.queryByModel(ModelBomItemQueryDto.builder().modelBomId(putModelBomVo.getId()).eqItemColour(putModelBomVo.getItemColour()).build());
        if (ObjectUtil.isEmpty(modelBomItem)) {
            throw new ServiceException("查询不到当前颜色的bom明细");
        }

        ModelBomModifyDto modelBomModifyDto = ModelBomMapper.INSTANCE.putVo2Dto(putModelBomVo);
        modelBomBiz.update(modelBomModifyDto);
        //更新单位用量、用量单位、备注、分配库存
//        modelBomBiz.updateById(ModelBom.builder().id(putModelBomVo.getId()).oneAmountUsed(putModelBomVo.getOneAmountUsed()).unit(putModelBomVo.getUnit()).memo(putModelBomVo.getMemo()).build());

        return modelBomItemBiz.update(ModelBomItemModifyDto.builder().id(modelBomItem.getId()).allocationNumber(putModelBomVo.getAllocationNumber()).build());
    }

    /**
     * 将bom同步到sap
     *
     * @param queryDto 查询dto
     */
    @Override
    public String syncBomToSap(ModelBomQueryDto queryDto) {
        if (CollUtil.isEmpty(queryDto.getModelIdList())) {
            throw new CheckedException("款主键不能为空");
        }
        //1. 获取还需要推送SAP的bom
        List<ModelBom> bomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelIdList(queryDto.getModelIdList())
                .syncSapFlag(BooleanEnum.NO.getIntCode()).build());
        if (CollUtil.isEmpty(bomList)) {
            throw new CheckedException("没有可以同步到SAP的BOM");
        }
        //2. 获取款式
        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(queryDto.getModelIdList()).build());
        if (models.isEmpty()) {
            throw new CheckedException("款式异常，查不出对应款式，请查验数据");
        }

        //3. 组装款式键值对
        Map<String, Model> modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity(), (m1, m2) -> m1));

        //4. 组装回传参数
        List<ThirdSapCreateBomParam> bomParamList = getThirdSapCreateBomParams(bomList, modelMap);

        //5. 调用回传接口
        List<ThirdSapCreateBomDto> rspDtoList = thirdSapClient.createBom(bomParamList);

        List<ModelBom> updateList = bomList.stream().filter(i -> ObjectUtil.equal(i.getSyncSapFlag(), BooleanEnum.YES.getIntCode())).toList();
        if (CollUtil.isNotEmpty(updateList)) {
            modelBomBiz.updateBatchById(updateList);
        }
        int successNum = updateList.size();
        int failNum = bomList.size() - successNum;
        return "同步总数量为:" + bomList.size() + ", 成功数量为:" + successNum + ", 失败数量为:" + failNum;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public RestResult<String> copyModelColourGroup(ModelBomCopyPostVo copyPostVo) {
        // 1. Validate inputs
        if (CollUtil.isEmpty(copyPostVo.getModelBomIds()) || StrUtil.isBlank(copyPostVo.getModelId()) || StrUtil.isBlank(copyPostVo.getColourArticleNo())) {
            throw new ServiceException("源BOM ID、目标款式ID和目标货号不能为空");
        }

        // 2.根据要拷贝的bom获取款式货号信息
        List<ModelColourGroup> targetColourGroups = getModelColourGroups(copyPostVo);
        ModelColourGroup targetColourGroup = targetColourGroups.get(0);
        String targetModelColourGroupId = targetColourGroup.getId();

        // 3. Fetch source BOMs
        List<ModelBom> sourceBomList = getModelBoms(copyPostVo);

        // 4. Batch validation for duplicates
        List<String> sourceMaterialIds = sourceBomList.stream().map(ModelBom::getMaterialId).distinct().toList();
        List<ModelBom> existingTargetBomList = modelBomBiz.queryList(ModelBomQueryDto.builder()
                .modelId(copyPostVo.getModelId())
                .materialIdList(sourceMaterialIds)
                .build());

        Set<String> existingBomKeys = existingTargetBomList.stream()
                .filter(bom -> ObjectUtil.equal(bom.getModelColourGroupId(), targetModelColourGroupId))
                .map(bom -> bom.getMaterialId() + "::" + bom.getPartCode())
                .collect(Collectors.toSet());

        List<ModelBomAddDto> newBomDtoList = new ArrayList<>();
        List<ModelBomItemAddDto> newBomItemDtoList = new ArrayList<>();
        List<String> allNewBomIds = new ArrayList<>();

        // 5.新增款式BOM和款式BOM明细
        addModelBomAndModelBomItemList(copyPostVo, sourceBomList, existingBomKeys, targetModelColourGroupId,
                newBomDtoList, allNewBomIds, targetColourGroup, newBomItemDtoList);

        // 6. Sync after batch insert
        addModelSamplingTaskBom(copyPostVo, allNewBomIds);

        return RestResult.success("复制成功");
    }

    /**
     * 源BOM数据 获取
     *
     * @param copyPostVo 拷贝参数
     * @return
     */
    private List<ModelBom> getModelBoms(ModelBomCopyPostVo copyPostVo) {
        List<ModelBom> sourceBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelColourGroupIdList(copyPostVo.getModelBomIds()).build());
        if (CollUtil.isEmpty(sourceBomList)) {
            throw new ServiceException("所选中货号未查到任何源BOM数据");
        }
        return sourceBomList;
    }

    /**
     * 根据要拷贝的bom获取款式货号信息
     *
     * @param copyPostVo 拷贝参数
     * @return
     */
    private List<ModelColourGroup> getModelColourGroups(ModelBomCopyPostVo copyPostVo) {

        // 2. Verify target entities
        Model targetModel = modelBiz.queryById(copyPostVo.getModelId());
        if (targetModel == null) {
            throw new ServiceException("目标款式不存在");
        }

        List<ModelColourGroup> targetColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder()
                .modelId(copyPostVo.getModelId())
                .colourArticleNo(copyPostVo.getColourArticleNo())
                .build());
        if (CollUtil.isEmpty(targetColourGroups)) {
            throw new ServiceException("根据目标货号未找到对应的色域组");
        }
        if (targetColourGroups.size() > 1) {
            log.warn("款式[{}]下存在多个货号为[{}]的色域组,请检查数据", targetModel.getModelCode(), copyPostVo.getColourArticleNo());
            throw new ServiceException("目标货号不唯一，存在多个色域组");
        }
        return targetColourGroups;
    }

    /**
     * 新增款式BOM和款式BOM明细
     *
     * @param copyPostVo               拷贝参数
     * @param sourceBomList            源BOM列表
     * @param existingBomKeys          源BOM列表中已存在的BOM
     * @param targetModelColourGroupId 目标色域组ID
     * @param newBomDtoList            新增的款式BOM列表
     * @param allNewBomIds             新增的款式BOMID列表
     * @param targetColourGroup        目标色域组
     * @param newBomItemDtoList        新增的款式BOM明细列表
     */
    private void addModelBomAndModelBomItemList(ModelBomCopyPostVo copyPostVo, List<ModelBom> sourceBomList, Set<String> existingBomKeys, String targetModelColourGroupId, List<ModelBomAddDto> newBomDtoList, List<String> allNewBomIds, ModelColourGroup targetColourGroup, List<ModelBomItemAddDto> newBomItemDtoList) {
        for (ModelBom sourceBom : sourceBomList) {
            String bomKey = sourceBom.getMaterialId() + "::" + sourceBom.getPartCode();
            if (existingBomKeys.contains(bomKey)) {
                throw new ServiceException(String.format("物料 [%s] 已存在于目标色域中，无法重复添加。", sourceBom.getMaterialName()));
            }

            String newBomId = IdUtil.getSnowflakeNextIdStr();

            // Prepare ModelBomAddDto
            ModelBomAddDto addDto = new ModelBomAddDto();
            BeanUtil.copyProperties(sourceBom, addDto, "id");
            addDto.setId(newBomId);
            addDto.setModelId(copyPostVo.getModelId());
            addDto.setModelColourGroupId(targetModelColourGroupId);
            addDto.setSyncSapFlag(BooleanEnum.NO.getIntCode());
            addDto.setItemColour(sourceBom.getItemColour());
            addDto.setColourArticleNo(copyPostVo.getColourArticleNo());

            newBomDtoList.add(addDto);
            allNewBomIds.add(newBomId);

            // Prepare ModelBomItemAddDto
            ModelBomItemAddDto itemAddDto = new ModelBomItemAddDto();
            itemAddDto.setModelId(copyPostVo.getModelId());
            itemAddDto.setModelBomId(newBomId);
            itemAddDto.setModelColourGroupId(targetModelColourGroupId);
            itemAddDto.setItemColour(sourceBom.getItemColour());
            itemAddDto.setColourArticleNo(copyPostVo.getColourArticleNo());
            itemAddDto.setOldArticleNo(targetColourGroup.getOldArticleNo());
            itemAddDto.setColourDetails(targetColourGroup.getColourDetails());
            itemAddDto.setColourDictionaryDetailCode(targetColourGroup.getColourDictionaryDetailCode());
            itemAddDto.setColourDictionaryDetailName(targetColourGroup.getColourDictionaryDetailName());
            itemAddDto.setSuit(targetColourGroup.getSuit());

            newBomItemDtoList.add(itemAddDto);
        }

        // 5. Batch insert using DTOs
        if (CollUtil.isNotEmpty(newBomDtoList)) {
            modelBomBiz.batchAdd(newBomDtoList);
        }
        if (CollUtil.isNotEmpty(newBomItemDtoList)) {
            modelBomItemBiz.batchAdd(newBomItemDtoList);
        }
    }

    /**
     * 款式bom新增后 同步开发订单打样物料数据
     *
     * @param copyPostVo
     * @param allNewBomIds
     */
    private void addModelSamplingTaskBom(ModelBomCopyPostVo copyPostVo, List<String> allNewBomIds) {
        try {
            if (CollUtil.isNotEmpty(allNewBomIds)) {
                modelSamplingTaskBomClient.syncTaskBom(ModelSamplingTaskBomModifyDto.builder()
                        .bomIdList(allNewBomIds)
                        .modelId(copyPostVo.getModelId())
                        .build());
            }
        } catch (Exception e) {
            log.error("BOM复制后同步开发订单失败", e);
            // Do not block the main process
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void copyModelColourGroup(String sourceModelId, String targetModelId) {
        if (StrUtil.isBlank(sourceModelId) || StrUtil.isBlank(targetModelId)) {
            throw new ServiceException("源和目标款式ID都不能为空");
        }
        if (sourceModelId.equals(targetModelId)) {
            throw new ServiceException("源和目标款式ID不能相同");
        }

        // 1. 验证模型存在
        Model sourceModel = modelBiz.queryById(sourceModelId);
        if (sourceModel == null) {
            throw new ServiceException("源款式不存在");
        }
        Model targetModel = modelBiz.queryById(targetModelId);
        if (targetModel == null) {
            throw new ServiceException("目标款式不存在");
        }

        // 2. 获取并匹配源和目标的色域组
        List<ModelColourGroup> sourceColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(sourceModelId).build());
        if (CollUtil.isEmpty(sourceColourGroups)) {
            log.info("源款式 [{}] 下没有色域组，无需复制。", sourceModel.getModelCode());
            return;
        }

        List<ModelColourGroup> targetColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(targetModelId).build());
        Map<String, ModelColourGroup> targetColourGroupMap = targetColourGroups.stream()
                .collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, Function.identity(), (cg1, cg2) -> {
                    log.warn("目标款式 [{}] 存在重复的货号 [{}]，将使用其中一个。", targetModel.getModelCode(), cg1.getColourArticleNo());
                    return cg1;
                }));

        Map<String, String> sourceToTargetCgIdMap = new HashMap<>();
        for (ModelColourGroup sourceCg : sourceColourGroups) {
            ModelColourGroup targetCg = targetColourGroupMap.get(sourceCg.getColourArticleNo());
            if (targetCg != null) {
                sourceToTargetCgIdMap.put(sourceCg.getId(), targetCg.getId());
            }
        }

        if (sourceToTargetCgIdMap.isEmpty()) {
            log.info("源款式和目标款式之间没有匹配的色域组，无需复制。modelCode={}", sourceModel.getModelCode());
            return;
        }

        // 3. 获取源BOM数据和目标BOM数据用于校验
        List<String> sourceCgIdsToCopy = new ArrayList<>(sourceToTargetCgIdMap.keySet());
        List<ModelBom> sourceBoms = modelBomBiz.queryList(ModelBomQueryDto.builder().modelColourGroupIdList(sourceCgIdsToCopy).build());

        List<String> targetCgIds = new ArrayList<>(sourceToTargetCgIdMap.values());
        List<ModelBom> existingTargetBoms = modelBomBiz.queryList(ModelBomQueryDto.builder().modelColourGroupIdList(targetCgIds).build());
        Set<String> existingBomKeys = existingTargetBoms.stream()
                .map(bom -> bom.getModelColourGroupId() + "::" + bom.getMaterialId() + "::" + bom.getPartCode())
                .collect(Collectors.toSet());

        Map<String, String> oldToNewBomIdMap = new HashMap<>();

        //获取新增的bom信息
        List<ModelBomAddDto> newBoms = copyModelColourGroupGetModelBomAddDtos(targetModelId, sourceBoms, sourceToTargetCgIdMap, existingBomKeys, oldToNewBomIdMap);
        //获取新增的bomitem信息
        List<ModelBomItemAddDto> newBomItems = copyModelColourGroupGetModelBomItemAddDtos(targetModelId, sourceCgIdsToCopy, oldToNewBomIdMap, sourceToTargetCgIdMap);
        // 5. 批量插入
        if (CollUtil.isNotEmpty(newBoms)) {
            modelBomBiz.batchAdd(newBoms);
        }
        if (CollUtil.isNotEmpty(newBomItems)) {
            modelBomItemBiz.batchAdd(newBomItems);
        }

        return;
    }

    /**
     * 获取新增的bom信息
     *
     * @param targetModelId
     * @param sourceBoms
     * @param sourceToTargetCgIdMap
     * @param existingBomKeys
     * @param oldToNewBomIdMap
     * @return
     */
    private static List<ModelBomAddDto> copyModelColourGroupGetModelBomAddDtos(String targetModelId, List<ModelBom> sourceBoms, Map<String, String> sourceToTargetCgIdMap, Set<String> existingBomKeys, Map<String, String> oldToNewBomIdMap) {
        List<ModelBomAddDto> newBoms = new ArrayList<>();
        // 4. 准备要批量新增的BOM和BOM明细数据
        if (CollUtil.isNotEmpty(sourceBoms)) {
            for (ModelBom sourceBom : sourceBoms) {
                String targetCgId = sourceToTargetCgIdMap.get(sourceBom.getModelColourGroupId());
                if (targetCgId == null) {
                    continue;
                }

                String bomKey = targetCgId + "::" + sourceBom.getMaterialId() + "::" + sourceBom.getPartCode();
                if (existingBomKeys.contains(bomKey)) {
                    throw new ServiceException(String.format("物料 [%s] (部位: %s) 已存在于目标款式的匹配色域中，无法重复添加。", sourceBom.getMaterialName(), sourceBom.getPartCode()));
                }

                String newBomId = IdUtil.getSnowflakeNextIdStr();
                oldToNewBomIdMap.put(sourceBom.getId(), newBomId);

                ModelBomAddDto newBom = new ModelBomAddDto();
                BeanUtil.copyProperties(sourceBom, newBom, "id");
                newBom.setId(newBomId);
                newBom.setModelId(targetModelId);
                newBom.setModelColourGroupId(targetCgId);
                newBom.setSyncSapFlag(BooleanEnum.NO.getIntCode());
                newBoms.add(newBom);
            }
        }
        return newBoms;
    }

    /**
     * 获取新增的bomitem信息
     *
     * @param targetModelId
     * @param sourceCgIdsToCopy
     * @param oldToNewBomIdMap
     * @param sourceToTargetCgIdMap
     * @return
     */
    private List<ModelBomItemAddDto> copyModelColourGroupGetModelBomItemAddDtos(String targetModelId, List<String> sourceCgIdsToCopy, Map<String, String> oldToNewBomIdMap, Map<String, String> sourceToTargetCgIdMap) {
        List<ModelBomItemAddDto> newBomItems = new ArrayList<>();
        List<ModelBomItem> sourceBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelColourGroupIdList(sourceCgIdsToCopy).build());
        if (CollUtil.isNotEmpty(sourceBomItems)) {
            for (ModelBomItem sourceBomItem : sourceBomItems) {
                String newBomId = oldToNewBomIdMap.get(sourceBomItem.getModelBomId());
                String targetCgId = sourceToTargetCgIdMap.get(sourceBomItem.getModelColourGroupId());
                if (newBomId == null || targetCgId == null) {
                    continue;
                }

                ModelBomItemAddDto newBomItem = new ModelBomItemAddDto();
                BeanUtil.copyProperties(sourceBomItem, newBomItem, "id");
                newBomItem.setModelId(targetModelId);
                newBomItem.setModelBomId(newBomId);
                newBomItem.setModelColourGroupId(targetCgId);
                newBomItems.add(newBomItem);
            }
        }
        return newBomItems;
    }

    /**
     * 把对象中的 String 类型的null字段，转换为空字符串
     *
     * @param <T> 待转化对象类型
     * @param cls 待转化对象
     * @return 转化好的对象
     */
    public static <T> T noNullStringAttr(T cls) {
        Field[] fields = cls.getClass().getDeclaredFields();
        if (fields == null || fields.length == 0) {
            return cls;
        }
        for (Field field : fields) {
            if (field.getType() == String.class) {
                field.setAccessible(true);
                try {
                    Object value = field.get(cls);
                    if (value == null) {
                        field.set(cls, "");
                    }
                } catch (IllegalArgumentException | IllegalAccessException e) {
                    log.error("noNullStringAttr error: {}", e.getMessage());
                }
            }
        }
        return cls;
    }

    /**
     * 获取回传sap创建bom参数
     *
     * @param bomList  bom列表
     * @param modelMap 模型地图
     * @return {@link List }<{@link ThirdSapCreateBomParam }>
     * @author lifuhao
     * @date 2025/02/17 10:12:31
     */
    private static List<ThirdSapCreateBomParam> getThirdSapCreateBomParams(List<ModelBom> bomList, Map<String, Model> modelMap) {
        //2. 循环赋值且调用
        List<ThirdSapCreateBomParam> bomParamList = new ArrayList<>();
        for (ModelBom modelBom : bomList) {
            ThirdSapCreateBomParam param = new ThirdSapCreateBomParam();
            param.setUuid(modelBom.getId());
            param.setMatnr(modelBom.getMaterialCode());
            param.setWerks(modelBom.getCustomerName());
            param.setVrkme("");
            //todo bom用途，不知道如何取值
            param.setStlan("");
            param.setStlal("1");
            //todo 基础数量,不知道如何取值
            param.setBmeng("");
            param.setPosnr("");
            param.setPostp("L");
            //todo 组件(SAP编码,不知道如何取值)
            param.setIdnrk(modelBom.getItemColour());
            //todo 成品尺码   取值问题
            param.setSize1("");
            //todo 组件尺码   取值问题
            param.setSize2("");
            param.setMenge(modelBom.getOneAmountUsed() != null ? modelBom.getOneAmountUsed().toPlainString() : "");
            param.setMeins(modelBom.getUnit());
            param.setSortf(modelBom.getPartCode());
            param.setZdesignnum(modelMap.containsKey(modelBom.getModelId()) ? modelMap.get(modelBom.getModelId()).getModelCode() : "");
            param.setZwlfl(modelBom.getBigCategoryCode());
            param.setMaktx(modelBom.getMaterialName());
            noNullStringAttr(param);
            bomParamList.add(param);
//            modelBom.setSyncSapFlag(BooleanEnum.YES.getIntCode());
        }
        return bomParamList;
    }
}
