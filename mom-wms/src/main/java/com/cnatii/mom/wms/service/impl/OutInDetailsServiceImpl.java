package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.wms.InOutStatus;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.wms.dto.query.*;
import com.cnatii.mom.common.wms.dto.view.OutInDetailsViewDto;
import com.cnatii.mom.wms.biz.*;
import com.cnatii.mom.wms.entity.*;
import com.cnatii.mom.wms.mapper.OutInDetailsMapper;
import com.cnatii.mom.wms.service.OutInDetailsService;
import com.cnatii.mom.wms.vo.output.OutDetailsExportVo;
import com.cnatii.mom.wms.vo.output.OutInDetailsExportVo;
import com.cnatii.mom.wms.vo.output.OutInReceiptExportVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 出入库明细 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-06-13
 */
@Service
public class OutInDetailsServiceImpl implements OutInDetailsService {

    @Resource
    private OutInDetailsBiz biz;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private StockReceiptBiz stockReceiptBiz;

    @Resource
    private StockDetailsReceiptBiz stockDetailsReceiptBiz;

    @Resource
    private WarehouseBiz warehouseBiz;

    @Resource
    private WarehouseAreaBiz warehouseAreaBiz;

    @Resource
    private WarehouseLocationBiz warehouseLocationBiz;


    /**
     * 入库明细查询
     *
     * @param queryOutInDetailsDto 详细查询dto
     * @return {@link PageInfo }<{@link OutInDetailsViewDto }>
     * @author lifuhao
     * @date 2024/06/13 15:30:47
     */
    @Override
    public PageInfo<OutInDetailsViewDto> queryInPage(OutInDetailsQueryDto queryOutInDetailsDto) {
        //获取查询日期区间
        if (CollUtil.isNotEmpty(queryOutInDetailsDto.getTimeList())) {
            List<String> dayDates = queryOutInDetailsDto.getTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0).toString()).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1).toString()).atStartOfDay();
            queryOutInDetailsDto.setStartCreateTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryOutInDetailsDto.setEndCreateTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }
        PageInfo<OutInDetailsViewDto> detailsViewDtoPageInfo = biz.queryOutInDetailsPage(queryOutInDetailsDto.setInoutStatus(InOutStatus.IN_STATUS.getCode()));
        if (detailsViewDtoPageInfo == null) {
            return null;
        }
        initStockQuantity(detailsViewDtoPageInfo.getList(), getDictNameMap(SelectDataSource.WMS_IN_WAREHOUSE_TYPE.getCode()));

        return detailsViewDtoPageInfo;
    }

    /**
     * 出库明细查询
     *
     * @param queryOutInDetailsDto 详细查询dto
     * @return {@link PageInfo }<{@link OutInDetailsViewDto }>
     * @author lifuhao
     * @date 2024/06/13 15:31:02
     */
    @Override
    public PageInfo<OutInDetailsViewDto> queryOutPage(OutInDetailsQueryDto queryOutInDetailsDto) {
        //获取查询日期区间
        if (CollUtil.isNotEmpty(queryOutInDetailsDto.getTimeList())) {
            List<String> dayDates = queryOutInDetailsDto.getTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0).toString()).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1).toString()).atStartOfDay();
            queryOutInDetailsDto.setStartCreateTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryOutInDetailsDto.setEndCreateTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }
        PageInfo<OutInDetailsViewDto> outInDetailsViewDtoPageInfo = biz.queryOutInDetailsPage(queryOutInDetailsDto.setInoutStatus(InOutStatus.OUT_STATUS.getCode()));
        if (outInDetailsViewDtoPageInfo == null) {
            return null;
        }
        initStockQuantity(outInDetailsViewDtoPageInfo.getList(), getDictNameMap(SelectDataSource.WMS_OUT_WAREHOUSE_TYPE.getCode()));

        return outInDetailsViewDtoPageInfo;
    }


    /**
     * 导出
     *
     * @param outInDetailsQueryDto 详细信息查询dto
     * @param response             回答
     * @author lifuhao
     * @date 2024/06/13 19:42:58
     */
    @Override
    public void export(OutInDetailsQueryDto outInDetailsQueryDto, HttpServletResponse response) {
        List<OutInDetails> entityList = biz.queryList(outInDetailsQueryDto);
        if (CollUtil.isEmpty(entityList)) {
            throw new CheckedException("无数据导出");
        }
        List<OutInDetailsViewDto> outInDetailsViewDtos = OutInDetailsMapper.INSTANCE.entityList2ViewDtoList(entityList);
        if (entityList.get(0).getInoutStatus()==0){
            initStockQuantity(outInDetailsViewDtos, getDictNameMap(SelectDataSource.WMS_IN_WAREHOUSE_TYPE.getCode()));
            List<OutInDetailsExportVo> list = new ArrayList<>();
            // 封装要导出的数据
            for (OutInDetailsViewDto outInDetailsViewDto : outInDetailsViewDtos) {
                OutInDetailsExportVo outInDetailsExportVo = new OutInDetailsExportVo();
                BeanUtils.copyProperties(outInDetailsViewDto, outInDetailsExportVo);
                outInDetailsExportVo.setUpdateUserName(outInDetailsViewDto.getUpdateName());
                outInDetailsExportVo.setUpdateUserTime(outInDetailsViewDto.getUpdateTime());
                list.add(outInDetailsExportVo);
            }

            //导出数据
            ExcelUtil.exportExcel(list, "入库明细信息导出", OutInDetailsExportVo.class, response);

        }else if (entityList.get(0).getInoutStatus()==1){
            initStockQuantity(outInDetailsViewDtos, getDictNameMap(SelectDataSource.WMS_OUT_WAREHOUSE_TYPE.getCode()));
            List<OutDetailsExportVo> list = new ArrayList<>();
            // 封装要导出的数据
            for (OutInDetailsViewDto outInDetailsViewDto : outInDetailsViewDtos) {
                OutDetailsExportVo outDetailsExportVo = new OutDetailsExportVo();
                BeanUtils.copyProperties(outInDetailsViewDto, outDetailsExportVo);
                outDetailsExportVo.setUpdateUserName(outInDetailsViewDto.getUpdateName());
                outDetailsExportVo.setUpdateUserTime(outInDetailsViewDto.getUpdateTime());
                list.add(outDetailsExportVo);
            }

            //导出数据
            ExcelUtil.exportExcel(list, "出库明细信息导出", OutDetailsExportVo.class, response);

        }

    }

    /**
     * 出库明细导出
     *
     * @param outInDetailsQueryDto 详细信息查询dto
     * @param response             回答
     * @author lifuhao
     * @date 2024/07/04 09:24:50
     */
    @Override
    public void outExport(OutInDetailsQueryDto outInDetailsQueryDto, HttpServletResponse response) {
        PageInfo<OutInDetailsViewDto> entityList = biz.queryOutInDetailsPage(outInDetailsQueryDto.setInoutStatus(1));
        if (entityList == null) {
            throw new CheckedException("无数据导出");
        }
        List<OutInDetailsViewDto> outInDetailsViewDtos = entityList.getList();
        initStockQuantity(outInDetailsViewDtos, getDictNameMap(SelectDataSource.WMS_OUT_WAREHOUSE_TYPE.getCode()));
        List<OutDetailsExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (OutInDetailsViewDto outInDetailsViewDto : outInDetailsViewDtos) {
            OutDetailsExportVo outDetailsExportVo = new OutDetailsExportVo();
            BeanUtils.copyProperties(outInDetailsViewDto, outDetailsExportVo);
            outDetailsExportVo.setUpdateUserName(outInDetailsViewDto.getUpdateName());
            outDetailsExportVo.setUpdateUserTime(outInDetailsViewDto.getUpdateTime());
            list.add(outDetailsExportVo);
        }

        //导出数据
        ExcelUtil.exportExcel(list, "出库明细信息导出", OutDetailsExportVo.class, response);
    }

    /**
     * 入库明细导出
     *
     * @param outInDetailsQueryDto 详细信息查询dto
     * @param response             回答
     * @author lifuhao
     * @date 2024/07/04 09:24:50
     */
    @Override
    public void inExport(OutInDetailsQueryDto outInDetailsQueryDto, HttpServletResponse response) {
        PageInfo<OutInDetailsViewDto> entityList = biz.queryOutInDetailsPage(outInDetailsQueryDto.setInoutStatus(1));
        if (entityList == null) {
            throw new CheckedException("无数据导出");
        }
        List<OutInDetailsViewDto> outInDetailsViewDtos = entityList.getList();
        initStockQuantity(outInDetailsViewDtos, getDictNameMap(SelectDataSource.WMS_IN_WAREHOUSE_TYPE.getCode()));
        List<OutInDetailsExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (OutInDetailsViewDto outInDetailsViewDto : outInDetailsViewDtos) {
            OutInDetailsExportVo outInDetailsExportVo = new OutInDetailsExportVo();
            BeanUtils.copyProperties(outInDetailsViewDto, outInDetailsExportVo);
            outInDetailsExportVo.setUpdateUserName(outInDetailsViewDto.getUpdateName());
            outInDetailsExportVo.setUpdateUserTime(outInDetailsViewDto.getUpdateTime());
            list.add(outInDetailsExportVo);
        }

        //导出数据
        ExcelUtil.exportExcel(list, "入库明细信息导出", OutInDetailsExportVo.class, response);
    }

    /**
     * 初始库存数量
     *
     * @param outInDetailsViewDtos 出入库视图dto页面信息
     * @param dictionNameMap
     * @author lifuhao
     * @date 2024/06/13 10:53:51
     */
    private void initStockQuantity(List<OutInDetailsViewDto> outInDetailsViewDtos, Map<String, String> dictionNameMap) {

        Map<String, StockDetailsReceipt> stockDetailsReceiptMap = new HashMap<>();
        List<String> stockDetailsReceiptIds = outInDetailsViewDtos.stream().map(OutInDetailsViewDto::getStockDetailsReceiptId).distinct().collect(Collectors.toList());
        if (CollUtil.isNotEmpty(stockDetailsReceiptIds)){
            List<StockDetailsReceipt> stockDetailsReceipts = stockDetailsReceiptBiz.queryList(StockDetailsReceiptQueryDto.builder().idList(stockDetailsReceiptIds).build());
            if (CollUtil.isNotEmpty(stockDetailsReceipts)){
                stockDetailsReceiptMap = stockDetailsReceipts.stream().collect(Collectors.toMap(StockDetailsReceipt::getId, Function.identity()));
            }
        }



//        List<String> locationIds = outInDetailsViewDtos.stream().map(OutInDetailsViewDto::getWarehouseLocationId).distinct().collect(Collectors.toList());
//        List<String> materialCodes = outInDetailsViewDtos.stream().map(OutInDetailsViewDto::getMaterialCode).distinct().collect(Collectors.toList());
//        List<String> modelCodeList = outInDetailsViewDtos.stream().map(OutInDetailsViewDto::getModelCode).distinct().collect(Collectors.toList());
//        List<String> articleNoList = outInDetailsViewDtos.stream().map(OutInDetailsViewDto::getArticleNo).distinct().collect(Collectors.toList());
//
//        List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto.builder()
//                .locationIdList(locationIds).modelCodeList(modelCodeList).articleNoList(articleNoList)
//                .materialCodeList(materialCodes).build());

//        Map<String, List<StockReceipt>> stockReceiptMap = new HashMap<>();
//        if (CollUtil.isNotEmpty(stockReceipts)) {
//            stockReceiptMap = stockReceipts.stream()
//                    .collect(Collectors.groupingBy(s -> s.getLocationId() + "_" + s.getMaterialCode()+"_"+s.getModelCode()+"_"+s.getArticleNo(), Collectors.toList()));
//
//        }
        Map<String, String> warehouseMap = getWarehouseMap();
        Map<String, String> warehouseAreaMap = getWarehouseAreaMap();
        Map<String, String> warehouseLocationMap = getWarehouseLocationMap();

        for (OutInDetailsViewDto outInDetailsViewDto : outInDetailsViewDtos) {

            if (warehouseMap.containsKey(outInDetailsViewDto.getWarehouseId())) {
                outInDetailsViewDto.setWarehouseName(warehouseMap.get(outInDetailsViewDto.getWarehouseId()));
            }
            if (warehouseAreaMap.containsKey(outInDetailsViewDto.getWarehouseAreaId())) {
                outInDetailsViewDto.setWarehouseAreaName(warehouseAreaMap.get(outInDetailsViewDto.getWarehouseAreaId()));
            }
            if (warehouseLocationMap.containsKey(outInDetailsViewDto.getWarehouseLocationId())) {
                outInDetailsViewDto.setWarehouseLocationName(warehouseLocationMap.get(outInDetailsViewDto.getWarehouseLocationId()));
            }

            outInDetailsViewDto.setInoutStatusName(InOutStatus.getNameByCode(outInDetailsViewDto.getInoutStatus()));
            if (dictionNameMap.containsKey(outInDetailsViewDto.getInoutReceiptType())) {
                outInDetailsViewDto.setInoutReceiptTypeName(dictionNameMap.get(outInDetailsViewDto.getInoutReceiptType()));
            }
            if (stockDetailsReceiptMap.containsKey(outInDetailsViewDto.getStockDetailsReceiptId())){
                StockDetailsReceipt stockDetailsReceipt = stockDetailsReceiptMap.get(outInDetailsViewDto.getStockDetailsReceiptId());
                outInDetailsViewDto.setStockQuantity(stockDetailsReceipt.getStockQuantity());
            }


//            String key = outInDetailsViewDto.getWarehouseLocationId() + "_" + outInDetailsViewDto.getMaterialCode() + "_" + outInDetailsViewDto.getModelCode() + "_" + outInDetailsViewDto.getArticleNo();
//            if (stockReceiptMap.containsKey(key)) {
//                List<StockReceipt> stockReceiptList = stockReceiptMap.get(key);
//                BigDecimal stockQuantity = stockReceiptList.stream().filter(stockReceipt ->
//                                stockReceipt.getStockQuantity() != null).map(StockReceipt::getStockQuantity)
//                        .reduce(BigDecimal::add)
//                        .orElse(BigDecimal.ZERO);
//
//                outInDetailsViewDto.setStockQuantity(stockQuantity);
//            }
        }
    }


    /**
     * 获取仓库地图
     *
     * @return {@link Map }<{@link String }, {@link String }>
     * @author lifuhao
     * @date 2024/06/13 19:41:35
     */
    public Map<String, String> getWarehouseMap() {
        Map<String, String> warehouseMap = warehouseBiz
                .queryList(new WarehouseQueryDto()).stream().collect(Collectors.toMap(Warehouse::getId, Warehouse::getWarehouseName));
        return warehouseMap;
    }

    /**
     * 获取仓库区域地图
     *
     * @return {@link Map }<{@link String }, {@link String }>
     * @author lifuhao
     * @date 2024/06/13 19:41:37
     */
    public Map<String, String> getWarehouseAreaMap() {
        Map<String, String> warehouseAreaMap = warehouseAreaBiz
                .queryList(new WarehouseAreaQueryDto()).stream().collect(Collectors.toMap(WarehouseArea::getId, WarehouseArea::getAreaName));
        return warehouseAreaMap;
    }

    /**
     * 获取仓库位置图
     *
     * @return {@link Map }<{@link String }, {@link String }>
     * @author lifuhao
     * @date 2024/06/13 19:41:39
     */
    public Map<String, String> getWarehouseLocationMap() {
        Map<String, String> warehouseLocationMap = warehouseLocationBiz
                .queryList(new WarehouseLocationQueryDto()).stream().collect(Collectors.toMap(WarehouseLocation::getId, WarehouseLocation::getLocationName));
        return warehouseLocationMap;
    }

    /**
     * 获取数据字典名称
     *
     * @param code 密码
     * @return {@link Map }<{@link String }, {@link String }>
     * @author lifuhao
     * @date 2024/06/13 19:41:43
     */
    private Map<String, String> getDictNameMap(String code) {
        // 获取数据字典 入库类型
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(code).build());
        Map<String, String> dictionNameMap = dataDictionaryDetailViewDtos.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName));
        return dictionNameMap;
    }


}
