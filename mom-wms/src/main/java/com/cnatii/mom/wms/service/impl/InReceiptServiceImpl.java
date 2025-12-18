package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.wms.*;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.client.PurchaseOrderDetailClient;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.cnatii.mom.common.product.client.ShippingOrderDetailsClient;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.sap.ThirdSapPurchaseOrderReceiptDto;
import com.cnatii.mom.common.wms.dto.add.OutInDetailsAddDto;
import com.cnatii.mom.common.wms.dto.add.OutInReceiptAddDto;
import com.cnatii.mom.common.wms.dto.add.StockDetailsReceiptAddDto;
import com.cnatii.mom.common.wms.dto.add.StockReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.InReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.*;
import com.cnatii.mom.common.wms.dto.view.InReceiptViewDto;
import com.cnatii.mom.wms.biz.*;
import com.cnatii.mom.wms.entity.*;
import com.cnatii.mom.wms.mapper.InReceiptMapper;
import com.cnatii.mom.wms.service.InReceiptService;
import com.cnatii.mom.wms.vo.output.InReceiptExportVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * WMS入库单主表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-04-18
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class InReceiptServiceImpl implements InReceiptService {

    @Value("${sap.callFlag}")
    private Boolean callFlag;

    private final InReceiptBiz biz;
    private final DeliveryReceiptBiz deliveryReceiptBiz;
    private final StockReceiptBiz stockReceiptBiz;
    private final StockDetailsReceiptBiz stockDetailsReceiptBiz;
    private final WarehouseBiz warehouseBiz;
    private final WarehouseAreaBiz warehouseAreaBiz;
    private final WarehouseLocationBiz warehouseLocationBiz;
    private final OutInReceiptBiz outInReceiptBiz;
    private final OutInDetailsBiz outInDetailsBiz;
    private final OutReceiptBiz outReceiptBiz;
    private final QualityReceiptBiz qualityReceiptBiz;
    @Resource
    private ThirdSapClient thirdSapClient;
    @Resource
    private  DataDictionaryDetailClient dataDictionaryDetailClient;
    @Resource
    private PurchaseOrderDetailClient purchaseOrderDetailClient;
    @Resource
    private ShippingOrderDetailsClient shippingOrderDetailsClient;


    /**
     * 入库单查询分页
     *
     * @param queryInReceiptDto 查询条件对象，包含了入库单的相关查询参数
     * @return 返回入库单的分页信息
     */
    @Override
    public PageInfo<InReceiptViewDto> queryInReceiptPage(InReceiptQueryDto queryInReceiptDto) {
        // 包装 收货单的查询条件
        List<String> deliveryIds = queryDelivery(queryInReceiptDto);

        PageInfo<InReceiptViewDto> pageInfo = biz.queryInReceiptPage(queryInReceiptDto.setDeliveryIdList(deliveryIds));
        if (pageInfo == null) {
            return null;
        }

        Map<String, ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtoMap = new HashMap<>();
        // 收货单键值对
        Map<String, DeliveryReceipt> deliveryReceiptMap = new HashMap<>();
        // 检验单键值对
        Map<String, QualityReceipt> stringQualityReceiptMap = new HashMap<>();

        List<String> deliveryIdList = pageInfo.getList().stream().map(InReceiptViewDto::getDeliveryId).distinct().collect(Collectors.toList());
        if (CollUtil.isNotEmpty(deliveryIdList)) {
            List<QualityReceipt> qualityReceipts = qualityReceiptBiz.queryList(QualityReceiptQueryDto.builder().deliveryIdList(deliveryIdList).build());
            if (CollUtil.isNotEmpty(qualityReceipts)){
                stringQualityReceiptMap = qualityReceipts.stream().collect(Collectors.toMap(QualityReceipt::getDeliveryId, Function.identity()));
            }
            List<DeliveryReceipt> deliveryReceipts = deliveryReceiptBiz.queryList(DeliveryReceiptQueryDto.builder().idList(deliveryIdList).build());
            if (CollUtil.isNotEmpty(deliveryReceipts)) {
                deliveryReceiptMap = deliveryReceipts.stream().collect(Collectors.toMap(DeliveryReceipt::getId, Function.identity()));
                shippingOrderDetailsViewDtoMap = getShippingOrderDetailsViewDtoMap(deliveryReceipts, shippingOrderDetailsViewDtoMap);
            }
        }

        // 初始化响应参数
        initParameters(pageInfo.getList(), deliveryReceiptMap, shippingOrderDetailsViewDtoMap,stringQualityReceiptMap);

        return pageInfo;
    }

    /**
     * 查询收货单信息
     *
     * @param queryInReceiptDto 在收据数据中查询
     * @return {@link List }<{@link String }>
     * @author lifuhao
     * @date 2024/09/02 14:41:57
     */
    private List<String> queryDelivery(InReceiptQueryDto queryInReceiptDto) {
        List<String> deliveryIds = new ArrayList<>();
        DeliveryReceiptQueryDto deliveryReceiptQueryDto = new DeliveryReceiptQueryDto();
        if (StrUtil.isNotBlank(queryInReceiptDto.getModelCode())
                || StrUtil.isNotBlank(queryInReceiptDto.getStyleClassifyName())
                || StrUtil.isNotBlank(queryInReceiptDto.getCustomer())
                || StrUtil.isNotBlank(queryInReceiptDto.getArticleNo())
                || StrUtil.isNotBlank(queryInReceiptDto.getDeliveryNo())
                || StrUtil.isNotBlank(queryInReceiptDto.getVolumeNumber())
                || StrUtil.isNotBlank(queryInReceiptDto.getDeliveryDyelot())) {
            deliveryReceiptQueryDto.setModelCode(queryInReceiptDto.getModelCode());
            deliveryReceiptQueryDto.setStyleClassifyName(queryInReceiptDto.getStyleClassifyName());
            deliveryReceiptQueryDto.setCustomer(queryInReceiptDto.getCustomer());
            deliveryReceiptQueryDto.setArticleNo(queryInReceiptDto.getArticleNo());
            deliveryReceiptQueryDto.setDeliveryNo(queryInReceiptDto.getDeliveryNo());
            deliveryReceiptQueryDto.setVolumeNumber(queryInReceiptDto.getVolumeNumber());
            deliveryReceiptQueryDto.setDeliveryDyelot(queryInReceiptDto.getDeliveryDyelot());

            deliveryIds = deliveryReceiptBiz.queryList(deliveryReceiptQueryDto)
                    .stream().map(DeliveryReceipt::getId).collect(Collectors.toList());

            if (CollUtil.isEmpty(deliveryIds)) {
                return null;
            }
        }
        //获取查询日期区间
        if (CollUtil.isNotEmpty(queryInReceiptDto.getCreateDateList())) {
            List<String> dayDates = queryInReceiptDto.getCreateDateList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0)).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1)).atStartOfDay();
            queryInReceiptDto.setStartInTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryInReceiptDto.setEndInTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }
        //获取查询日期区间
        if (CollUtil.isNotEmpty(queryInReceiptDto.getInTimeList())) {
            List<String> dayDates = queryInReceiptDto.getInTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0)).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1)).atStartOfDay();
            queryInReceiptDto.setStartInTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryInReceiptDto.setEndInTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }
        return deliveryIds;
    }

    /**
     * 获取仓库位置图
     *
     * @return {@link Map }<{@link String }, {@link String }>
     * @author lifuhao
     * @date 2024/07/22 15:34:21
     */
    private Map<String, String> getWarehouseLocationMap() {
        return warehouseLocationBiz
                .queryList(new WarehouseLocationQueryDto()).stream().collect(Collectors.toMap(WarehouseLocation::getId, WarehouseLocation::getLocationName));
    }

    /**
     * 获取仓库区域地图
     *
     * @return {@link Map }<{@link String }, {@link String }>
     * @author lifuhao
     * @date 2024/07/22 15:34:18
     */
    private Map<String, String> getWarehouseAreaMap() {
        return warehouseAreaBiz
                .queryList(new WarehouseAreaQueryDto()).stream().collect(Collectors.toMap(WarehouseArea::getId, WarehouseArea::getAreaName));
    }

    /**
     * 获取仓库地图
     *
     * @return {@link Map }<{@link String }, {@link String }>
     * @author lifuhao
     * @date 2024/07/22 15:33:50
     */
    private Map<String, String> getWarehouseMap() {
        return warehouseBiz
                .queryList(new WarehouseQueryDto()).stream().collect(Collectors.toMap(Warehouse::getId, Warehouse::getWarehouseName));
    }

    /**
     * 获取收据类型中数据字典
     *
     * @return {@link Map }<{@link String }, {@link String }>
     * @author lifuhao
     * @date 2024/07/22 15:34:51
     */
    private Map<String, String> getDataDictInReceiptType() {
        return dataDictionaryDetailClient
                .queryList(DataDictionaryDetailQueryDto
                        .builder()
                        .dictionaryCode(SelectDataSource.WMS_IN_WAREHOUSE_TYPE.getCode())
                        .build())
                .stream()
                .collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode,
                        DataDictionaryDetailViewDto::getDictName,
                        (k1, k2) -> k2));
    }

    /**
     * 初始化参数参数
     *
     * @param inReceiptViewDtos              页面信息
     * @param deliveryReceiptMap             交货收据图
     * @param shippingOrderDetailsViewDtoMap 运输订单详细信息查看dto地图
     * @author lifuhao
     * @date 2024/07/22 15:19:39
     */
    private void initParameters(List<InReceiptViewDto> inReceiptViewDtos, Map<String, DeliveryReceipt> deliveryReceiptMap,
                                       Map<String, ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtoMap,
                                       Map<String, QualityReceipt> qualityReceiptMap) {

        // 获取收据类型中数据字典
        Map<String, String> inReceiptTypeMap = getDataDictInReceiptType();
        // 获取仓库相关键值对
        Map<String, String> warehouseMap = getWarehouseMap();
        Map<String, String> warehouseAreaMap = getWarehouseAreaMap();
        Map<String, String> warehouseLocationMap = getWarehouseLocationMap();

        // 封装响应数据
        for (InReceiptViewDto inReceiptViewDto : inReceiptViewDtos) {
            if (deliveryReceiptMap.containsKey(inReceiptViewDto.getDeliveryId())) {

                DeliveryReceipt deliveryReceipt = deliveryReceiptMap.get(inReceiptViewDto.getDeliveryId());
                if (shippingOrderDetailsViewDtoMap.containsKey(deliveryReceipt.getShippingOrderDetailsId())) {
                    ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = shippingOrderDetailsViewDtoMap.get(deliveryReceipt.getShippingOrderDetailsId());
                    inReceiptViewDto.setDeliveryTime(shippingOrderDetailsViewDto.getDeliveryTime());
                    inReceiptViewDto.setDeliveryShipper(shippingOrderDetailsViewDto.getDeliveryShipper());
                }

                inReceiptViewDto.setProcureCode(deliveryReceipt.getProcureCode());
                inReceiptViewDto.setProcureBatchCode(deliveryReceipt.getProcureBatchCode());
                inReceiptViewDto.setDeliveryDyelot(deliveryReceipt.getDeliveryDyelot());
                inReceiptViewDto.setDeliverySum(deliveryReceipt.getDeliverySum());
                inReceiptViewDto.setArticleNo(deliveryReceipt.getArticleNo());
                inReceiptViewDto.setColor(deliveryReceipt.getColor());
                inReceiptViewDto.setWidth(deliveryReceipt.getWidth());
                inReceiptViewDto.setGram(deliveryReceipt.getGram());
                inReceiptViewDto.setPackaging(deliveryReceipt.getPackaging());
                inReceiptViewDto.setGrade(deliveryReceipt.getGrade());
                inReceiptViewDto.setPrice(deliveryReceipt.getPrice());
                inReceiptViewDto.setUnit(deliveryReceipt.getUnit());
                inReceiptViewDto.setMaterialName(deliveryReceipt.getMaterialName());
                inReceiptViewDto.setMaterialCode(deliveryReceipt.getMaterialCode());
                inReceiptViewDto.setMaterialType(deliveryReceipt.getMaterialType());
                inReceiptViewDto.setModelCode(deliveryReceipt.getModelCode());
                inReceiptViewDto.setStyleClassifyName(deliveryReceipt.getStyleClassifyName());
                inReceiptViewDto.setCustomer(deliveryReceipt.getCustomer());
                inReceiptViewDto.setDeliveryNo(deliveryReceipt.getDeliveryNo());
                inReceiptViewDto.setMaterialTypeName(DeliveryMaterialType.getNameByCode(deliveryReceipt.getMaterialType()));
                inReceiptViewDto.setVolumeNumber(deliveryReceipt.getVolumeNumber());
            }
            if (qualityReceiptMap.containsKey(inReceiptViewDto.getDeliveryId())){
                QualityReceipt qualityReceipt = qualityReceiptMap.get(inReceiptViewDto.getDeliveryId());
                inReceiptViewDto.setAppearanceQualityStatusName(QualityStatus.getNameByCode(qualityReceipt.getAppearanceQualityStatus()));
                inReceiptViewDto.setAppearanceQualityResultName(QualityResult.getNameByCode(qualityReceipt.getAppearanceQualityResult()));
                inReceiptViewDto.setChemicalQualityStatusName(QualityStatus.getNameByCode(qualityReceipt.getChemicalQualityStatus()));
                inReceiptViewDto.setChemicalQualityResultName(QualityResult.getNameByCode(qualityReceipt.getChemicalQualityResult()));
            }
            inReceiptViewDto.setInStatusName(InStatus.getNameByCode(inReceiptViewDto.getInStatus()));
            inReceiptViewDto.setWarehouseName(warehouseMap.get(inReceiptViewDto.getWarehouseId()));
            inReceiptViewDto.setAreaName(warehouseAreaMap.get(inReceiptViewDto.getAreaId()));
            inReceiptViewDto.setLocationName(warehouseLocationMap.get(inReceiptViewDto.getLocationId()));
            inReceiptViewDto.setInReceiptTypeName(inReceiptTypeMap.getOrDefault(inReceiptViewDto.getInReceiptType(), ""));
        }
    }

    /**
     * 入库单导出
     *
     * @param queryVo2Dto 用于查询的入库单信息
     * @param response 响应对象，用于输出导出结果
     */
    @Override
    public void export(InReceiptQueryDto queryVo2Dto, HttpServletResponse response) {

        PageInfo<InReceiptViewDto> entityList = biz.queryInReceiptPage(queryVo2Dto);
        if (entityList == null) {
            throw new CheckedException("无数据导出");
        }

        Map<String, String> inReceiptTypeMap = getDataDictInReceiptType();


        Map<String, ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtoMap = new HashMap<>();
        Map<String, DeliveryReceipt> deliveryReceiptMap = new HashMap<>();
        List<String> deliveryIdList = entityList.getList().stream().map(InReceiptViewDto::getDeliveryId).distinct().collect(Collectors.toList());
        if (CollUtil.isNotEmpty(deliveryIdList)) {
            List<DeliveryReceipt> deliveryReceipts = deliveryReceiptBiz.queryList(DeliveryReceiptQueryDto.builder().idList(deliveryIdList).build());
            if (CollUtil.isNotEmpty(deliveryReceipts)) {
                deliveryReceiptMap = deliveryReceipts.stream().collect(Collectors.toMap(DeliveryReceipt::getId, Function.identity()));
                shippingOrderDetailsViewDtoMap = getShippingOrderDetailsViewDtoMap(deliveryReceipts, shippingOrderDetailsViewDtoMap);
            }
        }

        Map<String, String> warehouseMap = getWarehouseMap();


        List<InReceiptExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (InReceiptViewDto inReceipt : entityList.getList()) {

            DeliveryReceipt deliveryReceipt = deliveryReceiptMap.getOrDefault(inReceipt.getDeliveryId(), new DeliveryReceipt());

            ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = shippingOrderDetailsViewDtoMap.getOrDefault(deliveryReceipt.getShippingOrderDetailsId(), new ShippingOrderDetailsViewDto());

            InReceiptExportVo inReceiptExportVo = new InReceiptExportVo();
            BeanUtils.copyProperties(deliveryReceipt, inReceiptExportVo);
            inReceiptExportVo.setInReceiptCode(inReceipt.getInReceiptCode());
            inReceiptExportVo.setInReceiptTypeName(inReceiptTypeMap.getOrDefault(inReceipt.getInReceiptType(), ""));
            inReceiptExportVo.setInQuantity(inReceipt.getInQuantity());
            inReceiptExportVo.setFreeInQuantity(inReceipt.getFreeInQuantity());
            inReceiptExportVo.setWarehouseName(warehouseMap.get(inReceipt.getWarehouseId()));
            inReceiptExportVo.setInStatusName(InStatus.getNameByCode(inReceipt.getInStatus()));
            inReceiptExportVo.setInTime(inReceipt.getInTime());
            inReceiptExportVo.setInUserName(inReceipt.getInUserName());
            inReceiptExportVo.setDeliveryTime(shippingOrderDetailsViewDto.getDeliveryTime());
            inReceiptExportVo.setDeliveryShipper(shippingOrderDetailsViewDto.getDeliveryShipper());
            list.add(inReceiptExportVo);

        }

        //导出数据
        ExcelUtil.exportExcel(list, "入库单信息导出", InReceiptExportVo.class, response);
    }

    /**
     * 获取发货明细键值对
     *
     * @param deliveryReceipts               收货单
     * @param shippingOrderDetailsViewDtoMap 获取发货明细键值对
     * @return {@link Map }<{@link String }, {@link ShippingOrderDetailsViewDto }>
     * @author lifuhao
     * @date 2024/11/01 16:57:21
     */
    private Map<String, ShippingOrderDetailsViewDto> getShippingOrderDetailsViewDtoMap(List<DeliveryReceipt> deliveryReceipts, Map<String, ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtoMap) {
        List<String> shippingOrderDetailsIdList = deliveryReceipts.stream().map(DeliveryReceipt::getShippingOrderDetailsId).distinct().collect(Collectors.toList());
        List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos = shippingOrderDetailsClient.queryList(ShippingOrderDetailsQueryDto.builder().idList(shippingOrderDetailsIdList).build());
        if (CollUtil.isNotEmpty(shippingOrderDetailsViewDtos)) {
            shippingOrderDetailsViewDtoMap = shippingOrderDetailsViewDtos.stream().collect(Collectors.toMap(ShippingOrderDetailsViewDto::getId, Function.identity()));
        }
        return shippingOrderDetailsViewDtoMap;
    }

    /**
     * 入库单确认
     *
     * @param modifyDto 入库单修改的DTO对象，包含了需要修改的入库单信息
     * @return 确认结果，返回true表示确认成功，false表示确认失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean confirmReceipt(InReceiptModifyDto modifyDto) {
        // 确定到当前入库单
        InReceipt inReceipt = biz.queryById(modifyDto.getId());
        // 查询收货单信息
        DeliveryReceipt deliveryReceipt = deliveryReceiptBiz.queryById(inReceipt.getDeliveryId());
        // 要入库的库位信息
        WarehouseLocation warehouseLocation = warehouseLocationBiz.queryById(modifyDto.getLocationId());
        // 检验单信息
        List<QualityReceipt> qualityReceipts = qualityReceiptBiz.queryList(QualityReceiptQueryDto.builder().deliveryId(inReceipt.getDeliveryId()).build());
        
        BigDecimal allInQuantity = BigDecimal.ZERO;
        if (modifyDto.getFreeInQuantity() == null) {
            allInQuantity = allInQuantity.add(modifyDto.getInQuantity().add(BigDecimal.ZERO));
        } else {
            allInQuantity = allInQuantity.add(modifyDto.getInQuantity().add(modifyDto.getFreeInQuantity()));
        }
        // 统一校验
        isValidOrder(modifyDto, inReceipt, deliveryReceipt, qualityReceipts, allInQuantity);

        // 数据保存操作
        executeSaveAction(modifyDto, inReceipt, allInQuantity, deliveryReceipt, warehouseLocation);

        // 采购订单入库 回传SAP
        if (Boolean.TRUE.equals(callFlag)) {
            callSap(Collections.singletonList(inReceipt), Collections.singletonList(deliveryReceipt));
        }

        return Boolean.TRUE;
    }

    /**
     * 执行保存操作
     *
     * @param modifyDto         修改数据
     * @param inReceipt         在收据中
     * @param allInQuantity     全部数量
     * @param deliveryReceipt   交货收据
     * @param warehouseLocation 仓库位置
     * @author lifuhao
     * @date 2024/09/02 15:15:59
     */
    private void executeSaveAction(InReceiptModifyDto modifyDto, InReceipt inReceipt, BigDecimal allInQuantity,
                                   DeliveryReceipt deliveryReceipt, WarehouseLocation warehouseLocation) {
        // 更新入库单
        updateInreceipt(modifyDto, inReceipt);

        // 保存库存明细 更新/新增 库存主表
        StockDetailsReceipt stockDetailsReceipt = updateOrAddStockDetailsReceipt(modifyDto, inReceipt, allInQuantity, deliveryReceipt, warehouseLocation);

        // 更新/新增出入库库存明细
        updateOrAddOutInDetails(modifyDto, allInQuantity, deliveryReceipt, stockDetailsReceipt);

        // 更新/新增出入库汇总
        updateOrAddOutInReceipt(modifyDto, allInQuantity, deliveryReceipt);
    }

    /**
     * 保存库存明细 更新/新增 库存主表
     *
     * @param modifyDto         修改数据
     * @param inReceipt         在收据中
     * @param allInQuantity     全部数量
     * @param deliveryReceipt   交货收据
     * @param warehouseLocation 仓库位置
     * @return {@link StockDetailsReceipt }
     * @author lifuhao
     * @date 2024/11/13 16:14:12
     */
    private StockDetailsReceipt updateOrAddStockDetailsReceipt(InReceiptModifyDto modifyDto, InReceipt inReceipt, BigDecimal allInQuantity, DeliveryReceipt deliveryReceipt, WarehouseLocation warehouseLocation) {
        // 保存入库明细 卷
        StockDetailsReceiptAddDto s = new StockDetailsReceiptAddDto();
        s.setTenantId(TenantEnum.CHANGTING.getCode());
        s.setStockQuantity(allInQuantity);
        s.setDeliveryDyelot(deliveryReceipt.getDeliveryDyelot());
        s.setColor(deliveryReceipt.getColor());
        s.setWidth(deliveryReceipt.getWidth());
        s.setGram(deliveryReceipt.getGram());
        s.setUnit(deliveryReceipt.getUnit());
        s.setMaterialType(deliveryReceipt.getMaterialType());
        s.setVolumeNumber(deliveryReceipt.getVolumeNumber());
        s.setInReceiptId(inReceipt.getId());
        s.setShippingOrderDetailsId(deliveryReceipt.getShippingOrderDetailsId());

        // 查询库存主信息
        List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto
                .builder()
                .eqAreaId(modifyDto.getAreaId())
                .eqLocationId(modifyDto.getLocationId())
                .eqWarehouseId(modifyDto.getWarehouseId())
                .materialCode(deliveryReceipt.getMaterialCode())
                .materialName(deliveryReceipt.getMaterialName())
                .modelCode(deliveryReceipt.getModelCode())
                .articleNo(deliveryReceipt.getArticleNo())
                .deliveryDyelot(deliveryReceipt.getDeliveryDyelot())
                .isItNull(true)
                .build());

        if (CollUtil.isEmpty(stockReceipts)) {
            // 新增库存信息
            StockReceiptAddDto stockReceiptAddDto = StockReceiptAddDto.builder()
                    .tenantId(TenantEnum.CHANGTING.getCode())
                    .warehouseId(modifyDto.getWarehouseId())
                    .areaId(modifyDto.getAreaId())
                    .locationId(modifyDto.getLocationId())
                    .minStock(warehouseLocation != null ? warehouseLocation.getMinStock() : null)
                    .stockQuantity(allInQuantity)
                    .maxStock(warehouseLocation != null ? warehouseLocation.getMaxStock() : null)
                    .inputUserName(LoginHelper.getUsername())
                    .inputTime(LocalDateTime.now())
                    .materialCode(deliveryReceipt.getMaterialCode())
                    .materialName(deliveryReceipt.getMaterialName())
                    .modelCode(deliveryReceipt.getModelCode())
                    .articleNo(deliveryReceipt.getArticleNo())
                    .deliveryDyelot(deliveryReceipt.getDeliveryDyelot())
                    .styleClassifyName(deliveryReceipt.getStyleClassifyName())
                    .color(deliveryReceipt.getColor())
                    .width(deliveryReceipt.getWidth())
                    .gram(deliveryReceipt.getGram())
                    .unit(deliveryReceipt.getUnit())
                    .remarks(modifyDto.getRemarks())
                    .materialType(deliveryReceipt.getMaterialType())
                    .customer(deliveryReceipt.getCustomer())
                    .build();

            StockReceipt stockReceipt = stockReceiptBiz.add(stockReceiptAddDto);
            s.setStockReceiptId(stockReceipt.getId());
        }
        return stockDetailsReceiptBiz.add(s);
    }

    /**
     * 更新/新增出入库库存明细
     *
     * @param modifyDto           修改数据
     * @param allInQuantity       全部数量
     * @param deliveryReceipt     交货收据
     * @param stockDetailsReceipt 库存明细收据
     * @author lifuhao
     * @date 2024/11/13 16:13:58
     */
    private void updateOrAddOutInDetails(InReceiptModifyDto modifyDto, BigDecimal allInQuantity, DeliveryReceipt deliveryReceipt, StockDetailsReceipt stockDetailsReceipt) {
        List<OutInDetails> outInDetails = outInDetailsBiz.queryList(OutInDetailsQueryDto.builder()
                .eqWarehouseId(modifyDto.getWarehouseId())
                .eqWarehouseAreaId(modifyDto.getAreaId())
                .eqWarehouseLocationId(modifyDto.getLocationId())
                .dyelot(deliveryReceipt.getDeliveryDyelot())
                .inoutStatus(InOutStatus.IN_STATUS.getCode())
                .inoutReceiptType("1")
                .articleNo(deliveryReceipt.getArticleNo())
                .materialType(deliveryReceipt.getMaterialType())
                .modelCode(deliveryReceipt.getModelCode())
                .materialCode(deliveryReceipt.getMaterialCode())
                .materialName(deliveryReceipt.getMaterialName())
                .volumeNumber(deliveryReceipt.getVolumeNumber())
                .stockDetailsReceiptId(stockDetailsReceipt.getId())
                .isItNull(true).build());

        if (CollUtil.isNotEmpty(outInDetails)) {
            OutInDetails outInDetailsInfo = outInDetails.get(0);
            outInDetailsInfo.setInoutStatus(InOutStatus.IN_STATUS.getCode());
            outInDetailsInfo.setInoutReceiptType(modifyDto.getInReceiptType());
            outInDetailsInfo.setOperationsQuantity(outInDetailsInfo.getOperationsQuantity().add(allInQuantity));
            outInDetailsBiz.updateById(outInDetailsInfo);
        } else {
            // 新增入库明细
            OutInDetailsAddDto outInDetailsAddDto = new OutInDetailsAddDto();
            outInDetailsAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
            outInDetailsAddDto.setWarehouseId(modifyDto.getWarehouseId());
            outInDetailsAddDto.setWarehouseAreaId(modifyDto.getAreaId());
            outInDetailsAddDto.setWarehouseLocationId(modifyDto.getLocationId());
            outInDetailsAddDto.setInoutStatus(InOutStatus.IN_STATUS.getCode());
            outInDetailsAddDto.setInoutReceiptType(modifyDto.getInReceiptType());
            outInDetailsAddDto.setOperationsQuantity(allInQuantity);
            outInDetailsAddDto.setMaterialCode(deliveryReceipt.getMaterialCode());
            outInDetailsAddDto.setMaterialName(deliveryReceipt.getMaterialName());
            outInDetailsAddDto.setDyelot(deliveryReceipt.getDeliveryDyelot());
            outInDetailsAddDto.setArticleNo(deliveryReceipt.getArticleNo());
            outInDetailsAddDto.setColor(deliveryReceipt.getColor());
            outInDetailsAddDto.setWidth(deliveryReceipt.getWidth());
            outInDetailsAddDto.setGram(deliveryReceipt.getGram());
            outInDetailsAddDto.setUnit(deliveryReceipt.getUnit());
            outInDetailsAddDto.setMaterialType(deliveryReceipt.getMaterialType());
            outInDetailsAddDto.setModelCode(deliveryReceipt.getModelCode());
            outInDetailsAddDto.setCustomer(deliveryReceipt.getCustomer());
            outInDetailsAddDto.setStyleClassifyName(deliveryReceipt.getStyleClassifyName());
            outInDetailsAddDto.setVolumeNumber(deliveryReceipt.getVolumeNumber());
            outInDetailsAddDto.setStockDetailsReceiptId(stockDetailsReceipt.getId());
            outInDetailsBiz.add(outInDetailsAddDto);
        }
    }

    /**
     * 更新/新增出入库汇总
     *
     * @param modifyDto       修改数据
     * @param allInQuantity   全部数量
     * @param deliveryReceipt 交货收据
     * @author lifuhao
     * @date 2024/11/13 16:13:47
     */
    private void updateOrAddOutInReceipt(InReceiptModifyDto modifyDto, BigDecimal allInQuantity, DeliveryReceipt deliveryReceipt) {
        List<OutInReceipt> outInReceipts = outInReceiptBiz.queryList(OutInReceiptQueryDto.builder()
                .eqWarehouseId(modifyDto.getWarehouseId())
                .eqWarehouseAreaId(modifyDto.getAreaId())
                .eqWarehouseLocationId(modifyDto.getLocationId())
                .dyelot(deliveryReceipt.getDeliveryDyelot())
                .articleNo(deliveryReceipt.getArticleNo())
                .modelCode(deliveryReceipt.getModelCode())
                .volumeNumber(deliveryReceipt.getVolumeNumber())
                .isItNull(true)
                .build());

        if (CollUtil.isNotEmpty(outInReceipts)) {
            // 存在相同库位相同款的出入库单，更新出入库汇总的入库数量
            OutInReceipt outInReceipt = outInReceipts.get(0);
            outInReceipt.setInputQuantity(outInReceipt.getInputQuantity().add(allInQuantity));
            outInReceipt.setStockQuantity(outInReceipt.getStockQuantity().add(allInQuantity));
            outInReceiptBiz.updateById(outInReceipt);
        } else {

            // 新增出入库汇总
            OutInReceiptAddDto outInReceiptAddDto = new OutInReceiptAddDto();
            outInReceiptAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
            outInReceiptAddDto.setWarehouseId(modifyDto.getWarehouseId());
            outInReceiptAddDto.setWarehouseAreaId(modifyDto.getAreaId());
            outInReceiptAddDto.setWarehouseLocationId(modifyDto.getLocationId());
            outInReceiptAddDto.setInputQuantity(allInQuantity);
            outInReceiptAddDto.setOutQuantity(BigDecimal.ZERO);
            outInReceiptAddDto.setStockQuantity(allInQuantity);
            outInReceiptAddDto.setDyelot(deliveryReceipt.getDeliveryDyelot());
            outInReceiptAddDto.setArticleNo(deliveryReceipt.getArticleNo());
            outInReceiptAddDto.setColor(deliveryReceipt.getColor());
            outInReceiptAddDto.setWidth(deliveryReceipt.getWidth());
            outInReceiptAddDto.setGram(deliveryReceipt.getGram());
            outInReceiptAddDto.setUnit(deliveryReceipt.getUnit());
            outInReceiptAddDto.setMaterialType(deliveryReceipt.getMaterialType());
            outInReceiptAddDto.setModelCode(deliveryReceipt.getModelCode());
            outInReceiptAddDto.setCustomer(deliveryReceipt.getCustomer());
            outInReceiptAddDto.setStyleClassifyName(deliveryReceipt.getStyleClassifyName());
            outInReceiptAddDto.setVolumeNumber(deliveryReceipt.getVolumeNumber());
            outInReceiptBiz.add(outInReceiptAddDto);
        }
    }

    /**
     * 更新入库单
     *
     * @param modifyDto 修改数据
     * @param inReceipt 在收据中
     * @author lifuhao
     * @date 2024/11/13 16:14:25
     */
    private void updateInreceipt(InReceiptModifyDto modifyDto, InReceipt inReceipt) {
        inReceipt.setInStatus(InStatus.RECEIVED_STATUS.getCode());
        inReceipt.setBtnsStatus(BtnStatus.NO_AVAILABLE_STATUS.getCode());
        inReceipt.setInReceiptType(modifyDto.getInReceiptType());
        inReceipt.setWarehouseId(modifyDto.getWarehouseId());
        inReceipt.setAreaId(modifyDto.getAreaId());
        inReceipt.setLocationId(modifyDto.getLocationId());
        inReceipt.setInQuantity(modifyDto.getInQuantity());
        inReceipt.setFreeInQuantity(modifyDto.getFreeInQuantity());
        inReceipt.setInTime(LocalDateTime.now());
        inReceipt.setInUserId(LoginHelper.getUserId());
        inReceipt.setInUserName(LoginHelper.getUsername());
        inReceipt.setRemarks(modifyDto.getRemarks());
        biz.updateById(inReceipt);
    }

    /**
     * 是有效订单
     *
     * @param modifyDto       修改数据
     * @param inReceipt       在收据中
     * @param deliveryReceipt 交货收据
     * @param qualityReceipts 质量收据
     * @param allInQuantity   全部数量
     * @author lifuhao
     * @date 2024/09/02 15:01:16
     */
    private static void isValidOrder(InReceiptModifyDto modifyDto, InReceipt inReceipt, DeliveryReceipt deliveryReceipt, List<QualityReceipt> qualityReceipts, BigDecimal allInQuantity) {
        if (inReceipt == null) {
            throw new CheckedException("入库单不存在");
        }
        if (deliveryReceipt == null) {
            throw new CheckedException("收货单不存在");
        }
        if (modifyDto.getInQuantity() == null) {
            throw new CheckedException("入库数量不能为空");
        }
        // 如果是急单的就不需要检验
        if (!deliveryReceipt.getUrgentFlag()){
            // 查询检验单 是否是检验合格的
            if (CollUtil.isEmpty(qualityReceipts)) {
                throw new CheckedException("检验单不存在");
            }
            if (qualityReceipts.get(0).getChemicalQualityResult() == null || QualityResult.UNQUALIFIED_TYPE.getCode().equals(qualityReceipts.get(0).getChemicalQualityResult())) {
                throw new CheckedException("理化检验单未检验或不合格,不能入库");
            }
            if (qualityReceipts.get(0).getAppearanceQualityResult() == null || QualityResult.UNQUALIFIED_TYPE.getCode().equals(qualityReceipts.get(0).getAppearanceQualityResult())) {
                throw new CheckedException("外观检验单未检验或不合格,不能入库");
            }
        }
        if (deliveryReceipt.getDeliverySum().compareTo(allInQuantity) != 0) {
            throw new CheckedException("入库数量和免费入库数量合计不等于入库单总数量:" + deliveryReceipt.getDeliverySum());
        }
    }

    /**
     * 调用sap
     *
     * @param inReceipt       收到
     * @param deliveryReceipt 交货收据
     * @author lifuhao
     * @date 2024/07/01 14:50:11
     */
    private void callSap(List<InReceipt> inReceipt, List<DeliveryReceipt> deliveryReceipt) {

        Map<String, DeliveryReceipt> deliveryReceiptMap = new HashMap<>();
        List<String> procureCodeList = new ArrayList<>();
        List<Integer> batchCodeList = new ArrayList<>();
        if (CollUtil.isNotEmpty(deliveryReceipt)){
            deliveryReceiptMap = deliveryReceipt.stream().collect(Collectors.toMap(DeliveryReceipt::getId, Function.identity(), (k1, k2) -> k1));
            procureCodeList = deliveryReceipt.stream().map(DeliveryReceipt::getProcureCode).distinct().collect(Collectors.toList());
            batchCodeList = deliveryReceipt.stream().map(d -> Integer.parseInt(d.getProcureBatchCode())).distinct().collect(Collectors.toList());
        }


        List<PurchaseOrderDetailViewDto> purchaseOrderDetailViewDtos = purchaseOrderDetailClient.queryList(PurchaseOrderDetailQueryDto.builder().purchaseOrderNumberList(procureCodeList).rowNoList(batchCodeList).build());

        Map<String, List<PurchaseOrderDetailViewDto>> purchaseOrderDetailGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(purchaseOrderDetailViewDtos)){
             purchaseOrderDetailGroup = purchaseOrderDetailViewDtos.stream().collect(Collectors.groupingBy(p -> p.getPurchaseOrderNumber()+"-"+p.getRowNo(), Collectors.toList()));
        }


        List<ThirdSapPurchaseOrderReceiptDto> thirdSapPurchaseOrderReceiptDtoList = new ArrayList<>();
        for (InReceipt receipt : inReceipt) {
            ThirdSapPurchaseOrderReceiptDto thirdSapPurchaseOrderReceiptDto = ThirdSapPurchaseOrderReceiptDto.builder()
                    .mesNo(receipt.getInReceiptCode())
//                    .ebeln(eelp[0])
//                    .ebelp(eelp[1])
                    .name1("")
                    .maktx("")
                    .menge(receipt.getInQuantity().toString())
                    .werks(TenantEnum.CHANGTING.getCode())
                    .lgort("")
                    .bwart("")
                    .beizu("")
                    .budat("")
                    .bldat("")
                    .build();
            if (deliveryReceiptMap.containsKey(receipt.getDeliveryId())){
                DeliveryReceipt deliveryReceiptInfo = deliveryReceiptMap.get(receipt.getDeliveryId());
                thirdSapPurchaseOrderReceiptDto.setMesEbeln(deliveryReceiptInfo.getProcureCode());
                thirdSapPurchaseOrderReceiptDto.setMesEbelp(deliveryReceiptInfo.getProcureBatchCode());
                thirdSapPurchaseOrderReceiptDto.setLifnr(deliveryReceiptInfo.getCustomer());
                thirdSapPurchaseOrderReceiptDto.setMatnr(deliveryReceiptInfo.getMaterialCode());
                thirdSapPurchaseOrderReceiptDto.setMeins(deliveryReceiptInfo.getUnit());
                if (purchaseOrderDetailGroup.containsKey(deliveryReceiptInfo.getProcureCode())){

                    List<PurchaseOrderDetailViewDto> purchaseOrderDetailViewDtoList = purchaseOrderDetailGroup.get(deliveryReceiptInfo.getProcureCode()+"-"+deliveryReceiptInfo.getProcureBatchCode());
                    String[] eelp = new String[]{};
                    if (CollUtil.isNotEmpty(purchaseOrderDetailViewDtoList)) {
                        PurchaseOrderDetailViewDto purchaseOrderDetailViewDto = purchaseOrderDetailViewDtoList.get(0);
                        if (StrUtil.isNotBlank(purchaseOrderDetailViewDto.getEbelnEbelp())) {
                            String ebelnEbelp = purchaseOrderDetailViewDto.getEbelnEbelp();
                            eelp = ebelnEbelp.split(",");
                        }
                    }

                    thirdSapPurchaseOrderReceiptDto.setEbeln(eelp[0]);
                    thirdSapPurchaseOrderReceiptDto.setEbelp(eelp[1]);

                }
            }

            thirdSapPurchaseOrderReceiptDtoList.add(thirdSapPurchaseOrderReceiptDto);
        }
        try {
            thirdSapClient.pushSapPurchaseOrderReceipt(thirdSapPurchaseOrderReceiptDtoList);
        } catch (Exception e) {
            log.error("调用SAP接口失败", e);
        }

    }

    /**
     * 入库单取消
     *
     * @param id 入库单的唯一标识符
     * @return 是否成功取消入库单
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean cancelReceipt(String id) {
        if (StrUtil.isBlank(id)) {
            throw new CheckedException("入库单ID不能为空");
        }

        InReceipt inReceipt = biz.queryById(id);
        if (inReceipt == null) {
            throw new CheckedException("入库单不存在");
        }
        DeliveryReceipt deliveryReceipt = deliveryReceiptBiz.queryById(inReceipt.getDeliveryId());
        if (deliveryReceipt == null) {
            throw new CheckedException("收货单不存在");
        }

        List<OutReceipt> outReceipts = outReceiptBiz.queryList(OutReceiptQueryDto.builder()
                .materialCode(deliveryReceipt.getMaterialCode())
                .materialName(deliveryReceipt.getMaterialName())
                .modelCode(deliveryReceipt.getModelCode())
                .deliveryDyelot(deliveryReceipt.getDeliveryDyelot())
                .articleNo(deliveryReceipt.getArticleNo())
                .build());

        if (CollUtil.isNotEmpty(outReceipts)) {
            throw new CheckedException("存在出库单，不能取消");
        }

        List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto
                .builder()
                .areaId(inReceipt.getAreaId())
                .locationId(inReceipt.getLocationId())
                .warehouseId(inReceipt.getWarehouseId())
                .materialCode(deliveryReceipt.getMaterialCode())
                .materialName(deliveryReceipt.getMaterialName())
                .modelCode(deliveryReceipt.getModelCode())
                .deliveryDyelot(deliveryReceipt.getDeliveryDyelot())
                .articleNo(deliveryReceipt.getArticleNo())
                .build());

        if (CollUtil.isNotEmpty(stockReceipts)) {
            StockReceipt stockReceipt = stockReceipts.get(0);
            BigDecimal multiply = stockReceipt.getStockQuantity().subtract(deliveryReceipt.getDeliverySum());
            stockReceipt.setStockQuantity(multiply);
            stockReceiptBiz.updateById(stockReceipt);
        }

        List<OutInDetails> outInDetails = outInDetailsBiz.queryList(OutInDetailsQueryDto.builder()
                .warehouseLocationId(inReceipt.getLocationId())
                .inoutStatus(InOutStatus.IN_STATUS.getCode())
                .inoutReceiptType(inReceipt.getInReceiptType())
                .dyelot(deliveryReceipt.getDeliveryDyelot())
                .articleNo(deliveryReceipt.getArticleNo())
                .materialType(deliveryReceipt.getMaterialType())
                .modelCode(deliveryReceipt.getModelCode())
                .materialCode(deliveryReceipt.getMaterialCode())
                .materialName(deliveryReceipt.getMaterialName()).build());

        if (CollUtil.isNotEmpty(outInDetails)) {
            OutInDetails outInDetail = outInDetails.get(0);
            outInDetail.setOperationsQuantity(outInDetail.getOperationsQuantity().subtract(deliveryReceipt.getDeliverySum()));
            outInDetailsBiz.updateById(outInDetail);
        }


        List<OutInReceipt> outInReceipts = outInReceiptBiz.queryList(OutInReceiptQueryDto.builder()
                .warehouseLocationId(inReceipt.getLocationId())
                .dyelot(deliveryReceipt.getDeliveryDyelot())
                .articleNo(deliveryReceipt.getArticleNo())
                .modelCode(deliveryReceipt.getModelCode())
                .build());

        if (CollUtil.isNotEmpty(outInReceipts)) {
            // 存在相同库位相同款的出入库单，更新出入库汇总的入库数量
            OutInReceipt outInReceipt = outInReceipts.get(0);
            outInReceipt.setInputQuantity(outInReceipt.getInputQuantity().subtract(deliveryReceipt.getDeliverySum()));
            outInReceipt.setStockQuantity(outInReceipt.getStockQuantity().subtract(deliveryReceipt.getDeliverySum()));
            outInReceiptBiz.updateById(outInReceipt);
        }

        boolean update = biz.update(new UpdateWrapper<InReceipt>()
                .lambda()
                .set(InReceipt::getInStatus, InStatus.T0_BE_STORED_STATUS.getCode())
                .set(InReceipt::getBtnsStatus, BtnStatus.AVAILABLE_STATUS.getCode())
                .set(InReceipt::getWarehouseId, null)
                .set(InReceipt::getAreaId, null)
                .set(InReceipt::getLocationId, null)
                .set(InReceipt::getInQuantity, deliveryReceipt.getDeliverySum())
                .set(InReceipt::getFreeInQuantity, null)
                .set(InReceipt::getInTime, null)
                .set(InReceipt::getInUserId, null)
                .set(InReceipt::getInUserName, null)
                .set(InReceipt::getRemarks, null)
                .set(InReceipt::getUpdater, LoginHelper.getUserId())
                .set(InReceipt::getUpdateTime, LocalDateTime.now())
                .set(InReceipt::getUpdateName, LoginHelper.getUsername())
                .eq(InReceipt::getId, id)
        );

        return update;
    }

    /**
     * 确认批量入库
     *
     * @param modifyDtos 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/07/22 16:22:48
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean confirmBatchReceipt(List<InReceiptModifyDto> modifyDtos) {
        if (CollUtil.isEmpty(modifyDtos)) {
            throw new ServiceException("请选择需要入库的单据");
        }

        List<DeliveryReceipt> deliveryReceipts = new ArrayList<>();
        // 1.批量处理入库单
        batchInReceipt(modifyDtos,deliveryReceipts);

        List<InReceipt> inReceipts = InReceiptMapper.INSTANCE.addModifyDtoList2Entity(modifyDtos);
        biz.updateBatchById(inReceipts);
        // 2.采购订单入库 回传SAP
        if (Boolean.TRUE.equals(callFlag)) {
            callSap(inReceipts, deliveryReceipts);
        }

        return Boolean.TRUE;
    }

    /**
     * 方法前置组装
     * @param modifyDtos 包含要修改的入库单信息的列表
     * @return 返回参数映射
     */
    private void batchInReceipt(List<InReceiptModifyDto> modifyDtos,List<DeliveryReceipt> deliveryReceipts) {
        WarehouseLocation warehouseLocation = warehouseLocationBiz.queryById(modifyDtos.get(0).getLocationId());

        List<String> deliveryIdList = new ArrayList<>();
        List<String> inReceiptIdList = modifyDtos.stream().map(InReceiptModifyDto::getId).filter(StrUtil::isNotBlank).collect(Collectors.toList());

        // 查询入库单信息
        List<InReceipt> inReceiptList= new ArrayList<>();
        inReceiptList = getInReceiptList(inReceiptIdList, inReceiptList);

        // 查询收货单信息
        deliveryReceipts = getDeliveryReceipts(inReceiptList, deliveryReceipts);
        // 如果查到没有收货单信息，则认为是手持入库 用二维码id（发货明细id）查询收货单信息
        deliveryReceipts = getParapMapDeliveryReceipts(modifyDtos, inReceiptList, deliveryReceipts);

        // 收货单键值对
        Map<String, DeliveryReceipt> deliveryReceiptMap = new HashMap<>();
        if (CollUtil.isNotEmpty(deliveryReceipts)) {
            deliveryReceiptMap = deliveryReceipts.stream().collect(Collectors.toMap(DeliveryReceipt::getShippingOrderDetailsId, Function.identity()));
            deliveryIdList = deliveryReceipts.stream().map(DeliveryReceipt::getId).collect(Collectors.toList());
        }

        // 入库单键值对
        Map<String, InReceipt> inReceiptMap = new HashMap<>();
        if (CollUtil.isNotEmpty(inReceiptList)){
            inReceiptMap = inReceiptList.stream().collect(Collectors.toMap(InReceipt::getDeliveryId, Function.identity()));
        }else {
            inReceiptMap = getParapMapStringInReceiptMap(deliveryIdList, inReceiptMap);
        }

        // 校验入库单是否存在未检验或检验不合格
        Set<String> chemicalqualityCodeList = new HashSet<>();
        Set<String> appearancequalityCodeList = new HashSet<>();
        getParapMapAddCodeList(deliveryReceipts, chemicalqualityCodeList, appearancequalityCodeList);

        StringBuffer message = new StringBuffer();
        getParapMapSetMessage(chemicalqualityCodeList, message, appearancequalityCodeList);
        if (StrUtil.isNotBlank(message.toString())){
            throw new ServiceException(message.toString());
        }
        //批量修改入库信息
        confirmBatchReceiptBatchUpdate(modifyDtos, deliveryReceiptMap, inReceiptMap, warehouseLocation);
    }

    private static void getParapMapSetMessage(Set<String> chemicalqualityCodeList, StringBuffer message, Set<String> appearancequalityCodeList) {
        if (CollUtil.isNotEmpty(chemicalqualityCodeList)){
            message.append("入库单理化检验存在未检验或检验不合格，无法入库，请核验后再入库！检验单号为:");
            message.append(StrUtil.join(",", chemicalqualityCodeList));
            message.append(";");
        }
        if (CollUtil.isNotEmpty(appearancequalityCodeList)){
            message.append("入库单外观检验存在未检验或检验不合格，无法入库，请核验后再入库！检验单号为:");
            message.append(StrUtil.join(",", appearancequalityCodeList));
            message.append(";");
        }
    }

    private void getParapMapAddCodeList(List<DeliveryReceipt> deliveryReceipts, Set<String> chemicalqualityCodeList, Set<String> appearancequalityCodeList) {
        // 过滤出 非紧急的收货单才校验检验结果
        List<String> deliveryIdList = deliveryReceipts.stream().filter(d -> !d.getUrgentFlag()).map(DeliveryReceipt::getId).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(deliveryIdList)){
            List<QualityReceipt> qualityReceipts = qualityReceiptBiz.queryList(QualityReceiptQueryDto.builder().deliveryIdList(deliveryIdList).build());
            for (QualityReceipt qualityReceipt : qualityReceipts) {
                if (qualityReceipt.getChemicalQualityStatus() == null ||qualityReceipt.getChemicalQualityStatus() == QualityStatus.QUALITY_STATUS_NOT_OK.getCode()
                        || QualityResult.UNQUALIFIED_TYPE.getCode().equals(qualityReceipt.getChemicalQualityResult())) {
                    chemicalqualityCodeList.add(qualityReceipt.getQualityCode());
                }
                if (qualityReceipt.getAppearanceQualityStatus() == null ||qualityReceipt.getAppearanceQualityStatus() == QualityStatus.QUALITY_STATUS_NOT_OK.getCode()
                        || QualityResult.UNQUALIFIED_TYPE.getCode().equals(qualityReceipt.getAppearanceQualityResult())) {
                    appearancequalityCodeList.add(qualityReceipt.getQualityCode());
                }
            }
        }

    }

    private List<DeliveryReceipt> getParapMapDeliveryReceipts(List<InReceiptModifyDto> modifyDtos, List<InReceipt> inReceiptList, List<DeliveryReceipt> deliveryReceipts) {
        if (CollUtil.isEmpty(inReceiptList)) {
            List<String> shippingOrderDetailsIdList = modifyDtos.stream().map(InReceiptModifyDto::getShippingOrderDetailsId).collect(Collectors.toList());
            deliveryReceipts = deliveryReceiptBiz.queryList(DeliveryReceiptQueryDto.builder()
                    .shippingOrderDetailsIdList(shippingOrderDetailsIdList).build());
        }
        return deliveryReceipts;
    }

    private Map<String, InReceipt> getParapMapStringInReceiptMap(List<String> deliveryIdList, Map<String, InReceipt> inReceiptMap) {
        List<InReceipt> inReceipts = biz.queryList(InReceiptQueryDto.builder().deliveryIdList(deliveryIdList).build());
        if (CollUtil.isNotEmpty(inReceipts)) {
            inReceiptMap = inReceipts.stream().collect(Collectors.toMap(InReceipt::getDeliveryId, Function.identity()));
        }
        return inReceiptMap;
    }

    private List<InReceipt> getInReceiptList(List<String> inReceiptIdList, List<InReceipt> inReceiptList) {
        if (CollUtil.isNotEmpty(inReceiptIdList)){
            inReceiptList = biz.queryList(InReceiptQueryDto.builder()
                    .idList(inReceiptIdList).build());
        }
        return inReceiptList;
    }

    private List<DeliveryReceipt> getDeliveryReceipts(List<InReceipt> inReceiptList, List<DeliveryReceipt> deliveryReceipts) {
        if (CollUtil.isNotEmpty(inReceiptList)){
            List<String> deliveryList = inReceiptList.stream().map(InReceipt::getDeliveryId).distinct().collect(Collectors.toList());
            deliveryReceipts = deliveryReceiptBiz.queryList(DeliveryReceiptQueryDto.builder()
                    .idList(deliveryList).build());
        }
        return deliveryReceipts;
    }

    /**
     * 批量修改入库信息
     * @param modifyDtos
     * @param finalDeliveryReceiptMap
     * @param finalInReceiptMap
     * @param warehouseLocation
     */
    private void confirmBatchReceiptBatchUpdate(List<InReceiptModifyDto> modifyDtos, Map<String, DeliveryReceipt> finalDeliveryReceiptMap, Map<String, InReceipt> finalInReceiptMap, WarehouseLocation warehouseLocation) {
        modifyDtos.forEach(modifyDto -> {
            modifyDto.setInStatus(InStatus.RECEIVED_STATUS.getCode());
            modifyDto.setBtnsStatus(BtnStatus.NO_AVAILABLE_STATUS.getCode());
            modifyDto.setInReceiptType(modifyDto.getInReceiptType());
            modifyDto.setInTime(LocalDateTime.now());
            modifyDto.setInUserId(LoginHelper.getUserId());
            modifyDto.setInUserName(LoginHelper.getUsername());

            BigDecimal allInQuantity = BigDecimal.ZERO;
            if (modifyDto.getFreeInQuantity() == null) {
                allInQuantity = allInQuantity.add(modifyDto.getInQuantity().add(BigDecimal.ZERO));
            } else {
                allInQuantity = allInQuantity.add(modifyDto.getInQuantity().add(modifyDto.getFreeInQuantity()));
            }
            if (finalDeliveryReceiptMap.containsKey(modifyDto.getShippingOrderDetailsId())) {
                DeliveryReceipt deliveryReceipt = finalDeliveryReceiptMap.get(modifyDto.getShippingOrderDetailsId());

                StockDetailsReceiptAddDto s = new StockDetailsReceiptAddDto();
                if (finalInReceiptMap.containsKey(deliveryReceipt.getId())) {
                    InReceipt inReceipt = finalInReceiptMap.get(deliveryReceipt.getId());

                    if (deliveryReceipt.getDeliverySum().compareTo(allInQuantity) != 0) {
                        throw new CheckedException("卷号:" + deliveryReceipt.getVolumeNumber() + "【入库数量和免费入库数量合计不等于入库单总数量】:" + deliveryReceipt.getDeliverySum());
                    }
                    modifyDto.setId(inReceipt.getId());

                    // 保存库存明细 更新/新增 库存主表
                    StockDetailsReceipt stockDetailsReceipt = updateOrAddStockDetailsReceipt(modifyDto, inReceipt, allInQuantity, deliveryReceipt, warehouseLocation);

                    // 更新/新增出入库库存明细
                    updateOrAddOutInDetails(modifyDto, allInQuantity, deliveryReceipt, stockDetailsReceipt);

                    // 更新/新增出入库汇总
                    updateOrAddOutInReceipt(modifyDto, allInQuantity, deliveryReceipt);

                }
            }
        });
    }
}
