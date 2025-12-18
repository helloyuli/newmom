package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.alibaba.fastjson.JSONArray;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.product.InstructCropWorkshopType;
import com.cnatii.mom.common.enums.product.ProductInstructCropStatus;
import com.cnatii.mom.common.product.dto.add.MarkerPropArticleNoMergeAddDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropArticleNoMergeQueryDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.other.CommonSelectDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.service.InstructCropService;
import com.cnatii.mom.product.service.MarkerPropArticleNoMergeService;
import com.cnatii.mom.product.service.ModelBomService;
import com.cnatii.mom.product.vo.input.MarkerPropArticleNoMergePostVo;
import com.cnatii.mom.product.vo.input.MarkerPropArticleNoMergePutVo;
import com.cnatii.mom.product.vo.query.MarkerPropArticleNoMergeQueryVo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 唛架配比货号合并裁剪主表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-11-11
 */
@Service
public class MarkerPropArticleNoMergeServiceImpl implements MarkerPropArticleNoMergeService {

    @Resource
    private InstructCropBiz instructCropBiz;

    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    @Resource
    private ModelBomService modelBomService;
    @Resource
    private MarkerPropBiz markerPropBiz;

    @Resource
    private MarkerPropArticleNoMergeBiz biz;

    @Resource
    private ModelBiz modelBiz;

    /**
     * 查询多色合裁货号
     * @param queryVo
     * @return
     */
    @Override
    public List<CommonSelectDto> queryMergeArticleNo(MarkerPropArticleNoMergeQueryVo queryVo) {

        //校验裁剪指令单
        if (StrUtil.isBlank(queryVo.getProductInstructCropId())){
            throw new ServiceException("裁剪指令单ID不能为空:productInstructCropId");
        }
        InstructCrop instructCrop = instructCropBiz.queryById(queryVo.getProductInstructCropId());
        if (instructCrop == null){
            throw new ServiceException("裁剪指令单不存在");
        }

        //查询货号数据
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(instructCrop.getModelId()).build());
        List<CommonSelectDto> commonSelectDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelColourGroups)) {
            Map<String, List<ModelColourGroup>> articleNoGroup = modelColourGroups.stream().sorted(Comparator.comparing(ModelColourGroup::getOldArticleNo)).collect(Collectors.groupingBy(ModelColourGroup::getOldArticleNo, LinkedHashMap::new, Collectors.toList()));
            for (Map.Entry<String, List<ModelColourGroup>> articleNoEntry : articleNoGroup.entrySet()) {
                ModelColourGroup modelColourGroup = articleNoEntry.getValue().get(0);
                CommonSelectDto tmpDto = new CommonSelectDto();
                tmpDto.setCode(modelColourGroup.getOldArticleNo());
                tmpDto.setName(modelColourGroup.getColourDetails());
                commonSelectDtoList.add(tmpDto);
            }
        }

        return commonSelectDtoList;
    }

    /**
     * 保存货号合裁
     * @param postVo
     * @return
     */
    @Override
    public Boolean createMerge(MarkerPropArticleNoMergePostVo postVo) {

        //校验
        if (StrUtil.isBlank(postVo.getProductInstructCropId())){
             throw new ServiceException("裁剪指令单ID不能为空:productInstructCropId");
        }
        if (CollUtil.isEmpty(postVo.getArticleNoList())){
            throw new ServiceException("货号选中不能为空:articleNoList");
        }
        //查询裁剪指令单
        InstructCrop instructCrop = instructCropBiz.queryById(postVo.getProductInstructCropId());

        List<String> articleNoList = postVo.getArticleNoList().stream().map(CommonSelectDto::getCode).toList();
        List<ModelBomViewDto> bomViewDtoList = modelBomService.queryList(ModelBomQueryDto.builder().partCodeFlag(true)
                .modelId(instructCrop.getModelId()).articleNoList(articleNoList).build());
        if (CollUtil.isEmpty(bomViewDtoList)){
            throw new ServiceException("没有查询到货号对应的BOM数据");
        }

        //查询已合裁数据
        String articleNoJoin = String.join("/", articleNoList);
        MarkerPropArticleNoMerge markerPropArticleNoMerge = biz.queryByModel(MarkerPropArticleNoMergeQueryDto.builder().productInstructCropId(postVo.getProductInstructCropId()).articleNo(articleNoJoin).build());
        if (markerPropArticleNoMerge != null){
            throw new ServiceException("该裁剪指令单已存在该货号合裁数据");
        }

        List<MarkerPropArticleNoMerge> propArticleNoMerges = biz.queryList(MarkerPropArticleNoMergeQueryDto.builder().productInstructCropId(postVo.getProductInstructCropId()).articleNoList(articleNoList).build());
        if (CollUtil.isNotEmpty(propArticleNoMerges)){
            Map<Integer, List<MarkerPropArticleNoMerge>> workshopTypeGroup = propArticleNoMerges.stream().map(f -> f.setWorkshopType(f.getWorkshopType() == null ? 0 : f.getWorkshopType())).collect(Collectors.groupingBy(MarkerPropArticleNoMerge::getWorkshopType));
            if (workshopTypeGroup.size() > 1){
                throw new ServiceException("货号合裁需要确保对应货号的车间相同");
            }
        }


        //查询历史已经新增过的唛架
        List<String> fileterHistory = new ArrayList<>();
        List<MarkerProp> markerProps = markerPropBiz.queryList(MarkerPropQueryDto.builder().productInstructCropId(postVo.getProductInstructCropId()).build());
        if (CollUtil.isNotEmpty(markerProps)){
            markerProps.forEach(f -> {
                List<String> list = Arrays.stream(f.getArticleNo().split("/")).toList();
                List<String> partCodeList = Arrays.stream(f.getSelectPartCode().split(",")).toList();
                list.forEach(articleNo -> {
                    partCodeList.forEach(partCode -> {
                        fileterHistory.add(articleNo + f.getPartCode());
                    });
                });
            });
        }
        bomViewDtoList = bomViewDtoList.stream().filter(f -> !fileterHistory.contains(f.getColourArticleNo() + f.getPartCode())).toList();
        if (CollUtil.isEmpty(bomViewDtoList)){
            throw new ServiceException("没有查询到货号对应的合裁BOM数据");
        }
        //校验 -> 是否存在相同的材料编码、材料名称、幅宽的同布种面料
        Map<String, List<ModelBomViewDto>> groupCheck = bomViewDtoList.stream().collect(Collectors.groupingBy(m ->
                m.getMaterialCode() + "," + m.getMaterialName() + "," + m.getWidth()));
        boolean anyMatch = groupCheck.entrySet().stream().allMatch(entry -> entry.getValue().size() == 1);
        if (anyMatch){
            throw new ServiceException("勾选货号不存在相同的材料编码、材料名称、幅宽的同布种面料");
        }

        //查询色组
        ModelColourGroupQueryDto colourGroupQueryDto = ModelColourGroupQueryDto.builder().oldArticleNoList(articleNoList).eqModelId(instructCrop.getModelId()).build();
        colourGroupQueryDto.setSortColumn("+colourArticleNo");
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(colourGroupQueryDto);
        MarkerPropArticleNoMergeAddDto mergeAddDto = MarkerPropArticleNoMergeAddDto.builder().build();
        mergeAddDto.setArticleNo(modelColourGroups.stream().map(ModelColourGroup::getOldArticleNo).collect(Collectors.joining("/")));
        mergeAddDto.setColor(modelColourGroups.stream().map(ModelColourGroup::getColourDetails).collect(Collectors.joining("/")));
        mergeAddDto.setColorGroupId(modelColourGroups.stream().map(ModelColourGroup::getId).collect(Collectors.joining("/")));
        mergeAddDto.setProductInstructCropId(instructCrop.getId());
        mergeAddDto.setStyleId(instructCrop.getModelId());


        Model model = modelBiz.queryById(instructCrop.getModelId());
        int workshopType = InstructCropWorkshopType.OUTDOORS.getCode();
        if (model.getBrandName().equals("赞助") || (model.getBrandName().equals("安踏") && model.getBusinessPieceName().equals("冠军业务"))){
            //户外车间
            workshopType = InstructCropWorkshopType.OUTDOORS.getCode();
        }else {
            //大货车间
            workshopType = InstructCropWorkshopType.FEDEX.getCode();
        }
        mergeAddDto.setWorkshopType(workshopType);

        return biz.add(mergeAddDto);
    }

    /**
     * 查询唛架货号车间
     * @param queryVo
     * @return
     */
    @Override
    public JSONArray queryArticleNoWorkshopType(MarkerPropArticleNoMergeQueryVo queryVo) {

        //主键校验
        if (StrUtil.isBlank(queryVo.getProductInstructCropId())) {
            throw new ServiceException("裁剪指令单主键不能为空:productInstructCropId");
        }
        //查询主数据
        InstructCrop instructCrop = instructCropBiz.queryById(queryVo.getProductInstructCropId());
        if (instructCrop == null) {
            throw new ServiceException("裁剪指令单查询不到数据");
        }

        List<MarkerPropArticleNoMerge> propArticleNoMerges = biz.queryList(MarkerPropArticleNoMergeQueryDto.builder().articleNo(queryVo.getArticleNo()).productInstructCropId(queryVo.getProductInstructCropId()).build());
        if (CollUtil.isEmpty(propArticleNoMerges)) {
            return null;
//            throw new ServiceException("没有查询到该裁剪指令单的货号合裁数据");
        }

        //车间下拉
        JSONArray options = new JSONArray();
        for (InstructCropWorkshopType cropWorkshopType : InstructCropWorkshopType.values()) {
            JSONObject jsonObject = new JSONObject();
            jsonObject.set("code", cropWorkshopType.getCode());
            jsonObject.set("name", cropWorkshopType.getName());
            options.add(jsonObject);
        }

        JSONArray returnArray = new JSONArray();
        for (MarkerPropArticleNoMerge propArticleNoMerge : propArticleNoMerges) {

            JSONObject jsonObject = new JSONObject();

            jsonObject.set("valueType", "select");
//            jsonObject.set("col", 6);
            //车间数据
            jsonObject.set("initialValue", propArticleNoMerge.getWorkshopType());
            //车间字段
            jsonObject.set("dataIndex", "workshopType");
            //车间name
            jsonObject.set("title", "计划车间");
            //下拉数据
            JSONObject fieldProps = new JSONObject();
            fieldProps.set("options", options);
            jsonObject.set("fieldProps", fieldProps);

            returnArray.add(jsonObject);
        }

        return returnArray;
    }


    /**
     * 保存裁剪车间
     * @param putVo
     * @return
     */
    @Override
    public boolean saveWorkshopType(MarkerPropArticleNoMergePutVo putVo) {

        if (StrUtil.isBlank(putVo.getArticleNo()) || StrUtil.isBlank(putVo.getProductInstructCropId()) || putVo.getWorkshopType() == null){
            throw new ServiceException("裁剪指令单主键、裁剪指令单货号、裁剪车间类型不能为空");
        }

        MarkerPropArticleNoMerge propArticleNoMerge = biz.queryByModel(MarkerPropArticleNoMergeQueryDto.builder().articleNo(putVo.getArticleNo()).productInstructCropId(putVo.getProductInstructCropId()).build());
        if (propArticleNoMerge == null){
            throw new ServiceException("没有查询到该裁剪指令单的货号数据");
        }

        //查询该货号下唛架是否都是待下发

        List<MarkerProp> markerProps = markerPropBiz.queryList(MarkerPropQueryDto.builder().articleNo(putVo.getArticleNo()).productInstructCropId(putVo.getProductInstructCropId()).build());

        boolean anyMatch = markerProps.stream().anyMatch(m -> m.getCropDetailStatus().equals(ProductInstructCropStatus.PART_PUSH.getValue()) || m.getCropDetailStatus().equals(ProductInstructCropStatus.COMPLETE_PUSH.getValue()));
        if (anyMatch){
            throw new ServiceException("该货号下存在已下发的床次,不可更改车间");
        }

        //更新车间
        propArticleNoMerge.setWorkshopType(putVo.getWorkshopType());


        return biz.updateById(propArticleNoMerge);
    }

}
