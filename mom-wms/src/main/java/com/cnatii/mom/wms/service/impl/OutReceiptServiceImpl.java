package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.crop.client.CropInstructFormClient;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataMaterialClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.wms.InOutStatus;
import com.cnatii.mom.common.enums.wms.OutStatus;
import com.cnatii.mom.common.enums.wms.RelaxClothStatus;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.client.ShippingOrderDetailsClient;
import com.cnatii.mom.common.wms.dto.add.OutInDetailsAddDto;
import com.cnatii.mom.common.wms.dto.add.OutInReceiptAddDto;
import com.cnatii.mom.common.wms.dto.add.OutReceiptDetailAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.modify.StockDetailsReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.*;
import com.cnatii.mom.common.wms.dto.view.OutReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.StockDetailsReceiptViewDto;
import com.cnatii.mom.wms.biz.*;
import com.cnatii.mom.wms.entity.*;
import com.cnatii.mom.wms.mapper.OutReceiptMapper;
import com.cnatii.mom.wms.mapper.StockDetailsReceiptMapper;
import com.cnatii.mom.wms.service.OutReceiptService;
import com.cnatii.mom.wms.service.StockDetailsReceiptService;
import com.cnatii.mom.wms.vo.output.OutReceiptExportVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
 * WMS出库单 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Service
@Slf4j
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class OutReceiptServiceImpl implements OutReceiptService {

    private final OutReceiptBiz biz;
    private final WarehouseBiz warehouseBiz;
    private final WarehouseAreaBiz warehouseAreaBiz;
    private final WarehouseLocationBiz warehouseLocationBiz;
    private final DataDictionaryDetailClient dataDictionaryDetailClient;
    private final StockReceiptBiz stockReceiptBiz;
    private final StockDetailsReceiptService stockDetailsReceiptService;
    private final StockDetailsReceiptBiz stockDetailsReceiptBiz;
    private final OutInDetailsBiz outInDetailsBiz;
    private final OutInReceiptBiz outInReceiptBiz;
    private final RelaxClothBiz relaxClothBiz;
    private final RelaxClothDetailBiz relaxClothDetailBiz;
    private final OutReceiptDetailBiz outReceiptDetailBiz;
    private final DeliveryReceiptBiz deliveryReceiptBiz;
    private final InReceiptBiz inReceiptBiz;
    private final CropInstructFormClient cropInstructFormClient;
    private final ShippingOrderDetailsClient shippingOrderDetailsClient;
    private final FabricPickingHeaderBiz fabricPickingHeaderBiz;
    private final DataMaterialClient dataMaterialClient;

    @Override
    public Boolean outBound(OutReceiptModifyDto modifyDto) {
        if (modifyDto == null) {
            return false;
        }
        log.info("出库逻辑开始");

        OutReceipt queryoutReceipt = outBoundGetCheckOutReceipt(modifyDto);
        
        FabricPickingHeader fabricPickingHeader = null;
        if (StrUtil.isNotBlank(queryoutReceipt.getFabricPickingHeaderId())){
            fabricPickingHeader = fabricPickingHeaderBiz.queryById(queryoutReceipt.getFabricPickingHeaderId());
        }

        // 获取库存主表信息键值对
        List<String> stockReceiptIds = modifyDto.getStockDetailsReceiptPutVos().stream().map(StockDetailsReceiptModifyDto::getStockReceiptId).distinct().collect(Collectors.toList());
        List<String> stockReceiptDetailIds = modifyDto.getStockDetailsReceiptPutVos().stream().map(StockDetailsReceiptModifyDto::getId).distinct().collect(Collectors.toList());

        Map<String, StockReceipt> stockReceiptMap = outBoundGetStringStockReceiptMap(stockReceiptIds);
        Map<String, StockDetailsReceipt> stockDetailsReceiptMap = outBoundGetStringStockDetailsReceiptMap(stockReceiptDetailIds);

        //修改出库单
        BigDecimal outQuantity = modifyDto.getStockDetailsReceiptPutVos().stream().map(StockDetailsReceiptModifyDto::getOutboundQuantity).reduce(BigDecimal.ZERO, BigDecimal::add);
        modifyDto.setSpareQuantity(modifyDto.getSpareQuantity().compareTo(outQuantity) > 0 ? modifyDto.getSpareQuantity().subtract(outQuantity) : BigDecimal.ZERO);
        if (modifyDto.getSpareQuantity().compareTo(BigDecimal.ZERO) <= 0){
            modifyDto.setOutStatus(OutStatus.OUTBOUND_STATUS.getCode());
            if (fabricPickingHeader!= null){
                fabricPickingHeader.setStatus(2);
            }
        }else {
            modifyDto.setOutStatus(OutStatus.NOT_OUTBOUND_STATUS.getCode());
            if (fabricPickingHeader!= null){
                fabricPickingHeader.setStatus(2);
            }
        }
        modifyDto.setOutUser(modifyDto.getUpdateName());
        modifyDto.setOutTime(LocalDateTime.now());

        OutBoundParamMap result = getOutBoundParamMap(modifyDto, stockDetailsReceiptMap, stockReceiptMap, queryoutReceipt);
        updataOtherOutBound(modifyDto, fabricPickingHeader, result);
        log.info("出库逻辑结束");
        return Boolean.TRUE;
    }

    /**
     * 更新其他表
     * @param modifyDto
     * @param fabricPickingHeader
     * @param result
     */
    private void updataOtherOutBound(OutReceiptModifyDto modifyDto, FabricPickingHeader fabricPickingHeader, OutBoundParamMap result) {
        if (fabricPickingHeader != null){
            fabricPickingHeaderBiz.updateById(fabricPickingHeader);
        }
        OutReceipt outReceipt = OutReceiptMapper.INSTANCE.modifyDto2Entity(modifyDto);
        biz.updateById(outReceipt);
        if (CollUtil.isNotEmpty(result.updateStockDetailsReceipts())){
            stockDetailsReceiptBiz.updateBatchById(result.updateStockDetailsReceipts());
        }
        if (CollUtil.isNotEmpty(result.outReceiptDetailUpdate())) {
            outReceiptDetailBiz.updateBatchById(result.outReceiptDetailUpdate());
        }
        if (CollUtil.isNotEmpty(result.outReceiptDetailAddDtos())) {
            outReceiptDetailBiz.batchAdd(result.outReceiptDetailAddDtos());
        }
        if (CollUtil.isNotEmpty(result.updateOutInDetails())) {
            outInDetailsBiz.updateBatchById(result.updateOutInDetails());
        }
        if (CollUtil.isNotEmpty(result.addDtoArrayList())) {
            outInDetailsBiz.batchAdd(result.addDtoArrayList());
        }

        if (CollUtil.isNotEmpty(result.updateOutInReceipts())) {
            outInReceiptBiz.updateBatchById(result.updateOutInReceipts());
        }
        if (CollUtil.isNotEmpty(result.addOutInReceiptAddDtos())) {
            outInReceiptBiz.batchAdd(result.addOutInReceiptAddDtos());
        }
        if (CollUtil.isNotEmpty(result.updateStockReceipts())) {
            stockReceiptBiz.updateBatchById(result.updateStockReceipts());
        }
    }

    private OutBoundParamMap getOutBoundParamMap(OutReceiptModifyDto modifyDto, Map<String, StockDetailsReceipt> stockDetailsReceiptMap, Map<String, StockReceipt> stockReceiptMap, OutReceipt queryoutReceipt) {
        List<OutReceiptDetailAddDto> outReceiptDetailAddDtos = new ArrayList<>();
        List<OutReceiptDetail> outReceiptDetailUpdate = new ArrayList<>();

        List<OutInDetails> updateOutInDetails = new ArrayList<>();
        List<OutInDetailsAddDto> addDtoArrayList = new ArrayList<>();

        List<OutInReceipt> updateOutInReceipts = new ArrayList<>();
        List<OutInReceiptAddDto> addOutInReceiptAddDtos = new ArrayList<>();

        List<StockReceipt> updateStockReceipts = new ArrayList<>();
        List<StockDetailsReceipt> updateStockDetailsReceipts = new ArrayList<>();
        for (StockDetailsReceiptModifyDto s : modifyDto.getStockDetailsReceiptPutVos()) {
            if (s.getOutboundQuantity() == null || s.getOutboundQuantity().compareTo(BigDecimal.ZERO) < 0) {
                throw new CheckedException("请选择出库数量");
            }

            if (s.getStockQuantity().compareTo(s.getOutboundQuantity()) < 0) {
                throw new CheckedException("出库数量不能大于库存数量");
            }

            s.setStockQuantity(s.getStockQuantity().compareTo(s.getOutboundQuantity()) > 0
                    ? s.getStockQuantity().subtract(s.getOutboundQuantity()) : BigDecimal.ZERO);


            StockReceipt stockReceipt = null;
            if (stockDetailsReceiptMap.containsKey(s.getId())){
                StockDetailsReceipt stockDetailsReceipt = stockDetailsReceiptMap.get(s.getId());
                stockDetailsReceipt.setStockQuantity(s.getStockQuantity());
                updateStockDetailsReceipts.add(stockDetailsReceipt);

                if (stockReceiptMap.containsKey(stockDetailsReceipt.getStockReceiptId())) {
                    // 1.修改库存主表库存数量
                    stockReceipt = stockReceiptMap.get(s.getStockReceiptId());
                    stockReceipt.setStockQuantity(stockReceipt.getStockQuantity().subtract(s.getOutboundQuantity()));
                    updateStockReceipts.add(stockReceipt);
                }
            }
            if (stockReceipt == null){
               throw new ServiceException("未查到库存信息");
            }


            modifyDto.setLocationId(modifyDto.getLocationId());
            modifyDto.setAreaId(modifyDto.getAreaId());
            modifyDto.setWarehouseId(modifyDto.getWarehouseId());

            assembleAddOrUpdateReceiptDetail(modifyDto, s, stockReceipt, outReceiptDetailUpdate, outReceiptDetailAddDtos);

            assembleAddOrUpdateOutInDetail(s, stockReceipt, updateOutInDetails, queryoutReceipt, addDtoArrayList);

            assembleAddOrUpdateOutInReceipt(s, stockReceipt, updateOutInReceipts, addOutInReceiptAddDtos);

        }
        OutBoundParamMap result = new OutBoundParamMap(outReceiptDetailAddDtos, outReceiptDetailUpdate, updateOutInDetails, addDtoArrayList, updateOutInReceipts, addOutInReceiptAddDtos, updateStockReceipts, updateStockDetailsReceipts);
        return result;
    }

    private record OutBoundParamMap(List<OutReceiptDetailAddDto> outReceiptDetailAddDtos, List<OutReceiptDetail> outReceiptDetailUpdate, List<OutInDetails> updateOutInDetails, List<OutInDetailsAddDto> addDtoArrayList, List<OutInReceipt> updateOutInReceipts, List<OutInReceiptAddDto> addOutInReceiptAddDtos, List<StockReceipt> updateStockReceipts, List<StockDetailsReceipt> updateStockDetailsReceipts) {
    }

    private void assembleAddOrUpdateOutInReceipt(StockDetailsReceiptModifyDto s, StockReceipt stockReceipt, List<OutInReceipt> updateOutInReceipts, List<OutInReceiptAddDto> addOutInReceiptAddDtos) {
        List<OutInReceipt> outInReceipts = outInReceiptBiz.queryList(OutInReceiptQueryDto.builder()
                .eqWarehouseId(stockReceipt.getWarehouseId())
                .eqWarehouseAreaId(stockReceipt.getAreaId())
                .eqWarehouseLocationId(stockReceipt.getLocationId())
                .dyelot(stockReceipt.getDeliveryDyelot())
                .articleNo(stockReceipt.getArticleNo())
                .modelCode(stockReceipt.getModelCode())
                .isItNull(true)
                .build());


        if (CollUtil.isNotEmpty(outInReceipts)) {
            // 存在相同库位相同款的出入库单，更新出入库汇总的入库数量
            OutInReceipt outInReceipt = outInReceipts.get(0);
            outInReceipt.setOutQuantity(outInReceipt.getOutQuantity().add(s.getOutboundQuantity()));
            outInReceipt.setStockQuantity(outInReceipt.getStockQuantity().compareTo(s.getOutboundQuantity()) > 0 ?
                    outInReceipt.getStockQuantity().subtract(s.getOutboundQuantity()) : BigDecimal.ZERO);
            updateOutInReceipts.add(outInReceipt);
        } else {

            // 新增出入库汇总
            OutInReceiptAddDto outInReceiptAddDto = new OutInReceiptAddDto();
            outInReceiptAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
            outInReceiptAddDto.setWarehouseId(stockReceipt.getWarehouseId());
            outInReceiptAddDto.setWarehouseAreaId(stockReceipt.getAreaId());
            outInReceiptAddDto.setWarehouseLocationId(stockReceipt.getLocationId());
            outInReceiptAddDto.setOutQuantity(s.getOutboundQuantity());
            outInReceiptAddDto.setInputQuantity(BigDecimal.ZERO);
            outInReceiptAddDto.setStockQuantity(BigDecimal.ZERO);
            outInReceiptAddDto.setDyelot(stockReceipt.getDeliveryDyelot());
            outInReceiptAddDto.setArticleNo(stockReceipt.getArticleNo());
            outInReceiptAddDto.setColor(stockReceipt.getColor());
            outInReceiptAddDto.setWidth(s.getWidth());
            outInReceiptAddDto.setGram(s.getGram());
            outInReceiptAddDto.setUnit(s.getUnit());
            outInReceiptAddDto.setModelCode(stockReceipt.getModelCode());
            outInReceiptAddDto.setStyleClassifyName(stockReceipt.getStyleClassifyName());
            addOutInReceiptAddDtos.add(outInReceiptAddDto);
        }
    }

    private void assembleAddOrUpdateOutInDetail(StockDetailsReceiptModifyDto s, StockReceipt stockReceipt, List<OutInDetails> updateOutInDetails, OutReceipt queryoutReceipt, List<OutInDetailsAddDto> addDtoArrayList) {
        //保存出入库明细
        List<OutInDetails> outInDetails = outInDetailsBiz.queryList(OutInDetailsQueryDto.builder()
                .eqWarehouseId(stockReceipt.getWarehouseId())
                .eqWarehouseAreaId(stockReceipt.getAreaId())
                .eqWarehouseLocationId(stockReceipt.getLocationId())
                .inoutStatus(InOutStatus.OUT_STATUS.getCode())
                .articleNo(stockReceipt.getArticleNo())
                .dyelot(s.getDeliveryDyelot())
                .modelCode(stockReceipt.getModelCode())
                .materialCode(stockReceipt.getMaterialCode())
                .materialName(stockReceipt.getMaterialName())
                .volumeNumber(s.getVolumeNumber())
                .stockDetailsReceiptId(s.getId())
                .isItNull(true).build());

        if (CollUtil.isNotEmpty(outInDetails)) {
            OutInDetails outInDetailsInfo = outInDetails.get(0);
            outInDetailsInfo.setOperationsQuantity(outInDetailsInfo.getOperationsQuantity().add(s.getOutboundQuantity()));
            updateOutInDetails.add(outInDetailsInfo);
        } else {
            // 新增出库明细
            OutInDetailsAddDto outInDetailsAddDto = new OutInDetailsAddDto();
            outInDetailsAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
            outInDetailsAddDto.setWarehouseId(stockReceipt.getWarehouseId());
            outInDetailsAddDto.setWarehouseAreaId(stockReceipt.getAreaId());
            outInDetailsAddDto.setWarehouseLocationId(stockReceipt.getLocationId());
            outInDetailsAddDto.setInoutStatus(InOutStatus.OUT_STATUS.getCode());
            outInDetailsAddDto.setInoutReceiptType("2");
            outInDetailsAddDto.setOperationsQuantity(s.getOutboundQuantity());
            outInDetailsAddDto.setMaterialCode(queryoutReceipt.getMaterialCode());
            outInDetailsAddDto.setMaterialName(queryoutReceipt.getMaterialName());
            outInDetailsAddDto.setDyelot(stockReceipt.getDeliveryDyelot());
            outInDetailsAddDto.setArticleNo(queryoutReceipt.getArticleNo());
            outInDetailsAddDto.setColor(s.getColor());
            outInDetailsAddDto.setWidth(s.getWidth());
            outInDetailsAddDto.setGram(s.getGram());
            outInDetailsAddDto.setUnit(s.getGram());
            outInDetailsAddDto.setModelCode(queryoutReceipt.getModelCode());
            outInDetailsAddDto.setStyleClassifyName(stockReceipt.getStyleClassifyName());
            outInDetailsAddDto.setMaterialType(s.getMaterialType());
            outInDetailsAddDto.setCustomer(stockReceipt.getCustomer());
            outInDetailsAddDto.setVolumeNumber(s.getVolumeNumber());
            outInDetailsAddDto.setStockDetailsReceiptId(s.getId());
            addDtoArrayList.add(outInDetailsAddDto);
        }
    }

    private void assembleAddOrUpdateReceiptDetail(OutReceiptModifyDto modifyDto, StockDetailsReceiptModifyDto s, StockReceipt stockReceipt, List<OutReceiptDetail> outReceiptDetailUpdate, List<OutReceiptDetailAddDto> outReceiptDetailAddDtos) {
        List<OutReceiptDetail> outReceiptDetails = outReceiptDetailBiz.queryList(OutReceiptDetailQueryDto.builder().outReceiptId(modifyDto.getId())
                .deliveryDyelot(stockReceipt.getDeliveryDyelot()).modelCode(stockReceipt.getModelCode())
                .articleNo(stockReceipt.getArticleNo()).shippingOrderDetailsId(s.getShippingOrderDetailsId()).build());
        if (CollUtil.isNotEmpty(outReceiptDetails)) {
            OutReceiptDetail outReceiptDetail = outReceiptDetails.get(0);
            outReceiptDetail.setOutQuantity(outReceiptDetail.getOutQuantity().add(s.getOutboundQuantity()));
            outReceiptDetail.setSpareQuantity(s.getStockQuantity());
            outReceiptDetail.setStockQuantity(s.getStockQuantity());
            outReceiptDetailUpdate.add(outReceiptDetail);
        } else {
            // 保存出库明细
            OutReceiptDetailAddDto outReceiptDetailAddDto = new OutReceiptDetailAddDto();
            outReceiptDetailAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
            outReceiptDetailAddDto.setDeliveryDyelot(s.getDeliveryDyelot());
            outReceiptDetailAddDto.setModelCode(stockReceipt.getModelCode());
            outReceiptDetailAddDto.setStyleClassifyName(stockReceipt.getStyleClassifyName());
            outReceiptDetailAddDto.setStockQuantity(s.getStockQuantity());
            outReceiptDetailAddDto.setSpareQuantity(s.getStockQuantity());
            outReceiptDetailAddDto.setOutQuantity(s.getOutboundQuantity());
            outReceiptDetailAddDto.setArticleNo(stockReceipt.getArticleNo());
            outReceiptDetailAddDto.setColor(s.getColor());
            outReceiptDetailAddDto.setWidth(s.getWidth());
            outReceiptDetailAddDto.setGram(s.getGram());
            outReceiptDetailAddDto.setUnit(s.getUnit());
            outReceiptDetailAddDto.setOutReceiptId(modifyDto.getId());
            outReceiptDetailAddDto.setShippingOrderDetailsId(s.getShippingOrderDetailsId());
            outReceiptDetailAddDtos.add(outReceiptDetailAddDto);
        }
    }

    private Map<String, StockDetailsReceipt> outBoundGetStringStockDetailsReceiptMap(List<String> stockReceiptDetailIds) {
        Map<String, StockDetailsReceipt> stockDetailsReceiptMap = new HashMap<>();
        if (CollUtil.isNotEmpty(stockReceiptDetailIds)){
            List<StockDetailsReceipt> stockDetailsReceipts = stockDetailsReceiptBiz.queryList(StockDetailsReceiptQueryDto.builder().idList(stockReceiptDetailIds).build());
            if (CollUtil.isEmpty(stockDetailsReceipts)) {
                throw new ServiceException("未查到库存信息");
            }
            stockDetailsReceiptMap = stockDetailsReceipts.stream().collect(Collectors.toMap(StockDetailsReceipt::getId, Function.identity(), (k1, k2) -> k1));
        }
        return stockDetailsReceiptMap;
    }

    private Map<String, StockReceipt> outBoundGetStringStockReceiptMap(List<String> stockReceiptIds) {
        Map<String, StockReceipt> stockReceiptMap = new HashMap<>();
        if (CollUtil.isNotEmpty(stockReceiptIds)) {
            List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto.builder().idList(stockReceiptIds).build());
            if (CollUtil.isNotEmpty(stockReceipts)){
                stockReceiptMap = stockReceipts.stream().collect(Collectors.toMap(StockReceipt::getId, Function.identity(), (k1, k2) -> k1));
            }
        }
        return stockReceiptMap;
    }

    private OutReceipt outBoundGetCheckOutReceipt(OutReceiptModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getStockDetailsReceiptPutVos())) {
            throw new CheckedException("请选择要出库的信息");
        }

        OutReceipt queryoutReceipt = biz.queryById(modifyDto.getId());
        if (queryoutReceipt == null){
            throw new ServiceException("未查到出库单信息");
        }

        List<RelaxCloth> relaxCloths = relaxClothBiz.queryList(RelaxClothQueryDto.builder().outReceiptId(modifyDto.getId()).build());
        if (CollUtil.isNotEmpty(relaxCloths) && queryoutReceipt.getRelaxClothResultStatus().equals(RelaxClothStatus.NOT_PACK_CLOTH_STATUS.getCode())) {
            throw new CheckedException("请先完成松布再进行出库");
        }

        
        return queryoutReceipt;
    }


//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public Boolean outBound(OutReceiptModifyDto modifyDto) {
//
//        if (modifyDto == null) {
//            return false;
//        }
//
//        OutReceipt queryoutReceipt = biz.queryById(modifyDto.getId());
//
//        List<RelaxCloth> relaxCloths = relaxClothBiz.queryList(RelaxClothQueryDto.builder().outReceiptId(modifyDto.getId()).build());
//
//        if (CollUtil.isNotEmpty(relaxCloths) &&!queryoutReceipt.getRelaxClothResultStatus()) {
//            throw new CheckedException("请先完成松布再进行出库");
//        }
//
//        if (CollUtil.isEmpty(modifyDto.getStockReceiptPutVoList())) {
//            throw new CheckedException("请选择要出库的信息");
//        }
//
//        for (StockReceiptModifyDto stockReceiptModifyDto : modifyDto.getStockReceiptPutVoList()) {
//            if (stockReceiptModifyDto.getOutboundQuantity() == null || stockReceiptModifyDto.getOutboundQuantity().compareTo(BigDecimal.ZERO) < 0) {
//                throw new CheckedException("请选择出库数量");
//            }
//
//            if (stockReceiptModifyDto.getStockQuantity().compareTo(stockReceiptModifyDto.getOutboundQuantity()) < 0) {
//                throw new CheckedException("出库数量不能大于库存数量");
//            }
//
//            stockReceiptModifyDto.setStockQuantity(stockReceiptModifyDto.getStockQuantity().compareTo(stockReceiptModifyDto.getOutboundQuantity())>0
//                    ?stockReceiptModifyDto.getStockQuantity().subtract(stockReceiptModifyDto.getOutboundQuantity()):BigDecimal.ZERO);
//        }
//        StockReceiptQueryDto stockReceiptQueryDto = new StockReceiptQueryDto();
//        stockReceiptQueryDto.setMaterialCode(queryoutReceipt.getMaterialCode());
//        stockReceiptQueryDto.setMaterialName(queryoutReceipt.getMaterialName());
//        stockReceiptQueryDto.setModelCode(queryoutReceipt.getModelCode());
//        stockReceiptQueryDto.setArticleNo(queryoutReceipt.getArticleNo());
//        List<StockReceipt> stockReceiptList = stockReceiptBiz.queryList(stockReceiptQueryDto);
//        BigDecimal stockQuantityAll = BigDecimal.ZERO;
//        if (CollUtil.isNotEmpty(stockReceiptList)){
//           stockQuantityAll = stockQuantityAll.add(stockReceiptList.stream().filter(stockReceipt -> stockReceipt.getStockQuantity() != null)
//                    .map(StockReceipt::getStockQuantity)
//                    .reduce(BigDecimal::add)
//                    .orElse(BigDecimal.ZERO));
//        }
//        List<StockReceipt> stockReceipts = StockReceiptMapper.INSTANCE.modifyDtoList2EntityList(modifyDto.getStockReceiptPutVoList());
//        stockReceiptBiz.updateBatchById(stockReceipts);
//
//        //修改出库单
//        BigDecimal outQuantity = modifyDto.getStockReceiptPutVoList().stream().map(StockReceiptModifyDto::getOutboundQuantity).reduce(BigDecimal.ZERO, BigDecimal::add);
//        modifyDto.setOutQuantity(outQuantity);
////        if (queryoutReceipt.getOutQuantity().compareTo(outQuantity) > 0) {
////            modifyDto.setSpareQuantity(queryoutReceipt.getOutQuantity().subtract(outQuantity));
////        }else {
////            modifyDto.setSpareQuantity(BigDecimal.ZERO);
////        }
//        modifyDto.setStockQuantity(stockQuantityAll.compareTo(outQuantity)>0?stockQuantityAll.subtract(outQuantity):BigDecimal.ZERO);
//        modifyDto.setSpareQuantity(stockQuantityAll.compareTo(outQuantity)>0?stockQuantityAll.subtract(outQuantity):BigDecimal.ZERO);
//        modifyDto.setOutStatus(OutStatus.OUTBOUND_STATUS.getCode());
//        modifyDto.setOutUser(stockReceipts.get(0).getUpdateName());
//        modifyDto.setOutTime(LocalDateTime.now());
//
//
//        List<OutReceiptDetailAddDto> outReceiptDetailAddDtos = new ArrayList<>();
//        List<OutReceiptDetail> outReceiptDetailUpdate = new ArrayList<>();
//
//        List<OutInDetails> updateOutInDetails = new ArrayList<>();
//        List<OutInDetailsAddDto> addDtoArrayList = new ArrayList<>();
//
//        List<OutInReceipt> updateOutInReceipts = new ArrayList<>();
//        List<OutInReceiptAddDto> addOutInReceiptAddDtos = new ArrayList<>();
//        for (StockReceiptModifyDto stockReceiptModifyDto : modifyDto.getStockReceiptPutVoList()) {
//
//            modifyDto.setLocationId(modifyDto.getLocationId());
//            modifyDto.setAreaId(modifyDto.getAreaId());
//            modifyDto.setWarehouseId(modifyDto.getWarehouseId());
//
//            List<OutReceiptDetail> outReceiptDetails = outReceiptDetailBiz.queryList(OutReceiptDetailQueryDto.builder().outReceiptId(modifyDto.getId())
//                    .deliveryDyelot(stockReceiptModifyDto.getDeliveryDyelot()).modelCode(stockReceiptModifyDto.getModelCode())
//                    .articleNo(stockReceiptModifyDto.getArticleNo()).build());
//            if (CollUtil.isNotEmpty(outReceiptDetails)){
//                OutReceiptDetail outReceiptDetail = outReceiptDetails.get(0);
//                outReceiptDetail.setOutQuantity(outReceiptDetail.getOutQuantity().add(stockReceiptModifyDto.getOutboundQuantity()));
//                outReceiptDetail.setSpareQuantity(stockReceiptModifyDto.getStockQuantity());
//                outReceiptDetail.setStockQuantity(stockReceiptModifyDto.getStockQuantity());
//                outReceiptDetailUpdate.add(outReceiptDetail);
//            }else {
//                // 保存出库明细
//                OutReceiptDetailAddDto outReceiptDetailAddDto = new OutReceiptDetailAddDto();
//                outReceiptDetailAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
//                outReceiptDetailAddDto.setDeliveryDyelot(stockReceiptModifyDto.getDeliveryDyelot());
//                outReceiptDetailAddDto.setModelCode(stockReceiptModifyDto.getModelCode());
//                outReceiptDetailAddDto.setStyleClassifyName(stockReceiptModifyDto.getStyleClassifyName());
//                outReceiptDetailAddDto.setStockQuantity(stockReceiptModifyDto.getStockQuantity());
//                outReceiptDetailAddDto.setSpareQuantity(stockReceiptModifyDto.getStockQuantity());
//                outReceiptDetailAddDto.setOutQuantity(stockReceiptModifyDto.getOutboundQuantity());
//                outReceiptDetailAddDto.setArticleNo(stockReceiptModifyDto.getArticleNo());
//                outReceiptDetailAddDto.setColor(stockReceiptModifyDto.getColor());
//                outReceiptDetailAddDto.setWidth(stockReceiptModifyDto.getWidth());
//                outReceiptDetailAddDto.setGram(stockReceiptModifyDto.getGram());
//                outReceiptDetailAddDto.setUnit(stockReceiptModifyDto.getUnit());
//                outReceiptDetailAddDto.setOutReceiptId(modifyDto.getId());
//                outReceiptDetailAddDtos.add(outReceiptDetailAddDto);
//            }
//
//            //保存出入库明细
//            List<OutInDetails> outInDetails = outInDetailsBiz.queryList(OutInDetailsQueryDto.builder()
//                    .eqWarehouseId(stockReceiptModifyDto.getWarehouseId())
//                    .eqWarehouseAreaId(stockReceiptModifyDto.getAreaId())
//                    .eqWarehouseLocationId(stockReceiptModifyDto.getLocationId())
//                    .inoutStatus(InOutStatus.OUT_STATUS.getCode())
//                    .articleNo(stockReceiptModifyDto.getArticleNo())
//                    .dyelot(stockReceiptModifyDto.getDeliveryDyelot())
//                    .modelCode(stockReceiptModifyDto.getModelCode())
//                    .materialCode(stockReceiptModifyDto.getMaterialCode())
//                    .materialName(stockReceiptModifyDto.getMaterialName())
//                    .isItNull(true).build());
//
//            if (CollUtil.isNotEmpty(outInDetails)) {
//                OutInDetails outInDetailsInfo = outInDetails.get(0);
//                outInDetailsInfo.setOperationsQuantity(outInDetailsInfo.getOperationsQuantity().add(stockReceiptModifyDto.getOutboundQuantity()));
//                updateOutInDetails.add(outInDetailsInfo);
//            } else {
//                // 新增出库明细
//                OutInDetailsAddDto outInDetailsAddDto = new OutInDetailsAddDto();
//                outInDetailsAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
//                outInDetailsAddDto.setWarehouseId(stockReceiptModifyDto.getWarehouseId());
//                outInDetailsAddDto.setWarehouseAreaId(stockReceiptModifyDto.getAreaId());
//                outInDetailsAddDto.setWarehouseLocationId(stockReceiptModifyDto.getLocationId());
//                outInDetailsAddDto.setInoutStatus(InOutStatus.OUT_STATUS.getCode());
//                outInDetailsAddDto.setInoutReceiptType("2");
//                outInDetailsAddDto.setOperationsQuantity(modifyDto.getOutQuantity());
//                outInDetailsAddDto.setMaterialCode(queryoutReceipt.getMaterialCode());
//                outInDetailsAddDto.setMaterialName(queryoutReceipt.getMaterialName());
//                outInDetailsAddDto.setDyelot(stockReceiptModifyDto.getDeliveryDyelot());
//                outInDetailsAddDto.setArticleNo(queryoutReceipt.getArticleNo());
//                outInDetailsAddDto.setColor(stockReceiptModifyDto.getColor());
//                outInDetailsAddDto.setWidth(stockReceiptModifyDto.getWidth());
//                outInDetailsAddDto.setGram(stockReceiptModifyDto.getGram());
//                outInDetailsAddDto.setUnit(stockReceiptModifyDto.getGram());
//                outInDetailsAddDto.setModelCode(queryoutReceipt.getModelCode());
//                outInDetailsAddDto.setStyleClassifyName(stockReceiptModifyDto.getStyleClassifyName());
//                outInDetailsAddDto.setMaterialType(stockReceiptModifyDto.getMaterialType());
//                outInDetailsAddDto.setCustomer(stockReceiptModifyDto.getCustomer());
//                addDtoArrayList.add(outInDetailsAddDto);
//            }
//
//            List<OutInReceipt> outInReceipts = outInReceiptBiz.queryList(OutInReceiptQueryDto.builder()
//                    .eqWarehouseId(stockReceiptModifyDto.getWarehouseId())
//                    .eqWarehouseAreaId(stockReceiptModifyDto.getAreaId())
//                    .eqWarehouseLocationId(stockReceiptModifyDto.getLocationId())
//                    .dyelot(stockReceiptModifyDto.getDeliveryDyelot())
//                    .articleNo(stockReceiptModifyDto.getArticleNo())
//                    .modelCode(stockReceiptModifyDto.getModelCode())
//                    .isItNull(true)
//                    .build());
//
//
//            if (CollUtil.isNotEmpty(outInReceipts)) {
//                // 存在相同库位相同款的出入库单，更新出入库汇总的入库数量
//                OutInReceipt outInReceipt = outInReceipts.get(0);
//                outInReceipt.setOutQuantity(outInReceipt.getOutQuantity().add(stockReceiptModifyDto.getOutboundQuantity()));
//                outInReceipt.setStockQuantity(outInReceipt.getStockQuantity().compareTo(stockReceiptModifyDto.getOutboundQuantity())>0?
//                        outInReceipt.getStockQuantity().subtract(stockReceiptModifyDto.getOutboundQuantity()):BigDecimal.ZERO);
//                updateOutInReceipts.add(outInReceipt);
//            } else {
//
//                // 新增出入库汇总
//                OutInReceiptAddDto outInReceiptAddDto = new OutInReceiptAddDto();
//                outInReceiptAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
//                outInReceiptAddDto.setWarehouseId(stockReceiptModifyDto.getWarehouseId());
//                outInReceiptAddDto.setWarehouseAreaId(stockReceiptModifyDto.getAreaId());
//                outInReceiptAddDto.setWarehouseLocationId(stockReceiptModifyDto.getLocationId());
//                outInReceiptAddDto.setOutQuantity(stockReceiptModifyDto.getOutboundQuantity());
//                outInReceiptAddDto.setInputQuantity(BigDecimal.ZERO);
//                outInReceiptAddDto.setStockQuantity(BigDecimal.ZERO);
//                outInReceiptAddDto.setDyelot(stockReceiptModifyDto.getDeliveryDyelot());
//                outInReceiptAddDto.setArticleNo(stockReceiptModifyDto.getArticleNo());
//                outInReceiptAddDto.setColor(stockReceiptModifyDto.getColor());
//                outInReceiptAddDto.setWidth(stockReceiptModifyDto.getWidth());
//                outInReceiptAddDto.setGram(stockReceiptModifyDto.getGram());
//                outInReceiptAddDto.setUnit(stockReceiptModifyDto.getUnit());
//                outInReceiptAddDto.setModelCode(stockReceiptModifyDto.getModelCode());
//                outInReceiptAddDto.setStyleClassifyName(stockReceiptModifyDto.getStyleClassifyName());
//                addOutInReceiptAddDtos.add(outInReceiptAddDto);
//            }
//        }
//        OutReceipt outReceipt = OutReceiptMapper.INSTANCE.modifyDto2Entity(modifyDto);
//        biz.updateById(outReceipt);
//
//        if (CollUtil.isNotEmpty(outReceiptDetailUpdate)){
//            outReceiptDetailBiz.updateBatchById(outReceiptDetailUpdate);
//        }
//        if (CollUtil.isNotEmpty(outReceiptDetailAddDtos)) {
//            outReceiptDetailBiz.batchAdd(outReceiptDetailAddDtos);
//        }
//        if (CollUtil.isNotEmpty(updateOutInDetails)) {
//            outInDetailsBiz.updateBatchById(updateOutInDetails);
//        }
//        if (CollUtil.isNotEmpty(addDtoArrayList)) {
//            outInDetailsBiz.batchAdd(addDtoArrayList);
//        }
//
//        if (CollUtil.isNotEmpty(updateOutInReceipts)) {
//            outInReceiptBiz.updateBatchById(updateOutInReceipts);
//        }
//        if (CollUtil.isNotEmpty(addOutInReceiptAddDtos)) {
//            outInReceiptBiz.batchAdd(addOutInReceiptAddDtos);
//        }
//        return Boolean.TRUE;
//    }

    @Override
    public void export(OutReceiptQueryDto queryVo2Dto, HttpServletResponse response) {
        // 查询出库单信息
        PageInfo<OutReceiptViewDto> outReceiptViewDtoPageInfo = queryOutReceiptPage(queryVo2Dto);
        if (outReceiptViewDtoPageInfo == null) {
            throw new CheckedException("无数据导出");
        }
        // 获取出库类型键值对
        Map<String, String> receiptTypeMap = this.getReceiptTypeMap();
        Map<String, String> warehouseMap = warehouseBiz
                .queryList(new WarehouseQueryDto()).stream().collect(Collectors.toMap(Warehouse::getId, Warehouse::getWarehouseName));

        // 封装要导出的数据
        List<OutReceiptExportVo> list = new ArrayList<>();
        for (OutReceiptViewDto outReceipt : outReceiptViewDtoPageInfo.getList()) {
            OutReceiptExportVo outReceiptExportVo = new OutReceiptExportVo();
            BeanUtils.copyProperties(outReceipt,outReceiptExportVo);
            outReceiptExportVo.setOutReceiptType(receiptTypeMap.containsKey(outReceipt.getOutReceiptType()) ? receiptTypeMap.get(outReceipt.getOutReceiptType()) : "");
            outReceiptExportVo.setWarehouseName(warehouseMap.get(outReceipt.getWarehouseId()));
            outReceiptExportVo.setRelaxClothResultStatus(RelaxClothStatus.getNameByCode(outReceipt.getRelaxClothResultStatus()));
            outReceiptExportVo.setOutStatus(OutStatus.getNameByCode(outReceipt.getOutStatus()));
//
//            OutReceiptExportVo outReceiptExportVo = OutReceiptExportVo
//                    .builder()
//                    .outReceiptCode(outReceipt.getOutReceiptCode())
//                    .outReceiptType(receiptTypeMap.containsKey(outReceipt.getOutReceiptType()) ? receiptTypeMap.get(outReceipt.getOutReceiptType()) : "")
//                    .warehouseName(warehouseMap.get(outReceipt.getWarehouseId()))
//                    .relaxClothResultStatus(RelaxClothStatus.getNameByCode(outReceipt.getRelaxClothResultStatus()))
//                    .outStatus(OutStatus.getNameByCode(outReceipt.getOutStatus()))
//                    .stockQuantity(outReceipt.getStockQuantity())
//                    .spareQuantity(outReceipt.getSpareQuantity())
//                    .outQuantity(outReceipt.getOutQuantity())
//                    .materialName(outReceipt.getMaterialName())
//                    .materialCode(outReceipt.getMaterialCode())
//                    .modelCode(outReceipt.getModelCode())
//                    .articleNo(outReceipt.getArticleNo())
//                    .outUser(outReceipt.getOutUser())
//                    .outTime(outReceipt.getOutTime())
//                    .remarks(outReceipt.getRemarks())
//                    .cropTaskCode(outReceipt.getCropTaskCode())
//                    .isRelaxClothStatus(outReceipt.getIsRelaxClothStatus())
//                    .createName(outReceipt.getCreateName())
//                    .createTime(outReceipt.getCreateTime())
//                    .updateName(outReceipt.getUpdateName())
//                    .updateTime(outReceipt.getUpdateTime())
//                    .build();

            list.add(outReceiptExportVo);
        }
        //导出数据
        ExcelUtil.exportExcel(list, "出库单信息导出", OutReceiptExportVo.class, response);
    }

    /**
     * 查询出收据页面
     *
     * @param queryOutReceiptDto 查询出收据dto
     * @return {@link PageInfo }<{@link OutReceiptViewDto }>
     * @author lifuhao
     * @date 2024/06/18 19:36:24
     */
    @Override
    public PageInfo<OutReceiptViewDto> queryOutReceiptPage(OutReceiptQueryDto queryOutReceiptDto) {
        //查询初始化
        boolean queryInitFlag = queryOutReceiptInit(queryOutReceiptDto);
        if (queryInitFlag) {
            return null;
        };

        PageInfo<OutReceiptViewDto> outReceiptViewDtoPageInfo = biz.queryOutReceiptPage(queryOutReceiptDto);
        if (outReceiptViewDtoPageInfo == null) {
            return null;
        }

        ParamMap result = getParamMap(outReceiptViewDtoPageInfo);


        List<OutReceiptViewDto> outReceiptViewDtos = getOutReceiptViewDtos(outReceiptViewDtoPageInfo, result);


        outReceiptViewDtoPageInfo.setList(outReceiptViewDtos);
        return outReceiptViewDtoPageInfo;
    }

    /**
     * 查询初始化
     * @param queryOutReceiptDto
     * @return
     */
    private boolean queryOutReceiptInit(OutReceiptQueryDto queryOutReceiptDto) {
        // 出库时间列表转换
        if (CollUtil.isNotEmpty(queryOutReceiptDto.getOutTimeList())) {
            List<String> dayDates = queryOutReceiptDto.getOutTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0)).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1)).atStartOfDay();
            queryOutReceiptDto.setStartOutTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryOutReceiptDto.setEndOutTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }

        if (StrUtil.isNotBlank(queryOutReceiptDto.getCropTaskCode())) {
            List<CropInstructFormViewDto> cropInstructFormViewDtos = cropInstructFormClient.queryList(CropInstructFormQueryDto.builder().cropTaskCode(queryOutReceiptDto.getCropTaskCode()).build());
            if (CollUtil.isNotEmpty(cropInstructFormViewDtos)) {
                List<String> instructFormIds = cropInstructFormViewDtos.stream().map(CropInstructFormViewDto::getId).toList();
                if (CollUtil.isNotEmpty(instructFormIds)) {
                    queryOutReceiptDto.setInstructFormIdList(instructFormIds);
                }
            } else {
                return true;
            }
        }
        return false;
    }

    /**
     * 获取数据字典数据
     *
     * @return {@link Map }<{@link String }, {@link String }>
     * @author lifuhao
     * @date 2024/06/28 11:23:21
     */
    private Map<String, String> getReceiptTypeMap() {
        Map<String, String> outReceiptTypeMap = dataDictionaryDetailClient
                .queryList(DataDictionaryDetailQueryDto
                        .builder()
                        .dictionaryCode(SelectDataSource.WMS_OUT_WAREHOUSE_TYPE.getCode())
                        .build())
                .stream()
                .collect(Collectors.toMap(dataDictionaryDetailViewDto -> dataDictionaryDetailViewDto.getDictCode(), dataDictionaryDetailViewDto -> dataDictionaryDetailViewDto.getDictName(), (e1, e2) -> e1));
        return outReceiptTypeMap;
    }

    /**
     * 查询库存页面
     *
     * @param queryOutReceiptDto 查询出收据dto
     * @return {@link PageInfo }<{@link OutReceiptViewDto }>
     * @author lifuhao
     * @date 2024/06/18 20:08:01
     */
    @Override
    public PageInfo<StockDetailsReceiptViewDto> queryStockPage(OutReceiptQueryDto queryOutReceiptDto) {

        OutReceipt outReceipt = biz.queryById(queryOutReceiptDto.getId());
        if (outReceipt == null) {
            throw new CheckedException("出库单不存在");
        }

        // 获取物料信息
        List<DataMaterialViewDto> dataMaterialViewDtos = dataMaterialClient.queryList(DataMaterialQueryDto.builder().code(outReceipt.getMaterialCode()).build());
        String escmCode;
        if (CollUtil.isNotEmpty(dataMaterialViewDtos)){
            escmCode = dataMaterialViewDtos.get(0).getEscmCode();
        } else {
            escmCode = "";
        }


        PageInfo<StockDetailsReceiptViewDto> stockDetailsReceiptViewDtoPageInfo = null;
        Map<String, StockReceipt> stockReceiptMap = new HashMap<>();
        StockReceiptQueryDto stockReceiptQueryDto = new StockReceiptQueryDto();
        StockDetailsReceiptQueryDto stockDetailsReceiptQueryDto = new StockDetailsReceiptQueryDto();

        List<RelaxCloth> relaxCloths = relaxClothBiz.queryList(RelaxClothQueryDto.builder().outReceiptId(queryOutReceiptDto.getId()).build());
        if (CollUtil.isNotEmpty(relaxCloths)) {
            RelaxCloth relaxCloth = relaxCloths.get(0);
            List<RelaxClothDetail> relaxClothDetails = relaxClothDetailBiz.queryList(RelaxClothDetailQueryDto.builder()
                    .relaxClothId(relaxCloth.getId()).ltRelaxClothQuietTime(LocalDateTime.now()).build());
            if (CollUtil.isEmpty(relaxClothDetails)) {
                return null;
            }
            List<String> shippingOrderDetailsIdList = relaxClothDetails.stream().map(RelaxClothDetail::getShippingOrderDetailsId).distinct().collect(Collectors.toList());

            List<StockDetailsReceiptViewDto> stockDetailsReceiptViewDtos = stockDetailsReceiptService.queryList(stockDetailsReceiptQueryDto.builder()
                    .volumeNumber(queryOutReceiptDto.getVolumeNumber()).shippingOrderDetailsIdList(shippingOrderDetailsIdList).returnStatus(0).build());
            if (CollUtil.isNotEmpty(stockDetailsReceiptViewDtos)) {
                List<StockDetailsReceiptViewDto> detailsReceiptViewDtos = stockDetailsReceiptViewDtos.stream()
                        .filter(s -> s.getModelCode().equals(outReceipt.getModelCode()) && s.getMaterialCode().equals(escmCode))
                        .collect(Collectors.toList());
                stockDetailsReceiptViewDtoPageInfo = new PageInfo<>(detailsReceiptViewDtos);
                List<String> stockReceiptIdList = detailsReceiptViewDtos.stream().map(StockDetailsReceiptViewDto::getStockReceiptId).distinct().collect(Collectors.toList());
                List<StockReceipt> stockReceiptList = stockReceiptBiz.queryList(StockReceiptQueryDto.builder().idList(stockReceiptIdList).build());
                if (CollUtil.isNotEmpty(stockReceiptList)){
                    stockReceiptMap = stockReceiptList.stream().collect(Collectors.toMap(StockReceipt::getId, Function.identity(), (k1, k2) -> k1));
                }
            }
        }else {
            // 说明当前款物料没有松布时长，不需要松布 则查询所有库存  款+面料名称
            stockReceiptQueryDto.setWarehouseId(queryOutReceiptDto.getWarehouseId());
            stockReceiptQueryDto.setAreaId(queryOutReceiptDto.getAreaId());
            stockReceiptQueryDto.setLocationId(queryOutReceiptDto.getLocationId());
            stockReceiptQueryDto.setDeliveryDyelot(queryOutReceiptDto.getDeliveryDyelot());
            stockReceiptQueryDto.setStyleClassifyName(queryOutReceiptDto.getStyleClassifyName());
            stockReceiptQueryDto.setMaterialCode(escmCode);
            stockReceiptQueryDto.setModelCode(StrUtil.isBlank(queryOutReceiptDto.getModelCode()) ? outReceipt.getModelCode() : queryOutReceiptDto.getModelCode());


            List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(stockReceiptQueryDto);
            if (CollUtil.isEmpty(stockReceipts)) {
                return null;
            }
            stockReceiptMap = stockReceipts.stream().collect(Collectors.toMap(StockReceipt::getId, Function.identity(), (k1, k2) -> k1));
            List<String> stockReceiptIdList = stockReceipts.stream().map(StockReceipt::getId).distinct().collect(Collectors.toList());
            stockDetailsReceiptViewDtoPageInfo = stockDetailsReceiptBiz
                    .queryStockDetailsReceiptPage(stockDetailsReceiptQueryDto.builder().volumeNumber(queryOutReceiptDto.getVolumeNumber()).returnStatus(0).stockReceiptIdList(stockReceiptIdList).build());
        }

        Map<String, String> warehouseMap = warehouseBiz
                .queryList(new WarehouseQueryDto()).stream().collect(Collectors.toMap(Warehouse::getId, Warehouse::getWarehouseName));
        Map<String, String> warehouseAreaMap = warehouseAreaBiz
                .queryList(new WarehouseAreaQueryDto()).stream().collect(Collectors.toMap(WarehouseArea::getId, WarehouseArea::getAreaName));
        Map<String, String> warehouseLocationMap = warehouseLocationBiz
                .queryList(new WarehouseLocationQueryDto()).stream().collect(Collectors.toMap(WarehouseLocation::getId, WarehouseLocation::getLocationName));
        if (stockDetailsReceiptViewDtoPageInfo == null) {
            return null;
        }
        for (StockDetailsReceiptViewDto stockDetailsReceiptViewDto : stockDetailsReceiptViewDtoPageInfo.getList()) {
            handle(stockDetailsReceiptViewDto, stockReceiptMap, warehouseAreaMap, warehouseLocationMap, warehouseMap);
        }
        return stockDetailsReceiptViewDtoPageInfo;
    }

    private static void handle(StockDetailsReceiptViewDto stockDetailsReceiptViewDto, Map<String, StockReceipt> stockReceiptMap, Map<String, String> warehouseAreaMap, Map<String, String> warehouseLocationMap, Map<String, String> warehouseMap) {
        if (stockReceiptMap.containsKey(stockDetailsReceiptViewDto.getStockReceiptId())) {
            StockReceipt stockReceipt = stockReceiptMap.get(stockDetailsReceiptViewDto.getStockReceiptId());
            stockDetailsReceiptViewDto.setMaterialCode(stockReceipt.getMaterialCode());
            stockDetailsReceiptViewDto.setMaterialName(stockReceipt.getMaterialName());
            stockDetailsReceiptViewDto.setModelCode(stockReceipt.getModelCode());
            stockDetailsReceiptViewDto.setArticleNo(stockReceipt.getArticleNo());
            stockDetailsReceiptViewDto.setStyleClassifyName(stockReceipt.getStyleClassifyName());
            stockDetailsReceiptViewDto.setAreaId(stockReceipt.getAreaId());
            stockDetailsReceiptViewDto.setLocationId(stockReceipt.getLocationId());
            stockDetailsReceiptViewDto.setWarehouseId(stockReceipt.getWarehouseId());
            stockDetailsReceiptViewDto.setOutboundQuantity(stockDetailsReceiptViewDto.getStockQuantity());
            if(warehouseAreaMap.containsKey(stockReceipt.getAreaId())){
                stockDetailsReceiptViewDto.setAreaName(warehouseAreaMap.get(stockReceipt.getAreaId()));
            }
            if (warehouseLocationMap.containsKey(stockReceipt.getLocationId())){
                stockDetailsReceiptViewDto.setLocationName(warehouseLocationMap.get(stockReceipt.getLocationId()));
            }
            if (warehouseMap.containsKey(stockReceipt.getWarehouseId())){
                stockDetailsReceiptViewDto.setWarehouseName(warehouseMap.get(stockReceipt.getWarehouseId()));
            }
        }
    }

    /**
     * 修改
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/06/18 20:59:09
     */
    @Override
    public Boolean update(OutReceiptModifyDto modifyDto) {
        return biz.update(modifyDto);
    }

    /**
     * 取消出库
     *
     * @param id 身份证件
     * @return boolean
     * @author lifuhao
     * @date 2024/06/19 15:52:38
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean cancelOutBound(String id) {
        OutReceipt outReceipt = biz.queryById(id);

        if (outReceipt == null) {
            throw new CheckedException("出库单不存在");
        }

        if (outReceipt.getOutStatus().equals(OutStatus.NOT_OUTBOUND_STATUS.getCode())) {
            throw new CheckedException("出库单未出库，无法取消");
        }
        //删除发货明细信息
        UpdateWrapper<OutReceiptDetail> outReceiptDetailUpdateWrapper = new UpdateWrapper<>();
        outReceiptDetailUpdateWrapper.eq("out_receipt_id", id);
        outReceiptDetailUpdateWrapper.set("del_flag", 1);
        outReceiptDetailBiz.update(outReceiptDetailUpdateWrapper);

        List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto
                .builder()
                .areaId(outReceipt.getAreaId())
                .locationId(outReceipt.getLocationId())
                .warehouseId(outReceipt.getWarehouseId())
                .materialCode(outReceipt.getMaterialCode())
                .materialName(outReceipt.getMaterialName())
                .modelCode(outReceipt.getModelCode())
                .articleNo(outReceipt.getArticleNo())
                .build());

        if (CollUtil.isNotEmpty(stockReceipts)) {
            StockReceipt stockReceipt = stockReceipts.get(0);
            BigDecimal multiply = stockReceipt.getStockQuantity().add(outReceipt.getOutQuantity());
            stockReceipt.setStockQuantity(multiply);
            stockReceiptBiz.updateById(stockReceipt);
        }

        List<OutInDetails> outInDetails = outInDetailsBiz.queryList(OutInDetailsQueryDto.builder()
                .warehouseLocationId(outReceipt.getLocationId())
                .inoutStatus(InOutStatus.OUT_STATUS.getCode())
                .inoutReceiptType(outReceipt.getOutReceiptType())
                .articleNo(outReceipt.getArticleNo())
                .modelCode(outReceipt.getModelCode())
                .materialCode(outReceipt.getMaterialCode())
                .materialName(outReceipt.getMaterialName()).build());

        if (CollUtil.isNotEmpty(outInDetails)) {
            OutInDetails outInDetail = outInDetails.get(0);
            outInDetail.setOperationsQuantity(outInDetail.getOperationsQuantity().subtract(outReceipt.getOutQuantity()));
            outInDetailsBiz.updateById(outInDetail);
        }

        List<OutInReceipt> outInReceipts = outInReceiptBiz.queryList(OutInReceiptQueryDto.builder()
                .warehouseLocationId(outReceipt.getLocationId())
                .articleNo(outReceipt.getArticleNo())
                .modelCode(outReceipt.getModelCode())
                .build());

        if (CollUtil.isNotEmpty(outInReceipts)) {
            // 存在相同库位相同款的出入库单，更新出入库汇总的入库数量
            OutInReceipt outInReceipt = outInReceipts.get(0);
            outInReceipt.setStockQuantity(outInReceipt.getStockQuantity().add(outReceipt.getOutQuantity()));
            outInReceipt.setOutQuantity(outInReceipt.getOutQuantity().subtract(outReceipt.getOutQuantity()));
            outInReceiptBiz.updateById(outInReceipt);
        }


        UpdateWrapper<OutReceipt> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id", id);
        updateWrapper.set("out_status", OutStatus.NOT_OUTBOUND_STATUS.getCode());
        updateWrapper.set("spare_quantity", outReceipt.getStockQuantity());
        updateWrapper.set("out_quantity", BigDecimal.ZERO);
        updateWrapper.set("out_user", null);
        updateWrapper.set("out_time", null);
        biz.update(updateWrapper);

        return Boolean.TRUE;
    }

    /**
     * 按id查询
     *
     * @param id 身份证件
     * @return {@link OutReceipt }
     * @author lifuhao
     * @date 2024/06/28 11:24:16
     */
    @Override
    public OutReceiptViewDto queryById(String id) {
        Map<String, String> warehouseMap = warehouseBiz
                .queryList(new WarehouseQueryDto()).stream().collect(Collectors.toMap(Warehouse::getId, Warehouse::getWarehouseName));
        Map<String, String> warehouseAreaMap = warehouseAreaBiz
                .queryList(new WarehouseAreaQueryDto()).stream().collect(Collectors.toMap(WarehouseArea::getId, WarehouseArea::getAreaName));
        Map<String, String> warehouseLocationMap = warehouseLocationBiz
                .queryList(new WarehouseLocationQueryDto()).stream().collect(Collectors.toMap(WarehouseLocation::getId, WarehouseLocation::getLocationName));
        OutReceipt outReceipt = biz.queryById(id);
        OutReceiptViewDto outReceiptViewDto = OutReceiptMapper.INSTANCE.entity2ViewDto(outReceipt);

        Map<String, String> outReceiptTypeMap = getReceiptTypeMap();

        outReceiptViewDto.setWarehouseIdName(warehouseMap.get(outReceiptViewDto.getWarehouseId()));
        outReceiptViewDto.setAreaIdName(warehouseAreaMap.get(outReceiptViewDto.getAreaId()));
        outReceiptViewDto.setLocationIdName(warehouseLocationMap.get(outReceiptViewDto.getLocationId()));
        if (StrUtil.isNotBlank(outReceiptViewDto.getOutReceiptType())) {
            if (outReceiptTypeMap.containsKey(outReceiptViewDto.getOutReceiptType())) {
                outReceiptViewDto.setOutReceiptTypeName(outReceiptTypeMap.get(outReceiptViewDto.getOutReceiptType()));
            }
        }
        if (outReceiptViewDto.getRelaxClothResultStatus() != null) {
            outReceiptViewDto.setRelaxClothResultStatusName(RelaxClothStatus.getNameByCode(outReceiptViewDto.getRelaxClothResultStatus()));
        }
        if (outReceiptViewDto.getOutStatus() != null) {
            outReceiptViewDto.setOutStatusName(outReceiptViewDto.getOutStatus() ? "已出库" : "未出库");
            outReceiptViewDto.setBtnsStatus(outReceiptViewDto.getOutStatus() ? 1 : 0);
        }

        return outReceiptViewDto;
    }

    /**
     * 扫描查询库存
     *
     * @param queryOutReceiptDto 查询出收据数据
     * @return {@link List }<{@link OutReceipt }>
     * @author lifuhao
     * @date 2024/07/25 16:06:35
     */
    @Override
    public List<StockDetailsReceiptViewDto> scanQueryStock(OutReceiptQueryDto queryOutReceiptDto) {
        if (queryOutReceiptDto.getId() == null || queryOutReceiptDto.getShippingOrderDetailsId() == null) {
            throw new ServiceException("参数错误");
        }
        OutReceipt outReceipt = biz.queryById(queryOutReceiptDto.getId());
        if (outReceipt == null) {
            throw new ServiceException("出库单不存在");
        }
        List<DeliveryReceipt> deliveryReceipts = deliveryReceiptBiz.queryList(DeliveryReceiptQueryDto.builder()
                .shippingOrderDetailsId(queryOutReceiptDto.getShippingOrderDetailsId()).build());
        if (CollUtil.isEmpty(deliveryReceipts)) {
            throw new ServiceException("未查询到发货单信息");
        }
        DeliveryReceipt deliveryReceipt = deliveryReceipts.get(0);
        List<InReceipt> inReceipts = inReceiptBiz.queryList(InReceiptQueryDto.builder().eqDeliveryId(deliveryReceipt.getId()).build());
        if (CollUtil.isEmpty(inReceipts)) {
            throw new ServiceException("未查到入库信息");
        }
        List<StockDetailsReceipt> stockDetailsReceipts = stockDetailsReceiptBiz.queryList(StockDetailsReceiptQueryDto.builder().inReceiptId(inReceipts.get(0).getId()).build());
        if (CollUtil.isEmpty(stockDetailsReceipts)) {
            throw new ServiceException("未查到库存信息");
        }
        List<String> stockReceiptIds = stockDetailsReceipts.stream().map(StockDetailsReceipt::getStockReceiptId).distinct().collect(Collectors.toList());
        List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto.builder()
                .modelCode(deliveryReceipt.getModelCode())
                .articleNo(deliveryReceipt.getArticleNo())
                .idList(stockReceiptIds).build());
        StockReceipt stockReceipt = stockReceipts.get(0);
        List<StockDetailsReceipt> stockDetailsReceiptList =
                stockDetailsReceipts.stream().filter(s -> s.getStockReceiptId().equals(stockReceipt.getId())).collect(Collectors.toList());

        if (!deliveryReceipt.getModelCode().equals(outReceipt.getModelCode())) {
            throw new ServiceException("出库单与发货单款式不一致");
            //调拨
        }
        List<StockDetailsReceiptViewDto> stockDetailsReceiptViewDtos = new ArrayList<>();
        StockDetailsReceiptViewDto stockDetailsReceiptViewDto = new StockDetailsReceiptViewDto();
        BeanUtils.copyProperties(stockDetailsReceiptList.get(0), stockDetailsReceiptViewDto);
        stockDetailsReceiptViewDto.setProcureBatchCode(deliveryReceipt.getProcureBatchCode());
        stockDetailsReceiptViewDto.setMaterialCode(stockReceipt.getMaterialCode());
        stockDetailsReceiptViewDto.setMaterialName(stockReceipt.getMaterialName());
        stockDetailsReceiptViewDto.setModelCode(stockReceipt.getModelCode());
        stockDetailsReceiptViewDto.setArticleNo(stockReceipt.getArticleNo());
        stockDetailsReceiptViewDtos.add(stockDetailsReceiptViewDto);
        return stockDetailsReceiptViewDtos;
    }

    /**
     * 手持确认出库
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/07/26 13:50:31
     */
    @Override
    public Boolean handConfirmOutBound(OutReceiptModifyDto modifyDto) {
        if (StrUtil.isBlank(modifyDto.getId())|| CollUtil.isEmpty(modifyDto.getStockDetailsReceiptPutVos())){
            throw new ServiceException("参数错误");
        }
        OutReceipt outReceipt = biz.queryById(modifyDto.getId());
        BeanUtils.copyProperties(outReceipt,modifyDto);

        List<StockDetailsReceiptModifyDto> stockDetailsReceiptPutVos = modifyDto.getStockDetailsReceiptPutVos();
        List<String> shippingOrderDetailsIds = stockDetailsReceiptPutVos.stream().map(StockDetailsReceiptModifyDto::getShippingOrderDetailsId).distinct().collect(Collectors.toList());

        List<StockDetailsReceiptViewDto> stockDetailsReceiptViewDtos = stockDetailsReceiptService.queryList(StockDetailsReceiptQueryDto.builder().shippingOrderDetailsIdList(shippingOrderDetailsIds).build());
        if (CollUtil.isEmpty(stockDetailsReceiptViewDtos)) {
            throw new ServiceException("未查到库存信息");
        }
        List<StockDetailsReceiptViewDto> detailsReceiptViewDtos = stockDetailsReceiptViewDtos.stream()
                .filter(s -> s.getModelCode().equals(outReceipt.getModelCode()) && s.getMaterialCode().equals(outReceipt.getMaterialCode()))
                .collect(Collectors.toList());
        if (CollUtil.isEmpty(detailsReceiptViewDtos)) {
            throw new ServiceException("出库单的款和库存信息不一致");
        }
        Map<String, List<StockDetailsReceiptViewDto>> stockDetailsReceiptMap = detailsReceiptViewDtos.stream().collect(Collectors.groupingBy(StockDetailsReceiptViewDto::getShippingOrderDetailsId));
        for (StockDetailsReceiptModifyDto s : stockDetailsReceiptPutVos) {
            if (stockDetailsReceiptMap.containsKey(s.getShippingOrderDetailsId())){
                List<StockDetailsReceiptViewDto> stockDetailsReceipt = stockDetailsReceiptMap.get(s.getShippingOrderDetailsId());
                StockDetailsReceiptViewDto stockDetailsReceiptViewDto = stockDetailsReceipt.get(0);
//                BeanUtils.copyProperties(stockDetailsReceipt.get(0),stockDetailsReceiptPutVo);
                s.setId(stockDetailsReceiptViewDto.getId());
                s.setStockQuantity(stockDetailsReceiptViewDto.getStockQuantity());
                s.setStockReceiptId(stockDetailsReceiptViewDto.getStockReceiptId());
                s.setMaterialType(stockDetailsReceiptViewDto.getMaterialType());
                s.setColor(stockDetailsReceiptViewDto.getColor());
                s.setUnit(stockDetailsReceiptViewDto.getUnit());
                s.setInReceiptId(stockDetailsReceiptViewDto.getInReceiptId());
                s.setTenantId(stockDetailsReceiptViewDto.getTenantId());
                s.setDeliveryDyelot(stockDetailsReceiptViewDto.getDeliveryDyelot());
                s.setWidth(stockDetailsReceiptViewDto.getWidth());
                s.setGram(stockDetailsReceiptViewDto.getGram());
                s.setVolumeNumber(stockDetailsReceiptViewDto.getVolumeNumber());

            }
        }

        this.outBound(modifyDto);
        return Boolean.TRUE;
    }

    /**
     * 松布完成 自动出库
     * 场景：定时判断开始松布日期加上静置日期 如果等于当前日期 则查看裁剪是否有领用出库单，如果有则出库 无则不出库
     * @author lifuhao
     * @date 2024/07/29 21:51:21
     */
    @Override
    public void outReceiptScheduledTasks() {

        log.info("自动出库开始....操作时间{}",LocalDateTime.now());

        // 获取松布完成时间等于当天的
        List<RelaxClothDetail> relaxClothDetails = relaxClothDetailBiz.queryList(RelaxClothDetailQueryDto.builder().ltRelaxClothQuietTime(LocalDateTimeUtil.getDayStart(LocalDateTime.now())).build());

        List<String> relaxClothIds = relaxClothDetails.stream().map(RelaxClothDetail::getRelaxClothId).distinct().collect(Collectors.toList());
        List<String> shippingOrderDetailsIds = relaxClothDetails.stream().map(RelaxClothDetail::getShippingOrderDetailsId).distinct().collect(Collectors.toList());

        // 找到对应的发货单明细id 查出来对应的库存信息 并组装键值对
        Map<String, List<StockDetailsReceiptViewDto>> stockDetailsReceiptViewDtoMap= new HashMap<>();
        List<StockDetailsReceiptViewDto> stockDetailsReceiptViewDtos = stockDetailsReceiptService.queryList(StockDetailsReceiptQueryDto.builder().shippingOrderDetailsIdList(shippingOrderDetailsIds).build());
        if (CollUtil.isNotEmpty(stockDetailsReceiptViewDtos)){
            stockDetailsReceiptViewDtoMap = stockDetailsReceiptViewDtos.stream().filter(s -> s.getStockQuantity().compareTo(BigDecimal.ZERO) > 0).collect(Collectors.groupingBy(StockDetailsReceiptViewDto::getShippingOrderDetailsId));
        }

        // 松布明细键值对
        Map<String, List<RelaxClothDetail>> relaxClothDetailMap = relaxClothDetails.stream().collect(Collectors.groupingBy(RelaxClothDetail::getRelaxClothId));

        // 查到对应的松布任务，松布任务能找到对应的出库单
        List<RelaxCloth> relaxCloths = relaxClothBiz.queryList(RelaxClothQueryDto.builder().idList(relaxClothIds).relaxClothResultStatus(RelaxClothStatus.YES_PACK_CLOTH_STATUS.getCode()).build());
        List<OutReceipt> outReceipts = new ArrayList<>();
        Map<String, RelaxCloth> relaxClothMap = new HashMap<>();
        if (CollUtil.isNotEmpty(relaxCloths)) {
            relaxClothMap = relaxCloths.stream().collect(Collectors.toMap(RelaxCloth::getOutReceiptId, Function.identity(), (k1, k2) -> k1));
            List<String> outReceiptIds = relaxCloths.stream().map(RelaxCloth::getOutReceiptId).distinct().collect(Collectors.toList());
            outReceipts = biz.queryList(OutReceiptQueryDto.builder().idList(outReceiptIds).build());
        }

        if (CollUtil.isEmpty(outReceipts)){
            log.info("未查到符合自动出库的出库单,结束自动出库");
        }


        // 找到出库单之后 循环
        for (OutReceipt outReceipt : outReceipts) {
            if (relaxClothMap.containsKey(outReceipt.getId())){
                RelaxCloth relaxCloth = relaxClothMap.get(outReceipt.getId());
                if (relaxClothDetailMap.containsKey(relaxCloth.getId())){
                    List<RelaxClothDetail> relaxClothDetailList = relaxClothDetailMap.get(relaxCloth.getId());
                    for (RelaxClothDetail relaxClothDetail : relaxClothDetailList) {

                        if (stockDetailsReceiptViewDtoMap.containsKey(relaxClothDetail.getShippingOrderDetailsId())){
                            List<StockDetailsReceiptViewDto> stockDetailsReceiptViewDtoList = stockDetailsReceiptViewDtoMap.get(relaxClothDetail.getShippingOrderDetailsId());

                            // 过滤出 库存信息 与 出库单的款式 一致的  因为调拨会导致库存明细有相同发货单明细id 但是款式不一致的情况
                            List<StockDetailsReceiptViewDto> detailsReceiptViewDtos = stockDetailsReceiptViewDtoList.stream()
                                    .filter(s -> s.getMaterialCode().equals(outReceipt.getMaterialCode()) && s.getModelCode().equals(outReceipt.getModelCode()))
                                    .collect(Collectors.toList());
                            if (CollUtil.isNotEmpty(detailsReceiptViewDtos)){
                                List<StockDetailsReceiptModifyDto> stockDetailsReceiptModifyDtos = StockDetailsReceiptMapper.INSTANCE.putVoList2DtoList(detailsReceiptViewDtos);
                                for (StockDetailsReceiptModifyDto stockDetailsReceiptModifyDto : stockDetailsReceiptModifyDtos) {
                                    stockDetailsReceiptModifyDto.setOutboundQuantity(stockDetailsReceiptModifyDto.getStockQuantity());
                                }
                                BigDecimal stockQuantityList = stockDetailsReceiptModifyDtos.stream().filter(s -> s.getStockQuantity() != null).map(StockDetailsReceiptModifyDto::getStockQuantity).reduce(BigDecimal.ZERO, BigDecimal::add);

                                OutReceiptModifyDto modifyDto = new OutReceiptModifyDto();
                                BeanUtils.copyProperties(outReceipt,modifyDto);

                                // 大于当前出库单的剩余数量 则不做出库 现在没有 “超出 ”的逻辑
                                if (modifyDto.getSpareQuantity().compareTo(stockQuantityList) >=0){
                                    modifyDto.setStockDetailsReceiptPutVos(stockDetailsReceiptModifyDtos);
                                    try {
                                        log.info("开始执行出库逻辑，筛选出能出库的单据数据为{}",modifyDto);
                                        outBound(modifyDto);
                                    }catch (Exception e){
                                        log.error("出库失败",e);
                                    }

                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /**
     * 二次校验
     *
     * @param modifyDto 修改数据
     * @return {@link RestResult }<{@link ? }>
     * @author lifuhao
     * @date 2024/08/30 17:39:02
     */
    @Override
    public String secondaryOutBound(OutReceiptModifyDto modifyDto) {
        BigDecimal outQuantity = modifyDto.getStockDetailsReceiptPutVos()
                .stream().map(StockDetailsReceiptModifyDto::getOutboundQuantity).reduce(BigDecimal.ZERO, BigDecimal::add);
        return "当前出库数量："+outQuantity+"，当前未出库数量剩余:"+modifyDto.getSpareQuantity();
    }


    /**
     * 后置数据处理
     * @param outReceiptViewDtoPageInfo
     * @param result
     * @return
     */
    private static List<OutReceiptViewDto> getOutReceiptViewDtos(PageInfo<OutReceiptViewDto> outReceiptViewDtoPageInfo, ParamMap result) {
        // 封装数据
        for (OutReceiptViewDto outReceiptViewDto : outReceiptViewDtoPageInfo.getList()) {

            // 封装现有库存数据
            if (result.dataMaterialViewDtoMap().containsKey(outReceiptViewDto.getMaterialCode())){
                DataMaterialViewDto dataMaterialViewDto = result.dataMaterialViewDtoMap().get(outReceiptViewDto.getMaterialCode()).get(0);
                String key = outReceiptViewDto.getModelCode()+"-"+dataMaterialViewDto.getEscmCode();
                if (result.stockReceiptMap().containsKey(key)){
                    List<StockReceipt> stockReceiptList = result.stockReceiptMap().get(key);
                    BigDecimal stockQuantity = stockReceiptList.stream().filter(s -> s.getStockQuantity() != null)
                            .map(StockReceipt::getStockQuantity).reduce(BigDecimal.ZERO, BigDecimal::add);
                    outReceiptViewDto.setStockQuantity(stockQuantity);
                }
            }

            if (result.relaxClothMap().containsKey(outReceiptViewDto.getId())) {
                outReceiptViewDto.setIsRelaxClothStatus("是");
            } else {
                outReceiptViewDto.setIsRelaxClothStatus("否");
            }
            outReceiptViewDto.setWarehouseIdName(result.warehouseMap().get(outReceiptViewDto.getWarehouseId()));
            outReceiptViewDto.setAreaIdName(result.warehouseAreaMap().get(outReceiptViewDto.getAreaId()));
            outReceiptViewDto.setLocationIdName(result.warehouseLocationMap().get(outReceiptViewDto.getLocationId()));
            if (StrUtil.isNotBlank(outReceiptViewDto.getOutReceiptType())) {
                if (result.outReceiptTypeMap().containsKey(outReceiptViewDto.getOutReceiptType())) {
                    outReceiptViewDto.setOutReceiptTypeName(result.outReceiptTypeMap().get(outReceiptViewDto.getOutReceiptType()));
                }
            }
            if (outReceiptViewDto.getRelaxClothResultStatus() != null) {
                outReceiptViewDto.setRelaxClothResultStatusName(RelaxClothStatus.getNameByCode(outReceiptViewDto.getRelaxClothResultStatus()));
            }
            if (outReceiptViewDto.getOutStatus() != null) {
                outReceiptViewDto.setOutStatusName(outReceiptViewDto.getOutStatus() ? "已出库" : "未出库");
                outReceiptViewDto.setBtnsStatus(outReceiptViewDto.getOutStatus() ? 1 : 0);
            }
            if (result.cropInstructFormViewDtoMap().containsKey(outReceiptViewDto.getInstructFormId())) {
                outReceiptViewDto.setCropTaskCode(result.cropInstructFormViewDtoMap().get(outReceiptViewDto.getInstructFormId()).getCropCode());
            }
//            outReceiptViewDto.setMaterialCode();
        }
        List<OutReceiptViewDto> outReceiptViewDtos = outReceiptViewDtoPageInfo.getList().stream().filter(s -> s.getIsRelaxClothStatus().equals("否")).collect(Collectors.toList());
        return outReceiptViewDtos;
    }


    /**
     * 前置数据处理
     * @param outReceiptViewDtoPageInfo
     * @return
     */
    private ParamMap getParamMap(PageInfo<OutReceiptViewDto> outReceiptViewDtoPageInfo) {
        // 获取款号集合
        List<String> modelCodeList = outReceiptViewDtoPageInfo.getList().stream().map(OutReceiptViewDto::getModelCode).distinct().collect(Collectors.toList());
        List<String> materialCodeList = outReceiptViewDtoPageInfo.getList().stream().map(OutReceiptViewDto::getMaterialCode).distinct().collect(Collectors.toList());

        //入库的物料编号是ESCM的编号，而出库用到则是MES的编号 需要转化下
        List<String> escmCodeList = new ArrayList<>();
        Map<String, List<DataMaterialViewDto>> dataMaterialViewDtoMap = new HashMap<>();
        List<DataMaterialViewDto> dataMaterialViewDtos = dataMaterialClient.queryList(DataMaterialQueryDto.builder().codeList(materialCodeList).build());
        if (CollUtil.isNotEmpty(dataMaterialViewDtos)){
            dataMaterialViewDtoMap = dataMaterialViewDtos.stream().collect(Collectors.groupingBy(DataMaterialViewDto::getCode, Collectors.toList()));
            escmCodeList = dataMaterialViewDtos.stream().map(DataMaterialViewDto::getEscmCode).distinct().toList();
        }

        // 获取库存键值对
        Map<String, List<StockReceipt>> stockReceiptMap = new HashMap<>();
        List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto.builder().modelCodeList(modelCodeList).materialCodeList(escmCodeList).build());
        if (CollUtil.isNotEmpty(stockReceipts)){
            stockReceiptMap = stockReceipts.stream().collect(Collectors.groupingBy(s -> s.getModelCode() +"-"+ s.getMaterialCode(), Collectors.toList()));
        }

        // 获取裁剪任务单键值对
        Map<String, CropInstructFormViewDto> cropInstructFormViewDtoMap = new HashMap<>();
        List<String> instructFormIdList = outReceiptViewDtoPageInfo.getList().stream().map(OutReceiptViewDto::getInstructFormId).distinct().collect(Collectors.toList());
        if (CollUtil.isNotEmpty(instructFormIdList)) {
            List<CropInstructFormViewDto> cropInstructFormViewDtos = cropInstructFormClient.queryList(CropInstructFormQueryDto.builder().idList(instructFormIdList).build());
            if (CollUtil.isNotEmpty(cropInstructFormViewDtos)) {
                cropInstructFormViewDtoMap = cropInstructFormViewDtos.stream().collect(Collectors.toMap(CropInstructFormViewDto::getId, Function.identity(), (k1, k2) -> k1));
            }
        }

        // 获取松布任务单键值对
        Map<String, List<RelaxCloth>> relaxClothMap = new HashMap<>();
        List<String> idList = outReceiptViewDtoPageInfo.getList().stream().map(OutReceiptViewDto::getId).collect(Collectors.toList());
        List<RelaxCloth> relaxCloths = relaxClothBiz.queryList(RelaxClothQueryDto.builder().outReceiptIdList(idList).build());
        if (CollUtil.isNotEmpty(relaxCloths)) {
            relaxClothMap = relaxCloths.stream().collect(Collectors.groupingBy(RelaxCloth::getOutReceiptId));
        }

        // 获取仓库键值对
        Map<String, String> warehouseMap = warehouseBiz
                .queryList(new WarehouseQueryDto()).stream().collect(Collectors.toMap(Warehouse::getId, Warehouse::getWarehouseName));
        Map<String, String> warehouseAreaMap = warehouseAreaBiz
                .queryList(new WarehouseAreaQueryDto()).stream().collect(Collectors.toMap(WarehouseArea::getId, WarehouseArea::getAreaName));
        Map<String, String> warehouseLocationMap = warehouseLocationBiz
                .queryList(new WarehouseLocationQueryDto()).stream().collect(Collectors.toMap(WarehouseLocation::getId, WarehouseLocation::getLocationName));

        //WMS出库类型 键值对
        Map<String, String> outReceiptTypeMap = getReceiptTypeMap();
        ParamMap result = new ParamMap(dataMaterialViewDtoMap, stockReceiptMap, cropInstructFormViewDtoMap, relaxClothMap, warehouseMap, warehouseAreaMap, warehouseLocationMap, outReceiptTypeMap);
        return result;
    }

    private record ParamMap(Map<String, List<DataMaterialViewDto>> dataMaterialViewDtoMap, Map<String, List<StockReceipt>> stockReceiptMap, Map<String, CropInstructFormViewDto> cropInstructFormViewDtoMap, Map<String, List<RelaxCloth>> relaxClothMap, Map<String, String> warehouseMap, Map<String, String> warehouseAreaMap, Map<String, String> warehouseLocationMap, Map<String, String> outReceiptTypeMap) {
    }


}
