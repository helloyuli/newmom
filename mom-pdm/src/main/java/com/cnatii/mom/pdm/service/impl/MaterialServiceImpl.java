package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.data.client.DataCustomerClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataMaterialClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.pdm.MaterialSourceType;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.dto.add.MaterialAddDto;
import com.cnatii.mom.common.pdm.dto.query.MaterialPickingDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.query.MaterialQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskBomQueryDto;
import com.cnatii.mom.common.pdm.dto.view.MaterialViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.MaterialBiz;
import com.cnatii.mom.pdm.biz.MaterialPickingDetailBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBomBiz;
import com.cnatii.mom.pdm.entity.MaterialPickingDetail;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskBom;
import com.cnatii.mom.pdm.mapper.MaterialMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.MaterialService;
import com.cnatii.mom.pdm.vo.output.MaterialGetVo;
import com.cnatii.mom.pdm.vo.query.MaterialQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * pdm物料档案 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@Service
@RequiredArgsConstructor
public class MaterialServiceImpl implements MaterialService {
    @Resource
    private ProductModelClient modelClient;

    private final MaterialBiz biz;
    private final MaterialPickingDetailBiz materialPickingDetailBiz;
    private final DataMaterialClient dataMaterialClient;
    private final DataCustomerClient dataCustomerClient;
    private final ModelSamplingTaskBomBiz modelSamplingTaskBomBiz;

    @Override
    public RestResult<List<MaterialGetVo>> page(MaterialQueryVo queryMaterialVo) {

        //1、信息转换处理
        MaterialQueryDto queryMaterialDto = MaterialMapper.INSTANCE.queryVo2Dto(queryMaterialVo);

        //查询数据
        PageInfo<MaterialViewDto> pageInfo = biz.queryMaterialPage(queryMaterialDto);
        if (pageInfo == null) {
            return RestResult.success(null);
        }
        //转换数据
        List<MaterialGetVo> getVoList = MaterialMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        iniPageResult(getVoList);
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 新增物料管理
     *
     * @param addDto
     * @return
     */
    @Override
    public Boolean add(MaterialAddDto addDto) {

        //物料信息
        if (StrUtil.isNotBlank(addDto.getDataMaterialId())) {
            DataMaterialViewDto dataMaterialViewDto = null;
            if (addDto.getDataMaterialId() != null) {
                dataMaterialViewDto = dataMaterialClient.queryById(addDto.getDataMaterialId());
            }
            if (ObjectUtil.isNotEmpty(dataMaterialViewDto)) {
                addDto.setMaterialCode(dataMaterialViewDto.getCode());
                addDto.setMaterialName(dataMaterialViewDto.getName());
                addDto.setColor(dataMaterialViewDto.getColor());
                addDto.setBigCategoryName(dataMaterialViewDto.getBigCategoryName());
            }
        }
        //供应商信息
        if (StrUtil.isNotBlank(addDto.getCustomerId())) {
            DataCustomerViewDto customerViewDto = dataCustomerClient.queryById(addDto.getCustomerId());
            if (ObjectUtil.isNotEmpty(customerViewDto)) {
                addDto.setCustomerName(customerViewDto.getName());
            }
        }
        //
        addDto.setSourceType(MaterialSourceType.PROCURE.getCode());

        return biz.add(addDto);
    }

    /**
     * 获取物料管理列表-同安
     *
     * @param queryMaterialVo
     * @return
     */
    @Override
    public RestResult<List<MaterialGetVo>> taQueryPage(MaterialQueryVo queryMaterialVo) {
        //1、信息转换处理
        MaterialQueryDto queryMaterialDto = MaterialMapper.INSTANCE.queryVo2Dto(queryMaterialVo);

        // 封装查询条件
        if (initQuery(queryMaterialDto)) {
            return RestResult.success(null);
        }

        //查询数据
        PageInfo<MaterialViewDto> pageInfo = biz.queryMaterialPage(queryMaterialDto);
        if (pageInfo == null) {
            return RestResult.success(null);
        }
        //转换数据
        List<MaterialGetVo> getVoList = MaterialMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        iniPageResult(getVoList);

        //查询组合
        List<String> combinationSummaryList = getVoList.stream().map(MaterialGetVo::getCombinationSummary).distinct().toList();
        //安装物料使用情况查询bom
        List<ModelSamplingTaskBom> modelSamplingTaskBoms = modelSamplingTaskBomBiz.queryList(ModelSamplingTaskBomQueryDto.builder().combinationSummaryList(combinationSummaryList).build());

        //查询款式数据
        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        Map<String, Set<String>> combinationSummaryAndModelIdMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelSamplingTaskBoms)){
            //组合与款式ID
            combinationSummaryAndModelIdMap = modelSamplingTaskBoms.stream().collect(Collectors.groupingBy(ModelSamplingTaskBom::getCombinationSummary, Collectors.mapping(ModelSamplingTaskBom::getModelId, Collectors.toSet())));

            //查询款式数据
            List<String> modelIdList = modelSamplingTaskBoms.stream().map(ModelSamplingTaskBom::getModelId).distinct().toList();
            List<ModelViewDto> modelViewDtos = modelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isNotEmpty(modelViewDtos)){
                modelViewDtoMap.putAll(modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity())));
            }
        }


        //遍历处理列表数据(这个地方可能得需要遍历查询数据库，有点麻烦，没得办法，那个字段中文名，加索引后期再说)
        for (MaterialGetVo materialGetVo : getVoList) {


            //款式过滤
            Set<String> modelIdSet = combinationSummaryAndModelIdMap.get(materialGetVo.getCombinationSummary());

            List<ModelViewDto> modelViewDtoArrayList = new ArrayList<>();
            if (CollUtil.isNotEmpty(modelIdSet)){
                modelIdSet.forEach(modelId -> {
                    ModelViewDto modelViewDto = modelViewDtoMap.get(modelId);
                    if (modelViewDto != null){
                        modelViewDtoArrayList.add(modelViewDto);
                    }
                });
            }


            if (CollUtil.isNotEmpty(modelViewDtoArrayList)){
                materialGetVo.setModelCodeJoin(modelViewDtoArrayList.stream().map(ModelViewDto::getModelCode).distinct().collect(Collectors.joining(",")));
                materialGetVo.setBrandName(modelViewDtoArrayList.stream().map(ModelViewDto::getBrandName).distinct().collect(Collectors.joining(",")));
                materialGetVo.setKnitWovenName(modelViewDtoArrayList.stream().map(ModelViewDto::getKnitWovenDictionaryDetailName).distinct().collect(Collectors.joining(",")));
                materialGetVo.setQuarterDictionaryDetailName(modelViewDtoArrayList.stream().map(ModelViewDto::getQuarterDictionaryDetailName).distinct().collect(Collectors.joining(",")));
                //阶段
                materialGetVo.setStageDetailCodeName(modelViewDtoArrayList.stream().map(ModelViewDto::getStageDictionaryDetailName).distinct().collect(Collectors.joining(",")));
                //业务板块
                materialGetVo.setBusinessPieceName(modelViewDtoArrayList.stream().map(ModelViewDto::getBusinessPieceName).distinct().collect(Collectors.joining(",")));
            }
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 封装查询条件
     *
     * @param queryMaterialDto 查询dto
     * @return boolean
     */
    private boolean initQuery(MaterialQueryDto queryMaterialDto) {
        if (StrUtil.isNotBlank(queryMaterialDto.getLikeModelCode())
                || StrUtil.isNotBlank(queryMaterialDto.getBrandId())
                || StrUtil.isNotBlank(queryMaterialDto.getKnitWovenCode())
                || StrUtil.isNotBlank(queryMaterialDto.getQuarterDictionaryDetailCode())
                || StrUtil.isNotBlank(queryMaterialDto.getStageDetailCode())
                || StrUtil.isNotBlank(queryMaterialDto.getBusinessPieceId())) {
            // 查询对应的款式信息
            List<ModelViewDto> modelViewDtoList = modelClient.queryList(ModelQueryDto
                    .builder()
                    .likeModelCode(queryMaterialDto.getLikeModelCode())
                    .brandId(queryMaterialDto.getBrandId())
                    .knitWovenDictionaryDetailCode(queryMaterialDto.getKnitWovenCode())
                    .quarterDictionaryDetailCode(queryMaterialDto.getQuarterDictionaryDetailCode())
                    .businessPieceId(queryMaterialDto.getBusinessPieceId())
                    .stageDictionaryDetailCode(queryMaterialDto.getStageDetailCode())
                    .build());
            if (CollUtil.isEmpty(modelViewDtoList)) {
                return true;
            }

            List<String> modelIdList = modelViewDtoList.stream().map(ModelViewDto::getId).distinct().toList();

            // 查询开发订单打样物料数据
            List<ModelSamplingTaskBom> modelSamplingTaskBomList = modelSamplingTaskBomBiz
                    .queryList(ModelSamplingTaskBomQueryDto.builder()
                            .likeMaterialName(queryMaterialDto.getMaterialName())
                            .likeMaterialCode(queryMaterialDto.getLikeMaterialCode())
                            .likeCustomerName(queryMaterialDto.getCustomerName())
                            .bigCategoryName(queryMaterialDto.getBigCategoryName())
                            .modelIdList(modelIdList)
                            .build());
            if (CollUtil.isEmpty(modelSamplingTaskBomList)) {
                return true;
            }
            //物料
//            List<String> materialIdList = modelSamplingTaskBomList
//                    .stream().map(ModelSamplingTaskBom::getMaterialId).distinct().toList();
//            queryMaterialDto.setDataMaterialIdList(materialIdList);

            //物料组装唯一数据
            List<String> combinationSummaryList = modelSamplingTaskBomList.stream().map(ModelSamplingTaskBom::getCombinationSummary).distinct().toList();
            queryMaterialDto.setCombinationSummaryList(combinationSummaryList);
            queryMaterialDto.setLikeModelCode(null);
            queryMaterialDto.setBrandId(null);
            queryMaterialDto.setKnitWovenCode(null);
            queryMaterialDto.setQuarterDictionaryDetailCode(null);
            queryMaterialDto.setBusinessPieceId(null);
            queryMaterialDto.setStageDetailCode(null);
        }
        return false;
    }

    /**
     * 分页处理数据
     *
     * @param getVoList
     */
    private void iniPageResult(List<MaterialGetVo> getVoList) {
        List<String> idList = getVoList.stream().map(MaterialGetVo::getId).toList();

        Map<String, List<MaterialPickingDetail>> materialIdMap = new HashMap<>();
        List<MaterialPickingDetail> pickingDetails = materialPickingDetailBiz.queryList(MaterialPickingDetailQueryDto.builder()
                .pdmMaterialIdList(idList)
                .build());
        if (CollUtil.isNotEmpty(pickingDetails)) {
            materialIdMap = pickingDetails.stream().collect(Collectors.groupingBy(MaterialPickingDetail::getPdmMaterialId));
        }


        //遍历处理列表数据
        Map<String, List<MaterialPickingDetail>> finalMaterialIdMap = materialIdMap;
        getVoList.forEach(f -> {

            if (f.getSourceType() != null) {
                f.setSourceTypeName(MaterialSourceType.getNameByCode(f.getSourceType()));
            }
            List<MaterialPickingDetail> pickingDetailList = finalMaterialIdMap.get(f.getId());
            //领料出库信息
            int outboundSum = 0;
            if (CollUtil.isNotEmpty(pickingDetailList)) {
                Optional<MaterialPickingDetail> pickingDetail = pickingDetailList.stream().sorted(Comparator
                        .comparing(MaterialPickingDetail::getCreateTime).reversed()).findFirst();
                if (pickingDetail.isPresent()) {
                    MaterialPickingDetail detail = pickingDetail.get();
                    List<ObjectNode> arrayList = new ArrayList<>();
                    ObjectNode node = JsonUtils.createJson();
                    node.put("name", "领料人");
                    node.put("value", detail.getPickerName());
                    arrayList.add(node);
                    node = JsonUtils.createJson();
                    node.put("name", "出库数量");
                    node.put("value", detail.getOutboundNumber());
                    arrayList.add(node);
                    node = JsonUtils.createJson();
                    node.put("name", "出库时间");
                    node.put("value", CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, detail.getCreateTime()));
                    arrayList.add(node);

                    f.setPickingInfo(arrayList);
                }
                //已出库总数量
                outboundSum = pickingDetailList.stream().mapToInt(MaterialPickingDetail::getOutboundNumber).sum();
            }


            //物料信息
            List<ObjectNode> materialInfo = new ArrayList<>();
            ObjectNode materialNode = JsonUtils.createJson();
            materialNode.put("name", "物料编码");
            materialNode.put("value", f.getMaterialCode());
            materialInfo.add(materialNode);
            materialNode = JsonUtils.createJson();
            materialNode.put("name", "物料名称");
            materialNode.put("value", f.getMaterialName());
            materialInfo.add(materialNode);
            materialNode = JsonUtils.createJson();
            materialNode.put("name", "供应商");
            materialNode.put("value", f.getCustomerName());
            materialInfo.add(materialNode);
            materialNode = JsonUtils.createJson();
            materialNode.put("name", "颜色");
            materialNode.put("value", f.getColor());
            materialInfo.add(materialNode);
            materialNode = JsonUtils.createJson();
            materialNode.put("name", "规格");
            materialNode.put("value", f.getSpecs());
            materialInfo.add(materialNode);
            f.setMaterialInfo(materialInfo);

            //入库信息
            List<ObjectNode> warehousingInfo = new ArrayList<>();
            ObjectNode warehousingNode = JsonUtils.createJson();
            warehousingNode.put("name", "入库时间");
            warehousingNode.put("value", CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, f.getCreateTime()));
            warehousingInfo.add(warehousingNode);
            warehousingNode = JsonUtils.createJson();
            warehousingNode.put("name", "操作人");
            warehousingNode.put("value", f.getUpdateName());
            warehousingInfo.add(warehousingNode);
            warehousingNode = JsonUtils.createJson();
            warehousingNode.put("name", "入库数量");
            warehousingNode.put("value", f.getInventoryNumber());
            warehousingInfo.add(warehousingNode);
            f.setWarehousingInfo(warehousingInfo);

            //当前库存、可用库存拼接
            f.setInventoryAndUnit(f.getInventoryNumber() + "/" + f.getUnitName());
            f.setUsableStock(f.getInventoryNumber() - outboundSum);
            f.setUsableStockAndUnit(f.getUsableStock() + "/" + f.getUnitName());
        });
    }
}
