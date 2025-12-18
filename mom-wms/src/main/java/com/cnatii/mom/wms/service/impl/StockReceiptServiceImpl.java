package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.PurchaseOrderDetailClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.cnatii.mom.common.wms.dto.query.*;
import com.cnatii.mom.common.wms.dto.view.StockReceiptViewDto;
import com.cnatii.mom.wms.biz.*;
import com.cnatii.mom.wms.biz.impl.StocktakingRecordsBizImpl;
import com.cnatii.mom.wms.entity.*;
import com.cnatii.mom.wms.mapper.StockReceiptMapper;
import com.cnatii.mom.wms.service.StockReceiptService;
import com.cnatii.mom.wms.vo.output.StockReceiptExportVo;
import com.cnatii.mom.wms.vo.output.StockReceiptGetVo;
import com.cnatii.mom.wms.vo.output.TransferStockExportVo;
import com.cnatii.mom.wms.vo.query.StockReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * WMS库存表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Service
public class StockReceiptServiceImpl implements StockReceiptService {

    @Resource
    private StockReceiptBiz biz;

    @Resource
    private StockDetailsReceiptBiz stockDetailsReceiptBiz;

    @Resource
    private WarehouseBiz warehouseBiz;

    @Resource
    private WarehouseAreaBiz warehouseAreaBiz;

    @Resource
    private WarehouseLocationBiz warehouseLocationBiz;

    @Resource
    private StocktakingRecordsBiz stocktakingRecordsBiz;
    @Autowired
    private StocktakingRecordsBizImpl stocktakingRecordsBizImpl;
    
    @Resource
    private PurchaseOrderDetailClient purchaseOrderDetailClient;

    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;


    /**
     * 库存查询 分页
     *
     * @param queryStockReceiptDto
     * @return
     */
    @Override
    public PageInfo<StockReceiptViewDto> queryStockReceiptPage(StockReceiptQueryDto queryStockReceiptDto) {
        // 初始化查询条件
        initSelectParams(queryStockReceiptDto);

        PageInfo<StockReceiptViewDto> stockReceiptViewDtoPageInfo = biz.queryStockReceiptPage(queryStockReceiptDto);

        if (Objects.isNull(stockReceiptViewDtoPageInfo)){
            return null;
        }
        List<String> idList = stockReceiptViewDtoPageInfo.getList().stream().map(StockReceiptViewDto::getId).collect(Collectors.toList());
        List<StockDetailsReceipt> stockDetailsReceipts = stockDetailsReceiptBiz.queryList(StockDetailsReceiptQueryDto.builder().stockReceiptIdList(idList).returnStatus(0).build());
        Map<String, List<StockDetailsReceipt>> stockDetailsReceiptMap = new HashMap<>();
        if (CollUtil.isNotEmpty(stockDetailsReceipts)){
            stockDetailsReceiptMap = stockDetailsReceipts.stream().collect(Collectors.groupingBy(StockDetailsReceipt::getStockReceiptId));
        }

        List<String> locationIdList = stockReceiptViewDtoPageInfo.getList().stream().map(StockReceiptViewDto::getLocationId).collect(Collectors.toList());
        List<WarehouseLocation> warehouseLocations = warehouseLocationBiz.queryList(WarehouseLocationQueryDto.builder().idList(locationIdList).build());
        Map<String, WarehouseLocation> warehouseLocationStockMap = warehouseLocations.stream().collect(Collectors.toMap(WarehouseLocation::getId, Function.identity()));

        Map<String, String> warehouseMap = warehouseBiz
                .queryList(new WarehouseQueryDto()).stream().collect(Collectors.toMap(Warehouse::getId, Warehouse::getWarehouseName));
        Map<String, String> warehouseAreaMap = warehouseAreaBiz
                .queryList(new WarehouseAreaQueryDto()).stream().collect(Collectors.toMap(WarehouseArea::getId, WarehouseArea::getAreaName));
        Map<String, String> warehouseLocationMap = warehouseLocationBiz
                .queryList(new WarehouseLocationQueryDto()).stream().collect(Collectors.toMap(WarehouseLocation::getId, WarehouseLocation::getLocationName));


        // 获取盘点记录
        Map<String, List<StocktakingRecords>> stocktakingRecordsMap = new HashMap<>();
        List<String> stockReceiptIdList = stockReceiptViewDtoPageInfo.getList().stream().map(StockReceiptViewDto::getId).distinct().toList();
        List<StocktakingRecords> stocktakingRecords = stocktakingRecordsBiz.queryList(StocktakingRecordsQueryDto.builder().stockReceiptIdList(stockReceiptIdList).build());
        if (CollUtil.isNotEmpty(stocktakingRecords)){
            stocktakingRecordsMap = stocktakingRecords.stream().collect(Collectors.groupingBy(StocktakingRecords::getStockReceiptId));
        }


        Map<String, List<StocktakingRecords>> finalStocktakingRecordsMap = stocktakingRecordsMap;
        Map<String, List<StockDetailsReceipt>> finalStockDetailsReceiptMap = stockDetailsReceiptMap;
        stockReceiptViewDtoPageInfo.getList().forEach(stockReceiptViewDto -> {
            stockReceiptViewDto.setStocktakingQuantity(stockReceiptViewDto.getStockQuantity());
            if (warehouseLocationStockMap.containsKey(stockReceiptViewDto.getLocationId())){
                WarehouseLocation warehouseLocation = warehouseLocationStockMap.get(stockReceiptViewDto.getLocationId());
                stockReceiptViewDto.setMaxStock(warehouseLocation.getMaxStock());
                stockReceiptViewDto.setMinStock(warehouseLocation.getMinStock());
            }
            stockReceiptViewDto.setWarehouseName(warehouseMap.get(stockReceiptViewDto.getWarehouseId()));
            stockReceiptViewDto.setAreaName(warehouseAreaMap.get(stockReceiptViewDto.getAreaId()));
            stockReceiptViewDto.setLocationName(warehouseLocationMap.get(stockReceiptViewDto.getLocationId()));

            // 计算天数差
            if (stockReceiptViewDto.getInputTime() != null){
                long daysDifference = ChronoUnit.DAYS.between(stockReceiptViewDto.getInputTime().toLocalDate(), LocalDate.now());
                stockReceiptViewDto.setStockAge(daysDifference);
            }
            if (finalStocktakingRecordsMap.containsKey(stockReceiptViewDto.getId())){
                List<StocktakingRecords> stocktakingRecordsList = finalStocktakingRecordsMap.get(stockReceiptViewDto.getId()).stream()
                        .filter(s -> s.getCreateTime() != null)
                        .sorted(Comparator.comparing(StocktakingRecords::getCreateTime).reversed()).toList();
                if (CollUtil.isNotEmpty(stocktakingRecordsList)){
                    StocktakingRecords s = stocktakingRecordsList.get(0);
                    stockReceiptViewDto.setStockTakingName(s.getStocktakingName());
                    stockReceiptViewDto.setStockTakingTime(s.getCreateTime());
                }
            }
            if (finalStockDetailsReceiptMap.containsKey(stockReceiptViewDto.getId())) {
                BigDecimal stcokTotal = finalStockDetailsReceiptMap.get(stockReceiptViewDto.getId()).stream()
                        .map(StockDetailsReceipt::getStockQuantity)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
                stockReceiptViewDto.setStockQuantity(stcokTotal);
            }

        });

        return stockReceiptViewDtoPageInfo;
    }

    /**
     * 初始化参数
     *
     * @param queryStockReceiptDto 查询库存收据数据
     * @author lifuhao
     * @date 2024/12/29 16:38:22
     */
    private static void initSelectParams(StockReceiptQueryDto queryStockReceiptDto) {
        //获取查询日期区间
        if (CollUtil.isNotEmpty(queryStockReceiptDto.getInPutTimeList())) {
            List<String> dayDates = queryStockReceiptDto.getInPutTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0).toString()).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1).toString()).atStartOfDay();
            queryStockReceiptDto.setStartinPutTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryStockReceiptDto.setEndinPutTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }
        // 库龄查询区间
        if (CollUtil.isNotEmpty(queryStockReceiptDto.getStockAgeList())){
            List<String> stockAgeList = queryStockReceiptDto.getStockAgeList();
            LocalDate now = LocalDate.now();
            if (StrUtil.isNotBlank(stockAgeList.get(0))){
                LocalDate localDate = now.minusDays(Integer.parseInt(stockAgeList.get(0)));
                queryStockReceiptDto.setStartinPutTime(LocalDateTimeUtil.getDayStart(localDate.atStartOfDay()));
            }
            if (StrUtil.isNotBlank(stockAgeList.get(1))){
                LocalDate localDate = now.minusDays(Integer.parseInt(stockAgeList.get(1)));
                queryStockReceiptDto.setEndinPutTime(LocalDateTimeUtil.getDayEnd(localDate.atStartOfDay()));
            }
            if (queryStockReceiptDto.getStartinPutTime() != null && queryStockReceiptDto.getEndinPutTime() != null){
                LocalDateTime startinPutTime = queryStockReceiptDto.getStartinPutTime();
                LocalDateTime endinPutTime = queryStockReceiptDto.getEndinPutTime();
                if (startinPutTime.isAfter(endinPutTime)){
                    queryStockReceiptDto.setStartinPutTime(endinPutTime);
                    queryStockReceiptDto.setEndinPutTime(startinPutTime);
                }
            }
        }
    }


    /**
     * 导出库存查询结果
     *
     * @param queryVo2Dto
     * @param response
     */
    @Override
    public void export(StockReceiptQueryDto queryVo2Dto, HttpServletResponse response) {
        PageInfo<StockReceiptViewDto> entityList = biz.queryStockReceiptPage(queryVo2Dto);
        if (entityList == null) {
            throw new CheckedException("无数据导出");
        }
        Map<String, String> warehouseMap = warehouseBiz
                .queryList(new WarehouseQueryDto()).stream().collect(Collectors.toMap(Warehouse::getId, Warehouse::getWarehouseName));
        Map<String, String> warehouseAreaMap = warehouseAreaBiz
                .queryList(new WarehouseAreaQueryDto()).stream().collect(Collectors.toMap(WarehouseArea::getId, WarehouseArea::getAreaName));
        Map<String, String> warehouseLocationMap = warehouseLocationBiz
                .queryList(new WarehouseLocationQueryDto()).stream().collect(Collectors.toMap(WarehouseLocation::getId, WarehouseLocation::getLocationName));

        List<StockReceiptExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (StockReceiptViewDto stockReceipt : entityList.getList()) {

            StockReceiptExportVo stockReceiptExportVo = StockReceiptExportVo.builder()
                    .warehouseName(warehouseMap.get(stockReceipt.getWarehouseId()))
                    .areaName(warehouseAreaMap.get(stockReceipt.getAreaId()))
                    .locationName(warehouseLocationMap.get(stockReceipt.getLocationId()))
                    .minStock(stockReceipt.getMinStock())
                    .maxStock(stockReceipt.getMaxStock())
                    .stockQuantity(stockReceipt.getStockQuantity())
                    .inputUserName(stockReceipt.getInputUserName())
                    .inputTime(stockReceipt.getInputTime())
                    .materialCode(stockReceipt.getMaterialCode())
                    .materialName(stockReceipt.getMaterialName())
                    .build();

            list.add(stockReceiptExportVo);

        }

        //导出数据
        ExcelUtil.exportExcel(list, "库存信息导出", StockReceiptExportVo.class, response);
    }
    @Override
    public List<StockReceipt> queryQuantity(StockReceiptQueryDto queryStockReceiptDto) {
        if (StrUtil.isNotBlank(queryStockReceiptDto.getTransferArticleNo())){
            String[] split = queryStockReceiptDto.getTransferArticleNo().split("_");
            queryStockReceiptDto.setArticleNo(split[0]);
            queryStockReceiptDto.setModelCode(split[1]);
        }

        List<StockReceipt> stockReceipts = biz.queryList(queryStockReceiptDto);
        if (CollUtil.isEmpty(stockReceipts)){
            return null;
        }
        BigDecimal reduce = stockReceipts.stream().filter(s -> s.getStockQuantity() != null)
                .map(StockReceipt::getStockQuantity).reduce(BigDecimal.ZERO, BigDecimal::add);
        StockReceipt stockReceipt = new StockReceipt();
        stockReceipt.setStockQuantity(reduce);
        return CollUtil.toList(stockReceipt);
    }

    /**
     * 调拨库存导出
     *
     * @param stockReceiptQueryDto 库存收据查询dto
     * @param response             回答
     * @author lifuhao
     * @date 2024/07/10 22:38:42
     */
    @Override
    public void transferStockExport(StockReceiptQueryDto stockReceiptQueryDto, HttpServletResponse response) {
        PageInfo<StockReceiptViewDto> entityList = biz.queryStockReceiptPage(stockReceiptQueryDto);
        if (entityList == null) {
            throw new CheckedException("无数据导出");
        }

        List<TransferStockExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (StockReceiptViewDto stockReceipt : entityList.getList()) {
            TransferStockExportVo transferStockExportVo = new TransferStockExportVo();
            BeanUtil.copyProperties(stockReceipt, transferStockExportVo);
            list.add(transferStockExportVo);
        }

        //导出数据
        ExcelUtil.exportExcel(list, "调拨库存导出", TransferStockExportVo.class, response);
    }

    /**
     * 新增退货任务选择款式查询接口
     *
     * @param queryStockReceiptVo 查询入库单
     * @return {@link List }<{@link StockReceiptGetVo }>
     * @author lifuhao
     * @date 2024/12/27 18:42:43
     */
    @Override
    public PageInfo<ModelViewDto> returnStockList(StockReceiptQueryVo queryStockReceiptVo) {

        StockReceiptQueryDto stockReceiptQueryDto = StockReceiptMapper.INSTANCE.queryVo2Dto(queryStockReceiptVo);
        stockReceiptQueryDto.setSelectColumns(Arrays.asList("model_code", "customer", "delivery_dyelot"));
        stockReceiptQueryDto.setGroupByColumns(Arrays.asList("model_code", "customer", "delivery_dyelot"));
        stockReceiptQueryDto.setSortColumn("+modelCode");
        PageInfo<StockReceiptViewDto> stockReceiptViewDtoPageInfo = biz.queryStockReceiptPage(stockReceiptQueryDto);

        if (stockReceiptViewDtoPageInfo == null){
            return null;
        }

        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉  一选 头版,首样,二选 销样 大货样衣等等
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)){
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }

        PageInfo<ModelViewDto> modelViewDtoPageInfo = productModelClient.page(ModelQueryDto.builder().notStageDictionaryDetailCodeList(dictCodeList)
                .modelCodeList(stockReceiptViewDtoPageInfo.getList().stream().map(StockReceiptViewDto::getModelCode).distinct().toList()).build());

        return modelViewDtoPageInfo;
    }
}
