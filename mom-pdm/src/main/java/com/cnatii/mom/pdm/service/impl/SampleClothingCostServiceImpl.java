package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingCostAddDto;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingOtherCostAddDto;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingProduceCostAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPrintEmbroideryModifyDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingCostModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPrintEmbroideryQueryDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingOtherCostQueryDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingProduceCostQueryDto;
import com.cnatii.mom.common.product.client.ProductModelBomClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.client.ProductModelSizeClient;
import com.cnatii.mom.common.product.dto.modify.ModelBomModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.ModelPrintEmbroideryBiz;
import com.cnatii.mom.pdm.biz.SampleClothingCostBiz;
import com.cnatii.mom.pdm.biz.SampleClothingOtherCostBiz;
import com.cnatii.mom.pdm.biz.SampleClothingProduceCostBiz;
import com.cnatii.mom.pdm.entity.ModelPrintEmbroidery;
import com.cnatii.mom.pdm.entity.SampleClothingCost;
import com.cnatii.mom.pdm.entity.SampleClothingOtherCost;
import com.cnatii.mom.pdm.entity.SampleClothingProduceCost;
import com.cnatii.mom.pdm.mapper.*;
import com.cnatii.mom.pdm.service.SampleClothingCostService;
import com.cnatii.mom.pdm.vo.input.SampleClothingCostPostVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingCostPutVo;
import com.cnatii.mom.pdm.vo.output.ModelPrintEmbroideryGetVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingCostGetVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingOtherCostGetVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingProduceCostGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.json.JSONArray;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 样衣核算成本 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-10-16
 */
@Service
@RequiredArgsConstructor
public class SampleClothingCostServiceImpl implements SampleClothingCostService {

    private final SampleClothingCostBiz biz;
    private final SampleClothingProduceCostBiz produceCostBiz;
    private final SampleClothingOtherCostBiz otherCostBiz;
    private final ModelPrintEmbroideryBiz modelPrintEmbroideryBiz;

    @Resource
    ProductModelBomClient productModelBomClient;
    @Resource
    ProductModelClient productModelClient;

    @Resource
    ProductModelColourGroupClient modelColourGroupClient;

    @Resource
    ProductModelSizeClient productModelSizeClient;


    /**
     * 新增样衣核算成本
     *
     * @param postCostVo 新增样衣核算成本参数
     * @return 新增样衣核算成本结果
     */
    @Override
    public Boolean add(SampleClothingCostPostVo postCostVo) {




        SampleClothingCostAddDto addCostDto = SampleClothingCostMapper.INSTANCE.postVo2Dto(postCostVo);
        addCostDto.setId(IdUtil.getSnowflakeNextIdStr());


        ModelColourGroupViewDto colourGroupViewDto = modelColourGroupClient.queryModel(ModelColourGroupQueryDto.builder().modelId(postCostVo.getModelId()).colourArticleNo(postCostVo.getArticleNo()).build());
        if (ObjectUtil.isNotEmpty(colourGroupViewDto)){
            addCostDto.setColourDetails(colourGroupViewDto.getColourDetails());
        }

        ModelViewDto modelViewDto = productModelClient.queryById(postCostVo.getModelId());
        if (ObjectUtil.isNotEmpty(modelViewDto)){
            addCostDto.setModelCode(modelViewDto.getModelCode());
            addCostDto.setBrandId(modelViewDto.getBrandId());
            addCostDto.setBrandName(modelViewDto.getBrandName());
            addCostDto.setStyleClassifyId(modelViewDto.getStyleClassifyId());
            addCostDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
            addCostDto.setQuarterName(modelViewDto.getQuarterDictionaryDetailName());
            addCostDto.setQuarterCode(modelViewDto.getQuarterDictionaryDetailCode());
            addCostDto.setStageCode(modelViewDto.getStageDictionaryDetailCode());
            addCostDto.setStageName(modelViewDto.getStageDictionaryDetailName());
        }

        //面辅料成本
        BigDecimal materialCost = BigDecimal.ZERO;
        if (CollUtil.isNotEmpty(postCostVo.getBomList())){
            productModelBomClient.updateBatch(postCostVo.getBomList());
            materialCost = postCostVo.getBomList().stream().map(ModelBomModifyDto::getCost).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        }
        //印绣花成本
        BigDecimal printEmbroideryCost = BigDecimal.ZERO;
        if (CollUtil.isNotEmpty(postCostVo.getModelPrintEmbroideryList())){
            List<ModelPrintEmbroideryModifyDto> modifyDtoList = ModelPrintEmbroideryMapper.INSTANCE.putVoList2Dto(postCostVo.getModelPrintEmbroideryList());
            modifyDtoList.forEach(modelPrintEmbroideryBiz::update);
            printEmbroideryCost = modifyDtoList.stream().map(ModelPrintEmbroideryModifyDto::getCost).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        }
        //生产成本
        BigDecimal produceCost = BigDecimal.ZERO;
        if (CollUtil.isNotEmpty(postCostVo.getSampleClothingProduceCostList())){
            List<SampleClothingProduceCostAddDto> produceCostDtoList = SampleClothingProduceCostMapper.INSTANCE.postListVo2Dto(postCostVo.getSampleClothingProduceCostList());
            produceCostDtoList.forEach(f -> {
                f.setSampleClothingCostId(addCostDto.getId());
                f.setModelId(addCostDto.getModelId());
            });
            produceCostBiz.batchAdd(produceCostDtoList);

            produceCost = produceCostDtoList.stream().map(SampleClothingProduceCostAddDto::getWages).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        }
        //其他成本
        BigDecimal otherCost = BigDecimal.ZERO;
        if (CollUtil.isNotEmpty(postCostVo.getSampleClothingOtherCostList())){
            List<SampleClothingOtherCostAddDto> otherCostDtoList = SampleClothingOtherCostMapper.INSTANCE.postListVo2Dto(postCostVo.getSampleClothingOtherCostList());
            otherCostDtoList.forEach(f -> {
                f.setSampleClothingCostId(addCostDto.getId());
                f.setModelId(addCostDto.getModelId());
            });
            otherCostBiz.batchAdd(otherCostDtoList);
            otherCost = otherCostDtoList.stream().map(SampleClothingOtherCostAddDto::getProjectCost).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        }
        addCostDto.setMaterialCost(materialCost);
        addCostDto.setPrintEmbroideryCost(printEmbroideryCost);
        addCostDto.setProduceCost(produceCost);
        addCostDto.setOtherCost(otherCost);


        //总成本
        addCostDto.setTotalCost(addCostDto.getMaterialCost().add(addCostDto.getPrintEmbroideryCost()).add(addCostDto.getProduceCost()).add(addCostDto.getOtherCost()));


        return biz.add(addCostDto);
    }

    /**
     * 删除样衣核算成本
     *
     * @param putCostVo 样衣核算成本ID
     * @return 删除样衣核算成本结果
     */
    @Override
    public Boolean update(SampleClothingCostPutVo putCostVo) {


        SampleClothingCostModifyDto costModifyDto = SampleClothingCostMapper.INSTANCE.putVo2Dto(putCostVo);
        BigDecimal materialCost = BigDecimal.ZERO;
        BigDecimal printEmbroideryCost = BigDecimal.ZERO;
        BigDecimal produceCost = BigDecimal.ZERO;
        BigDecimal otherCost = BigDecimal.ZERO;


        //先删除再插入
        List<SampleClothingProduceCost> sampleClothingProduceCosts = produceCostBiz.queryList(SampleClothingProduceCostQueryDto.builder().sampleClothingCostId(putCostVo.getId()).build());
        if (CollUtil.isNotEmpty(sampleClothingProduceCosts)){
            produceCostBiz.removeBatchByIds(sampleClothingProduceCosts);
        }
        List<SampleClothingOtherCost> sampleClothingOtherCosts = otherCostBiz.queryList(SampleClothingOtherCostQueryDto.builder().sampleClothingCostId(putCostVo.getId()).build());
        if (CollUtil.isNotEmpty(sampleClothingOtherCosts)){
            otherCostBiz.removeBatchByIds(sampleClothingOtherCosts);
        }
        //面辅料成本
        if (CollUtil.isNotEmpty(putCostVo.getBomList())){
            productModelBomClient.updateBatch(putCostVo.getBomList());
             materialCost = putCostVo.getBomList().stream().map(ModelBomModifyDto::getCost).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        }
        //印绣花成本
        if (CollUtil.isNotEmpty(putCostVo.getModelPrintEmbroideryList())){
            List<ModelPrintEmbroideryModifyDto> modifyDtoList = ModelPrintEmbroideryMapper.INSTANCE.putVoList2Dto(putCostVo.getModelPrintEmbroideryList());
            modifyDtoList.forEach(modelPrintEmbroideryBiz::update);
            printEmbroideryCost = modifyDtoList.stream().map(ModelPrintEmbroideryModifyDto::getCost).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        }

        //生产成本
        if (CollUtil.isNotEmpty(putCostVo.getSampleClothingProduceCostList())){
            List<SampleClothingProduceCostAddDto> produceCostDtoList = SampleClothingProduceCostMapper.INSTANCE.postListVo2Dto(putCostVo.getSampleClothingProduceCostList());
            produceCostDtoList.forEach(f -> {
                f.setSampleClothingCostId(putCostVo.getId());
                f.setModelId(putCostVo.getModelId());
            });
            produceCostBiz.batchAdd(produceCostDtoList);

            produceCost = produceCostDtoList.stream().map(SampleClothingProduceCostAddDto::getWages).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        }
        //其他成本
        if (CollUtil.isNotEmpty(putCostVo.getSampleClothingOtherCostList())){
            List<SampleClothingOtherCostAddDto> otherCostDtoList = SampleClothingOtherCostMapper.INSTANCE.postListVo2Dto(putCostVo.getSampleClothingOtherCostList());
            otherCostDtoList.forEach(f -> {
                f.setSampleClothingCostId(putCostVo.getId());
                f.setModelId(putCostVo.getModelId());
            });
            otherCostBiz.batchAdd(otherCostDtoList);
            otherCost = otherCostDtoList.stream().map(SampleClothingOtherCostAddDto::getProjectCost).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        }


        costModifyDto.setMaterialCost(materialCost);
        costModifyDto.setPrintEmbroideryCost(printEmbroideryCost);
        costModifyDto.setProduceCost(produceCost);
        costModifyDto.setOtherCost(otherCost);

        //总成本
        costModifyDto.setTotalCost(costModifyDto.getMaterialCost().add(costModifyDto.getPrintEmbroideryCost()).add(costModifyDto.getProduceCost()).add(costModifyDto.getOtherCost()));



        return biz.update(costModifyDto);
    }

    @Override
    public SampleClothingCostGetVo queryById(String id) {

        SampleClothingCost sampleClothingCost = biz.queryById(id);
        SampleClothingCostGetVo sampleClothingCostGetVo = SampleClothingCostMapper.INSTANCE.entity2Vo(sampleClothingCost);


        List<ModelBomViewDto> modelBomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder().modelId(sampleClothingCost.getModelId()).articleNo(sampleClothingCost.getArticleNo()).build());
        if (CollUtil.isNotEmpty(modelBomViewDtoList)){
            sampleClothingCostGetVo.setBomList(modelBomViewDtoList);
        }else {
            sampleClothingCostGetVo.setBomList(Collections.emptyList());
        }


        //印绣花列表
        List<ModelPrintEmbroidery> modelPrintEmbroideries = modelPrintEmbroideryBiz.queryList(ModelPrintEmbroideryQueryDto.builder().modelId(sampleClothingCost.getModelId()).build());
        if (CollUtil.isNotEmpty(modelPrintEmbroideries)){
            List<ModelPrintEmbroideryGetVo> embroideryGetVos = ModelPrintEmbroideryMapper.INSTANCE.entityList2VoList(modelPrintEmbroideries);
            sampleClothingCostGetVo.setModelPrintEmbroideryList(embroideryGetVos);
        }else {
            sampleClothingCostGetVo.setModelPrintEmbroideryList(Collections.emptyList());
        }

        //生产成本列表
        List<SampleClothingProduceCost> sampleClothingProduceCosts = produceCostBiz.queryList(SampleClothingProduceCostQueryDto.builder().sampleClothingCostId(sampleClothingCost.getId()).build());
        if (CollUtil.isNotEmpty(sampleClothingProduceCosts)){
            List<SampleClothingProduceCostGetVo> produceCostGetVos = SampleClothingProduceCostMapper.INSTANCE.entityList2VoList(sampleClothingProduceCosts);
            sampleClothingCostGetVo.setSampleClothingProduceCostList(produceCostGetVos);
        }else {
            sampleClothingCostGetVo.setSampleClothingProduceCostList(Collections.emptyList());
        }


        //其他成本
        List<SampleClothingOtherCost> sampleClothingOtherCosts = otherCostBiz.queryList(SampleClothingOtherCostQueryDto.builder().sampleClothingCostId(sampleClothingCost.getId()).build());
        if (CollUtil.isNotEmpty(sampleClothingOtherCosts)){
            List<SampleClothingOtherCostGetVo> otherCostGetVos = SampleClothingOtherCostMapper.INSTANCE.entityList2VoList(sampleClothingOtherCosts);
            sampleClothingCostGetVo.setSampleClothingOtherCostList(otherCostGetVos);
        }else {
            sampleClothingCostGetVo.setSampleClothingOtherCostList(Collections.emptyList());
        }

        //返回
        return sampleClothingCostGetVo;
    }

    /**
     * 查询款式分页
     * @return
     */
    @Override
    public RestResult<List<JSONObject>> queryModelPage(ModelQueryDto modelQueryDto) {

        //分页查询款式
        PageInfo<ModelViewDto> viewDtoPageInfo = productModelClient.page(modelQueryDto);
        if (viewDtoPageInfo == null){
            return RestResult.success(null);
        }

        List<ModelViewDto> mdoelList = viewDtoPageInfo.getList();
        List<String> modelIdList = mdoelList.stream().map(ModelViewDto::getId).toList();

        //查询色组、尺码
        Map<String, List<ModelColourGroupViewDto>> articleNotListMap = new HashMap<>();
        Map<String, List<ModelSizeViewDto>> sizeListMap = new HashMap<>();
        List<ModelColourGroupViewDto> groupViewDtos = modelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        List<ModelSizeViewDto> modelSizeViewDtoList = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(groupViewDtos)){
            Map<String, List<ModelColourGroupViewDto>> listMap = groupViewDtos.stream().collect(Collectors.groupingBy(ModelColourGroupViewDto::getModelId));
            articleNotListMap.putAll(listMap);
        }
        if (CollUtil.isNotEmpty(modelSizeViewDtoList)){
            Map<String, List<ModelSizeViewDto>> listMap = modelSizeViewDtoList.stream().collect(Collectors.groupingBy(ModelSizeViewDto::getModelId));
            sizeListMap.putAll(listMap);
        }

        List<JSONObject> arrayList = new ArrayList<>();
        mdoelList.forEach(f -> {

            JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(f));
            List<ModelColourGroupViewDto> colourGroupViewDtos = articleNotListMap.get(f.getId());
            if (CollUtil.isNotEmpty(colourGroupViewDtos)){
                List<JSONObject> objectList = colourGroupViewDtos.stream().map(m -> {

                    JSONObject colourGroup = new JSONObject();
                    colourGroup.put("code", m.getColourArticleNo());
                    colourGroup.put("name", m.getColourDetails());
                    return colourGroup;
                }).toList();
                JSONObject object = new JSONObject();
                object.put("options",objectList);
                jsonObject.put("articleNo_cellConfig", object);
            }

            List<ModelSizeViewDto> sizeViewDtos = sizeListMap.get(f.getId());
            if (CollUtil.isNotEmpty(sizeViewDtos)){
                List<JSONObject> objectList = sizeViewDtos.stream().map(m -> {

                    JSONObject size = new JSONObject();
                    size.put("code", m.getDataSizeName());
                    size.put("name", m.getDataSizeName());
                    return size;
                }).toList();

                JSONObject object = new JSONObject();
                object.put("options",objectList);
                jsonObject.put("measure_cellConfig", object);

            }

            arrayList.add(jsonObject);
        });

        Page page = PageMapper.INSTANCE.mapping(viewDtoPageInfo);


        return RestResult.success(arrayList, page);
    }


    /**
     * 添加查询（新增查询ta切换数据）
     * @param param
     * @return
     */
    @Override
    public SampleClothingCostGetVo addQueryModelTab(String param) {

        JSONObject paramObj = JSON.parseObject(param);
        if (!paramObj.containsKey("modelId") || !paramObj.containsKey("articleNo")){
            throw new ServiceException("面辅料需要选择颜色");
        }
        String modelId = paramObj.getString("modelId");
        String articleNo = paramObj.getString("articleNo");


        SampleClothingCostGetVo costGetVo = SampleClothingCostGetVo.builder().build();
        List<ModelBomViewDto> modelBomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder().modelId(modelId).articleNo(articleNo).build());
        if (CollUtil.isNotEmpty(modelBomViewDtoList)){
            costGetVo.setBomList(modelBomViewDtoList);
        }


        //印绣花列表
        List<ModelPrintEmbroidery> modelPrintEmbroideries = modelPrintEmbroideryBiz.queryList(ModelPrintEmbroideryQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isNotEmpty(modelPrintEmbroideries)){
            List<ModelPrintEmbroideryGetVo> embroideryGetVos = ModelPrintEmbroideryMapper.INSTANCE.entityList2VoList(modelPrintEmbroideries);
            costGetVo.setModelPrintEmbroideryList(embroideryGetVos);
        }


        return costGetVo;
    }
}
