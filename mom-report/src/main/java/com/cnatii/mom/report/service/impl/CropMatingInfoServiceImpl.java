package com.cnatii.mom.report.service.impl;

import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.client.CropInstructFormClient;
import com.cnatii.mom.common.crop.client.CropInstructSpreaderDetailClothClient;
import com.cnatii.mom.common.crop.client.InstructSpreaderDetailClient;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailClothQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailClothViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailViewDto;
import com.cnatii.mom.common.excel.utils.EasyPoiExcelUtil;
import com.cnatii.mom.common.product.client.ProductCropPlanTimesDetailClient;
import com.cnatii.mom.common.product.client.ProductModelBomClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.report.service.CropMatingInfoService;
import com.cnatii.mom.report.vo.input.poi.EasyPoiCropMatingInfo;
import com.cnatii.mom.report.vo.output.CropMatingGetVo;
import com.cnatii.mom.report.vo.output.CropMatingInfoGetVo;
import com.cnatii.mom.report.vo.output.SpreaderClothInfoGetVo;
import com.cnatii.mom.report.vo.query.CropMatingInfoQueryVo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * @Description: 裁剪配套报表
 * @Author: sxm
 * @Date: 2024/4/10 14:55
 */
@Slf4j
@Service
public class CropMatingInfoServiceImpl implements CropMatingInfoService {

    @Resource
    ProductCropPlanTimesDetailClient planTimesDetailClient;
    @Resource
    InstructSpreaderDetailClient spreaderDetailClient;
    @Resource
    ProductModelClient modelClient;
    @Resource
    ProductModelColourGroupClient modelColourGroupClient;
    @Resource
    CropInstructFormClient cropInstructFormClient;
    @Resource
    CropInstructSpreaderDetailClothClient spreaderDetailClothClient;

    @Resource
    private ProductModelBomClient productModelBomClient;

    /**
     * @Description: 组装裁剪配套主报表
     * @Author: sxm
     * @Date: 2024/4/10 14:55
     */
    @Override
    public CropMatingGetVo cropMatingPrimaryReport(CropMatingInfoQueryVo vo) {
        String modelId = vo.getModelId();
        ModelViewDto modelViewDto = modelClient.queryById(modelId);
        if (modelViewDto == null) {
            throw new ServiceException("未通过当前款号找到款式信息");
        }
        Map<String, String> colorMap = new HashMap<>();
        List<ModelColourGroupViewDto> modelColourGroupViewList = modelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().eqModelId(modelViewDto.getId()).build());
        if (CollUtil.isNotEmpty(modelColourGroupViewList)) {
            colorMap = modelColourGroupViewList.stream().collect(Collectors.toMap(ModelColourGroupViewDto::getColourArticleNo, ModelColourGroupViewDto::getColourDetails));
        }

        // 找裁剪任务
        List<CropInstructFormViewDto> cropInstructFormViewDtoList = cropInstructFormClient.queryList(CropInstructFormQueryDto.builder()
                .modelId(modelId).eqArticleNo(vo.getArticleNo()).eqPartCode(vo.getPartCode()).build());
        if (CollUtil.isEmpty(cropInstructFormViewDtoList)) {
            throw new ServiceException("未找到裁剪任务");
        }
        // 找拉布记录
        List<String> instructFormIdList = cropInstructFormViewDtoList.stream().map(CropInstructFormViewDto::getId).distinct().collect(Collectors.toList());
        List<InstructSpreaderDetailViewDto> spreaderDetailViewDtoList = spreaderDetailClient.queryList(InstructSpreaderDetailQueryDto.builder().instructFormIdList(instructFormIdList).build());
        if (CollUtil.isEmpty(spreaderDetailViewDtoList)) {
            throw new ServiceException("未找到拉布记录");
        }

        //查询 bom对应的物料信息
        HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>();
        List<String> partCodeList = spreaderDetailViewDtoList.stream().map(InstructSpreaderDetailViewDto::getPartCode).distinct().toList();

        modelIdPartCodeGroup.put(modelViewDto.getId(), partCodeList);
        HashMap<String, HashMap<String, String>> colorMapHashMap = productModelBomClient.queryModelBomInstructMap(ModelBomQueryDto.builder().modelId(modelViewDto.getModelId()).modelBomInstructCondition(modelIdPartCodeGroup).build());


        List<CropMatingInfoGetVo> resultVoList = new ArrayList<>();
        Map<String, List<CropInstructFormViewDto>> cropInstructFormMap = cropInstructFormViewDtoList.stream().collect(Collectors.groupingBy(item -> item.getArticleNo() + item.getPartCode()));
        Map<String, List<InstructSpreaderDetailViewDto>> spreaderMap = spreaderDetailViewDtoList.stream().collect(Collectors.groupingBy(item -> item.getArticleNo() + item.getPartCode()));
        Map<String, String> finalColorMap = colorMap;
        List<CropMatingInfoGetVo> finalResultVoList = resultVoList;
        spreaderMap.forEach((Key, list) -> {
            // 出现了面料为空的数据，这里筛选不为空的。
            InstructSpreaderDetailViewDto viewDto = list.stream().filter(item -> StrUtil.isNotBlank(item.getMaterialName())).findFirst().orElse(list.get(0));
            CropMatingInfoGetVo resultVo = new CropMatingInfoGetVo();
            resultVo.setModelCode(vo.getModelCode());
            resultVo.setArticleNo(viewDto.getArticleNo());
            resultVo.setPartCode(viewDto.getPartCode());
            resultVo.setModelId(modelViewDto.getId());
//            resultVo.setMaterialName(viewDto.getMaterialName());
            // 实际用码量
            BigDecimal realityUsedSum = list.stream().map(InstructSpreaderDetailViewDto::getUsedMarker).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
            resultVo.setRealityUsedMarker(realityUsedSum);
            // 应用码数
            if (cropInstructFormMap.containsKey(Key)) {
                List<CropInstructFormViewDto> cropInstructFormList = cropInstructFormMap.get(Key);
                BigDecimal sum = cropInstructFormList.stream().map(CropInstructFormViewDto::getUsedNumber).reduce(BigDecimal.ZERO, BigDecimal::add);
                resultVo.setUsedMarker(sum);
            }
            //领料码数
            resultVo.setPickingMarker(list.stream().map(m -> m.getPickingMarker() == null ? BigDecimal.ZERO : m.getPickingMarker()).reduce(BigDecimal.ZERO, BigDecimal::add));


            // 损耗
            resultVo.setWastage(NumberUtil.sub(realityUsedSum, resultVo.getUsedMarker()));
            // 颜色
            resultVo.setColor(finalColorMap.get(viewDto.getArticleNo()));
            String sizeMarker = cropInstructFormViewDtoList.stream().filter(item -> item.getId().equals(viewDto.getInstructFormId())).findFirst().orElse(null).getSizeMarker();
            resultVo.setSize(initSizeJoin(sizeMarker));
            // 布头数量
            BigDecimal clothHeadNumSum = list.stream().map(InstructSpreaderDetailViewDto::getClothHeadNum).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
            resultVo.setClothHeadNum(clothHeadNumSum);

            //物料名称信息
            String queryBomKey = modelViewDto.getId() + "-" + viewDto.getPartCode() + "-" + viewDto.getArticleNo();
            if (CollUtil.isNotEmpty(colorMapHashMap)){
                HashMap<String, String> hashMap = colorMapHashMap.get(queryBomKey);
                if (hashMap != null){
                    String materialName = hashMap.get("materialName");
                    if (materialName != null){
                        resultVo.setMaterialName(materialName);
                    }

                }

            }


            finalResultVoList.add(resultVo);
        });
        // 按货号和布种排序
        resultVoList.sort(Comparator.comparing(CropMatingInfoGetVo::getArticleNo).thenComparing(CropMatingInfoGetVo::getPartCode));

        CropMatingGetVo resultGetVo = new CropMatingGetVo();
        resultGetVo.setList(resultVoList);
        resultGetVo.setUsedMarkerSum(resultVoList.stream().map(CropMatingInfoGetVo::getUsedMarker).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        resultGetVo.setRealityUsedMarkerSum(resultVoList.stream().map(CropMatingInfoGetVo::getRealityUsedMarker).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        resultGetVo.setWastageSum(resultVoList.stream().map(CropMatingInfoGetVo::getWastage).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        resultGetVo.setClothHeadSum(resultVoList.stream().map(CropMatingInfoGetVo::getClothHeadNum).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        resultGetVo.setPickingMarker(resultVoList.stream().map(CropMatingInfoGetVo::getPickingMarker).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        return resultGetVo;
    }


    /**
     * @Description: 裁剪配套子报表
     * @Author: sxm
     * @Date: 2024/4/10 14:55
     */
    @Override
    public CropMatingGetVo cropMatingLesserReport(CropMatingInfoQueryVo vo) {
        String modelId = vo.getModelId();
        List<CropInstructFormViewDto> instructFormViewDtoList = cropInstructFormClient.queryList(CropInstructFormQueryDto.builder().modelId(modelId).eqArticleNo(vo.getArticleNo()).eqPartCode(vo.getPartCode()).build());
        if (CollUtil.isEmpty(instructFormViewDtoList)) {
            throw new ServiceException("未找到裁剪任务信息");
        }
        // 找拉布记录
        List<String> instructFormIdList = instructFormViewDtoList.stream().map(CropInstructFormViewDto::getId).distinct().collect(Collectors.toList());
        List<InstructSpreaderDetailViewDto> spreaderDetailViewDtoList = spreaderDetailClient.queryList(InstructSpreaderDetailQueryDto.builder().instructFormIdList(instructFormIdList).build());
        if (CollUtil.isEmpty(spreaderDetailViewDtoList)) {
            throw new ServiceException("未找到拉布记录");
        }

        //查询 bom对应的物料信息
        HashMap<String, List<String>> modelIdPartCodeGroup = new HashMap<>();
        List<String> partCodeList = spreaderDetailViewDtoList.stream().map(InstructSpreaderDetailViewDto::getPartCode).distinct().toList();
        CropInstructFormViewDto formViewDto = instructFormViewDtoList.iterator().next();
        modelIdPartCodeGroup.put(formViewDto.getModelId(), partCodeList);
        HashMap<String, HashMap<String, String>> colorMapHashMap = productModelBomClient.queryModelBomInstructMap(ModelBomQueryDto.builder().modelId(formViewDto.getModelId()).modelBomInstructCondition(modelIdPartCodeGroup).build());


        Map<String, CropInstructFormViewDto> cropInstructFormMap = instructFormViewDtoList.stream().collect(Collectors.toMap(CropInstructFormViewDto::getId, Function.identity()));
        Map<String, List<InstructSpreaderDetailViewDto>> spreaderMap = spreaderDetailViewDtoList.stream().collect(Collectors.groupingBy(InstructSpreaderDetailViewDto::getInstructFormId));

        List<CropMatingInfoGetVo> resultVoList = new ArrayList<>();
        List<CropMatingInfoGetVo> finalResultVoList = resultVoList;
        spreaderMap.forEach((instructFormId, list) -> {

            //分配层数
            InstructSpreaderDetailViewDto instructSpreaderDetailViewDto = list.get(0);

            //分配用码量
            BigDecimal allocationUsedMarker = instructSpreaderDetailViewDto.getPlannedUsedMarker().divide(BigDecimal.valueOf(instructSpreaderDetailViewDto.getPlannedStorey()), 3, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(instructSpreaderDetailViewDto.getAllocationStorey()));


            InstructSpreaderDetailViewDto spreaderDetailViewDto = list.get(0);
            CropInstructFormViewDto instructFormViewDto = cropInstructFormMap.get(instructFormId);
            CropMatingInfoGetVo resultVo = new CropMatingInfoGetVo();
            resultVo.setModelCode(instructFormViewDto.getModelCode());
            resultVo.setColor(instructFormViewDto.getItemColour());
            resultVo.setInstructFormId(instructFormId);
            resultVo.setPartCode(spreaderDetailViewDto.getPartCode());
//            resultVo.setMaterialName(spreaderDetailViewDto.getMaterialName());
            resultVo.setTaskNum(instructFormViewDto.getFlowingId());
            resultVo.setSize(initSizeJoin(instructFormViewDto.getSizeMarker()));
            resultVo.setPlannedStorey(instructSpreaderDetailViewDto.getAllocationStorey());
            resultVo.setSizeMarker(instructFormViewDto.getSizeMarkerJoint());
            resultVo.setPlannedQuantity(instructSpreaderDetailViewDto.getAllocationQuantity());
            resultVo.setUsedMarker(allocationUsedMarker);
            // 实际用码量
//            BigDecimal realityUsedSum = list.stream().map(InstructSpreaderDetailViewDto::getUsedMarker).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
            //实际用码量需要计算一下
            BigDecimal realityUsedSum = list.stream().map(m -> m.getPlannedUsedMarker().divide(BigDecimal.valueOf(m.getPlannedStorey()), 3, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(m.getSpreaderStorey()))).reduce(BigDecimal.ZERO, BigDecimal::add);

            resultVo.setRealityUsedMarker(realityUsedSum);
            // 布头数量
            BigDecimal clothHeadNumSum = list.stream().map(InstructSpreaderDetailViewDto::getClothHeadNum).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
            resultVo.setClothHeadNum(clothHeadNumSum);
            //领料码数
            BigDecimal pickingMarker = list.stream().map(InstructSpreaderDetailViewDto::getPickingMarker).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
            resultVo.setPickingMarker(pickingMarker);
            //损耗
            resultVo.setWastage(NumberUtil.sub(NumberUtil.add(allocationUsedMarker , clothHeadNumSum),pickingMarker));

            //仓库备注
            resultVo.setWarehouseMemo(instructSpreaderDetailViewDto.getWarehouseMemo());

            //物料名称信息
            String queryBomKey = instructFormViewDto.getModelId() + "-" + instructFormViewDto.getPartCode() + "-" + instructFormViewDto.getArticleNo();
            if (CollUtil.isNotEmpty(colorMapHashMap)){
                HashMap<String, String> hashMap = colorMapHashMap.get(queryBomKey);
                if (hashMap != null){
                    String materialName = hashMap.get("materialName");
                    if (materialName != null){
                        resultVo.setMaterialName(materialName);
                    }

                }

            }
            finalResultVoList.add(resultVo);
        });
        resultVoList = resultVoList.stream().sorted(Comparator.comparing(CropMatingInfoGetVo::getTaskNum)).collect(Collectors.toList());
        CropMatingGetVo resultGetVo = new CropMatingGetVo();
        resultGetVo.setList(resultVoList);
        resultGetVo.setUsedMarkerSum(resultVoList.stream().map(CropMatingInfoGetVo::getUsedMarker).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        resultGetVo.setRealityUsedMarkerSum(resultVoList.stream().map(CropMatingInfoGetVo::getRealityUsedMarker).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        resultGetVo.setWastageSum(resultVoList.stream().map(CropMatingInfoGetVo::getWastage).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        resultGetVo.setClothHeadSum(resultVoList.stream().map(CropMatingInfoGetVo::getClothHeadNum).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        resultGetVo.setPickingMarker(resultVoList.stream().map(CropMatingInfoGetVo::getPickingMarker).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        return resultGetVo;
    }


    /**
     * @Description: 裁剪配套裁剪任务卷包明细报表
     * @Author: sxm
     * @Date: 2024/4/10 14:55
     */
    @Override
    public CropMatingGetVo spreaderDetailClothReport(List<String> instructFormIdList) {
        List<CropInstructFormViewDto> instructFormViewDtoList = cropInstructFormClient.queryList(CropInstructFormQueryDto.builder().idList(instructFormIdList).build());
        if (CollUtil.isEmpty(instructFormViewDtoList)) {
            throw new ServiceException("未找到裁剪任务信息");
        }
        Map<String, CropInstructFormViewDto> instructFormMap = instructFormViewDtoList.stream().collect(Collectors.toMap(CropInstructFormViewDto::getId, Function.identity()));
        List<InstructSpreaderDetailClothViewDto> spreaderDetailClothViewDtoList = spreaderDetailClothClient.queryList(InstructSpreaderDetailClothQueryDto.builder().instructFormIdList(instructFormIdList).build());
        if (CollUtil.isEmpty(spreaderDetailClothViewDtoList)) {
            return null;
        }
        List<SpreaderClothInfoGetVo> clothList = new ArrayList<>();
        List<SpreaderClothInfoGetVo> finalClothList = clothList;
        spreaderDetailClothViewDtoList.forEach(item -> {
            CropInstructFormViewDto instructFormViewDto = instructFormMap.get(item.getInstructFormId());
            SpreaderClothInfoGetVo resultVo = new SpreaderClothInfoGetVo();
            resultVo.setTaskNum(instructFormViewDto.getFlowingId());
            resultVo.setSize(initSizeJoin(instructFormViewDto.getSizeMarker()));
            resultVo.setRollsNumber(item.getRollsNumber());
            resultVo.setCylinderNumber(item.getCylinderNumber());
            resultVo.setYardLength(item.getYardLength());
            resultVo.setClothUsedMarker(item.getClothUsedMarker());
            resultVo.setClothSpreaderStorey(item.getClothSpreaderStorey());
            resultVo.setClothHeadNum(item.getClothHeadNum());
            resultVo.setClothUnderdistributionNum(item.getClothUnderdistributionNum());
            resultVo.setClothPickingMarker(item.getClothPickingMarker());
            //领料码数，为了和其他表统一子弹
            resultVo.setPickingMarker(item.getClothPickingMarker());
            finalClothList.add(resultVo);
        });
        clothList = clothList.stream().sorted(Comparator.comparing(SpreaderClothInfoGetVo::getTaskNum)).collect(Collectors.toList());
        CropMatingGetVo resultGetVo = new CropMatingGetVo();
        resultGetVo.setClothList(clothList);
        resultGetVo.setRealityUsedMarkerSum(clothList.stream().map(SpreaderClothInfoGetVo::getClothUsedMarker).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        resultGetVo.setSpreaderStoreySum(clothList.stream().filter(item -> item.getClothSpreaderStorey() != null).mapToInt(SpreaderClothInfoGetVo::getClothSpreaderStorey).sum());
        resultGetVo.setClothHeadSum(clothList.stream().map(SpreaderClothInfoGetVo::getClothHeadNum).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        resultGetVo.setClothUnderdistributionSum(clothList.stream().map(SpreaderClothInfoGetVo::getClothUnderdistributionNum).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        resultGetVo.setPickingMarker(clothList.stream().map(SpreaderClothInfoGetVo::getPickingMarker).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        return resultGetVo;
    }


    /**
     * @Description: 裁剪配套主报表导出
     * @Author: sxm
     * @Date: 2024/4/10 14:55
     */
    @Override
    public void cropMatingPrimaryReportExport(CropMatingInfoQueryVo vo, HttpServletResponse response) {
        CropMatingGetVo cropMatingGetVo = cropMatingPrimaryReport(vo);
        if (cropMatingGetVo == null) {
            return;
        }
        List<EasyPoiCropMatingInfo> easyPoiList = BeanUtil.copyToList(cropMatingGetVo.getList(), EasyPoiCropMatingInfo.class);
        for (int i = 0; i < easyPoiList.size(); i++) {
            easyPoiList.get(i).setSerialNumber(i + 1);
        }
        try {
            ExportParams exportParams = new ExportParams();
            EasyPoiExcelUtil.exportExcel(easyPoiList, EasyPoiCropMatingInfo.class, vo.getModelCode(), exportParams, response);
        } catch (IOException e) {
            throw new ServiceException("导出失败");
        }
    }

    /**
     * @Description: 解析尺码
     * @Author: sxm
     * @Date: 2024/4/11 9:20
     */
    private String initSizeJoin(String sizeMarker) {
        if (StrUtil.isBlank(sizeMarker)) {
            return null;
        }
        List<String> size = new ArrayList<>();
        String[] split = sizeMarker.split(",");
        for (String str : split) {
            String[] split1 = str.split("\\*");
            size.add(split1[0]);
        }
        return StrUtil.join("/", size);
    }


}
