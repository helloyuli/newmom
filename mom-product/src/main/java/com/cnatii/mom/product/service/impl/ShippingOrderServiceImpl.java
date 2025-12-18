package com.cnatii.mom.product.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.data.client.DataCustomerClient;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.product.ShippingOrderStatusEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.ShippingOrderAddDto;
import com.cnatii.mom.common.product.dto.add.ShippingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.query.ProcurementOrderQueryDto;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.ProcurementOrderBiz;
import com.cnatii.mom.product.biz.PurchaseOrderDetailBiz;
import com.cnatii.mom.product.biz.ShippingOrderBiz;
import com.cnatii.mom.product.biz.ShippingOrderDetailsBiz;
import com.cnatii.mom.product.entity.ProcurementOrder;
import com.cnatii.mom.product.entity.PurchaseOrderDetail;
import com.cnatii.mom.product.entity.ShippingOrder;
import com.cnatii.mom.product.entity.ShippingOrderDetails;
import com.cnatii.mom.product.mapper.ShippingOrderDetailsMapper;
import com.cnatii.mom.product.service.PurchaseOrderDetailService;
import com.cnatii.mom.product.service.ShippingOrderService;
import com.cnatii.mom.product.vo.input.ShippingOrderDetailsExcelPutNewVo;
import com.cnatii.mom.product.vo.input.ShippingOrderDetailsExcelPutVo;
import com.cnatii.mom.product.vo.output.ShippingOrderExportVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.cnatii.mom.common.mybatis.core.mapper.BaseMapperPlus.log;

/**
 * <p>
 * 发货单主表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@Service
public class ShippingOrderServiceImpl implements ShippingOrderService {

    @Resource
    private  ShippingOrderBiz biz;

    @Resource
    private  ShippingOrderDetailsBiz shippingOrderDetailsBiz;

    @Resource
    private  DataCustomerClient dataCustomerClient;

    @Resource
    private  PurchaseOrderDetailBiz purchaseOrderDetailBiz;

    @Resource
    private PurchaseOrderDetailService purchaseOrderDetailService;

    @Resource
    private ProcurementOrderBiz procurementOrderBiz;

    private final String FH_PREFIX = "FH";

    private final String GD_PREFIX = "CD";



    /**
     * 发货单通过Excel表格批量导入
     *
     * @param file
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public RestResult<String> importExcel(MultipartFile file) {
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<ShippingOrderDetailsExcelPutVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, ShippingOrderDetailsExcelPutVo.class, params);
        } catch (Exception e) {
            log.error("发货单导入失败：" + e.getMessage());
            return RestResult.fail("发货单导入Excel出错");
        }
        if (CollUtil.isEmpty(importList)){
            return null;
        }
        importList = importList.stream().filter(i -> i.getOrderNumber() != null).collect(Collectors.toList());
        saveImportData(importList);
        return RestResult.success("导入成功");
    }

    /**
     * 新增发货单信息
     *
     * @param shippingOrderDetailsAddDtos 装运订单详细信息添加数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/01/09 14:15:49
     */
    @Override
    public RestResult<String> addShippingOrder(List<ShippingOrderDetailsAddDto> shippingOrderDetailsAddDtos) {
        if (CollUtil.isEmpty(shippingOrderDetailsAddDtos)){
            return RestResult.error("数据为空 请检查！");
        }

        List<DataCustomerViewDto> appIdCustomerList = dataCustomerClient.queryList(DataCustomerQueryDto.builder().appId(shippingOrderDetailsAddDtos.get(0).getAppId()).build());
        List<String> customerNameList = shippingOrderDetailsAddDtos.stream().map(ShippingOrderDetailsAddDto::getCustomerName).distinct().toList();
        if (CollUtil.isNotEmpty(customerNameList)){
            List<String> simpleNameList = customerNameList.stream().filter(i -> !i.equals(appIdCustomerList.get(0).getSimpleName())).toList();
            if (CollUtil.isNotEmpty(simpleNameList)){
                return RestResult.error("appId维护的供应商要和上传的供应商一致，请检查！");
            }
        }

        List<DataCustomerViewDto> dataCustomerViewDtos = dataCustomerClient.queryList(DataCustomerQueryDto.builder().build());
        Map<String, List<DataCustomerViewDto>> dataCustomerMap = dataCustomerViewDtos.stream().filter(i -> StrUtil.isNotBlank(i.getSimpleName())).collect(Collectors.groupingBy(DataCustomerViewDto::getSimpleName));
        // 供应商简称列表
        List<String> simpleNameList = dataCustomerViewDtos.stream().map(DataCustomerViewDto::getName).distinct().collect(Collectors.toList());

        // 统一校验处理
        List<String> essageList = new ArrayList<>();
        List<ShippingOrderDetailsExcelPutVo> importList = new ArrayList<>();
        for (ShippingOrderDetailsAddDto shippingOrderDetailsAddDto : shippingOrderDetailsAddDtos) {
            ShippingOrderDetailsExcelPutVo s = new ShippingOrderDetailsExcelPutVo();
            BeanUtils.copyProperties(shippingOrderDetailsAddDto, s);
            importList.add(s);
        }
        unifiedVerification(importList, new ArrayList<>(), essageList, simpleNameList);
        if (CollUtil.isNotEmpty(essageList)) {
            return RestResult.error(String.join(",", essageList) + ",请检查");
        }

        // 校验订单编号是否存在
        List<String> orderNumberList = shippingOrderDetailsAddDtos.stream().map(ShippingOrderDetailsAddDto::getOrderNumber).distinct().toList();
        List<PurchaseOrderDetail> purchaseOrderDetails = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder().purchaseOrderNumberList(orderNumberList).build());
        if (CollUtil.isNotEmpty(purchaseOrderDetails)) {
            List<String> numberList = purchaseOrderDetails.stream().map(PurchaseOrderDetail::getPurchaseOrderNumber).distinct().toList();
            List<String> nullPurchaseOrderNumberList = orderNumberList.stream().filter(i -> !numberList.contains(i)).toList();
            if (CollUtil.isNotEmpty(nullPurchaseOrderNumberList)) {
                return RestResult.error("订单编号不存在：" + CollUtil.join(nullPurchaseOrderNumberList, ","));
            }
        }

        List<ShippingOrderAddDto> shippingOrderAddDtos = new ArrayList<>();
        List<ShippingOrderDetailsAddDto> shippingOrderDetailsAddDtoList = new ArrayList<>();
        // 按照供应商分组
        Map<String, List<ShippingOrderDetailsAddDto>> supplierMap = shippingOrderDetailsAddDtos.stream().filter(i -> StrUtil.isNotBlank(i.getCustomerName()))
                .collect(Collectors.groupingBy(ShippingOrderDetailsAddDto::getCustomerName));
        supplierMap.forEach((k, v) -> {

            // 合计发货数量
            BigDecimal productQuantity = v.stream()
                    .filter(shippingOrderDetailsExcelPutVo -> shippingOrderDetailsExcelPutVo.getPurchaseQuantity() != null)
                    .map(shippingOrderDetailsExcelPutVo -> shippingOrderDetailsExcelPutVo.getPurchaseQuantity())
                    .reduce(BigDecimal::add)
                    .orElse(BigDecimal.ZERO);

            ShippingOrderAddDto shippingOrderAddDto = ShippingOrderAddDto
                    .builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .shippingOrderNumber(getShippingOrderNumber(FH_PREFIX))
                    .materialQuantity(productQuantity)
                    .tenantId(TenantEnum.CHANGTING.getCode())
                    .customer(k)
                    .shippingOrderStatus(ShippingOrderStatusEnum.TO_BE_SHIPPED.getCode())
                    .customerId(dataCustomerMap.containsKey(k) ? dataCustomerMap.get(k).get(0).getId() : "")
                    .createName(v.get(0).getCreateName())
                    .updateName(v.get(0).getUpdateName())
                    .build();
            shippingOrderAddDtos.add(shippingOrderAddDto);

            // 采购明细信息新增处理
            for (ShippingOrderDetailsAddDto shippingOrderDetailsAddDto : v) {
                shippingOrderDetailsAddDto.setShippingOrderId(shippingOrderAddDto.getId());
                shippingOrderDetailsAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
                shippingOrderDetailsAddDto.setShippingOrderNumber(shippingOrderAddDto.getShippingOrderNumber());
                shippingOrderDetailsAddDto.setDeliveryStatus(2);
                if (StrUtil.isBlank(shippingOrderDetailsAddDto.getOrderNumber())) {
                    shippingOrderDetailsAddDto.setOrderNumber(getShippingOrderNumber(GD_PREFIX));
                }
            }
            shippingOrderDetailsAddDtoList.addAll(v);
        });

        if (CollUtil.isNotEmpty(shippingOrderAddDtos)) {
            biz.batchAdd(shippingOrderAddDtos);
        }
        if (CollUtil.isNotEmpty(shippingOrderDetailsAddDtoList)) {
            shippingOrderDetailsBiz.batchAdd(shippingOrderDetailsAddDtoList);
        }
        return RestResult.success("回传成功,发货单号:{"+CollUtil.join(shippingOrderAddDtos.stream().map(ShippingOrderAddDto::getShippingOrderNumber).collect(Collectors.toList()),",")+"}");
    }

    /**
     * 批量导出
     * @param shippingOrderQueryDto
     * @param response
     */
    @Override
    public void export(ShippingOrderQueryDto shippingOrderQueryDto, HttpServletResponse response) {
        List<DataCustomerViewDto> dataCustomerViewDtos = dataCustomerClient.queryList(DataCustomerQueryDto.builder().relatedAccounts(LoginHelper.getUserId()).build());

        if(CollUtil.isEmpty(dataCustomerViewDtos)){
            throw new CheckedException("无数据导出");
        }
        List<String> customerIdList = dataCustomerViewDtos.stream().map(DataCustomerViewDto::getId).distinct().collect(Collectors.toList());
        List<ShippingOrder> entityList = biz.queryList(shippingOrderQueryDto.setCustomerIdList(customerIdList));
        if (CollUtil.isEmpty(entityList)) {
            throw new CheckedException("无数据导出");
        }

        List<ShippingOrderExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (ShippingOrder shippingOrder : entityList) {

            ShippingOrderExportVo shippingOrderExportVo = ShippingOrderExportVo
                    .builder()
                    .shippingOrderNumber(shippingOrder.getShippingOrderNumber())
                    .materialQuantity(shippingOrder.getMaterialQuantity())
                    .shippingOrderStatusName(ShippingOrderStatusEnum.getNameByCode(shippingOrder.getShippingOrderStatus()))
                    .customer(shippingOrder.getCustomer())
                    .createTime(shippingOrder.getCreateTime())
                    .createName(shippingOrder.getCreateName())
                    .updateTime(shippingOrder.getUpdateTime())
                    .updateName(shippingOrder.getUpdateName())
                    .build();

            list.add(shippingOrderExportVo);

        }
        //导出数据
        ExcelUtil.exportExcel(list, "采购发货信息导出", ShippingOrderExportVo.class, response);
    }


    /**
     * 采购发货单 查询 分页
     * @param queryShippingOrderDto
     * @return
     */
    @Override
    public PageInfo<ShippingOrderViewDto> queryShippingOrderPage(ShippingOrderQueryDto queryShippingOrderDto) {

        //获取查询日期区间
        if (CollUtil.isNotEmpty(queryShippingOrderDto.getCreateTimeList())) {
            List<String> dayDates = queryShippingOrderDto.getCreateTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0).toString()).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1).toString()).atStartOfDay();
            queryShippingOrderDto.setStartCreateTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryShippingOrderDto.setEndCreateTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }
        List<DataCustomerViewDto> dataCustomerViewDtos = dataCustomerClient.queryList(DataCustomerQueryDto.builder().relatedAccounts(LoginHelper.getUserId()).build());

        if(CollUtil.isEmpty(dataCustomerViewDtos)){
            return null;
        }
        List<String> customerIdList = dataCustomerViewDtos.stream().map(DataCustomerViewDto::getId).distinct().collect(Collectors.toList());
        PageInfo<ShippingOrderViewDto> shippingOrderViewDtoPageInfo = biz.queryShippingOrderPage(queryShippingOrderDto.setCustomerIdList(customerIdList).setDelFlag(Boolean.FALSE));

        if (shippingOrderViewDtoPageInfo == null){
            return null;
        }
        shippingOrderViewDtoPageInfo.getList().forEach(shippingOrderViewDto -> {
            shippingOrderViewDto.setShippingOrderStatusName(ShippingOrderStatusEnum.getNameByCode(shippingOrderViewDto.getShippingOrderStatus()));

        });


        return shippingOrderViewDtoPageInfo;
    }

    /**
     * 按id查询
     *
     * @param id 身份证件
     * @return {@link ShippingOrderViewDto }
     * @author lifuhao
     * @date 2024/05/28 10:44:05
     */
    @Override
    public ShippingOrderViewDto queryById(String id) {
        PageInfo<ShippingOrderViewDto> shippingOrderViewDtoPageInfo = biz.queryShippingOrderPage(ShippingOrderQueryDto.builder().id(id).build());
        if (shippingOrderViewDtoPageInfo == null){
            return null;
        }

        ShippingOrderViewDto shippingOrderViewDto = shippingOrderViewDtoPageInfo
                .getList()
                .get(0);
        shippingOrderViewDto.setShippingOrderStatusName(ShippingOrderStatusEnum.getNameByCode(shippingOrderViewDto.getShippingOrderStatus()));


        return shippingOrderViewDto;
    }

    /**
     * 导入excel提示
     *
     * @param file 文件
     * @return {@link RestResult }<{@link ? }>
     * @author lifuhao
     * @date 2024/08/05 14:43:11
     */
    @Override
    public RestResult<ObjectNode> importExcelPrompt(MultipartFile file) {
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<ShippingOrderDetailsExcelPutVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, ShippingOrderDetailsExcelPutVo.class, params);
        } catch (Exception e) {
            log.error("发货单导入失败：" + e.getMessage());
            return RestResult.fail("发货单导入Excel出错");
        }
        if (CollUtil.isEmpty(importList)){
            return null;
        }
        return RestResult.success(excelPrompt(importList));
    }

    /**
     * 根据条件自动匹配导入生成发货信息
     *
     * @param file 文件
     * @return {@link RestResult }<{@link ObjectNode }>
     * @author lifuhao
     * @date 2024/11/13 10:00:03
     */
    @Override
    public RestResult<String> autoImportExcelPrompt(MultipartFile file) {
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<ShippingOrderDetailsExcelPutNewVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, ShippingOrderDetailsExcelPutNewVo.class, params);
        } catch (Exception e) {
            log.error("发货单导入失败：" + e.getMessage());
            return RestResult.fail("发货单导入Excel出错");
        }
        if (CollUtil.isEmpty(importList)) {
            return RestResult.fail("数据为空");
        }

        if (saveAutoImportDataNew(importList)){
            return RestResult.fail("没有找到对应的采购订单，请检查");
        }

        return RestResult.success("导入成功");

    }

    /**
     * 保存新 自动导入数据
     *
     * @param importList 进口清单
     * @return boolean
     * @author lifuhao
     * @date 2024/11/13 11:23:10
     */
    private boolean saveAutoImportDataNew(List<ShippingOrderDetailsExcelPutNewVo> importList) {
        // 按货号+物料+缸号+数量进行排序
        importList.sort(Comparator.comparing(ShippingOrderDetailsExcelPutNewVo::getArticleNo)
                .thenComparing(ShippingOrderDetailsExcelPutNewVo::getMaterialCode)
                .thenComparing(ShippingOrderDetailsExcelPutNewVo::getDeliveryDyelot)
                .thenComparing(ShippingOrderDetailsExcelPutNewVo::getShipmentQuantity));

        List<String> articleNoList = importList.stream().map(ShippingOrderDetailsExcelPutNewVo::getArticleNo).distinct().collect(Collectors.toList());
        List<String> materialCodeList = importList.stream().map(ShippingOrderDetailsExcelPutNewVo::getMaterialCode).distinct().collect(Collectors.toList());


        // 按照物料号+货号 分组 可能有多个缸号 多个卷号
        Map<String, List<ShippingOrderDetailsExcelPutNewVo>> excelPutNewVoMap = importList.stream().collect(Collectors.groupingBy(g -> g.getArticleNo() + "-" + g.getMaterialCode()));


        // 根据用户导入的货号+物料号，循环匹配采购订单 并自动生成发货单
        List<PurchaseOrderDetailViewDto> purchaseOrderDetailList = purchaseOrderDetailService.queryList(PurchaseOrderDetailQueryDto.builder().articleNoList(articleNoList).materialNoList(materialCodeList).build());
        if (CollUtil.isEmpty(purchaseOrderDetailList)) {
            return true;
        }

        List<ShippingOrderDetailsExcelPutVo> excelPutVoList = new ArrayList<>();
        for (PurchaseOrderDetailViewDto purchaseOrderDetail : purchaseOrderDetailList) {
            String keyStr = purchaseOrderDetail.getArticleNo() + "-" + purchaseOrderDetail.getMaterialNo();
            if (excelPutNewVoMap.containsKey(keyStr)) {
                List<ShippingOrderDetailsExcelPutNewVo> shippingOrderDetailsExcelPutNewVos = excelPutNewVoMap.get(keyStr);

                // 在按照缸号分组 同缸下有多个卷号
                Map<String, List<ShippingOrderDetailsExcelPutNewVo>> deliveryDyelotMap = shippingOrderDetailsExcelPutNewVos.stream().collect(Collectors.groupingBy(s -> s.getDeliveryDyelot(), Collectors.toList()));

                deliveryDyelotMap.forEach((dyelot, deliveryDyelotList) -> {
                    deliveryDyelotList.forEach(deliveryDyelot -> {
                        ShippingOrderDetailsExcelPutVo excelPutVo = new ShippingOrderDetailsExcelPutVo();
                        BeanUtils.copyProperties(purchaseOrderDetail, excelPutVo);
                        excelPutVo.setOrderNumber(purchaseOrderDetail.getPurchaseOrderNumber());
                        excelPutVo.setOrderDetailRowNo(purchaseOrderDetail.getRowNo());
                        excelPutVo.setCustomerName(purchaseOrderDetail.getMaterialsFactory());
                        excelPutVo.setPurchaseQuantity(purchaseOrderDetail.getOrderConverNumber());
                        excelPutVo.setMaterialCode(purchaseOrderDetail.getMaterialNo());
                        excelPutVo.setColor(purchaseOrderDetail.getColorPart());
                        excelPutVo.setMaterialRateOk(String.valueOf(purchaseOrderDetail.getTureRate()));
                        excelPutVo.setShipmentQuantity(deliveryDyelot.getShipmentQuantity());
                        excelPutVo.setDeliveryDyelot(deliveryDyelot.getDeliveryDyelot());
                        excelPutVo.setVolumeNumber(deliveryDyelot.getVolumeNumber());
                        excelPutVoList.add(excelPutVo);
                    });
                });
            }
        }

        List<ShippingOrderDetailsAddDto> addShippingOrderDetailsDtoList = new ArrayList<>();
        // 按照供应商分组 生成发货单主表和明细表
        Map<String, List<ShippingOrderDetailsExcelPutVo>> custormerMap = excelPutVoList.stream().collect(Collectors.groupingBy(ShippingOrderDetailsExcelPutVo::getCustomerName));
        custormerMap.forEach((customerName, voList) -> {
            List<DataCustomerViewDto> customers = dataCustomerClient.queryList(DataCustomerQueryDto.builder().name(customerName).build());

            // 合计发货数量
            BigDecimal productQuantity = voList.stream()
                    .filter(shippingOrderDetailsExcelPutVo -> shippingOrderDetailsExcelPutVo.getShipmentQuantity() != null)
                    .map(shippingOrderDetailsExcelPutVo -> shippingOrderDetailsExcelPutVo.getShipmentQuantity())
                    .reduce(BigDecimal::add)
                    .orElse(BigDecimal.ZERO);

            ShippingOrderAddDto shippingOrderAddDto = ShippingOrderAddDto
                    .builder()
                    .shippingOrderNumber(getShippingOrderNumber(FH_PREFIX))
                    .materialQuantity(productQuantity)
                    .tenantId(TenantEnum.CHANGTING.getCode())
                    .customer(customerName)
                    .shippingOrderStatus(ShippingOrderStatusEnum.TO_BE_SHIPPED.getCode())
                    .customerId(customers.get(0).getId())
                    .build();

            // 采购订单数据新增处理
            String shippingOrderId = biz.addShippingOrderId(shippingOrderAddDto);

            for (ShippingOrderDetailsExcelPutVo shippingOrderDetailsExcelPutVo : voList) {
                shippingOrderDetailsExcelPutVo.setPurchaseQuantity(shippingOrderDetailsExcelPutVo.getShipmentQuantity());
            }

            // 采购明细信息新增处理
            List<ShippingOrderDetailsAddDto> shippingOrderDetailsAddDtoList = ShippingOrderDetailsMapper.INSTANCE.addDtoExcelList2Entity(voList);
            for (ShippingOrderDetailsAddDto shippingOrderDetailsAddDto : shippingOrderDetailsAddDtoList) {
                shippingOrderDetailsAddDto.setShippingOrderId(shippingOrderId);
                shippingOrderDetailsAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
                shippingOrderDetailsAddDto.setShippingOrderNumber(shippingOrderAddDto.getShippingOrderNumber());
                shippingOrderDetailsAddDto.setDeliveryDyelot(shippingOrderDetailsAddDto.getDeliveryDyelot());
                shippingOrderDetailsAddDto.setVolumeNumber(shippingOrderDetailsAddDto.getVolumeNumber());
                shippingOrderDetailsAddDto.setDeliveryStatus(2);
                if (StrUtil.isBlank(shippingOrderDetailsAddDto.getOrderNumber())) {
                    shippingOrderDetailsAddDto.setOrderNumber(getShippingOrderNumber(GD_PREFIX));
                }
            }
            addShippingOrderDetailsDtoList.addAll(shippingOrderDetailsAddDtoList);

        });
        shippingOrderDetailsBiz.batchAdd(addShippingOrderDetailsDtoList);
        return false;
    }

    /**
     * 批量导入发货单详细信息到Excel
     *
     * @param importList 待导入的发货单详细信息列表
     * @return 返回导入提示信息的列表
     */
    private ObjectNode excelPrompt(List<ShippingOrderDetailsExcelPutVo> importList) {

        List<String> infoList = new ArrayList<>();

        List<String> orderNumberList = importList.stream().map(ShippingOrderDetailsExcelPutVo::getOrderNumber).collect(Collectors.toList());

        List<PurchaseOrderDetail> purchaseOrderDetailList = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder().purchaseOrderNumberList(orderNumberList).build());
        Map<String, List<PurchaseOrderDetail>> purchaseOrderDetailMap = purchaseOrderDetailList.stream().collect(Collectors.groupingBy(p -> p.getPurchaseOrderNumber()+"-"+p.getRowNo(), Collectors.toList()));

        Map<String, List<ShippingOrderDetailsExcelPutVo>> shippingOrderDetailsMap = importList.stream().collect(Collectors.groupingBy(s -> s.getOrderNumber()+"-"+s.getOrderDetailRowNo(), Collectors.toList()));
        shippingOrderDetailsMap.forEach((orderNumber, shippingOrderDetailsExcelPutVoList) -> {
            if (purchaseOrderDetailMap.containsKey(orderNumber)){
                List<PurchaseOrderDetail> purchaseOrderDetails = purchaseOrderDetailMap.get(orderNumber);
                BigDecimal orverTotalQuantity = purchaseOrderDetails.stream().filter(p -> p.getOrderConverNumber() != null)
                        .map(PurchaseOrderDetail::getOrderConverNumber)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);

                BigDecimal purchaseTotalQuantity = shippingOrderDetailsExcelPutVoList.stream().filter(p -> p.getPurchaseQuantity() != null)
                        .map(ShippingOrderDetailsExcelPutVo::getPurchaseQuantity)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);

                if (orverTotalQuantity.compareTo(purchaseTotalQuantity)<0){
                    infoList.add("采购订单号-行号：" + orderNumber + ",导入的数量为:"+purchaseTotalQuantity+"实际订单数量为:"+orverTotalQuantity.stripTrailingZeros().toPlainString());
                }

            }
        });

        ObjectNode returnNode = JsonUtils.createJson();
        if (CollUtil.isNotEmpty(infoList)){
            returnNode.putPOJO("promptStatus",Boolean.TRUE);
            returnNode.putPOJO("prompt",infoList);
            returnNode.putPOJO("status","1");
        }else {
            returnNode.putPOJO("promptStatus",Boolean.FALSE);
            returnNode.putPOJO("prompt",null);
            returnNode.putPOJO("status","1");
        }

        return returnNode;
    }


    /**
     * 发货单导入数据处理
     *
     * @param importList
     */

    private void saveImportData(List<ShippingOrderDetailsExcelPutVo> importList) {
        List<String> checkedField = new ArrayList<>();

        List<DataCustomerViewDto> dataCustomerViewDtos = dataCustomerClient.queryList(DataCustomerQueryDto.builder().likeRelatedAccounts(LoginHelper.getUserId()).build());

        // 供应商简称列表
        List<String> simpleNameList = dataCustomerViewDtos.stream().map(DataCustomerViewDto::getSimpleName).distinct().collect(Collectors.toList());

        if (CollUtil.isEmpty(simpleNameList)) {
            throw new ServiceException("当前用户未绑定供应商，请先绑定供应商再导入发货单");
        }

        // 供应商名称集合
        List<String> customerNames = importList
                .stream()
                .map(shippingOrderDetailsExcelPutVo -> shippingOrderDetailsExcelPutVo.getCustomerName().trim())
                .distinct()
                .collect(Collectors.toList());

        if (customerNames.size() > 1) {
            throw new ServiceException("导入数据中，存在多个供应商名称，请检查");
        }

        List<DataCustomerViewDto> customers = dataCustomerClient.queryList(DataCustomerQueryDto.builder().simpleName(customerNames.get(0)).build());

        if (CollUtil.isEmpty(customers)) {
            throw new ServiceException("导入数据中，没有找到对应的客商档案信息，请检查");
        }


        // 统一校验处理
        List<String> messageList = new ArrayList<>();
        unifiedVerification(importList, checkedField,messageList,simpleNameList);
        if (CollUtil.isNotEmpty(checkedField)) {
            throw new CheckedException(String.join(",", checkedField) + ",请补齐数据");
        }

        // 合计发货数量
        BigDecimal productQuantity = importList.stream()
                .filter(shippingOrderDetailsExcelPutVo -> shippingOrderDetailsExcelPutVo.getShipmentQuantity() != null)
                .map(shippingOrderDetailsExcelPutVo -> shippingOrderDetailsExcelPutVo.getShipmentQuantity())
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);

        ShippingOrderAddDto shippingOrderAddDto = ShippingOrderAddDto
                .builder()
                .shippingOrderNumber(getShippingOrderNumber(FH_PREFIX))
                .materialQuantity(productQuantity)
                .tenantId(TenantEnum.CHANGTING.getCode())
                .customer(customerNames.get(0))
                .shippingOrderStatus(ShippingOrderStatusEnum.TO_BE_SHIPPED.getCode())
                .customerId(customers.get(0).getId())
                .build();
        // 采购订单数据新增处理
        String shippingOrderId = biz.addShippingOrderId(shippingOrderAddDto);

        for (ShippingOrderDetailsExcelPutVo shippingOrderDetailsExcelPutVo : importList) {
            shippingOrderDetailsExcelPutVo.setPurchaseQuantity(shippingOrderDetailsExcelPutVo.getShipmentQuantity());
        }

        // 采购明细信息新增处理
        List<ShippingOrderDetailsAddDto> addShippingOrderDetailsDtoList = ShippingOrderDetailsMapper.INSTANCE.addDtoExcelList2Entity(importList);
        for (ShippingOrderDetailsAddDto shippingOrderDetailsAddDto : addShippingOrderDetailsDtoList) {
            shippingOrderDetailsAddDto.setShippingOrderId(shippingOrderId);
            shippingOrderDetailsAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
            shippingOrderDetailsAddDto.setShippingOrderNumber(shippingOrderAddDto.getShippingOrderNumber());
            shippingOrderDetailsAddDto.setDeliveryDyelot(shippingOrderDetailsAddDto.getDeliveryDyelot());
            shippingOrderDetailsAddDto.setVolumeNumber(shippingOrderDetailsAddDto.getVolumeNumber());
            shippingOrderDetailsAddDto.setDeliveryStatus(2);
            if (StrUtil.isBlank(shippingOrderDetailsAddDto.getOrderNumber())){
                shippingOrderDetailsAddDto.setOrderNumber(getShippingOrderNumber(GD_PREFIX));
            }
        }
        shippingOrderDetailsBiz.batchAdd(addShippingOrderDetailsDtoList);

    }

    /**
     * 统一验证
     *
     * @param importList     进口清单
     * @param checkedField   已勾选字段
     * @param simpleNameList 简单名称列表
     * @author lifuhao
     * @date 2024/08/30 14:30:11
     */
    private void unifiedVerification(List<ShippingOrderDetailsExcelPutVo> importList, List<String> checkedField,List<String> essageList,List<String> simpleNameList) {
        // 订单编号集合
        List<String> orderNumbers = importList
                .stream()
                .map(shippingOrderDetailsExcelPutVo -> shippingOrderDetailsExcelPutVo.getOrderNumber())
                .distinct()
                .collect(Collectors.toList());
        Map<String, List<PurchaseOrderDetail>> purchaseOrderDetailMap = new HashMap<>();
        List<PurchaseOrderDetail> purchaseOrderDetails = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder().purchaseOrderNumberList(orderNumbers).build());
        if (CollUtil.isNotEmpty(purchaseOrderDetails)) {
            purchaseOrderDetailMap = purchaseOrderDetails.stream().filter(p -> p.getPurchaseOrderNumber() != null).collect(Collectors.groupingBy(p -> p.getPurchaseOrderNumber()+"-"+p.getRowNo()));
        }

        List<ShippingOrderDetails> shippingOrders = shippingOrderDetailsBiz.queryList(ShippingOrderDetailsQueryDto.builder().orderNumberList(orderNumbers).build());
        Map<String, List<ShippingOrderDetails>> shippingOrderDetailsMap = new HashMap<>();
        if (CollUtil.isNotEmpty(shippingOrders)){
            shippingOrderDetailsMap = shippingOrders.stream().collect(Collectors.groupingBy(ShippingOrderDetails::getOrderNumber));
        }

        List<String> procurementOrderIdList = purchaseOrderDetails.stream().map(PurchaseOrderDetail::getProcurementOrderId).distinct().toList();
        Map<String, ProcurementOrder> orderMap = null;
        if (CollUtil.isNotEmpty(procurementOrderIdList)) {
            List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(procurementOrderIdList).build());
            if (CollUtil.isNotEmpty(procurementOrders)) {
                orderMap = procurementOrders.stream().collect(Collectors.toMap(ProcurementOrder::getId, Function.identity()));
            }
        }
        Set<String> volumNumbers = new HashSet<>();
        int count = 0;
        for (ShippingOrderDetailsExcelPutVo shippingOrderDetailsExcelPutVo : importList) {
            count++;
            List<String> changedField = new ArrayList<>();
            //校验字段
            checkField(shippingOrderDetailsExcelPutVo, changedField);

            checkFieldAndChangedField(checkedField,essageList, simpleNameList, purchaseOrderDetailMap, shippingOrderDetailsMap, orderMap, volumNumbers, count, shippingOrderDetailsExcelPutVo, changedField);
        }
    }

    private void checkFieldAndChangedField(List<String> checkedField,List<String> essageList, List<String> simpleNameList, Map<String, List<PurchaseOrderDetail>> purchaseOrderDetailMap, Map<String, List<ShippingOrderDetails>> shippingOrderDetailsMap, Map<String, ProcurementOrder> orderMap, Set<String> volumNumbers, int count, ShippingOrderDetailsExcelPutVo shippingOrderDetailsExcelPutVo, List<String> changedField) {
        if (CollUtil.isNotEmpty(simpleNameList) &&!simpleNameList.contains(shippingOrderDetailsExcelPutVo.getCustomerName())){
            checkedField.add("当前用户绑定供应商【"+String.join(",", simpleNameList)+"】当前导入供应商存在:"+ shippingOrderDetailsExcelPutVo.getCustomerName()+"，请检查");
        }
        if (CollUtil.isNotEmpty(changedField)) {
            checkedField.add("第" + count + "行(" + String.join(",", changedField) + ")列为空");
            essageList.add(String.join(",", changedField) + "列为空");
        }
        if (StrUtil.isNotBlank(shippingOrderDetailsExcelPutVo.getDeliveryDyelot()) && StrUtil.isNotBlank(shippingOrderDetailsExcelPutVo.getVolumeNumber())){
            if (!volumNumbers.add(shippingOrderDetailsExcelPutVo.getDeliveryDyelot()+ shippingOrderDetailsExcelPutVo.getVolumeNumber())){
                checkedField.add("导入数据中缸号【"+ shippingOrderDetailsExcelPutVo.getDeliveryDyelot()+"】下存在重复卷号【"+ shippingOrderDetailsExcelPutVo.getVolumeNumber()+"】，请检查");
                essageList.add("导入数据中缸号【"+ shippingOrderDetailsExcelPutVo.getDeliveryDyelot()+"】下存在重复卷号【"+ shippingOrderDetailsExcelPutVo.getVolumeNumber()+"】，请检查");
            }
        }
        if (purchaseOrderDetailMap.containsKey(shippingOrderDetailsExcelPutVo.getOrderNumber()+"-"+ shippingOrderDetailsExcelPutVo.getOrderDetailRowNo())){
            checkEqualsField(checkedField,essageList, purchaseOrderDetailMap, orderMap, count, shippingOrderDetailsExcelPutVo);
        }
        if (shippingOrderDetailsMap.containsKey(shippingOrderDetailsExcelPutVo.getOrderNumber())){
            List<ShippingOrderDetails> shippingOrderList = shippingOrderDetailsMap.get(shippingOrderDetailsExcelPutVo.getOrderNumber());
            List<String> deliveryNumbers = shippingOrderList.stream().map(s -> s.getDeliveryDyelot() + s.getVolumeNumber()).distinct().collect(Collectors.toList());
            if (deliveryNumbers.contains(shippingOrderDetailsExcelPutVo.getDeliveryDyelot() + shippingOrderDetailsExcelPutVo.getVolumeNumber())){
                checkedField.add("第" + count + "行卷号【" + shippingOrderDetailsExcelPutVo.getVolumeNumber()+ "】在当前采购订单相同缸号下已存在，请检查");
                essageList.add("卷号【" + shippingOrderDetailsExcelPutVo.getVolumeNumber()+ "】在当前采购订单相同缸号下已存在，请检查");
            }
        }
        if (!purchaseOrderDetailMap.containsKey(shippingOrderDetailsExcelPutVo.getOrderNumber()+"-"+ shippingOrderDetailsExcelPutVo.getOrderDetailRowNo())){
            checkedField.add("第" + count + "行订单编号【" + shippingOrderDetailsExcelPutVo.getOrderNumber()+ "】行号【" + shippingOrderDetailsExcelPutVo.getOrderDetailRowNo()+ "】不存在，请检查");
            essageList.add("订单编号【" + shippingOrderDetailsExcelPutVo.getOrderNumber()+ "】行号【" + shippingOrderDetailsExcelPutVo.getOrderDetailRowNo()+ "】不存在，请检查");
        }
    }

    private void checkEqualsField(List<String> checkedField,List<String> essageList, Map<String, List<PurchaseOrderDetail>> purchaseOrderDetailMap, Map<String, ProcurementOrder> orderMap, int count, ShippingOrderDetailsExcelPutVo shippingOrderDetailsExcelPutVo) {
        List<PurchaseOrderDetail> purchaseOrderDetailList = purchaseOrderDetailMap.get(shippingOrderDetailsExcelPutVo.getOrderNumber()+"-"+ shippingOrderDetailsExcelPutVo.getOrderDetailRowNo());
        PurchaseOrderDetail purchaseOrderDetail = purchaseOrderDetailList.get(0);
        if (!shippingOrderDetailsExcelPutVo.getModelCode().equals(purchaseOrderDetail.getModelCode())){
            checkedField.add("第" + count + "行款号【" + shippingOrderDetailsExcelPutVo.getModelCode()+ "】不存在，请检查");
            essageList.add(shippingOrderDetailsExcelPutVo.getModelCode() + "款号不存在，请检查");
        }

        if (!shippingOrderDetailsExcelPutVo.getArticleNo().equals(purchaseOrderDetail.getArticleNo())){
            checkedField.add("第" + count + "行货号【" + shippingOrderDetailsExcelPutVo.getArticleNo()+ "】不存在，请检查");
            essageList.add(shippingOrderDetailsExcelPutVo.getArticleNo() + "货号不存在，请检查");
        }
        if (!shippingOrderDetailsExcelPutVo.getMaterialCode().equals(purchaseOrderDetail.getMaterialNo())){
            checkedField.add("第" + count + "行物料编码【" + shippingOrderDetailsExcelPutVo.getMaterialCode()+ "】不存在，请检查");
            essageList.add(shippingOrderDetailsExcelPutVo.getMaterialCode() + "物料编码不存在，请检查");
        }
        if (!shippingOrderDetailsExcelPutVo.getMaterialName().equals(purchaseOrderDetail.getMaterialName())){
            checkedField.add("第" + count + "行物料名称【" + shippingOrderDetailsExcelPutVo.getMaterialName()+ "】不存在，请检查");
            essageList.add(shippingOrderDetailsExcelPutVo.getMaterialName() + "物料名称不存在，请检查");
        }
        if (orderMap.containsKey(purchaseOrderDetail.getProcurementOrderId())){
            ProcurementOrder  procurementOrder = orderMap.get(purchaseOrderDetail.getProcurementOrderId());
            if (!Objects.equals(shippingOrderDetailsExcelPutVo.getStyleClassifyName(), procurementOrder.getStyleClassifyName())){
                checkedField.add("第" + count + "行品名【" + shippingOrderDetailsExcelPutVo.getStyleClassifyName()+ "】不存在，请检查");
                essageList.add(shippingOrderDetailsExcelPutVo.getStyleClassifyName() + "品名不存在，请检查");
            }
        }
        if (!Objects.equals(shippingOrderDetailsExcelPutVo.getMaterialType(), purchaseOrderDetail.getMaterialType())){
            checkedField.add("第" + count + "行物料类型【" + shippingOrderDetailsExcelPutVo.getMaterialType()+ "】不存在，请检查");
            essageList.add(shippingOrderDetailsExcelPutVo.getMaterialType() + "物料类型不存在，请检查");
        }
//        if (!Objects.equals(shippingOrderDetailsExcelPutVo.getProductCode(), purchaseOrderDetail.getProductCode())){
//            checkedField.add("第" + count + "行商品编号【" + shippingOrderDetailsExcelPutVo.getProductCode()+ "】不存在，请检查");
//            essageList.add(shippingOrderDetailsExcelPutVo.getProductCode() + "商品编号不存在，请检查");
//        }
    }

    private void checkField(ShippingOrderDetailsExcelPutVo shippingOrderDetailsExcelPutVo, List<String> changedField) {
        setChekcField(shippingOrderDetailsExcelPutVo.getOrderNumber(), changedField,"订单编号");
        setChekcField(shippingOrderDetailsExcelPutVo.getOrderDetailRowNo(), changedField,"订单行号");
        setChekcField(shippingOrderDetailsExcelPutVo.getStyleClassifyName(), changedField,"品名");
        setChekcField(shippingOrderDetailsExcelPutVo.getModelCode(), changedField,"大货款号");
        setChekcField(shippingOrderDetailsExcelPutVo.getArticleNo(), changedField,"货号");
        setChekcField(shippingOrderDetailsExcelPutVo.getCustomerName(), changedField,"供应商名称");
//        setChekcField(shippingOrderDetailsExcelPutVo.getProductCode(), changedField,"商品编号");
        setChekcField(shippingOrderDetailsExcelPutVo.getMaterialCode(), changedField,"物料编号");
        setChekcField(shippingOrderDetailsExcelPutVo.getMaterialName(), changedField,"物料名称");
        setChekcField(shippingOrderDetailsExcelPutVo.getDeliveryDyelot(), changedField,"缸号");
        setChekcField(shippingOrderDetailsExcelPutVo.getVolumeNumber(), changedField,"卷号");
        setChekcField(shippingOrderDetailsExcelPutVo.getPurchaseQuantity(), changedField,"下单数量");
        setChekcField(shippingOrderDetailsExcelPutVo.getShipmentQuantity(), changedField,"发货数量");

    }

    private void setChekcField(Object obj, List<String> changedField,String addStr) {
        if (Objects.isNull(obj) || obj.toString().trim().length() == 0) {
            changedField.add(addStr);
        }
    }


    /**
     * 发货单编号，根据规则自动生成（规则FH+4位年+2位月+2位日+4位流水号，例如：FH202403010001）
     *
     * @param prefix 标识
     * @return {@link String}
     */
    private String getShippingOrderNumber(String prefix) {

        if (StrUtil.isBlank(prefix)) {
            throw new ServiceException("标识不能为空");
        }
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        SecureRandom random = new SecureRandom();
        int i = random.nextInt(9000);
        //补0
        String iStr = String.format("%04d", i);
        //生成单号
        String deliveryNumber = prefix + datePart + iStr;
        if (GD_PREFIX.equals(prefix)){
            List<ShippingOrderDetails> shippingOrderDetails = shippingOrderDetailsBiz.queryList(ShippingOrderDetailsQueryDto.builder().orderNumber(deliveryNumber).build());
            if (CollUtil.isNotEmpty(shippingOrderDetails)) {
                getShippingOrderNumber(prefix);
            }
        }
        if (FH_PREFIX.equals(prefix)){
            List<ShippingOrder> shippingOrders = biz.queryList(ShippingOrderQueryDto.builder().shippingOrderNumber(deliveryNumber).build());
            if (CollUtil.isNotEmpty(shippingOrders)) {
                getShippingOrderNumber(prefix);
            }
        }
        return deliveryNumber;
    }

}
