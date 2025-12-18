package com.cnatii.mom.crop.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketAddDto;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketDetailAddDto;
import com.cnatii.mom.common.crop.dto.add.SupermarketStockAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketModifyDto;
import com.cnatii.mom.common.crop.dto.modify.SupermarketStockModifyDto;
import com.cnatii.mom.common.crop.dto.query.*;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketViewDto;
import com.cnatii.mom.common.enums.crop.CropPrintType;
import com.cnatii.mom.common.enums.crop.SupermarketInOutType;
import com.cnatii.mom.common.product.client.InstructFormCropSortClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.query.InstructFormCropSortQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.report.client.ReportReceiveLogClient;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.entity.*;
import com.cnatii.mom.crop.mapper.SupermarketMapper;
import com.cnatii.mom.crop.mapper.SupermarketStockMapper;
import com.cnatii.mom.crop.service.SupermarketService;
import com.cnatii.mom.crop.vo.output.SupermarketGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketInOutGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketMatingDeliverGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketMsgGetVo;
import com.cnatii.mom.crop.vo.query.SupermarketQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁片超市 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-26
 */
@Service
public class SupermarketServiceImpl implements SupermarketService {

    private final SupermarketBiz biz;

    private final SupermarketCarBiz carBiz;
    private final SupermarketRegionBiz regionBiz;
    private final SupermarketLocationBiz locationBiz;

    private final SupermarketDetailBiz detailBiz;

    private final SupermarketStockBiz stockBiz;

    private final InstructFormPrintBiz instructFormPrintBiz;
    private final CropInstructFormBiz cropInstructFormBiz;
    private final BedDetailBiz bedDetailBiz;
    private final InstructFormMarkerPropBiz instructFormMarkerPropBiz;
    private final InstructFormPrintExtractBiz printExtractBiz;
    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private InstructFormCropSortClient cropSortClient;

    @Resource
    private ProductModelColourGroupClient colourGroupClient;
    @Resource
    private ReportReceiveLogClient receiveLogClient;

    @Autowired
    public SupermarketServiceImpl(SupermarketBiz biz, SupermarketCarBiz carBiz, SupermarketRegionBiz regionBiz, SupermarketLocationBiz locationBiz, SupermarketDetailBiz detailBiz,
                                  SupermarketStockBiz stockBiz, InstructFormPrintBiz instructFormPrintBiz, CropInstructFormBiz cropInstructFormBiz, BedDetailBiz bedDetailBiz, InstructFormMarkerPropBiz instructFormMarkerPropBiz, InstructFormPrintExtractBiz printExtractBiz) {
        this.carBiz = carBiz;
        this.biz = biz;
        this.regionBiz = regionBiz;
        this.locationBiz = locationBiz;
        this.detailBiz = detailBiz;
        this.stockBiz = stockBiz;
        this.instructFormPrintBiz = instructFormPrintBiz;
        this.cropInstructFormBiz = cropInstructFormBiz;
        this.bedDetailBiz = bedDetailBiz;
        this.instructFormMarkerPropBiz = instructFormMarkerPropBiz;
        this.printExtractBiz = printExtractBiz;
    }

    /**
     * 批量新增信息
     *
     * @param addDtos 批量新增信息
     * @return 批量新增信息
     */
    @Override
    public List<SupermarketMsgGetVo> batchAdd(List<CropSupermarketAddDto> addDtos) {

        if (CollUtil.isEmpty(addDtos)){
            return null;
        }

        List<SupermarketMsgGetVo> supermarketMsgGetVos = new ArrayList<>();
        List<CropSupermarketAddDto> addDtoList = new ArrayList<>();
        List<Supermarket> updateDtoList = new ArrayList<>();
        List<CropSupermarketDetailAddDto> addDetailDtoList = new ArrayList<>();
        List<SupermarketStockAddDto> stockDtoList = new ArrayList<>();

        // 1.根据裁片车编号查询裁片车信息
        CropSupermarketAddDto addDto = addDtos.get(0);
        CropSupermarketCarQueryDto carQueryDto = CropSupermarketCarQueryDto.builder()
                .carCode(addDto.getCarCode())
                .carStatus(Boolean.TRUE)
                .build();
        SupermarketCar supermarketCar = carBiz.queryByModel(carQueryDto);

        if (!Optional.ofNullable(supermarketCar).isPresent()) {
            throw new ServiceException("裁片车信息不存在");
        }

        // 2.更新裁片车相应位置
        supermarketCar.setLocationId(addDto.getLocationId());
        carBiz.updateById(supermarketCar);

        //查询裁片数据
        List<String> instructFormPrintIdList = addDtos.stream().map(CropSupermarketAddDto::getInstructFormPrintId).toList();
        List<Supermarket> supermarkets = biz.queryList(CropSupermarketQueryDto.builder().instructFormPrintIdList(instructFormPrintIdList).build());
        Map<String, Supermarket> supermarketMap = supermarkets.stream().collect(Collectors.toMap(Supermarket::getInstructFormPrintId,
                Function.identity(),(k1,k2)-> k1));


        //查询菲票数据
        Map<String, InstructFormPrint> instructFormPrintMap = getStringInstructFormPrintMap(instructFormPrintIdList);

        //查询款式
        Map<String, ModelViewDto> modelViewDtoMap = getStringModelViewDtoMap(supermarkets);



        List<CropSupermarketAddDto> supermarketAddDtos = new ArrayList<>();
        // 3.处理裁片出入库逻辑
        for (CropSupermarketAddDto cropSupermarketAddDto : addDtos) {
            String errMsg = null;

            // 封装裁片入库明细
            CropSupermarketDetailAddDto detailAddDto = CropSupermarketDetailAddDto.builder()
                    .supermarketId(IdUtil.getSnowflakeNextIdStr())
                    .number(cropSupermarketAddDto.getNumber())
                    .inOutType(SupermarketInOutType.IN.getCode())
                    .modelCode(cropSupermarketAddDto.getModelCode())
                    .styleClassifyName(cropSupermarketAddDto.getStyleClassifyName())
                    .regName(cropSupermarketAddDto.getRegName())
                    .build();
            // 封装裁片库存信息
            SupermarketStockAddDto stockAddDto = SupermarketStockAddDto.builder()
                    .modelPartId(cropSupermarketAddDto.getModelPartId())
                    .modelPartCode(cropSupermarketAddDto.getModelPartCode())
                    .modelPartName(cropSupermarketAddDto.getModelPartName())
                    .modelId(cropSupermarketAddDto.getModelId())
                    .modelCode(cropSupermarketAddDto.getModelCode())
                    .partCode(cropSupermarketAddDto.getPartCode())
                    .materialCode(cropSupermarketAddDto.getMaterialCode())
                    .materialName(cropSupermarketAddDto.getMaterialName())
                    .styleClassifyName(cropSupermarketAddDto.getStyleClassifyName())
                    .number(cropSupermarketAddDto.getNumber())
                    .build();

            //处理裁片库存填充数据(新逻辑)
            handleAssembleSupermarketStock(instructFormPrintMap, cropSupermarketAddDto.getInstructFormPrintId(), stockAddDto,detailAddDto, modelViewDtoMap);

            // 赋值裁片车信息
            cropSupermarketAddDto.setCarId(supermarketCar.getId());
            cropSupermarketAddDto.setCarType(supermarketCar.getCarType());

            //最新入库时间
            cropSupermarketAddDto.setInNumber(cropSupermarketAddDto.getNumber());
            cropSupermarketAddDto.setInCreateTime(LocalDateTime.now());

            Supermarket supermarket = supermarketMap.get(cropSupermarketAddDto.getInstructFormPrintId());

            if (Objects.isNull(supermarket)) {

                //新增裁片超市库存
                supermarketAddDtos.add(cropSupermarketAddDto);

                String cropSupermarketAddDtoId = IdUtil.getSnowflakeNextIdStr();
                cropSupermarketAddDto.setId(cropSupermarketAddDtoId);

                detailAddDto.setSupermarketId(cropSupermarketAddDtoId);
                addDetailDtoList.add(detailAddDto);

                stockDtoList.add(stockAddDto);
                continue;
            }
            detailAddDto.setSupermarketId(supermarket.getId());

            // 匹配异常业务逻辑提示(大于0:不可重复入库;小于等于0:更新入库数量)
            if (supermarket.getNumber() > 0) {
                errMsg = "裁片不可重复入库!";
            } else {
                supermarket.setNumber(cropSupermarketAddDto.getNumber());
                updateDtoList.add(supermarket);

                addDetailDtoList.add(detailAddDto);

                stockDtoList.add(stockAddDto);

                continue;
            }

            // 封装对应的业务异常消息
            addSupermarketMsg(cropSupermarketAddDto, errMsg, supermarketMsgGetVos);
        }


        // 4.批量裁片入库操作(二次入库走更新)
        Boolean flag = Boolean.TRUE;

        initBatchSave(supermarketAddDtos, flag, supermarketMsgGetVos, addDtoList, updateDtoList, addDetailDtoList, stockDtoList);

        return supermarketMsgGetVos;
    }

    private void initBatchSave(List<CropSupermarketAddDto> addDtos, Boolean flag, List<SupermarketMsgGetVo> supermarketMsgGetVos, List<CropSupermarketAddDto> addDtoList, List<Supermarket> updateDtoList, List<CropSupermarketDetailAddDto> addDetailDtoList, List<SupermarketStockAddDto> stockDtoList) {
        if (CollUtil.isNotEmpty(addDtos) && flag){
            flag = biz.batchAdd(addDtos);
        }

        if (CollUtil.isEmpty(supermarketMsgGetVos) && CollUtil.isNotEmpty(addDtoList) && flag) {
            flag = biz.batchAdd(addDtoList);
        }

        if (CollUtil.isEmpty(supermarketMsgGetVos) && CollUtil.isNotEmpty(updateDtoList) && flag) {
            flag = biz.batchUpdateIntNumber(updateDtoList);
        }

        // 5.批量新增裁片入库明细
        if (CollUtil.isEmpty(supermarketMsgGetVos) && CollUtil.isNotEmpty(addDetailDtoList) && flag) {
            flag = detailBiz.batchAdd(addDetailDtoList);
        }

        // 6.批量处理裁片库存信息
        if (CollUtil.isEmpty(supermarketMsgGetVos) && CollUtil.isNotEmpty(stockDtoList) && flag) {
            changeSupermarketStock(stockDtoList, SupermarketInOutType.IN.getCode());
        }
    }

    private static void addSupermarketMsg(CropSupermarketAddDto cropSupermarketAddDto, String errMsg, List<SupermarketMsgGetVo> supermarketMsgGetVos) {
        if (StrUtil.isNotBlank(errMsg)) {
            SupermarketMsgGetVo msgGetVo = SupermarketMsgGetVo.builder()
                    .instructFormPrintId(cropSupermarketAddDto.getInstructFormPrintId())
                    .content(errMsg)
                    .build();

            supermarketMsgGetVos.add(msgGetVo);
        }
    }


    /**
     * 裁片批量出库
     *
     * @param modifyDtos 批量更新信息
     * @return 批量更新信息
     */
    @Override
    public List<SupermarketMsgGetVo> batchUpdate(List<CropSupermarketModifyDto> modifyDtos) {
        List<SupermarketMsgGetVo> supermarketMsgGetVos = new ArrayList<>();
        List<CropSupermarketModifyDto> modifyDtoList = new ArrayList<>();
        List<CropSupermarketDetailAddDto> addDetailDtoList = new ArrayList<>();
        List<SupermarketStockAddDto> stockDtoList = new ArrayList<>();

        //查询裁片数据
        List<String> instructFormPrintIdList = modifyDtos.stream().map(CropSupermarketModifyDto::getInstructFormPrintId).toList();
        List<Supermarket> supermarkets = biz.queryList(CropSupermarketQueryDto.builder().instructFormPrintIdList(instructFormPrintIdList).build());
        Map<String, Supermarket> supermarketMap = supermarkets.stream().collect(Collectors.toMap(Supermarket::getInstructFormPrintId, Function.identity(),(k1,k2)-> k1));

        //查询菲票数据
        Map<String, InstructFormPrint> instructFormPrintMap = getStringInstructFormPrintMap(instructFormPrintIdList);

        //查询款式
        Map<String, ModelViewDto> modelViewDtoMap = getStringModelViewDtoMap(supermarkets);


        // 1.判断裁片出库业务异常逻辑
        for (CropSupermarketModifyDto modifyDto : modifyDtos) {
            String errMsg = null;

            // 查询对应的裁片信息
//            CropSupermarketQueryDto queryDto = CropSupermarketQueryDto.builder()
//                    .eqInstructFormPrintId(modifyDto.getInstructFormPrintId())
//                    .build();

//            Supermarket supermarket = biz.queryByModel(queryDto);
            Supermarket supermarket = supermarketMap.get(modifyDto.getInstructFormPrintId());

            errMsg = checkGetErrMsg(modifyDto, supermarket, errMsg);

            // 封装对应的业务异常消息
            if (StrUtil.isNotBlank(errMsg)) {
                SupermarketMsgGetVo msgGetVo = SupermarketMsgGetVo.builder()
                        .instructFormPrintId(modifyDto.getInstructFormPrintId())
                        .content(errMsg)
                        .build();

                supermarketMsgGetVos.add(msgGetVo);

                continue;
            }
            // 封装裁片出库明细
            CropSupermarketDetailAddDto detailAddDto = CropSupermarketDetailAddDto.builder()
                    .supermarketId(supermarket.getId())
                    .number(modifyDto.getNumber())
                    .inOutType(SupermarketInOutType.OUT.getCode())
                    .modelCode(supermarket.getModelCode())
                    .styleClassifyName(supermarket.getStyleClassifyName())
                    .regName(supermarket.getRegName())
                    .build();

            addDetailDtoList.add(detailAddDto);

            // 如果不存在业务异常逻辑,裁片库存相减
            modifyDto.setNumber(supermarket.getNumber() - modifyDto.getNumber());

            //裁片总出库数据
            if (supermarket.getOutNumber() == null){
                modifyDto.setOutNumber(modifyDto.getNumber());
            }else{
                modifyDto.setOutNumber(supermarket.getOutNumber() + modifyDto.getNumber());
            }
            //最新出库时间
            if (modifyDto.getOutCreateTime() == null){
                modifyDto.setOutCreateTime(LocalDateTime.now());
            }
            if (modifyDto.getOutCreateName() == null){
                modifyDto.setOutCreateName(LoginHelper.getNickname());
            }

            modifyDtoList.add(modifyDto);

            // 封装裁片库存信息(出库件数设置为负数)
            SupermarketStockAddDto stockAddDto = SupermarketStockAddDto.builder()
                    .modelPartId(supermarket.getModelPartId())
                    .modelPartCode(supermarket.getModelPartCode())
                    .modelPartName(supermarket.getModelPartName())
                    .modelId(supermarket.getModelId())
                    .modelCode(supermarket.getModelCode())
                    .partCode(supermarket.getPartCode())
                    .materialCode(supermarket.getMaterialCode())
                    .materialName(supermarket.getMaterialName())
                    .styleClassifyName(supermarket.getStyleClassifyName())
                    .number(modifyDto.getNumber())
                    .build();
            
            //处理裁片库存填充数据(新逻辑)
            String instructFormPrintId = modifyDto.getInstructFormPrintId();
            handleAssembleSupermarketStock(instructFormPrintMap, instructFormPrintId, stockAddDto, detailAddDto,modelViewDtoMap);

            stockDtoList.add(stockAddDto);
        }

        //批量处理裁片超市数据
        handleBatchAddSupermarket(supermarketMsgGetVos, modifyDtoList, addDetailDtoList, stockDtoList);

        return supermarketMsgGetVos;
    }

    private void handleBatchAddSupermarket(List<SupermarketMsgGetVo> supermarketMsgGetVos, List<CropSupermarketModifyDto> modifyDtoList, List<CropSupermarketDetailAddDto> addDetailDtoList, List<SupermarketStockAddDto> stockDtoList) {
        // 2.批量操作出库逻辑
        Boolean flag = Boolean.TRUE;
        if (CollUtil.isEmpty(supermarketMsgGetVos)) {
            flag = biz.batchUpdate(modifyDtoList);
        }

        // 3.批量新增裁片入库明细
        if (CollUtil.isEmpty(supermarketMsgGetVos) && CollUtil.isNotEmpty(addDetailDtoList) && flag) {
            flag = detailBiz.batchAdd(addDetailDtoList);
        }

        // 4.批量处理裁片库存信息
        if (CollUtil.isEmpty(supermarketMsgGetVos) && CollUtil.isNotEmpty(stockDtoList) && flag) {
            changeSupermarketStock(stockDtoList, SupermarketInOutType.OUT.getCode());
        }
    }

    private static String checkGetErrMsg(CropSupermarketModifyDto modifyDto, Supermarket supermarket, String errMsg) {
        if (Objects.isNull(supermarket)) {
            errMsg = "裁片未入库,不可出库!";
        } else if (supermarket.getNumber() <= 0) {
            errMsg = "裁片不可重复出库!";
        } else if (modifyDto.getNumber() > supermarket.getNumber()) {
            errMsg = "裁片出库数量不可大于余库量!";
        }
        return errMsg;
    }

    private static void handleAssembleSupermarketStock(Map<String, InstructFormPrint> instructFormPrintMap, String instructFormPrintId, SupermarketStockAddDto stockAddDto,CropSupermarketDetailAddDto detailAddDto, Map<String, ModelViewDto> modelViewDtoMap) {
        InstructFormPrint instructFormPrint = instructFormPrintMap.get(instructFormPrintId);
        if (instructFormPrint != null && StrUtil.isNotBlank(instructFormPrint.getCropInstructFormMarkerPropId())){
            stockAddDto.setCountryCode(instructFormPrint.getCountryCodeJoint());
            stockAddDto.setCountryName(instructFormPrint.getCountry());
            stockAddDto.setColour(instructFormPrint.getColor());
            stockAddDto.setArticleNo(instructFormPrint.getArticleNo());
            stockAddDto.setMeasures(instructFormPrint.getMeasures());

            detailAddDto.setModelCode(instructFormPrint.getModelCode());
            detailAddDto.setArticleNo(instructFormPrint.getArticleNo());
            detailAddDto.setColor(instructFormPrint.getColor());
            detailAddDto.setPartCode(instructFormPrint.getPartCode());
            detailAddDto.setCountryId(instructFormPrint.getCountryIdJoint());
            detailAddDto.setCountryName(instructFormPrint.getCountry());
            detailAddDto.setMeasures(instructFormPrint.getMeasures());

            ModelViewDto modelViewDto = modelViewDtoMap.get(stockAddDto.getModelId());
            if (modelViewDto != null){
                stockAddDto.setQuarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode());
                stockAddDto.setBrandId(modelViewDto.getBrandId());

                detailAddDto.setBrandId(modelViewDto.getBrandId());
                detailAddDto.setQuarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode());
            }
        }
    }

    private Map<String, ModelViewDto> getStringModelViewDtoMap(List<Supermarket> supermarkets) {
        Map<String, ModelViewDto> modelViewDtoMap;
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(supermarkets.stream().map(Supermarket::getModelId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(modelViewDtos)){
            modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }else {
            modelViewDtoMap = new HashMap<>();
        }
        return modelViewDtoMap;
    }

    private Map<String, InstructFormPrint> getStringInstructFormPrintMap(List<String> instructFormPrintIdList) {
        Map<String, InstructFormPrint> instructFormPrintMap;
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().idList(instructFormPrintIdList).build());
        if (CollUtil.isNotEmpty(instructFormPrints)){
            instructFormPrintMap = instructFormPrints.stream().collect(Collectors.toMap(InstructFormPrint::getId, Function.identity()));
        }else {
            instructFormPrintMap = new HashMap<>();
        }
        return instructFormPrintMap;
    }

    /**
     * 变更裁片库存量
     *
     * @param stockDtoList 数据vo
     * @param inOutType    出入库类型
     * @return 更新结果
     */
    private Boolean changeSupermarketStock(List<SupermarketStockAddDto> stockDtoList, Integer inOutType) {
        //裁片库存按照尺码保存
        stockDtoList.forEach(f -> {
            f.setMeasures(f.getMeasures() == null ? "" : f.getMeasures());
            f.setCountryName(f.getCountryName() == null ? "" : f.getCountryName());
        });

        List<SupermarketStockAddDto> addStockDtoList = new ArrayList<>();
        List<SupermarketStockModifyDto> updateStockDtoList = new ArrayList<>();

        //获取处理历史裁片库存信息 （partId+measuers+materialCode）
        Map<String, List<SupermarketStock>> supermarketStockGroup = getHandleHistoryStockListMap(stockDtoList);

        //将裁片入库库存进行保存处理(新逻辑按照 裁片+尺码+国家组合,老逻辑因为是用空字符串不影响)
        Map<String, List<SupermarketStockAddDto>> modelPartIdGroup = stockDtoList
                .stream()
                .map(f -> {
                    if (StrUtil.isBlank(f.getMaterialCode())){
                        f.setMaterialCode("");
                    }
                    return f;
                })
                .collect(Collectors.groupingBy(s -> s.getModelPartId()
                        + "-" +s.getMeasures()
                        + "-" + s.getCountryName()
                        + "-" + s.getMaterialCode()));


        for (Map.Entry<String, List<SupermarketStockAddDto>> listEntry : modelPartIdGroup.entrySet()) {

            SupermarketStockAddDto supermarketStockAddDto = listEntry.getValue().get(0);
            supermarketStockAddDto.setNumber(listEntry.getValue().stream().mapToInt(SupermarketStockAddDto::getNumber).sum());

            List<SupermarketStock> supermarketStockList = supermarketStockGroup.get(listEntry.getKey());
            if (CollUtil.isNotEmpty(supermarketStockList)){

                //如果只有一条数据不需要考虑老数据(直接取当前裁片第一条数据即可)
                SupermarketStock supermarketStock = supermarketStockList.iterator().next();
                SupermarketStockModifyDto modifyDto = SupermarketStockMapper.INSTANCE.modifyEntity2Dto(supermarketStock);
                //修改库存数据
                modifyDto.setNumber(supermarketStock.getNumber() + supermarketStockAddDto.getNumber());

                if (Objects.equals(inOutType, SupermarketInOutType.IN.getCode())){
                    //入库修改新增库存
                    //修改库存数据
                    modifyDto.setNumber(supermarketStock.getNumber() + supermarketStockAddDto.getNumber());
                }else if (Objects.equals(inOutType, SupermarketInOutType.OUT.getCode())){
                    //出库修改新增库存
                    //修改库存数据
                    modifyDto.setNumber(supermarketStock.getNumber() - supermarketStockAddDto.getNumber());
                }
                updateStockDtoList.add(modifyDto);

//
//                //兼容老数据
//                if (supermarketStockList.size() > 1){
//                    //已保存多条库存数(老数据)  多条库存数据,兼容老的数据，一对一校验处理
//                    List<SupermarketStockAddDto> stockAddDtos = listEntry.getValue();
//
//                    for (SupermarketStockAddDto oldAddDto : stockAddDtos) {
//                        //过滤比对(取第一条数据)
//                        Optional<SupermarketStock> stockOptional = supermarketStockList.stream().filter(f ->
//                                f.getNumber().equals(oldAddDto.getNumber()) && f.getPartCode().equals(oldAddDto.getPartCode())).findFirst();
//                        //如果数量款式之类、数量之类都对比完全，则修改对应的数据
//                        if (stockOptional.isPresent()){
//                            SupermarketStock supermarketStock = stockOptional.get();
//                            SupermarketStockModifyDto modifyDto = SupermarketStockMapper.INSTANCE.modifyEntity2Dto(supermarketStock);
//
//                            modifyDto.setNumber(supermarketStock.getNumber() + oldAddDto.getNumber());
//                            updateStockDtoList.add(modifyDto);
//
//                            //注：删除这已经更新的数据是因为  裁片下面多个包可能会存在几条一样的数据.如果不删除这一条数据,则多个包进来 永远都是取的第一条一样的数据
//                            supermarketStockList.remove(supermarketStock);
//                        }
//                    }
//
//                }else {
//
//                    //如果只有一条数据不需要考虑老数据(直接取当前裁片第一条数据即可)
//                    SupermarketStock supermarketStock = supermarketStockList.iterator().next();
//                    SupermarketStockModifyDto modifyDto = SupermarketStockMapper.INSTANCE.modifyEntity2Dto(supermarketStock);
//                    //修改库存数据
//                    modifyDto.setNumber(supermarketStock.getNumber() + supermarketStockAddDto.getNumber());
//                    updateStockDtoList.add(modifyDto);
//                }

            }else if (Objects.equals(inOutType, SupermarketInOutType.IN.getCode())) {
                //直接新增入库数据
                addStockDtoList.add(supermarketStockAddDto);
            }
        }

        // 批量处理裁片库存信息
        Boolean flag = Boolean.TRUE;
        if (CollUtil.isNotEmpty(addStockDtoList)) {
            flag = stockBiz.batchAdd(addStockDtoList);
        }

        if (CollUtil.isNotEmpty(updateStockDtoList)) {
            flag = stockBiz.batchUpdate(updateStockDtoList);
        }

        return flag;
    }

    private Map<String, List<SupermarketStock>> getHandleHistoryStockListMap(List<SupermarketStockAddDto> stockDtoList) {
        //注：按理来说应该是一个裁片对应的一个总的数量，多个裁片的数量应该是汇总在一条数据的
        List<String> modelPartIdList = stockDtoList.stream().map(SupermarketStockAddDto::getModelPartId).distinct().toList();
        List<String> measuresList = stockDtoList.stream().map(SupermarketStockAddDto::getMeasures).distinct().toList();
        List<SupermarketStock> supermarketStocks = stockBiz.queryList(SupermarketStockQueryDto.builder().measures(stockDtoList.get(0).getMeasures()).measuresList(measuresList).modelPartIdList(modelPartIdList).build());
        Map<String, List<SupermarketStock>> supermarketStockGroup;
        if (CollUtil.isNotEmpty(supermarketStocks)){
            supermarketStockGroup = supermarketStocks.stream().collect(Collectors.groupingBy(s->s.getModelPartId() + "-" + s.getMeasures() + "-" + s.getCountryName() + "-"+s.getMaterialCode()));
        }else {
            supermarketStockGroup = new HashMap<>();
        }
        return supermarketStockGroup;
    }

    /**
     * 裁片超市批量移库
     *
     * @param modifyDtos 更新vo
     * @return 更新结果
     */
    @Override
    public Boolean batchMove(List<CropSupermarketModifyDto> modifyDtos) {
        // 1.根据裁片车编号查询裁片车信息
        CropSupermarketModifyDto modifyDto = modifyDtos.get(0);
        CropSupermarketCarQueryDto carQueryDto = CropSupermarketCarQueryDto.builder().carCode(modifyDto.getCarCode())
                .carStatus(Boolean.TRUE).build();
        SupermarketCar supermarketCar = carBiz.queryByModel(carQueryDto);

        if (Objects.isNull(supermarketCar)) {
            throw new ServiceException("裁片车信息不存在");
        }

        // 2.批量保存裁片移库信息
        for (CropSupermarketModifyDto ModifyDto : modifyDtos) {
            ModifyDto.setCarId(supermarketCar.getId());
            ModifyDto.setCarType(supermarketCar.getCarType());
        }

        List<String> supermarketIdList = modifyDtos.stream().map(CropSupermarketModifyDto::getId).toList();
        List<Supermarket> supermarkets = biz.queryList(CropSupermarketQueryDto.builder().idList(supermarketIdList).build());
        supermarkets.forEach(f -> {
            if (f.getNumber() <= 0){
                throw new ServiceException("裁片已出库,不可移库");
            }
        });
        Boolean updateFlg = biz.batchUpdate(modifyDtos);

        // 3、更新裁片车相应位置
        supermarketCar.setLocationId(modifyDto.getLocationId());
        carBiz.updateById(supermarketCar);

        return updateFlg;
    }


    /**
     * @describe 1、根据菲票id获取该床次
     * 2、通过床次在裁剪指令床次表下获取当前正在裁剪的裁剪指令单主键
     * 3、通过裁剪指令单主键去crop_instruct_form_print 获取此顺序号所有款式部位
     * 4、计算已入库的部位、未入库部位的个数
     * @author sxm
     * @date 2024/3/5 16:46
     **/
    @Override
    public RestResult<String> getInLibPartInfo(String instructFormPrintId) {
        //1、根据菲票id获取该床次
        InstructFormPrint item = instructFormPrintBiz.queryById(instructFormPrintId);
        if (item == null) {
            throw new ServiceException("未获取到该菲票信息");
//            return RestResult.success("未获取到该菲票信息");
        }
        Supermarket supermarket = biz.queryByModel(CropSupermarketQueryDto.builder().instructFormPrintId(instructFormPrintId).build());
        if (ObjectUtil.isNotEmpty(supermarket) && supermarket.getNumber() > 0){
            throw new ServiceException("当前扫码已入库,不可重复入库");
        }


        // 2、通过床次在裁剪指令床次表下获取当前正在裁剪的裁剪指令单主键
//        LocalDateTime now = LocalDateTime.now();
//        List<BedDetail> bedDetailList = bedDetailBiz.queryList(BedDetailQueryDto.builder().bedNum(item.getBedNumber()).startCropTime(now).endCropTime(now).build());
        List<BedDetail> bedDetailList = bedDetailBiz.queryList(BedDetailQueryDto.builder().bedNum(item.getBedNumber()).instructFormId(item.getInstructFormId()).build());
        if (CollUtil.isEmpty(bedDetailList)) {
            throw new ServiceException("未获取到该裁床正在裁剪的信息");
//            return RestResult.success("未获取到该裁床正在裁剪的信息");
        }
        List<String> instructFormIdList = bedDetailList.stream().map(BedDetail::getInstructFormId).distinct().collect(Collectors.toList());

        // 3、通过裁剪指令单主键去crop_instruct_form_print 获取此顺序号所有款式部位
        InstructFormPrintQueryDto build = InstructFormPrintQueryDto.builder()
                .instructFormIdList(instructFormIdList)
                .nextId(item.getNextId()).build();
        //2、获取该顺序号下所有款式部件信息
        List<InstructFormPrint> instructFormPrintList = instructFormPrintBiz.queryList(build);
        List<String> instructFormPrintIdList = instructFormPrintList.stream().map(InstructFormPrint::getId).collect(Collectors.toList());
        List<String> printModelPartIdList = instructFormPrintList.stream().map(InstructFormPrint::getModelPartId).distinct().collect(Collectors.toList());

        //3、查询裁片超市入库信息
        List<Supermarket> supermarketList = biz.queryList(CropSupermarketQueryDto.builder().instructFormPrintIdList(instructFormPrintIdList).build());
        if (CollUtil.isEmpty(supermarketList)) {
            return RestResult.success("已入库部件:0个,剩余入库部件:" + printModelPartIdList.size() + "个");
        }
        List<String> inLibModelPartCodeList = supermarketList.stream().map(Supermarket::getModelPartId).distinct().collect(Collectors.toList());
        return RestResult.success("已入库部件:" + inLibModelPartCodeList.size() + "个,剩余入库部件:" + (printModelPartIdList.size() - inLibModelPartCodeList.size()) + "个");
    }

    /**
     * 查询列表
     * @param querySupermarketDto
     * @return
     */
    @Override
    public List<CropSupermarketViewDto> queryList(CropSupermarketQueryDto querySupermarketDto) {
        //校验是否入库
        handleSupermarketQueryDto(querySupermarketDto);

        List<Supermarket> supermarkets = biz.queryList(querySupermarketDto);
        if (CollUtil.isEmpty(supermarkets)){
            return null;
        }

        //注:裁片入
        //菲票
        List<String> instructFormPrintIdList = supermarkets.stream().map(Supermarket::getInstructFormPrintId).toList();
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().idList(instructFormPrintIdList).build());
        Map<String, InstructFormPrint> instructFormPrintMap = instructFormPrints.stream().collect(Collectors.toMap(InstructFormPrint::getId, Function.identity()));

        //裁剪任务
        List<String> instructFormIdList = instructFormPrints.stream().map(InstructFormPrint::getInstructFormId).distinct().toList();
        List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(instructFormIdList).build());
        Map<String, CropInstructForm> instructFormMap = cropInstructFormList.stream().collect(Collectors.toMap(CropInstructForm::getId, Function.identity()));


        List<CropSupermarketViewDto> list2ViewDtoList = SupermarketMapper.INSTANCE.entityList2ViewDtoList(supermarkets);



        //数据处理
        list2ViewDtoList.forEach(f ->{
            //反查任务id,颜色
            InstructFormPrint instructFormPrint = instructFormPrintMap.get(f.getInstructFormPrintId());
            if (instructFormPrint != null){
                if (StrUtil.isNotBlank(instructFormPrint.getInstructFormId()) && instructFormMap.containsKey(instructFormPrint.getInstructFormId())){
                    CropInstructForm instructForm = instructFormMap.get(instructFormPrint.getInstructFormId());
                    f.setFlowingId(instructForm.getFlowingId());
                    f.setItemColour(instructForm.getItemColour());
                }
                f.setCustomerName(instructFormPrint.getCustomerName());
            }
        });

        return list2ViewDtoList;
    }

    private void handleSupermarketQueryDto(CropSupermarketQueryDto querySupermarketDto) {
        if (StrUtil.isNotBlank(querySupermarketDto.getInstructFormPrintId())){

            InstructFormPrint instructFormPrint = instructFormPrintBiz.queryById(querySupermarketDto.getInstructFormPrintId());
            if (ObjectUtil.isEmpty(instructFormPrint)){
                throw new ServiceException("当前菲票不存在");
            }
            if (instructFormPrint.getPrintType().equals(CropPrintType.MAX.getValue())){
                throw new ServiceException("不支持大包码扫码");
            }



            if (StrUtil.isNotBlank(instructFormPrint.getCropInstructFormMarkerPropId())){
//                if (instructFormPrint.getPrintType().equals(CropPrintType.MIN.getValue())){
//                    querySupermarketDto.setInstructFormPrintId(instructFormPrint.getParentId());
//                }

                //可以扫描大包码/小包码，带出同裁剪任务、同床次、同部位下的其他包次信息；展示形式为大包码
                InstructFormPrintQueryDto instructFormPrintQueryDto = InstructFormPrintQueryDto.builder().build();
                instructFormPrintQueryDto.setCropInstructFormMarkerPropId(instructFormPrint.getCropInstructFormMarkerPropId());
                instructFormPrintQueryDto.setBedNumber(instructFormPrint.getBedNumber());
                instructFormPrintQueryDto.setPrintType(CropPrintType.CLOTH_PRINT.getValue());
                instructFormPrintQueryDto.setModelPartId(instructFormPrint.getModelPartId());

                //查询对应的条件的大包数据
                List<InstructFormPrint> formPrints = instructFormPrintBiz.queryList(instructFormPrintQueryDto);
                List<String> instructFormPrintIdList = formPrints.stream().map(InstructFormPrint::getId).toList();
                querySupermarketDto.setInstructFormPrintIdList(instructFormPrintIdList);
                querySupermarketDto.setInstructFormPrintId(null);

            }else {
                //扫码任意一小包码/卷包时，自动带出该小包码对应同任务ID、同床次、同顺序号、下的其他包次信息。
                //裁片收发，扫码小包，带出对应批次下面的匹配数据
                InstructFormPrintQueryDto instructFormPrintQueryDto = InstructFormPrintQueryDto.builder().build();
                instructFormPrintQueryDto.setInstructFormId(instructFormPrint.getInstructFormId());
                instructFormPrintQueryDto.setBedNumber(instructFormPrint.getBedNumber());
                instructFormPrintQueryDto.setNextId(instructFormPrint.getNextId());
                instructFormPrintQueryDto.setPrintType(instructFormPrint.getPrintType());

                List<InstructFormPrint> formPrints = instructFormPrintBiz.queryList(instructFormPrintQueryDto);
                List<String> instructFormPrintIdList = formPrints.stream().map(InstructFormPrint::getId).toList();
                querySupermarketDto.setInstructFormPrintIdList(instructFormPrintIdList);

                querySupermarketDto.setInstructFormPrintId(null);
                //需要设置大于0,不扫已出库的数据
                querySupermarketDto.setGtNumber(0);
            }

        }
    }

    /**
     * 裁片超市扫码校验是否已扫或者已出库
     * @param cropSupermarketAddDto
     * @return
     */
    @Override
    public String check(CropSupermarketAddDto cropSupermarketAddDto) {
        if (cropSupermarketAddDto.getScanType() == null){
            return "裁片出入库扫码类型未传";
        }

        //裁片入库
        if (cropSupermarketAddDto.getScanType() == 1){
            Supermarket supermarket = biz.queryByModel(CropSupermarketQueryDto.builder().instructFormPrintId(cropSupermarketAddDto.getInstructFormPrintId()).build());
            if (ObjectUtil.isNotEmpty(supermarket) && supermarket.getNumber() > 0){
                return "当前扫码已入库,不可重复入库";
            }
        }else {
            Supermarket supermarket = biz.queryByModel(CropSupermarketQueryDto.builder().instructFormPrintId(cropSupermarketAddDto.getInstructFormPrintId()).build());
            if (supermarket != null && supermarket.getNumber() <= 0 ){
                return "当前裁片已出库,不可重复出库";
            }
        }

        return "查询成功";
    }

    /**
     * 查询裁片出入库列表
     * @param queryDto
     * @return
     */
    @Override
    public PageInfo<CropSupermarketViewDto> queryInOutPushPage(CropSupermarketQueryDto queryDto) {

        return biz.querySupermarketPage(queryDto);
    }

    /**
     * 获取裁片出入库列表
     * @param queryDto
     * @return
     */
    @Override
    public List<CropSupermarketViewDto> queryInOutPushList(CropSupermarketQueryDto queryDto) {

        List<Supermarket> supermarketList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(supermarketList)){
            return null;
        }
        return SupermarketMapper.INSTANCE.entityList2ViewDtoList(supermarketList);
    }

    /**
     * 批量新增裁片超市，库存
     * @param cropSupermarketAddDtos
     * @return
     */
    @Override
    public Boolean batchAddStore(List<CropSupermarketAddDto> cropSupermarketAddDtos) {

        //按照款式分组
        Map<String, List<CropSupermarketAddDto>> modelIdGroup = cropSupermarketAddDtos
                .stream()
                .collect(Collectors.groupingBy(CropSupermarketAddDto::getModelId));
        //过滤需要保存的菲票
        List<InstructFormPrint> printArrayList = new ArrayList<>();
        modelIdGroup.forEach((modelId, addDtos) -> {
            //查询对应的菲票数据出来
            InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto
                    .builder()
                    .modelId(modelId)
                    .cropInstructFormBedIdList(addDtos.stream().map(CropSupermarketAddDto::getCropInstructFormBedId).toList())
                    .printType(CropPrintType.CLOTH_PRINT.getValue())
                    .build();
            List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(printQueryDto);
            if (CollUtil.isNotEmpty(instructFormPrints)){
                Map<String, List<InstructFormPrint>> printGroup = instructFormPrints.stream().collect(Collectors.groupingBy(g -> g.getCropInstructFormBedId() + "," + g.getMeasures() + "," + g.getMeasuresSort()));
                addDtos.forEach(addDto ->{
                    List<InstructFormPrint> printList = printGroup.get(addDto.getCropInstructFormBedId() + "," + addDto.getMeasures() + "," + addDto.getMeasuresSort());
                    if (CollUtil.isNotEmpty(printList)){
                        printList.stream()
                                .collect(Collectors.groupingBy(InstructFormPrint::getModelPartId))
                                .forEach((modelPartId, partPrintList) ->{
                            printArrayList.add(partPrintList.get(0));
                        });
                    }
                });
            }
        });

        //查询裁剪任务单
        List<InstructFormMarkerProp> instructFormMarkerProps = instructFormMarkerPropBiz.queryList(InstructFormMarkerPropQueryDto.builder().idList(printArrayList.stream().map(InstructFormPrint::getCropInstructFormMarkerPropId).distinct().toList()).build());
        if (CollUtil.isEmpty(instructFormMarkerProps)){
            throw new ServiceException("未找到对应的菲票裁剪任务单数据");
        }
        Map<String, InstructFormMarkerProp> instructFormMarkerPropMap = instructFormMarkerProps.stream().collect(Collectors.toMap(InstructFormMarkerProp::getId, Function.identity()));

        //查询虚拟区、虚拟库位、虚拟车
        SupermarketRegion region = regionBiz.queryByModel(CropSupermarketRegionQueryDto.builder().regName("虚拟区").build());
        SupermarketLocation location = locationBiz.queryByModel(CropSupermarketLocationQueryDto.builder().eqLocationName("虚拟库位").build());
        SupermarketCar supermarketCar = carBiz.queryByModel(CropSupermarketCarQueryDto.builder().carCode("虚拟车").build());
        if (region == null || location == null || supermarketCar == null){
            throw new ServiceException("编号报工请先维护虚拟区、虚拟库位、虚拟车");
        }
        //todo 外发不入库处理 待定

        //组装裁片超市
        //组装裁片超市详情
        List<CropSupermarketAddDto> supermarketAddDtos = new ArrayList<>();
        //处理新增数据
        printArrayList.forEach(print ->{
            InstructFormMarkerProp markerProp = instructFormMarkerPropMap.get(print.getCropInstructFormMarkerPropId());

            supermarketAddDtos.add(CropSupermarketAddDto
                    .builder()
                    .regId(region.getId())
                    .regName(region.getRegName())
                    .locationId(location.getId())
                    .locationName(location.getLocationName())
                    .carId(supermarketCar.getId())
                    .carCode(supermarketCar.getCarCode())
                    .instructFormPrintId(print.getId())
                    .modelPartId(print.getModelPartId())
                    .modelPartCode(print.getModelPartCode())
                    .modelPartName(print.getModelPartName())
                    .modelId(print.getModelId())
                    .modelCode(print.getModelCode())
                    .articleNo(print.getArticleNo())
                    .measures(print.getMeasures())
                    .measuresSort(print.getMeasuresSort())
                    .color(print.getColor())
                    .partCode(print.getPartCode())
                    .materialCode(markerProp.getMaterialCode())
                    .materialName(markerProp.getMaterialName())
                    .styleClassifyName(markerProp.getStyleClassifyName())
                    .bedNumber(print.getBedNumber())
                    .number(print.getNumber())
                    .nextId(print.getNextId())
                    .packageNumber(print.getPackageNumber())
                    .piecesCopy(print.getPiecesCopy())
                    .pgNumber(print.getPgNumber())
                    .quarterDictionaryDetailCode(markerProp.getQuarterDictionaryDetailCode())
                    .countryId(markerProp.getCountryId())
                    .countryCode(markerProp.getCountryCode())
                    .countryName(markerProp.getCountryName())
                    .quarterDictionaryDetailName(markerProp.getQuarterDictionaryDetailName())
                    .code(print.getCode())
                    .build());
        });

        if (CollUtil.isEmpty(supermarketAddDtos)){
            return false;
        }
        //新增裁片入库
        List<SupermarketMsgGetVo> supermarketMsgGetVos = batchAdd(supermarketAddDtos);

        //新增裁片超市失败
        if (CollUtil.isNotEmpty(supermarketMsgGetVos)){
            throw new ServiceException(supermarketMsgGetVos.stream().map(SupermarketMsgGetVo::getContent).distinct().collect(Collectors.joining(",")));
        }

        return !CollUtil.isNotEmpty(supermarketMsgGetVos);
    }

    /**
     * 删除裁片超市
     * @param cropSupermarketQueryDto
     * @return
     */
    @Override
    public Boolean deleteByModel(CropSupermarketQueryDto cropSupermarketQueryDto) {

        //按照条件查询菲票，精准删除对应的裁片超市
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto
                .builder()
                .cropInstructFormMarkerPropId(cropSupermarketQueryDto.getInstructFormMarkerPropId())
                .bedNumber(cropSupermarketQueryDto.getBedNumber())
                .measures(cropSupermarketQueryDto.getMeasures())
                .measuresSort(cropSupermarketQueryDto.getMeasuresSort())
                .build());
        if (CollUtil.isEmpty(instructFormPrints)){
            //查询不到菲票，不需要删除
            return false;
        }

        //查询对应的裁片超市
        List<Supermarket> supermarkets = biz.queryList(CropSupermarketQueryDto.builder().instructFormPrintIdList(instructFormPrints.stream().map(InstructFormPrint::getId).toList()).build());
        if (CollUtil.isEmpty(supermarkets)){
            return false;
        }

        //删除出入库明细
        QueryWrapper<SupermarketDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("supermarket_id", supermarkets.stream().map(Supermarket::getId).toList());
        detailBiz.remove(queryWrapper);

        Supermarket supermarket = supermarkets.get(0);
        //库存扣减
        List<SupermarketStock> supermarketStocks = stockBiz.queryList(SupermarketStockQueryDto.builder().modelId(supermarket.getModelId()).modelPartId(supermarket.getModelPartId()).materialCode(supermarket.getMaterialCode()).build());
        if (CollUtil.isNotEmpty(supermarketStocks)){
            Map<String, Integer> stockKeyMap = supermarkets.stream().collect(Collectors.groupingBy(g -> g.getModelId() + "," + g.getModelPartId() + "," + g.getMaterialCode(), Collectors.summingInt(Supermarket::getNumber)));
            //扣减库存
            supermarketStocks.forEach(f ->{
                //扣减库存
                f.setNumber(f.getNumber() - stockKeyMap.getOrDefault(f.getModelId() + "," + f.getModelPartId() + "," + f.getMaterialCode(),0));
            });
            stockBiz.updateBatchById(supermarketStocks);
        }

        //删除裁片超市
        return biz.removeByIds(supermarkets.stream().map(Supermarket::getId).toList());
    }

    @Override
    public PageInfo<CropSupermarketViewDto> querySupermarketPage(CropSupermarketQueryDto querySupermarketDto) {

        PageInfo<CropSupermarketViewDto> pageInfo = biz.querySupermarketPage(querySupermarketDto);
        if (pageInfo == null){
            return null;
        }
        List<String> printIdList = pageInfo.getList().stream().map(CropSupermarketViewDto::getInstructFormPrintId).toList();

        Map<String, List<InstructFormPrintExtract>> printGroup;
        List<InstructFormPrintExtract> printExtracts = printExtractBiz.queryList(InstructFormPrintExtractQueryDto.builder().instructFormPrintIdList(printIdList).build());
        if (CollUtil.isNotEmpty(printExtracts)){
            printGroup = printExtracts.stream().collect(Collectors.groupingBy(InstructFormPrintExtract::getInstructFormPrintId));
        }else {
            printGroup = new HashMap<>();
        }

        //查询菲票
        Map<String, InstructFormPrint> instructFormPrintMap;
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().idList(printIdList).build());
        if (CollUtil.isNotEmpty(instructFormPrints)){
            instructFormPrintMap = instructFormPrints.stream().collect(Collectors.toMap(InstructFormPrint::getId, Function.identity()));
        }else {
            instructFormPrintMap = new HashMap<>();
        }

        pageInfo.getList().forEach(f ->{

            if (printGroup.containsKey(f.getInstructFormPrintId())){
                List<InstructFormPrintExtract> printExtractList = printGroup.get(f.getInstructFormPrintId());
                f.setPrintExtractMemo(printExtractList.stream().map(InstructFormPrintExtract::getMemo).collect(Collectors.joining(",")));
            }

            if (instructFormPrintMap.containsKey(f.getInstructFormPrintId())){
                InstructFormPrint print = instructFormPrintMap.get(f.getInstructFormPrintId());
                f.setCountryName(print.getMeasuresSort());
            }
        });



        return pageInfo;
    }

    /**
     * 查询裁片信息明细根据裁片车
     * @param queryDto
     * @return
     */
    @Override
    public List<SupermarketMatingDeliverGetVo> querySupermarketByCar(CropSupermarketQueryDto queryDto) {

//        if (StrUtil.isNotBlank(queryDto.getInstructFormPrintId())){
//            return this.querySupermarketByPrint(queryDto);
//        }

        //校验
        if (StrUtil.isBlank(queryDto.getCarCode())){
            throw new ServiceException("裁片车必选:carCode");
        }
        if (StrUtil.isBlank(queryDto.getModelId())){
            throw new ServiceException("款式必选:modelId");
        }
        if (StrUtil.isBlank(queryDto.getArticleNo())){
            throw new ServiceException("颜色必选:articleNo");
        }
        if (StrUtil.isBlank(queryDto.getCountryId())){
            throw new ServiceException("国家必选:countryId");
        }


        //根据裁片车查询裁片超市数据
        List<Supermarket> supermarkets = biz.queryList(CropSupermarketQueryDto.builder()
                .modelId(queryDto.getModelId())
                .articleNo(queryDto.getArticleNo())
                .countryId(queryDto.getCountryId())
                .carCode(queryDto.getCarCode()).build());

        return getSupermarketMatingDeliverGetVos(supermarkets);
    }



    @Override
    public List<SupermarketMatingDeliverGetVo> querySupermarketByPrint(CropSupermarketQueryDto supermarketQueryDto) {
        if (StrUtil.isBlank(supermarketQueryDto.getInstructFormPrintId())){
            throw new ServiceException("菲票id必填:instructFormPrintId");
        }
        //查询菲票
        InstructFormPrint instructFormPrint = instructFormPrintBiz.queryById(supermarketQueryDto.getInstructFormPrintId());
        if (instructFormPrint == null){
            throw new ServiceException("查询不到菲票");
        }

        Supermarket supermarket = biz.queryByModel(CropSupermarketQueryDto.builder()
                .instructFormPrintId(instructFormPrint.getId())
                .build());
        if (supermarket == null){
            throw new ServiceException("当前菲票未入库");
        }

        //根据裁片车查询裁片超市数据
        List<Supermarket> supermarkets = biz.queryList(CropSupermarketQueryDto.builder()
                .modelId(instructFormPrint.getModelId())
                .articleNo(instructFormPrint.getArticleNo())
                .countryId(instructFormPrint.getCountryIdJoint())
                .carCode(supermarket.getCarCode())
                .build());

        return getSupermarketMatingDeliverGetVos(supermarkets);
    }

    /**
     * 查询库存明细根据裁片库存呢
     * @param querySupermarketVo
     * @return
     */
    @Override
    public PageInfo<CropSupermarketViewDto> queryPageByStock(SupermarketQueryVo querySupermarketVo) {
        //因为是从裁片库存进来的，所以这里需要特殊处理一下
        if (StrUtil.isBlank(querySupermarketVo.getId())){
            throw new ServiceException("裁片库存库存主键必填:id");
        }
        SupermarketStock supermarketStock = stockBiz.queryById(querySupermarketVo.getId());
        if (supermarketStock == null){
            throw new ServiceException("裁片库存不存在");
        }

        //查询该裁片库存下面所以的裁片数据
        return this.querySupermarketPage(CropSupermarketQueryDto.builder()
                .index(querySupermarketVo.getIndex())
                .size(querySupermarketVo.getSize())
                .modelPartId(supermarketStock.getModelPartId())
                .modelId(supermarketStock.getModelId())
                .bedNumber(querySupermarketVo.getBedNumber())
                .nextId(querySupermarketVo.getNextId())
                .carId(querySupermarketVo.getCarId())
                .measures(supermarketStock.getMeasures())
                .likeCarCode(querySupermarketVo.getCarCode())
                .build());
    }

    private static List<SupermarketMatingDeliverGetVo> getSupermarketMatingDeliverGetVos(List<Supermarket> supermarkets) {
        if (CollUtil.isEmpty(supermarkets)) {
            throw new ServiceException("当前裁片车上没有裁片数据");
        }
        //校验一下,虽然没有用
        List<Supermarket> supermarketList = supermarkets.stream().filter(f -> f.getNumber() > 0).distinct().toList();
        if (CollUtil.isEmpty(supermarketList)) {
            throw new ServiceException("当前裁片车上没有裁片数据");
        }

        supermarketList.forEach(f -> f.setNextId(f.getNextId() == null ? 0 : f.getNextId()));
        //组合尺码返回  顺序号\尺码\尺码排序\数量\部位数
        Map<String, List<Supermarket>> groupMap = supermarketList.stream()
                .collect(Collectors.groupingBy(g -> g.getNextId() + "," + g.getMeasures() + "," + g.getMeasuresSort() + "," + g.getPartCode()));

        List<SupermarketMatingDeliverGetVo.SupermarketSummaryInfo> summaryInfoArrayList = new ArrayList<>();
        groupMap.forEach((k, v) -> {
            Map<String, List<Supermarket>> partIdGroup = v.stream().collect(Collectors.groupingBy(Supermarket::getModelPartId));
            //取最小数量
            int minNum = partIdGroup.entrySet().stream().map(m -> m.getValue().stream().mapToInt(Supermarket::getNumber).sum()).min(Integer::compareTo).orElse(0);

            SupermarketMatingDeliverGetVo.SupermarketSummaryInfo summaryInfo = new SupermarketMatingDeliverGetVo.SupermarketSummaryInfo();
            summaryInfo.setCarId(v.get(0).getCarId());
            summaryInfo.setCarCode(v.get(0).getCarCode());
            //顺序号
            summaryInfo.setNextId(v.get(0).getNextId() == 0 ? null : v.get(0).getNextId());
            String partCode = v.get(0).getPartCode();
            summaryInfo.setPartCodeAndNextId(v.get(0).getNextId() == 0 ? partCode : partCode + v.get(0).getNextId());
            //尺码
            summaryInfo.setMeasures(v.get(0).getMeasures());
            //尺码排序
            summaryInfo.setMeasuresSort(v.get(0).getMeasuresSort());
            //尺码和排序
            summaryInfo.setMeasuresAndSort(summaryInfo.getMeasures() + " " + summaryInfo.getMeasuresSort());
            //数量
            summaryInfo.setSupermarketNumber(minNum);
            //部位数
            summaryInfo.setPartNumber(partIdGroup.size());
            //款
            summaryInfo.setModelId(v.get(0).getModelId());
            summaryInfo.setModelCode(v.get(0).getModelCode());
            summaryInfo.setArticleNo(v.get(0).getArticleNo());
            //国家
            summaryInfo.setCountryId(v.get(0).getCountryId());
            summaryInfo.setCountryName(v.get(0).getCountryName());
            //布种
            summaryInfo.setPartCode(v.get(0).getPartCode());

            ArrayList<SupermarketMatingDeliverGetVo.PartInfo> partInfos = new ArrayList<>();
            partIdGroup.forEach((partId, partSupermarketList) -> {
                SupermarketMatingDeliverGetVo.PartInfo partInfo = new SupermarketMatingDeliverGetVo.PartInfo();
                partInfo.setModelPartId(partId);
                partInfo.setModelPartName(partSupermarketList.get(0).getModelPartName());
                partInfos.add(partInfo);
            });
            summaryInfo.setModelPartList(partInfos);


            summaryInfoArrayList.add(summaryInfo);
        });

        SupermarketMatingDeliverGetVo matingDeliverGetVo = new SupermarketMatingDeliverGetVo();
        matingDeliverGetVo.setSupermarketSummaryList(summaryInfoArrayList);
        matingDeliverGetVo.setCarId(supermarkets.get(0).getCarId());
        matingDeliverGetVo.setCarCode(supermarkets.get(0).getCarCode());
        return List.of(matingDeliverGetVo);
    }

    /**
     * 裁片布种入库数汇总
     * @param queryDto
     * @return
     */
    @Override
    public List<SupermarketGetVo> queryInOutPushPartCodeSummary(CropSupermarketQueryDto queryDto) {

        // 必填参数校验
        if (StrUtil.isBlank(queryDto.getModelId()) || StrUtil.isBlank(queryDto.getArticleNo()) || queryDto.getSerialNumber() == null) {
            throw new ServiceException("款号、货号、顺序号必选");
        }
        queryDto.setNextId(queryDto.getSerialNumber());
        // 查询裁片超市数据
        List<Supermarket> supermarkets = biz.queryList(queryDto);

        // 查询菲票数据
        List<InstructFormPrint> instructFormPrintList = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder()
                .modelId(queryDto.getModelId())
                .articleNo(queryDto.getArticleNo())
                .nextId(queryDto.getSerialNumber()).build());

        if (CollUtil.isEmpty(supermarkets) && CollUtil.isEmpty(instructFormPrintList)) {
            return new ArrayList<>();
        }

        // 响应数据集合
        List<SupermarketGetVo> result = new ArrayList<>();
        if (CollUtil.isEmpty(supermarkets) && CollUtil.isNotEmpty(instructFormPrintList)) {
            Map<String, List<InstructFormPrint>> instructFormPrintMap = instructFormPrintList.stream().collect(Collectors.groupingBy(f -> f.getMeasures() + "-" + f.getPartCode()));
            instructFormPrintMap.forEach((k, v) -> {
                Integer printNumber = v.stream().map(InstructFormPrint::getNumber).reduce(Integer::sum).orElse(0);
                addPrintResult(v, printNumber, 0, result);
            });
        } else if (CollUtil.isNotEmpty(supermarkets) && CollUtil.isEmpty(instructFormPrintList)) {
            Map<String, List<Supermarket>> superMarketMap = supermarkets.stream().collect(Collectors.groupingBy(f -> f.getMeasures() + "-" + f.getPartCode()));
            superMarketMap.forEach((k, v) -> {
                Integer supermarketNumber = v.stream().map(Supermarket::getNumber).reduce(Integer::sum).orElse(0);
                addSupermarketResult(v, 0, supermarketNumber, result);
            });
        } else if (CollUtil.isNotEmpty(supermarkets) && CollUtil.isNotEmpty(instructFormPrintList)) {
            Map<String, List<InstructFormPrint>> instructFormPrintMap = instructFormPrintList.stream().collect(Collectors.groupingBy(f -> f.getMeasures() + "-" + f.getPartCode()));
            Map<String, List<Supermarket>> superMarketMap = supermarkets.stream().collect(Collectors.groupingBy(f -> f.getMeasures() + "-" + f.getPartCode()));
            instructFormPrintMap.forEach((k, v) -> {
                List<Supermarket> supermarketList = superMarketMap.getOrDefault(k, new ArrayList<>());
                Integer printNumber = v.stream().map(InstructFormPrint::getNumber).reduce(Integer::sum).orElse(0);
                Integer supermarketNumber = supermarketList.stream().map(Supermarket::getNumber).reduce(Integer::sum).orElse(0);
                addPrintResult(v, printNumber, supermarketNumber, result);
            });
        }
        return result;
    }


    private static void addSupermarketResult(List<Supermarket> v, Integer printNumber, Integer supermarketNumber, List<SupermarketGetVo> result) {
        Supermarket supermarket = v.get(0);
        SupermarketGetVo supermarketGetVo = new SupermarketGetVo();
        supermarketGetVo.setModelCode(supermarket.getModelCode());
        supermarketGetVo.setArticleNo(supermarket.getArticleNo());
        supermarketGetVo.setColor(supermarket.getColor());
        supermarketGetVo.setNextId(supermarket.getNextId());
        supermarketGetVo.setMeasures(supermarket.getMeasures());
        supermarketGetVo.setPartCode(supermarket.getPartCode());
        supermarketGetVo.setPrintNumber(printNumber);
        supermarketGetVo.setSupermarketNumber(supermarketNumber);
        supermarketGetVo.setDiffNumber(supermarketGetVo.getPrintNumber() - supermarketGetVo.getSupermarketNumber());
        result.add(supermarketGetVo);
    }

    private static void addPrintResult(List<InstructFormPrint> v, Integer printNumber, Integer supermarketNumber, List<SupermarketGetVo> result) {
        InstructFormPrint instructFormPrint = v.get(0);
        SupermarketGetVo supermarketGetVo = new SupermarketGetVo();
        supermarketGetVo.setModelCode(instructFormPrint.getModelCode());
        supermarketGetVo.setArticleNo(instructFormPrint.getArticleNo());
        supermarketGetVo.setColor(instructFormPrint.getColor());
        supermarketGetVo.setNextId(instructFormPrint.getNextId());
        supermarketGetVo.setMeasures(instructFormPrint.getMeasures());
        supermarketGetVo.setPartCode(instructFormPrint.getPartCode());
        supermarketGetVo.setPrintNumber(printNumber);
        supermarketGetVo.setSupermarketNumber(supermarketNumber);
        supermarketGetVo.setDiffNumber(supermarketGetVo.getPrintNumber() - supermarketGetVo.getSupermarketNumber());
        result.add(supermarketGetVo);
    }


    /**
     *  裁片出入库三级报表
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link SupermarketGetVo }>
     */
    @Override
    public PageInfo<SupermarketInOutGetVo> queryInOutPushThreeLevelReport(CropSupermarketQueryDto queryDto) {
        // 初始化查询时间
        initTimeQuery(queryDto);
        queryDto.setSortColumn("+next_id");
        queryDto.setSortStatus(false);
        PageInfo<SupermarketInOutGetVo> pageInfo = biz.queryInOutPushThreeLevelReportPage(queryDto);
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            return new PageInfo<>();
        }
        initListResult(queryDto, pageInfo);
        return pageInfo;
    }

    /**
     *  初始化列表结果
     *
     * @param queryDto 查询参数
     * @param pageInfo 列表
     */
    private void initListResult(CropSupermarketQueryDto queryDto, PageInfo<SupermarketInOutGetVo> pageInfo) {
        List<SupermarketInOutGetVo> list = pageInfo.getList();
        // 提取款式主键
        List<String> modelIdList = list.stream().map(SupermarketInOutGetVo::getModelId).distinct().toList();
        // 获取工作指令单顺序号信息
        Map<String, Integer> instructFromSortMap = getInstructFromSortMap(modelIdList);
        // 查询款式信息
        Map<String, ReceiveLogViewDto> receiveLogMap = getReceiveLogMap(modelIdList);

        for (SupermarketInOutGetVo vo : list) {
            String modelIdAndNextKey = vo.getModelId() + "-" + vo.getNextId();
            // 计划件数
            vo.setPlanNum(instructFromSortMap.getOrDefault(modelIdAndNextKey, 0));

            ReceiveLogViewDto logViewDto = receiveLogMap.get(modelIdAndNextKey);
            if (logViewDto != null) {
                vo.setOutTime(logViewDto.getReceiveDate());
                vo.setIsOutName("是");
            } else {
                vo.setIsOutName("否");
            }
            vo.setCreateTimeList(queryDto.getCreateTimeList());

        }
    }

    /**
     *  获取裁片顺序号信息
     *
     * @param modelIdList 款式id列表
     * @return {@link Map }<{@link String }, {@link Integer }>
     */
    private Map<String, Integer> getInstructFromSortMap (List<String> modelIdList) {
        List<InstructFormCropSortViewDto> cropSortViewDtoList = cropSortClient.queryList(InstructFormCropSortQueryDto
                .builder().modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(cropSortViewDtoList)) {
            return new HashMap<>();
        }
        return cropSortViewDtoList.stream().collect(Collectors.groupingBy(sort -> sort.getModelId() + "-" + sort.getSerialNumber(),
                Collectors.summingInt(InstructFormCropSortViewDto::getQuality)));
    }

    /**
     *  获取领裁日志列表
     *
     * @param modelIdList 款式id列表
     * @return {@link Map }<{@link String }, {@link List }<{@link ReceiveLogViewDto }>>
     */
    private Map<String, ReceiveLogViewDto> getReceiveLogMap(List<String> modelIdList) {
        Map<String, ReceiveLogViewDto> logViewDtoMap = new HashMap<>();
        List<ReceiveLogViewDto> logViewDtoList = receiveLogClient.queryList(ReceiveLogQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(logViewDtoList)) {
            logViewDtoMap = logViewDtoList.stream()
                    .filter(dto -> StrUtil.isNotBlank(dto.getModelId())).collect(Collectors.toMap(
                            dto -> dto.getModelId() + "-" + dto.getSerialNumber(), Function.identity(),
                            (old, newDto) -> newDto));
        }
        return logViewDtoMap;
    }

    /**
     *  初始化查询条件
     *
     * @param queryDto 查询参数
     */
    private void initTimeQuery(CropSupermarketQueryDto queryDto) {
        List<String> createTimes = queryDto.getCreateTimeList();
        if (CollUtil.isNotEmpty(createTimes)) {
            LocalDateTime startCreateTime = Convert.toLocalDateTime(createTimes.get(0));
            queryDto.setStartCreateTime(LocalDateTimeUtil.beginOfDay(startCreateTime));
            LocalDateTime endCreateTime = Convert.toLocalDateTime(createTimes.get(1));
            queryDto.setEndCreateTime(LocalDateTimeUtil.endOfDay(endCreateTime));
        }
    }


    /**
     *  裁片出入库二级报表
     *
     * @param queryDto 查询参数
     * @return {@link PageInfo }<{@link SupermarketInOutGetVo }>
     */
    @Override
    public PageInfo<SupermarketInOutGetVo> queryInOutPushTwoLevelReport(CropSupermarketQueryDto queryDto) {
        initTimeQuery(queryDto);
        queryDto.setSortColumn("+next_id");
        queryDto.setSortStatus(false);
        PageInfo<SupermarketInOutGetVo> pageInfo = biz.queryInOutPushTwoLevelReportPage(queryDto);
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            return new PageInfo<>();
        }
        // 提取款式主键
        initListResult(queryDto, pageInfo);
        return pageInfo;
    }

    /**
     *  裁片出入库一级报表
     *
     * @param queryDto 查询参数
     * @return {@link PageInfo }<{@link SupermarketInOutGetVo }>
     */
    @Override
    public PageInfo<SupermarketInOutGetVo> queryInOutPushTopLevelReport(CropSupermarketQueryDto queryDto) {
        LocalDate createDate = queryDto.getCreateDate();
        if (queryDto.getCreateDate() != null) {
            List<String> createTimeList = Arrays.asList(createDate.toString(), createDate.toString());
            queryDto.setCreateTimeList(createTimeList);
            initTimeQuery(queryDto);
        }
        queryDto.setSortColumn("+model_id");
        queryDto.setSortStatus(false);
        PageInfo<SupermarketInOutGetVo> pageInfo = biz.queryInOutPushTopLevelReportPage(queryDto);
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            return new PageInfo<>();
        }

        // 提取款式信息
        List<SupermarketInOutGetVo> infoList = pageInfo.getList();

        // 提取款式信息
        List<String> modelIdList = infoList.stream().map(SupermarketInOutGetVo::getModelId).distinct().toList();
        // 查询工作指令单顺序号信息
        Map<String, Integer> instructFromSortMap = getFromSortMap(modelIdList);
        // 再次查询一遍本表数据
        List<Supermarket> supermarketList = biz.queryList(CropSupermarketQueryDto.builder().modelIdList(modelIdList).build());
        // 款式信息
        Map<String, ModelViewDto> modelViewDtoMap = getModelViewDtoMap(modelIdList);
        Map<String, Integer> supermarketMap = new HashMap<>();
        // 出库件数映射
        Map<String, Integer> outNumberMap = new HashMap<>();
        Map<String, Integer> todaySupermarketMap = new HashMap<>();

        if (CollUtil.isNotEmpty(supermarketList)) {
            supermarketMapOptimized(supermarketList, supermarketMap, outNumberMap, todaySupermarketMap);
        }
        for (SupermarketInOutGetVo vo : infoList) {
            // 获取裁片指令单顺序号
            String modelId = vo.getModelId();
            String modelIdPartCode = modelId + "-" + vo.getPartCode();
            // 计划件数
            vo.setPlanNum(instructFromSortMap.getOrDefault(modelId, 0));
            // 入库件数
            vo.setInNumber(supermarketMap.getOrDefault(modelIdPartCode, 0));
            // 当日入库件数
            vo.setTodayInNum(todaySupermarketMap.getOrDefault(modelIdPartCode, 0));
            // 出库件数
            Integer outNumber = outNumberMap.getOrDefault(modelIdPartCode, 0);
            vo.setOutNumber(outNumber);
            // 库存 = 入库件数 - 出库件数
            vo.setStockNum(vo.getInNumber() - outNumber);
            vo.setCreateTimeList(queryDto.getCreateTimeList());

            ModelViewDto modelViewDto = modelViewDtoMap.get(modelId);
            if (modelViewDto != null) {
                vo.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                vo.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
            }
        }

        return pageInfo;
    }

    private Map<String, ModelViewDto> getModelViewDtoMap(List<String> modelIdList) {
        List<ModelViewDto> modelViewDtoList = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        if (CollUtil.isEmpty(modelViewDtoList)) {
            return new HashMap<>();
        }
        return modelViewDtoList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
    }



    /**
     *  获取裁片指令单顺序号
     *
     * @param modelIdList 款式主键列表
     * @return {@link Map }<{@link String }, {@link Integer }>
     */
    private Map<String, Integer> getFromSortMap(List<String> modelIdList) {
        List<InstructFormCropSortViewDto> formCropSortViewDtoList = cropSortClient.queryList(InstructFormCropSortQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(formCropSortViewDtoList)) {
            return new HashMap<>();
        }
        return formCropSortViewDtoList.stream().collect(Collectors.groupingBy(InstructFormCropSortViewDto::getModelId,
                Collectors.summingInt(InstructFormCropSortViewDto::getQuality)));
    }

    /**
     *  裁片信息映射
     *
     * @param supermarketList 裁片信息列表
     * @param totalInMap 总出库件数
     * @param totalOutMap 总计入库件数
     */
    private void supermarketMapOptimized(List<Supermarket> supermarketList,
                                         Map<String, Integer> totalInMap, Map<String, Integer> totalOutMap,
                                         Map<String, Integer> todaySupermarketMap) {
        if (CollUtil.isEmpty(supermarketList)) {
            return;
        }

        // 按 modelId-partCode 分组
        Map<String, List<Supermarket>> firstGroup = supermarketList.stream()
                .collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getPartCode()));
        LocalDateTime todayZeroTime = LocalDateTimeUtil.beginOfDay(LocalDateTime.now());

        firstGroup.forEach((key, value) -> {
            // 按 nextId 和 modelPartId 分组并求和
            Map<Integer, Map<String, Integer>> totalInGroup = new HashMap<>();
            Map<Integer, Map<String, Integer>> totalOutGroup = new HashMap<>();
            Map<Integer, Map<String, Integer>> todayInGroup = new HashMap<>();
            for (Supermarket supermarket : value) {
                Integer nextId = supermarket.getNextId();
                String modelPartId = supermarket.getModelPartId();
                Integer inNumber = supermarket.getInNumber();
                Integer outNumber = supermarket.getOutNumber();

                // 总数据分组
                totalInGroup.computeIfAbsent(nextId, k -> new HashMap<>()).merge(modelPartId, inNumber, Integer::sum);
                totalOutGroup.computeIfAbsent(nextId, k -> new HashMap<>()).merge(modelPartId, outNumber, Integer::sum);

                // 今日数据分组
                if (supermarket.getCreateTime().isAfter(todayZeroTime)) {
                    todayInGroup.computeIfAbsent(nextId, k -> new HashMap<>()).merge(modelPartId, inNumber, Integer::sum);
                }
            }

            // 计算总数据最小值并累加
            int totalInMin = totalInGroup.values().stream()
                    .mapToInt(map -> map.values().stream().mapToInt(Integer::intValue).min().orElse(0)).sum();
            int totalOutMin = totalOutGroup.values().stream()
                    .mapToInt(map -> map.values().stream().mapToInt(Integer::intValue).min().orElse(0)).sum();
            int todayInMin = todayInGroup.values().stream()
                    .mapToInt(map -> map.values().stream().mapToInt(Integer::intValue).min().orElse(0)).sum();

            totalInMap.put(key, totalInMin);
            totalOutMap.put(key, totalOutMin);
            todaySupermarketMap.put(key, todayInMin);
        });
    }


    /**
     * 批量出库
     *
     * @param modifyDtoList 修改裁片信息
     */
    @Override
    public void batchOutStock(List<CropSupermarketModifyDto> modifyDtoList) {
        if (CollUtil.isEmpty(modifyDtoList)) {
            return;
        }
        Map<String, ModelViewDto> modelMap = getModelMap(modifyDtoList);
        LocalDateTime dateTime = LocalDateTime.now();
        String nickname = LoginHelper.getNickname();

        Set<String> keySet = new HashSet<>();
        List<Supermarket> allSupermarkets = new ArrayList<>();
        for (CropSupermarketModifyDto modifyDto : modifyDtoList) {
            if (!isValidSupermarketModifyDto(modifyDto, keySet)) {
                continue;
            }
            List<Supermarket> supermarketList = biz.list(new LambdaQueryWrapper<Supermarket>()
                    .eq(Supermarket::getModelId, modifyDto.getModelId())
                    .eq(Supermarket::getArticleNo, modifyDto.getArticleNo())
                    .eq(Supermarket::getNextId, modifyDto.getNextId())
                    .eq(Supermarket::getMeasures, modifyDto.getMeasures()));

            allSupermarkets.addAll(supermarketList);
        }

        if (CollUtil.isEmpty(allSupermarkets)) {
            return;
        }

        Map<String, InstructFormPrint> formPrintMap = getFormPrintMap(allSupermarkets);
        List<SupermarketStockAddDto> stockAddDtoList = new ArrayList<>();
        List<CropSupermarketDetailAddDto> detailAddDtoList = new ArrayList<>();
        List<CropSupermarketModifyDto> cropModifyDtoList = new ArrayList<>();
        for (Supermarket supermarket : allSupermarkets) {
            Integer number = supermarket.getNumber();
            if (number <= 0) {
                continue;
            }

            CropSupermarketModifyDto supermarketModifyDto = CropSupermarketModifyDto.builder()
                    .id(supermarket.getId())
                    .outNumber(Objects.nonNull(supermarket.getOutNumber()) ? number + supermarket.getOutNumber() : number)
                    .outCreateTime(Optional.ofNullable(supermarket.getOutCreateTime()).orElse(dateTime))
                    .outCreateName(Optional.ofNullable(supermarket.getOutCreateName()).orElse(nickname))
                    .number(0)
                    .build();
            cropModifyDtoList.add(supermarketModifyDto);

            SupermarketStockAddDto stockAddDto = SupermarketStockAddDto.builder()
                    .modelPartId(supermarket.getModelPartId())
                    .modelPartCode(supermarket.getModelPartCode())
                    .modelPartName(supermarket.getModelPartName())
                    .modelId(supermarket.getModelId())
                    .modelCode(supermarket.getModelCode())
                    .partCode(supermarket.getPartCode())
                    .materialCode(supermarket.getMaterialCode())
                    .materialName(supermarket.getMaterialName())
                    .styleClassifyName(supermarket.getStyleClassifyName())
                    .number(number)
                    .build();

            CropSupermarketDetailAddDto detailAddDto = CropSupermarketDetailAddDto.builder()
                    .supermarketId(supermarket.getId())
                    .number(number)
                    .inOutType(SupermarketInOutType.OUT.getCode())
                    .modelCode(supermarket.getModelCode())
                    .styleClassifyName(supermarket.getStyleClassifyName())
                    .regName(supermarket.getRegName())
                    .build();

            handleAssembleSupermarketStock(formPrintMap, supermarket.getInstructFormPrintId(), stockAddDto, detailAddDto, modelMap);
            stockAddDtoList.add(stockAddDto);
            detailAddDtoList.add(detailAddDto);
        }

        handleBatchAddSupermarket(Collections.emptyList(), cropModifyDtoList, detailAddDtoList, stockAddDtoList);
    }

    /**
     * 校验裁片是否入库
     *
     * @param viewDtoList 查询裁片信息
     * @return {@link String }
     */
    @Override
    public String checkWarehouse(List<CropSupermarketViewDto> viewDtoList) {
        if (CollUtil.isEmpty(viewDtoList)) {
            return null;
        }
        List<String> checkList = new ArrayList<>(viewDtoList.size());
        for (CropSupermarketViewDto viewDto : viewDtoList) {
            if (StrUtil.hasBlank(viewDto.getModelId(), viewDto.getArticleNo(), viewDto.getMeasures())
                    || viewDto.getNextId() == null) {
                continue;
            }
            List<Supermarket> supermarketList = biz.list(new LambdaQueryWrapper<Supermarket>()
                    .eq(Supermarket::getModelId, viewDto.getModelId())
                    .eq(Supermarket::getArticleNo, viewDto.getArticleNo())
                    .eq(Supermarket::getNextId, viewDto.getNextId())
                    .eq(Supermarket::getMeasures, viewDto.getMeasures()));
            if (CollUtil.isEmpty(supermarketList)) {
                checkList.add("款号:" + viewDto.getModelCode() + "顺序号" + viewDto.getNextId() + "未入库");
            }
        }
        return CollUtil.isEmpty(checkList) ? null : String.join(",", checkList);
    }

    /**
     *  批量处理裁片库存信息
     *
     * @param modifyDtoList 修改裁片信息
     * @return {@link Map }<{@link String }, {@link ModelViewDto }>
     */
    private Map<String, ModelViewDto> getModelMap (List<CropSupermarketModifyDto> modifyDtoList) {
        List<String> modelIdList = modifyDtoList.stream().map(CropSupermarketModifyDto::getModelId)
                .filter(Objects::nonNull).distinct().toList();
        if (CollUtil.isNotEmpty(modelIdList)) {
            return getModelViewDtoMap(modelIdList);
        } else {
            return new HashMap<>();
        }
    }

    /**
     *  获取菲票信息
     *
     * @param supermarkets 裁片信息
     * @return {@link Map }<{@link String }, {@link InstructFormPrint }>
     */
    private Map<String, InstructFormPrint> getFormPrintMap(List<Supermarket> supermarkets) {
        List<String> instructFormPrintIdList = supermarkets.stream().map(Supermarket::getInstructFormPrintId).distinct().toList();
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto
                .builder().idList(instructFormPrintIdList).build());
        if (CollUtil.isEmpty(instructFormPrints)) {
            return new HashMap<>();
        }
        return instructFormPrints.stream().collect(Collectors
                .toMap(InstructFormPrint::getId, Function.identity()));
    }

    /**
     * 校验裁片对应信息
     *
     * @param modifyDto 裁片信息
     * @param keySet 缓存key
     * @return boolean
     */
    private boolean isValidSupermarketModifyDto(CropSupermarketModifyDto modifyDto, Set<String> keySet) {
        if (StrUtil.hasBlank(modifyDto.getModelId(), modifyDto.getArticleNo(), modifyDto.getMeasures())
                || modifyDto.getNextId() == null) {
            return false;
        }

        String key = String.join("_",
                modifyDto.getModelId(),
                modifyDto.getArticleNo(),
                modifyDto.getNextId().toString(),
                modifyDto.getMeasures());

        return keySet.add(key);
    }

}
