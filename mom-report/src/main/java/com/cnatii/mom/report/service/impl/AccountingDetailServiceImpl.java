package com.cnatii.mom.report.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.data.client.BrandStandardRatioClient;
import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.BrandStandardRatioQueryDto;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.BrandStandardRatioViewDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.client.OrderDetailsClient;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.common.report.dto.add.AccountingDetailAddDto;
import com.cnatii.mom.common.report.dto.query.AccountingDetailQueryDto;
import com.cnatii.mom.common.report.dto.query.ModelPriceStatisticsQueryDto;
import com.cnatii.mom.common.report.dto.view.AccountingDetailViewDto;
import com.cnatii.mom.report.biz.AccountingDetailBiz;
import com.cnatii.mom.report.biz.ModelPriceStatisticsBiz;
import com.cnatii.mom.report.entity.AccountingDetail;
import com.cnatii.mom.report.entity.ModelPriceStatistics;
import com.cnatii.mom.report.mapper.AccountingDetailMapper;
import com.cnatii.mom.report.service.AccountingDetailService;
import com.cnatii.mom.report.vo.input.poi.EasyPoiAccountingDetailVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 核算明细表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Service
public class AccountingDetailServiceImpl implements AccountingDetailService {

    @Resource
    private AccountingDetailBiz biz;

    @Resource
    private ModelPriceStatisticsBiz modelPriceStatisticsBiz;

    @Resource
    private OrderDetailsClient orderDetailsClient;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private BrandStandardRatioClient brandStandardRatioClient;

    @Resource
    private DataBrandClient dataBrandClient;

    /**
     * 导入excel
     *
     * @param file 文件
     */
    @Override
    public void importExcel(MultipartFile file) {
        ImportParams params = new ImportParams();
        List<EasyPoiAccountingDetailVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(file.getInputStream(), EasyPoiAccountingDetailVo.class, params);
        } catch (Exception e) {
            throw new CheckedException("导入失败");
        }
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }
        List<String> modelCodeList = importList.stream().map(EasyPoiAccountingDetailVo::getModelCode).distinct().toList();
        List<AccountingDetail> accountingDetails = biz.queryList(AccountingDetailQueryDto.builder().modelCodeList(modelCodeList).build());
        if (CollUtil.isNotEmpty(accountingDetails)) {
            throw new CheckedException("款:" + accountingDetails.stream().map(AccountingDetail::getModelCode).collect(Collectors.joining(",")) + " 已存在，无需重复导入");
        }
        List<AccountingDetailAddDto> batchAddList = AccountingDetailMapper.INSTANCE.easyPoiList2AddList(importList);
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
    public void exportExcel(AccountingDetailQueryDto queryDto, HttpServletResponse response) {
        List<AccountingDetail> accountingDetails = biz.queryList(queryDto);
        if (CollUtil.isEmpty(accountingDetails)) {
            throw new CheckedException("没有可以导出得数据");
        }
        List<EasyPoiAccountingDetailVo> exportList = AccountingDetailMapper.INSTANCE.entityList2PoiList(accountingDetails);
        ExcelUtil.exportExcel(exportList, LocalDate.now() + "核算明细表", EasyPoiAccountingDetailVo.class, response);
    }

    /**
     * 数据匹配
     *
     * @param queryDto 查询dto
     */
    @Override
    public void dataMatching(AccountingDetailQueryDto queryDto) {
        //校验查询条件
        if (StrUtil.isBlank(queryDto.getMonth()) && StrUtil.isBlank(queryDto.getModelCode())) {
            throw new CheckedException("请输入任意一个查询条件月度/款号");
        }
        //获取基底数据
        List<AccountingDetail> accountingDetails = biz.queryList(queryDto);
        if (CollUtil.isEmpty(accountingDetails)) {
            throw new CheckedException("没有可以匹配的数据");
        }
        //获取需要查询的款号
        List<String> modelCodeList = accountingDetails.stream().map(AccountingDetail::getModelCode).toList();
        //查询货号工价
        List<ModelPriceStatistics> modelPriceStatistics = modelPriceStatisticsBiz.queryList(ModelPriceStatisticsQueryDto.builder().modelCodeList(modelCodeList).build());
        Map<String, List<ModelPriceStatistics>> modelPriceMap = null;
        if (CollUtil.isNotEmpty(modelPriceStatistics)) {
            modelPriceMap = modelPriceStatistics.stream().collect(Collectors.groupingBy(ModelPriceStatistics::getModelCode));
        }
        //获取各个款的订单数
        List<OrderDetailsViewDto> orderDetailsViewDtoList = orderDetailsClient.querySumCountByModelCode(OrderDetailsQueryDto.builder().modelCodeList(modelCodeList).build());
        Map<String, OrderDetailsViewDto> orderDetailsMap = null;
        if (CollUtil.isNotEmpty(orderDetailsViewDtoList)) {
            orderDetailsMap = orderDetailsViewDtoList.stream().collect(Collectors.toMap(OrderDetailsViewDto::getModelCode, Function.identity()));
        }
        for (AccountingDetail accountingDetail : accountingDetails) {
            //取系统订单数
            if (CollUtil.isNotEmpty(orderDetailsMap) && orderDetailsMap.containsKey(accountingDetail.getModelCode())) {
                OrderDetailsViewDto tmpOrder = orderDetailsMap.get(accountingDetail.getModelCode());
                accountingDetail.setSystemOrderNum(tmpOrder.getNumber());
                accountingDetail.setDifference(accountingDetail.getOrderNum() - tmpOrder.getNumber());
            }

            //取工价数据
            if (CollUtil.isNotEmpty(modelPriceMap) && modelPriceMap.containsKey(accountingDetail.getModelCode())) {
                //获取当前款的所有工价统计表的数据
                List<ModelPriceStatistics> tmpModelPriceList = modelPriceMap.get(accountingDetail.getModelCode());
                List<ModelPriceStatistics> newList = new ArrayList<>();
                //根据货号分组，并按照月份倒序排序，取每个货号的最新一条
                tmpModelPriceList.stream().collect(Collectors.groupingBy(ModelPriceStatistics::getArticleNo)).forEach((articleNo, tmpList) -> {
                    tmpList.sort(Comparator.comparing(ModelPriceStatistics::getMonth).reversed());
                    newList.add(tmpList.get(0));
                });
                if (CollUtil.isNotEmpty(newList)) {
                    //获取订单总数
                    long sumOrderNumber = newList.stream().mapToLong(ModelPriceStatistics::getSumOrderNum).sum();
                    //裁剪工价
                    BigDecimal sumCuttingPrice = newList.stream().map(i -> NumberUtil.mul(i.getCuttingBedUnitPrice(), i.getSumOrderNum())).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
                    //裁剪平均工价
                    accountingDetail.setAverageCuttingLaborPrice(NumberUtil.div(sumCuttingPrice, sumOrderNumber, 2, RoundingMode.HALF_UP));
                    //包装工价
                    BigDecimal sumPackagingPrice = newList.stream().map(i -> NumberUtil.mul(i.getPackagingUnitPrice(), i.getSumOrderNum())).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
                    //包装平均工价
                    accountingDetail.setAveragePackagingLaborPrice(NumberUtil.div(sumPackagingPrice, sumOrderNumber, 2, RoundingMode.HALF_UP));
                    //车缝工价
                    BigDecimal sumSewingPrice = newList.stream().map(i -> NumberUtil.mul(i.getSewingUnitPrice(), i.getSumOrderNum())).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
                    //车缝平均工价
                    accountingDetail.setAverageSewingLaborPrice(NumberUtil.div(sumSewingPrice, sumOrderNumber, 2, RoundingMode.HALF_UP));
                    //充绒工价
                    BigDecimal sumDownFillingPrice = newList.stream().map(i -> NumberUtil.mul(i.getDownFillingUnitPrice(), i.getSumOrderNum())).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
                    //充绒平均工价
                    accountingDetail.setAverageDownFillingLaborPrice(NumberUtil.div(sumDownFillingPrice, sumOrderNumber, 2, RoundingMode.HALF_UP));
                    //大烫工价
                    BigDecimal sumLargeIroningPrice = newList.stream().map(i -> NumberUtil.mul(i.getLargeIroningUnitPrice(), i.getSumOrderNum())).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
                    //大烫平均工价
                    accountingDetail.setAverageLargeIroningLaborPrice(NumberUtil.div(sumLargeIroningPrice, sumOrderNumber, 2, RoundingMode.HALF_UP));
                    //模板机工价
                    BigDecimal sumTemplateMachinePrice = newList.stream().map(i -> NumberUtil.mul(i.getTemplateMachineUnitPrice(), i.getSumOrderNum())).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
                    //模板机平均工价
                    accountingDetail.setAverageTemplateMachineLaborPrice(NumberUtil.div(sumTemplateMachinePrice, sumOrderNumber, 2, RoundingMode.HALF_UP));
                    //线下工价
                    BigDecimal sumOffLinePrice = newList.stream().map(i -> NumberUtil.mul(i.getAccessoryLineExternalTeamUnitPrice(), i.getSumOrderNum())).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
                    //线外平均工价
                    accountingDetail.setAverageOffLineLaborPrice(NumberUtil.div(sumOffLinePrice, sumOrderNumber, 2, RoundingMode.HALF_UP));
                    //车捆条工价
                    BigDecimal sumSeamingBindingPrice = newList.stream().map(i -> NumberUtil.mul(i.getSeamingBindingUnitPrice(), i.getSumOrderNum())).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
                    //车捆条平均工价
                    accountingDetail.setAverageSeamingBindingLaborPrice(NumberUtil.div(sumSeamingBindingPrice, sumOrderNumber, 2, RoundingMode.HALF_UP));
                    //验片工价
                    BigDecimal sumInspectionPrice = newList.stream().map(i -> NumberUtil.mul(i.getUnitPriceOfInspectedPieces(), i.getSumOrderNum())).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
                    //验片平均工价
                    accountingDetail.setAverageInspectionLaborPrice(NumberUtil.div(sumInspectionPrice, sumOrderNumber, 2, RoundingMode.HALF_UP));
                    //补片工价
                    BigDecimal sumPatchworkPrice = newList.stream().map(i -> NumberUtil.mul(i.getPatchworkUnitPrice(), i.getSumOrderNum())).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
                    //补片平均工价
                    accountingDetail.setAveragePatchworkLaborPrice(NumberUtil.div(sumPatchworkPrice, sumOrderNumber, 2, RoundingMode.HALF_UP));
                }
            }

        }
        if (CollUtil.isNotEmpty(accountingDetails)) {
            biz.updateBatchById(accountingDetails);
        }
    }

    /**
     * 分页查询
     *
     * @param queryAccountingDetailDto 查询会计明细数据
     * @return {@link PageInfo }<{@link AccountingDetailViewDto }>
     * @author lifuhao
     * @date 2025/04/03 16:25:49
     */
    @Override
    public PageInfo<AccountingDetailViewDto> queryAccountingDetailPage(AccountingDetailQueryDto queryAccountingDetailDto) {

        PageInfo<AccountingDetailViewDto> accountingDetailViewDtoPageInfo = biz.queryAccountingDetailPage(queryAccountingDetailDto);
        if (accountingDetailViewDtoPageInfo == null) {
            return null;
        }
        processingData(accountingDetailViewDtoPageInfo);
        return accountingDetailViewDtoPageInfo;
    }

    /**
     * 处理数据
     *
     * @param accountingDetailViewDtoPageInfo 会计详细信息视图到页面信息
     * @author lifuhao
     * @date 2025/04/07 10:16:57
     */
    private void processingData(PageInfo<AccountingDetailViewDto> accountingDetailViewDtoPageInfo) {
        List<AccountingDetailViewDto> accountingDetailViewDtoList = accountingDetailViewDtoPageInfo.getList();
        List<DataBrandViewDto> dataBrandViewDtos = dataBrandClient.queryList(DataBrandQueryDto.builder().build());
        Map<String, List<DataBrandViewDto>> brandNameMap = new HashMap<>();
        if (CollUtil.isNotEmpty(dataBrandViewDtos)) {
            brandNameMap = dataBrandViewDtos.stream().collect(Collectors.groupingBy(DataBrandViewDto::getBrandName));
        }

        List<BrandStandardRatioViewDto> brandStandardRatioViewDtos = brandStandardRatioClient.queryList(BrandStandardRatioQueryDto.builder().build());
        Map<String, List<BrandStandardRatioViewDto>> brandRatioMap = new HashMap<>();
        if (CollUtil.isNotEmpty(brandStandardRatioViewDtos)) {
            // 按照品牌大类分组
            brandRatioMap = brandStandardRatioViewDtos.stream().collect(Collectors.groupingBy(BrandStandardRatioViewDto::getBrandCategories));
        }
        // 处理数据
        for (AccountingDetailViewDto accountingDetailViewDto : accountingDetailViewDtoList) {

            handleData(accountingDetailViewDto, brandNameMap, brandRatioMap);

        }
    }

    private static void handleData(AccountingDetailViewDto accountingDetailViewDto, Map<String, List<DataBrandViewDto>> brandNameMap, Map<String, List<BrandStandardRatioViewDto>> brandRatioMap) {
        // 工价内汇总 = (裁剪工价+包装工价+车缝工价+充绒工价+大烫工价+模版机工价+线外工价)汇总 * 订单数
        setWagesInSummary(accountingDetailViewDto);
        // 工价外汇总 = (车捆条工价+验片工价+补片工价)汇总 * 订单数
        setWagesOutSummary(accountingDetailViewDto);
        // 计件合计 = 工价内汇总 + 工价外汇总
        setTotalPieceRate(accountingDetailViewDto);
        // 加工费总额 = 单件加工费 * 订单数
        setTotalProcessingFee(accountingDetailViewDto);
        // 品牌大类
        if (brandNameMap.containsKey(accountingDetailViewDto.getBrandName())) {
            handle(accountingDetailViewDto, brandNameMap, brandRatioMap);
        }
        // 标准工资 = 加工费总额 * 标准比例
        setStandardWage(accountingDetailViewDto);
        // 差异工资 = 计件合计 - 标准工资
        setDifferentialSalary(accountingDetailViewDto);
        // 单件差异 =  差异工资/（单件加工费*标准比例）
        setSingleDifferential(accountingDetailViewDto);
    }

    private static void setWagesInSummary(AccountingDetailViewDto accountingDetailViewDto) {
        BigDecimal totalLaborPrice = accountingDetailViewDto.getAverageCuttingLaborPrice() == null ? BigDecimal.ZERO : accountingDetailViewDto.getAverageCuttingLaborPrice()
                .add(accountingDetailViewDto.getAveragePackagingLaborPrice() == null ? BigDecimal.ZERO : accountingDetailViewDto.getAveragePackagingLaborPrice())
                .add(accountingDetailViewDto.getAverageSewingLaborPrice() == null ? BigDecimal.ZERO : accountingDetailViewDto.getAverageSewingLaborPrice())
                .add(accountingDetailViewDto.getAverageDownFillingLaborPrice() == null ? BigDecimal.ZERO : accountingDetailViewDto.getAverageDownFillingLaborPrice())
                .add(accountingDetailViewDto.getAverageLargeIroningLaborPrice() == null ? BigDecimal.ZERO : accountingDetailViewDto.getAverageLargeIroningLaborPrice())
                .add(accountingDetailViewDto.getAverageTemplateMachineLaborPrice() == null ? BigDecimal.ZERO : accountingDetailViewDto.getAverageTemplateMachineLaborPrice())
                .add(accountingDetailViewDto.getAverageOffLineLaborPrice() == null ? BigDecimal.ZERO : accountingDetailViewDto.getAverageOffLineLaborPrice());
        accountingDetailViewDto.setWagesInSummary(totalLaborPrice.multiply(new BigDecimal(accountingDetailViewDto.getOrderNum() == null ? 0 : accountingDetailViewDto.getOrderNum())));
    }

    private static void setWagesOutSummary(AccountingDetailViewDto accountingDetailViewDto) {
        BigDecimal totalOutWages = accountingDetailViewDto.getAverageSeamingBindingLaborPrice() == null ? BigDecimal.ZERO : accountingDetailViewDto.getAverageSeamingBindingLaborPrice()
                .add(accountingDetailViewDto.getAverageInspectionLaborPrice() == null ? BigDecimal.ZERO : accountingDetailViewDto.getAverageInspectionLaborPrice())
                .add(accountingDetailViewDto.getAveragePatchworkLaborPrice() == null ? BigDecimal.ZERO : accountingDetailViewDto.getAveragePatchworkLaborPrice());
        accountingDetailViewDto.setWagesOutSummary(totalOutWages.multiply(new BigDecimal(accountingDetailViewDto.getOrderNum() == null ? 0 : accountingDetailViewDto.getOrderNum())));
    }

    private static void setTotalPieceRate(AccountingDetailViewDto accountingDetailViewDto) {
        BigDecimal wagesInSummary = accountingDetailViewDto.getWagesInSummary() == null ? BigDecimal.ZERO : accountingDetailViewDto.getWagesInSummary();
        BigDecimal wagesOutSummary = accountingDetailViewDto.getWagesOutSummary() == null ? BigDecimal.ZERO : accountingDetailViewDto.getWagesOutSummary();
        accountingDetailViewDto.setTotalPieceRate(wagesInSummary.add(wagesOutSummary));
    }

    private static void setSingleDifferential(AccountingDetailViewDto accountingDetailViewDto) {
        if (accountingDetailViewDto.getSingleFee() != null && accountingDetailViewDto.getStandardRatio() != null) {
            accountingDetailViewDto.setSingleDifferential(accountingDetailViewDto.getDifferentialSalary().divide(accountingDetailViewDto.getSingleFee().multiply(accountingDetailViewDto.getStandardRatio()), 2, RoundingMode.HALF_UP));
        } else {
            accountingDetailViewDto.setSingleDifferential(BigDecimal.ZERO);
        }
    }

    private static void setDifferentialSalary(AccountingDetailViewDto accountingDetailViewDto) {
        if (accountingDetailViewDto.getTotalPieceRate() != null && accountingDetailViewDto.getStandardWage() != null) {
            accountingDetailViewDto.setDifferentialSalary(accountingDetailViewDto.getTotalPieceRate().subtract(accountingDetailViewDto.getStandardWage()));
        } else {
            accountingDetailViewDto.setDifferentialSalary(BigDecimal.ZERO);
        }
    }

    private static void setStandardWage(AccountingDetailViewDto accountingDetailViewDto) {
        if (accountingDetailViewDto.getTotalProcessingFee() != null && accountingDetailViewDto.getStandardRatio() != null) {
            accountingDetailViewDto.setStandardWage(accountingDetailViewDto.getTotalProcessingFee().multiply(accountingDetailViewDto.getStandardRatio()));
        } else {
            accountingDetailViewDto.setStandardWage(BigDecimal.ZERO);
        }
    }

    private static void setTotalProcessingFee(AccountingDetailViewDto accountingDetailViewDto) {
        if (accountingDetailViewDto.getSingleFee() != null && accountingDetailViewDto.getOrderNum() != null) {
            accountingDetailViewDto.setTotalProcessingFee(accountingDetailViewDto.getSingleFee().multiply(new BigDecimal(accountingDetailViewDto.getOrderNum())));
        } else {
            accountingDetailViewDto.setTotalProcessingFee(BigDecimal.ZERO);
        }
    }

    private static void handle(AccountingDetailViewDto accountingDetailViewDto, Map<String, List<DataBrandViewDto>> brandNameMap, Map<String, List<BrandStandardRatioViewDto>> brandRatioMap) {
        DataBrandViewDto dataBrandViewDto = brandNameMap.get(accountingDetailViewDto.getBrandName()).get(0);
        accountingDetailViewDto.setBrandCategories(dataBrandViewDto.getBrandCategories());


        // 品牌类别匹配标准比例
        if (brandRatioMap.containsKey(dataBrandViewDto.getBrandCategories())) {
            List<BrandStandardRatioViewDto> brandStandardRatioViewDtoList = brandRatioMap.get(dataBrandViewDto.getBrandCategories());

            // 循环匹配标准比例  订单数大于等于 minOrderNum 小于 maxOrderNum
            for (BrandStandardRatioViewDto b : brandStandardRatioViewDtoList) {
                if (new BigDecimal(accountingDetailViewDto.getOrderNum()).compareTo(b.getMinOrderNum()) >= 0
                        && new BigDecimal(accountingDetailViewDto.getOrderNum()).compareTo(b.getMaxOrderNum()) < 0) {
                    accountingDetailViewDto.setStandardRatio(b.getStandardRatio());
                    accountingDetailViewDto.setOrderCategory(b.getOrderCategory());
                }
            }
        }
    }


}
