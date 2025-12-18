package com.cnatii.mom.product.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.nacos.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataBasicInfoConfigClient;
import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.client.DataCustomerClient;
import com.cnatii.mom.common.data.client.DataMaterialClient;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.enums.data.MaterialType;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import com.cnatii.mom.common.product.dto.add.OperationRecordsAddDto;
import com.cnatii.mom.common.product.dto.add.PurchaseOrderDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.PurchaseRequestModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.cnatii.mom.common.product.dto.view.PurchaseRequestViewDto;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.sap.ThirdSapPurchaseOrderDto;
import com.cnatii.mom.common.third.dto.sap.ThirdSapPurchaseOrderRspDto;
import com.cnatii.mom.common.wms.client.QualityReceiptClient;
import com.cnatii.mom.common.wms.dto.query.QualityReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.QualityReceiptViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.service.PurchaseOrderDetailService;
import com.cnatii.mom.product.service.PurchaseRequestService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jodd.util.StringUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 采购申请 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Service
public class PurchaseRequestServiceImpl implements PurchaseRequestService {

    @Value("${sap.callFlag}")
    private Boolean callFlag;

    @Resource
    private PurchaseRequestBiz biz;

    @Resource
    private ProcurementOrderBiz procurementOrderBiz;

    @Resource
    private PurchaseOrderDetailBiz purchaseOrderDetailBiz;

    @Resource
    private OperationRecordsBiz operationRecordsBiz;

    @Resource
    private ThirdSapClient thirdSapClient;

    @Resource
    private ProcurementArticleBiz procurementArticleBiz;

    @Resource
    private DataMaterialClient dataMaterialClient;

    @Resource
    private DataCustomerClient dataCustomerClient;

    @Resource
    private DataBrandClient dataBrandClient;

    @Resource
    private QualityReceiptClient qualityReceiptClient;

    @Resource
    private ShippingOrderDetailsBiz shippingOrderDetailsBiz;

    @Resource
    private PurchaseOrderDetailService purchaseOrderDetailService;

    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private MessageClient messageClient;


    /**
     * 采购申请分页查询
     *
     * @param queryPurchaseRequestDto
     * @return
     */
    @Override
    public PageInfo<PurchaseRequestViewDto> queryPurchaseRequestPage(PurchaseRequestQueryDto queryPurchaseRequestDto) {
        if (CollUtil.isNotEmpty(queryPurchaseRequestDto.getBrandIdList()) || CollUtil.isNotEmpty(queryPurchaseRequestDto.getStageDictionaryDetailCodeList())) {
            List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().brandIdList(queryPurchaseRequestDto.getBrandIdList())
                    .stageList(queryPurchaseRequestDto.getStageDictionaryDetailCodeList()).build());
            if (CollUtil.isEmpty(procurementOrders)) {
                return null;
            }
            List<String> productIdList = procurementOrders.stream().map(ProcurementOrder::getId).distinct().collect(Collectors.toList());
            queryPurchaseRequestDto.setProcurementOrderIdList(productIdList);
        }


        PageInfo<PurchaseRequestViewDto> purchaseRequestViewDtoPageInfo = biz.queryPurchaseRequestPage(queryPurchaseRequestDto);

        if (purchaseRequestViewDtoPageInfo == null) {
            return null;
        }
        List<String> procurementOrderList = purchaseRequestViewDtoPageInfo.getList()
                .stream().map(PurchaseRequestViewDto::getProcurementOrderId).distinct().collect(Collectors.toList());

        List<DataBrandViewDto> dataBrandViewDtos = dataBrandClient.queryList(DataBrandQueryDto.builder().build());
        Map<String, DataBrandViewDto> dataBrandViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(dataBrandViewDtos)) {
            dataBrandViewDtoMap = dataBrandViewDtos.stream().collect(Collectors.toMap(DataBrandViewDto::getId, Function.identity()));
        }
        List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(procurementOrderList).build());
        Map<String, ProcurementOrder> procurementOrderMap = new HashMap<>();
        if (CollUtil.isNotEmpty(procurementOrders)) {
            procurementOrderMap = procurementOrders.stream().collect(Collectors.toMap(ProcurementOrder::getId, Function.identity()));
        }


        for (PurchaseRequestViewDto purchaseRequestViewDto : purchaseRequestViewDtoPageInfo.getList()) {
            if (procurementOrderMap.containsKey(purchaseRequestViewDto.getProcurementOrderId())) {
                ProcurementOrder procurementOrder = procurementOrderMap.get(purchaseRequestViewDto.getProcurementOrderId());
                if (dataBrandViewDtoMap.containsKey(procurementOrder.getBrandId())) {
                    DataBrandViewDto dataBrandViewDto = dataBrandViewDtoMap.get(procurementOrder.getBrandId());
                    purchaseRequestViewDto.setBrandName(dataBrandViewDto.getBrandName());
                }
            }

            if (Objects.equals(purchaseRequestViewDto.getRequestStatus(), RequestStatusEnum.PASS.getCode())) {
                purchaseRequestViewDto.setBtnsStatus(RequestBtnsStatusEnum.CANCEL_BUTTON.getCode());
            }
            if (Objects.equals(purchaseRequestViewDto.getRequestStatus(), RequestStatusEnum.PENDING_APPROVAL.getCode())) {
                purchaseRequestViewDto.setBtnsStatus(RequestBtnsStatusEnum.YES_BUTTON.getCode());
            }
            if (Objects.equals(purchaseRequestViewDto.getRequestStatus(), RequestStatusEnum.REJECT.getCode())) {
                purchaseRequestViewDto.setBtnsStatus(RequestBtnsStatusEnum.NO_BUTTON.getCode());
            }

        }
        initListResult(purchaseRequestViewDtoPageInfo.getList());
        return purchaseRequestViewDtoPageInfo;
    }

    /**
     * 初始化列表查询结果
     *
     * @param resultList tmp列表
     */
    private void initListResult(List<PurchaseRequestViewDto> resultList) {
        if (CollUtil.isNotEmpty(resultList)) {

            List<String> procurementOrderIdList = resultList.stream().map(PurchaseRequestViewDto::getProcurementOrderId).distinct().toList();
            Map<String, ProcurementOrder> procurementOrderMap = null;
            if (CollUtil.isNotEmpty(procurementOrderIdList)) {
                List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(procurementOrderIdList).build());
                if (CollUtil.isNotEmpty(procurementOrders)) {
                    procurementOrderMap = procurementOrders.stream().collect(Collectors.toMap(ProcurementOrder::getId, Function.identity()));
                }
            }

            for (PurchaseRequestViewDto purchaseRequestViewDto : resultList) {
                purchaseRequestViewDto.setRequestStatusName(RequestStatusEnum.getNameByCode(purchaseRequestViewDto.getRequestStatus()));
                if (CollUtil.isNotEmpty(procurementOrderMap)) {
                    ProcurementOrder procurementOrder = procurementOrderMap.get(purchaseRequestViewDto.getProcurementOrderId());
                    if (procurementOrder != null) {
                        purchaseRequestViewDto.setStageDictionaryDetailName(procurementOrder.getStageDictionaryDetailName());
                    }
                }
            }

        }
    }

    /**
     * 采购申请通过
     *
     * @param modifyDto
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean pass(PurchaseRequestModifyDto modifyDto) {

        if (modifyDto == null) {
            return false;
        }

        if (StrUtil.isBlank(modifyDto.getProcurementOrderId())) {
            throw new ServiceException("待采购订单为空");
        }
        //获取当前通过的记录
        PurchaseRequest currentRequest = biz.queryById(modifyDto.getId());

        // 1. 更新采购申请状态为通过
        UpdateWrapper<PurchaseRequest> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id", modifyDto.getId());
        updateWrapper.set("request_status", RequestStatusEnum.PASS.getCode());
        updateWrapper.set("btns_status", RequestBtnsStatusEnum.CANCEL_BUTTON.getCode());
        biz.update(updateWrapper);

        // 2.查询当前待采购订单下的所有采购申请
        List<PurchaseRequest> purchaseRequests = biz.queryList(PurchaseRequestQueryDto.builder().eqProcurementOrderId(modifyDto.getProcurementOrderId()).build());

        // 获取已经通过的采购申请
        List<PurchaseRequest> passPurchaseRequests = purchaseRequests
                .stream()
                .filter(purchaseRequest -> Objects.equals(purchaseRequest.getRequestStatus(), RequestStatusEnum.PASS.getCode())).collect(Collectors.toList());

        if (passPurchaseRequests.size() == purchaseRequests.size()) {
            // 全部通过 则通过
            // 1.回写待采购订单状态为通过
            UpdateWrapper<ProcurementOrder> procurementOrderUpdateWrapper = new UpdateWrapper<>();
            procurementOrderUpdateWrapper.eq("id", modifyDto.getProcurementOrderId());
            procurementOrderUpdateWrapper.set("approval_status", ApprovalStatusEnum.PASS.getCode());
            procurementOrderBiz.update(procurementOrderUpdateWrapper);

            //TODO 2.回写采购订单详情数据
            List<PurchaseOrderDetail> purchaseOrderDetails = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder()
                    .eqProcurementOrderId(modifyDto.getProcurementOrderId())
                    .eqRequestOrderId(modifyDto.getId())
                    .build());
            for (PurchaseOrderDetail purchaseOrderDetail : purchaseOrderDetails) {
                if (StrUtil.isBlank(purchaseOrderDetail.getPurchaseOrderNumber())) {
                    purchaseOrderDetail.setPurchaseOrderNumber(getOrderDetailNumber("CD"));
                }
                purchaseOrderDetail.setOrderStatus(DetailStatusEnum.TO_BE_PURCHASED.getCode());
            }
            purchaseOrderDetailBiz.updateBatchById(purchaseOrderDetails);
//            UpdateWrapper<PurchaseOrderDetail> purchaseOrderDetailUpdateWrapper = new UpdateWrapper<>();
//            purchaseOrderDetailUpdateWrapper.eq("procurement_order_id", modifyDto.getProcurementOrderId());
//            purchaseOrderDetailUpdateWrapper.eq("request_order_id", modifyDto.getId());
//            purchaseOrderDetailUpdateWrapper.set("purchase_order_number", getOrderDetailNumber("CD"));


        }
        //记录LOG
        OperationRecordsAddDto addDto = new OperationRecordsAddDto();
        addDto.setProcurementOrderId(modifyDto.getProcurementOrderId());
        addDto.setHandlingPersonnel(modifyDto.getCreateName());
        addDto.setNodeStatus(RecordsStatusEnum.APPROVEDBY.getCode());
        addDto.setApprovalStatus(ApprovalStatusEnum.PASS.getCode());
        addDto.setRemark("采购申请单:" + currentRequest.getRequestNumber() + "通过");
        operationRecordsBiz.add(addDto);
        return Boolean.TRUE;
    }

    /**
     * 采购申请驳回
     *
     * @param modifyDto
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean reject(PurchaseRequestModifyDto modifyDto) {

        if (modifyDto == null) {
            return false;
        }

        if (StrUtil.isBlank(modifyDto.getRejectRemark())) {
            throw new ServiceException("驳回原因不能为空");
        }

        // 1. 更新采购申请状态为驳回
        UpdateWrapper<PurchaseRequest> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id", modifyDto.getId());
        updateWrapper.set("request_status", RequestStatusEnum.REJECT.getCode());
        updateWrapper.set("btns_status", RequestBtnsStatusEnum.NO_BUTTON.getCode());
        updateWrapper.set("reject_remark", modifyDto.getRejectRemark());
        biz.update(updateWrapper);

        // 2.查询当前待采购订单下的所有采购申请
        List<PurchaseRequest> purchaseRequests = biz.queryList(PurchaseRequestQueryDto.builder().eqProcurementOrderId(modifyDto.getProcurementOrderId()).build());

        // 获取已经驳回的采购申请
        List<PurchaseRequest> rejectPurchaseRequests = purchaseRequests
                .stream()
                .filter(purchaseRequest -> Objects.equals(purchaseRequest.getRequestStatus(), RequestStatusEnum.REJECT.getCode())).toList();

        if (!rejectPurchaseRequests.isEmpty()) {
            // 存在驳回 则驳回
            procurementOrderBiz.update(new LambdaUpdateWrapper<ProcurementOrder>()
                    .eq(ProcurementOrder::getId, modifyDto.getProcurementOrderId())
                    .set(ProcurementOrder::getApprovalStatus, RequestStatusEnum.REJECT.getCode())
                    .set(ProcurementOrder::getApprovalReason, modifyDto.getRejectRemark()));
            //详情记录中的驳回状态修改为1做颜色标记用
            purchaseOrderDetailBiz.update(new LambdaUpdateWrapper<PurchaseOrderDetail>()
                    .set(PurchaseOrderDetail::getRejectFlag, 1)
                    .eq(PurchaseOrderDetail::getRequestOrderId, modifyDto.getId()));
        }
        //记录LOG
        OperationRecordsAddDto addDto = new OperationRecordsAddDto();
        addDto.setHandlingPersonnel(modifyDto.getCreateName());
        addDto.setProcurementOrderId(modifyDto.getProcurementOrderId());
        addDto.setNodeStatus(RecordsStatusEnum.APPROVEDBY.getCode());
        addDto.setApprovalStatus(ApprovalStatusEnum.REJECT.getCode());
        addDto.setRemark("驳回,驳回原因: " + modifyDto.getRejectRemark());
        operationRecordsBiz.add(addDto);
        return Boolean.TRUE;
    }

    /**
     * 取消
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/22 10:13:09
     */
    @Override
    public Boolean cancel(PurchaseRequestModifyDto modifyDto) {
        if (modifyDto == null) {
            return false;
        }

        // 单个审批多个审批转换
        List<String> idList = getIdList(modifyDto);

        if (CollUtil.isEmpty(idList)) {
            return false;
        }

        // 1. 更新采购申请状态为已取消
        List<PurchaseRequest> purchaseRequests = biz.queryList(PurchaseRequestQueryDto.builder().idList(idList).build());
        for (PurchaseRequest purchaseRequest : purchaseRequests) {
            purchaseRequest.setRequestStatus(RequestStatusEnum.PENDING_APPROVAL.getCode());
            purchaseRequest.setBtnsStatus(RequestBtnsStatusEnum.YES_BUTTON.getCode());
        }
        if (CollUtil.isNotEmpty(purchaseRequests)) {
            biz.updateBatchById(purchaseRequests);
        }
//        UpdateWrapper<PurchaseRequest> updateWrapper = new UpdateWrapper<>();
//        updateWrapper.in("id", idList);
//        updateWrapper.set("request_status", RequestStatusEnum.PENDING_APPROVAL.getCode());
//        updateWrapper.set("btns_status", RequestBtnsStatusEnum.YES_BUTTON.getCode());
//        biz.update(updateWrapper);


        List<PurchaseRequest> purchaseRequestList = biz.queryList(PurchaseRequestQueryDto.builder().idList(idList).build());

        if (CollUtil.isNotEmpty(purchaseRequestList)) {
            List<String> procuementOrderIds = purchaseRequestList
                    .stream().map(PurchaseRequest::getProcurementOrderId).distinct().collect(Collectors.toList());

            if (CollUtil.isNotEmpty(procuementOrderIds)) {
                List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(procuementOrderIds).build());
                for (ProcurementOrder procurementOrder : procurementOrders) {
                    procurementOrder.setApprovalStatus(ApprovalStatusEnum.PENDING_APPROVAL.getCode());
                }
                if (CollUtil.isNotEmpty(procurementOrders)) {
                    procurementOrderBiz.updateBatchById(procurementOrders);
                }
//                UpdateWrapper<ProcurementOrder> procurementOrderUpdateWrapper = new UpdateWrapper<>();
//                procurementOrderUpdateWrapper.in("id", procuementOrderIds);
//                procurementOrderUpdateWrapper.set("approval_status", RequestStatusEnum.PENDING_APPROVAL.getCode());
//                procurementOrderBiz.update(procurementOrderUpdateWrapper);

                List<OperationRecordsAddDto> purchaseRequestCancelList = new ArrayList<>();
                for (PurchaseRequest purchaseRequest : purchaseRequestList) {
                    //记录LOG
                    OperationRecordsAddDto addDto = new OperationRecordsAddDto();
                    addDto.setHandlingPersonnel(modifyDto.getCreateName());
                    addDto.setProcurementOrderId(purchaseRequest.getProcurementOrderId());
                    addDto.setNodeStatus(RecordsStatusEnum.APPROVEDBY.getCode());
                    addDto.setApprovalStatus(ApprovalStatusEnum.CANCEL.getCode());
                    addDto.setRemark("采购申请单:" + purchaseRequest.getRequestNumber() + "取消");
                    purchaseRequestCancelList.add(addDto);
                }
                if (CollUtil.isNotEmpty(purchaseRequestCancelList)) {
                    operationRecordsBiz.batchAdd(purchaseRequestCancelList);
                }


            }


        }

        return Boolean.TRUE;
    }

    /**
     * 批量通过采购申请
     *
     * @param purchaseRequestModifyDto
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchPass(PurchaseRequestModifyDto purchaseRequestModifyDto) {
        if (purchaseRequestModifyDto == null) {
            return false;
        }
        // 单个审批 多个审批转换
        List<String> idList = getIdList(purchaseRequestModifyDto);

        if (CollUtil.isEmpty(idList)) {
            return false;
        }
        List<PurchaseRequest> purchaseRequests = biz.queryList(PurchaseRequestQueryDto.builder().idList(idList).build());
        if (CollUtil.isEmpty(purchaseRequests)) {
            return false;
        }
        List<PurchaseRequest> paasCancelPurchaseRequests = purchaseRequests
                .stream()
                .filter(purchaseRequest -> purchaseRequest.getRequestStatus().equals(RequestStatusEnum.REJECT.getCode())).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(paasCancelPurchaseRequests)) {
            throw new ServiceException("状态为驳回的采购申请不能通过");
        }

        // 2. 更新采购申请状态为通过
        for (PurchaseRequest purchaseRequest : purchaseRequests) {
            purchaseRequest.setRequestStatus(RequestStatusEnum.PASS.getCode());
            purchaseRequest.setBtnsStatus(RequestBtnsStatusEnum.CANCEL_BUTTON.getCode());
        }
        biz.updateBatchById(purchaseRequests);

        List<PurchaseRequest> purchaseRequestList = biz.queryList(PurchaseRequestQueryDto.builder().idList(idList).build());

        List<String> procuementOrderIds = purchaseRequestList
                .stream().map(PurchaseRequest::getProcurementOrderId).distinct().collect(Collectors.toList());

        // 3.获取批量的采购申请状态为驳回，取消，待审批的采购申请
        Map<String, List<PurchaseRequest>> rejectpurchaseRequests = getPurchaseListMap(procuementOrderIds);

        List<String> orderpassIds = getOrderpassIds(procuementOrderIds, rejectpurchaseRequests);

        if (CollUtil.isNotEmpty(orderpassIds)) {
            // 4. 更新待采购订单状态为通过
            List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(orderpassIds).build());
            for (ProcurementOrder procurementOrder : procurementOrders) {
                procurementOrder.setApprovalStatus(ApprovalStatusEnum.PASS.getCode());
            }
            if (CollUtil.isNotEmpty(procurementOrders)) {
                procurementOrderBiz.updateBatchById(procurementOrders);
            }

            // 5.回写采购订单详情数据
            List<PurchaseOrderDetail> purchaseOrderDetailList = getPurchaseOrderDetails(orderpassIds);

            //记录LOG
            List<OperationRecordsAddDto> addDtoList = new ArrayList<>();
            List<String> numberList = new ArrayList<>();
            for (String procurementOrderId : purchaseOrderDetailList.stream().map(PurchaseOrderDetail::getProcurementOrderId).toList()) {
                OperationRecordsAddDto addDto = new OperationRecordsAddDto();
                addDto.setProcurementOrderId(procurementOrderId);
                addDto.setNodeStatus(RecordsStatusEnum.APPROVEDBY.getCode());
                addDto.setApprovalStatus(ApprovalStatusEnum.PASS.getCode());
                List<String> requestNumberList = purchaseRequestList.stream().filter(i -> i.getProcurementOrderId().equals(procurementOrderId))
                        .map(PurchaseRequest::getRequestNumber).toList();
                addDto.setRemark("采购申请单:" + StringUtils.join(requestNumberList, ",") + " 通过");
                addDtoList.add(addDto);
                numberList.addAll(requestNumberList);
            }
            List<String> userIdList = new ArrayList<>();
            if (CollUtil.isNotEmpty(purchaseOrderDetailList)) {
                userIdList = purchaseOrderDetailList.stream().map(BaseEntity::getUpdater).distinct().toList();
            }
            if (CollUtil.isNotEmpty(numberList) && CollUtil.isNotEmpty(userIdList)) {
                pushMessage(numberList.stream().distinct().toList(), userIdList);
            }

            if (CollUtil.isNotEmpty(purchaseOrderDetailList)) {
                purchaseOrderDetailBiz.updateBatchById(purchaseOrderDetailList);
            }
            if (CollUtil.isNotEmpty(addDtoList)) {
                operationRecordsBiz.batchAdd(addDtoList);
            }


        }
        return Boolean.TRUE;
    }

    private static List<String> getOrderpassIds(List<String> procuementOrderIds, Map<String, List<PurchaseRequest>> rejectpurchaseRequests) {
        List<String> orderpassIds = new ArrayList<>();
        for (String procuementOrderId : procuementOrderIds) {
            // 不存在驳回则通过
            if (!rejectpurchaseRequests.containsKey(procuementOrderId)) {
                orderpassIds.add(procuementOrderId);
            }
        }
        return orderpassIds;
    }


    private void pushMessage(List<String> numberList, List<String> userIdList) {
        //组装通知得文案以及通知消息
        MessageAddDto messageAddDto = new MessageAddDto();
        messageAddDto.setMsgType(MsgType.NOTICE.getCode());
        messageAddDto.setTopic("采购申请通知");
        messageAddDto.setContent("采购申请单已经通过！采购申请单号为【" + StringUtils.join(numberList, ",") + "】，请及时查看。");
        messageAddDto.setChannelList(CollUtil.toList(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
        messageAddDto.setRecipientList(userIdList);
        messageClient.addMessage(messageAddDto);
    }

    /**
     * 获取采购订单详细信息
     *
     * @param orderpassIds 订单传递ID
     * @return {@link List }<{@link PurchaseOrderDetail }>
     * @author lifuhao
     * @date 2024/05/22 15:07:59
     */
    private List<PurchaseOrderDetail> getPurchaseOrderDetails(List<String> orderpassIds) {
        List<PurchaseOrderDetail> purchaseOrderDetailList = new ArrayList<>();

        List<PurchaseRequest> purchaseRequests =
                biz.queryList(PurchaseRequestQueryDto.builder().procurementOrderIdList(orderpassIds).build());

        Map<String, List<PurchaseOrderDetail>> purchaseOrderDetailMap = new HashMap<>();
        if (CollUtil.isNotEmpty(purchaseRequests)) {
            List<String> idlist = purchaseRequests.stream().map(PurchaseRequest::getId).collect(Collectors.toList());

            List<PurchaseOrderDetail> purchaseOrderDetails = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto
                    .builder()
                    .procurementOrderIdList(orderpassIds)
                    .requestOrderIdList(idlist)
                    .build());

            if (CollUtil.isNotEmpty(purchaseOrderDetails)) {
                purchaseOrderDetailMap = purchaseOrderDetails
                        .stream()
                        .collect(Collectors.groupingBy(purchaseOrderDetail -> purchaseOrderDetail.getProcurementOrderId() + "-" + purchaseOrderDetail.getRequestOrderId()));
            }
        }

        for (PurchaseRequest purchaseRequest : purchaseRequests) {
            if (purchaseOrderDetailMap.containsKey(purchaseRequest.getProcurementOrderId() + "-" + purchaseRequest.getId())) {

                List<PurchaseOrderDetail> purchaseOrderDetails = purchaseOrderDetailMap.get(purchaseRequest.getProcurementOrderId() + "-" + purchaseRequest.getId());
                // 一个采购申请单 对应一个 采购订单号
                String orderDetailNumber = getOrderDetailNumber("CD");
                if (CollUtil.isNotEmpty(purchaseOrderDetails)) {
                    for (PurchaseOrderDetail purchaseOrderDetail : purchaseOrderDetails) {
                        if (StrUtil.isBlank(purchaseOrderDetail.getPurchaseOrderNumber())) {
                            purchaseOrderDetail.setPurchaseOrderNumber(orderDetailNumber);
                        }
                        purchaseOrderDetail.setOrderStatus(DetailStatusEnum.TO_BE_PURCHASED.getCode());
                        purchaseOrderDetail.setPurchasePerson(purchaseRequest.getCreateName());
                        purchaseOrderDetail.setPurchasePersonName(purchaseRequest.getCreateName());
                        purchaseOrderDetail.setPurchaseTime(purchaseRequest.getCreateTime());
                    }
                }

                purchaseOrderDetailList.addAll(purchaseOrderDetails);
            }
        }
        //待采订单货号键值对  采购订单创建回传SAP
        if (Boolean.TRUE.equals(callFlag)) {
            callSap(orderpassIds, purchaseOrderDetailList);
        }

        return purchaseOrderDetailList;
    }

    /**
     * 调用sap
     *
     * @param orderpassIds         订单传递ID
     * @param purchaseOrderDetails 采购订单详细信息
     * @author lifuhao
     * @date 2024/07/01 14:52:30
     */
    private void callSap(List<String> orderpassIds, List<PurchaseOrderDetail> purchaseOrderDetails) {
        Map<String, List<DataMaterialViewDto>> materialMap = new HashMap<>();
        List<String> escmCodeList = purchaseOrderDetails.stream().map(PurchaseOrderDetail::getMaterialNo).distinct().collect(Collectors.toList());
        if (CollUtil.isNotEmpty(escmCodeList)) {
            List<DataMaterialViewDto> dataMaterialViewDtos = dataMaterialClient.queryList(DataMaterialQueryDto.builder().escmCodeList(escmCodeList).bigCategoryName(MaterialType.ZF01.getName()).build());
            if (CollUtil.isNotEmpty(dataMaterialViewDtos)) {
                materialMap = dataMaterialViewDtos.stream().collect(Collectors.groupingBy(DataMaterialViewDto::getEscmCode));
            }
        }

        Map<String, List<DataCustomerViewDto>> dataCustomerViewDtoMap = new HashMap<>();
        List<String> materialFactoryList = purchaseOrderDetails.stream().map(PurchaseOrderDetail::getMaterialsFactory).distinct().collect(Collectors.toList());
        if (CollUtil.isNotEmpty(materialFactoryList)) {
            List<DataCustomerViewDto> dataCustomerViewDtos = dataCustomerClient.queryList(DataCustomerQueryDto.builder().simpleNameList(materialFactoryList).build());
            if (CollUtil.isNotEmpty(dataCustomerViewDtos)) {
                dataCustomerViewDtoMap = dataCustomerViewDtos.stream().collect(Collectors.groupingBy(DataCustomerViewDto::getSimpleName));
            }
        }

        List<String> articleIdList = purchaseOrderDetails.stream().map(PurchaseOrderDetail::getPurchaseOrderArticleId).distinct().toList();
        Map<String, ProcurementArticle> articleMap = null;
        if (CollUtil.isNotEmpty(articleIdList)) {
            List<ProcurementArticle> procurementArticles = procurementArticleBiz.queryList(ProcurementArticleQueryDto.builder().idList(articleIdList).build());
            if (CollUtil.isNotEmpty(procurementArticles)) {
                articleMap = procurementArticles.stream().collect(Collectors.toMap(ProcurementArticle::getId, Function.identity()));
            }
        }

        List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(orderpassIds).build());
        Map<String, ProcurementOrder> procurementOrderMap = new HashMap<>();
        if (CollUtil.isNotEmpty(procurementOrders)) {
            procurementOrderMap = procurementOrders.stream().collect(Collectors.toMap(ProcurementOrder::getId, Function.identity()));
        }

        List<ThirdSapPurchaseOrderDto> thirdSapPurchaseOrderDtoList = new ArrayList<>();
        for (PurchaseOrderDetail purchaseOrderDetail : purchaseOrderDetails) {
            ThirdSapPurchaseOrderDto thirdSapPurchaseOrderDto = getThirdSapPurchaseOrderDto(materialMap, dataCustomerViewDtoMap, articleMap, procurementOrderMap, purchaseOrderDetail);

            thirdSapPurchaseOrderDtoList.add(thirdSapPurchaseOrderDto);
        }
        // 采购申请通过后 回传SAP 采购订单
        setPurchaseOrderDetailEbelnEbelp(purchaseOrderDetails, thirdSapPurchaseOrderDtoList);
    }

    private ThirdSapPurchaseOrderDto getThirdSapPurchaseOrderDto(Map<String, List<DataMaterialViewDto>> materialMap, Map<String, List<DataCustomerViewDto>> dataCustomerViewDtoMap, Map<String, ProcurementArticle> articleMap, Map<String, ProcurementOrder> procurementOrderMap, PurchaseOrderDetail purchaseOrderDetail) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        ProcurementArticle procurementArticle = articleMap.containsKey(purchaseOrderDetail.getPurchaseOrderArticleId()) ? articleMap.get(purchaseOrderDetail.getPurchaseOrderArticleId()) : null;
        ProcurementOrder procurementOrder = procurementOrderMap.containsKey(purchaseOrderDetail.getProcurementOrderId()) ? procurementOrderMap.get(purchaseOrderDetail.getProcurementOrderId()) : null;

        DataMaterialViewDto dataMaterialViewDto = new DataMaterialViewDto();
        if (materialMap.containsKey(purchaseOrderDetail.getMaterialNo())) {
            List<DataMaterialViewDto> dataMaterialViewDtoList = materialMap.get(purchaseOrderDetail.getMaterialNo());
            if (CollUtil.isNotEmpty(dataMaterialViewDtoList)) {
                dataMaterialViewDto = dataMaterialViewDtoList.get(0);
            }
        }
        DataCustomerViewDto dataCustomerViewDto = new DataCustomerViewDto();
        if (dataCustomerViewDtoMap.containsKey(purchaseOrderDetail.getMaterialsFactory())) {
            dataCustomerViewDto = dataCustomerViewDtoMap.get(purchaseOrderDetail.getMaterialsFactory()).get(0);
        }


        ThirdSapPurchaseOrderDto thirdSapPurchaseOrderDto = ThirdSapPurchaseOrderDto.builder()
                .mesEbeln(purchaseOrderDetail.getPurchaseOrderNumber())
                .mesEbelp(purchaseOrderDetail.getRowNo().toString())
                .zss(procurementOrder != null ? procurementOrder.getStageDictionaryDetailName() : "")
                .zkhzz(purchaseOrderDetail.getModelCode())
                .matnr(StrUtil.isNotBlank(dataMaterialViewDto.getCode()) ? dataMaterialViewDto.getCode() : "")
                .zbasic(purchaseOrderDetail.getMaterialName())
                .matnrName("")
                .zcolor(purchaseOrderDetail.getColorPart())
                .ekpof33(purchaseOrderDetail.getUsePart())
                .menge(procurementArticle != null ? procurementArticle.getAccurateQuantity().toString() : "")
                .kbetr(purchaseOrderDetail.getPrice() != null ? purchaseOrderDetail.getPrice().toString() : "0.00")
                .lifnrName1(purchaseOrderDetail.getMaterialsFactory())
                .lifnr(dataCustomerViewDto.getCode())
                .eindt(purchaseOrderDetail.getCoordinateMaterialDeliveryDate() != null ? purchaseOrderDetail.getCoordinateMaterialDeliveryDate().format(formatter) : "20240708")
                .ekpof31(purchaseOrderDetail.getColorComparisonStandard())
                .bsart("Z001")
                .ekorg("1051")
                .ekgrp("H10")
                .werks("1601")
                .lgort("1001")
                .kschl("PB00")
                .waers("CNY")
                .kpein("1")
                .mwskz("J2")
                .umson("0")
                .uebto("10").build();
        return thirdSapPurchaseOrderDto;
    }

    private void setPurchaseOrderDetailEbelnEbelp(List<PurchaseOrderDetail> purchaseOrderDetails, List<ThirdSapPurchaseOrderDto> thirdSapPurchaseOrderDtoList) {
        List<ThirdSapPurchaseOrderRspDto> thirdSapPurchaseOrderRspDtos = thirdSapClient.pushSapPurchaseOrder(thirdSapPurchaseOrderDtoList);
        Map<String, ThirdSapPurchaseOrderRspDto> thirdMap = new HashMap<>();
        if (CollUtil.isNotEmpty(thirdSapPurchaseOrderRspDtos)) {
            thirdMap = thirdSapPurchaseOrderRspDtos.stream().filter(i -> StrUtil.isNotBlank(i.getMesEbeln())).collect(Collectors.toMap(ThirdSapPurchaseOrderRspDto::getMesEbeln, Function.identity()));
        }
        //入库回传SAP所需凭证字段EBELN,EBELP  这个时候要保存起来
        for (PurchaseOrderDetail purchaseOrderDetail : purchaseOrderDetails) {
            if (thirdMap.containsKey(purchaseOrderDetail.getPurchaseOrderNumber())) {
                ThirdSapPurchaseOrderRspDto thirdSapPurchaseOrderRspDto = thirdMap.get(purchaseOrderDetail.getPurchaseOrderNumber());
                if (StrUtil.isNotBlank(thirdSapPurchaseOrderRspDto.getEbeln()) && StrUtil.isNotBlank(thirdSapPurchaseOrderRspDto.getEbelp())) {
                    purchaseOrderDetail.setEbelnEbelp(thirdSapPurchaseOrderRspDto.getEbeln() + "," + thirdSapPurchaseOrderRspDto.getEbelp());
                }
            }
        }
    }

    /**
     * 批量驳回采购申请
     *
     * @param purchaseRequestModifyDto
     * @return
     */
    @Override
    public Boolean batchReject(PurchaseRequestModifyDto purchaseRequestModifyDto) {
        if (purchaseRequestModifyDto == null || StrUtil.isBlank(purchaseRequestModifyDto.getRejectRemark())) {
            throw new ServiceException("驳回原因不能为空");
        }
        // 单个审批多个审批转化n
        List<String> idList = getIdList(purchaseRequestModifyDto);
        if (CollUtil.isEmpty(idList)) {
            throw new ServiceException("取消的采购申请找不到");
        }
        List<PurchaseRequest> purchaseRequests = getPurchaseRequestList(idList);

        // 2. 更新采购申请状态为驳回
        for (PurchaseRequest purchaseRequest : purchaseRequests) {
            purchaseRequest.setRequestStatus(RequestStatusEnum.REJECT.getCode());
            purchaseRequest.setBtnsStatus(RequestBtnsStatusEnum.NO_BUTTON.getCode());
            purchaseRequest.setRejectRemark(purchaseRequestModifyDto.getRejectRemark());
        }
        biz.updateBatchById(purchaseRequests);

        List<PurchaseRequest> purchaseRequestList = biz.queryList(PurchaseRequestQueryDto.builder().idList(idList).build());


        List<String> procuementOrderIds = purchaseRequestList
                .stream().map(purchaseRequest -> purchaseRequest.getProcurementOrderId()).distinct().collect(Collectors.toList());

        // 3.获取批量的采购申请状态为驳回的采购申请
        Map<String, List<PurchaseRequest>> rejectpurchaseRequests = getPurchaseListMap(procuementOrderIds);

        List<String> orderrejectIds = new ArrayList<>();
        for (String procuementOrderId : procuementOrderIds) {
            // 存在驳回则驳回
            if (rejectpurchaseRequests.containsKey(procuementOrderId)) {
                orderrejectIds.add(procuementOrderId);
            }
        }
        if (CollUtil.isNotEmpty(orderrejectIds)) {
            // 存在驳回 则驳回
            List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(orderrejectIds).build());
            for (ProcurementOrder procurementOrder : procurementOrders) {
                procurementOrder.setApprovalStatus(RequestStatusEnum.REJECT.getCode());
                procurementOrder.setApprovalReason(purchaseRequestModifyDto.getRejectRemark());
            }
            if (CollUtil.isNotEmpty(procurementOrders)) {
                procurementOrderBiz.updateBatchById(procurementOrders);
            }

            //详情记录中的驳回状态修改为1做颜色标记用
            purchaseOrderDetailBiz.update(new LambdaUpdateWrapper<PurchaseOrderDetail>()
                    .set(PurchaseOrderDetail::getRejectFlag, 1)
                    .in(PurchaseOrderDetail::getRequestOrderId, purchaseRequestModifyDto.getIdList()));

            //记录LOG
            List<String> numberList = new ArrayList<>();
            List<OperationRecordsAddDto> addDtoList = new ArrayList<>();
            for (String procurementOrderId : procuementOrderIds) {
                OperationRecordsAddDto addDto = new OperationRecordsAddDto();
                addDto.setProcurementOrderId(procurementOrderId);
                addDto.setNodeStatus(RecordsStatusEnum.APPROVEDBY.getCode());
                addDto.setApprovalStatus(ApprovalStatusEnum.PASS.getCode());
                List<String> requestNumberList = purchaseRequestList.stream().filter(i -> i.getProcurementOrderId().equals(procurementOrderId))
                        .map(PurchaseRequest::getRequestNumber).distinct().toList();
                numberList.addAll(requestNumberList);
                addDto.setRemark("采购申请单:" + StringUtil.join(requestNumberList, ",") + "驳回, 驳回原因: " + purchaseRequestModifyDto.getRejectRemark());
                addDtoList.add(addDto);
            }

            //推送消息
            List<String> userIdList = new ArrayList<>();
            List<PurchaseOrderDetail> purchaseOrderDetails = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder().requestOrderIdList(purchaseRequestModifyDto.getIdList()).build());
            if (CollUtil.isNotEmpty(purchaseOrderDetails)) {
                userIdList = purchaseOrderDetails.stream().map(BaseEntity::getUpdater).distinct().toList();
            }
            if (CollUtil.isNotEmpty(userIdList) && CollUtil.isNotEmpty(numberList)) {
                pushMessage(numberList, userIdList);
            }


            operationRecordsBiz.batchAdd(addDtoList);
        }

        return Boolean.TRUE;
    }

    private List<PurchaseRequest> getPurchaseRequestList(List<String> idList) {
        List<PurchaseRequest> purchaseRequests = biz.queryList(PurchaseRequestQueryDto.builder().idList(idList).build());
        if (CollUtil.isEmpty(purchaseRequests)) {
            throw new ServiceException("取消的采购申请找不到");
        }
        List<PurchaseRequest> paasCancelPurchaseRequests = purchaseRequests
                .stream()
                .filter(purchaseRequest -> purchaseRequest.getRequestStatus().equals(RequestStatusEnum.PASS.getCode())).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(paasCancelPurchaseRequests)) {
            throw new ServiceException("状态为通过的采购申请不能驳回");
        }
        return purchaseRequests;
    }

    /**
     * 获取id列表
     *
     * @param purchaseRequestModifyDto 采购申请修改dto
     * @return {@link List }<{@link String }>
     * @author lifuhao
     * @date 2024/05/22 16:00:42
     */
    private static List<String> getIdList(PurchaseRequestModifyDto purchaseRequestModifyDto) {
        List<String> idList = new ArrayList<>();
        if (StrUtil.isNotBlank(purchaseRequestModifyDto.getId())) {
            // 当前操作的是单个数据审批
            idList.add(purchaseRequestModifyDto.getId());
        }
        if (StrUtil.isBlank(purchaseRequestModifyDto.getId())) {
            // 当前操作的是批量数据审批
            if (CollUtil.isEmpty(purchaseRequestModifyDto.getIdList())) {
                throw new ServiceException("请选择需要取消的采购申请");
            }
            idList.addAll(purchaseRequestModifyDto.getIdList());
        }
        return idList;
    }

    /**
     * 获取批量采购申请为驳回状态的列表
     *
     * @param procuementOrderIds
     * @return
     */
    private Map<String, List<PurchaseRequest>> getPurchaseListMap(List<String> procuementOrderIds) {

        // 所有采购申请
        List<PurchaseRequest> purchaseRequests = biz.queryList(PurchaseRequestQueryDto.builder().procurementOrderIdList(procuementOrderIds).requestType(RequestTypeEnum.NORMAL.getCode()).build());
        Map<String, List<PurchaseRequest>> paaspurchaseRequests = new HashMap<>();
        if (CollUtil.isNotEmpty(purchaseRequests)) {
            paaspurchaseRequests = purchaseRequests
                    .stream()
                    .filter(p -> !p.getRequestStatus().equals(RequestStatusEnum.PASS.getCode()))
                    .collect(Collectors.groupingBy(PurchaseRequest::getProcurementOrderId));
        }
        return paaspurchaseRequests;
    }

    /**
     * 查询采购申请详情
     *
     * @param id
     * @return
     */
    @Override
    public List<PurchaseOrderDetail> queryById(String id) {
        if (StringUtil.isBlank(id)) {
            return null;
        }

        return purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder().build());
    }

    /**
     * 查询特殊采购申请页面
     *
     * @param queryPurchaseRequestDto 查询采购申请数据
     * @return {@link PageInfo }<{@link PurchaseRequestViewDto }>
     * @author lifuhao
     * @date 2024/09/09 19:57:01
     */
    @Override
    public PageInfo<PurchaseRequestViewDto> querySpecialPurchaseRequestPage(PurchaseRequestQueryDto queryPurchaseRequestDto) {
        queryPurchaseRequestDto.setRequestType(RequestTypeEnum.LET_GO.getCode());
        PageInfo<PurchaseRequestViewDto> purchaseRequestViewDtoPageInfo = this.queryPurchaseRequestPage(queryPurchaseRequestDto);
        if (purchaseRequestViewDtoPageInfo == null) {
            return null;
        }

        // 初始化数据
        initDataFromSource(purchaseRequestViewDtoPageInfo);

        return purchaseRequestViewDtoPageInfo;
    }


    /**
     * 从源初始化数据
     *
     * @param purchaseRequestViewDtoPageInfo 初始化数据
     * @author lifuhao
     * @date 2024/09/11 10:07:47
     */
    private void initDataFromSource(PageInfo<PurchaseRequestViewDto> purchaseRequestViewDtoPageInfo) {
        // 申请类型中文名
        for (PurchaseRequestViewDto purchaseRequestViewDto : purchaseRequestViewDtoPageInfo.getList()) {
            purchaseRequestViewDto.setRequestTypeName(RequestTypeEnum.getNameByCode(purchaseRequestViewDto.getRequestType()));
        }
        List<String> qualityIdList = purchaseRequestViewDtoPageInfo.getList().stream().filter(i -> StrUtil.isNotBlank(i.getQualityId()))
                .map(PurchaseRequestViewDto::getQualityId).distinct().toList();

        // 如果申请通过之后生成新的采购订单，查询到后用于回显实际订单数
        Map<String, List<PurchaseOrderDetail>> newPurchaseOrderDetailMap = new HashMap<>();
        List<String> purchaseRequestIdList = purchaseRequestViewDtoPageInfo.getList().stream().filter(i -> StrUtil.isNotBlank(i.getQualityId()))
                .map(PurchaseRequestViewDto::getId).toList();
        if (CollUtil.isNotEmpty(purchaseRequestIdList)) {
            List<PurchaseOrderDetail> purchaseOrderDetailList = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder().requestOrderIdList(purchaseRequestIdList).build());
            if (CollUtil.isNotEmpty(purchaseOrderDetailList)) {
                newPurchaseOrderDetailMap = purchaseOrderDetailList.stream().collect(Collectors.groupingBy(PurchaseOrderDetail::getRequestOrderId));
            }
        }

        Map<String, ShippingOrderDetails> shippingOrderDetailMap = new HashMap<>();
        Map<String, PurchaseOrderDetailViewDto> purchaseOrderDetailMap = new HashMap<>();
        Map<String, QualityReceiptViewDto> qualityReceiptViewDtoMap = new HashMap<>();
        // 获取检验信息
        List<QualityReceiptViewDto> qualityReceiptViewDtos = qualityReceiptClient.queryList(QualityReceiptQueryDto.builder().idList(qualityIdList).build());
        if (CollUtil.isNotEmpty(qualityReceiptViewDtos)) {
            qualityReceiptViewDtoMap = qualityReceiptViewDtos.stream().collect(Collectors.toMap(QualityReceiptViewDto::getId, Function.identity()));
            List<String> shippingDetailIdList = qualityReceiptViewDtos.stream().map(QualityReceiptViewDto::getShippingOrderDetailsId).distinct().toList();
            if (CollUtil.isNotEmpty(shippingDetailIdList)) {
                // 获取发货详情信息
                List<ShippingOrderDetails> shippingOrderDetailList = shippingOrderDetailsBiz.queryList(ShippingOrderDetailsQueryDto.builder().idList(shippingDetailIdList).build());
                if (CollUtil.isNotEmpty(shippingOrderDetailList)) {
                    shippingOrderDetailMap = shippingOrderDetailList.stream().collect(Collectors.toMap(ShippingOrderDetails::getId, Function.identity()));
                    List<String> orderNumberList = shippingOrderDetailList.stream().map(ShippingOrderDetails::getOrderNumber).distinct().toList();
                    if (CollUtil.isNotEmpty(orderNumberList)) {
                        // 获取到旧的采购订单信息
                        List<PurchaseOrderDetailViewDto> purchaseOrderDetailList = purchaseOrderDetailService.queryList(PurchaseOrderDetailQueryDto.builder().purchaseOrderNumberList(orderNumberList).build());
                        if (CollUtil.isNotEmpty(purchaseOrderDetailList)) {
                            purchaseOrderDetailMap = purchaseOrderDetailList.stream().collect(Collectors.toMap(p -> p.getPurchaseOrderNumber() + "-" + p.getRowNo(), Function.identity()));
                        }
                    }
                }
            }
        }
        for (PurchaseRequestViewDto purchaseRequestViewDto : purchaseRequestViewDtoPageInfo.getList()) {
            if (qualityReceiptViewDtoMap.containsKey(purchaseRequestViewDto.getQualityId())) {
                QualityReceiptViewDto qualityReceiptViewDto = qualityReceiptViewDtoMap.get(purchaseRequestViewDto.getQualityId());
                if (shippingOrderDetailMap.containsKey(qualityReceiptViewDto.getShippingOrderDetailsId())) {
                    ShippingOrderDetails shippingOrderDetail = shippingOrderDetailMap.get(qualityReceiptViewDto.getShippingOrderDetailsId());
                    if (purchaseOrderDetailMap.containsKey(shippingOrderDetail.getOrderNumber() + "-" + shippingOrderDetail.getOrderDetailRowNo())) {
                        PurchaseOrderDetailViewDto purchaseOrderDetail = purchaseOrderDetailMap.get(shippingOrderDetail.getOrderNumber() + "-" + shippingOrderDetail.getOrderDetailRowNo());
                        purchaseRequestViewDto.setOldPurchaseOrderDetailViewDtos(Arrays.asList(purchaseOrderDetail));

                        purchaseRequestViewDto.setPurchaseOrderNumber(purchaseOrderDetail.getPurchaseOrderNumber());
                        purchaseRequestViewDto.setMaterialType(purchaseOrderDetail.getMaterialType());
                        purchaseRequestViewDto.setProductCode(purchaseOrderDetail.getProductCode());
                        purchaseRequestViewDto.setMaterialNo(purchaseOrderDetail.getMaterialNo());
                        purchaseRequestViewDto.setMaterialName(purchaseOrderDetail.getMaterialName());
                        purchaseRequestViewDto.setOrderConverNumber(purchaseOrderDetail.getOrderConverNumber());
                        purchaseRequestViewDto.setUnit(purchaseOrderDetail.getUnit());
                        purchaseRequestViewDto.setMemo(purchaseOrderDetail.getMemo());
                    }
                }
                purchaseRequestViewDto.setDeliverySum(qualityReceiptViewDto.getDeliverySum());
                purchaseRequestViewDto.setAppearanceQualityResultName(qualityReceiptViewDto.getAppearanceQualityResultName());
                purchaseRequestViewDto.setEstimatedLossRatio(qualityReceiptViewDto.getEstimatedLossRatio());
                purchaseRequestViewDto.setEstimatedLossQuantity(qualityReceiptViewDto.getEstimatedLossQuantity());
                if (newPurchaseOrderDetailMap.containsKey(purchaseRequestViewDto.getId())) {
                    PurchaseOrderDetail purchaseOrderDetail = newPurchaseOrderDetailMap.get(purchaseRequestViewDto.getId()).get(0);
                    purchaseRequestViewDto.setActualLossQuantity(purchaseOrderDetail.getOrderConverNumber());
                } else {
                    purchaseRequestViewDto.setActualLossQuantity(qualityReceiptViewDto.getEstimatedLossQuantity());
                }
                purchaseRequestViewDto.setAbnormalDescription(qualityReceiptViewDto.getAbnormalDescription());
                purchaseRequestViewDto.setAppearanceQualityDispose(qualityReceiptViewDto.getAppearanceQualityDispose());
            }
        }
    }

    /**
     * 特殊采购申请通过
     *
     * @param modifyDto 修改数据
     * @return boolean
     * @author lifuhao
     * @date 2024/09/10 09:49:34
     */
    @Override
    public boolean specialPass(PurchaseRequestModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getOldPurchaseOrderDetailViewDtos()) || modifyDto.getActualLossQuantity() == null) {
            return false;
        }
        // 1. 更新采购申请状态为通过
        PurchaseRequest purchaseRequest = biz.queryById(modifyDto.getId());
        purchaseRequest.setRequestStatus(RequestStatusEnum.PASS.getCode());
        purchaseRequest.setBtnsStatus(RequestBtnsStatusEnum.NO_BUTTON.getCode());
        biz.updateById(purchaseRequest);

        // 2. 生成新的采购订单
        PurchaseOrderDetailAddDto purchaseOrderDetailAddDto = new PurchaseOrderDetailAddDto();
        BeanUtil.copyProperties(modifyDto.getOldPurchaseOrderDetailViewDtos().get(0), purchaseOrderDetailAddDto);
        purchaseOrderDetailAddDto.setId("");
        purchaseOrderDetailAddDto.setPurchaseOrderNumber(getOrderDetailNumber("CD"));
        purchaseOrderDetailAddDto.setRequestOrderId(modifyDto.getId());
        purchaseOrderDetailAddDto.setRequestNumber(purchaseRequest.getRequestNumber());
        purchaseOrderDetailAddDto.setRowNo(1);
        purchaseOrderDetailAddDto.setPrice(BigDecimal.ZERO);
        purchaseOrderDetailAddDto.setPurchaseTime(LocalDateTime.now());
        purchaseOrderDetailAddDto.setOrderConverNumber(modifyDto.getActualLossQuantity());
        purchaseOrderDetailAddDto.setUpdateTime(LocalDateTime.now());
        purchaseOrderDetailAddDto.setUpdateName("");
        purchaseOrderDetailAddDto.setUpdater("");
        purchaseOrderDetailAddDto.setCreateName("");
        purchaseOrderDetailAddDto.setCreator("");
        purchaseOrderDetailBiz.add(purchaseOrderDetailAddDto);

        return Boolean.TRUE;
    }

    /**
     * 特殊申请驳回
     *
     * @param modifyDto 修改数据
     * @return boolean
     * @author lifuhao
     * @date 2024/09/10 10:25:10
     */
    @Override
    public boolean specialReject(PurchaseRequestModifyDto modifyDto) {
        // 1. 更新采购申请状态为驳回
        PurchaseRequest purchaseRequest = biz.queryById(modifyDto.getId());
        purchaseRequest.setRequestStatus(RequestStatusEnum.REJECT.getCode());
        purchaseRequest.setBtnsStatus(RequestBtnsStatusEnum.NO_BUTTON.getCode());
        biz.updateById(purchaseRequest);

        return Boolean.TRUE;
    }


    /**
     * 采购订单编号，根据规则自动生成（规则CD+4位年+2位月+2位日+4位流水号，例如：CD202403010001）
     *
     * @param prefix 标识
     * @return {@link String}
     */
    private String getOrderDetailNumber(String prefix) {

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

        List<PurchaseOrderDetail> purchaseOrderDetails = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder().eqPurchaseOrderNumber(deliveryNumber).build());
        if (CollUtil.isNotEmpty(purchaseOrderDetails)) {
            getOrderDetailNumber(prefix);
        }
        return deliveryNumber;
    }
}
