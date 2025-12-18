package com.cnatii.mom.crop.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.modify.InstructFormPrintModifyDto;
import com.cnatii.mom.common.crop.dto.query.*;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.cnatii.mom.common.enums.crop.*;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.enums.product.InstructCropWorkshopType;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.entity.*;
import com.cnatii.mom.crop.mapper.InstructFormPrintMapper;
import com.cnatii.mom.crop.service.InstructFormPrintService;
import com.cnatii.mom.crop.utils.InstructFormPrintCommandUtil;
import com.cnatii.mom.crop.vo.input.DeleteInfoVo;
import com.cnatii.mom.crop.vo.output.Column;
import com.cnatii.mom.crop.vo.output.InstructFormPrintNewGetVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁剪指令单打印记录 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-10-16
 */

@Slf4j
@Transactional(rollbackFor = Exception.class)
@Service
public class InstructFormPrintServiceImpl implements InstructFormPrintService {

    @Resource
    private InstructFormPrintBiz instructFormPrintBiz;
    @Resource
    private CropInstructFormBiz cropInstructFormBiz;
    @Resource
    private ProductCropPlanTimesClient productCropPlanTimesClient;
    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private ProductModelBomClient productModelBomClient;
    @Resource
    private InstructSpreaderDetailBiz instructSpreaderDetailBiz;
    @Resource
    private InstructFormAllocationBiz instructFormAllocationBiz;
    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;
    @Autowired
    private InstructFormMarkerPropBiz instructFormMarkerPropBiz;
    @Qualifier("com.cnatii.mom.common.product.client.ProductModelPartClient")
    @Autowired
    private ProductModelPartClient productModelPartClient;
    @Resource
    private SupermarketBiz supermarketBiz;
    @Resource
    private DispatchBiz dispatchBiz;
    @Resource
    private InstructFormPrintCommandUtil instructFormPrintCommandUtil;

    @Resource
    private MarkerPropArticleNoMergeClient markerPropArticleNoMergeClient;

    @Autowired
    private InstructFormBedBiz instructFormBedBiz;

    @Autowired
    private InstructFormBedNumBiz instructFormBedNumBiz;


    @Override
    public InstructFormPrintViewDto queryById(String id) {

        InstructFormPrint instructFormPrint = instructFormPrintBiz.queryById(id);

        return InstructFormPrintMapper.INSTANCE.entity2ViewDto(instructFormPrint);
    }

    @Override
    public List<InstructFormPrintViewDto> queryMinById(String id) {

        InstructFormPrint instructFormPrint = instructFormPrintBiz.queryByModel(InstructFormPrintQueryDto.builder().printType(CropPrintType.MIN.getValue()).id(id).build());
        if (ObjectUtil.isEmpty(instructFormPrint)) {
            return null;
        }

        //最新数据
        if (StrUtil.isNotBlank(instructFormPrint.getParentId()) || !"0".equals(instructFormPrint.getParentId())) {
            //根据小包上级id查询所有关联大包数据
            InstructFormPrint formPrint = instructFormPrintBiz.queryById(instructFormPrint.getParentId());
            InstructFormPrintViewDto minFormPrintViewDto = InstructFormPrintMapper.INSTANCE.entity2ViewDto(instructFormPrint);
//            minFormPrintViewDto.setBigId(formPrint.getId());
            minFormPrintViewDto.setPackageNumber(minFormPrintViewDto.getPgNumber());
            List<InstructFormPrintViewDto> instructFormPrintViewDtos = new ArrayList<>();
            instructFormPrintViewDtos.add(minFormPrintViewDto);

            return instructFormPrintViewDtos;
        } else {
            //兼容老的数据  ---> 后续可以删除
            InstructFormPrintQueryDto formPrintQueryDto = InstructFormPrintQueryDto.builder()
                    .eqArticleNo(instructFormPrint.getArticleNo())
                    .measures(instructFormPrint.getMeasures())
                    .nextId(instructFormPrint.getNextId())
                    .printType(CropPrintType.MAX.getValue())
                    .cropTimes(instructFormPrint.getCropTimes())
                    .bedNumber(instructFormPrint.getBedNumber())
                    .partCode(instructFormPrint.getPartCode()).build();

            List<InstructFormPrint> instructFormPrintList = instructFormPrintBiz.queryList(formPrintQueryDto);
            List<InstructFormPrint> instructFormPrintListLast = instructFormPrintList.stream().filter(distinctByKey(InstructFormPrint::getNextId)).distinct().collect(Collectors.toList());
            return InstructFormPrintMapper.INSTANCE.entityList2ViewDtoList(instructFormPrintListLast);
        }
    }

    @Override
    public List<InstructFormPrintViewDto> queryMaxById(String id) {

        InstructFormPrint instructFormPrint = instructFormPrintBiz.queryByModel(InstructFormPrintQueryDto.builder().printType(CropPrintType.MAX.getValue()).id(id).build());
        if (ObjectUtil.isEmpty(instructFormPrint)) {
            return null;
        }

        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(instructFormPrint.getModelId()).colourArticleNoList(List.of(instructFormPrint.getArticleNo())).build());
        //查询大包下面关联的小包  ---> 多写几个条件是为了防止历史数据异常
        InstructFormPrintQueryDto formPrintQueryDto = InstructFormPrintQueryDto.builder()
                .modelId(instructFormPrint.getModelId())
                .eqArticleNo(instructFormPrint.getArticleNo())
                .instructFormId(instructFormPrint.getInstructFormId())
                .bedNumber(instructFormPrint.getBedNumber())
                .parentId(instructFormPrint.getId()).build();

        if (articleNoIndexPartCode.getOrDefault(instructFormPrint.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(instructFormPrint.getPartCode())) {
            formPrintQueryDto.setPrintType(CropPrintType.MIN.getValue());
        } else {
            //非A 布种直接查询卷包数据
            formPrintQueryDto.setPrintType(CropPrintType.CLOTH_PRINT.getValue());
        }

        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(formPrintQueryDto);
        if (CollUtil.isEmpty(instructFormPrints)) {
            return null;
        }

        if (CollUtil.isNotEmpty(instructFormPrints) && instructFormPrints.get(0).getParentId().equals(instructFormPrint.getId())) {
            //查询最新的菲票数据
            return InstructFormPrintMapper.INSTANCE.entityList2ViewDtoList(instructFormPrints);
        } else {

            //兼容老的数据  ---> 后续可以删除
            InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto.builder()
                    .modelId(instructFormPrint.getModelId())
                    .eqArticleNo(instructFormPrint.getArticleNo())
                    .measures(instructFormPrint.getMeasures())
                    .nextId(instructFormPrint.getNextId())
                    .cropTimes(instructFormPrint.getCropTimes())
                    .bedNumber(instructFormPrint.getBedNumber())
                    .partCode(instructFormPrint.getPartCode())
                    .build();
            if (articleNoIndexPartCode.getOrDefault(instructFormPrint.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(instructFormPrint.getPartCode())) {
                printQueryDto.setPrintType(CropPrintType.MIN.getValue());
            } else {
                //非A 布种直接查询卷包数据
                printQueryDto.setPrintType(CropPrintType.CLOTH_PRINT.getValue());
            }

            List<InstructFormPrint> instructFormPrintList = instructFormPrintBiz.queryList(printQueryDto);
            return InstructFormPrintMapper.INSTANCE.entityList2ViewDtoList(instructFormPrintList);
        }
    }

    @Override
    public List<InstructFormPrintViewDto> queryList(InstructFormPrintQueryDto queryInstructFormPrintDto) {
        List<InstructFormPrint> instructFormPrintList = instructFormPrintBiz.queryList(queryInstructFormPrintDto);

        List<InstructFormPrintViewDto> instructFormPrintViewDtoList = InstructFormPrintMapper.INSTANCE.entityList2ViewDtoList(instructFormPrintList);


        if (CollectionUtil.isNotEmpty(instructFormPrintViewDtoList)) {
            List<String> stringList = instructFormPrintViewDtoList.stream().map(InstructFormPrintViewDto::getInstructFormId).distinct().collect(Collectors.toList());

            if (CollectionUtil.isNotEmpty(stringList)) {
                List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(stringList).build());

                if (CollectionUtil.isNotEmpty(cropInstructFormList)) {
                    instructFormPrintViewDtoList.forEach(instructFormPrintViewDto -> {
                        cropInstructFormList.forEach(cropInstructForm -> {
                            if (instructFormPrintViewDto.getInstructFormId().equals(cropInstructForm.getId())) {
                                instructFormPrintViewDto.setFlowingId(cropInstructForm.getFlowingId());
                            }
                        });
                    });
                }
            }
        }

        return instructFormPrintViewDtoList;
    }

    @Override
    public List<InstructFormPrintViewDto> queryListMinCodeNew(String id) {
        InstructFormPrint instructFormPrint = instructFormPrintBiz.queryById(id);
        if (ObjectUtil.isEmpty(instructFormPrint)) {
            return null;
        }
        //款式数据
        String modelId = instructFormPrint.getModelId();
        String partCode = instructFormPrint.getPartCode();
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);
        String styleClassifyName = modelViewDto.getStyleClassifyName();

        String materialCode = "";
        String materialName = "";

        //物料数据
        List<ModelBomViewDto> modelBomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder().modelId(modelId).eqPartCode(partCode).build());
        if (CollUtil.isNotEmpty(modelBomViewDtoList)) {
            ModelBomViewDto modelBomViewDto = modelBomViewDtoList.get(0);
            materialCode = modelBomViewDto.getMaterialCode();
            materialName = modelBomViewDto.getMaterialCode();
        }


        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(modelId).colourArticleNoList(List.of(instructFormPrint.getArticleNo())).build());


        //小包反查询
        if (CropPrintType.MIN.getValue().equals(instructFormPrint.getPrintType()) || CropPrintType.CLOTH_PRINT.getValue().equals(instructFormPrint.getPrintType())) {

            InstructFormPrintViewDto maxFormPrintViewDto = InstructFormPrintMapper.INSTANCE.entity2ViewDto(instructFormPrint);
            maxFormPrintViewDto.setMaterialCode(materialCode);
            maxFormPrintViewDto.setMaterialName(materialName);
            maxFormPrintViewDto.setStyleClassifyName(styleClassifyName);
            maxFormPrintViewDto.setPackageNumber(maxFormPrintViewDto.getPgNumber());

            List<InstructFormPrintViewDto> instructFormPrintViewDtos = new ArrayList<>();
            instructFormPrintViewDtos.add(maxFormPrintViewDto);

            return instructFormPrintViewDtos;


        } else if (CropPrintType.MAX.getValue().equals(instructFormPrint.getPrintType())) {

            //查询大包下面关联的小包  ---> 多写几个条件是为了防止历史数据异常
            InstructFormPrintQueryDto formPrintQueryDto = InstructFormPrintQueryDto.builder()
                    .modelId(instructFormPrint.getModelId())
                    .eqArticleNo(instructFormPrint.getArticleNo())
                    .instructFormId(instructFormPrint.getInstructFormId())
                    .bedNumber(instructFormPrint.getBedNumber())
                    .parentId(instructFormPrint.getId()).build();

            if (articleNoIndexPartCode.getOrDefault(instructFormPrint.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(instructFormPrint.getPartCode())) {
                formPrintQueryDto.setPrintType(CropPrintType.MIN.getValue());
            } else {
                //非A 布种直接查询卷包数据
                formPrintQueryDto.setPrintType(CropPrintType.CLOTH_PRINT.getValue());
            }

            List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(formPrintQueryDto);
            if (CollUtil.isNotEmpty(instructFormPrints) && instructFormPrints.get(0).getParentId().equals(instructFormPrint.getId())) {
                // 查询最新的菲票数据
                List<InstructFormPrintViewDto> instructFormPrintViewDtoList = InstructFormPrintMapper.INSTANCE.entityList2ViewDtoList(instructFormPrints);

                String finalMaterialCode = materialCode;
                String finalMaterialName = materialName;

                instructFormPrintViewDtoList.forEach(instructFormPrintViewDto -> {
//                    instructFormPrintViewDto.setBigId(instructFormPrint.getId());
                    instructFormPrintViewDto.setMaterialCode(finalMaterialCode);
                    instructFormPrintViewDto.setMaterialName(finalMaterialName);
                    instructFormPrintViewDto.setStyleClassifyName(styleClassifyName);
                    instructFormPrintViewDto.setPackageNumber(instructFormPrintViewDto.getPgNumber());

                });
                instructFormPrintViewDtoList.forEach(item -> item.setPackageNumber(item.getPgNumber()));
                return instructFormPrintViewDtoList;
            } else {

                //兼容老的数据  ---> 后续可以删除
                InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto.builder()
                        .modelId(instructFormPrint.getModelId())
                        .eqArticleNo(instructFormPrint.getArticleNo())
                        .measures(instructFormPrint.getMeasures())
                        .nextId(instructFormPrint.getNextId())
                        .cropTimes(instructFormPrint.getCropTimes())
                        .bedNumber(instructFormPrint.getBedNumber())
                        .partCode(instructFormPrint.getPartCode())
                        .build();
                if (articleNoIndexPartCode.getOrDefault(instructFormPrint.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(instructFormPrint.getPartCode())) {
                    printQueryDto.setPrintType(CropPrintType.MIN.getValue());
                } else {
                    //非A 布种直接查询卷包数据
                    printQueryDto.setPrintType(CropPrintType.CLOTH_PRINT.getValue());
                }

                List<InstructFormPrint> instructFormPrintList = instructFormPrintBiz.queryList(printQueryDto);

                if (CollUtil.isEmpty(instructFormPrintList)) {

                    //直接返回大包数据
                    InstructFormPrintViewDto maxFormPrintViewDto = InstructFormPrintMapper.INSTANCE.entity2ViewDto(instructFormPrint);
                    maxFormPrintViewDto.setPackageNumber(maxFormPrintViewDto.getPgNumber());
//                    maxFormPrintViewDto.setBigId(maxFormPrintViewDto.getId());
                    return Collections.singletonList(maxFormPrintViewDto);
                }

                List<InstructFormPrintViewDto> instructFormPrintViewDtoList = InstructFormPrintMapper.INSTANCE.entityList2ViewDtoList(instructFormPrintList);

                String finalMaterialCode = materialCode;
                String finalMaterialName = materialName;
                instructFormPrintViewDtoList.forEach(instructFormPrintViewDto -> {
//                    instructFormPrintViewDto.setBigId(instructFormPrint.getId());
                    instructFormPrintViewDto.setMaterialCode(finalMaterialCode);
                    instructFormPrintViewDto.setMaterialName(finalMaterialName);
                    instructFormPrintViewDto.setStyleClassifyName(styleClassifyName);
                });
                instructFormPrintViewDtoList.forEach(item -> item.setPackageNumber(item.getPgNumber()));
                return instructFormPrintViewDtoList;
            }
        }
        return null;

    }

    @Override
    public List<InstructFormPrintViewDto> queryPrintPartList(InstructFormPrintQueryDto printQueryDto) {


        InstructFormPrint instructFormPrint = instructFormPrintBiz.queryById(printQueryDto.getId());
        if (ObjectUtil.isEmpty(instructFormPrint)) {
            throw new ServiceException("菲票数据不存在");
        }
        if (instructFormPrint.getPrintType().equals(CropPrintType.MAX.getValue())) {
            throw new ServiceException("大包码不支持扫");
        }


        //兼容新逻辑(裁片外发)
        if (printQueryDto.getSacnType() == 2 && StrUtil.isNotBlank(instructFormPrint.getCropInstructFormMarkerPropId())) {
            //获取裁片外发数据
            return getDispatchInstructFormPrintViewDtos(printQueryDto, instructFormPrint);
        }

        //校验外发工艺是否选中
        if (printQueryDto.getSacnType() == 2 && StrUtil.isBlank(printQueryDto.getCraftDictionaryDetailCode())) {
            throw new ServiceException("请选择外发工艺");
        }

        CropInstructForm instructForm = cropInstructFormBiz.queryById(instructFormPrint.getInstructFormId());

        InstructFormPrintQueryDto instructFormPrintQueryDto = InstructFormPrintQueryDto.builder().build();
        instructFormPrintQueryDto.setInstructFormId(instructFormPrint.getInstructFormId());
        instructFormPrintQueryDto.setBedNumber(instructFormPrint.getBedNumber());
        instructFormPrintQueryDto.setNextId(instructFormPrint.getNextId());
        //裁片外发才需要扫关联的裁片信息, 裁片超市扫对应下面的全部数据
        if (printQueryDto.getSacnType() == 2) {
            instructFormPrintQueryDto.setModelPartId(instructFormPrint.getModelPartId());
        }
        instructFormPrintQueryDto.setPrintType(instructFormPrint.getPrintType());

        List<InstructFormPrint> formPrints = instructFormPrintBiz.queryList(instructFormPrintQueryDto);

        List<String> instructFormPrintIdList = formPrints.stream().map(InstructFormPrint::getId).toList();

        List<InstructFormPrintViewDto> formPrintViewDtos = InstructFormPrintMapper.INSTANCE.entityList2ViewDtoList(formPrints);

        //过滤一下已经报工过的数据
        if (printQueryDto.getSacnType() == 1) {
            //裁片入库
            List<Supermarket> supermarkets = supermarketBiz.queryList(CropSupermarketQueryDto.builder().instructFormPrintIdList(instructFormPrintIdList).build());
            if (CollUtil.isNotEmpty(supermarkets)) {
                List<String> supermarketInstructFormPrintIdList = supermarkets.stream().map(Supermarket::getInstructFormPrintId).toList();
                formPrintViewDtos = formPrintViewDtos.stream().filter(m -> !supermarketInstructFormPrintIdList.contains(m.getId())).toList();
            }
        } else if (printQueryDto.getSacnType() == 2) {
            //裁片外发
            List<Dispatch> dispatches = dispatchBiz.queryList(CropDispatchQueryDto.builder().craftDictionaryDetailCode(printQueryDto.getCraftDictionaryDetailCode()).instructFormPrintIdList(instructFormPrintIdList).build());
            if (CollUtil.isNotEmpty(dispatches)) {
                List<String> dispatcheInstructFormPrintIdList = dispatches.stream().map(Dispatch::getInstructFormPrintId).toList();
                formPrintViewDtos = formPrintViewDtos.stream().filter(m -> !dispatcheInstructFormPrintIdList.contains(m.getId())).toList();
            }
        }

        //款式数据
        String modelId = instructFormPrint.getModelId();
        String partCode = instructFormPrint.getPartCode();
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);

        String styleClassifyName = modelViewDto.getStyleClassifyName();

        String materialCode = "";
        String materialName = "";
        //物料数据
        List<ModelBomViewDto> modelBomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder().modelId(modelId).eqPartCode(partCode).build());
        if (CollUtil.isNotEmpty(modelBomViewDtoList)) {
            ModelBomViewDto modelBomViewDto = modelBomViewDtoList.get(0);
            materialCode = modelBomViewDto.getMaterialCode();
            materialName = modelBomViewDto.getMaterialCode();
        }
        String finalMaterialCode1 = materialCode;
        String finalMaterialName1 = materialName;
        formPrintViewDtos.forEach(f -> {
            f.setMaterialCode(finalMaterialCode1);
            f.setMaterialName(finalMaterialName1);
            f.setStyleClassifyName(styleClassifyName);
            if (!Objects.isNull(instructForm)) {
                f.setFlowingId(instructForm.getFlowingId());
            }
        });

        return formPrintViewDtos;

    }


    /**
     * 获取裁片外发数据
     *
     * @param printQueryDto
     * @param instructFormPrint
     * @return
     */
    private List<InstructFormPrintViewDto> getDispatchInstructFormPrintViewDtos(InstructFormPrintQueryDto printQueryDto, InstructFormPrint instructFormPrint) {
        //校验大包码
        if (!instructFormPrint.getPrintType().equals(CropPrintType.CLOTH_PRINT.getValue())) {
//            throw new ServiceException("仅支持扫大包码");
            instructFormPrint = instructFormPrintBiz.queryById(instructFormPrint.getParentId());
        }

        InstructFormPrintQueryDto instructFormPrintQueryDto = InstructFormPrintQueryDto.builder().build();
        instructFormPrintQueryDto.setCropInstructFormMarkerPropId(instructFormPrint.getCropInstructFormMarkerPropId());
        instructFormPrintQueryDto.setBedNumber(instructFormPrint.getBedNumber());
        //裁片外发才需要扫关联的裁片信息, 裁片超市扫对应下面的全部数据
        instructFormPrintQueryDto.setModelPartId(instructFormPrint.getModelPartId());
        instructFormPrintQueryDto.setPrintType(instructFormPrint.getPrintType());
        //默认查询有流向的裁片菲票数据
        instructFormPrintQueryDto.setFlowDirectionStatus(printQueryDto.getFlowDirectionStatus());
        if (printQueryDto.getFlowDirectionStatus() == null || printQueryDto.getFlowDirectionStatus()) {
            instructFormPrintQueryDto.setFlowDirectionStatus(true);
            //查询工艺
            instructFormPrintQueryDto.setLikeFlowDirection(CraftDictionaryDetailCodeStatus.getNameByValueName(printQueryDto.getCraftDictionaryDetailCode()));
        } else {
            instructFormPrintQueryDto.setLikeFlowDirection(null);
        }
        List<InstructFormPrint> formPrints = instructFormPrintBiz.queryList(instructFormPrintQueryDto);
        List<InstructFormPrintViewDto> formPrintViewDtos = InstructFormPrintMapper.INSTANCE.entityList2ViewDtoList(formPrints);


        //裁片外发(校验验片、已外发数据)
        if (CollUtil.isEmpty(formPrints)) {
            throw new ServiceException("扫码找不到对应的裁片数据");
        }

        List<String> instructFormPrintIdList = formPrints.stream().map(InstructFormPrint::getId).toList();


        //外发查询历史外发数据
        List<Dispatch> dispatches = dispatchBiz.queryList(CropDispatchQueryDto.builder()
                .craftDictionaryDetailCode(printQueryDto.getCraftDictionaryDetailCode())
                .instructFormPrintIdList(instructFormPrintIdList)
                .build());
        if (CollUtil.isNotEmpty(dispatches)) {
            List<String> dispatcheInstructFormPrintIdList = dispatches.stream().map(Dispatch::getInstructFormPrintId).toList();
            formPrintViewDtos = formPrintViewDtos.stream().filter(m -> !dispatcheInstructFormPrintIdList.contains(m.getId())).toList();
        }

        //款式数据
        String modelId = instructFormPrint.getModelId();
        String partCode = instructFormPrint.getPartCode();
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);

        String styleClassifyName = modelViewDto.getStyleClassifyName();

        String materialCode = "";
        String materialName = "";
        //物料数据
        List<ModelBomViewDto> modelBomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder().modelId(modelId).eqPartCode(partCode).build());
        if (CollUtil.isNotEmpty(modelBomViewDtoList)) {
            ModelBomViewDto modelBomViewDto = modelBomViewDtoList.get(0);
            materialCode = modelBomViewDto.getMaterialCode();
            materialName = modelBomViewDto.getMaterialCode();
        }
        String finalMaterialCode1 = materialCode;
        String finalMaterialName1 = materialName;
        formPrintViewDtos.forEach(f -> {
            f.setMaterialCode(finalMaterialCode1);
            f.setMaterialName(finalMaterialName1);
            f.setStyleClassifyName(styleClassifyName);

        });
        return formPrintViewDtos;
    }

    /**
     * 查询分包报工 弹出提示
     *
     * @param queryDto 查询分包报工dto
     * @return {@link ObjectNode }
     * @author lifuhao
     * @date 2024/11/21 15:34:58
     */
    @Override
    public ObjectNode queryCropPopUpPrompt(InstructFormRelationQueryDto queryDto) {

        ObjectNode objectNode = JsonUtils.createJson();

        // 有拉布机筛选条件
        if (CollUtil.isNotEmpty(queryDto.getSpreaderCodeList())) {
            queryDto.setSpreaderStatusList(Arrays.asList(SpreaderStatus.ONSPREADER.getValue(), SpreaderStatus.PARTSPREADER.getValue()));
            PageInfo<InstructFormRelationViewDto> viewDtoPageInfo = cropInstructFormBiz.queryBedNumGroupNew(queryDto);
            if (viewDtoPageInfo == null) {
                objectNode.putPOJO("message", null).putPOJO("voList", null);
                return objectNode;
            }
            List<InstructFormRelationViewDto> list = viewDtoPageInfo.getList();
            // 封装数据
            encapsulateResponseData(list);
            InstructFormRelationViewDto relationViewDto = list.get(0);
            queryDto.setModelCode(relationViewDto.getModelCode());
            queryDto.setCropTimes(relationViewDto.getCropTimes());
            PageInfo<InstructFormRelationViewDto> instructFormRelationViewDtoPageInfo = cropInstructFormBiz.queryBedNumGroupNew(queryDto);
            if (instructFormRelationViewDtoPageInfo == null) {
                objectNode.putPOJO("message", null).putPOJO("voList", null);
                return objectNode;
            }
            List<InstructFormRelationViewDto> voList = instructFormRelationViewDtoPageInfo.getList();
            encapsulateResponseData(voList);

            objectNode.putPOJO("message", relationViewDto.getModelCode() + "款,布种:" + relationViewDto.getPartCode() + "裁次:" + relationViewDto.getCropTimes() + "任务ID:" + relationViewDto.getFlowingId() + "," + LocalDateTimeUtil.format(relationViewDto.getCreateTime(), "yyyy-MM-dd HH:mm:ss") + "裁剪完成，请及时分包");
            objectNode.putPOJO("voList", voList);
        } else {
            objectNode.putPOJO("message", null).putPOJO("voList", null);
            return objectNode;
        }

        return objectNode;
    }

    @Override
    public List<InstructFormRelationViewDto> fenbaoBySameParam(InstructFormRelationQueryDto queryDto) {
        queryDto.setSpreaderStatusList(Arrays.asList(SpreaderStatus.ONSPREADER.getValue(), SpreaderStatus.PARTSPREADER.getValue()));
        if (StrUtil.isNotBlank(queryDto.getSpreaderCode())) {
            queryDto.setSpreaderCodeList(Arrays.asList(queryDto.getSpreaderCode()));
        }
        List<InstructFormRelationViewDto> viewDtos = cropInstructFormBiz.queryInstructFormList(queryDto);
        if (CollUtil.isEmpty(viewDtos)) {
            return null;
        }
        // 封装数据
        encapsulateResponseData(viewDtos);
        return viewDtos;
    }

    /**
     * 分页查询菲票
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link InstructFormPrintViewDto }>
     * @author lifuhao
     * @date 2025/07/08 17:18:15
     */
    @Override
    public PageInfo<InstructFormPrintViewDto> page(InstructFormPrintQueryDto queryDto) {

        if (StrUtil.isEmpty(queryDto.getModelId()) || queryDto.getNextId() == null) {
            throw new ServiceException("款号和顺序号必填");
        }

        if (StrUtil.isNotBlank(queryDto.getStageDictionaryDetailCode()) || StrUtil.isNotBlank(queryDto.getQuarterDictionaryDetailCode())) {
            List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder()
                    .stageDictionaryDetailCode(queryDto.getStageDictionaryDetailCode())
                    .quarterDictionaryDetailCode(queryDto.getQuarterDictionaryDetailCode())
                    .build());
            if (CollUtil.isNotEmpty(modelViewDtos)) {
                queryDto.setModelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList());
            }
        }
        queryDto.setPrintType(CropPrintType.MIN.getValue());
        PageInfo<InstructFormPrintViewDto> pageInfo = instructFormPrintBiz.queryInstructFormPrintPage(queryDto);
        if (pageInfo == null) {
            return null;
        }

        List<InstructFormPrintViewDto> instructFormPrintViewDtos = pageInfo.getList();
        List<String> modelIdList = instructFormPrintViewDtos.stream().map(InstructFormPrintViewDto::getModelId).distinct().toList();

        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        List<ModelViewDto> modelViewDtoList = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelViewDtoList)) {
            modelViewDtoMap = modelViewDtoList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity(), (k, v) -> v));
        }

        for (InstructFormPrintViewDto instructFormPrintViewDto : instructFormPrintViewDtos) {
            if (CropPrintType.MAX.getValue().equals(instructFormPrintViewDto.getPrintType())) {
                instructFormPrintViewDto.setCommonCode(ScanCodeType.DB.getCode() + instructFormPrintViewDto.getId());
            }
            if (CropPrintType.MIN.getValue().equals(instructFormPrintViewDto.getPrintType())) {
                instructFormPrintViewDto.setCommonCode(ScanCodeType.FP.getCode() + instructFormPrintViewDto.getId());
            }
            if (CropPrintType.CLOTH_PRINT.getValue().equals(instructFormPrintViewDto.getPrintType())) {
                instructFormPrintViewDto.setCommonCode(ScanCodeType.JB.getCode() + instructFormPrintViewDto.getId());
            }
            if (modelViewDtoMap.containsKey(instructFormPrintViewDto.getModelId())) {
                ModelViewDto modelViewDto = modelViewDtoMap.get(instructFormPrintViewDto.getModelId());
                instructFormPrintViewDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                instructFormPrintViewDto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
            }
        }

        return pageInfo;
    }

    @Override
    public PageInfo<InstructFormPrintViewDto> queryInstructFormPrintPage(InstructFormPrintQueryDto queryInstructFormPrintDto) {

        //更改为，根据对应任务下，查询同一个指令单下相同任务的数据全部查出来
        if (StrUtil.isNotBlank(queryInstructFormPrintDto.getCloneId())) {
            //查询对应任务下的指令单
            InstructFormAllocation instructFormAllocation = instructFormAllocationBiz.queryById(queryInstructFormPrintDto.getCloneId());
            if (ObjectUtil.isEmpty(instructFormAllocation)) {
                return null;
            }
            //裁剪任务分配查询菲票
            CropInstructForm cropInstructForm = cropInstructFormBiz.queryById(instructFormAllocation.getInstructFormId());

            InstructFormAllocationQueryDto allocationQueryDto = InstructFormAllocationQueryDto.builder().cropInstructFormAllId(instructFormAllocation.getCropInstructFormAllId()).build();
            if (StrUtil.isNotBlank(instructFormAllocation.getMergeHostAllocationId())) {
                allocationQueryDto.setMergeHostAllocationIdNotEmpty(true);
            } else {
                allocationQueryDto.setMergeHostAllocationIdNotEmpty(false);
            }
            List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryList(allocationQueryDto);
            queryInstructFormPrintDto.setCropInstructFormAllocationIdList(instructFormAllocations.stream().map(InstructFormAllocation::getId).distinct().toList());
            queryInstructFormPrintDto.setEqArticleNo(instructFormAllocation.getArticleNo());
            queryInstructFormPrintDto.setInstructFormId(null);
        }

        //二次校验，防止查询菲票条件不生效
        if (checkHandlePrintQuery(queryInstructFormPrintDto)) {
            return null;
        }
        // 1、查询裁剪指令单包次打印记录列表信息
        PageInfo<InstructFormPrintViewDto> pageInfo = instructFormPrintBiz.queryInstructFormPrintPage(queryInstructFormPrintDto);

        if (pageInfo != null && CollectionUtil.isNotEmpty(pageInfo.getList())) {
            List<String> stringList = pageInfo.getList().stream().map(InstructFormPrintViewDto::getInstructFormId).collect(Collectors.toList());

            if (CollectionUtil.isNotEmpty(stringList)) {
                List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(stringList).build());

                if (CollectionUtil.isNotEmpty(cropInstructFormList)) {
                    pageInfo.getList().stream().forEach(instructFormPrintViewDto -> {
                        cropInstructFormList.stream().forEach(cropInstructForm -> {
                            if (instructFormPrintViewDto.getInstructFormId().equals(cropInstructForm.getId())) {
                                instructFormPrintViewDto.setFlowingId(cropInstructForm.getFlowingId());
                                if (cropInstructForm.getCropType()) {
                                    instructFormPrintViewDto.setRestockNextId(instructFormPrintViewDto.getNextId() + "(补)");

                                }
                            }
                        });
                    });
                }
            }
        }

        return pageInfo;

    }

    private boolean checkHandlePrintQuery(InstructFormPrintQueryDto queryInstructFormPrintDto) {
        if (CollUtil.isEmpty(queryInstructFormPrintDto.getCropInstructFormAllocationIdList()) && StrUtil.isNotBlank(queryInstructFormPrintDto.getInstructFormId())) {
            CropInstructForm cropInstructForm = cropInstructFormBiz.queryById(queryInstructFormPrintDto.getInstructFormId());
            if (ObjectUtil.isEmpty(cropInstructForm)) {
                return true;
            }
            InstructSpreaderDetail instructSpreaderDetail = instructSpreaderDetailBiz.queryByModel(InstructSpreaderDetailQueryDto.builder()
                    .bedNum(queryInstructFormPrintDto.getBedNumber()).instructFormId(queryInstructFormPrintDto.getInstructFormId()).build());
            if (ObjectUtil.isEmpty(instructSpreaderDetail)) {
                return true;
            }
            String cropInstructFormAllocationId = instructSpreaderDetail.getCropInstructFormAllocationId();
            InstructFormAllocation instructFormAllocation = instructFormAllocationBiz.queryById(cropInstructFormAllocationId);
            if (ObjectUtil.isEmpty(instructFormAllocation)) {
                return true;
            }
            List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().cropInstructFormAllId(instructFormAllocation.getCropInstructFormAllId()).build());
            queryInstructFormPrintDto.setCropInstructFormAllocationIdList(instructFormAllocations.stream().map(InstructFormAllocation::getId).distinct().toList());
            queryInstructFormPrintDto.setEqArticleNo(cropInstructForm.getArticleNo());
            queryInstructFormPrintDto.setInstructFormId(null);
        }
        return false;
    }

    @Override
    public PageInfo<InstructFormRelationViewDto> queryListFenbao(InstructFormRelationQueryDto queryDto) {

        queryDto.setSpreaderStatusList(Arrays.asList(SpreaderStatus.ONSPREADER.getValue(), SpreaderStatus.PARTSPREADER.getValue()));

        PageInfo<InstructFormRelationViewDto> viewDtoPageInfo = cropInstructFormBiz.queryBedNumGroupNew(queryDto);
        if (viewDtoPageInfo == null) {
            return null;
        }
        List<InstructFormRelationViewDto> list = viewDtoPageInfo.getList();

        // 封装数据
        encapsulateResponseData(list);
        if (queryDto != null && queryDto.getNextId() != null) {
            list = list.stream().filter(item -> StrUtil.isNotBlank(item.getAllNextId()) && StrUtil.split(item.getAllNextId(), "/").contains(Convert.toStr(queryDto.getNextId()))).collect(Collectors.toList());
        }
        return viewDtoPageInfo;
    }

    /**
     * 封装响应数据
     *
     * @param list 列表
     * @author lifuhao
     * @date 2024/11/21 15:42:14
     */
    private void encapsulateResponseData(List<InstructFormRelationViewDto> list) {
        List<String> cropPlanTimesIdList = list.stream().map(InstructFormRelationViewDto::getCropPlanTimesId).toList();
        ProductCropPlanTimesQueryDto timesQueryDto = ProductCropPlanTimesQueryDto
                .builder()
                .idList(cropPlanTimesIdList)
                .build();
        List<ProductCropPlanTimesViewDto> cropPlanTimesViewDtos = productCropPlanTimesClient.queryList(timesQueryDto);
        Map<String, ProductCropPlanTimesViewDto> planTimesViewDtoMap = null;
        if (CollUtil.isNotEmpty(cropPlanTimesViewDtos)) {
            planTimesViewDtoMap = cropPlanTimesViewDtos.stream().collect(Collectors.toMap(ProductCropPlanTimesViewDto::getId, Function.identity()));
        }

        List<String> instructFormIdList = list.stream().map(InstructFormRelationViewDto::getInstructFormId).toList();
        List<InstructFormPrint> formPrintList = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().instructFormIdList(instructFormIdList).nePrintType(CropPrintType.MAX.getValue()).build());
        LinkedHashMap<String, List<InstructFormPrint>> linkedGroupMap = formPrintList.stream().collect(Collectors.groupingBy(m -> m.getInstructFormId() + "-" + m.getBedNumber(), LinkedHashMap::new, Collectors.toList()));

        Map<String, ProductCropPlanTimesViewDto> finalPlanTimesViewDtoMap = planTimesViewDtoMap;
        list.forEach(i -> {
            List<InstructFormPrint> printList = linkedGroupMap.get(i.getInstructFormId() + "-" + i.getBedNum());

            if (CollectionUtil.isNotEmpty(printList)) {
                Map<String, Integer> measureMap = printList.stream().collect(Collectors.toMap(InstructFormPrint::getMeasures, InstructFormPrint::getNumber, (k1, k2) -> k2));
                Set<Integer> nextIdSet = printList.stream().map(InstructFormPrint::getNextId).collect(Collectors.toSet());
                AtomicReference<Integer> allTotalNumber = new AtomicReference<>(0);
                List<String> measures = new ArrayList<>();
                measureMap.forEach((k, v) -> {
                    allTotalNumber.updateAndGet(v1 -> v1 + v);
                    measures.add(k);
                });
                i.setTotalNumber(allTotalNumber.get());
                i.setAllNextId(String.join("/", nextIdSet.stream().map(String::valueOf).collect(Collectors.toList())));

            }
            if (CollUtil.isNotEmpty(finalPlanTimesViewDtoMap) && finalPlanTimesViewDtoMap.containsKey(i.getCropPlanTimesId())) {
                ProductCropPlanTimesViewDto productCropPlanTimesViewDto = finalPlanTimesViewDtoMap.get(i.getCropPlanTimesId());
                if (productCropPlanTimesViewDto != null && CollectionUtil.isNotEmpty(productCropPlanTimesViewDto.getTimesDetailList())) {
                    //单层用码量
                    productCropPlanTimesViewDto.getTimesDetailList().stream().findFirst().ifPresent(planTimesDetailViewDto -> i.setStoreyUserMarker(planTimesDetailViewDto.getUseMarker()));
                    i.setSizeMarker(productCropPlanTimesViewDto.getTimesDetailList().stream().map(m -> m.getMeasures() + "*" + m.getSizeMarker()).collect(Collectors.joining(",")));
                    i.setAllMeasures(productCropPlanTimesViewDto.getTimesDetailList().stream().map(ProductCropPlanTimesDetailViewDto::getMeasures).collect(Collectors.joining("/")));
                }
            }
        });
    }

    @Override
    public boolean updatePrintNumberBatchByIds(List<InstructFormPrintModifyDto> modifyDto) {
        return instructFormPrintCommandUtil.updatePrintNumberBatchByIds(modifyDto);
    }


    @Override
    public List<ObjectNode> listOptionsPartName(String instructFormId) {


        //查询裁剪任务单的id
        List<String> instructFormIdList = loadInstructFormPrintByInstructFormId(instructFormId, null);
        if (CollUtil.isEmpty(instructFormIdList)) {
            return Collections.emptyList();
        }

        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().sortStatus(false).selectColumns(List.of("DISTINCT model_part_id", "model_part_name")).instructFormIdList(instructFormIdList).build());

        List<ObjectNode> nodeArrayList = new ArrayList<>();
        if (CollUtil.isNotEmpty(instructFormPrints) && instructFormPrints.stream().allMatch(Objects::nonNull)) {
            instructFormPrints.forEach(f -> {
                ObjectNode node = JsonUtils.createJson();
                node.put("id", f.getModelPartId());
                node.put("name", f.getModelPartName());
                nodeArrayList.add(node);
            });
        }

        return nodeArrayList;
    }

    @Override
    public List<Column> listOptionsNextCode(String instructFormId) {


        //查询裁剪任务单的id
        List<String> instructFormIdList = loadInstructFormPrintByInstructFormId(instructFormId, null);
        if (CollUtil.isEmpty(instructFormIdList)) {
            return Collections.emptyList();
        }
        //查询菲票的数据
        InstructFormPrintQueryDto formPrintQueryDto = InstructFormPrintQueryDto.builder().sortStatus(false).selectColumns(List.of("DISTINCT next_id")).instructFormIdList(instructFormIdList).build();
        formPrintQueryDto.setSortColumn("+nextId");
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(formPrintQueryDto);

        List<Column> columnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(instructFormPrints) && instructFormPrints.stream().allMatch(Objects::nonNull)) {
            instructFormPrints.forEach(f -> columnList.add(Column.builder().code(f.getNextId().toString()).name(f.getNextId().toString()).build()));
        }
        return columnList;
    }

    @Override
    public List<Column> optionsNextId(String instructFormId, Integer bedNumber) {


        //查询裁剪任务单的id
        List<String> instructFormIdList = loadInstructFormPrintByInstructFormId(instructFormId, bedNumber);
        if (CollUtil.isEmpty(instructFormIdList)) {
            return Collections.emptyList();
        }
        //查询菲票的数据
        InstructFormPrintQueryDto formPrintQueryDto = InstructFormPrintQueryDto.builder().sortStatus(false).selectColumns(List.of("DISTINCT next_id")).instructFormIdList(instructFormIdList).build();
        formPrintQueryDto.setSortColumn("+nextId");
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(formPrintQueryDto);


        List<Column> columnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(instructFormPrints) && instructFormPrints.stream().allMatch(Objects::nonNull)) {
            instructFormPrints.forEach(f -> columnList.add(Column.builder().code(f.getNextId().toString()).name(f.getNextId().toString()).build()));
        }
        return columnList;
    }

    @Override
    public List<Column> listOptionsColor(String instructFormId) {


        List<String> instructFormIdList = loadInstructFormPrintByInstructFormId(instructFormId, null);
        if (CollUtil.isEmpty(instructFormIdList)) {
            return Collections.emptyList();
        }

        //查询菲票的数据
        InstructFormPrintQueryDto formPrintQueryDto = InstructFormPrintQueryDto.builder().sortStatus(false).selectColumns(List.of("DISTINCT color")).instructFormIdList(instructFormIdList).build();
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(formPrintQueryDto);

        List<Column> columnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(instructFormPrints) && instructFormPrints.stream().allMatch(Objects::nonNull)) {
            instructFormPrints.forEach(f -> columnList.add(Column.builder().code(f.getColor()).name(f.getColor()).build()));
        }
        return columnList;
    }

    @Override
    public List<Column> listOptionsMeasure(String instructFormId) {

        List<String> instructFormIdList = loadInstructFormPrintByInstructFormId(instructFormId, null);
        if (CollUtil.isEmpty(instructFormIdList)) {
            return Collections.emptyList();
        }
        //查询菲票的数据
        InstructFormPrintQueryDto formPrintQueryDto = InstructFormPrintQueryDto.builder().sortStatus(false).selectColumns(List.of("DISTINCT measures")).instructFormIdList(instructFormIdList).build();
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(formPrintQueryDto);


        List<Column> columnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(instructFormPrints) && instructFormPrints.stream().allMatch(Objects::nonNull)) {
            instructFormPrints.forEach(f -> columnList.add(Column.builder().code(f.getMeasures()).name(f.getMeasures()).build()));
        }
        return columnList;
    }

    @Override
    public List<Column> listOptionsPackageTime(String instructFormId) {

        List<String> instructFormIdList = loadInstructFormPrintByInstructFormId(instructFormId, null);
        if (CollUtil.isEmpty(instructFormIdList)) {
            return Collections.emptyList();
        }
        //查询菲票的数据
        InstructFormPrintQueryDto formPrintQueryDto = InstructFormPrintQueryDto.builder().sortStatus(false).selectColumns(List.of("DISTINCT package_number")).instructFormIdList(instructFormIdList).build();
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(formPrintQueryDto);

        List<Column> columnList = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(instructFormPrints) && instructFormPrints.stream().allMatch(Objects::nonNull)) {
            instructFormPrints.forEach(f -> columnList.add(Column.builder().code(f.getPackageNumber()).name(String.valueOf(f.getPackageNumber())).build()));
        }
        return columnList;
    }

    /**
     * 删除
     *
     * @param deleteInfoVo 删除信息vo
     * @return boolean
     */
    @Override
    public boolean delete(DeleteInfoVo deleteInfoVo) {
        return instructFormPrintCommandUtil.delete(deleteInfoVo);
    }

    /**
     * 查询裁剪任务床次菲票列表(同安)
     *
     * @param queryDto
     * @return
     */
    @Override
    public PageInfo<InstructFormPrintNewGetVo> queryBedPage(InstructFormPrintQueryDto queryDto) {

        if (StrUtil.isBlank(queryDto.getCropInstructFormMarkerPropId()) || queryDto.getBedNumber() == null || queryDto.getPrintType() == null) {
            throw new ServiceException("裁剪任务主键未传:cropInstructFormMarkerPropId,床次必填:bedNumber,菲票类型必填:printType");
        }

        //查询条件排序处理
        queryHandleSortColumn(queryDto);

//        queryDto.setSortColumn("+nextId");
        PageInfo<InstructFormPrintViewDto> dtoPageInfo = instructFormPrintBiz.queryInstructFormPrintPage(queryDto);
        if (dtoPageInfo == null) {
            return null;
        }
        List<InstructFormPrintNewGetVo> printNewGetVos = BeanUtil.copyToList(dtoPageInfo.getList(), InstructFormPrintNewGetVo.class);
        //返回菲票数据初始化处理
        handleReturnListInit(queryDto, printNewGetVos);

        //返回数据赋值
        PageInfo<InstructFormPrintNewGetVo> newGetVoPageInfo = new PageInfo<>();
        BeanUtil.copyProperties(dtoPageInfo, newGetVoPageInfo);
        newGetVoPageInfo.setList(printNewGetVos);

        return newGetVoPageInfo;
    }

    /**
     * 查询打印裁剪任务床次菲票列表(同安)
     *
     * @param formPrintDto
     * @return
     */
    @Override
    public List<InstructFormPrintNewGetVo> queryBedPrintList(InstructFormPrintQueryDto formPrintDto) {

        //校验菲票打印传参条件
        if (CollUtil.isEmpty(formPrintDto.getIdList()) || formPrintDto.getPrintType() == null) {
            throw new ServiceException("裁剪任务床次菲票打印参数错误:idList,printType");
        }
        //按照勾选查询数据
        InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto.builder().idList(formPrintDto.getIdList()).build();

        printQueryDto.setSortColumn(formPrintDto.getSortColumn());

        //查询条件排序处理
        queryHandleSortColumn(printQueryDto);


        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(printQueryDto);
        if (CollUtil.isEmpty(instructFormPrints)) {
            return null;
        }
        List<InstructFormPrintNewGetVo> printNewGetVos = BeanUtil.copyToList(instructFormPrints, InstructFormPrintNewGetVo.class);

        //设置菲票任务id
        formPrintDto.setCropInstructFormMarkerPropId(instructFormPrints.get(0).getCropInstructFormMarkerPropId());
        //返回菲票数据初始化处理
        handleReturnListInit(printQueryDto, printNewGetVos);

        return printNewGetVos;
    }

    /**
     * 查询条件排序处理
     * @param printQueryDto
     */
    private static void queryHandleSortColumn(InstructFormPrintQueryDto printQueryDto) {

        //sort = 尺码排序
        if (StrUtil.isNotBlank(printQueryDto.getSortColumn())){
            //裁片、包次排序，需要交易尺码
            if (printQueryDto.getSortColumn().contains("modelPartId") ){
                //先按照裁片升序，再按照尺码升序
                printQueryDto.setSortColumn(printQueryDto.getSortColumn() + ",+sort");

            }else if (printQueryDto.getSortColumn().contains("measures")){
                //按照尺码排序
                if (printQueryDto.getSortColumn().contains("+")){
                    printQueryDto.setSortColumn("+measuresSortInt,+sort");
                }else {
                    printQueryDto.setSortColumn("-sort,+measuresSort");
                    printQueryDto.setSortColumn("-measuresSortInt,+sort");
                }
            }else if (printQueryDto.getSortColumn().contains("packageNumber")){
                //包次排序，相同尺码的排一起，再相同包次的排一起
                printQueryDto.setSortColumn("+measuresSortInt,"+printQueryDto.getSortColumn() + ",+sort");

                //包次查询标记
                printQueryDto.setPackageNumberQueryStatus(Boolean.TRUE);
            }
        }else {
            printQueryDto.setSortColumn("+sort");
        }
    }


    @Override
    public Boolean taUpdatePrintNumberBatch(List<InstructFormPrintModifyDto> modifyDto) {
        return instructFormPrintCommandUtil.taUpdatePrintNumberBatch(modifyDto);
    }


    /**
     * 菲票更新数量/外发厂
     *
     * @param printModifyDto
     * @return
     */
    @Override
    public Boolean taUpdatePrint(InstructFormPrintModifyDto printModifyDto) {
        InstructFormPrintModifyDto modifyDto = InstructFormPrintModifyDto.builder()
                .id(printModifyDto.getId())
                .number(printModifyDto.getNumber())
                .customerName(printModifyDto.getCustomerName())
                .build();

        return instructFormPrintBiz.update(modifyDto);
    }

    /**
     * 批量更新裁剪菲票备注
     *
     * @param printModifyDto
     * @return
     */
    @Override
    public Boolean batchUpdatePrintMemo(InstructFormPrintModifyDto printModifyDto) {
        if (CollUtil.isEmpty(printModifyDto.getIdList())) {
            throw new ServiceException("菲票主键必填");
        }
        //更新菲票备注
        UpdateWrapper<InstructFormPrint> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("print_memo", printModifyDto.getPrintMemo());
        updateWrapper.in("id", printModifyDto.getIdList());
        return instructFormPrintBiz.update(updateWrapper);
    }

    /**
     * 批量更新裁剪菲票备注
     *
     * @param printModifyDto
     * @return
     */
    @Override
    public Boolean batchUpdatePrintItemColourMemo(InstructFormPrintModifyDto printModifyDto) {
        if (CollUtil.isEmpty(printModifyDto.getIdList())) {
            throw new ServiceException("菲票主键必填");
        }

        //更新菲票备注（按照父级id）
        UpdateWrapper<InstructFormPrint> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("print_item_colour", printModifyDto.getPrintItemColour());


        UpdateWrapper<InstructFormPrint> parentUpdateWrapper = new UpdateWrapper<>();
        parentUpdateWrapper.set("print_item_colour", printModifyDto.getPrintItemColour());

        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().idList(printModifyDto.getIdList()).build());
        if (StrUtil.isNotBlank(instructFormPrints.get(0).getParentId())){
            List<String> parentIdList = instructFormPrints.stream().map(InstructFormPrint::getParentId).distinct().toList();
            updateWrapper.in("parent_id", parentIdList);
            parentUpdateWrapper.in("id", parentIdList);
        }else {
            updateWrapper.in("id", printModifyDto.getIdList());
            parentUpdateWrapper.in("parent_id", printModifyDto.getIdList());
        }

        return instructFormPrintBiz.update(updateWrapper) && instructFormPrintBiz.update(parentUpdateWrapper);
    }

    /**
     * 批量更新裁剪菲票备注
     *
     * @param printModifyDto
     * @return
     */
    @Override
    public Boolean batchUpdatePrintArticleNo(InstructFormPrintModifyDto printModifyDto) {
        if (CollUtil.isEmpty(printModifyDto.getIdList())) {
            throw new ServiceException("菲票主键必填");
        }

        //更新菲票备注（按照父级id）
        UpdateWrapper<InstructFormPrint> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("print_article_no", printModifyDto.getPrintArticleNo());


        UpdateWrapper<InstructFormPrint> parentUpdateWrapper = new UpdateWrapper<>();
        parentUpdateWrapper.set("print_article_no", printModifyDto.getPrintArticleNo());

        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().idList(printModifyDto.getIdList()).build());
        if (StrUtil.isNotBlank(instructFormPrints.get(0).getParentId())){
            List<String> parentIdList = instructFormPrints.stream().map(InstructFormPrint::getParentId).distinct().toList();
            updateWrapper.in("parent_id", parentIdList);
            parentUpdateWrapper.in("id", parentIdList);
        }else {
            updateWrapper.in("id", printModifyDto.getIdList());
            parentUpdateWrapper.in("parent_id", printModifyDto.getIdList());
        }

        return instructFormPrintBiz.update(updateWrapper) && instructFormPrintBiz.update(parentUpdateWrapper);
    }



    /**
     * 批量修改菲票顺序号
     *
     * @param printModifyDto
     * @return
     */
    @Override
    public Boolean batchUpdatePrintNextId(InstructFormPrintModifyDto printModifyDto) {
        if (CollUtil.isEmpty(printModifyDto.getIdList())) {
            throw new ServiceException("菲票主键必填");
        }

        //更新菲票备注（按照父级id）
        UpdateWrapper<InstructFormPrint> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("nextId", printModifyDto.getNextId());
        updateWrapper.in("id", printModifyDto.getIdList());

        return instructFormPrintBiz.update(updateWrapper);
    }


    /**
     * 查询款式任务编号报工编号数据
     *
     * @param queryDto
     * @return
     */
    @Override
    public List<InstructFormPrintViewDto> queryRecordBianHaoList(InstructFormPrintQueryDto queryDto) {

        //条件款号、布种、床次、菲票id
        if (StrUtil.isNotBlank(queryDto.getId())) {
            //查询菲票数据
            InstructFormPrint instructFormPrint = instructFormPrintBiz.queryById(queryDto.getId());
            //暂时放这里
            queryDto.setBedNumber(instructFormPrint.getBedNumber());
            queryDto.setCropInstructFormBedId(instructFormPrint.getCropInstructFormBedId());
            queryDto.setModelCode(instructFormPrint.getModelCode());
            queryDto.setPartCode(instructFormPrint.getPartCode());
            queryDto.setBedNumber(instructFormPrint.getBedNumber());
            queryDto.setCropInstructFormMarkerPropIdList(List.of(instructFormPrint.getCropInstructFormMarkerPropId()));


            queryDto.setPrintType(CropPrintType.CLOTH_PRINT.getValue());

            //如果扫码过来的是合裁其他布种，需要这里处理一下布种的查询逻辑
            InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(instructFormPrint.getCropInstructFormMarkerPropId());
            if (!markerProp.getPartCode().equals(instructFormPrint.getPartCode()) && StrUtil.isNotBlank(markerProp.getSelectPartCode())) {
                queryDto.setPartCode(null);
                queryDto.setSelectPartCode(markerProp.getSelectPartCode());
            }

        } else if (StrUtil.isBlank(queryDto.getModelCode())) {
            //款号必填
            throw new ServiceException("查询报工数据款式必填");
        }
        //查询裁剪任务
        List<InstructFormMarkerProp> instructFormMarkerProps = instructFormMarkerPropBiz.queryList(InstructFormMarkerPropQueryDto.builder()
                .idList(queryDto.getCropInstructFormMarkerPropIdList())
                .modelCode(queryDto.getModelCode())
                .partCode(queryDto.getPartCode())
                .selectPartCode(queryDto.getSelectPartCode())
//                .cropStatus(CropStatus.ONCROP.getValue().byteValue())
                .build());
        if (CollUtil.isEmpty(instructFormMarkerProps)) {
            //查询不到已确认裁剪的裁剪任务
            throw new ServiceException("该菲票查询不到裁剪任务信息");
        }
        Map<String, String> markerPropIdAndTaskCodeMap = instructFormMarkerProps.stream().collect(Collectors.toMap(InstructFormMarkerProp::getId, InstructFormMarkerProp::getCropMarkerPropTaskCode));

        //查询菲票 (卷包) 过滤尺码(因生成菲票才可以报工)、数量
        InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto.builder()
                .cropInstructFormMarkerPropIdList(instructFormMarkerProps.stream().map(InstructFormMarkerProp::getId).toList())
                .cropInstructFormBedId(queryDto.getCropInstructFormBedId())
                .bedNumber(queryDto.getBedNumber())
//                .printType(CropPrintType.CLOTH_PRINT.getValue())
                .printType(queryDto.getPrintType())
                .build();

        printQueryDto.setSortColumn("+code");
        //分组查询字段
        //展示数据 （裁剪任务号）、颜色、国家、布种、床次、尺码(S 1B)、数量
        List<String> selectColumns = List.of("product_instruct_crop_id", "crop_instruct_form_marker_prop_id", "crop_instruct_form_bed_id"
                , "model_id", "model_code", "article_no", "color", "country"
                , "part_code", "bed_number", "measures", "measures_sort", "number"
                , "suit");
        printQueryDto.setSelectColumns(selectColumns);
        printQueryDto.setGroupByColumns(selectColumns);
        printQueryDto.setSortStatus(Boolean.FALSE);
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(printQueryDto);
        if (CollUtil.isEmpty(instructFormPrints)) {
            return null;
        }
        //转换数据
        List<InstructFormPrintViewDto> formPrintViewDtos = InstructFormPrintMapper.INSTANCE.entityList2ViewDtoList(instructFormPrints);
        formPrintViewDtos.forEach(f -> {
            //裁剪任务单code
            f.setCropMarkerPropTaskCode(markerPropIdAndTaskCodeMap.get(f.getCropInstructFormMarkerPropId()));
        });

        return formPrintViewDtos;
    }


    private void handleReturnListInit(InstructFormPrintQueryDto formPrintDto, List<InstructFormPrintNewGetVo> printNewGetVos) {

        //
        String instructFormBedId = printNewGetVos.get(0).getCropInstructFormBedId();
        InstructFormBed instructFormBed = instructFormBedBiz.queryById(instructFormBedId);
        InstructFormMarkerProp markerProp = instructFormMarkerPropBiz.queryById(instructFormBed.getCropInstructFormMarkerPropId());
        MarkerPropArticleNoMergeViewDto mergeViewDto =  markerPropArticleNoMergeClient.queryOneModel(MarkerPropArticleNoMergeQueryDto.builder()
                .articleNo(markerProp.getArticleNo())
                .productInstructCropId(instructFormBed.getProductInstructCropId()).build());


        //查询床次明细数据
        HashMap<String, Integer> measuresAndTotalNumberMap = new HashMap<>();
        if (instructFormBed.getMeasuresMergeStatus()){
            List<InstructFormBedNum> formBedNumList = instructFormBedNumBiz.queryList(InstructFormBedNumQueryDto.builder().cropInstructFormBedId(instructFormBedId).build());
            for (InstructFormBedNum instructFormBedNum : formBedNumList) {
                //尺码总数量
                int totalNumber = instructFormBedNum.getSizeMarker() * instructFormBed.getSpreaderTorey();
                measuresAndTotalNumberMap.put(instructFormBedNum.getMeasures(), totalNumber);
            }
        }


        //校验打印类型
        if (Objects.equals(formPrintDto.getPrintType(), CropPrintType.CLOTH_PRINT.getValue())) {
            //卷包菲票查出下面关联数据
            List<String> parentIdList = printNewGetVos.stream().map(InstructFormPrintNewGetVo::getId).distinct().toList();


            InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto.builder().parentIdList(parentIdList).build();
            printQueryDto.setSortColumn("+code");

            //分组查询字段
            List<String> selectColumns = List.of("parent_id", "pieces_copy", "number", "code", "print_memo");
            printQueryDto.setSelectColumns(selectColumns);
            printQueryDto.setGroupByColumns(selectColumns);
            printQueryDto.setSortStatus(Boolean.FALSE);
            List<InstructFormPrint> formPrints = instructFormPrintBiz.queryList(printQueryDto);
            if (CollUtil.isNotEmpty(formPrints)) {
                //转换数据
                List<InstructFormPrintNewGetVo> formPrintNewGetVos = BeanUtil.copyToList(formPrints, InstructFormPrintNewGetVo.class);
                //将菲票仅分组
                Map<String, List<InstructFormPrintNewGetVo>> parentIdGroup = formPrintNewGetVos.stream().collect(Collectors.groupingBy(InstructFormPrintNewGetVo::getParentId));
                //遍历选中的数据，获取下级小包菲票数据
                printNewGetVos.forEach(f -> {
                    //小包列表
                    List<InstructFormPrintNewGetVo> minGetVos = parentIdGroup.get(f.getId());
                    if (CollUtil.isNotEmpty(minGetVos)) {

                        List<JSONObject> printDetailsList = minGetVos.stream().map(min -> {
                            //返回数据组装
                            JSONObject jsonObject = new JSONObject();
                            //包次
                            jsonObject.put("piecesCopy", min.getPiecesCopy());
                            //件数
                            jsonObject.put("number", min.getNumber());
                            //编号
                            jsonObject.put("code", min.getCode());
                            //备注
                            jsonObject.put("printMemo", min.getPrintMemo());
                            return jsonObject;
                        }).toList();
                        f.setPrintDetailsList(printDetailsList);
                    }
                });
            }
        } else if (Objects.equals(formPrintDto.getPrintType(), CropPrintType.MIN.getValue())) {
            //查询小包码的上级数据
            List<String> parentIdList = printNewGetVos.stream().map(InstructFormPrintNewGetVo::getParentId).distinct().toList();
            List<InstructFormPrint> formPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().idList(parentIdList).build());
            Map<String, Integer> parentIdAndNumMap;
            if (CollUtil.isNotEmpty(formPrints)) {
                parentIdAndNumMap = formPrints.stream().collect(Collectors.toMap(InstructFormPrint::getId, InstructFormPrint::getNumber));
            } else {
                parentIdAndNumMap = new HashMap<>();
            }
            //小包上级卷包总数设置
            printNewGetVos.forEach(f -> {
                f.setTotalNum(parentIdAndNumMap.getOrDefault(f.getParentId(), 0));
            });
        }

        //查询裁片数据
        Map<String, String> modelPartAndCraftNameMap;
        List<ModelPartViewDto> modelPartViewDtos = productModelPartClient.queryList(ModelPartQueryDto.builder().idList(printNewGetVos.stream().map(InstructFormPrintNewGetVo::getModelPartId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(modelPartViewDtos)) {
            modelPartAndCraftNameMap = modelPartViewDtos.stream()
                    .filter(f -> StrUtil.isNotBlank(f.getCraftDictionaryDetailName()))
                    .collect(Collectors.toMap(ModelPartViewDto::getId, ModelPartViewDto::getCraftDictionaryDetailName, (k1, k2) -> k1));
        } else {
            modelPartAndCraftNameMap = new HashMap<>();
        }

        //初始包次判断
        AtomicReference<String> packageNumberReference = new AtomicReference<>(printNewGetVos.get(0).getPackageNumber());
        //菲票公共数据处理
        printNewGetVos.forEach(f -> {

            //打印颜色
            if (StrUtil.isBlank(f.getPrintItemColour())){
                f.setPrintItemColour(getPrintItemColour(f.getItemColour()));
            }
            //菲票流向处理(todo 没有明确，暂时用裁片工艺 + 外发厂处理)
            f.setFlowDirection(modelPartAndCraftNameMap.getOrDefault(f.getModelPartId(), "") + "-" + (f.getCustomerName() == null ? "" : f.getCustomerName()));

            //菲票code返回
            if (CropPrintType.MIN.getValue().equals(f.getPrintType())) {
                f.setMinCode(ScanCodeType.FP.getCode() + f.getId());
            } else if (CropPrintType.CLOTH_PRINT.getValue().equals(f.getPrintType())) {
                f.setJbCode(ScanCodeType.JB.getCode() + f.getId());
            }
            //设置打印货号
            handleSetPrintArticleNo(f, mergeViewDto, instructFormBed, measuresAndTotalNumberMap);


            //设置包次排序的时候，标识菲票记号
            f.setPackageNumberMark(Boolean.FALSE);
            //如果是包次排序的时候
            if (formPrintDto.getPackageNumberQueryStatus() != null && formPrintDto.getPackageNumberQueryStatus()){
                //如果是衔接的包次需要标记一下
                if (!packageNumberReference.get().equals(f.getPackageNumber())){
                    packageNumberReference.set(f.getPackageNumber());
                    f.setPackageNumberMark(Boolean.TRUE);
                }
            }

        });
    }

    private static void handleSetPrintArticleNo(InstructFormPrintNewGetVo f, MarkerPropArticleNoMergeViewDto mergeViewDto, InstructFormBed instructFormBed, HashMap<String, Integer> measuresAndTotalNumberMap) {
        //判断大货车间还是户外车间设置
        if (mergeViewDto != null){
            //打印款号设置、件数设置
            if (InstructCropWorkshopType.FEDEX.getCode().equals(mergeViewDto.getWorkshopType())){
                //大货车间
                if (StrUtil.isBlank(f.getPrintArticleNo())){
                    f.setPrintArticleNo(f.getModelCode());
                }
            }else if (InstructCropWorkshopType.OUTDOORS.getCode().equals(mergeViewDto.getWorkshopType())){
                //户外车间
                if (StrUtil.isBlank(f.getPrintArticleNo())){
                    //菲票货号新增套装
                    f.setPrintArticleNo(StrUtil.isBlank(f.getSuit()) ? f.getArticleNo() : f.getArticleNo() + "/" + f.getSuit());
                }

                //总件数计算
                f.setMeasuresTotalNum(instructFormBed.getSpreaderTorey());
                //尺码合并取全部相加
                if (instructFormBed.getMeasuresMergeStatus()) {
                    f.setMeasuresTotalNum(measuresAndTotalNumberMap.get(f.getMeasures()));
                }
            }else {
                f.setPrintArticleNo(f.getModelCode());
            }
        }else {
            f.setPrintArticleNo(f.getModelCode());
        }
    }


    /**
     * 通过指令表单id加载指令表单打印
     *
     * @param instructFormId 指示表单id
     * @param bedNumber      床位数
     * @return {@link List }<{@link InstructFormPrint }>
     */
    private List<String> loadInstructFormPrintByInstructFormId(String instructFormId, Integer bedNumber) {

        //缓存
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + "InstructFormPrintServiceImpl:loadInstructFormPrintByInstructFormId" + ":" + instructFormId + "-" + bedNumber;
        boolean existsObject = RedisUtils.isExistsObject(redisKey);
        if (existsObject) {
            return RedisUtils.getCacheList(redisKey);
        }

        //更改为，根据对应任务下，查询同一个指令单下相同任务的数据全部查出来
        InstructFormPrint instructFormPrint = instructFormPrintBiz.queryByModel(InstructFormPrintQueryDto.builder().bedNumber(bedNumber).instructFormId(instructFormId).build());
        if (ObjectUtil.isEmpty(instructFormPrint)) {
            return new ArrayList<>();
        }
        String cropInstructFormAllocationId = instructFormPrint.getCropInstructFormAllocationId();
        InstructFormAllocation instructFormAllocation = instructFormAllocationBiz.queryById(cropInstructFormAllocationId);

        List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().cropInstructFormAllId(instructFormAllocation.getCropInstructFormAllId()).build());
        //相同指令单,查询所有的任务单，过滤出不同货号，不同布种(这里不可能会出现空数据的，出现了就排查上游问题)
        List<CropInstructForm> cropInstructForms = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(instructFormAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList()).build());
        List<CropInstructForm> instructFormList = cropInstructForms.stream().filter(f -> instructFormPrint.getArticleNo().equals(f.getArticleNo()) && instructFormPrint.getPartCode().equals(f.getPartCode())).toList();

        //工作指令单id
        List<String> instructFormIdList = instructFormList.stream().map(CropInstructForm::getId).toList();


        RedisUtils.setCacheList(redisKey, instructFormIdList);
        //设置缓存过期时间 设置一分钟缓存
        RedisUtils.expire(redisKey, 1000L * 60L);

        return instructFormIdList;
    }

    /**
     * 按某个指定字段去重
     *
     * @param keyExtractor 需要去重的字段
     * @return java.util.function.Predicate<T>
     */
    public static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Map<Object, Boolean> seen = new ConcurrentHashMap<>();
        return t -> seen.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
    }

    /**
     * 获取主身布种代码
     *
     * @param queryDto
     * @return
     */
    private Map<String, String> getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto queryDto) {
        return productModelColourGroupClient.queryArticleNoIndexPartCode(queryDto);
    }


    private static String getPrintItemColour(String itemColour){

        String filter = "[^\\u4e00-\\u9fff]";
        return itemColour.replaceAll(filter, ""); // 删除非中文字符
    }


}
