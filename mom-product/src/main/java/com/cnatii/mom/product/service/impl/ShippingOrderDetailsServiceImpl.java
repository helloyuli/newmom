package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.data.client.DataBasicInfoConfigClient;
import com.cnatii.mom.common.data.client.DataCustomerClient;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.BasicInfoConfigCodeEnum;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.enums.product.ShippingOrderDeliveryStatusEnum;
import com.cnatii.mom.common.enums.product.ShippingOrderStatusEnum;
import com.cnatii.mom.common.enums.wms.DeliveryStatus;
import com.cnatii.mom.common.product.dto.modify.ShippingOrderDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.EmailMessageParameter;
import com.cnatii.mom.common.wms.client.DeliveryReceiptClient;
import com.cnatii.mom.common.wms.dto.add.DeliveryReceiptAddDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.DeliveryReceiptViewDto;
import com.cnatii.mom.product.biz.PurchaseOrderDetailBiz;
import com.cnatii.mom.product.biz.ShippingOrderBiz;
import com.cnatii.mom.product.biz.ShippingOrderDetailsBiz;
import com.cnatii.mom.product.entity.PurchaseOrderDetail;
import com.cnatii.mom.product.entity.ShippingOrder;
import com.cnatii.mom.product.entity.ShippingOrderDetails;
import com.cnatii.mom.product.mapper.ShippingOrderDetailsMapper;
import com.cnatii.mom.product.service.ShippingOrderDetailsService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 发货单详情 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@Service
public class ShippingOrderDetailsServiceImpl implements ShippingOrderDetailsService {

    @Resource
    private ShippingOrderDetailsBiz biz;

    @Resource
    private ShippingOrderBiz shippingOrderBiz;

    @Resource
    private DeliveryReceiptClient deliveryReceiptClient;

    @Resource
    private PurchaseOrderDetailBiz purchaseOrderDetailBiz;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;

    @Resource
    private MessageClient messageClient;

    @Resource
    private DataCustomerClient dataCustomerClient;

    private final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");
    private final String SH_PREFIX = "SH";


    /**
     * 订单发货
     *
     * @param modifyDtos 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/06/04 14:17:32
     */
    @Override
    public Boolean orderDelivery(ShippingOrderDetailsModifyDto modifyDtos) {
        if (CollUtil.isEmpty(modifyDtos.getIdList())) {
            throw new ServiceException("请选择要发货的单据");
        }
        // 查询发货订单明细
        List<ShippingOrderDetails> shippingOrderDetails = biz.queryList(ShippingOrderDetailsQueryDto.builder().idList(modifyDtos.getIdList()).build());
        // 更新发货订单主表并返回
        ShippingOrder shippingOrder = getUpdateShippingOrder(shippingOrderDetails);

        // 获取已经生成收货单的明细
        Map<String, List<DeliveryReceiptViewDto>> deliveryReceiptViewDtoMap = new HashMap<>();
        List<String> idList = shippingOrderDetails.stream().map(ShippingOrderDetails::getId).distinct().collect(Collectors.toList());
        List<DeliveryReceiptViewDto> deliveryReceiptList = deliveryReceiptClient.queryList(DeliveryReceiptQueryDto.builder().shippingOrderDetailsIdList(idList).build());
        if (CollUtil.isNotEmpty(deliveryReceiptList)) {
            deliveryReceiptViewDtoMap = deliveryReceiptList.stream().collect(Collectors.groupingBy(DeliveryReceiptViewDto::getShippingOrderDetailsId));
        }

        // 获取收货信息
        List<DeliveryReceiptViewDto> deliveryReceiptViewDtoList = deliveryReceiptClient.queryList(DeliveryReceiptQueryDto.builder().shippingOrderId(modifyDtos.getShippingOrderId()).build());

        List<DeliveryReceiptViewDto> deliveryReceiptUpdateDtos = new ArrayList<>();
        List<DeliveryReceiptAddDto> deliveryReceiptAddDtos = new ArrayList<>();
        Map<String, List<DeliveryReceiptViewDto>> finalDeliveryReceiptViewDtoMap = deliveryReceiptViewDtoMap;
        // 发货单号
        String deliveryNumber = getDeliveryNumber(SH_PREFIX);
        shippingOrderDetails.forEach(item -> {
            // 到货日期
            item.setArrivalDate(modifyDtos.getArrivalDate());

            // 已收货的不能再次发货
            if (item.getDeliveryStatus() != null) {
                if (1 == item.getDeliveryStatus()) {
                    throw new ServiceException("订单号[" + item.getOrderNumber() + "]已经确认收货 不能再次发货");
                }
            }
            // 待收货
            item.setDeliveryStatus(ShippingOrderDeliveryStatusEnum.PENDING_REEEIPT_OF_GOODS.getCode());
            item.setDeliveryTime(LocalDateTime.now());
            item.setDeliveryShipper(item.getUpdateName());

            if (finalDeliveryReceiptViewDtoMap.containsKey(item.getId())) {
                List<DeliveryReceiptViewDto> deliveryReceiptViewDtos = finalDeliveryReceiptViewDtoMap.get(item.getId());
                for (DeliveryReceiptViewDto deliveryReceiptViewDto : deliveryReceiptViewDtos) {
                    // 存在 则进行修改
                    paddingUdpateValue(item, deliveryReceiptViewDto, shippingOrder);
                }
                deliveryReceiptUpdateDtos.addAll(deliveryReceiptViewDtos);
            } else {
                // 新增
                DeliveryReceiptAddDto deliveryReceiptAddDto = new DeliveryReceiptAddDto();
                // 相同发货单 收货单号也一样
                if (CollUtil.isNotEmpty(deliveryReceiptViewDtoList)) {
                    DeliveryReceiptViewDto deliveryReceiptViewDto = deliveryReceiptViewDtoList.get(0);
                    deliveryReceiptAddDto.setDeliveryNo(deliveryReceiptViewDto.getDeliveryNo());
                } else {
                    deliveryReceiptAddDto.setDeliveryNo(deliveryNumber);
                }
                deliveryReceiptAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
                paddingAddValue(item, deliveryReceiptAddDto, shippingOrder);
                deliveryReceiptAddDto.setShippingOrderDetailsId(item.getId());
                deliveryReceiptAddDto.setShippingOrderId(item.getShippingOrderId());
                deliveryReceiptAddDto.setVolumeNumber(item.getVolumeNumber());
                deliveryReceiptAddDtos.add(deliveryReceiptAddDto);
            }
        });

        if (modifyDtos.getArrivalDate() != null) {
            //如果当前发货时间小于等于当前时间或加一天等于明天 则发送邮件通知
            sendEmail(modifyDtos, shippingOrderDetails);
        }

        if (CollUtil.isNotEmpty(deliveryReceiptUpdateDtos)) {
            deliveryReceiptClient.batchUpdate(deliveryReceiptUpdateDtos);
        }
        if (CollUtil.isNotEmpty(deliveryReceiptAddDtos)) {
            deliveryReceiptClient.batchAdd(deliveryReceiptAddDtos);
        }
        if (CollUtil.isNotEmpty(shippingOrderDetails)) {
            biz.updateBatchById(shippingOrderDetails);
        }
        if (shippingOrder != null) {
            shippingOrderBiz.updateById(shippingOrder);
        }

        return Boolean.TRUE;
    }

    private void sendEmail(ShippingOrderDetailsModifyDto modifyDtos, List<ShippingOrderDetails> shippingOrderDetails) {
        if (modifyDtos.getArrivalDate().isBefore(LocalDate.now()) || modifyDtos.getArrivalDate().equals(LocalDate.now())
                || modifyDtos.getArrivalDate().equals(LocalDate.now().plusDays(1))) {
            // 获取要发送的邮箱
            List<String> emailList = getEmailList(shippingOrderDetails);
            // 推送电子邮件和消息
            pushEmailAndMessage(shippingOrderDetails, emailList);
        }
    }

    private static void paddingUdpateValue(ShippingOrderDetails item, DeliveryReceiptViewDto deliveryReceiptViewDto, ShippingOrder shippingOrder) {
        deliveryReceiptViewDto.setProcureCode(item.getOrderNumber());
        deliveryReceiptViewDto.setProcureBatchCode(item.getOrderDetailRowNo().toString());
        deliveryReceiptViewDto.setDeliveryDyelot(item.getDeliveryDyelot());
        deliveryReceiptViewDto.setDeliverySum(item.getPurchaseQuantity());
        deliveryReceiptViewDto.setArticleNo(item.getArticleNo());
        deliveryReceiptViewDto.setColor(item.getColor());
        deliveryReceiptViewDto.setWidth(item.getFabricWidth().toString());
        deliveryReceiptViewDto.setGram(item.getGrammage().toString());
        deliveryReceiptViewDto.setPrice(item.getPrice());
        deliveryReceiptViewDto.setUnit(item.getUnit());
        deliveryReceiptViewDto.setMaterialName(item.getMaterialName());
        deliveryReceiptViewDto.setMaterialCode(item.getMaterialCode());
        deliveryReceiptViewDto.setMaterialType(item.getMaterialType());
        deliveryReceiptViewDto.setModelCode(item.getModelCode());
        deliveryReceiptViewDto.setStyleClassifyName(item.getStyleClassifyName());
        if (shippingOrder != null) {
            deliveryReceiptViewDto.setCustomer(shippingOrder.getCustomer());
        }
        deliveryReceiptViewDto.setDeliveryStatus(DeliveryStatus.WAITING_FOR_RECEIVING_GOODS_TYPE.getCode());
        deliveryReceiptViewDto.setDeliveryUser(item.getCreateName());
        deliveryReceiptViewDto.setDeliveryDate(LocalDate.now());
        deliveryReceiptViewDto.setRemarks(item.getRemark());
        deliveryReceiptViewDto.setShippingOrderDetailsId(item.getId());
        deliveryReceiptViewDto.setVolumeNumber(item.getVolumeNumber());
        deliveryReceiptViewDto.setBtnsStatus(1);
    }

    private static void paddingAddValue(ShippingOrderDetails item, DeliveryReceiptAddDto deliveryReceiptAddDto, ShippingOrder shippingOrder) {
        deliveryReceiptAddDto.setProcureCode(item.getOrderNumber());
        deliveryReceiptAddDto.setProcureBatchCode(item.getOrderDetailRowNo().toString());
        deliveryReceiptAddDto.setDeliveryDyelot(item.getDeliveryDyelot());
        deliveryReceiptAddDto.setDeliverySum(item.getPurchaseQuantity());
        deliveryReceiptAddDto.setArticleNo(item.getArticleNo());
        deliveryReceiptAddDto.setColor(item.getColor());
        deliveryReceiptAddDto.setWidth(item.getFabricWidth() == null ? "0" : item.getFabricWidth().toString());
        deliveryReceiptAddDto.setGram(item.getGrammage() == null ? "0" : item.getGrammage().toString());
        deliveryReceiptAddDto.setPrice(item.getPrice());
        deliveryReceiptAddDto.setUnit(item.getUnit());
        deliveryReceiptAddDto.setMaterialName(item.getMaterialName());
        deliveryReceiptAddDto.setMaterialCode(item.getMaterialCode());
        deliveryReceiptAddDto.setMaterialType(item.getMaterialType());
        deliveryReceiptAddDto.setModelCode(item.getModelCode());
        deliveryReceiptAddDto.setStyleClassifyName(item.getStyleClassifyName());
        if (shippingOrder != null) {
            deliveryReceiptAddDto.setCustomer(shippingOrder.getCustomer());
        }
        deliveryReceiptAddDto.setDeliveryStatus(DeliveryStatus.WAITING_FOR_RECEIVING_GOODS_TYPE.getCode());
        deliveryReceiptAddDto.setDeliveryUser(item.getCreateName());
        deliveryReceiptAddDto.setDeliveryDate(LocalDate.now());
        deliveryReceiptAddDto.setRemarks(item.getRemark());
        deliveryReceiptAddDto.setBtnsStatus(1);
    }

    private ShippingOrder getUpdateShippingOrder(List<ShippingOrderDetails> shippingOrderDetails) {
        if (CollUtil.isNotEmpty(shippingOrderDetails)) {
            ShippingOrder shippingOrder = shippingOrderBiz.queryById(shippingOrderDetails.get(0).getShippingOrderId());
            List<ShippingOrderDetails> shippingOrderDetailsList = biz.queryList(ShippingOrderDetailsQueryDto.builder().shippingOrderId(shippingOrder.getId()).build());
            if (shippingOrderDetails.size() == shippingOrderDetailsList.size()) {
                // 当前发货单的所有订单都已经发货
                shippingOrder.setShippingOrderStatus(ShippingOrderStatusEnum.SHIPPED_PASS.getCode());
            } else {
                // 当前发货单的部分订单发货
                shippingOrder.setShippingOrderStatus(ShippingOrderStatusEnum.SHIPPING_IN_PROGRESS.getCode());
            }
            return shippingOrder;
        } else {
            return null;
        }
    }


    /**
     * 查询运输订单详细信息页面
     *
     * @param queryShippingOrderDetailsDto 查询运输订单详细信息dto
     * @return {@link PageInfo }<{@link ShippingOrderDetailsViewDto }>
     * @author lifuhao
     * @date 2024/06/07 11:22:44
     */
    @Override
    public PageInfo<ShippingOrderDetailsViewDto> queryShippingOrderDetailsPage(ShippingOrderDetailsQueryDto queryShippingOrderDetailsDto) {


        if (CollUtil.isNotEmpty(queryShippingOrderDetailsDto.getAuthTime())) {
            List<String> dayDates = queryShippingOrderDetailsDto.getAuthTime();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0).toString()).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1).toString()).atStartOfDay();
            queryShippingOrderDetailsDto.setStartDeliveryTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryShippingOrderDetailsDto.setEndDeliveryTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }


        PageInfo<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtoPageInfo = biz.queryShippingOrderDetailsPage(queryShippingOrderDetailsDto);
        if (shippingOrderDetailsViewDtoPageInfo == null) {
            return null;
        }
        shippingOrderDetailsViewDtoPageInfo.getList().forEach(item -> {
            if (item.getDeliveryStatus() != null) {
                if (1 == item.getDeliveryStatus()) {
                    item.setDeliveryStatusName("已收货");
                } else if (0 == item.getDeliveryStatus()) {
                    item.setDeliveryStatusName("待收货");
                } else if (2 == item.getDeliveryStatus()) {
                    item.setDeliveryStatusName("待发货");
                }
            }
            item.setWlCode(ScanCodeType.WL.getCode() + item.getId());
        });

        return shippingOrderDetailsViewDtoPageInfo;
    }

    /**
     * 更新二维码打印次数
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/11/13 09:52:07
     */
    @Override
    public Boolean updatePrintingFrequency(ShippingOrderDetailsModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getIdList())) {
            return Boolean.FALSE;
        }
        List<ShippingOrderDetails> shippingOrderDetailsList = biz.queryList(ShippingOrderDetailsQueryDto.builder().idList(modifyDto.getIdList()).build());

        if (CollUtil.isEmpty(shippingOrderDetailsList)) {
            return Boolean.FALSE;
        }
        shippingOrderDetailsList.forEach(item -> {
            item.setPrintingFrequency(item.getPrintingFrequency() + 1);
        });
        return biz.updateBatchById(shippingOrderDetailsList);
    }

    @Override
    public void arrivalDateScheduledTasks() {
        // 查询当前时间加一天的发货日期的发货单明细
        List<ShippingOrderDetails> shippingOrderDetailsList = biz.queryList(ShippingOrderDetailsQueryDto.builder().arrivalDate(LocalDate.now().plusDays(1)).build());
        if (CollUtil.isNotEmpty(shippingOrderDetailsList)) {

            // 获取要发送的邮箱
            List<String> emailList = getEmailList(shippingOrderDetailsList);

            // 推送电子邮件和消息
            pushEmailAndMessage(shippingOrderDetailsList, emailList);
        }
    }

    /**
     * 批量更新供应商二维码
     *
     * @param shippingOrderDetailsModifyDtos 装运订单详细信息修改数据传输
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/01/09 17:05:42
     */
    @Override
    public RestResult<String> batchUpdatesupplierQrCode(List<ShippingOrderDetailsModifyDto> shippingOrderDetailsModifyDtos) {

        // 根据 订单编号，行号，款号，缸号，卷号 确认唯一性
        if (CollUtil.isEmpty(shippingOrderDetailsModifyDtos)) {
            return RestResult.error("请求参数为空 请检查!");
        }
        Set<String> messages = new HashSet<>();
        checkParams(shippingOrderDetailsModifyDtos, messages);
        if (CollUtil.isNotEmpty(messages)) {
            return RestResult.error(StrUtil.join(",", messages) + " 不能为空!");
        }

        // 根据请求头的appId获取供应商简称 做数据查询隔离
        List<String> shippingOrderIdList = new ArrayList<>();
        if (StrUtil.isNotBlank(shippingOrderDetailsModifyDtos.get(0).getAppId())) {
            List<DataCustomerViewDto> dataCustomerViewDtos = dataCustomerClient.queryList(DataCustomerQueryDto.builder().appId(shippingOrderDetailsModifyDtos.get(0).getAppId()).build());
            if (CollUtil.isNotEmpty(dataCustomerViewDtos)) {
                List<ShippingOrder> shippingOrders = shippingOrderBiz.queryList(ShippingOrderQueryDto.builder().customer(dataCustomerViewDtos.get(0).getSimpleName()).build());
                if (CollUtil.isNotEmpty(shippingOrders)) {
                    shippingOrderIdList = shippingOrders.stream().map(ShippingOrder::getId).distinct().toList();
                }
            }
        }

        List<String> qrCodeList = shippingOrderDetailsModifyDtos.stream()
                .filter(i -> StrUtil.isNotBlank(i.getSupplierQrcode()))
                .map(ShippingOrderDetailsModifyDto::getSupplierQrcode).toList();
        if (CollUtil.isNotEmpty(qrCodeList)) {
            List<ShippingOrderDetails> shippingOrderDetails1 = biz.queryList(ShippingOrderDetailsQueryDto.builder().supplierQrcodeList(qrCodeList).build());
            if (CollUtil.isNotEmpty(shippingOrderDetails1)) {
                return RestResult.error("供应商物料二维码已存在 请检查!");
            }
        }

        List<String> orderNumberList = shippingOrderDetailsModifyDtos.stream().map(ShippingOrderDetailsModifyDto::getOrderNumber).distinct().toList();
        List<Integer> orderDetailRowNoList = shippingOrderDetailsModifyDtos.stream().map(ShippingOrderDetailsModifyDto::getOrderDetailRowNo).distinct().toList();
        List<String> modelCodeList = shippingOrderDetailsModifyDtos.stream().map(ShippingOrderDetailsModifyDto::getModelCode).distinct().toList();
        List<String> deliveryDyelotList = shippingOrderDetailsModifyDtos.stream().map(ShippingOrderDetailsModifyDto::getDeliveryDyelot).distinct().toList();
        List<String> volumeNumberList = shippingOrderDetailsModifyDtos.stream().map(ShippingOrderDetailsModifyDto::getVolumeNumber).distinct().toList();

        // 根据订单编号查询订单信息
        List<ShippingOrderDetails> shippingOrderDetails = biz.queryList(ShippingOrderDetailsQueryDto.builder()
                .orderNumberList(orderNumberList)
                .orderDetailRowNoList(orderDetailRowNoList)
                .modelCodeList(modelCodeList)
                .deliveryDyelotList(deliveryDyelotList)
                .volumeNumberList(volumeNumberList)
                .shippingOrderIdList(shippingOrderIdList)
                .build());

        if (CollUtil.isEmpty(shippingOrderDetails)) {
            return RestResult.error("查询数据为空 请检查!");
        }

        // 分组
        Map<String, List<ShippingOrderDetailsModifyDto>> shippingOrderDetailsModifyDtoMap =
                shippingOrderDetailsModifyDtos.stream().collect(Collectors.groupingBy(s -> s.getOrderNumber() + "-" + s.getOrderDetailRowNo() + "-" + s.getModelCode() + "-" + s.getDeliveryDyelot() + "-" + s.getVolumeNumber()));

        List<ShippingOrderDetails> updateList = new ArrayList<>();
        for (ShippingOrderDetails s : shippingOrderDetails) {
            String key = s.getOrderNumber() + "-" + s.getOrderDetailRowNo() + "-" + s.getModelCode() + "-" + s.getDeliveryDyelot() + "-" + s.getVolumeNumber();
            if (shippingOrderDetailsModifyDtoMap.containsKey(key)) {
                s.setSupplierQrcode(shippingOrderDetailsModifyDtoMap.get(key).get(0).getSupplierQrcode());
                updateList.add(s);
            }
        }

        if (CollUtil.isNotEmpty(updateList)) {
            biz.updateBatchById(updateList);
        }

        return RestResult.success("回传成功");
    }

    private static void checkParams(List<ShippingOrderDetailsModifyDto> shippingOrderDetailsModifyDtos, Set<String> messages) {
        for (ShippingOrderDetailsModifyDto shippingOrderDetailsModifyDto : shippingOrderDetailsModifyDtos) {
            if (StrUtil.isBlank(shippingOrderDetailsModifyDto.getOrderNumber())) {
                messages.add("订单编号");
            }
            if (shippingOrderDetailsModifyDto.getOrderDetailRowNo() == null) {
                messages.add("订单行号");
            }
            if (StrUtil.isBlank(shippingOrderDetailsModifyDto.getModelCode())) {
                messages.add("大货款号");
            }
            if (StrUtil.isBlank(shippingOrderDetailsModifyDto.getDeliveryDyelot())) {
                messages.add("缸号");
            }
            if (StrUtil.isBlank(shippingOrderDetailsModifyDto.getVolumeNumber())) {
                messages.add("卷号");
            }
            if (StrUtil.isBlank(shippingOrderDetailsModifyDto.getSupplierQrcode())) {
                messages.add("供应商物料二维码");
            }
        }
    }

    @Override
    public List<ShippingOrderDetailsViewDto> queryList(ShippingOrderDetailsQueryDto shippingOrderDetailsQueryDto) {
        // 根据请求头的appId获取供应商简称 做数据查询隔离
        if (StrUtil.isNotBlank(shippingOrderDetailsQueryDto.getAppId())) {
            List<DataCustomerViewDto> dataCustomerViewDtos = dataCustomerClient.queryList(DataCustomerQueryDto.builder().appId(shippingOrderDetailsQueryDto.getAppId()).build());
            if (CollUtil.isNotEmpty(dataCustomerViewDtos)) {
                List<ShippingOrder> shippingOrders = shippingOrderBiz.queryList(ShippingOrderQueryDto.builder().customer(dataCustomerViewDtos.get(0).getSimpleName()).build());
                if (CollUtil.isNotEmpty(shippingOrders)) {
                    List<String> shippingOrderIdList = shippingOrders.stream().map(ShippingOrder::getId).distinct().toList();
                    shippingOrderDetailsQueryDto.setShippingOrderIdList(shippingOrderIdList);
                }
            }
        }

        List<ShippingOrderDetails> shippingOrderDetails = biz.queryList(shippingOrderDetailsQueryDto);
        if (CollUtil.isEmpty(shippingOrderDetails)) {
            return new ArrayList<>();
        }
        List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos = ShippingOrderDetailsMapper.INSTANCE.entityList2ViewDtoList(shippingOrderDetails);
        shippingOrderDetailsViewDtos.forEach(item -> {
            item.setWlCode(ScanCodeType.WL.getCode() + item.getId());
        });

        return shippingOrderDetailsViewDtos;
    }

    private static void check(List<String> messages, ShippingOrderDetailsModifyDto shippingOrderDetailsModifyDto) {
        if (StrUtil.isBlank(shippingOrderDetailsModifyDto.getOrderNumber())) {
            messages.add("订单编号");
        }
        if (StrUtil.isBlank(shippingOrderDetailsModifyDto.getModelCode())) {
            messages.add("款号");
        }
        if (shippingOrderDetailsModifyDto.getOrderDetailRowNo() == null) {
            messages.add("行号");
        }
        if (StrUtil.isBlank(shippingOrderDetailsModifyDto.getVolumeNumber())) {
            messages.add("卷号");
        }
        if (StrUtil.isBlank(shippingOrderDetailsModifyDto.getDeliveryDyelot())) {
            messages.add("缸号");
        }
        if (StrUtil.isBlank(shippingOrderDetailsModifyDto.getSupplierQrcode())) {
            messages.add("供应商物料二维码");
        }
    }

    /**
     * 推送电子邮件和消息
     *
     * @param shippingOrderDetailsList 装运订单详细信息列表
     * @param emailList                电子邮件列表
     * @author lifuhao
     * @date 2024/11/26 20:39:54
     */
    private void pushEmailAndMessage(List<ShippingOrderDetails> shippingOrderDetailsList, List<String> emailList) {
        EmailMessageParameter emailMessageParameter = new EmailMessageParameter();
        emailMessageParameter.setToEmailList(emailList);
        emailMessageParameter.setCcEmailList(emailList);

        StringBuffer sbf = new StringBuffer();
        Map<String, List<ShippingOrderDetails>> shippingOrderDetailsMap = shippingOrderDetailsList.stream().collect(Collectors.groupingBy(ShippingOrderDetails::getShippingOrderId));
        List<String> shippingOrderIdList = shippingOrderDetailsList.stream().map(ShippingOrderDetails::getShippingOrderId).distinct().toList();
        List<ShippingOrder> shippingOrders = shippingOrderBiz.queryList(ShippingOrderQueryDto.builder().idList(shippingOrderIdList).build());
        if (CollUtil.isNotEmpty(shippingOrders)) {
            // 按供应商分组
            Map<String, List<ShippingOrder>> shippingOrderMap = shippingOrders.stream().collect(Collectors.groupingBy(ShippingOrder::getCustomer));
            shippingOrderMap.forEach((k, v) -> {
                // 组装发送内容
                sbf.append("供应商:" + k + "<br>");
                List<String> modelCodeList = new ArrayList<>();
                List<String> orderNumberList = new ArrayList<>();
                List<String> materialNameList = new ArrayList<>();
                for (ShippingOrder shippingOrder : v) {
                    if (shippingOrderDetailsMap.containsKey(shippingOrder.getId())) {
                        List<ShippingOrderDetails> shippingOrderDetailsList1 = shippingOrderDetailsMap.get(shippingOrder.getId());
                        modelCodeList.addAll(shippingOrderDetailsList1.stream().map(ShippingOrderDetails::getModelCode).distinct().toList());
                        orderNumberList.addAll(shippingOrderDetailsList1.stream().map(ShippingOrderDetails::getOrderNumber).distinct().toList());
                        materialNameList.addAll(shippingOrderDetailsList1.stream().map(ShippingOrderDetails::getMaterialName).distinct().toList());
                    }
                }
                sbf.append("款号:" + StrUtil.join(",", modelCodeList.stream().distinct().toList()) + "<br>");
                sbf.append("订单号:" + StrUtil.join(",", orderNumberList.stream().distinct().toList()) + "<br>");
                sbf.append("物料:" + StrUtil.join(",", materialNameList.stream().distinct().toList()) + "<br>");
                sbf.append("将于" + LocalDate.now().plusDays(1).toString() + "到货，请及时处理。");

                emailMessageParameter.setSubject("物料到货通知");
                emailMessageParameter.setMsg(sbf.toString());
                messageClient.emailConfirm(emailMessageParameter);
            });
        }
    }

    /**
     * 获取收件人邮件列表
     *
     * @param shippingOrderDetailsList 获取收件人邮件列表
     * @return {@link List }<{@link String }>
     * @author lifuhao
     * @date 2024/11/26 20:39:37
     */
    private List<String> getEmailList(List<ShippingOrderDetails> shippingOrderDetailsList) {
        List<String> userList = new ArrayList<>();
        List<String> orderNumberList = shippingOrderDetailsList.stream().map(ShippingOrderDetails::getOrderNumber).distinct().toList();
        if (CollUtil.isNotEmpty(orderNumberList)) {
            List<PurchaseOrderDetail> purchaseOrderDetailList = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder().purchaseOrderNumberList(orderNumberList).build());
            if (CollUtil.isNotEmpty(purchaseOrderDetailList)) {
                userList = purchaseOrderDetailList.stream().map(PurchaseOrderDetail::getUpdater).distinct().toList();
            }
        }
        List<AccountUserViewDto> accountUserViewDtos = accountUserClient.getAllInfo(userList);

        // 仓储领导邮箱默认回写
        List<BasicInfoConfigDto> basicInfoConfigDtos = dataBasicInfoConfigClient.queryListByParentCode(LoginHelper.getTenantId(), BasicInfoConfigCodeEnum.WMSEMAILWORKNO.getCode());
        List<String> emailList = new ArrayList<>();
        if (CollUtil.isNotEmpty(basicInfoConfigDtos)) {
            List<String> codeList = basicInfoConfigDtos.stream().filter(i -> StrUtil.isNotBlank(i.getCode())).map(BasicInfoConfigDto::getCode).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(codeList)) {
                List<AccountUserViewDto> accountUserViewDtoList = accountUserClient.queryList(AccountUserQueryDto.builder().workNoList(codeList).build());
                accountUserViewDtos.addAll(accountUserViewDtoList);
            }
        }
        if (CollUtil.isNotEmpty(accountUserViewDtos)) {
            emailList = accountUserViewDtos.stream().filter(i -> StrUtil.isNotBlank(i.getEmail())).map(AccountUserViewDto::getEmail).collect(Collectors.toList());
        }
        return emailList;
    }


    /**
     * 获取收货单号
     *
     * @param prefix 标识
     * @return {@link String}
     */
    private String getDeliveryNumber(String prefix) {

        if (StrUtil.isBlank(prefix)) {
            throw new ServiceException("标识不能为空");
        }
        String datePart = LocalDate.now().format(DATE_FORMATTER);
        SecureRandom random = new SecureRandom();
        int i = random.nextInt(9000);
        //补0
        String iStr = String.format("%04d", i);
        //生成单号
        String deliveryNumber = prefix + datePart + iStr;

        List<DeliveryReceiptViewDto> deliveryReceipts = deliveryReceiptClient.queryList(DeliveryReceiptQueryDto.builder().deliveryNo(deliveryNumber).build());
        if (CollUtil.isNotEmpty(deliveryReceipts)) {
            getDeliveryNumber(prefix);
        }
        return deliveryNumber;
    }
}
