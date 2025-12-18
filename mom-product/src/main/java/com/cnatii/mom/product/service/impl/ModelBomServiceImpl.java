package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.data.client.DataCustomerClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataMaterialClient;
import com.cnatii.mom.common.data.client.DataUnitClient;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.data.dto.view.DataUnitViewDto;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.crop.PartCodeStatus;
import com.cnatii.mom.common.enums.data.MaterialType;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.pdm.PdmModelBomImportType;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.excel.utils.EasyPoiExcelUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.client.ModelSamplingTaskBomClient;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskBomModifyDto;
import com.cnatii.mom.common.product.dto.add.ModelBomAddDto;
import com.cnatii.mom.common.product.dto.add.ModelBomItemAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelBomItemModifyDto;
import com.cnatii.mom.common.product.dto.modify.ModelBomModifyDto;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelBomItemQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomItemViewDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.ModelBomItemMapper;
import com.cnatii.mom.product.mapper.ModelBomMapper;
import com.cnatii.mom.product.service.MessagePushServce;
import com.cnatii.mom.product.service.ModelBomService;
import com.cnatii.mom.product.service.ModelColourGroupService;
import com.cnatii.mom.product.service.ModelPdmService;
import com.cnatii.mom.product.vo.input.ModelBomPutVo;
import com.cnatii.mom.product.vo.output.EasyPoiModelBomVo;
import com.cnatii.mom.product.vo.output.ModelBomGetVo;
import com.cnatii.mom.product.vo.output.ModelBomItemGetVo;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.query.ModelBomQueryVo;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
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
public class ModelBomServiceImpl implements ModelBomService {

    private final ModelBiz modelBiz;
    private final ModelBomBiz modelBomBiz;
    private final ModelBomItemBiz modelBomItemBiz;
    private final ModelPartBiz modelPartBiz;
    private final ModelColourGroupBiz modelColourGroupBiz;
    private final DataCustomerClient dataCustomerClient;
    private final DataMaterialClient dataMaterialClient;

    private final DataDictionaryDetailClient dataDictionaryDetailClient;
    private final DataUnitClient dataUnitClient;

    @Resource
    private ModelSamplingTaskBomClient modelSamplingTaskBomClient;

    @Resource
    private MessagePushServce messagePushServce;
    @Resource
    private ModelPdmService modelPdmService;
    @Resource
    private ModelColourGroupService modelColourGroupService;

    @Resource
    private InstructCropBiz instructCropBiz;

    @Autowired
    public ModelBomServiceImpl(ModelBiz modelBiz, ModelBomBiz modelBomBiz, ModelBomItemBiz modelBomItemBiz, ModelPartBiz modelPartBiz, ModelColourGroupBiz modelColourGroupBiz,
                               DataCustomerClient dataCustomerClient, DataMaterialClient dataMaterialClient, DataDictionaryDetailClient dataDictionaryDetailClient, DataUnitClient dataUnitClient) {
        this.modelBiz = modelBiz;
        this.modelBomBiz = modelBomBiz;
        this.modelBomItemBiz = modelBomItemBiz;
        this.modelPartBiz = modelPartBiz;
        this.modelColourGroupBiz = modelColourGroupBiz;
        this.dataCustomerClient = dataCustomerClient;
        this.dataMaterialClient = dataMaterialClient;
        this.dataDictionaryDetailClient = dataDictionaryDetailClient;
        this.dataUnitClient = dataUnitClient;
    }


    /**
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean insertModelBom(ModelBomAddDto addDto) {
        if (StrUtil.isBlank(addDto.getId())) {
            //自动生成UUID
            String uuid = IdUtil.getSnowflakeNextIdStr();
            addDto.setId(uuid);
        }

        //处理新增BOM
        handleAdd(addDto);

        //bom颜色信息
        List<ModelBomAddDto> bomAddDtos = new ArrayList<>();
        addModelBomItemList(bomAddDtos, addDto);

        Boolean aBoolean = modelBomBiz.batchAdd(bomAddDtos);
        if (aBoolean) {
            splitSuitModelArticle(addDto.getModelId());
        }

        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(addDto.getModelId()).build());
        if (CollUtil.isNotEmpty(modelPartList)) {
            Model model = modelBiz.queryById(addDto.getModelId());
            //任务分配推送
            messagePushServce.pushMessage(model.getModelCode() + "款新增物料名称为" + addDto.getMaterialName() + "，请检查裁片信息是否调整。", List.of(RoleEnum.BS.getName()), "新增BOM", null, List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
        }

        return aBoolean;
    }


    /**
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateModelBom(ModelBomModifyDto modifyDto) {
        //处理修改BOM数据
        handleUpdate(modifyDto);

        if (CollUtil.isEmpty(modifyDto.getModelBomItemList()) && modifyDto.getModelBomItemList().size() == 0) {
            throw new ServiceException("bom颜色必填一个");
        }

        //处理修改BOM颜色数据
        modifyModelBomItemList(modifyDto);

        //保存修改bom信息
        return modelBomBiz.update(modifyDto);
    }


    /**
     * 根据条件查询款式bom列表
     *
     * @param modelBomQueryDto 查询dto
     * @return bom集合
     */
    @Override
    public List<ModelBomViewDto> queryList(ModelBomQueryDto modelBomQueryDto) {

        initQueryDto(modelBomQueryDto);


        List<ModelBom> modelBomList = modelBomBiz.queryList(modelBomQueryDto);
        if (modelBomList == null) {
            return null;
        }

        List<ModelBomViewDto> modelBomViewDtoList = ModelBomMapper.INSTANCE.entityList2ViewDtoList(modelBomList);
        //基础数据查询
        initListResult(modelBomViewDtoList, modelBomQueryDto);

        return modelBomViewDtoList;
    }


    /**
     * 删除bom
     *
     * @param id id
     * @return
     */
    @Override
    public Boolean delete(String id) {
        ModelBom modelBom = modelBomBiz.queryById(id);
        //布种A的清空款式信息数据
        if (StrUtil.isNotBlank(modelBom.getUsedPart()) && modelBom.getUsedPart().contains(PartCodeStatus.INDEX_NAME.getCode())) {
            List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(modelBom.getModelId()).eqPartCode(modelBom.getPartCode()).build());
            if (modelBomList.size() == 1) {
                //修改款式信息主身面料
                ModelModifyDto modelModifyDto = ModelModifyDto
                        .builder()
                        .id(modelBom.getModelId())
                        .mainFabricId("")
                        .mainFabricCode("")
                        .mainFabricName("")
                        .build();
                modelBiz.update(modelModifyDto);
            }
        }

        Boolean deleteFlg = modelBomBiz.delete(id);
        if (deleteFlg) {
            //删除bom颜色数据
            List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelBomId(id).build());
            if (CollUtil.isNotEmpty(modelBomItems)) {
                List<String> bomItemIdList = modelBomItems.stream().map(ModelBomItem::getId).toList();
                modelBomItemBiz.removeBatchByIds(bomItemIdList);
            }
        }


        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(modelBom.getModelId()).build());
        if (CollUtil.isNotEmpty(modelPartList)) {

            Model model = modelBiz.queryById(modelBom.getModelId());
            //任务分配推送
            messagePushServce.pushMessage(model.getModelCode() + "款删除bom物料名称为" + modelBom.getMaterialName() + "，请检查裁片信息是否调整。", List.of(RoleEnum.BS.getName()), "删除BOM", null, List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
        }


        return deleteFlg;
    }

    /**
     * 批量导入款式BOM
     *
     * @param file 文件
     * @return
     */
    @Override
    public RestResult<String> importExcel(MultipartFile file, String modelId, Boolean syncPdmBom, PdmModelBomImportType importType) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }

        ImportParams params = new ImportParams();
        if (PdmModelBomImportType.TONG_AN_ANTA.equals(importType)) {
            // 同安导入模板 表头从4行开始
            params.setTitleRows(3); // 前3行为说明
            params.setHeadRows(1);  // 第4行为表头
        }
        List<LinkedHashMap<String, Objects>> importMapList;
        try {
            importMapList = ExcelImportUtil.importExcel(fileStream, Map.class, params);
        } catch (Exception e) {
            return RestResult.fail("BOM导入数据为空!");
        }

        List<ModelColourGroup> modelColourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder()
                .eqModelId(modelId)
                .build());
        if (CollUtil.isEmpty(modelColourGroupList)) {
            throw new ServiceException("款式没有色域信息");
        }

        List<ModelBomAddDto> modelBomAddDtos = new ArrayList<>();
        List<ModelBomItemAddDto> modelBomItems = new ArrayList<>();
        //处理导入的bom数据
        handleBomAndItemList(modelId, importMapList, modelColourGroupList, modelBomAddDtos, modelBomItems, importType);

        // 去重逻辑
        if (PdmModelBomImportType.TONG_AN_ANTA.equals(importType)) {
            List<ModelBomAddDto> filteredModelBomAddDtos = filterDuplicateBoms(modelBomAddDtos, modelBomItems, modelColourGroupList, modelId);

            // 替换原始列表
            modelBomAddDtos.clear();
            modelBomAddDtos.addAll(filteredModelBomAddDtos);
        }
        //保存数据
        if (CollUtil.isEmpty(modelBomAddDtos) || CollUtil.isEmpty(modelBomItems)) {
            throw new ServiceException("导入BOM中没有匹配到对应的数据，新增保存BOM信息为空，请检查模板是否正确");
        }

        modelBomBiz.batchAdd(modelBomAddDtos);
        modelBomItemBiz.batchAdd(modelBomItems);

        splitSuitModelArticle(modelId);

        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isNotEmpty(modelPartList)) {
            String materialNameJoin = modelBomAddDtos.stream().map(ModelBomAddDto::getMaterialName).distinct().collect(Collectors.joining(","));
            Model model = modelBiz.queryById(modelId);
            //任务分配推送
            messagePushServce.pushMessage(model.getModelCode() + "款新增物料名称为" + materialNameJoin + "，请检查裁片信息是否调整。",
                    List.of(RoleEnum.BS.getName()), "导入BOM", null, List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
        }


        //同步数据到pdm任务bom数据
        syncPdmBomMaterial(modelId, syncPdmBom, modelBomAddDtos);

        //导入返回
        return RestResult.success("导入成功");
    }

    private List<ModelBomAddDto> filterDuplicateBoms(List<ModelBomAddDto> modelBomAddDtos, List<ModelBomItemAddDto> modelBomItems, List<ModelColourGroup> modelColourGroupList, String modelId) {
        // 查询当前 modelId 下所有已存在的 partCode + colourDetails 数据
        ModelBomQueryDto checkExistDto = ModelBomQueryDto.builder()
                .modelId(modelId)
                .build();
        List<ModelBom> existBoms = modelBomBiz.queryList(checkExistDto);

        // 构建已存在的 (partCode + colourDetails) 集合
        Set<String> existPartCodeAndColourDetails = new HashSet<>();


        // 遍历现有 BOM 数据，构建唯一标识
        // 之前的逻辑是色组+部位代码+物料名称,现在是色组+使用部位
        existBoms.forEach(bom -> {
            List<ModelBomItem> items = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder()
                    .modelBomId(bom.getId())
                    .build());

            items.forEach(item -> {
//                String itemColour = item.getItemColour();
//                String uniqueKey = item.getColourDictionaryDetailName() + "_" + bom.getPartCode() + "_" + itemColour+ "_" + bom.getMaterialCode();
                String uniqueKey = item.getColourArticleNo() + "-" + bom.getUsedPart();
                existPartCodeAndColourDetails.add(uniqueKey);
            });
        });

        // 过滤掉重复的 partCode + colourDetails 组合
        List<ModelBomAddDto> filteredModelBomAddDtos = new ArrayList<>();

        Set<String> usrePartKey = new HashSet<>();
        for (ModelBomAddDto dto : modelBomAddDtos) {
            if (dto.getPartCode() == null) {
                continue; // 跳过没有 partCode 的数据
            }

            // 获取当前 DTO 对应的所有颜色详情（从外部传入的 modelBomItems）
            List<ModelBomItemAddDto> relatedItems = modelBomItems.stream()
                    .filter(item -> item.getModelBomId().equals(dto.getId()))
                    .collect(Collectors.toList());

            if (CollUtil.isEmpty(relatedItems)) {
                log.warn("找不到对应的颜色信息，BOM ID: {}", dto.getId());
                continue;
            }

            // 遍历每个颜色项进行去重检查
            boolean hasValidItem = false;
            for (ModelBomItemAddDto item : relatedItems) {
                String colourDetails = item.getItemColour(); // 从当前 item 获取颜色信息
                if (StrUtil.isBlank(colourDetails)) {
                    log.warn("找不到对应的颜色详情：{}", item.getColourArticleNo());
                    continue;
                }

//                String uniqueKey = item.getColourDictionaryDetailName() + "_" + dto.getPartCode() + "_" + colourDetails+ "_" + dto.getMaterialCode();
                String uniqueKey = item.getColourArticleNo() + "-" + dto.getUsedPart();
                if (!usrePartKey.add(uniqueKey)) {
                    throw new ServiceException("货号:" + uniqueKey + "存在重复" );
                }


                if (!existPartCodeAndColourDetails.contains(uniqueKey)) {
                    filteredModelBomAddDtos.add(dto);
                    existPartCodeAndColourDetails.add(uniqueKey);
                    hasValidItem = true;
                } else {
//                    throw new ServiceException("该条BOM信息已存在，" +
//                            "部位代码=" + dto.getPartCode() + ", 色组颜色=" + colourDetails + ", 物料编号=" + dto.getMaterialCode() + " 重复");
                    log.warn("该条BOM信息已存在，" +
                            "色组名称=" + item.getColourDictionaryDetailName() + ", 使用部位=" + dto.getUsedPart() + "重复");
                }
            }
        }
        return filteredModelBomAddDtos;
    }

    private void syncPdmBomMaterial(String modelId, Boolean syncPdmBom, List<ModelBomAddDto> modelBomAddDtos) {
        if (syncPdmBom != null && syncPdmBom) {
            //判断开发订单是否有创建，如果有把新增的任务传过去
            try {
                Boolean syncFlag = modelSamplingTaskBomClient.syncTaskBom(ModelSamplingTaskBomModifyDto.builder()
                        .bomIdList(modelBomAddDtos.stream().map(ModelBomAddDto::getId).toList()).modelId(modelId).build());
            } catch (Exception e) {
                //不能影响其他新增
            }
        }
    }


    @Override
    public PageInfo<ModelBomViewDto> queryModelBomPage(ModelBomQueryDto queryModelBomDto) {

        //查询货号条件
        if (StrUtil.isNotBlank(queryModelBomDto.getArticleNo())) {
            List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().colourArticleNo(queryModelBomDto.getArticleNo()).build());
            if (CollUtil.isEmpty(modelBomItems)) {
                return null;
            }
            List<String> modelBomIdList = modelBomItems.stream().map(ModelBomItem::getId).toList();
            queryModelBomDto.setIdList(modelBomIdList);
        }

        PageInfo<ModelBomViewDto> pageInfo = modelBomBiz.queryModelBomPage(queryModelBomDto);
        if (pageInfo == null) {
            return null;
        }
        List<ModelBomViewDto> list = pageInfo.getList();
        initListResult(list, null);

        return pageInfo;
    }

    @Override
    public ModelBomViewDto queryById(String id) {
        ModelBom modelBom = modelBomBiz.queryById(id);
        if (modelBom == null) {
            return null;
        }
        ModelBomViewDto modelBomViewDto = ModelBomMapper.INSTANCE.entity2ViewDto(modelBom);
        initVoResult(modelBomViewDto);

        return modelBomViewDto;
    }

    /**
     * 根据款式id查询BOM列表title
     *
     * @param modelId 款式id
     * @param b
     * @return 返回bom列表title
     */
    @Override
    public Object queryBomTitleByModelId(String modelId, boolean b) {


        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(modelId).build());


        ObjectNode resultNode = JsonUtils.createJson();
        ArrayNode jsonNodes = buildBomTitle(modelColourGroups);
        resultNode.putPOJO("columns", jsonNodes);
        resultNode.putPOJO("isHideOperation", b);

        ObjectNode tableConfigNode = JsonUtils.createJson();
        tableConfigNode.putPOJO("tableConfig", resultNode);
        return tableConfigNode;
    }


    /**
     * 根据条件查询可变bom列表
     *
     * @param queryModelBomDto 查询dto
     * @return 返回列表
     */
    @Override
    public PageInfo<ObjectNode> queryVariableBomPage(ModelBomQueryDto queryModelBomDto) {

//        //只查询对应货号下面的数据
//        ModelBomItemQueryDto bomItemQueryDto = ModelBomItemQueryDto
//                .builder()
//                .colourArticleNo(queryModelBomDto.getColourArticleNo())
//                .modelId(queryModelBomDto.getModelId())
//                .build();
//        List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(bomItemQueryDto);
//        if (CollUtil.isEmpty(modelBomItems)){
//            return null;
//        }
//        List<String> bomIdList = modelBomItems.stream().map(ModelBomItem::getModelBomId).toList();
//
//        queryModelBomDto.setIdList(bomIdList);
        PageInfo<ModelBom> pageInfo = modelBomBiz.queryModelBomEntityPage(queryModelBomDto);
        if (pageInfo == null) {
            return null;
        }
        List<ModelBom> bomList = pageInfo.getList();
        //数据处理
        List<ObjectNode> bomJsonNodeList = getBomJsonNodeList(bomList, queryModelBomDto.getModelId());
        //分页处理
        PageInfo<ObjectNode> modelBomViewDtoPageInfo = copyPageInfo(pageInfo);
        modelBomViewDtoPageInfo.setList(bomJsonNodeList);


        return modelBomViewDtoPageInfo;
    }


    /**
     * 查询款式bom-布种
     *
     * @param queryModelBomDto 查询款式基础信息-BOM表vo
     * @return 款式BOM - 布种表列表
     */
    @Override
    public List<ModelBomViewDto> queryBomPartCodeList(ModelBomQueryDto queryModelBomDto) {

        if (StrUtil.isBlank(queryModelBomDto.getModelId()) || StrUtil.isBlank(queryModelBomDto.getArticleNo())) {
            throw new ServiceException("请选择布种");
        }

        initQueryDto(queryModelBomDto);

        if (CollUtil.isEmpty(queryModelBomDto.getIdList())) {
            throw new ServiceException("该货号无对应的bom布种数据");
        }
        queryModelBomDto.setPartCodeFlag( true);

        List<ModelBom> modelBoms = modelBomBiz.queryList(queryModelBomDto);
        if (CollUtil.isEmpty(modelBoms)) {
            return new ArrayList<>();
        }
        List<ModelBom> modelBomList = modelBoms.stream().filter(m -> StrUtil.isNotBlank(m.getPartCode())).toList();

        if (ObjectUtil.isEmpty(modelBomList) || modelBomList.isEmpty()) {
            return new ArrayList<>();
        }

        List<ModelBomViewDto> modelBomViewDtoList = ModelBomMapper.INSTANCE.entityList2ViewDtoList(modelBomList);

        //布种排序
        List<String> partCodeList = modelBomViewDtoList.stream().map(ModelBomViewDto::getPartCode).filter(StrUtil::isNotBlank).distinct().toList();
        //物料
        Map<String, DataMaterialViewDto> materialViewDtoMap = new HashMap<>();
        List<String> materialIdList = modelBomViewDtoList.stream().map(ModelBomViewDto::getMaterialId).distinct().toList();
        if (CollUtil.isNotEmpty(materialIdList)) {
            materialViewDtoMap = dataMaterialClient.queryMapByIds(materialIdList);
        }


        Map<String, List<ModelBomViewDto>> partCodeGroup = modelBomViewDtoList.stream().collect(Collectors.groupingBy(ModelBomViewDto::getPartCode));
        List<ModelBomViewDto> bomViewDtos = new ArrayList<>(partCodeList.size());

        for (String partCode : partCodeList) {

            ModelBomViewDto bomViewDto = ModelBomViewDto.builder().build();

            List<ModelBomViewDto> bomList = partCodeGroup.get(partCode);

            ModelBomViewDto modelBomViewDto = bomList.get(0);
            //合裁货号新增(过滤多个货号合裁里面需要合裁的布种)
            if (CollUtil.isNotEmpty(queryModelBomDto.getArticleNoList()) && queryModelBomDto.getArticleNoList().size() > 1){
                Map<String, List<ModelBomViewDto>> listMap = bomList.stream().collect(Collectors.groupingBy(g -> g.getMaterialCode() + "," + g.getMaterialName() + "," + g.getWidth()));
                if (listMap.size() != 1){
                    continue;
                }
            }

            //使用部位是这个对应的布种关联的使用部位拼接
            String usedPart = bomList.stream().map(ModelBomViewDto::getUsedPart).distinct().collect(Collectors.joining(","));

            String itemColour = bomList.stream().map(ModelBomViewDto::getItemColour).distinct().collect(Collectors.joining(","));

            bomViewDto.setItemColour(itemColour);
            bomViewDto.setMaterialColor(itemColour);
            //物料颜色
//            String materialId = modelBomViewDto.getMaterialId();
//            if (CollUtil.isNotEmpty(materialViewDtoMap)) {
//                DataMaterialViewDto dataMaterialViewDto = materialViewDtoMap.get(materialId);
//                if (ObjectUtil.isNotEmpty(dataMaterialViewDto) && StrUtil.isNotBlank(dataMaterialViewDto.getColor())) {
//                    bomViewDto.setMaterialColor(dataMaterialViewDto.getColor());
//                }
//            }

            bomViewDto.setModelId(modelBomViewDto.getModelId());
            bomViewDto.setMaterialId(modelBomViewDto.getMaterialId());
            bomViewDto.setMaterialCode(modelBomViewDto.getMaterialCode());
            bomViewDto.setMaterialName(modelBomViewDto.getMaterialName());
            bomViewDto.setOneAmountUsed(modelBomViewDto.getOneAmountUsed());
            bomViewDto.setUsedPart(usedPart);
            bomViewDto.setPartCode(partCode);
            bomViewDto.setEscmPartCode(modelBomViewDto.getEscmPartCode());
            bomViewDto.setUnit(modelBomViewDto.getUnit());
            bomViewDto.setWeight(modelBomViewDto.getWeight());
            bomViewDto.setWidth(modelBomViewDto.getWidth());
            bomViewDto.setBatchAmountUsed(modelBomViewDto.getBatchAmountUsed());


            bomViewDtos.add(bomViewDto);
        }
        return bomViewDtos;
    }

    @Override
    public List<ModelBomViewDto> queryModelColourGroupList(ModelBomQueryDto queryModelBomDto) {
        //只查询对应货号下面的数据
        //注： 因为套装的拆分标识货号的关系,   colourArticleNo 查询 替换成 oldArticleNo， colourArticleNo如果拆了，可能就是带有套装标识的数据，所以这里用 oldArticleNo
        ModelBomItemQueryDto bomItemQueryDto = ModelBomItemQueryDto
                .builder()
//                .colourArticleNo(queryModelBomDto.getColourArticleNo())
                .oldArticleNo(queryModelBomDto.getColourArticleNo())
                .modelId(queryModelBomDto.getModelId())
                .build();
        List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(bomItemQueryDto);
        if (CollUtil.isEmpty(modelBomItems)) {
            return null;
        }
        List<String> bomIdList = modelBomItems.stream().map(ModelBomItem::getModelBomId).toList();
        Map<String, List<ModelBomItem>> modelBomIdGroup = modelBomItems.stream().collect(Collectors.groupingBy(ModelBomItem::getModelBomId));

        queryModelBomDto.setId(null);
        queryModelBomDto.setIdList(bomIdList);


        List<ModelBom> bomList = modelBomBiz.queryList(queryModelBomDto);
        if (CollUtil.isEmpty(bomList)) {
            return null;
        }
        //查询转换数据
        List<ModelBomViewDto> modelBomViewDtoList = ModelBomMapper.INSTANCE.entityList2ViewDtoList(bomList);

        List<String> materialIdList = bomList.stream().map(ModelBom::getMaterialId).toList();
        Map<String, DataMaterialViewDto> materialViewDtoMap = dataMaterialClient.queryMapByIds(materialIdList);

        //物料数据赋值
        modelBomViewDtoList.forEach(f -> {
            f.setKittingSettingStatusName(f.getKittingSettingStatus() != null && f.getKittingSettingStatus() ? "是" : "否");

            if (ObjUtil.isNotNull(f.getRate())) {
                f.setRate(f.getRate().setScale(2, RoundingMode.HALF_UP));
            }
            if (materialViewDtoMap != null) {
                DataMaterialViewDto dataMaterialViewDto = materialViewDtoMap.get(f.getMaterialId());
                if (dataMaterialViewDto != null) {
                    f.setMidCategoryName(dataMaterialViewDto.getMidCategoryName());
                    f.setCommodityCode(dataMaterialViewDto.getCommodityCode());
                }
            }

            List<ModelBomItem> modelBomItemList = modelBomIdGroup.get(f.getId());
            if (CollUtil.isNotEmpty(modelBomItemList)) {
                ModelBomItem modelBomItem = modelBomItemList.get(0);
                if (StrUtil.isNotBlank(queryModelBomDto.getArticleNo())) {
                    Optional<ModelBomItem> bomItemOptional = modelBomItemList.stream().filter(item -> item.getColourArticleNo().equals(queryModelBomDto.getArticleNo())).findFirst();
                    if (bomItemOptional.isPresent()) {
                        modelBomItem = bomItemOptional.get();
                    }
                }
                ModelBomItemViewDto itemViewDto = ModelBomItemMapper.INSTANCE.entity2ViewDto(modelBomItem);
                f.setItemColour(modelBomItem.getItemColour());
                f.setModelBomItemList(Collections.singletonList(itemViewDto));
                f.setModelBomItemId(itemViewDto.getId());
                f.setModelBomId(f.getId());
                f.setAllocationNumber(itemViewDto.getAllocationNumber());
                f.setArticleNo(itemViewDto.getColourArticleNo());
                f.setColourDetails(itemViewDto.getColourDetails());
            }

        });
        return modelBomViewDtoList;

    }

    @Override
    public Boolean deleteOne(ObjectNode objectNode) {

        boolean modelIdBoolean = objectNode.has("modelId");
        boolean modelBomIdBoolean = objectNode.has("modelBomId");
        boolean modelBomItemIdBoolean = objectNode.has("modelBomItemId");

        if (!modelIdBoolean || !modelBomIdBoolean || !modelBomItemIdBoolean) {
            throw new ServiceException("请传必填数据");
        }
        String modelBomId = objectNode.get("modelBomId").asText();
        String modelBomItemId = objectNode.get("modelBomItemId").asText();
        //先删除单独颜色
        Boolean deleteModelBomItemIdBoolean = modelBomItemBiz.delete(modelBomItemId);
        if (deleteModelBomItemIdBoolean) {
            //判断颜色是否还有，没有自己删除全部
            List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelBomId(modelBomId).build());
            if (CollUtil.isNotEmpty(modelBomItems)) {
                return true;
            }

            return modelBomBiz.delete(modelBomId);
        }
        return false;
    }

    /**
     * 查询布种以及对应的物料信息
     *
     * @return
     */
    @Override
    public List<ObjectNode> queryByPartCodeDict(ModelBomQueryVo queryModelBomVo) {


        List<ModelBom> modelBoms = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(queryModelBomVo.getModelId()).build());
        if (CollUtil.isEmpty(modelBoms)) {
            throw new ServiceException("先维护bom信息");
        }

        Map<String, List<ModelBom>> partCodeGroupMap = modelBoms.stream().filter(f -> StrUtil.isNotBlank(f.getPartCode())).collect(Collectors.groupingBy(ModelBom::getPartCode));

        DataDictionaryDetailQueryDto detailQueryDto = DataDictionaryDetailQueryDto.builder().build();
        detailQueryDto.setSortColumn("+dictSort");
        detailQueryDto.setDictionaryCode(SelectDataSource.BOM_PART_CODE.getCode());

        List<DataDictionaryDetailViewDto> viewDtoList = dataDictionaryDetailClient.queryList(detailQueryDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return null;
        }
        List<ObjectNode> returnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (DataDictionaryDetailViewDto detail : viewDtoList) {
                ObjectNode objectNode = JsonUtils.createJson();
                objectNode.put("code", detail.getDictCode());
                objectNode.put("name", detail.getDictName());

                List<ModelBom> modelBomList = partCodeGroupMap.get(detail.getDictCode());
                if (CollUtil.isNotEmpty(modelBomList)) {
                    ModelBom modelBom = modelBomList.get(0);
                    objectNode.put("materialId", modelBom.getMaterialId());
                    objectNode.put("materialCode", modelBom.getMaterialCode());
                    objectNode.put("materialName", modelBom.getMaterialName());
                }

                returnList.add(objectNode);
            }
        }

        return returnList;
    }

    @Override
    public HashMap<String, HashMap<String, String>> getMapHashMap(ModelBomQueryDto modelBomQueryDto) {

        if (modelBomQueryDto.getModelBomInstructCondition() == null) {
            return null;
        }

        HashMap<String, HashMap<String, String>> modelBomInstructMap = new HashMap<>();

        //modelId:partCodeList
        HashMap<String, List<String>> modelBomInstructCondition = modelBomQueryDto.getModelBomInstructCondition();


        //查询货号 查询bom对应的详情  可能一个bom对应多个item
        List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelId(modelBomQueryDto.getModelId()).colourArticleNo(modelBomQueryDto.getArticleNo()).modelIdList(modelBomQueryDto.getModelIdList()).colourArticleNoList(modelBomQueryDto.getArticleNoList()).build());
        Map<String, List<ModelBomItem>> modelBomIdItemListGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(modelBomItems)) {
            modelBomIdItemListGroup = modelBomItems.stream().collect(Collectors.groupingBy(f -> f.getModelId() + "-" + f.getModelBomId()));
        }


        for (Map.Entry<String, List<String>> entry : modelBomInstructCondition.entrySet()) {
            String modelId = entry.getKey();
            List<String> partCodeList = entry.getValue();


            //按照条件查询款式对应部件
            List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(modelId).partCodeList(partCodeList).build());

            if (modelBomList != null) {
                Map<String, List<ModelBomItem>> finalModelBomIdItemListGroup = modelBomIdItemListGroup;
                modelBomList.forEach(mb -> {

                    List<ModelBomItem> modelBomItemList = finalModelBomIdItemListGroup.get(mb.getModelId() + "-" + mb.getId());
                    if (CollUtil.isNotEmpty(modelBomItemList)) {

                        for (ModelBomItem modelBomItem : modelBomItemList) {

                            HashMap<String, String> hashMap = new HashMap<>();

                            hashMap.put("modelId", mb.getModelId());
                            hashMap.put("partCode", mb.getPartCode());
                            hashMap.put("materialName", mb.getMaterialName());
                            hashMap.put("materialCode", mb.getMaterialCode());
                            hashMap.put("itemColour", modelBomItem.getItemColour());
                            hashMap.put("colourDetails", modelBomItem.getColourDetails());
                            hashMap.put("width", mb.getWidth());
                            hashMap.put("weight", mb.getWeight());
                            hashMap.put("unit", mb.getUnit());
//                            hashMap.put("usedPart",mb.getUsedPart());
                            //组装唯一值
                            modelBomInstructMap.put(mb.getModelId() + "-" + mb.getPartCode() + "-" + modelBomItem.getColourArticleNo(), hashMap);
                        }

                    }

                });
            }

        }


        if (MapUtil.isEmpty(modelBomInstructMap)) {
            return new HashMap<>();
        }

        return modelBomInstructMap;
    }

    /**
     * bom信息的动态表头
     *
     * @param modelColourGroups
     * @return
     */
    private ArrayNode buildBomTitle(List<ModelColourGroup> modelColourGroups) {
        ArrayNode arrayNode = JsonUtils.createArrayJson();
        ObjectNode json = JsonUtils.createJson();
        json = JsonUtils.createJson();
        json.put("dataIndex", "midCategoryName");
        json.put("title", "物料中类");
        arrayNode.add(json);
        json = JsonUtils.createJson();
        json.put("dataIndex", "materialCode");
        json.put("title", "材料编号");
        arrayNode.add(json);
        json = JsonUtils.createJson();
        json.put("dataIndex", "materialName");
        json.put("title", "材料名称");
        arrayNode.add(json);
        json = JsonUtils.createJson();
        json.put("dataIndex", "partCode");
        json.put("title", "部位代码");
        arrayNode.add(json);
        json = JsonUtils.createJson();
        json.put("dataIndex", "usedPart");
        json.put("title", "使用部位");
        arrayNode.add(json);
        json = JsonUtils.createJson();
        json.put("dataIndex", "customerName");
        json.put("title", "材料商");
        arrayNode.add(json);
        json = JsonUtils.createJson();
        json.put("dataIndex", "oneAmountUsed");
        json.put("title", "单件用量");
        arrayNode.add(json);
        json = JsonUtils.createJson();
        json.put("dataIndex", "batchAmountUsed");
        json.put("title", "开发采购用量");
        arrayNode.add(json);
        json = JsonUtils.createJson();
        json.put("dataIndex", "looseFabricTiming");
        json.put("title", "松布时间");
        arrayNode.add(json);
        if (modelColourGroups != null) {
            modelColourGroups.forEach(i -> {
                ObjectNode node = JsonUtils.createJson();
                node.put("dataIndex", i.getColourArticleNo());
                node.put("title", i.getColourDetails());
                arrayNode.add(node);
            });
        }
        return arrayNode;
    }

    /**
     * 处理bom列表动态数据
     *
     * @param bomList
     * @return
     */
    private List<ObjectNode> getBomJsonNodeList(List<ModelBom> bomList, String modelId) {

        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(modelId).build());


        List<String> bomIdList = bomList.stream().map(ModelBom::getId).toList();
        List<String> materialIdList = bomList.stream().map(ModelBom::getMaterialId).toList();
        List<ModelBomItem> bomItemList = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelBomIdList(bomIdList).build());
        Map<String, DataMaterialViewDto> materialViewDtoMap = dataMaterialClient.queryMapByIds(materialIdList);
        Map<String, List<ModelBomItem>> bomItemMap = bomItemList.stream().collect(Collectors.groupingBy(ModelBomItem::getModelBomId));
        List<ObjectNode> nodeArrayList = new ArrayList<>();
        bomList.forEach(i -> {
            ObjectNode node = JsonUtils.createJson();
            node.put("id", i.getId());
            if (materialViewDtoMap != null) {
                DataMaterialViewDto dataMaterialViewDto = materialViewDtoMap.get(i.getMaterialId());
                if (dataMaterialViewDto != null) {
                    node.put("midCategoryName", dataMaterialViewDto.getMidCategoryName());
                }
            }

            node.put("materialId", i.getMaterialId());
            node.put("materialCode", i.getMaterialCode());
            node.put("materialName", i.getMaterialName());
            node.put("partCode", i.getPartCode());
            node.put("usedPart", i.getUsedPart());
            node.put("customerName", i.getCustomerName());
            node.put("customerId", i.getCustomerId());
            node.put("oneAmountUsed", i.getOneAmountUsed());
            node.put("batchAmountUsed", i.getBatchAmountUsed());
            node.put("looseFabricTiming", i.getLooseFabricTiming());
            List<ModelBomItem> items = bomItemMap.get(i.getId());

            Map<String, ModelBomItem> modelBomItemMap = new HashMap<>();
            if (CollectionUtil.isNotEmpty(items)) {
                items.forEach(j -> {
                    node.put(j.getColourArticleNo(), j.getItemColour());
                });

                modelBomItemMap = items.stream().collect(Collectors.toMap(ModelBomItem::getColourArticleNo, Function.identity()));
            }
            nodeArrayList.add(node);

            //转一层数据,前端更新按照这种格式来处理的
            List<ModelBomItemGetVo> itemGetVos = new ArrayList<>();
            for (ModelColourGroup modelColourGroup : modelColourGroups) {
                ModelBomItemGetVo itemGetVo = ModelBomItemGetVo.builder().build();

                itemGetVo.setModelBomId(i.getId());
                itemGetVo.setColourDetails(modelColourGroup.getColourDetails());
                itemGetVo.setColourArticleNo(modelColourGroup.getColourArticleNo());
                itemGetVo.setColourDictionaryDetailCode(modelColourGroup.getColourDictionaryDetailCode());
                itemGetVo.setColourDictionaryDetailName(modelColourGroup.getColourDictionaryDetailName());
                itemGetVo.setModelColourGroupId(modelColourGroup.getId());
                itemGetVo.setModelId(modelColourGroup.getModelId());

                if (modelBomItemMap != null) {
                    ModelBomItem modelBomItem = modelBomItemMap.get(modelColourGroup.getColourArticleNo());
                    if (ObjectUtil.isNotEmpty(modelBomItem)) {
                        itemGetVo.setItemColour(modelBomItem.getItemColour());
                        itemGetVo.setId(modelBomItem.getId());
                    }
                }
                itemGetVos.add(itemGetVo);
            }
            node.putPOJO("modelBomItemList", itemGetVos);
        });
        return nodeArrayList;
    }

    /**
     * 处理列表数据
     *
     * @param list 款式部位集合
     */
    private void initListResult(List<ModelBomViewDto> list, ModelBomQueryDto queryModelBomDto) {


        //基础数据查询
        List<String> materialIdList = list.stream().map(ModelBomViewDto::getMaterialId).distinct().toList();
        Map<String, DataMaterialViewDto> materialViewDtoMap = dataMaterialClient.queryMapByIds(materialIdList);

        for (ModelBomViewDto modelBomViewBom : list) {

            //查询bom对应的颜色
            ModelBomItemQueryDto itemQueryDto = ModelBomItemQueryDto.builder().modelBomId(modelBomViewBom.getId()).build();
            //根据货号查询颜色
            if (queryModelBomDto != null && StrUtil.isNotBlank(queryModelBomDto.getArticleNo())) {
                itemQueryDto.setColourArticleNo(queryModelBomDto.getArticleNo());
            }

            //bom颜色组合
            ModelBomItem modelBomItem = modelBomItemBiz.queryByModel(itemQueryDto);
            if (modelBomItem != null) {
                modelBomViewBom.setItemValue(modelBomItem.getItemColour());
                modelBomViewBom.setItemColour(modelBomItem.getItemColour());
                modelBomViewBom.setColourArticleNo(modelBomItem.getColourArticleNo());
            }

            //材料
            if (materialViewDtoMap != null) {
                DataMaterialViewDto dataMaterialViewDto = materialViewDtoMap.get(modelBomViewBom.getMaterialId());
                if (dataMaterialViewDto != null) {
                    //todo MaterialClassifyName不要了，先注释，后面删
//                    //物料分类
//                    modelBomViewBom.setMaterialClassifyName(dataMaterialViewDto.getMaterialClassifyName());
                    //商品代码
                    modelBomViewBom.setMidCategoryName(dataMaterialViewDto.getMidCategoryName());
                }
            }


        }

    }

    /**
     * 数据转换
     *
     * @param modelBomViewDto
     */
    private void initVoResult(ModelBomViewDto modelBomViewDto) {
        //bom颜色组合
        List<ModelBomItem> modelBomItemList = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelBomId(modelBomViewDto.getId()).build());
        if (CollUtil.isNotEmpty(modelBomItemList)) {
            List<ModelBomItemViewDto> viewDtos = ModelBomItemMapper.INSTANCE.entityList2ViewDtoList(modelBomItemList);
            modelBomViewDto.setModelBomItemList(viewDtos);
        }

        //套装标识处理
        if (StrUtil.isNotBlank(modelBomViewDto.getSuitType()) && StrUtil.isNotBlank(modelBomViewDto.getSuitTypeName())) {
            modelBomViewDto.setSuitTypeList(Arrays.asList(modelBomViewDto.getSuitType().split(",")));
            modelBomViewDto.setSuitTypeNameList(Arrays.asList(modelBomViewDto.getSuitTypeName().split(",")));
        }
    }


    /**
     * 处理转换数据
     *
     * @param addDto
     */
    private void handleAdd(ModelBomAddDto addDto) {
        //材料商
        DataCustomerViewDto dataCustomerViewDto = dataCustomerClient.queryById(addDto.getCustomerId());
        if (ObjectUtil.isNotEmpty(dataCustomerViewDto)) {
            addDto.setCustomerName(dataCustomerViewDto.getName());
        }

        //部位编码
        if (StrUtil.isNotBlank(addDto.getEscmPartCode())) {
            addDto.setPartCode(addDto.getEscmPartCode().replaceAll("\\d", ""));
        } else if (StrUtil.isNotBlank(addDto.getPartCode())){
            //修复部位代码，只取ESCM第一位
            addDto.setEscmPartCode(addDto.getPartCode());
            addDto.setPartCode(addDto.getPartCode().replaceAll("\\d", ""));
        }


        //物料
        DataMaterialViewDto dataMaterialViewDto = null;
        if (addDto.getMaterialId() != null) {
            dataMaterialViewDto = dataMaterialClient.queryById(addDto.getMaterialId());
        }
        if (ObjectUtil.isNotEmpty(dataMaterialViewDto)) {
            fillMaterialData(addDto, dataMaterialViewDto);
        }

        //校验主身面料是否重复添加
        if (StrUtil.isNotBlank(addDto.getPartCode())) {
            //校验其他部位管理物料是否存在不同
            List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder()
                    .modelId(addDto.getModelId())
                    .escmPartCode(addDto.getEscmPartCode())
                    .partCode(addDto.getPartCode())
                    .build());

            if (CollUtil.isNotEmpty(modelBomList)) {
                //校验布种和材料是否不一致
                List<String> materialCodeList = modelBomList.stream().map(ModelBom::getMaterialCode).toList();
                if (materialCodeList.size() > 0 && !materialCodeList.get(0).equals(addDto.getMaterialCode())) {
                    throw new ServiceException("所选的布种,在当前款式下已存在,且关联别的材料");
                }

                //损耗覆盖
                if (addDto.getGeneralLoss() != null) {
                    modelBomList.forEach(f -> {
                        f.setGeneralLoss(addDto.getGeneralLoss());
                    });
                } else {
                    modelBomList.forEach(f -> {
                        f.setGeneralLoss(new BigDecimal("1.01"));
                    });
                }
                modelBomBiz.updateBatchById(modelBomList);
            }


            //布种为A的时候反更新到款式信息中
            if (StrUtil.isNotBlank(addDto.getUsedPart()) && addDto.getUsedPart().contains(PartCodeStatus.INDEX_NAME.getCode())) {
                //修改款式信息主身面料
                ModelModifyDto modelModifyDto = ModelModifyDto
                        .builder()
                        .id(addDto.getModelId())
                        .mainFabricId(addDto.getMaterialId())
                        .mainFabricCode(addDto.getMaterialCode())
                        .mainFabricName(addDto.getMaterialName())
                        .build();
                modelBiz.update(modelModifyDto);
            }
        }


        //套装标识
        if (CollUtil.isNotEmpty(addDto.getSuitTypeList())) {
            addDto.setSuitType(String.join(",", addDto.getSuitTypeList()));
        }

        //套装标识
        if (StrUtil.isNotBlank(addDto.getSuitType())) {
            addDto.setSuitTypeName(getSuitTypeName(addDto.getSuitType()));
        }
    }

    private String getSuitTypeName(String suitType) {
        //套装标识名称查询
        DataDictionaryDetailQueryDto dictionaryDetailQueryDto = DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.SUIT_TYPE.getCode()).build();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtoList = dataDictionaryDetailClient.queryList(dictionaryDetailQueryDto);
        return handleGetSuitTypeName(suitType, dataDictionaryDetailViewDtoList);
    }

    private static String handleGetSuitTypeName(String suitType, List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtoList) {
        if (StrUtil.isNotBlank(suitType) && CollUtil.isNotEmpty(dataDictionaryDetailViewDtoList)) {
            Map<String, String> codeAndMap = dataDictionaryDetailViewDtoList.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName));

            List<String> suitTypeNameList = new ArrayList<>();
            //套装标识code集合
            String[] suitTypeSplit = suitType.split(",");
            for (String suit : suitTypeSplit) {
                String suitTypeName = codeAndMap.get(suit);
                if (StrUtil.isNotBlank(suitTypeName)) {
                    suitTypeNameList.add(suitTypeName);
                }
            }

            //套装标识名
            if (CollUtil.isNotEmpty(suitTypeNameList)) {
                return String.join(",", suitTypeNameList);
            }
        }
        return null;
    }

    private void fillMaterialData(ModelBomAddDto addDto, DataMaterialViewDto dataMaterialViewDto) {
        addDto.setMaterialCode(dataMaterialViewDto.getCode());
        addDto.setMaterialName(dataMaterialViewDto.getName());
        if (StrUtil.isBlank(addDto.getSpecsType())) {
            addDto.setSpecsType(dataMaterialViewDto.getSpecsType());
        }
        if (StrUtil.isBlank(addDto.getWidth())) {
            addDto.setWidth(dataMaterialViewDto.getWidth());
        }
        if (StrUtil.isNotBlank(dataMaterialViewDto.getMaterialCategoryCode())) {
            addDto.setBigCategoryName(dataMaterialViewDto.getMaterialCategoryName());
            addDto.setBigCategoryCode(dataMaterialViewDto.getMaterialCategoryCode());
        } else {
            addDto.setBigCategoryName(dataMaterialViewDto.getBigCategoryName());
            addDto.setBigCategoryCode(dataMaterialViewDto.getBigCategoryCode());
        }


        if (StrUtil.isNotBlank(dataMaterialViewDto.getUnit())) {
            DataUnitViewDto dataUnitViewDto = dataUnitClient.queryById(dataMaterialViewDto.getUnit());
            if (ObjectUtil.isNotEmpty(dataUnitViewDto)) {
                addDto.setUnit(dataUnitViewDto.getName());
            }
        }
    }

    /**
     * 处理转换数据
     *
     * @param modifyDto
     */
    private void handleUpdate(ModelBomModifyDto modifyDto) {
        ModelBom modelBom = modelBomBiz.queryById(modifyDto.getId());

        modifyDto.setEscmPartCode(CommonStringUtils.defaultString(modifyDto.getEscmPartCode()));
        //如果escmcode是空的则更新为没有
        if (StrUtil.isBlank(modifyDto.getEscmPartCode())) {
            modifyDto.setPartCode("");
        }

        //修改材料商
        if (StrUtil.isNotBlank(modifyDto.getCustomerId()) && !modifyDto.getCustomerId().equals(modelBom.getCustomerId())) {
            //材料商
            DataCustomerViewDto dataCustomerViewDto = dataCustomerClient.queryById(modifyDto.getCustomerId());
            if (ObjectUtil.isNotEmpty(dataCustomerViewDto)) {
                modifyDto.setCustomerName(dataCustomerViewDto.getName());
            }
        }

        //查询物料
        DataMaterialViewDto dataMaterialViewDto = null;
        if (modifyDto.getMaterialId() != null) {
            dataMaterialViewDto = dataMaterialClient.queryById(modifyDto.getMaterialId());
        }
        if (ObjectUtil.isNotEmpty(dataMaterialViewDto)) {
            fillMaterialData(modifyDto, dataMaterialViewDto);
        }
        //通过escm部位代码处理，得到Mes部位代码    A1->A
        if (StrUtil.isNotBlank(modifyDto.getEscmPartCode())) {
            modifyDto.setPartCode(modifyDto.getEscmPartCode().replaceAll("\\d", ""));
        }

        //布种为空直接修改
        if (StrUtil.isNotBlank(modifyDto.getEscmPartCode())) {
            handleEscmParCode(modifyDto, modelBom);
        }


        //套装标识
        if (CollUtil.isNotEmpty(modifyDto.getSuitTypeList())) {
            modifyDto.setSuitType(String.join(",", modifyDto.getSuitTypeList()));
        }
        //套装标识
        if (StrUtil.isNotBlank(modifyDto.getSuitType())) {
            modifyDto.setSuitTypeName(getSuitTypeName(modifyDto.getSuitType()));
        }

    }

    private void handleEscmParCode(ModelBomModifyDto modifyDto, ModelBom modelBom) {
        // 获取对应操作的货号
        String oldArticleNo = getOldArticleNo(modifyDto);

        List<ModelBomViewDto> modelBoms = new ArrayList<>();
        //校验布种、物料
        modelBoms = getModelBomViewDtos(modifyDto, modelBom, modelBoms, oldArticleNo);

        //损耗覆盖
        if (modifyDto.getGeneralLoss() != null
                && modelBom.getGeneralLoss() != null
                && modelBom.getGeneralLoss().compareTo(modifyDto.getGeneralLoss()) != 0) {

            List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(modifyDto.getModelId()).eqPartCode(modifyDto.getPartCode()).build());

            modelBomList.forEach(f -> {
                f.setGeneralLoss(modifyDto.getGeneralLoss());
            });

            List<ModelBom> modelBomUpdateList = ModelBomMapper.INSTANCE.viewDtoList2Entity(modelBoms);
            modelBomBiz.updateBatchById(modelBomUpdateList);
        }


        //布种为A的时候反更新到款式信息中
        if (StrUtil.isNotBlank(modifyDto.getUsedPart()) && modifyDto.getUsedPart().contains(PartCodeStatus.INDEX_NAME.getCode())) {
            //修改款式信息主身面料
            ModelModifyDto modelModifyDto = ModelModifyDto
                    .builder()
                    .id(modifyDto.getModelId())
                    .mainFabricId(modifyDto.getMaterialId())
                    .mainFabricCode(modifyDto.getMaterialCode())
                    .mainFabricName(modifyDto.getMaterialName())
                    .build();
            modelBiz.update(modelModifyDto);
        }
    }

    private List<ModelBomViewDto> getModelBomViewDtos(ModelBomModifyDto modifyDto, ModelBom modelBom, List<ModelBomViewDto> modelBoms, String oldArticleNo) {
        if (!modelBom.getEscmPartCode().equals(modifyDto.getEscmPartCode()) && modelBom.getMaterialId().equals(modifyDto.getMaterialId())) {
            //1、改布种 -> 不改物料
            modelBoms = modelBomBiz.selectByCombination(modifyDto.getModelId(), null, modifyDto.getEscmPartCode(), oldArticleNo);
            if (CollUtil.isNotEmpty(modelBoms)) {
                throw new ServiceException("新选择布种已存在,当前选择材料不同");
            }
        } else if (modelBom.getEscmPartCode().equals(modifyDto.getEscmPartCode()) && !modelBom.getMaterialId().equals(modifyDto.getMaterialId())) {
            //2、改物料 -> 不改布种
            modelBoms = modelBomBiz.selectByCombination(modifyDto.getModelId(), modifyDto.getMaterialId(), null, oldArticleNo);
            if (CollUtil.isNotEmpty(modelBoms)) {
                throw new ServiceException("新选选择材料已存在,与当前布种不同");
            }
        } else if (!modelBom.getPartCode().equals(modifyDto.getPartCode()) && !modelBom.getMaterialId().equals(modifyDto.getMaterialId())) {
            //3、改布种、改物料
            modelBoms = modelBomBiz.selectByCombination(modifyDto.getModelId(), modifyDto.getMaterialId(), modifyDto.getEscmPartCode(), oldArticleNo);
            if (CollUtil.isNotEmpty(modelBoms)) {
                List<String> materialCodeList = modelBoms.stream().map(ModelBomViewDto::getMaterialCode).toList();
                if (materialCodeList.size() > 0 && !materialCodeList.get(0).equals(modifyDto.getMaterialCode())) {
                    throw new ServiceException("新选择布种和材料,与已存布种代码关联材料不同");
                }
            }
        }
        return modelBoms;
    }

    private String getOldArticleNo(ModelBomModifyDto modifyDto) {
        String oldArticleNo = null;
        if (CollUtil.isNotEmpty(modifyDto.getModelBomItemList())) {
            ModelBomItem modelBomItem = modelBomItemBiz.queryById(modifyDto.getModelBomItemList().get(0).getId());
            if (modelBomItem != null) {
                oldArticleNo = modelBomItem.getOldArticleNo();
            }
        }
        return oldArticleNo;
    }

    private void fillMaterialData(ModelBomModifyDto modifyDto, DataMaterialViewDto dataMaterialViewDto) {
        modifyDto.setMaterialCode(dataMaterialViewDto.getCode());
        modifyDto.setMaterialName(dataMaterialViewDto.getName());
        modifyDto.setSpecsType(dataMaterialViewDto.getSpecsType());
//            modifyDto.setWidth(dataMaterialViewDto.getWidth());
        if (StrUtil.isNotBlank(dataMaterialViewDto.getMaterialCategoryCode())) {
            modifyDto.setBigCategoryName(dataMaterialViewDto.getMaterialCategoryName());
            modifyDto.setBigCategoryCode(dataMaterialViewDto.getMaterialCategoryCode());
        } else {
            modifyDto.setBigCategoryName(dataMaterialViewDto.getBigCategoryName());
            modifyDto.setBigCategoryCode(dataMaterialViewDto.getBigCategoryCode());
        }
        if (StrUtil.isNotBlank(dataMaterialViewDto.getUnit())) {
            DataUnitViewDto dataUnitViewDto = dataUnitClient.queryById(dataMaterialViewDto.getUnit());
            if (ObjectUtil.isNotEmpty(dataUnitViewDto)) {
                modifyDto.setUnit(dataUnitViewDto.getName());
            }
        }
    }


    /**
     * 批量新增处理款式bom
     *
     * @param bomAddDtos 新增dto
     * @param addDto     新增dto
     */
    private void addModelBomItemList(List<ModelBomAddDto> bomAddDtos, ModelBomAddDto addDto) {
        List<ModelBomItemAddDto> modelBomItemList = addDto.getModelBomItemList();
        if (CollUtil.isEmpty(addDto.getModelBomItemList()) && addDto.getModelBomItemList().size() == 0) {
            throw new ServiceException("bom颜色必填一个");
        }

        AtomicInteger sort = new AtomicInteger(1);
        List<ModelBomItemAddDto> itemAddDtos = new ArrayList<>();
        for (ModelBomItemAddDto modelBomItemAddDto : modelBomItemList) {
            //bom颜色为空不保存
            if (StrUtil.isBlank(modelBomItemAddDto.getItemColour())) {
                continue;
            }

            //这里的做法主要是为了防止手动新增bom,选择多个色域，现在改为一个色域就是一个bom，这样就会避免更新货号1，货号2也更新了
            ModelBomAddDto bomAddDto = ModelBomAddDto.builder().build();
            BeanUtil.copyProperties(addDto, bomAddDto);
            bomAddDto.setId(IdUtil.getSnowflakeNextIdStr());
            bomAddDtos.add(bomAddDto);

            //新增详情数据
            modelBomItemAddDto.setModelBomId(bomAddDto.getId());

            //因为数据不多，在里面调一下数据库问题不大
            //这里多查询一次是因为，如果是套装标识，这里拿到的bomitem 只有一个，可能是多个，所以需要根据货号查询被拆分的套装标识货号
            ModelColourGroup modelColourGroup = modelColourGroupBiz.queryById(modelBomItemAddDto.getModelColourGroupId());
            if (modelColourGroup != null) {

                //bom接口改造(这里将货号颜色兼容到bom表里面(冗余一下))
                bomAddDto.setItemColour(modelBomItemAddDto.getItemColour());
                bomAddDto.setModelColourGroupId(modelColourGroup.getId());
                bomAddDto.setColourArticleNo(modelColourGroup.getOldArticleNo());

                List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(modelColourGroup.getModelId()).oldArticleNo(modelColourGroup.getOldArticleNo()).build());

                modelColourGroups.forEach(f -> {
                    ModelBomItemAddDto bomItemAddDto = BeanUtil.copyProperties(modelBomItemAddDto, ModelBomItemAddDto.class);
                    bomItemAddDto.setColourDictionaryDetailCode(f.getColourDictionaryDetailCode());
                    bomItemAddDto.setColourDictionaryDetailName(f.getColourDictionaryDetailName());
                    bomItemAddDto.setColourDetails(f.getColourDetails());
                    bomItemAddDto.setColourArticleNo(f.getColourArticleNo());
                    bomItemAddDto.setOldArticleNo(f.getOldArticleNo());
                    bomItemAddDto.setSuit(f.getSuit());
                    bomItemAddDto.setSort(sort.getAndIncrement());
                    itemAddDtos.add(bomItemAddDto);
                });
            }
        }

        //后面会用到
        addDto.setAddBomIdList(bomAddDtos.stream().map(ModelBomAddDto::getId).toList());

        if (CollUtil.isEmpty(itemAddDtos) || itemAddDtos.isEmpty()) {
            throw new ServiceException("bom颜色必填一个");
        }

        modelBomItemBiz.batchAdd(itemAddDtos);
    }

    /**
     * 修改款式bomitem信息
     *
     * @param modifyDto 修改dto
     */
    private void modifyModelBomItemList(ModelBomModifyDto modifyDto) {
        List<ModelBomItemModifyDto> modelBomItemList = modifyDto.getModelBomItemList();

        List<String> deleteBomItemIdList = new ArrayList<>();
        List<ModelBomItem> itemModifyDtos = new ArrayList<>();
        List<ModelBomItemAddDto> itemAddDtos = new ArrayList<>();

        AtomicInteger sort = new AtomicInteger(1);
        for (ModelBomItemModifyDto modelBomItemModifyDto : modelBomItemList) {
            //bom颜色为空不保存
            if (StrUtil.isBlank(modelBomItemModifyDto.getItemColour())) {
                //bom颜色为空不保存
                if (StrUtil.isBlank(modelBomItemModifyDto.getId())) {
                    continue;
                } else {
                    //删除对应的bom颜色
                    deleteBomItemIdList.add(modelBomItemModifyDto.getId());
                }
                continue;
            }

            ModelColourGroup modelColourGroup = modelColourGroupBiz.queryById(modelBomItemModifyDto.getModelColourGroupId());
            if (modelColourGroup != null) {

                if (StrUtil.isNotBlank(modelBomItemModifyDto.getId())) {

                    List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelBomId(modifyDto.getId()).oldArticleNo(modelColourGroup.getOldArticleNo()).build());
                    modelBomItems.forEach(f -> {
                        f.setColourDictionaryDetailCode(modelColourGroup.getColourDictionaryDetailCode());
                        f.setColourDictionaryDetailName(modelColourGroup.getColourDictionaryDetailName());
                        f.setColourDetails(modelColourGroup.getColourDetails());
                        f.setSort(sort.getAndIncrement());
                        f.setItemColour(modelBomItemModifyDto.getItemColour());
                    });
                    itemModifyDtos.addAll(modelBomItems);

                } else {
                    List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(modelColourGroup.getModelId()).oldArticleNo(modelColourGroup.getOldArticleNo()).build());
                    modelColourGroups.forEach(f -> {
                        ModelBomItemAddDto bomItemAddDto = BeanUtil.copyProperties(modelBomItemModifyDto, ModelBomItemAddDto.class);
                        bomItemAddDto.setColourDictionaryDetailCode(f.getColourDictionaryDetailCode());
                        bomItemAddDto.setColourDictionaryDetailName(f.getColourDictionaryDetailName());
                        bomItemAddDto.setColourDetails(f.getColourDetails());
                        bomItemAddDto.setColourArticleNo(f.getColourArticleNo());
                        bomItemAddDto.setOldArticleNo(f.getOldArticleNo());
                        bomItemAddDto.setSuit(f.getSuit());
                        bomItemAddDto.setSort(sort.getAndIncrement());
                        bomItemAddDto.setModelBomId(modifyDto.getId());
                        itemAddDtos.add(bomItemAddDto);
                    });
                }
            }

        }

        //删除为空的bom颜色
        if (CollUtil.isNotEmpty(deleteBomItemIdList)) {
            modelBomItemBiz.removeBatchByIds(deleteBomItemIdList);
        }

        //修改bom颜色
        if (CollUtil.isNotEmpty(itemModifyDtos)) {
            modelBomItemBiz.updateBatchById(itemModifyDtos);
        }

        //新增bom颜色
        if (CollUtil.isNotEmpty(itemAddDtos)) {
            modelBomItemBiz.batchAdd(itemAddDtos);
        }

    }


    /**
     * 特殊分页复制
     *
     * @param source
     * @return
     */
    public PageInfo<ObjectNode> copyPageInfo(PageInfo<?> source) {
        if (source == null) {
            return null;
        }

        PageInfo<ObjectNode> pageInfo = new PageInfo<>();

        pageInfo.setTotal(source.getTotal());
        pageInfo.setList(null);
        pageInfo.setPageNum(source.getPageNum());
        pageInfo.setPageSize(source.getPageSize());
        pageInfo.setSize(source.getSize());
        pageInfo.setStartRow(source.getStartRow());
        pageInfo.setEndRow(source.getEndRow());
        pageInfo.setPages(source.getPages());
        pageInfo.setPrePage(source.getPrePage());
        pageInfo.setNextPage(source.getNextPage());
        pageInfo.setIsFirstPage(source.isIsFirstPage());
        pageInfo.setIsLastPage(source.isIsLastPage());
        pageInfo.setHasPreviousPage(source.isHasPreviousPage());
        pageInfo.setHasNextPage(source.isHasNextPage());
        pageInfo.setNavigatePages(source.getNavigatePages());
        int[] navigatepageNums = source.getNavigatepageNums();
        if (navigatepageNums != null) {
            pageInfo.setNavigatepageNums(Arrays.copyOf(navigatepageNums, navigatepageNums.length));
        }
        pageInfo.setNavigateFirstPage(source.getNavigateFirstPage());
        pageInfo.setNavigateLastPage(source.getNavigateLastPage());

        return pageInfo;
    }


    /**
     * 初始化查询DTO
     *
     * @param modelBomQueryDto 查询dto
     */
    private void initQueryDto(ModelBomQueryDto modelBomQueryDto) {
        if (StrUtil.isNotBlank(modelBomQueryDto.getArticleNo())) {
//            String articleNo = modelBomQueryDto.getArticleNo();
            List<String> articleNoList = Arrays.stream(modelBomQueryDto.getArticleNo().split("/")).toList();

            List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelId(modelBomQueryDto.getModelId()).oldArticleNoList(articleNoList).build());
            if (CollUtil.isNotEmpty(modelBomItems)) {
                List<String> bomIdList = modelBomItems.stream().map(ModelBomItem::getModelBomId).distinct().toList();
                modelBomQueryDto.setIdList(bomIdList);
            }
            modelBomQueryDto.setArticleNo(null);
            modelBomQueryDto.setArticleNoList(articleNoList);
        }

        // 1. 参数校验
        if (StrUtil.isNotBlank(modelBomQueryDto.getProductInstructCropId())){
            InstructCrop instructCrop = instructCropBiz.queryById(modelBomQueryDto.getProductInstructCropId());
            modelBomQueryDto.setSuitType(instructCrop.getSuit());
        }

    }

    /**
     * 处理导入的bom数据
     *
     * @param modelId
     * @param importMapList
     * @param modelColourGroupList
     * @param modelBomAddDtos
     * @param modelBomItems
     */
    private void handleBomAndItemList(String modelId, List<LinkedHashMap<String, Objects>> importMapList,
                                      List<ModelColourGroup> modelColourGroupList, List<ModelBomAddDto> modelBomAddDtos,
                                      List<ModelBomItemAddDto> modelBomItems, PdmModelBomImportType importType) {
        Model model = modelBiz.queryById(modelId);

        //同步导入套装标识优化
        List<DataDictionaryDetailViewDto> detailViewDtos = new ArrayList<>();
        if (model.getSuitFlag()) {
            detailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder()
                    .dictionaryCode(SelectDataSource.SUIT_USED.getCode())
                    .build());
        }

        HashMap<String, String> hashMap = new HashMap<>();
        getUnitMap(hashMap);

        for (LinkedHashMap<String, Objects> map : importMapList) {
            ModelBomAddDto bomAddDto = getModelBomAddDto(modelId, map, hashMap, model, detailViewDtos, importType);
            int size = 0;
            for (ModelColourGroup modelColourGroup : modelColourGroupList) {

                //根据色组查询数据
                String itemKey = PdmModelBomImportType.TONG_AN_ANTA.equals(importType) ? modelColourGroup.getColourDetails() : modelColourGroup.getColourDictionaryDetailName();
                String itemColour = String.valueOf(map.get(itemKey));
                if (StrUtil.isBlank(itemColour) || "null".equals(itemColour)) {
                    //没有对应的色组不需要保存bom
                    size++;
                    continue;
                }

                //如果是套装标识，拆分货号和当前bom的套装不一致则返回
                if (StrUtil.isNotBlank(bomAddDto.getSuitType())
                        && StrUtil.isNotBlank(modelColourGroup.getSuit())
                        && !bomAddDto.getSuitType().contains(modelColourGroup.getSuit())) {
                    continue;
                }

                //这里的做法主要是为了防止手动新增bom,选择多个色域，现在改为一个色域就是一个bom，这样就会避免更新货号1，货号2也更新了
                ModelBomAddDto bomNewAddDto = ModelBomAddDto.builder().build();
                BeanUtil.copyProperties(bomAddDto, bomNewAddDto);
                bomNewAddDto.setId(IdUtil.getSnowflakeNextIdStr());

                //bom接口改造(这里将货号颜色兼容到bom表里面(冗余一下))
                bomNewAddDto.setItemColour(itemColour);
                bomNewAddDto.setModelColourGroupId(modelColourGroup.getId());
                bomNewAddDto.setColourArticleNo(modelColourGroup.getOldArticleNo());

                modelBomAddDtos.add(bomNewAddDto);

                //新增详情数据
                ModelBomItemAddDto modelBomItemAddDto = ModelBomItemAddDto.builder().build();
                modelBomItemAddDto.setModelId(modelId);
                modelBomItemAddDto.setModelBomId(bomNewAddDto.getId());
                modelBomItemAddDto.setModelColourGroupId(modelColourGroup.getId());
                modelBomItemAddDto.setColourArticleNo(modelColourGroup.getColourArticleNo());
                modelBomItemAddDto.setOldArticleNo(modelColourGroup.getOldArticleNo());
                modelBomItemAddDto.setSuit(modelColourGroup.getSuit());
                modelBomItemAddDto.setColourDetails(modelColourGroup.getColourDetails());
                modelBomItemAddDto.setOldArticleNo(modelColourGroup.getOldArticleNo());

                modelBomItemAddDto.setColourDictionaryDetailCode(modelColourGroup.getColourDictionaryDetailCode());
                modelBomItemAddDto.setColourDictionaryDetailName(modelColourGroup.getColourDictionaryDetailName());
                modelBomItemAddDto.setItemColour(itemColour);
                modelBomItems.add(modelBomItemAddDto);
            }

            //没有对应的色组不需要保存bom(一条也没有的时候)
            if (modelColourGroupList.size() == size) {
                modelBomAddDtos.remove(bomAddDto);
            }
        }

        //重新循环处理数据
        if (CollUtil.isNotEmpty(modelBomAddDtos)) {
            handleModelBomAddData(modelBomAddDtos);
        }
    }

    /**
     * 获取导入数据
     *
     * @param modelId
     * @param map
     * @param hashMap
     * @param model
     * @param detailViewDtos
     * @param importType
     */
    private ModelBomAddDto getModelBomAddDto(String modelId, LinkedHashMap<String, Objects> map, HashMap<String, String> hashMap,
                                                    Model model, List<DataDictionaryDetailViewDto> detailViewDtos, PdmModelBomImportType importType) {
        ModelBomAddDto bomAddDto = ModelBomAddDto.builder().build();
        bomAddDto.setId(IdUtil.getSnowflakeNextIdStr());
        bomAddDto.setModelId(modelId);

        String partCode = getMapDataToString(map, "部位代码");
        if (StrUtil.isNotBlank(partCode)) {
            //修复部位代码，只取ESCM第一位
            bomAddDto.setEscmPartCode(partCode);
            bomAddDto.setPartCode(partCode.replaceAll("\\d", ""));
        } else {
            bomAddDto.setPartCode("");
        }

        if (PdmModelBomImportType.CHANG_TING_ANTA.equals(importType)) {
            //长汀安踏模板处理
            getModelBomAddDtoChangTingAnta(map, hashMap, bomAddDto);

        } else if (PdmModelBomImportType.TONG_AN_ANTA.equals(importType)) {
            //获取同安安踏导入数据
            getModelBomAddDtoTongAnAnta(map, hashMap, bomAddDto);
        } else {
            throw new ServiceException("暂不支持此导入类型");
        }

        //套装表标识
        //套装标识名称查询
        bomAddDto.setSuitType(getMapDataToString(map, "套装表标识"));
        bomAddDto.setSuitTypeName(handleGetSuitTypeName(bomAddDto.getSuitType(), detailViewDtos));

        //bom套装标识根据字典数据匹配
        if (model.getSuitFlag() && CollUtil.isNotEmpty(detailViewDtos) && StrUtil.isNotBlank(bomAddDto.getUsedPart()) && StrUtil.isBlank(bomAddDto.getSuitType())) {
            String suitType = detailViewDtos.stream().filter(d -> bomAddDto.getUsedPart().contains(d.getDictName())).map(DataDictionaryDetailViewDto::getDictCode).distinct().collect(Collectors.joining(","));
            bomAddDto.setSuitType(suitType);
            bomAddDto.setSuitTypeName(suitType);
        }
        return bomAddDto;
    }

    /**
     * 获取同安安踏导入数据
     * @param map
     * @param hashMap
     * @param bomAddDto
     */
    private static void getModelBomAddDtoTongAnAnta(LinkedHashMap<String, Objects> map, HashMap<String, String> hashMap, ModelBomAddDto bomAddDto) {
        // 物料类型
        bomAddDto.setBigCategoryName(StrUtil.isNotBlank(bomAddDto.getPartCode()) ? "面料" : "辅料");

        bomAddDto.setMaterialCode(getMapDataToString(map, "物料编号"));
        bomAddDto.setMaterialName(getMapDataToString(map, "物料名称"));

        // todo 色组合
        // 损耗 规定值
        bomAddDto.setGeneralLoss(new BigDecimal("1.01"));

        // 面料后整理
        String fabricFinish = getMapDataToString(map, "后整理");
        if (StrUtil.isNotBlank(fabricFinish)) {
            bomAddDto.setFabricFinish(fabricFinish);
        }

        // 面料功能性
        String fabricFunctionality = getMapDataToString(map, "功能性");
        if (StrUtil.isNotBlank(fabricFunctionality)) {
            bomAddDto.setFabricFunctionality(fabricFunctionality);
        }

        String oneAmountUsed = getMapDataToString(map, "单耗");
        if (StrUtil.isNotBlank(oneAmountUsed)) {
            bomAddDto.setOneAmountUsed(new BigDecimal(oneAmountUsed));
        }

        // 单位
        String unit = getMapDataToString(map, "单位");
        if (StrUtil.isNotBlank(unit)) {
            String convertUnit = hashMap.getOrDefault(unit, unit);
            bomAddDto.setUnit(convertUnit);
        }

        //料率
        String rate = getMapDataToString(map, "料率");
        if (StrUtil.isNotBlank(rate)) {
            bomAddDto.setRate(new BigDecimal(rate));
        }

        //使用部位
        bomAddDto.setUsedPart(getMapDataToString(map, "使用部位"));

        // 供应商
        bomAddDto.setCustomerName(getMapDataToString(map, "供应商"));
    }

    /**
     * 长汀安踏模板处理
     * @param map
     * @param hashMap
     * @param bomAddDto
     */
    private static void getModelBomAddDtoChangTingAnta(LinkedHashMap<String, Objects> map, HashMap<String, String> hashMap, ModelBomAddDto bomAddDto) {
        //使用部位
        bomAddDto.setUsedPart(getMapDataToString(map, "使用部位"));
        String unit = getMapDataToString(map, "采购单位");
        if (StrUtil.isNotBlank(unit)) {
            String convertUnit = hashMap.getOrDefault(unit, unit);
            bomAddDto.setUnit(convertUnit);
        }
        bomAddDto.setMaterialCode(getMapDataToString(map, "材料编号"));
        bomAddDto.setMaterialName(getMapDataToString(map, "材料名称"));
        bomAddDto.setCustomerName(getMapDataToString(map, "供应商"));
        //规格
        bomAddDto.setSpecsType(getMapDataToString(map, "规格"));
        //门幅
        bomAddDto.setWidth(getMapDataToString(map, "幅宽"));
        //材料类型
        bomAddDto.setBigCategoryName(getMapDataToString(map, "材料类型"));
        bomAddDto.setBigCategoryCode(MaterialType.getCodeByName(bomAddDto.getBigCategoryName()));

        // 克重
        String weight = getMapDataToString(map, "克重");
        if (StrUtil.isNotBlank(weight)) {
            bomAddDto.setWeight(weight);
        }

        String oneAmountUsed = getMapDataToString(map, "单件用量");
        if (StrUtil.isNotBlank(oneAmountUsed)) {
            bomAddDto.setOneAmountUsed(new BigDecimal(oneAmountUsed));
        }

        //单价
        String price = getMapDataToString(map, "单价");
        if (StrUtil.isNotBlank(price)) {
            try {
                bomAddDto.setPrice(new BigDecimal(price.trim()));
            } catch (NumberFormatException e) {
                bomAddDto.setPrice(BigDecimal.ZERO);
            }
        }

        //松布时间
        String looseFabricTiming = getMapDataToString(map, "松布时间");
        if (StrUtil.isNotBlank(looseFabricTiming)) {
            bomAddDto.setLooseFabricTiming(Integer.valueOf(looseFabricTiming));
        }
        //开发采购用量
        String batchAmountUsed = getMapDataToString(map, "开发采购用量");
        if (StrUtil.isNotBlank(batchAmountUsed)) {
            bomAddDto.setBatchAmountUsed(new BigDecimal(batchAmountUsed));
        }
        //损耗
        String generalLoss = getMapDataToString(map, "损耗");
        if (StrUtil.isNotBlank(generalLoss)) {
            bomAddDto.setGeneralLoss(new BigDecimal(generalLoss));
        }
        //料率
        String rate = getMapDataToString(map, "料率");
        if (StrUtil.isNotBlank(rate)) {
            bomAddDto.setRate(new BigDecimal(rate));
        }
        // 面料功能性
        String fabricFunctionality = getMapDataToString(map, "面料功能性");
        if (StrUtil.isNotBlank(fabricFunctionality)) {
            bomAddDto.setFabricFunctionality(fabricFunctionality);
        }
        // 面料后整理
        String fabricFinish = getMapDataToString(map, "面料后整理");
        if (StrUtil.isNotBlank(fabricFinish)) {
            bomAddDto.setFabricFinish(fabricFinish);
        }

        //备注
        bomAddDto.setMemo(getMapDataToString(map, "材料备注"));
        bomAddDto.setMaterialsDesc(getMapDataToString(map, "材料备注"));
    }


    private static String getMapDataToString(LinkedHashMap<String, Objects> map, String key) {
        String data = String.valueOf(map.get(key));
        if (StrUtil.isNotBlank(data) && !"null".equals(data)) {
            return data;
        }
        return null;
    }

    private void handleModelBomAddData(List<ModelBomAddDto> modelBomAddDtos) {
        List<String> materialCodeList = modelBomAddDtos.stream().map(ModelBomAddDto::getMaterialCode).filter(StrUtil::isNotBlank).toList();
        List<String> simpleNameList = modelBomAddDtos.stream().map(ModelBomAddDto::getCustomerName).filter(StrUtil::isNotBlank).toList();
        List<String> unitNameList = modelBomAddDtos.stream().map(ModelBomAddDto::getUnit).filter(StrUtil::isNotBlank).toList();

        Map<String, DataMaterialViewDto> dataMaterialViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(materialCodeList) && materialCodeList.size() > 0) {
            List<DataMaterialViewDto> materialViewDtos = dataMaterialClient.queryByCode(materialCodeList);
            if (CollUtil.isNotEmpty(materialViewDtos)) {
                dataMaterialViewDtoMap = materialViewDtos.stream().collect(Collectors.toMap(DataMaterialViewDto::getCode, Function.identity(), (k1, k2) -> k2));
            }
        }

        Map<String, DataCustomerViewDto> customerViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(simpleNameList) && simpleNameList.size() > 0) {
            List<DataCustomerViewDto> dataCustomerViewDtos = dataCustomerClient.queryList(DataCustomerQueryDto.builder().simpleNameList(simpleNameList).build());
            if (CollUtil.isNotEmpty(dataCustomerViewDtos)) {
                customerViewDtoMap = dataCustomerViewDtos.stream().collect(Collectors.toMap(DataCustomerViewDto::getSimpleName, Function.identity(), (k1, k2) -> k2));
            }
        }

        Map<String, DataUnitViewDto> dataUnitViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(unitNameList) && unitNameList.size() > 0) {
            List<DataUnitViewDto> dataUnitViewDtos = dataUnitClient.queryUnitList(DataUnitQueryDto.builder().nameList(unitNameList).build());
            if (CollUtil.isNotEmpty(dataUnitViewDtos)) {
                dataUnitViewDtoMap = dataUnitViewDtos.stream().collect(Collectors.toMap(DataUnitViewDto::getName, Function.identity(), (k1, k2) -> k2));
            }
        }


        Map<String, DataMaterialViewDto> finalDataMaterialViewDtoMap = dataMaterialViewDtoMap;
        Map<String, DataCustomerViewDto> finalCustomerViewDtoMap = customerViewDtoMap;
        Map<String, DataUnitViewDto> finalDataUnitViewDtoMap = dataUnitViewDtoMap;
        modelBomAddDtos.forEach(f -> {

            DataUnitViewDto dataUnitViewDto = finalDataUnitViewDtoMap.get(f.getUnit());
            if (dataUnitViewDto != null) {
                f.setUnit(dataUnitViewDto.getCode());
            }

            DataMaterialViewDto materialViewDto = finalDataMaterialViewDtoMap.get(f.getMaterialCode());
            if (materialViewDto != null) {
                f.setMaterialCode(materialViewDto.getCode());
                f.setMaterialName(materialViewDto.getName());
                f.setMaterialId(materialViewDto.getId());

                f.setSpecsType(materialViewDto.getSpecsType());
                f.setWidth(materialViewDto.getWidth());

                if (StrUtil.isBlank(f.getUnit())) {
                    f.setUnit(materialViewDto.getUnit());
                }
            }

            DataCustomerViewDto dataCustomerViewDto = finalCustomerViewDtoMap.get(f.getCustomerName());
            if (dataCustomerViewDto != null) {
                f.setCustomerName(dataCustomerViewDto.getName());
                f.setCustomerId(dataCustomerViewDto.getId());
            }
        });
    }

    private void getUnitMap(HashMap<String, String> hashMap) {
        List<DataUnitViewDto> unitViewDtos = dataUnitClient.queryUnitList(DataUnitQueryDto.builder().build());
        if (CollUtil.isNotEmpty(unitViewDtos)) {
            unitViewDtos.forEach(f -> {
                if (StrUtil.isNotBlank(f.getName())) {
                    hashMap.put(f.getName(), f.getCode());
                }
                if (StrUtil.isNotBlank(f.getMemo())) {
                    hashMap.put(f.getMemo(), f.getCode());
                }
            });
        }
    }


    /**
     * 拆分套装
     *
     * @param modelId
     */
    @Override
    public void splitSuitModelArticle(String modelId) {

        //拆分套装校验前置处理
        SplitSuitModelArticleCheckResult result = getSplitSuitModelArticleCheckResult(modelId);
        if (result == null) {
            return;
        }

        //遍历货号集合
        result.oldArticleNoAndBomItemGroup().forEach((oldArticleNo, modelBomItemList) -> {
            //查询老货号下面所有的bomItem数据
            List<ModelBom> modelBomList = modelBomItemList.stream().map(m -> result.modelBomMap().get(m.getModelBomId())).filter(Objects::nonNull).toList();
            //过滤掉suitTypeName为null的记录
            List<ModelBom> validModelBomList = modelBomList.stream()
                .filter(m -> StrUtil.isNotBlank(m.getSuitTypeName()))
                .toList();
            //查询过滤所有的套装标识
            List<String> suitTypeList = validModelBomList.stream().map(m -> List.of(m.getSuitTypeName().split(","))).flatMap(Collection::stream).distinct().sorted().toList();

            //查询老货号下面所有的色域数据
            List<ModelColourGroup> modelColourGroupList = result.oldArticleNoAndColourGroup().get(oldArticleNo);

            //如果套装标识大于色域数据，则进行补全（防止索引异常，因为会多也肯会少）
            if (suitTypeList.size() > modelColourGroupList.size()) {
                for (int i = 0; i < suitTypeList.size() - modelColourGroupList.size(); i++) {
                    ModelColourGroup modelColourGroup = BeanUtil.copyProperties(modelColourGroupList.get(0), ModelColourGroup.class);
                    modelColourGroup.setId(null);
                    modelColourGroupList.add(modelColourGroup);
                }
            }

            AtomicBoolean splitBoolean = new AtomicBoolean(false);
            //遍历标识处理货号数据
            for (int i = 0; i < suitTypeList.size(); i++) {
                ModelColourGroup modelColourGroup = modelColourGroupList.get(i);
                String suitType = suitTypeList.get(i);

                //新的货号
//                String newArticleNo = modelColourGroup.getColourArticleNo().replace(modelColourGroup.getSuit() == null ? modelCode : modelCode + modelColourGroup.getSuit(),modelCode + suitType);
                String newArticleNo = modelColourGroup.getOldArticleNo() + "/" + suitType;

                if (!newArticleNo.equals(modelColourGroup.getOldArticleNo())) {
                    splitBoolean.set(true);
                }

                modelColourGroup.setColourArticleNo(newArticleNo);

                //如果没生成最新的套装标识、或者上面补齐的数据，货号进行一个变更
                if (StrUtil.isNotBlank(modelColourGroup.getId())) {
                    //更新
                    modelColourGroup.setSuit(suitType);
                    modelColourGroupBiz.updateById(modelColourGroup);

                } else if (StrUtil.isBlank(modelColourGroup.getSuit()) || !suitType.equals(modelColourGroup.getSuit())) {

                    modelColourGroup.setSuit(suitType);
                    modelColourGroup.setId(IdUtil.getSnowflakeNextIdStr());
                    modelColourGroupBiz.save(modelColourGroup);
                }
            }

            //判断是否需要拆分货号，如果不需要拆成就返回，防止浪费性能
            if (!splitBoolean.get()) {
                return;
            }

            //如果套装标识多余，删除多余的数据
            if (suitTypeList.size() < modelColourGroupList.size()) {
                //删除多余的色域数据
                List<ModelColourGroup> colourGroups = modelColourGroupList.subList(suitTypeList.size(), modelColourGroupList.size());
                //删除多余的色组数据
                modelColourGroupBiz.removeBatchByIds(colourGroups.stream().map(ModelColourGroup::getId).toList());
            }


            //查询老货号下所有的套装货号
            List<ModelColourGroup> colourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(modelId).oldArticleNo(oldArticleNo).build());
            Map<String, ModelColourGroup> modelColourGroupMap = colourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, Function.identity()));


            Map<String, List<ModelBomItem>> modelBomIdGroup = modelBomItemList.stream().collect(Collectors.groupingBy(ModelBomItem::getModelBomId));

            //对bom列表进行去重
            modelBomList = modelBomList.stream().distinct().toList();
//            modelBomList.stream().filter()
            //拆分套装新增或修改货号
            splitSuitModelArticleHandleBomAndGroupAddOrUpdate(oldArticleNo, modelBomList, modelBomIdGroup, modelColourGroupMap);

        });

    }

    /**
     * 拆分套装新增或修改货号
     * @param oldArticleNo
     * @param modelBomList
     * @param modelBomIdGroup
     * @param modelColourGroupMap
     */
    private void splitSuitModelArticleHandleBomAndGroupAddOrUpdate(String oldArticleNo, List<ModelBom> modelBomList, Map<String, List<ModelBomItem>> modelBomIdGroup, Map<String, ModelColourGroup> modelColourGroupMap) {
        //遍历当前款号下面的bom
        for (ModelBom modelBom : modelBomList) {
            List<ModelBomItem> bomItems = modelBomIdGroup.get(modelBom.getId());
            List<String> bomItemArticleNoList = bomItems.stream().map(ModelBomItem::getColourArticleNo).collect(Collectors.toList());

            AtomicBoolean indexPartCodeBoolean = new AtomicBoolean(false);
            if (StrUtil.isNotBlank(modelBom.getUsedPart()) && modelBom.getUsedPart().contains(PartCodeStatus.INDEX_NAME.getCode())) {
                indexPartCodeBoolean.set(true);
            }

            //分割出套装数据来
            if (StrUtil.isBlank(modelBom.getSuitTypeName())) {
                log.warn("BOM记录 {} 的套装标识名称为空，跳过处理", modelBom.getId());
                continue;
            }
            String[] suitTypeNameSplit = modelBom.getSuitTypeName().split(",");

            //组装新的套装货号进行校验是否删除 （删除掉重新插入新增bomItem）
            for (String suitType : suitTypeNameSplit) {
                String newArticleNo = oldArticleNo + "/" + suitType;

                //如果新增的套装标识不存在货号中，则新增一条bomItem数据
                if (!bomItemArticleNoList.contains(newArticleNo)) {
                    ModelColourGroup modelColourGroup = modelColourGroupMap.get(newArticleNo);
                    if (modelColourGroup != null) {
                        ModelBomItem modelBomItem = BeanUtil.copyProperties(bomItems.get(0), ModelBomItem.class);

                        //这边暂时判断一下吧，如果是历史货号已经拆分了，这里的货号和bomitem的货号是一致的，没必要再新增处理了
                        if (newArticleNo.equals(modelBomItem.getColourArticleNo())) {
                            bomItems.remove(bomItems.get(0));
                            continue;
                        }
                        modelBomItem.setId(IdUtil.getSnowflakeNextIdStr());
                        modelBomItem.setColourArticleNo(newArticleNo);
                        modelBomItem.setModelColourGroupId(modelColourGroup.getId());
                        modelBomItem.setSuit(suitType);
                        modelBomItemBiz.save(modelBomItem);

                        //更改货号T1,T2..对应的主身布种
                        if (indexPartCodeBoolean.get() && modelColourGroup.getSuit().equals(suitType)) {
                            modelColourGroup.setIndexPartCode(modelBom.getPartCode());
                            modelColourGroupBiz.updateById(modelColourGroup);
                        }
                    }


                }

                bomItemArticleNoList.remove(newArticleNo);
            }

            //删除多余的bomItem数据
            if (CollUtil.isNotEmpty(bomItemArticleNoList) && bomItemArticleNoList.size() > 0 && CollUtil.isNotEmpty(bomItems)) {
                List<ModelBomItem> bomItemList = bomItems.stream().filter(item -> bomItemArticleNoList.contains(item.getColourArticleNo())).toList();
                modelBomItemBiz.removeBatchByIds(bomItemList.stream().map(ModelBomItem::getId).toList());
            }
        }
    }

    private SplitSuitModelArticleCheckResult getSplitSuitModelArticleCheckResult(String modelId) {
        //款式
        Model model = modelBiz.queryById(modelId);
        if (!model.getSuitFlag()) {
            //不是套装不做处理
            return null;
        }

        String modelCode = model.getModelCode();

        List<ModelBom> modelBoms = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(modelBoms)) {
            return null;
        }

        //过滤套装数据
        List<ModelBom> filterModelBomList = modelBoms.stream().filter(f -> {
            // suitType 不为空
            boolean hasSuitType = StrUtil.isNotBlank(f.getSuitType());
            // partCode 不为空
            boolean hasPartCode = StrUtil.isNotBlank(f.getPartCode());
            // suitTypeName 也不为空（新增校验）
            boolean hasSuitTypeName = StrUtil.isNotBlank(f.getSuitTypeName());

            if (hasSuitType && !hasSuitTypeName) {
                log.warn("BOM记录 {} 的套装标识名称为空，数据可能不完整", f.getId());
            }

            return hasSuitType && hasPartCode && hasSuitTypeName;
        }).toList();
        if (CollUtil.isEmpty(filterModelBomList)) {
            return null;
        }
        //查询货号数据
        List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelBomIdList(filterModelBomList.stream().map(ModelBom::getId).toList()).build());
        if (CollUtil.isEmpty(modelBomItems)) {
            return null;
        }

        //查询货号数据
        ModelColourGroupQueryDto groupQueryDto = ModelColourGroupQueryDto.builder().modelId(modelId).build();
        groupQueryDto.setSortColumn("+sort");
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(modelColourGroups)) {
            return null;
        }
        Map<String, List<ModelColourGroup>> oldArticleNoAndColourGroup = modelColourGroups.stream().collect(Collectors.groupingBy(ModelColourGroup::getOldArticleNo, LinkedHashMap::new, Collectors.toList()));


        //将所有的bom、bomItem、colourGroup全部查询出来
        //将有套装标识的货号拆出来
        //分组套装
        Map<String, ModelBom> modelBomMap = modelBoms.stream().collect(Collectors.toMap(ModelBom::getId, Function.identity()));

        //bomItem 按照老的货号进行分组
        Map<String, List<ModelBomItem>> oldArticleNoAndBomItemGroup = modelBomItems.stream().collect(Collectors.groupingBy(ModelBomItem::getOldArticleNo));
        SplitSuitModelArticleCheckResult result = new SplitSuitModelArticleCheckResult(oldArticleNoAndColourGroup, modelBomMap, oldArticleNoAndBomItemGroup);
        return result;
    }

    private record SplitSuitModelArticleCheckResult(Map<String, List<ModelColourGroup>> oldArticleNoAndColourGroup, Map<String, ModelBom> modelBomMap, Map<String, List<ModelBomItem>> oldArticleNoAndBomItemGroup) {
    }

    @Override
    public void exportBomExcel(String modelId, HttpServletResponse response) {
        // 0.查询款式信息
        ModelGetVo modelGetVo = modelPdmService.queryById(modelId);
        if (modelGetVo == null) {
            throw new ServiceException("该款式不存在");
        }

        // 1. 查询所有色组
        List<ModelColourGroupViewDto> colourGroups = modelColourGroupService.queryList(ModelColourGroupQueryDto.builder().eqModelId(modelId).build());
        if (CollUtil.isEmpty(colourGroups)) {
            throw new ServiceException("该款式下无色组信息，无法导出BOM");
        }
        // 2. 构建多Sheet导出结构
        boolean hasData = false;
        List<Map<String, Object>> sheetList = new ArrayList<>();
        for (ModelColourGroupViewDto group : colourGroups) {
            ModelBomQueryDto bomQuery = ModelBomQueryDto.builder()
                    .modelId(modelId)
                    .colourArticleNo(group.getColourArticleNo())
                    .build();
            // 2.1 查询BOM列表(一个款式下不会有很多bom信息)
            List<ModelBomViewDto> bomList = this.queryModelColourGroupList(bomQuery);
            if (CollUtil.isNotEmpty(bomList)) {
                hasData = true;
                Map<String, Object> sheetMap = new HashMap<>();
                // title字段应为ExportParams类型
                String sheetTitle = StrUtil.format("{}({})", group.getColourDetails(), group.getColourArticleNo());
                ExportParams exportParams = new ExportParams(sheetTitle, sheetTitle);
                List<EasyPoiModelBomVo> exportList = BeanUtil.copyToList(
                        bomList.stream().sorted(Comparator.comparing(ModelBomViewDto::getId)).toList(),
                        EasyPoiModelBomVo.class);
                sheetMap.put("title", exportParams);
                sheetMap.put("entity", EasyPoiModelBomVo.class);
                sheetMap.put("data", exportList);
                sheetList.add(sheetMap);
            }
        }
        if (!hasData) {
            throw new ServiceException("该款式下无BOM明细，无法导出");
        }
        // 3. 多Sheet导出
        try {
            String fileName = "BOM导出_" + modelGetVo.getModelCode() + "_" + DateUtil.format(new Date(), DatePattern.PURE_DATETIME_PATTERN);
            EasyPoiExcelUtil.exportExcel(
                    sheetList,
                    fileName,
                    response);
        } catch (Exception e) {
            throw new ServiceException("导出BOM Excel失败: " + e.getMessage());
        }
    }

    /**
     * 查询BOM-布种
     *
     * @param queryModelBomDto 查询参数
     * @return {@link List }<{@link ObjectNode }>
     */
    @Override
    public List<ObjectNode> optionsBomPartCode(ModelBomQueryDto queryModelBomDto) {
        if (StrUtil.isBlank(queryModelBomDto.getModelId()) || StrUtil.isBlank(queryModelBomDto.getArticleNo())) {
            throw new ServiceException("参数错误");
        }

        List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto
                .builder().modelId(queryModelBomDto.getModelId()).colourArticleNo(queryModelBomDto.getArticleNo()).build());
        if (CollUtil.isNotEmpty(modelBomItems)) {
            List<String> modelBomIdList = modelBomItems.stream().map(ModelBomItem::getModelBomId).distinct().toList();
            queryModelBomDto.setIdList(modelBomIdList);
        }

        ModelBomQueryDto bomQueryDto = ModelBomQueryDto.builder().modelId(queryModelBomDto.getModelId())
                .colourArticleNo(queryModelBomDto.getArticleNo()).partCodeFlag(true).idList(queryModelBomDto.getIdList()).build();

        List<ModelBom> modelBomList = modelBomBiz.queryBomPartCode(bomQueryDto);
        if (CollUtil.isEmpty(modelBomList)) {
            return null;
        }


        // 查询部位代码
        List<DataDictionaryDetailViewDto> detailViewDtoList = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.BOM_PART_CODE.getCode()).build());
        if (CollUtil.isEmpty(detailViewDtoList)) {
            return null;
        }
        List<String> partCode = detailViewDtoList.stream().map(DataDictionaryDetailViewDto::getDictCode).toList();
        return modelBomList.stream().filter(modelBom -> partCode.contains(modelBom.getPartCode())).map(modelBom -> {
            ObjectNode objectNode = JsonUtils.createJson();
            objectNode.put("code", modelBom.getPartCode());
            objectNode.put("partCode", modelBom.getPartCode());
            return objectNode;
        }).toList();
    }

    /**
     * 查询Kitting状态的BOM列表
     *
     * @param queryModelBomDto 查询参数
     * @return {@link List }<{@link ModelBomGetVo }>
     */
    @Override
    public List<ModelBomGetVo> queryKittingStatusBomList(ModelBomQueryDto queryModelBomDto) {
        // 1. 参数校验
        if (StrUtil.isBlank(queryModelBomDto.getModelId()) || StrUtil.isBlank(queryModelBomDto.getProductInstructCropId())){
            throw new ServiceException("参数错误:modelId、productInstructCropId");
        }

        //查询款式
        Model model = modelBiz.queryById(queryModelBomDto.getModelId());
        if (Objects.isNull( model)){
            throw new ServiceException("该款式不存在");
        }

        InstructCrop instructCrop = instructCropBiz.queryById(queryModelBomDto.getProductInstructCropId());
        if (Objects.isNull(instructCrop)){
            throw new ServiceException("裁剪指令单不存在");
        }

        ModelBomQueryDto bomQueryDto = ModelBomQueryDto.builder()
                .modelId(queryModelBomDto.getModelId())
                .partCodeFlag(true)
//                .suitType(instructCrop.getSuit())
                .build();

        bomQueryDto.setSortColumn("+partCode");
        //查询全部bom
        List<ModelBom> modelBoms = modelBomBiz.queryList(bomQueryDto);
        if (CollUtil.isEmpty(modelBoms)) {
            return null;
        }

        modelBoms = modelBoms.stream().filter(f -> StrUtil.isBlank(f.getSuitType()) || f.getSuitType().equals(instructCrop.getSuit())).toList();

        //查询bom明细
        List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelId(queryModelBomDto.getModelId()).build());
        Map<String, String> articleNoMap = modelBomItems.stream().collect(Collectors.toMap(ModelBomItem::getModelBomId, ModelBomItem::getColourArticleNo, (k1, k2) -> k2));

        List<ModelBomGetVo> modelBomGetVos = ModelBomMapper.INSTANCE.entityList2VoList(modelBoms);
        modelBomGetVos.forEach(f -> {
            f.setArticleNo(articleNoMap.get(f.getId()));
            if (f.getKittingSettingStatus() == null || f.getKittingSettingStatus()){
                //历史数据为空，或者设置为true的时候，是启用校验
                f.setKittingSettingStatus(true);
                f.setKittingSettingStatusName("是");
            }else {
                f.setKittingSettingStatusName("否");
            }
        });
        return modelBomGetVos;
    }

    /**
     * 批量设置Kitting状态
     *
     * @param modelBomPutVo 批量设置参数
     * @return {@link String }
     */
    @Override
    public Boolean batchKittingStatus(ModelBomPutVo modelBomPutVo) {

        if (CollUtil.isEmpty(modelBomPutVo.getModelBomUpdateList())){
            throw new ServiceException("参数错误:modelBomUpdateList");
        }

        List<ModelBom> bomModifyDtos = modelBomPutVo.getModelBomUpdateList().stream().map(m -> ModelBom.builder().id(m.getId()).kittingSettingStatus(m.getKittingSettingStatus()).build()).toList();


        return modelBomBiz.updateBatchById(bomModifyDtos);
    }

}
