package com.cnatii.mom.report.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.report.dto.add.CostAnalysisSummaryAddDto;
import com.cnatii.mom.common.report.dto.query.CostAnalysisSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.CostAnalysisSummaryViewDto;
import com.cnatii.mom.report.biz.CostAnalysisSummaryBiz;
import com.cnatii.mom.report.entity.CostAnalysisSummary;
import com.cnatii.mom.report.mapper.CostAnalysisSummaryMapper;
import com.cnatii.mom.report.service.CostAnalysisSummaryService;
import com.cnatii.mom.report.vo.export.PoiCostAnalysisSummaryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 成本分析汇总表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-11-06
 */
@Service
public class CostAnalysisSummaryServiceImpl implements CostAnalysisSummaryService {

    @Resource
    private CostAnalysisSummaryBiz biz;

    @Resource
    private ProductModelClient productModelClient;

    /**
     * 分页查询成本分析汇总表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link CostAnalysisSummaryViewDto }>
     */
    @Override
    public PageInfo<CostAnalysisSummaryViewDto> queryPage(CostAnalysisSummaryQueryDto queryDto) {
        //见查参数
        checkParam(queryDto);
        //拼装参数
        ModelQueryDto modelQueryDto = initParam(queryDto);
        PageInfo<ModelViewDto> pageInfo = productModelClient.queryModelPage(modelQueryDto);
        if (pageInfo == null) {
            return null;
        }
        //获取款式主键列表
        if (CollUtil.isEmpty(pageInfo.getList())){
            return null;
        }
        List<String> modelCodeList = pageInfo.getList().stream().map(ModelViewDto::getModelCode).toList();
        //结果转换
        PageInfo<CostAnalysisSummaryViewDto> resultPageInfo = CostAnalysisSummaryMapper.INSTANCE.modelPage2ViewPage(pageInfo);
        //获取补充字段
        initComputeField(modelCodeList, resultPageInfo.getList());
        return resultPageInfo;
    }

    /**
     * 导出excel
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    @Override
    public void exportExcel(CostAnalysisSummaryQueryDto queryDto, HttpServletResponse response) {
        //校验参数
        checkParam(queryDto);
        //拼装参数
        ModelQueryDto modelQueryDto = initParam(queryDto);
        //查询款式列表
        List<ModelViewDto> modelList = productModelClient.queryModelSimpleList(modelQueryDto);
        //获取款式主键
        if (CollUtil.isEmpty(modelList)) {
            throw new CheckedException("没有可以导出的数据");
        }
        List<String> modelCodeList = modelList.stream().map(ModelViewDto::getModelCode).toList();
        //结果转换
        List<CostAnalysisSummaryViewDto> costList = CostAnalysisSummaryMapper.INSTANCE.modelList2ViewList(modelList);
        //获取补充字段
        initComputeField(modelCodeList, costList);
        //转换导出对象
        List<PoiCostAnalysisSummaryVo> poiList = CostAnalysisSummaryMapper.INSTANCE.viewList2PoiList(costList);
        ExcelUtil.exportExcel(poiList, LocalDate.now() + "成本分析汇总表", PoiCostAnalysisSummaryVo.class, response);
    }


    /**
     * 导入excel
     *
     * @param file 文件
     */
    @Override
    public void importExcel(MultipartFile file) {

        InputStream inputStream = null;
        List<PoiCostAnalysisSummaryVo> importList;
        try {
            inputStream = file.getInputStream();
            ImportParams importParams = new ImportParams();
            importList = ExcelImportUtil.importExcel(inputStream, PoiCostAnalysisSummaryVo.class, importParams);
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        } catch (Exception e) {
            throw new CheckedException("导入失败");
        }
        importList = importList.stream().filter(i -> StrUtil.isNotBlank(i.getModelCode())).toList();
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }
        //校验是否存在款号重复的数据
        List<String> errorMessage = new ArrayList<>();
        importList.stream().collect(Collectors.groupingBy(PoiCostAnalysisSummaryVo::getModelCode)).forEach((modelCode, tmpList) -> {
            if (tmpList.size() > 1) {
                errorMessage.add(modelCode);
            }
        });
        if (CollUtil.isNotEmpty(errorMessage)) {
            throw new CheckedException("款号 : " + String.join(",", errorMessage) + " 在表格内重复，请检查");
        }
        //区分出新增和修改的记录
        List<String> modelCodeList = importList.stream().map(PoiCostAnalysisSummaryVo::getModelCode).toList();
        Map<String, CostAnalysisSummary> costMap = getCostMap(modelCodeList);
        List<CostAnalysisSummaryAddDto> addList = new ArrayList<>();
        List<CostAnalysisSummary> updateList = new ArrayList<>();
        //如果map为空则全为新增
        if (CollUtil.isNotEmpty(costMap)) {
            List<String> existModelCodeList = new ArrayList<>(costMap.keySet());
            for (PoiCostAnalysisSummaryVo summaryVo : importList) {
                if (existModelCodeList.contains(summaryVo.getModelCode())) {
                    CostAnalysisSummary costAnalysisSummary = costMap.get(summaryVo.getModelCode());
                    costAnalysisSummary.setLargeProductionSah(summaryVo.getLargeProductionSah());
                    costAnalysisSummary.setRetailPrice(summaryVo.getRetailPrice());
                    costAnalysisSummary.setFobPrice(summaryVo.getFobPrice());
                    costAnalysisSummary.setCostPerMinute(summaryVo.getCostPerMinute());
                    costAnalysisSummary.setCostPerMinuteStandard(summaryVo.getCostPerMinuteStandard());
                    costAnalysisSummary.setMatchingModelOrderEfficiencyRange(summaryVo.getMatchingModelOrderEfficiencyRange());
                    costAnalysisSummary.setStandardModelOrderEfficiencyRange(summaryVo.getStandardModelOrderEfficiencyRange());
                    costAnalysisSummary.setFitGst(summaryVo.getFitGst());
                    costAnalysisSummary.setCutGst(summaryVo.getCutGst());
                    costAnalysisSummary.setSewGst(summaryVo.getSewGst());
                    costAnalysisSummary.setPackGst(summaryVo.getPackGst());
                    costAnalysisSummary.setQuotedTotalHours(computeQuotedTotalHours(summaryVo.getFitGst(), summaryVo.getCutGst(), summaryVo.getSewGst(), summaryVo.getPackGst()));
                    costAnalysisSummary.setLaborCostQuote(computeLaborCostQuote(summaryVo.getFitGst(), summaryVo.getCutGst(), summaryVo.getSewGst(), summaryVo.getPackGst(),
                            summaryVo.getCostPerMinuteStandard(), summaryVo.getStandardModelOrderEfficiencyRange(), summaryVo.getCostPerMinute(),
                            summaryVo.getMatchingModelOrderEfficiencyRange()));
                    costAnalysisSummary.setTotalProcessingFeeRate(computeTotalProcessingFeeRate(summaryVo.getRetailPrice(), summaryVo.getFobPrice()));
                    costAnalysisSummary.setPerCapitaProduction(computePerCapitaProduction(costAnalysisSummary.getLaborCostQuote()));
                    updateList.add(costAnalysisSummary);
                }
            }
        }
        List<String> existModelCode = updateList.stream().map(CostAnalysisSummary::getModelCode).toList();
        for (PoiCostAnalysisSummaryVo poiVo : importList) {
            if (!existModelCode.contains(poiVo.getModelCode())) {
                CostAnalysisSummaryAddDto addDto = CostAnalysisSummaryMapper.INSTANCE.poi2AddDto(poiVo);
                addDto.setQuotedTotalHours(computeQuotedTotalHours(poiVo.getFitGst(), poiVo.getCutGst(), poiVo.getSewGst(), poiVo.getPackGst()));
                addDto.setLaborCostQuote(computeLaborCostQuote(poiVo.getFitGst(), poiVo.getCutGst(), poiVo.getSewGst(), poiVo.getPackGst(),
                        poiVo.getCostPerMinuteStandard(), poiVo.getStandardModelOrderEfficiencyRange(), poiVo.getCostPerMinute(),
                        poiVo.getMatchingModelOrderEfficiencyRange()));
                addDto.setTotalProcessingFeeRate(computeTotalProcessingFeeRate(poiVo.getRetailPrice(), poiVo.getFobPrice()));
                addDto.setPerCapitaProduction(computePerCapitaProduction(addDto.getLaborCostQuote()));
                addList.add(addDto);
            }
        }
        if (CollUtil.isNotEmpty(updateList)) {
            biz.updateBatchById(updateList);
        }
        if (CollUtil.isNotEmpty(addList)) {
            biz.batchAdd(addList);
        }
    }


    /**
     * 报价总工时
     *
     * @param fitGst  适合gst
     * @param cutGst  切割gst
     * @param sewGst  缝纫gst
     * @param packGst 包装gst
     * @return {@link BigDecimal }
     */
    private BigDecimal computeQuotedTotalHours(BigDecimal fitGst, BigDecimal cutGst, BigDecimal sewGst, BigDecimal packGst) {
        if (fitGst == null) {
            fitGst = BigDecimal.ZERO;
        }
        if (cutGst == null) {
            cutGst = BigDecimal.ZERO;
        }
        if (sewGst == null) {
            sewGst = BigDecimal.ZERO;
        }
        if (packGst == null) {
            packGst = BigDecimal.ZERO;
        }
        return fitGst.add(cutGst).add(sewGst).add(packGst);
    }


    /**
     * 报价工费=
     * {
     * (裁(GST）+车缝(GST）+包（GST））*每分钟含税成本（常规款））/常规款订单区间效率
     * }
     * +贴合(GST）*每分钟含税成本贴合款/每分钟含税成本贴合款
     *
     * @param fitGst                            适合gst
     * @param cutGst                            切割gst
     * @param sewGst                            缝纫gst
     * @param packGst                           包装gst
     * @param costPerMinuteStandard             每分钟成本标准
     * @param standardModelOrderEfficiencyRange 标准型号订单效率范围
     * @param costPerMinute                     每分钟成本
     * @param matchingModelOrderEfficiencyRange 匹配模型订单效率范围
     * @return {@link BigDecimal }
     */
    private BigDecimal computeLaborCostQuote(BigDecimal fitGst, BigDecimal cutGst, BigDecimal sewGst, BigDecimal packGst,
                                             BigDecimal costPerMinuteStandard, BigDecimal standardModelOrderEfficiencyRange,
                                             BigDecimal costPerMinute, BigDecimal matchingModelOrderEfficiencyRange) {
        if (fitGst == null) {
            fitGst = BigDecimal.ZERO;
        }
        if (cutGst == null) {
            cutGst = BigDecimal.ZERO;
        }
        if (sewGst == null) {
            sewGst = BigDecimal.ZERO;
        }
        if (packGst == null) {
            packGst = BigDecimal.ZERO;
        }
        if (costPerMinuteStandard == null) {
            costPerMinuteStandard = BigDecimal.ZERO;
        }
        if (standardModelOrderEfficiencyRange == null) {
            standardModelOrderEfficiencyRange = BigDecimal.ZERO;
        }
        if (costPerMinute == null) {
            costPerMinute = BigDecimal.ZERO;
        }
        if (matchingModelOrderEfficiencyRange == null) {
            matchingModelOrderEfficiencyRange = BigDecimal.ZERO;
        }
        BigDecimal before = BigDecimal.ZERO;
        BigDecimal after = BigDecimal.ZERO;
        if (standardModelOrderEfficiencyRange.compareTo(BigDecimal.ZERO) > 0) {
            before = fitGst.add(cutGst).add(sewGst).add(packGst).multiply(costPerMinuteStandard).divide(standardModelOrderEfficiencyRange, 2, RoundingMode.HALF_UP);
        }
        if (costPerMinuteStandard.compareTo(BigDecimal.ZERO) > 0) {
            after = matchingModelOrderEfficiencyRange.multiply(costPerMinute).divide(costPerMinuteStandard, 2, RoundingMode.HALF_UP);
        }
        return before.add(after);
    }


    /**
     * 计算总加工占比
     *
     * @param retailPrice 零售价格
     * @param fobPrice    离岸价格
     * @return {@link BigDecimal }
     */
    private BigDecimal computeTotalProcessingFeeRate(BigDecimal retailPrice, BigDecimal fobPrice){
        if (retailPrice == null || BigDecimal.ZERO.compareTo(retailPrice) == 0) {
            return BigDecimal.ZERO;
        }
        if (fobPrice == null) {
            retailPrice = BigDecimal.ZERO;
        }
        return NumberUtil.div(fobPrice,retailPrice, 2, RoundingMode.HALF_UP);
    }


    /**
     * 计算生产人均台产
     *
     * @return {@link BigDecimal }
     */
    private BigDecimal computePerCapitaProduction(BigDecimal laborCostQuote) {
        if (laborCostQuote == null || BigDecimal.ZERO.compareTo(laborCostQuote) == 0) {
            return BigDecimal.ZERO;
        }
        return new BigDecimal("230").divide(laborCostQuote.multiply(new BigDecimal("0.38")).divide(new BigDecimal("1.13"), 2, RoundingMode.HALF_UP), 2, RoundingMode.HALF_UP);
    }

    /**
     * 初始化参数
     *
     * @param queryDto 查询dto
     * @return {@link ModelQueryDto }
     */
    private ModelQueryDto initParam(CostAnalysisSummaryQueryDto queryDto) {
        ModelQueryDto modelQueryDto = new ModelQueryDto();
        modelQueryDto.setEqQuarterDictionaryDetailCode(queryDto.getQuarterDictionaryDetailCode());
        modelQueryDto.setEqBrandId(queryDto.getBrandId());
        modelQueryDto.setModelCode(queryDto.getModelCode());
        return modelQueryDto;
    }

    /**
     * 检查参数
     *
     * @param queryDto 查询dto
     */
    private void checkParam(CostAnalysisSummaryQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getQuarterDictionaryDetailCode()) || StrUtil.isBlank(queryDto.getBrandId())) {
            throw new CheckedException("品牌/季度是必填的查询字段");
        }
    }


    /**
     * 初始化导入及计算字段
     *
     * @param modelIdList 型号id列表
     * @param costList    成本清单
     */
    private void initComputeField(List<String> modelIdList, List<CostAnalysisSummaryViewDto> costList) {
        Map<String, CostAnalysisSummary> costMap = getCostMap(modelIdList);
        for (CostAnalysisSummaryViewDto viewDto : costList) {
            if (CollUtil.isNotEmpty(costMap) && costMap.containsKey(viewDto.getModelCode())) {
                CostAnalysisSummary costAnalysisSummary = costMap.get(viewDto.getModelCode());
                viewDto.setLargeProductionSah(costAnalysisSummary.getLargeProductionSah());
                viewDto.setRetailPrice(costAnalysisSummary.getRetailPrice());
                viewDto.setFobPrice(costAnalysisSummary.getFobPrice());
                viewDto.setCostPerMinute(costAnalysisSummary.getCostPerMinute());
                viewDto.setCostPerMinuteStandard(costAnalysisSummary.getCostPerMinuteStandard());
                viewDto.setMatchingModelOrderEfficiencyRange(costAnalysisSummary.getMatchingModelOrderEfficiencyRange());
                viewDto.setStandardModelOrderEfficiencyRange(costAnalysisSummary.getStandardModelOrderEfficiencyRange());
                viewDto.setFitGst(costAnalysisSummary.getFitGst());
                viewDto.setCutGst(costAnalysisSummary.getCutGst());
                viewDto.setSewGst(costAnalysisSummary.getSewGst());
                viewDto.setPackGst(costAnalysisSummary.getPackGst());
                viewDto.setQuotedTotalHours(costAnalysisSummary.getQuotedTotalHours());
                viewDto.setLaborCostQuote(costAnalysisSummary.getLaborCostQuote());
                viewDto.setTotalProcessingFeeRate(costAnalysisSummary.getTotalProcessingFeeRate());
                viewDto.setPerCapitaProduction(costAnalysisSummary.getPerCapitaProduction());
            }
        }
    }

    private Map<String, CostAnalysisSummary> getCostMap(List<String> modelIdList) {
        List<CostAnalysisSummary> costAnalysisSummaries = biz.queryList(CostAnalysisSummaryQueryDto.builder().modelCodeList(modelIdList).build());
        Map<String, CostAnalysisSummary> costMap = null;
        if (CollUtil.isNotEmpty(costAnalysisSummaries)) {
            costMap = costAnalysisSummaries.stream().collect(Collectors.toMap(CostAnalysisSummary::getModelCode, Function.identity()));
        }
        return costMap;
    }

}
