package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushBasicSizeAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushBasicSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingQueryDto;
import com.cnatii.mom.pdm.biz.ModelPlushBasicSizeBiz;
import com.cnatii.mom.pdm.biz.ModelPlushFillingBiz;
import com.cnatii.mom.pdm.biz.ModelPlushFillingDetailBiz;
import com.cnatii.mom.pdm.entity.ModelPlushBasicSize;
import com.cnatii.mom.pdm.entity.ModelPlushFilling;
import com.cnatii.mom.pdm.entity.ModelPlushFillingDetail;
import com.cnatii.mom.pdm.service.ModelPlushBasicSizeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式基码充绒量表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-01-06
 */
@Service
@RequiredArgsConstructor
public class ModelPlushBasicSizeServiceImpl implements ModelPlushBasicSizeService {

    private final ModelPlushBasicSizeBiz biz;
    private final ModelPlushFillingDetailBiz modelPlushFillingDetailBiz;
    private final ModelPlushFillingBiz modelPlushFillingBiz;

    /**
     * 设置基码充绒量
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/01/06 09:45:35
     */
    @Override
    public Boolean setUpBasicSize(ModelPlushBasicSizeAddDto addDto) {

        // 计算基码每平方厘米充绒量
        // 1.先算出基码的每平方厘米充绒量
        // 例：基码为L
        // 公式：基码每平方厘米充绒量 =  基码【L】充绒量/SUM(（ 样片面积总表的裁片数量）* （样片面积总表的充绒比例）*（样片面积总表的基码【L】的面积） ) --(取小数点四位)
        
        //      基码每平方厘米充绒量：
        //                A= 基码【L】充绒量
        //                B =SUM(（ 样片面积总表的裁片数量）* （样片面积总表的充绒比例）*（样片面积总表的基码【L】的面积） )
        //                基码每平方厘米充绒量 = A/B --(取小数点四位)
        //     各尺码的充绒量（反推算出,如XS的充绒量）：
        //                 b = SUM(（ 样片面积总表的裁片数量）* （样片面积总表的充绒比例）*（样片面积总表的基码【XS】的面积）)
        //               【XS】充绒量 =   b * 基码每平方厘米充绒量  -- (取整数)

        // 查询其他尺码的数据
        List<ModelPlushFillingDetail> modelPlushFillingDetails = modelPlushFillingDetailBiz.queryList(ModelPlushFillingDetailQueryDto
                .builder().modelId(addDto.getModelId()).build());
        if (CollUtil.isEmpty(modelPlushFillingDetails)){
            return false;
        }
        List<String> plushFillingIds = modelPlushFillingDetails.stream().map(ModelPlushFillingDetail::getPlushFillingId).distinct().toList();
        Map<String, ModelPlushFilling> modelPlushFillingMap = new HashMap<>();
        if (CollUtil.isNotEmpty(plushFillingIds)){
            List<ModelPlushFilling> modelPlushFillings = modelPlushFillingBiz.queryList(ModelPlushFillingQueryDto.builder().idList(plushFillingIds).build());
            if (CollUtil.isNotEmpty(modelPlushFillings)){
                modelPlushFillingMap = modelPlushFillings.stream().collect(Collectors.toMap(ModelPlushFilling::getId, Function.identity(), (k1, k2) -> k1));
            }
        }
        // SUM(（ 样片面积总表的裁片数量）* （样片面积总表的充绒比例）*（样片面积总表的基码【L】的面积） )
        BigDecimal sum = BigDecimal.ZERO;
        // 过滤出基础的尺码数据
        List<ModelPlushFillingDetail> basicModelPlushFillingDetails = modelPlushFillingDetails.stream().filter(modelPlushFillingDetail -> modelPlushFillingDetail.getMeasure().equals(addDto.getBasicSizeName())).toList();
        if (basicModelPlushFillingDetails.isEmpty()){
            return false;
        }

        for (ModelPlushFillingDetail modelPlushFillingDetail : basicModelPlushFillingDetails) {
            if (modelPlushFillingMap.containsKey(modelPlushFillingDetail.getPlushFillingId())){
                ModelPlushFilling modelPlushFilling = modelPlushFillingMap.get(modelPlushFillingDetail.getPlushFillingId());
                if (StrUtil.isNotBlank(modelPlushFilling.getNumber()) && modelPlushFilling.getRatio() != null && modelPlushFillingDetail.getSizeTotalArea() != null){
                    BigDecimal totalArea = new BigDecimal(modelPlushFilling.getNumber()).multiply(modelPlushFilling.getRatio()).multiply(modelPlushFillingDetail.getSizeTotalArea());
                    sum = sum.add(totalArea);
                }
            }
        }
        BigDecimal basicFillingPerSquareCentimeter = BigDecimal.ZERO;
        // 基码每平方厘米充绒量
        if (addDto.getBasicFillingAmount() != null
                && addDto.getBasicFillingAmount().compareTo(BigDecimal.ZERO) > 0
                &&  sum.compareTo(BigDecimal.ZERO) > 0){
            basicFillingPerSquareCentimeter = addDto.getBasicFillingAmount().divide(sum, 4, BigDecimal.ROUND_HALF_UP);
        }

        // 更新或者新增基码数据表
        addOrUpdateBasicFilling(addDto, basicFillingPerSquareCentimeter);

        // 尺码充绒量，充绒用量计算
        fillingPerquareCentimeter(addDto, modelPlushFillingDetails, modelPlushFillingMap, basicFillingPerSquareCentimeter);

        // 更新数据
        if (CollUtil.isNotEmpty(modelPlushFillingDetails)){
            modelPlushFillingDetailBiz.updateBatchById(modelPlushFillingDetails);
        }

        return Boolean.TRUE;
    }

    /**
     *  根据每平方厘米充绒量计算充绒量
     *
     * @param param 参数
     * @return {@link Boolean }
     */
    @Override
    public Boolean calculateRibbon(String param) {
        if (StrUtil.isBlank(param)) {
            throw new ServiceException("参数错误");
        }
        ModelPlushBasicSizeAddDto addDto = JSON.parseObject(param, ModelPlushBasicSizeAddDto.class);
        BigDecimal squareCentimeter = addDto.getFillingPerSquareCentimeter();
        String modelId = addDto.getModelId();
        if (squareCentimeter == null || StrUtil.isBlank(modelId)) {
            throw new ServiceException("参数错误");
        }

        // 三个表的数据先查出来，然后一直现在的平方厘米进行计算，推出个尺码的充绒量
        //     各尺码的充绒量（反推算出,如XS的充绒量）：
        //                 b = SUM(（ 样片面积总表的裁片数量）* （样片面积总表的充绒比例）*（样片面积总表的基码【XS】的面积）)
        //               【XS】充绒量 =   b * 基码每平方厘米充绒量  -- (取整数)
        List<ModelPlushFilling> plushFillingList = modelPlushFillingBiz
                .queryList(ModelPlushFillingQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(plushFillingList)) {
            throw new ServiceException("无充绒裁片信息数据");
        }

        // 预先计算数量* 充绒比例
        Map<String, BigDecimal> plushNumberRatioMap = getPlushNumberRatioMap(plushFillingList);

        // 在查询对应的尺码信息
        List<ModelPlushFillingDetail> fillingDetailList = modelPlushFillingDetailBiz.queryList(ModelPlushFillingDetailQueryDto
                .builder().modelId(modelId).build());
        if (CollUtil.isEmpty(fillingDetailList)) {
            throw new ServiceException("无充绒尺码信息数据");
        }

        Map<String, List<ModelPlushFillingDetail>> fillingDetailGroup = fillingDetailList.stream().collect(Collectors
                .groupingBy(ModelPlushFillingDetail::getMeasure));
        for (Map.Entry<String, List<ModelPlushFillingDetail>> fillingDetailEntry : fillingDetailGroup.entrySet()) {
            List<ModelPlushFillingDetail> plushFillingDetails = fillingDetailEntry.getValue();
            BigDecimal measureSum = BigDecimal.ZERO;
            for (ModelPlushFillingDetail detail : plushFillingDetails) {
                BigDecimal plushNumber = plushNumberRatioMap.get(detail.getPlushFillingId());
                if (detail.getSizeTotalArea() == null || plushNumber == null) {
                    continue;
                }
                BigDecimal sizeTotalAreaSum = plushNumber.multiply(detail.getSizeTotalArea());
                measureSum = measureSum.add(sizeTotalAreaSum);
                // 公式：充绒用量= 充绒比例*面积*基码每平方厘米充绒量
                BigDecimal sizeFillingAmount = plushNumber.multiply(detail.getSizeTotalArea()).multiply(squareCentimeter);
                detail.setSizeFillingAmountUsage(sizeFillingAmount);
            }

            BigDecimal setScale = measureSum.multiply(squareCentimeter).setScale(4, BigDecimal.ROUND_HALF_UP);
            for (ModelPlushFillingDetail detail : plushFillingDetails) {
                detail.setSizeFillingAmount(setScale);
                if (addDto.getBasicFillingAmount() == null && addDto.getBasicSizeName() == null) {
                    addDto.setBasicSizeName(detail.getMeasure());
                    addDto.setBasicFillingAmount(detail.getSizeFillingAmount());
                }
            }
        }
        // 这个只能随机获取一个尺码
        addOrUpdateBasicFilling(addDto, squareCentimeter);

        return modelPlushFillingDetailBiz.updateBatchById(fillingDetailList);
    }

    /**
     *  获取充绒比例
     *
     * @param plushFillingList 充绒数据
     * @return {@link Map }<{@link String }, {@link BigDecimal }>
     */
    private Map<String, BigDecimal> getPlushNumberRatioMap(List<ModelPlushFilling> plushFillingList) {
        Map<String, BigDecimal> plushNumberRatioMap = new HashMap<>();
        plushFillingList.forEach(plush -> {
            String number = plush.getNumber();
            if (StrUtil.isBlank(number)) {
                return;
            }
            BigDecimal ratio = plush.getRatio();
            BigDecimal plushNumber = new BigDecimal(number);
            if (ratio == null) {
                return;
            }
            BigDecimal bigDecimal = plushNumber.multiply(ratio);
            plushNumberRatioMap.put(plush.getId(), bigDecimal);
        });
        return plushNumberRatioMap;
    }

    /**
     * 添加或更新基码数据
     *
     * @param addDto                          添加dto
     * @param basicFillingPerSquareCentimeter 每平方厘米基本填充量
     * @author lifuhao
     * @date 2025/01/06 15:16:49
     */
    private void addOrUpdateBasicFilling(ModelPlushBasicSizeAddDto addDto, BigDecimal basicFillingPerSquareCentimeter) {
        List<ModelPlushBasicSize> modelPlushBasicSizes = biz.queryList(ModelPlushBasicSizeQueryDto.builder().modelId(addDto.getModelId()).build());
        if (CollUtil.isNotEmpty(modelPlushBasicSizes)){
            // 存在则更新
            ModelPlushBasicSize modelPlushBasicSize = modelPlushBasicSizes.get(0);
            modelPlushBasicSize.setBasicSizeName(addDto.getBasicSizeName());
            modelPlushBasicSize.setBasicFillingAmount(addDto.getBasicFillingAmount());
            modelPlushBasicSize.setFillingPerSquareCentimeter(basicFillingPerSquareCentimeter);
            biz.updateById(modelPlushBasicSize);
        }else {
            // 不存在则新增
            addDto.setFillingPerSquareCentimeter(basicFillingPerSquareCentimeter);
            biz.add(addDto);
        }
    }

    /**
     * 计算尺码充绒量 充绒用量
     *
     * @param addDto                          添加dto
     * @param modelPlushFillingDetails        模型毛绒填充细节
     * @param modelPlushFillingMap            模型毛绒填充图
     * @param basicFillingPerSquareCentimeter 每平方厘米基本填充量
     * @author lifuhao
     * @date 2025/01/06 15:17:00
     */
    private static void fillingPerquareCentimeter(ModelPlushBasicSizeAddDto addDto, List<ModelPlushFillingDetail> modelPlushFillingDetails, Map<String, ModelPlushFilling> modelPlushFillingMap, BigDecimal basicFillingPerSquareCentimeter) {
        if (CollUtil.isNotEmpty(modelPlushFillingDetails)) {
            if (CollUtil.isNotEmpty(modelPlushFillingDetails)) {
                // 根据尺码分组 计算其他尺码的每平方厘米充绒量
                Map<String, List<ModelPlushFillingDetail>> modelPlushFillingDetailMap = modelPlushFillingDetails.stream().collect(Collectors.groupingBy(ModelPlushFillingDetail::getMeasure));
                modelPlushFillingDetailMap.forEach((measure, modelPlushFillingDetailList1) -> {
                    BigDecimal measureSum = BigDecimal.ZERO;
                    for (ModelPlushFillingDetail modelPlushFillingDetail : modelPlushFillingDetailList1) {
                        if (modelPlushFillingMap.containsKey(modelPlushFillingDetail.getPlushFillingId())) {
                            ModelPlushFilling modelPlushFilling = modelPlushFillingMap.get(modelPlushFillingDetail.getPlushFillingId());
                            if (StrUtil.isNotBlank(modelPlushFilling.getNumber()) && modelPlushFilling.getRatio() != null && modelPlushFillingDetail.getSizeTotalArea() != null) {
                                BigDecimal totalArea = new BigDecimal(modelPlushFilling.getNumber()).multiply(modelPlushFilling.getRatio()).multiply(modelPlushFillingDetail.getSizeTotalArea());
                                measureSum = measureSum.add(totalArea);
                                // 公式：充绒用量= 充绒比例*面积*基码每平方厘米充绒量
                                BigDecimal sizeFillingAmount = modelPlushFilling.getRatio().multiply(modelPlushFillingDetail.getSizeTotalArea()).multiply(basicFillingPerSquareCentimeter);
                                modelPlushFillingDetail.setSizeFillingAmountUsage(sizeFillingAmount);
                            }
                        }
                    }
                    for (ModelPlushFillingDetail modelPlushFillingDetail : modelPlushFillingDetailList1) {
                        // 充绒量
                        BigDecimal measureFillingPerSquareCentimeter = measureSum.multiply(basicFillingPerSquareCentimeter).setScale(4, BigDecimal.ROUND_HALF_UP);
                        modelPlushFillingDetail.setSizeFillingAmount(measureFillingPerSquareCentimeter);
                    }
                });
            }
        }
    }
}
