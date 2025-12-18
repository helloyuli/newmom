package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.wms.dto.query.QualityReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.StockDetailsReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.StockReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.QualityReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.StockDetailsReceiptViewDto;
import com.cnatii.mom.wms.biz.QualityReceiptBiz;
import com.cnatii.mom.wms.biz.StockDetailsReceiptBiz;
import com.cnatii.mom.wms.biz.StockReceiptBiz;
import com.cnatii.mom.wms.entity.QualityReceipt;
import com.cnatii.mom.wms.entity.StockDetailsReceipt;
import com.cnatii.mom.wms.entity.StockReceipt;
import com.cnatii.mom.wms.mapper.StockDetailsReceiptMapper;
import com.cnatii.mom.wms.service.QualityReceiptService;
import com.cnatii.mom.wms.service.StockDetailsReceiptService;
import com.cnatii.mom.wms.vo.query.StockDetailsReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 库存详情表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-07-24
 */
@Service
public class StockDetailsReceiptServiceImpl implements StockDetailsReceiptService {

    @Resource
    private StockDetailsReceiptBiz biz;

    @Resource
    private StockReceiptBiz stockReceiptBiz;

    @Resource
    private QualityReceiptService qualityReceiptService;

    /**
     * 查询库存明细收货页面
     *
     * @param queryStockDetailsReceiptDto 查询库存明细收货数据
     * @return {@link PageInfo }<{@link StockDetailsReceiptViewDto }>
     * @author lifuhao
     * @date 2024/07/24 20:55:32
     */
    @Override
    public PageInfo<StockDetailsReceiptViewDto> queryStockDetailsReceiptPage(StockDetailsReceiptQueryDto queryStockDetailsReceiptDto) {
        if (StrUtil.isNotBlank(queryStockDetailsReceiptDto.getModelCode()) ||StrUtil.isNotBlank(queryStockDetailsReceiptDto.getMaterialCode())
        || StrUtil.isNotBlank(queryStockDetailsReceiptDto.getMaterialName()) || StrUtil.isNotBlank(queryStockDetailsReceiptDto.getArticleNo())){
            List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto.builder().modelCode(queryStockDetailsReceiptDto.getModelCode())
                    .materialCode(queryStockDetailsReceiptDto.getMaterialCode()).materialName(queryStockDetailsReceiptDto.getMaterialName())
                    .articleNo(queryStockDetailsReceiptDto.getArticleNo()).build());
            if (CollUtil.isEmpty(stockReceipts)){
                return null;
            }
            List<String> stockReceiptIds = stockReceipts.stream().map(StockReceipt::getId).collect(Collectors.toList());
            queryStockDetailsReceiptDto.setStockReceiptIdList(stockReceiptIds);
        }
        //获取查询日期区间
        if (CollUtil.isNotEmpty(queryStockDetailsReceiptDto.getInPutTimeList())) {
            List<String> dayDates = queryStockDetailsReceiptDto.getInPutTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0).toString()).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1).toString()).atStartOfDay();
            queryStockDetailsReceiptDto.setStartCreateTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryStockDetailsReceiptDto.setEndCreateTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }



        PageInfo<StockDetailsReceiptViewDto> stockDetailsReceiptViewDtoPageInfo = biz.queryStockDetailsReceiptPage(queryStockDetailsReceiptDto);
        if (stockDetailsReceiptViewDtoPageInfo == null){
            return null;
        }
        List<StockDetailsReceiptViewDto> stockDetailsReceiptViewDtos = stockDetailsReceiptViewDtoPageInfo.getList();

        List<String> stockReceiptIds = stockDetailsReceiptViewDtos.stream().map(StockDetailsReceiptViewDto::getStockReceiptId).distinct().collect(Collectors.toList());

        List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto.builder().idList(stockReceiptIds).build());
        Map<String, StockReceipt> stockReceiptMap = new HashMap<>();
        if (CollUtil.isNotEmpty(stockReceipts)){
            stockReceiptMap = stockReceipts.stream().collect(Collectors.toMap(StockReceipt::getId, stockReceipt -> stockReceipt));
        }

        Map<String, StockReceipt> finalStockReceiptMap = stockReceiptMap;
        stockDetailsReceiptViewDtoPageInfo.getList().forEach(stockDetailsReceiptViewDto -> {
            if (finalStockReceiptMap.containsKey(stockDetailsReceiptViewDto.getStockReceiptId())){
                StockReceipt stockReceipt = finalStockReceiptMap.get(stockDetailsReceiptViewDto.getStockReceiptId());
                stockDetailsReceiptViewDto.setMaterialCode(stockReceipt.getMaterialCode());
                stockDetailsReceiptViewDto.setMaterialName(stockReceipt.getMaterialName());
                stockDetailsReceiptViewDto.setModelCode(stockReceipt.getModelCode());
                stockDetailsReceiptViewDto.setArticleNo(stockReceipt.getArticleNo());
            }

        });
        return stockDetailsReceiptViewDtoPageInfo;
    }

    @Override
    public List<StockDetailsReceiptViewDto> queryList(StockDetailsReceiptQueryDto queryStockDetailsReceiptDto) {
        List<StockDetailsReceipt> stockDetailsReceipts = biz.queryList(queryStockDetailsReceiptDto);
        if (CollUtil.isEmpty(stockDetailsReceipts)){
            return new ArrayList<>();
        }

        List<String> stockReceiptIds = stockDetailsReceipts.stream().map(StockDetailsReceipt::getStockReceiptId).distinct().collect(Collectors.toList());

        List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto.builder().idList(stockReceiptIds).build());
        Map<String, StockReceipt> stockReceiptMap = new HashMap<>();
        if (CollUtil.isNotEmpty(stockReceipts)){
            stockReceiptMap = stockReceipts.stream().collect(Collectors.toMap(StockReceipt::getId, stockReceipt -> stockReceipt));
        }

        List<StockDetailsReceiptViewDto> stockDetailsReceiptViewDtos = StockDetailsReceiptMapper.INSTANCE.entityList2ViewDtoList(stockDetailsReceipts);

        Map<String, StockReceipt> finalStockReceiptMap = stockReceiptMap;
        stockDetailsReceiptViewDtos.forEach(stockDetailsReceiptViewDto -> {
            if (finalStockReceiptMap.containsKey(stockDetailsReceiptViewDto.getStockReceiptId())){
                StockReceipt stockReceipt = finalStockReceiptMap.get(stockDetailsReceiptViewDto.getStockReceiptId());
                stockDetailsReceiptViewDto.setMaterialCode(stockReceipt.getMaterialCode());
                stockDetailsReceiptViewDto.setMaterialName(stockReceipt.getMaterialName());
                stockDetailsReceiptViewDto.setModelCode(stockReceipt.getModelCode());
                stockDetailsReceiptViewDto.setArticleNo(stockReceipt.getArticleNo());
            }

        });




        return stockDetailsReceiptViewDtos;
    }

    /**
     * 退货查询库存明细库存信息
     *
     * @param queryStockDetailsReceiptDto 退货查询库存明细库存信息
     * @return {@link PageInfo }<{@link StockDetailsReceiptViewDto }>
     * @author lifuhao
     * @date 2024/12/27 19:06:12
     */
    @Override
    public PageInfo<StockDetailsReceiptViewDto> returnQueryStockDetailsReceiptPage(StockDetailsReceiptQueryDto queryStockDetailsReceiptDto) {
        if (CollUtil.isEmpty(queryStockDetailsReceiptDto.getModelViewDtoList())){
            throw new ServiceException("请选择款式信息");
        }

        ModelViewDto modelViewDto = queryStockDetailsReceiptDto.getModelViewDtoList().get(0);

        // 查询符合条件的库存主表信息
        if (StrUtil.isNotBlank(modelViewDto.getModelCode())
        || StrUtil.isNotBlank(queryStockDetailsReceiptDto.getDeliveryDyelot())
        || StrUtil.isNotBlank(queryStockDetailsReceiptDto.getCustomer())
        || StrUtil.isNotBlank(queryStockDetailsReceiptDto.getArticleNo())){
            List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto.builder()
                    .modelCode(modelViewDto.getModelCode())
                    .deliveryDyelot(queryStockDetailsReceiptDto.getDeliveryDyelot())
                    .customer(queryStockDetailsReceiptDto.getCustomer())
                    .articleNo(queryStockDetailsReceiptDto.getArticleNo())
                    .build());

            if (CollUtil.isEmpty(stockReceipts)){
                return null;
            }
            List<String> stockReceiptIds = stockReceipts.stream().map(StockReceipt::getId).collect(Collectors.toList());
            queryStockDetailsReceiptDto.setStockReceiptIdList(stockReceiptIds);
        }

        PageInfo<StockDetailsReceiptViewDto> stockDetailsReceiptViewDtoPageInfo = biz.queryStockDetailsReceiptPage(queryStockDetailsReceiptDto.setStockQuantityNotZero(true).setReturnStatus(0));
        if (stockDetailsReceiptViewDtoPageInfo == null){
            return null;
        }

        // 查询符合条件的质检单信息
        List<String> shippingOrderDetailsIds = stockDetailsReceiptViewDtoPageInfo.getList().stream().map(StockDetailsReceiptViewDto::getShippingOrderDetailsId).distinct().toList();
        Map<String, List<QualityReceiptViewDto>> qualityReceiptViewDtoMap = new HashMap<>();
        List<QualityReceiptViewDto> qualityReceiptViewDtos = qualityReceiptService.queryList(QualityReceiptQueryDto.builder().shippingOrderDetailsIdList(shippingOrderDetailsIds).build());
        if (CollUtil.isNotEmpty(qualityReceiptViewDtos)){
            qualityReceiptViewDtoMap = qualityReceiptViewDtos.stream().collect(Collectors.groupingBy(QualityReceiptViewDto::getShippingOrderDetailsId));
        }

        // 填充页面数据
        Map<String, List<QualityReceiptViewDto>> finalQualityReceiptViewDtoMap = qualityReceiptViewDtoMap;
        stockDetailsReceiptViewDtoPageInfo.getList().forEach(stockDetailsReceiptViewDto -> {
            if (finalQualityReceiptViewDtoMap.containsKey(stockDetailsReceiptViewDto.getShippingOrderDetailsId())){
                QualityReceiptViewDto qualityReceiptViewDto = finalQualityReceiptViewDtoMap.get(stockDetailsReceiptViewDto.getShippingOrderDetailsId()).get(0);
                stockDetailsReceiptViewDto.setCustomer(qualityReceiptViewDto.getCustomer());
                stockDetailsReceiptViewDto.setAppearanceQualityResult(qualityReceiptViewDto.getAppearanceQualityResultName());
                stockDetailsReceiptViewDto.setAppearanceQualityDispose(qualityReceiptViewDto.getAppearanceQualityDispose());
                stockDetailsReceiptViewDto.setAbnormalClassification(qualityReceiptViewDto.getAbnormalClassificationName());
                stockDetailsReceiptViewDto.setAbnormalDescription(qualityReceiptViewDto.getAbnormalDescription());
                stockDetailsReceiptViewDto.setChemicalQualityResult(qualityReceiptViewDto.getChemicalQualityResultName());
                stockDetailsReceiptViewDto.setChemicalQualityDispose(qualityReceiptViewDto.getChemicalQualityDispose());
                stockDetailsReceiptViewDto.setProcureCode(qualityReceiptViewDto.getProcureCode());
                stockDetailsReceiptViewDto.setArticleNo(qualityReceiptViewDto.getArticleNo());
                stockDetailsReceiptViewDto.setMaterialCode(qualityReceiptViewDto.getMaterialCode());
                stockDetailsReceiptViewDto.setMaterialName(qualityReceiptViewDto.getMaterialName());
            }
        });

        return stockDetailsReceiptViewDtoPageInfo;
    }
}
