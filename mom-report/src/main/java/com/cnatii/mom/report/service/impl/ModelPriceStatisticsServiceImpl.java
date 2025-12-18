package com.cnatii.mom.report.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.product.AnalysisArticleSyncFlag;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.enums.product.DisableFlag;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.product.client.ModelAnalysisArticleStatusClient;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleStatusQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleStatusViewDto;
import com.cnatii.mom.common.report.dto.add.ModelPriceStatisticsAddDto;
import com.cnatii.mom.common.report.dto.query.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.report.biz.*;
import com.cnatii.mom.report.entity.*;
import com.cnatii.mom.report.mapper.ModelPriceStatisticsMapper;
import com.cnatii.mom.report.service.ModelPriceStatisticsService;
import com.cnatii.mom.report.vo.input.poi.EasyPoiModelPriceStatisticsVo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 货号工价统计表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Service
public class ModelPriceStatisticsServiceImpl implements ModelPriceStatisticsService {

    @Resource
    private ModelPriceStatisticsBiz biz;

    @Resource
    private CuttingPriceMaintainBiz cuttingPriceMaintainBiz;

    @Resource
    private PatchworkPriceMaintainBiz patchworkPriceMaintainBiz;

    @Resource
    private ModelAnalysisArticleStatusClient modelAnalysisArticleStatusClient;

    @Resource
    private OutsidePriceMaintainBiz outsidePriceMaintainBiz;

    @Resource
    private PriceMaintainBiz priceMaintainBiz;

    @Resource
    private BundlePriceMaintainBiz bundlePriceMaintainBiz;

    /**
     * 导入excel
     *
     * @param file 文件
     */
    @Override
    public void importExcel(MultipartFile file) {
        ImportParams params = new ImportParams();
        List<EasyPoiModelPriceStatisticsVo> importList = null;
        try {
            importList = ExcelImportUtil.importExcel(file.getInputStream(), EasyPoiModelPriceStatisticsVo.class, params);
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }
        List<ModelPriceStatisticsAddDto> batchAddList = ModelPriceStatisticsMapper.INSTANCE.poiList2AddList(importList);
        if (CollUtil.isNotEmpty(batchAddList)) {
            biz.batchAdd(batchAddList);
        }
    }

    /**
     * 导出excel
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    @Override
    public void exportExcel(ModelPriceStatisticsQueryDto queryDto, HttpServletResponse response) {
        List<ModelPriceStatistics> modelPriceStatistics = biz.queryList(queryDto);
        if (CollUtil.isEmpty(modelPriceStatistics)) {
            throw new CheckedException("没有可以导出得数据");
        }
        List<EasyPoiModelPriceStatisticsVo> exportList = ModelPriceStatisticsMapper.INSTANCE.entityList2PoiList(modelPriceStatistics);
        ExcelUtil.exportExcel(exportList, LocalDate.now() + "货号工价统计表", EasyPoiModelPriceStatisticsVo.class, response);
    }

    /**
     * 同步工价信息
     *
     * @param queryDto 查询dto
     */
    @Override
    public void synchronizeLaborPriceInformation(ModelPriceStatisticsQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getMonth())) {
            throw new CheckedException("请选择月份");
        }
        SyncPriceParamMap result = getSyncPriceParamMap(queryDto);

        //写入单价
        for (ModelPriceStatistics modelPriceStatistic : result.modelPriceStatistics()) {
            syncSetModelPriceStatistic(result, modelPriceStatistic);
            //线外
            getXwWages(result, modelPriceStatistic);
            modelPriceStatistic.setUpdater(LoginHelper.getUserId());
            modelPriceStatistic.setUpdateName(LoginHelper.getUsername());
            modelPriceStatistic.setUpdateTime(LocalDateTime.now());
        }
        if (CollUtil.isNotEmpty(result.modelPriceStatistics())) {
            biz.updateBatchById(result.modelPriceStatistics());
        }
    }


    private SyncPriceParamMap getSyncPriceParamMap(ModelPriceStatisticsQueryDto queryDto) {
        //同步月份
        String month = queryDto.getMonth();
        //查询基底数据
        List<ModelPriceStatistics> modelPriceStatistics = biz.queryList(ModelPriceStatisticsQueryDto.builder().month(month).build());
        if (CollUtil.isEmpty(modelPriceStatistics)) {
            throw new CheckedException("请先提前导入数据");
        }
        //查询的货号列表
        List<String> articleNoList = modelPriceStatistics.stream().map(ModelPriceStatistics::getArticleNo).distinct().toList();

        //获取裁剪单价
        List<CuttingPriceMaintain> cuttingPriceMaintains = cuttingPriceMaintainBiz.queryList(CuttingPriceMaintainQueryDto.builder().month(month).build());
        Map<String, CuttingPriceMaintain> cuttingPriceMaintainMap = null;
        if (CollUtil.isNotEmpty(cuttingPriceMaintains)) {
            cuttingPriceMaintainMap = cuttingPriceMaintains.stream().collect(Collectors.toMap(CuttingPriceMaintain::getModelCode, Function.identity()));
        }
        //补片/换片单价
        List<PatchworkPriceMaintain> patchworkPriceMaintains = patchworkPriceMaintainBiz.queryList(PatchworkPriceMaintainQueryDto.builder().month(month).build());
        Map<String, PatchworkPriceMaintain> patchworkPriceMaintainMap = null;
        if (CollUtil.isNotEmpty(patchworkPriceMaintains)) {
            patchworkPriceMaintainMap = patchworkPriceMaintains.stream().collect(Collectors.toMap(PatchworkPriceMaintain::getModelCode, Function.identity()));
        }
        //验片
        List<PriceMaintain> priceMaintains = priceMaintainBiz.queryList(PriceMaintainQueryDto.builder().month(month).build());
        Map<String, PriceMaintain> priceMaintainMap = null;
        if (CollUtil.isNotEmpty(priceMaintains)) {
            priceMaintainMap = priceMaintains.stream().collect(Collectors.toMap(PriceMaintain::getModelCode, Function.identity()));
        }
        //车缝工价
        List<ModelAnalysisArticleStatusViewDto> modelAnalysisArticleStatusViewDtoList = modelAnalysisArticleStatusClient.queryArticleWagesList(ModelAnalysisArticleStatusQueryDto.builder()
                .disableFlag(DisableFlag.ABLE.getCode()).stage(AnalysisStage.WAGES_CREATE.getCode())
                .syncFlag(AnalysisArticleSyncFlag.SYNC.getCode()).articleNoList(articleNoList).build());
        Map<String, BigDecimal> wagesMap = null;
        if (CollUtil.isNotEmpty(modelAnalysisArticleStatusViewDtoList)) {
            wagesMap = modelAnalysisArticleStatusViewDtoList.stream().collect(Collectors.toMap(ModelAnalysisArticleStatusViewDto::getArticleNo, ModelAnalysisArticleStatusViewDto::getWages));
        }
        //线外工序工价
        List<OutsidePriceMaintain> outsidePriceMaintains = outsidePriceMaintainBiz.queryList(OutsidePriceMaintainQueryDto.builder().month(month).build());
        Map<String, List<OutsidePriceMaintain>> outsidePriceMap = null;
        if (CollUtil.isNotEmpty(outsidePriceMaintains)) {
            outsidePriceMap = outsidePriceMaintains.stream().collect(Collectors.groupingBy(OutsidePriceMaintain::getModelCode));
        }
        //车捆条
        List<BundlePriceMaintain> bundlePriceMaintains = bundlePriceMaintainBiz.queryList(BundlePriceMaintainQueryDto.builder().month(month).build());
        Map<String, BundlePriceMaintain> bundlePriceMaintainMap = null;
        if (CollUtil.isNotEmpty(bundlePriceMaintains)) {
            bundlePriceMaintainMap = bundlePriceMaintains.stream().collect(Collectors.toMap(BundlePriceMaintain::getModelCode, Function.identity()));
        }
        SyncPriceParamMap result = new SyncPriceParamMap(modelPriceStatistics, cuttingPriceMaintainMap, patchworkPriceMaintainMap, priceMaintainMap, wagesMap, outsidePriceMap, bundlePriceMaintainMap);
        return result;
    }

    private record SyncPriceParamMap(List<ModelPriceStatistics> modelPriceStatistics, Map<String, CuttingPriceMaintain> cuttingPriceMaintainMap, Map<String, PatchworkPriceMaintain> patchworkPriceMaintainMap, Map<String, PriceMaintain> priceMaintainMap, Map<String, BigDecimal> wagesMap, Map<String, List<OutsidePriceMaintain>> outsidePriceMap, Map<String, BundlePriceMaintain> bundlePriceMaintainMap) {
    }


    private void syncSetModelPriceStatistic(SyncPriceParamMap result, ModelPriceStatistics modelPriceStatistic) {
        //裁剪单价
        if (CollUtil.isNotEmpty(result.cuttingPriceMaintainMap()) && result.cuttingPriceMaintainMap().containsKey(modelPriceStatistic.getModelCode())) {
            modelPriceStatistic.setCuttingBedUnitPrice(result.cuttingPriceMaintainMap().get(modelPriceStatistic.getModelCode()).getCuttingPrice());
        }
        //补片
        if (CollUtil.isNotEmpty(result.patchworkPriceMaintainMap()) && result.patchworkPriceMaintainMap().containsKey(modelPriceStatistic.getModelCode())) {
            modelPriceStatistic.setPatchworkUnitPrice(result.patchworkPriceMaintainMap().get(modelPriceStatistic.getModelCode()).getPatchworkLaborPrice());
        }
        //验片
        if (CollUtil.isNotEmpty(result.priceMaintainMap()) && result.priceMaintainMap().containsKey(modelPriceStatistic.getModelCode())) {
            modelPriceStatistic.setUnitPriceOfInspectedPieces(result.priceMaintainMap().get(modelPriceStatistic.getModelCode()).getUnitPriceOfInspectedPieces());
        }
        //车缝
        if (CollUtil.isNotEmpty(result.wagesMap()) && result.wagesMap().containsKey(modelPriceStatistic.getArticleNo())) {
            modelPriceStatistic.setSewingUnitPrice(result.wagesMap().get(modelPriceStatistic.getArticleNo()));
        }
        //车捆条
        if (CollUtil.isNotEmpty(result.bundlePriceMaintainMap()) && result.bundlePriceMaintainMap().containsKey(modelPriceStatistic.getModelCode())) {
            modelPriceStatistic.setSeamingBindingUnitPrice(result.bundlePriceMaintainMap().get(modelPriceStatistic.getModelCode()).getBundlePrice());
        }
    }

    private void getXwWages(SyncPriceParamMap result, ModelPriceStatistics modelPriceStatistic) {
        if (CollUtil.isNotEmpty(result.outsidePriceMap()) && result.outsidePriceMap().containsKey(modelPriceStatistic.getModelCode())) {
            List<OutsidePriceMaintain> outsidePriceMaintainList = result.outsidePriceMap().get(modelPriceStatistic.getModelCode());
            outsidePriceMaintainList.stream().collect(Collectors.groupingBy(OutsidePriceMaintain::getWorkshopName)).forEach((workshop, tmpList) -> {
                BigDecimal wages = tmpList.stream().map(OutsidePriceMaintain::getAutomatedMachineLaborPrice).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
                switch (workshop) {
                    case "模板机":
                        modelPriceStatistic.setTemplateMachineUnitPrice(wages);
                        break;
                    case "充绒":
                        modelPriceStatistic.setDownFillingUnitPrice(wages);
                        break;
                    case "配套线外组":
                        modelPriceStatistic.setAccessoryLineExternalTeamUnitPrice(wages);
                        break;
                    case "大烫":
                        modelPriceStatistic.setLargeIroningUnitPrice(wages);
                        break;
                    case "包装":
                        modelPriceStatistic.setPackagingUnitPrice(wages);
                        break;
                    case "烫画":
                        modelPriceStatistic.setHeatTransferUnitPrice(wages);
                        break;
                    case "贴膜":
                    case "冲孔":
                    case "激光切":
                        modelPriceStatistic.setLaminationLaborPrice(modelPriceStatistic.getLaminationLaborPrice().add(wages));
                        break;
                    case "无缝":
                    case "热压":
                        modelPriceStatistic.setHeatPressLaborPrice(modelPriceStatistic.getHeatPressLaborPrice().add(wages));
                        break;
                    default:
                        break;
                }
            });
        }
    }
}
