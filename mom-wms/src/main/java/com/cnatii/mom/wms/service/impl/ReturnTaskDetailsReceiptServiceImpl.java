package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.wms.InOutStatus;
import com.cnatii.mom.common.enums.wms.InoutReceiptType;
import com.cnatii.mom.common.product.client.ShippingOrderClient;
import com.cnatii.mom.common.product.client.ShippingOrderDetailsClient;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderViewDto;
import com.cnatii.mom.common.wms.dto.add.OutInDetailsAddDto;
import com.cnatii.mom.common.wms.dto.add.OutInReceiptAddDto;
import com.cnatii.mom.common.wms.dto.query.*;
import com.cnatii.mom.common.wms.dto.view.QualityReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.ReturnTaskDetailsReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.StockDetailsReceiptViewDto;
import com.cnatii.mom.wms.biz.*;
import com.cnatii.mom.wms.entity.*;
import com.cnatii.mom.wms.mapper.ReturnTaskDetailsReceiptMapper;
import com.cnatii.mom.wms.service.DeliveryReceiptService;
import com.cnatii.mom.wms.service.QualityReceiptService;
import com.cnatii.mom.wms.service.ReturnTaskDetailsReceiptService;
import com.cnatii.mom.wms.vo.input.ReturnTaskDetailsReceiptPutVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 退货任务明细(退货单) 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@Service
@RequiredArgsConstructor
public class ReturnTaskDetailsReceiptServiceImpl implements ReturnTaskDetailsReceiptService {

    private final ReturnTaskDetailsReceiptBiz biz;
    private final ReturnTaskReceiptBiz returnTaskReceiptBiz;
    private final DeliveryReceiptBiz deliveryReceiptBiz;
    private final QualityReceiptService qualityReceiptService;
    private final OutInDetailsBiz outInDetailsBiz;
    private final StockDetailsReceiptBiz stockDetailsReceiptBiz;
    private final StockReceiptBiz stockReceiptBiz;
    private final OutInReceiptBiz outInReceiptBiz;
    @Resource
    private final ShippingOrderDetailsClient shippingOrderDetailsClient;
    @Resource
    private final ShippingOrderClient shippingOrderClient;


    /**
     * 查询返回任务详细信息接收页面
     *
     * @param queryDto 查询返回任务详细信息收货数据
     * @return {@link PageInfo }<{@link ReturnTaskDetailsReceiptViewDto }>
     * @author lifuhao
     * @date 2024/12/29 13:55:50
     */
    @Override
    public PageInfo<ReturnTaskDetailsReceiptViewDto> queryReturnTaskDetailsReceiptPage(ReturnTaskDetailsReceiptQueryDto queryDto) {

        // 封装查询条件
        if (queryConditions(queryDto)){
            return null;
        }

        PageInfo<ReturnTaskDetailsReceiptViewDto> viewDtoPageInfo = biz.queryReturnTaskDetailsReceiptPage(queryDto);
        if (viewDtoPageInfo == null){
            return null;
        }
        List<ReturnTaskDetailsReceiptViewDto> returnTaskDetailsReceiptViewDtos = viewDtoPageInfo.getList();

        // 补充数据
        initReturnParams(returnTaskDetailsReceiptViewDtos);

        return viewDtoPageInfo;
    }

    /**
     * 查询列表
     *
     * @param queryReturnTaskDetailsReceiptDto 查询返回任务详细信息收货数据
     * @return {@link List }<{@link ReturnTaskDetailsReceiptViewDto }>
     * @author lifuhao
     * @date 2024/12/30 13:50:43
     */
    @Override
    public List<ReturnTaskDetailsReceiptViewDto> queryList(ReturnTaskDetailsReceiptQueryDto queryReturnTaskDetailsReceiptDto) {
        List<ReturnTaskDetailsReceipt> returnTaskDetailsReceipts = biz.queryList(queryReturnTaskDetailsReceiptDto);
        if (CollUtil.isEmpty(returnTaskDetailsReceipts)){
            return null;
        }
        List<ReturnTaskDetailsReceiptViewDto> returnTaskDetailsReceiptViewDtos = ReturnTaskDetailsReceiptMapper.INSTANCE.entityList2ViewDtoList(returnTaskDetailsReceipts);

        initReturnParams(returnTaskDetailsReceiptViewDtos);

        return returnTaskDetailsReceiptViewDtos;
    }

    /**
     * 确认退货
     *
     * @param putVo 把vo
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/30 16:14:18
     */
    @Override
    public Boolean confirmReturn(ReturnTaskDetailsReceiptPutVo putVo) {
        if(CollUtil.isEmpty(putVo.getShippingOrderDetailsIdList())){
            throw new ServiceException("请选择需要确认退货的信息");
        }
        List<ReturnTaskDetailsReceipt> returnTaskDetailsReceipts = biz.queryList(ReturnTaskDetailsReceiptQueryDto.builder().shippingOrderDetailsIdList(putVo.getShippingOrderDetailsIdList()).build());
        if (CollUtil.isEmpty(returnTaskDetailsReceipts)){
            throw new ServiceException("查不到退货信息");
        }
        for (ReturnTaskDetailsReceipt returnTaskDetailsReceipt : returnTaskDetailsReceipts) {
            returnTaskDetailsReceipt.setReturnDetailStatus(1);
        }

        // 获取二维码物料信息
        Map<String, ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtoMap = new HashMap<>();
        List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos = shippingOrderDetailsClient.queryList(ShippingOrderDetailsQueryDto.builder().idList(putVo.getShippingOrderDetailsIdList()).build());
        if (CollUtil.isNotEmpty(shippingOrderDetailsViewDtos)){
            shippingOrderDetailsViewDtoMap = shippingOrderDetailsViewDtos.stream().collect(Collectors.toMap(ShippingOrderDetailsViewDto::getId, Function.identity(), (k1, k2) -> k1));
        }
        // 获取库存信息
        Map<String, StockReceipt> stockReceiptMap = new HashMap<>();
        Map<String, StockDetailsReceipt> stockDetailsReceiptMap = new HashMap<>();
        List<StockDetailsReceipt> stockDetailsReceipts = stockDetailsReceiptBiz.queryList(StockDetailsReceiptQueryDto.builder().shippingOrderDetailsIdList(putVo.getShippingOrderDetailsIdList()).build());
        if (CollUtil.isNotEmpty(stockDetailsReceipts)){
            List<String> stockReceiptIds = stockDetailsReceipts.stream().map(StockDetailsReceipt::getStockReceiptId).distinct().toList();
            stockDetailsReceiptMap = stockDetailsReceipts.stream().collect(Collectors.toMap(StockDetailsReceipt::getShippingOrderDetailsId, Function.identity(), (k1, k2) -> k1));
            List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto.builder().idList(stockReceiptIds).build());
            if (CollUtil.isNotEmpty(stockReceipts)){
                stockReceiptMap = stockReceipts.stream().collect(Collectors.toMap(StockReceipt::getId, Function.identity(), (k1, k2) -> k1));
            }
        }

        // 更新出入库库存报表信息
        handleOutInDetails(shippingOrderDetailsViewDtoMap,stockReceiptMap,stockDetailsReceiptMap);

        // 更新出入库汇总报表信息
        handleOutInReceipt(shippingOrderDetailsViewDtoMap,stockReceiptMap,stockDetailsReceiptMap);

        biz.updateBatchById(returnTaskDetailsReceipts);

        return Boolean.TRUE;
    }

    /**
     *  出入库明细报表处理
     * @param shippingOrderDetailsViewDtoMap
     * @param stockReceiptMap
     * @param stockDetailsReceiptMap
     */
    private void handleOutInDetails(Map<String, ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtoMap,Map<String, StockReceipt> stockReceiptMap,Map<String, StockDetailsReceipt> stockDetailsReceiptMap) {

        shippingOrderDetailsViewDtoMap.forEach((k, v) -> {
            StockReceipt stockReceipt = new StockReceipt();
            if (!stockDetailsReceiptMap.containsKey(k)) {
                throw new ServiceException("库存信息不存在");
            }
            StockDetailsReceipt stockDetailsReceipt = stockDetailsReceiptMap.get(k);
            if (stockReceiptMap.containsKey(stockDetailsReceipt.getStockReceiptId())) {
                stockReceipt = stockReceiptMap.get(stockDetailsReceipt.getStockReceiptId());
            }

            // 查询条件
            OutInDetailsQueryDto outInDetailsQueryDto = OutInDetailsQueryDto.builder()
                    .inoutStatus(InOutStatus.OUT_STATUS.getCode())
                    .stockDetailsReceiptId(v.getId())
                    .isItNull(true).build();
            if (!Objects.isNull(stockReceipt)) {
                outInDetailsQueryDto.setEqWarehouseId(stockReceipt.getWarehouseId());
                outInDetailsQueryDto.setEqWarehouseAreaId(stockReceipt.getAreaId());
                outInDetailsQueryDto.setEqWarehouseLocationId(stockReceipt.getLocationId());
            }

            //保存出入库明细
            List<OutInDetails> outInDetails = outInDetailsBiz.queryList(outInDetailsQueryDto);
            if (CollUtil.isNotEmpty(outInDetails)) {
                OutInDetails outInDetailsInfo = outInDetails.get(0);
                outInDetailsInfo.setOperationsQuantity(outInDetailsInfo.getOperationsQuantity().add(stockDetailsReceipt.getStockQuantity()));
                outInDetailsBiz.updateById(outInDetailsInfo);
            } else {
                // 新增出库明细
                OutInDetailsAddDto outInDetailsAddDto = new OutInDetailsAddDto();
                outInDetailsAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
                outInDetailsAddDto.setWarehouseId(stockReceipt.getWarehouseId());
                outInDetailsAddDto.setWarehouseAreaId(stockReceipt.getAreaId());
                outInDetailsAddDto.setWarehouseLocationId(stockReceipt.getLocationId());
                outInDetailsAddDto.setInoutStatus(InOutStatus.OUT_STATUS.getCode());
                outInDetailsAddDto.setInoutReceiptType(InoutReceiptType.RETURN_OUT.getCode());
                outInDetailsAddDto.setOperationsQuantity(stockDetailsReceipt.getStockQuantity());
                outInDetailsAddDto.setMaterialCode(v.getMaterialCode());
                outInDetailsAddDto.setMaterialName(v.getMaterialName());
                outInDetailsAddDto.setDyelot(stockReceipt.getDeliveryDyelot());
                outInDetailsAddDto.setArticleNo(v.getArticleNo());
                outInDetailsAddDto.setColor(v.getColor());
                outInDetailsAddDto.setModelCode(v.getModelCode());
                outInDetailsAddDto.setStyleClassifyName(stockReceipt.getStyleClassifyName());
                outInDetailsAddDto.setMaterialType(v.getMaterialType());
                outInDetailsAddDto.setCustomer(stockReceipt.getCustomer());
                outInDetailsAddDto.setVolumeNumber(v.getVolumeNumber());
                outInDetailsAddDto.setStockDetailsReceiptId(v.getId());
                outInDetailsBiz.add(outInDetailsAddDto);
            }
        });
    }

    private void handleOutInReceipt(Map<String, ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtoMap,Map<String, StockReceipt> stockReceiptMap,Map<String, StockDetailsReceipt> stockDetailsReceiptMap) {

        shippingOrderDetailsViewDtoMap.forEach((k, v) -> {

            StockReceipt stockReceipt = new StockReceipt();
            if (!stockDetailsReceiptMap.containsKey(k)) {
                throw new ServiceException("库存信息不存在");
            }
            StockDetailsReceipt stockDetailsReceipt = stockDetailsReceiptMap.get(k);
            if (stockReceiptMap.containsKey(stockDetailsReceipt.getStockReceiptId())) {
                stockReceipt = stockReceiptMap.get(stockDetailsReceipt.getStockReceiptId());
            }
            OutInReceiptQueryDto outInReceiptQueryDto = OutInReceiptQueryDto.builder()
                    .dyelot(stockReceipt.getDeliveryDyelot())
                    .articleNo(stockReceipt.getArticleNo())
                    .modelCode(stockReceipt.getModelCode())
                    .isItNull(true)
                    .build();

            if (!Objects.isNull(stockReceipt)){
                outInReceiptQueryDto.setEqWarehouseId(stockReceipt.getWarehouseId());
                outInReceiptQueryDto.setEqWarehouseAreaId(stockReceipt.getAreaId());
                outInReceiptQueryDto.setEqWarehouseLocationId(stockReceipt.getLocationId());
            }

            List<OutInReceipt> outInReceipts = outInReceiptBiz.queryList(outInReceiptQueryDto);
            if (CollUtil.isNotEmpty(outInReceipts)) {
                // 存在相同库位相同款的出入库单，更新出入库汇总的入库数量
                OutInReceipt outInReceipt = outInReceipts.get(0);
                outInReceipt.setOutQuantity(outInReceipt.getOutQuantity().add(stockDetailsReceipt.getStockQuantity()));
                outInReceipt.setStockQuantity(outInReceipt.getStockQuantity().compareTo(stockDetailsReceipt.getStockQuantity()) > 0 ?
                        outInReceipt.getStockQuantity().subtract(stockDetailsReceipt.getStockQuantity()) : BigDecimal.ZERO);
                outInReceiptBiz.updateById(outInReceipt);
            } else {
                // 新增出入库汇总
                OutInReceiptAddDto outInReceiptAddDto = new OutInReceiptAddDto();
                outInReceiptAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
                outInReceiptAddDto.setWarehouseId(stockReceipt.getWarehouseId());
                outInReceiptAddDto.setWarehouseAreaId(stockReceipt.getAreaId());
                outInReceiptAddDto.setWarehouseLocationId(stockReceipt.getLocationId());
                outInReceiptAddDto.setOutQuantity(stockDetailsReceipt.getStockQuantity());
                outInReceiptAddDto.setInputQuantity(BigDecimal.ZERO);
                outInReceiptAddDto.setStockQuantity(BigDecimal.ZERO);
                outInReceiptAddDto.setDyelot(stockReceipt.getDeliveryDyelot());
                outInReceiptAddDto.setArticleNo(stockReceipt.getArticleNo());
                outInReceiptAddDto.setColor(stockReceipt.getColor());
                outInReceiptAddDto.setWidth(stockDetailsReceipt.getWidth());
                outInReceiptAddDto.setGram(stockDetailsReceipt.getGram());
                outInReceiptAddDto.setUnit(stockDetailsReceipt.getUnit());
                outInReceiptAddDto.setModelCode(stockReceipt.getModelCode());
                outInReceiptAddDto.setStyleClassifyName(stockReceipt.getStyleClassifyName());
                outInReceiptBiz.add(outInReceiptAddDto);
            }
        });
    }

    /**
     * 初始化返回参数
     *
     * @param returnTaskDetailsReceiptViewDtos 返回任务详细信息收据视图dtos
     * @author lifuhao
     * @date 2024/12/30 13:48:27
     */
    private void initReturnParams(List<ReturnTaskDetailsReceiptViewDto> returnTaskDetailsReceiptViewDtos) {
        Map<String, List<DeliveryReceipt>> deliveryReceiptMap = new HashMap<>();
        List<String> shippingOrderDetailsIdList = returnTaskDetailsReceiptViewDtos.stream().map(ReturnTaskDetailsReceiptViewDto::getShippingOrderDetailsId).distinct().toList();
        if (CollUtil.isNotEmpty(shippingOrderDetailsIdList)){
            List<DeliveryReceipt> deliveryReceipts = deliveryReceiptBiz.queryList(DeliveryReceiptQueryDto.builder().shippingOrderDetailsIdList(shippingOrderDetailsIdList).build());
            if (CollUtil.isNotEmpty(deliveryReceipts)){
                deliveryReceiptMap = deliveryReceipts.stream().collect(Collectors.groupingBy(DeliveryReceipt::getShippingOrderDetailsId));
            }
        }

        // 查询符合条件的质检单信息
        List<String> shippingOrderDetailsIds = returnTaskDetailsReceiptViewDtos.stream().map(ReturnTaskDetailsReceiptViewDto::getShippingOrderDetailsId).distinct().toList();
        Map<String, List<QualityReceiptViewDto>> qualityReceiptViewDtoMap = new HashMap<>();
        List<QualityReceiptViewDto> qualityReceiptViewDtos = qualityReceiptService.queryList(QualityReceiptQueryDto.builder().shippingOrderDetailsIdList(shippingOrderDetailsIds).build());
        if (CollUtil.isNotEmpty(qualityReceiptViewDtos)){
            qualityReceiptViewDtoMap = qualityReceiptViewDtos.stream().collect(Collectors.groupingBy(QualityReceiptViewDto::getShippingOrderDetailsId));
        }

        Map<String, List<ReturnTaskReceipt>> returnTaskReceiptMap = new HashMap<>();
        List<String> returnTaskReceiptIdList = returnTaskDetailsReceiptViewDtos.stream().map(ReturnTaskDetailsReceiptViewDto::getReturnTaskReceiptId).distinct().toList();
        if (CollUtil.isNotEmpty(returnTaskReceiptIdList)){
            List<ReturnTaskReceipt> returnTaskReceipts = returnTaskReceiptBiz.queryList(ReturnTaskReceiptQueryDto.builder().idList(returnTaskReceiptIdList).build());
            if (CollUtil.isNotEmpty(returnTaskReceipts)){
                returnTaskReceiptMap = returnTaskReceipts.stream().collect(Collectors.groupingBy(ReturnTaskReceipt::getId));
            }
        }

        // 补充数据
        Map<String, List<DeliveryReceipt>> finalDeliveryReceiptMap = deliveryReceiptMap;
        Map<String, List<ReturnTaskReceipt>> finalReturnTaskReceiptMap = returnTaskReceiptMap;
        Map<String, List<QualityReceiptViewDto>> finalQualityReceiptViewDtoMap = qualityReceiptViewDtoMap;
        returnTaskDetailsReceiptViewDtos.forEach(viewDto -> {
            if (finalDeliveryReceiptMap.containsKey(viewDto.getShippingOrderDetailsId())){
                DeliveryReceipt deliveryReceipt = finalDeliveryReceiptMap.get(viewDto.getShippingOrderDetailsId()).get(0);
                viewDto.setCustomer(deliveryReceipt.getCustomer());
                viewDto.setProcureCode(deliveryReceipt.getProcureCode());
                viewDto.setArticleNo(deliveryReceipt.getArticleNo());
                viewDto.setMaterialType(deliveryReceipt.getMaterialType());
                viewDto.setMaterialName(deliveryReceipt.getMaterialName());
                viewDto.setMaterialCode(deliveryReceipt.getMaterialCode());
                viewDto.setColor(deliveryReceipt.getColor());
                viewDto.setDeliveryDyelot(deliveryReceipt.getDeliveryDyelot());
                viewDto.setVolumeNumber(deliveryReceipt.getVolumeNumber());
                viewDto.setUnit(deliveryReceipt.getUnit());
            }

            if (finalQualityReceiptViewDtoMap.containsKey(viewDto.getShippingOrderDetailsId())){
                QualityReceiptViewDto qualityReceiptViewDto = finalQualityReceiptViewDtoMap.get(viewDto.getShippingOrderDetailsId()).get(0);
                viewDto.setCustomer(qualityReceiptViewDto.getCustomer());
                viewDto.setAppearanceQualityResult(qualityReceiptViewDto.getAppearanceQualityResultName());
                viewDto.setAppearanceQualityDispose(qualityReceiptViewDto.getAppearanceQualityDispose());
                viewDto.setAbnormalClassification(qualityReceiptViewDto.getAbnormalClassificationName());
                viewDto.setAbnormalDescription(qualityReceiptViewDto.getAbnormalDescription());
                viewDto.setChemicalQualityResult(qualityReceiptViewDto.getChemicalQualityResultName());
                viewDto.setChemicalQualityDispose(qualityReceiptViewDto.getChemicalQualityDispose());
            }

            viewDto.setStockQuantity(viewDto.getReturnQuantity());
            viewDto.setReturnDetailStatusName(Objects.equals(viewDto.getReturnDetailStatus(), 1)? "已退货" : "待退货");
            viewDto.setBtnsStatus(viewDto.getReturnDetailStatus());
            if (finalReturnTaskReceiptMap.containsKey(viewDto.getReturnTaskReceiptId())){
                viewDto.setReturnTaskNumber(finalReturnTaskReceiptMap.get(viewDto.getReturnTaskReceiptId()).get(0).getReturnTaskNumber());
            }
        });
    }

    /**
     * 查询条件
     *
     * @param queryDto 查询dto
     * @return boolean
     * @author lifuhao
     * @date 2024/12/29 14:36:53
     */
    private boolean queryConditions(ReturnTaskDetailsReceiptQueryDto queryDto) {
        if (StrUtil.isNotBlank(queryDto.getArticleNo()) || StrUtil.isNotBlank(queryDto.getProcureCode())
        || StrUtil.isNotBlank(queryDto.getCustomer()) || StrUtil.isNotBlank(queryDto.getMaterialCode()) || StrUtil.isNotBlank(queryDto.getMaterialName())){
            ShippingOrderDetailsQueryDto shippingOrderDetailsQueryDto = new ShippingOrderDetailsQueryDto();
            if (StrUtil.isNotBlank(queryDto.getCustomer())){
                List<ShippingOrderViewDto> shippingOrderViewDtos = shippingOrderClient.queryList(ShippingOrderQueryDto.builder().customer(queryDto.getCustomer()).build());
                if (CollUtil.isEmpty(shippingOrderViewDtos)){
                    return true;
                }
                shippingOrderDetailsQueryDto.setShippingOrderIdList(shippingOrderViewDtos.stream().map(ShippingOrderViewDto::getId).toList());
            }
            shippingOrderDetailsQueryDto.setArticleNo(queryDto.getArticleNo());
            shippingOrderDetailsQueryDto.setOrderNumber(queryDto.getProcureCode());
            shippingOrderDetailsQueryDto.setMaterialCode(queryDto.getMaterialCode());
            shippingOrderDetailsQueryDto.setMaterialName(queryDto.getMaterialName());
            List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos = shippingOrderDetailsClient.queryList(shippingOrderDetailsQueryDto);
            if (CollUtil.isEmpty(shippingOrderDetailsViewDtos)){
                return true;
            }
            queryDto.setShippingOrderDetailsIdList(shippingOrderDetailsViewDtos.stream().map(ShippingOrderDetailsViewDto::getId).toList());
        }
        if (CollUtil.isNotEmpty(queryDto.getUpdateTimeList())) {
            List<String> dayDates = queryDto.getUpdateTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0)).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1)).atStartOfDay();
            queryDto.setStartUpdateTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryDto.setEndUpdateTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }
        return false;
    }
}
