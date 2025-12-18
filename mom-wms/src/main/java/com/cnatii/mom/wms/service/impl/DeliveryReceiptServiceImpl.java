package com.cnatii.mom.wms.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.AcceptancaRulesClient;
import com.cnatii.mom.common.data.client.DataCustomerClient;
import com.cnatii.mom.common.data.client.DataMaterialClient;
import com.cnatii.mom.common.data.dto.query.AcceptancaRulesQueryDto;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.view.AcceptancaRulesViewDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.product.ShippingOrderDeliveryStatusEnum;
import com.cnatii.mom.common.enums.wms.*;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.wms.dto.add.DeliveryReceiptAddDto;
import com.cnatii.mom.common.wms.dto.add.InReceiptAddDto;
import com.cnatii.mom.common.wms.dto.add.QualityReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.DeliveryReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.QualityReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.TransferReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.DeliveryReceiptViewDto;
import com.cnatii.mom.wms.biz.DeliveryReceiptBiz;
import com.cnatii.mom.wms.biz.InReceiptBiz;
import com.cnatii.mom.wms.biz.QualityReceiptBiz;
import com.cnatii.mom.wms.biz.TransferReceiptBiz;
import com.cnatii.mom.wms.entity.DeliveryReceipt;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.QualityReceipt;
import com.cnatii.mom.wms.entity.TransferReceipt;
import com.cnatii.mom.wms.service.DeliveryReceiptService;
import com.cnatii.mom.wms.utils.DeliveryReceiptQueryUtil;
import com.cnatii.mom.wms.vo.input.EasyPoiDeliveryReceipt;
import com.cnatii.mom.wms.vo.query.DeliveryReceiptQueryVo;
import com.cnatii.mom.wms.vo.query.ScanCodeQueryVo;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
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
 * WMS收货单主表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Service
@RequiredArgsConstructor
public class DeliveryReceiptServiceImpl implements DeliveryReceiptService {

    private final DeliveryReceiptBiz biz;
    private final InReceiptBiz inReceiptBiz;
    private final DeliveryReceiptBiz deliveryReceiptBiz;
    private final QualityReceiptBiz qualityReceiptBiz;
    private final TransferReceiptBiz transferReceiptBiz;
    @Resource
    private final ProductModelClient productModelClient;
    @Resource
    private final ProductModelBomClient productModelBomClient;
    @Resource
    private final DataCustomerClient dataCustomerClient;
    @Resource
    private final ProductModelColourGroupClient productModelColourGroupClient;
    @Resource
    private final ShippingOrderDetailsClient shippingOrderDetailsClient;
    @Resource
    private final DataMaterialClient dataMaterialClient;
    @Resource
    private final AcceptancaRulesClient acceptancaRulesClient;
    @Resource
    private final PurchaseOrderDetailClient purchaseOrderDetailClient;
    @Resource
    private final DeliveryReceiptQueryUtil deliveryReceiptQueryUtil;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

    /**
     * 收货单通过excel批量导入
     *
     * @param file 文件
     * @return 导入结果，返回成功提示信息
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
        List<EasyPoiDeliveryReceipt> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiDeliveryReceipt.class, params);
        } catch (Exception e) {
            log.error("出库单导入失败：" + e.getMessage());
            return RestResult.fail("出库单导入Excel出错");
        }
        importList.remove(0);
        saveImportData(importList);
        return RestResult.success("导入成功");
    }


    /**
     * 删除收货单信息 逻辑删除
     *
     * @param id     收货单的唯一标识符
     * @param userId 操作用户的唯一标识符
     * @return Boolean 指示删除操作是否成功
     */
    @Override
    public Boolean delete(String id, String userId) {
        //删除收货单表信息
        biz.update(new UpdateWrapper<DeliveryReceipt>().lambda().set(DeliveryReceipt::getDelFlag, 1).set(DeliveryReceipt::getUpdater, userId)
                .set(DeliveryReceipt::getUpdateTime, LocalDateTime.now())
                .eq(DeliveryReceipt::getId, id));

        // 删除入库单信息
        inReceiptBiz.update(new UpdateWrapper<InReceipt>().lambda().set(InReceipt::getDelFlag, 1)
                .eq(InReceipt::getDeliveryId, id));

        // 删除质检单信息
        qualityReceiptBiz.update(new UpdateWrapper<QualityReceipt>().lambda().set(QualityReceipt::getDelFlag, 1)
                .eq(QualityReceipt::getDeliveryId, id));

        return Boolean.TRUE;
    }

    /**
     * 收货单分页查询数据处理
     *
     * @param queryDeliveryReceiptDto 查询收货单的条件DTO
     * @return 返回分页信息
     */
    @Override
    public PageInfo<DeliveryReceiptViewDto> queryDeliveryReceiptPage(DeliveryReceiptQueryDto queryDeliveryReceiptDto) {
        return deliveryReceiptQueryUtil.queryDeliveryReceiptPage(queryDeliveryReceiptDto);
    }
    /**
     * 导出收货单信息
     *
     * @param queryVo2Dto 查询条件对象，用于过滤和分页导出收货单信息
     * @param response    响应对象，用于写入导出的数据
     */
    @Override
    public void export(DeliveryReceiptQueryDto queryVo2Dto, HttpServletResponse response) {
        deliveryReceiptQueryUtil.export(queryVo2Dto, response);
    }

    /**
     * 收货单确认 保存收货单信息
     *
     * @param modifyDto@return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean confirmReceipt(DeliveryReceiptModifyDto modifyDto) {

        // 1.查询收货单
        DeliveryReceipt deliveryReceipt = biz.queryById(modifyDto.getId());
        if (deliveryReceipt == null) {
            throw new ServiceException("收货单不存在");
        }
        if (deliveryReceipt.getDeliverySum().compareTo(modifyDto.getDeliverySum()) < 0) {
            throw new ServiceException("收货数量大于当前收货单数量");
        }
        deliveryReceipt.setDeliverySum(modifyDto.getDeliverySum());
        // 2.允收判断
        acceptancaRulesCheck(Collections.singletonList(deliveryReceipt));

        // 3.更新收货单状态
        deliveryReceipt.setDeliveryStatus(DeliveryStatus.RECEIVED_GOODS_TYPE.getCode());
        deliveryReceipt.setBtnsStatus(BtnStatus.NO_AVAILABLE_STATUS.getCode());
        deliveryReceipt.setDeliveryDate(LocalDate.now());
        deliveryReceipt.setDeliverySum(modifyDto.getDeliverySum());
        deliveryReceipt.setPackaging(deliveryReceipt.getPackaging());
        deliveryReceipt.setGrade(deliveryReceipt.getGrade());
        deliveryReceipt.setPrice(deliveryReceipt.getPrice());
        deliveryReceipt.setMaterialType(deliveryReceipt.getMaterialType());

        // 一个发货单号 对应一个收货单号和入库单号
        Map<String, List<InReceipt>> inReceiptMap = new HashMap<>();
        List<InReceipt> inReceipts = inReceiptBiz.queryList(InReceiptQueryDto.builder().shippingOrderId(deliveryReceipt.getShippingOrderId()).build());
        if (CollUtil.isNotEmpty(inReceipts)) {
            inReceiptMap = inReceipts.stream().collect(Collectors.groupingBy(InReceipt::getShippingOrderId));
        }
        InReceipt inReceipt = null;
        if (inReceiptMap.containsKey(deliveryReceipt.getShippingOrderId())) {
            inReceipt = inReceiptMap.get(deliveryReceipt.getShippingOrderId()).get(0);
        }

        // 4.更新采购订单状态
        List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos = shippingOrderDetailsClient.queryList(ShippingOrderDetailsQueryDto.builder().id(deliveryReceipt.getShippingOrderDetailsId()).build());
        if (CollUtil.isNotEmpty(shippingOrderDetailsViewDtos)) {
            shippingOrderDetailsViewDtos.get(0).setDeliveryStatus(ShippingOrderDeliveryStatusEnum.RECEIVED_GOODS.getCode());
            shippingOrderDetailsClient.update(shippingOrderDetailsViewDtos.get(0));
        }

        // 5.保存入库单信息
        InReceiptAddDto inReceiptAddDto = InReceiptAddDto
                .builder()
                .tenantId(TenantEnum.CHANGTING.getCode())
                .deliveryId(deliveryReceipt.getId())
                .inReceiptType("1")
                .inReceiptCode(inReceipt != null ? inReceipt.getInReceiptCode() : this.getNumber(NumberType.RK.getCode()))
                .inQuantity(deliveryReceipt.getDeliverySum())
                .inStatus(InStatus.T0_BE_STORED_STATUS.getCode())
                .btnsStatus(BtnStatus.AVAILABLE_STATUS.getCode())
                .inTime(LocalDateTime.now())
                .inUserId(LoginHelper.getUserId())
                .inUserName(LoginHelper.getUsername())
                .shippingOrderId(deliveryReceipt.getShippingOrderId())
                .shippingOrderDetailsId(deliveryReceipt.getShippingOrderDetailsId())
                .build();

        biz.updateById(deliveryReceipt);
        inReceiptBiz.add(inReceiptAddDto);
        return Boolean.TRUE;
    }

    /**
     * 允收规则检查
     *
     * @param deliveryReceipt 交货收据
     * @author lifuhao
     * @date 2024/07/08 14:24:20
     */
    private void acceptancaRulesCheck(List<DeliveryReceipt> deliveryReceipt) {

        // 批量的话 根据采购订单号+行号先分组
        Map<String, List<DeliveryReceipt>> deleiveryReceiptMap = deliveryReceipt.stream()
                .collect(Collectors.groupingBy(d -> d.getProcureCode() + "-" + d.getProcureBatchCode(), Collectors.toList()));

        List<String> procureCodeList = deliveryReceipt.stream().map(DeliveryReceipt::getProcureCode).distinct().collect(Collectors.toList());
        List<Integer> batchCodeList = deliveryReceipt.stream().map(d -> Integer.parseInt(d.getProcureBatchCode())).collect(Collectors.toList());
        Map<String, PurchaseOrderDetailViewDto> purchaseOrderDetailViewDtoMap = new HashMap<>();
        Map<String, List<DeliveryReceipt>> deliveryReceiptMap = new HashMap<>();

        // 根据采购订单编号 去获取已经收货的数量
        if (CollUtil.isNotEmpty(procureCodeList)) {
            List<DeliveryReceipt> deliveryReceipts = biz.queryList(DeliveryReceiptQueryDto.builder()
                    .procureCodeList(procureCodeList).deliveryStatus(DeliveryStatus.RECEIVED_GOODS_TYPE.getCode()).build());
            deliveryReceiptMap = deliveryReceipts.stream().collect(Collectors.groupingBy(d -> d.getProcureCode() + "-" + d.getProcureBatchCode(), Collectors.toList()));

            List<PurchaseOrderDetailViewDto> purchaseOrderDetailViewDtos = purchaseOrderDetailClient
                    .queryList(PurchaseOrderDetailQueryDto.builder().purchaseOrderNumberList(procureCodeList).rowNoList(batchCodeList).build());
            if (CollUtil.isNotEmpty(purchaseOrderDetailViewDtos)) {
                purchaseOrderDetailViewDtoMap = purchaseOrderDetailViewDtos.stream()
                        .filter(p -> p.getOrderConverNumber() != null && p.getOrderConverNumber().compareTo(BigDecimal.ZERO) > 0)
                        .collect(Collectors.toMap(p -> p.getPurchaseOrderNumber() + "-" + p.getRowNo(), Function.identity()));
            }

        }

        // 获取基础物料信息 要用物料中类去匹配允收规则
        List<String> materialTypeList = deliveryReceipt.stream().map(DeliveryReceipt::getMaterialType).distinct().collect(Collectors.toList());
        List<DataMaterialViewDto> dataMaterialViewDtoList = dataMaterialClient.queryList(DataMaterialQueryDto.builder().midCategoryNameList(materialTypeList).build());
        Map<String, List<DataMaterialViewDto>> dataMaterialMap = new HashMap<>();
        if (CollUtil.isNotEmpty(dataMaterialViewDtoList)) {
            dataMaterialMap = dataMaterialViewDtoList.stream().filter(dataMaterialViewDto -> dataMaterialViewDto.getMidCategory() != null).collect(Collectors.groupingBy(DataMaterialViewDto::getMidCategoryName));
        }
        handleData(purchaseOrderDetailViewDtoMap, dataMaterialMap, deliveryReceiptMap, deleiveryReceiptMap);
    }

    private void handleData(Map<String, PurchaseOrderDetailViewDto> purchaseOrderDetailViewDtoMap, Map<String, List<DataMaterialViewDto>> dataMaterialMap, Map<String, List<DeliveryReceipt>> deliveryReceiptMap, Map<String, List<DeliveryReceipt>> deleiveryReceiptMap) {
        List<String> errorList = new ArrayList<>();
        deleiveryReceiptMap.forEach((k, v) -> {
            DeliveryReceipt receipt = v.get(0);
            // 相同采购订单号+行号的提交的数量
            BigDecimal deliverySumAll = v.stream()
                    .map(DeliveryReceipt::getDeliverySum)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            //未查到采购订单 直接结束循环
            if (!purchaseOrderDetailViewDtoMap.containsKey(receipt.getProcureCode() + "-" + receipt.getProcureBatchCode())) {
                return;
            }
            PurchaseOrderDetailViewDto purchaseOrderDetailViewDto = purchaseOrderDetailViewDtoMap.get(receipt.getProcureCode() + "-" + receipt.getProcureBatchCode());
            List<DataMaterialViewDto> dataMaterialViewDtos = new ArrayList<>();
            if (dataMaterialMap.containsKey(receipt.getMaterialType())) {
                dataMaterialViewDtos = dataMaterialMap.get(receipt.getMaterialType());
            }

            //校验具体的数量
            checkMaterialNum(deliveryReceiptMap, dataMaterialViewDtos, receipt, purchaseOrderDetailViewDto, deliverySumAll, errorList);

            if (CollUtil.isNotEmpty(errorList)) {
                throw new ServiceException(errorList.toString());
            }
        });
    }

    private void checkMaterialNum(Map<String, List<DeliveryReceipt>> deliveryReceiptMap, List<DataMaterialViewDto> dataMaterialViewDtos, DeliveryReceipt receipt, PurchaseOrderDetailViewDto purchaseOrderDetailViewDto, BigDecimal deliverySumAll, List<String> errorList) {
        if (CollUtil.isNotEmpty(dataMaterialViewDtos)) {
            // 采购订单的物料编号 对应基础物料数据里面的ESCM编码 有多个 先取第一个
            DataMaterialViewDto dataMaterialViewDto = dataMaterialViewDtos.get(0);
            if (StrUtil.isNotBlank(dataMaterialViewDto.getMidCategory())) {
                // 根据物料中类,订单的单位,是否启用 去匹配允收规则
                List<AcceptancaRulesViewDto> acceptancaRulesViewDtos = acceptancaRulesClient.queryList(AcceptancaRulesQueryDto.builder()
                        .materialId(dataMaterialViewDto.getMidCategory()).unitName(receipt.getUnit()).enebleFlag(Boolean.TRUE).build());

                if (CollUtil.isNotEmpty(acceptancaRulesViewDtos)) {
                    for (AcceptancaRulesViewDto acceptancaRulesViewDto : acceptancaRulesViewDtos) {

                        // 判断数量是在哪个区间
                        boolean isGeEtValid = (acceptancaRulesViewDto.getOrderQuantityGeEt() == null || purchaseOrderDetailViewDto.getOrderConverNumber().compareTo(acceptancaRulesViewDto.getOrderQuantityGeEt()) >= 0);
                        boolean isLtValid = (acceptancaRulesViewDto.getOrderQuantityLt() == null || purchaseOrderDetailViewDto.getOrderConverNumber().compareTo(acceptancaRulesViewDto.getOrderQuantityLt()) < 0);
                        if (isGeEtValid && isLtValid) {

                            // 允许超收数量
                            BigDecimal overchargeQuantity = calculateOverchargeQuantity(acceptancaRulesViewDto, purchaseOrderDetailViewDto);

                            // 不超过固定值
                            BigDecimal notMoreThan = acceptancaRulesViewDto.getNotMoreThan();

                            // 拿到已经收货的数量
                            BigDecimal deliverySum = BigDecimal.ZERO;
                            if (deliveryReceiptMap.containsKey(receipt.getProcureCode() + "-" + receipt.getProcureBatchCode())) {
                                List<DeliveryReceipt> deliveryReceipts = deliveryReceiptMap.get(receipt.getProcureCode() + "-" + receipt.getProcureBatchCode());
                                // 已经收货的数量
                                deliverySum = deliveryReceipts.stream()
                                        .map(DeliveryReceipt::getDeliverySum) // 先提取 DeliverySum
                                        .filter(Objects::nonNull) // 然后过滤 null
                                        .reduce(BigDecimal.ZERO, BigDecimal::add); // 最后求和
                            }

                            //当前提交确认收货的数量+已经收货的数量
                            BigDecimal deliverySumTotal = deliverySum.add(deliverySumAll);

                            // 判断是否超收 采购订单数+允许超收数量
                            BigDecimal occupiedQuantity = overchargeQuantity.add(purchaseOrderDetailViewDto.getOrderConverNumber());

                            // 计算超收数量 已收货的数量-采购数量
                            BigDecimal overQuantity = deliverySumTotal.subtract(purchaseOrderDetailViewDto.getOrderConverNumber());
                            if (notMoreThan != null && overQuantity.compareTo(notMoreThan) > 0) {
                                errorList.add("当前采购单号：[" + receipt.getProcureCode() + "]" + "采购订单行号：[" + receipt.getProcureBatchCode() + "]" + "超收数量超过固定值,请检查");
                            }

                            if (occupiedQuantity.compareTo(deliverySumTotal) < 0) {
                                errorList.add("当前采购单号：[" + receipt.getProcureCode() + "]" + "采购订单行号：[" + receipt.getProcureBatchCode() + "]" + "收货数量已经超过允许范围：" + overchargeQuantity + ", 请检查");
                            }
                        }
                    }
                }
            }
        }
    }

    /**
     * 计算允许超收数量
     *
     * @param acceptancaRulesViewDto     acceptanca规则查看dto
     * @param purchaseOrderDetailViewDto 采购订单详细信息视图dto
     * @return {@link BigDecimal }
     * @author lifuhao
     * @date 2024/10/30 17:07:01
     */
    private static BigDecimal calculateOverchargeQuantity(AcceptancaRulesViewDto acceptancaRulesViewDto, PurchaseOrderDetailViewDto purchaseOrderDetailViewDto) {
        BigDecimal overchargeQuantity = BigDecimal.ZERO;
        if (acceptancaRulesViewDto.getReceivingRange() != null && acceptancaRulesViewDto.getReceivingRange().compareTo(BigDecimal.ZERO) > 0) {
            // 获取百分比
            BigDecimal percentageAsDecimal = acceptancaRulesViewDto.getReceivingRange().divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP);
            // 计算允许超收的数量  采购订单总数*超收比例
            overchargeQuantity = purchaseOrderDetailViewDto.getOrderConverNumber().multiply(percentageAsDecimal).setScale(2, RoundingMode.HALF_UP);
        }
        return overchargeQuantity;
    }


    /**
     * 收货单取消 逻辑删除入库单
     *
     * @param id     收货单的唯一标识
     * @param userId 执行取消操作的用户的唯一标识
     * @return 操作是否成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean cancelBtn(String id, String userId) {

        if (StrUtil.isBlank(id)) {
            throw new ServiceException("收货单id为空");
        }
        DeliveryReceipt deliveryReceipt = deliveryReceiptBiz.queryById(id);

        if (deliveryReceipt == null) {
            throw new ServiceException("收货单不存在");
        }

        if (deliveryReceipt.getBtnsStatus().equals(BtnStatus.AVAILABLE_STATUS.getCode())) {
            throw new ServiceException("收货单未确认收货，无法取消");
        }

        // 查询当前收货单下的入库单是否全部入库
        List<InReceipt> inReceipts = inReceiptBiz.queryList(InReceiptQueryDto
                .builder()
                .deliveryId(deliveryReceipt.getId())
                .inStatus(InStatus.T0_BE_STORED_STATUS.getCode())
                .build());

        if (CollUtil.isEmpty(inReceipts)) {
            throw new ServiceException("当前收货单已入库 无法操作");
        }

        // 逻辑删除入库单
        inReceiptBiz.update(new UpdateWrapper<InReceipt>()
                .lambda()
                .set(InReceipt::getDelFlag, 1)
                .set(InReceipt::getUpdater, userId)
                .eq(InReceipt::getDeliveryId, deliveryReceipt.getId()));


        // 更新收货单状态  收货状态改为待收货，按钮状态改为可用
        deliveryReceipt.setBtnsStatus(BtnStatus.AVAILABLE_STATUS.getCode());
        deliveryReceipt.setDeliveryStatus(DeliveryStatus.WAITING_FOR_RECEIVING_GOODS_TYPE.getCode());
        biz.updateById(deliveryReceipt);


        return Boolean.TRUE;
    }

    /**
     * 批处理更新
     *
     * @param deliveryReceipts 交货收据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/06/07 10:47:18
     */
    @Override
    public Boolean batchUpdate(List<DeliveryReceipt> deliveryReceipts) {
        if (CollUtil.isEmpty(deliveryReceipts)) {
            return false;
        }
        Map<String, List<DeliveryReceipt>> deliveryReceiptMap = deliveryReceipts.stream().collect(Collectors.groupingBy(DeliveryReceipt::getId));
        List<String> deliveryIdList = deliveryReceipts.stream().map(DeliveryReceipt::getId).distinct().collect(Collectors.toList());

        List<QualityReceipt> qualityReceipts = qualityReceiptBiz.queryList(QualityReceiptQueryDto.builder().deliveryIdList(deliveryIdList).build());
        for (QualityReceipt qualityReceipt : qualityReceipts) {
            if (deliveryReceiptMap.containsKey(qualityReceipt.getDeliveryId())) {
                List<DeliveryReceipt> deliveryReceiptList = deliveryReceiptMap.get(qualityReceipt.getDeliveryId());
                if (CollUtil.isNotEmpty(deliveryReceiptList)) {
                    qualityReceipt.setFabricType(deliveryReceiptList.get(0).getMaterialType());
                }
            }
        }

        biz.updateBatchById(deliveryReceipts);
        if (CollUtil.isNotEmpty(qualityReceipts)) {
            qualityReceiptBiz.updateBatchById(qualityReceipts);
        }

        return Boolean.TRUE;
    }

    /**
     * 批量确认收货
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/07/03 20:24:36
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchConfirmReceipt(DeliveryReceiptModifyDto modifyDto) {
        // 获取要批量确认收货的收货单
        List<DeliveryReceipt> deliveryReceipts = batchConfirmDeliveryReceipts(modifyDto);

        // 批量收货
        batchConfirm(deliveryReceipts);

        return Boolean.TRUE;
    }

    /**
     * 批量确认
     *
     * @param deliveryReceipts 交货收据
     * @author lifuhao
     * @date 2024/10/30 16:27:49
     */
    private void batchConfirm(List<DeliveryReceipt> deliveryReceipts) {
        // 允收规则检查
        acceptancaRulesCheck(deliveryReceipts);

        // 获取发货单id集合
        List<String> shippingOrderIds = deliveryReceipts.stream().map(DeliveryReceipt::getShippingOrderId).distinct().toList();

        // 获取已经确认收货生成入库单的数据 （这个要保持 一个发货单号 对应一个收货单号 和 入库单号才这样做的）
        Map<String, List<InReceipt>> inReceiptMap = getInReceiptMap(shippingOrderIds);

        // 更新收货单状态
        updateDeliveryReceipts(deliveryReceipts);

        // 获取发货单明细数据
        List<String> shippingOrderDetailsIdList = deliveryReceipts.stream().map(DeliveryReceipt::getShippingOrderDetailsId).distinct().toList();
        Map<String, ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtoMap = getShippingOrderDetailsViewDtoMap(shippingOrderDetailsIdList);

        // 更新采购订单状态
        List<ShippingOrderDetailsViewDto> updateShippingOrderDetailsViewDtos = new ArrayList<>();
        List<InReceiptAddDto> inReceiptAddDtos = new ArrayList<>();
        String inReceiptNumber = this.getNumber(NumberType.RK.getCode());
        for (DeliveryReceipt deliveryReceipt : deliveryReceipts) {
            // 更新对应的发货单状态
            updateShippingOrderDetailsStatus(deliveryReceipt, shippingOrderDetailsViewDtoMap, updateShippingOrderDetailsViewDtos);
            InReceipt inReceipt = null;
            if (inReceiptMap.containsKey(deliveryReceipt.getShippingOrderId())) {
                inReceipt = inReceiptMap.get(deliveryReceipt.getShippingOrderId()).get(0);
            }
            // 保存入库单信息
            InReceiptAddDto inReceiptAddDto = InReceiptAddDto
                    .builder()
                    .tenantId(TenantEnum.CHANGTING.getCode())
                    .deliveryId(deliveryReceipt.getId())
                    .inReceiptType("1")
                    .inReceiptCode(inReceipt != null ? inReceipt.getInReceiptCode() : inReceiptNumber)
                    .inQuantity(deliveryReceipt.getDeliverySum())
                    .inStatus(InStatus.T0_BE_STORED_STATUS.getCode())
                    .btnsStatus(BtnStatus.AVAILABLE_STATUS.getCode())
                    .inTime(LocalDateTime.now())
                    .inUserId(LoginHelper.getUserId())
                    .inUserName(LoginHelper.getUsername())
                    .shippingOrderId(deliveryReceipt.getShippingOrderId())
                    .shippingOrderDetailsId(deliveryReceipt.getShippingOrderDetailsId())
                    .build();
            inReceiptAddDtos.add(inReceiptAddDto);
        }
        if (CollUtil.isNotEmpty(updateShippingOrderDetailsViewDtos)) {
            for (ShippingOrderDetailsViewDto updateShippingOrderDetailsViewDto : updateShippingOrderDetailsViewDtos) {
                shippingOrderDetailsClient.update(updateShippingOrderDetailsViewDto);
            }
        }
        if (CollUtil.isNotEmpty(inReceiptAddDtos)) {
            inReceiptBiz.batchAdd(inReceiptAddDtos);
        }
    }

    /**
     * 更新交货收据
     *
     * @param deliveryReceipts 交货收据
     * @author lifuhao
     * @date 2024/10/30 16:16:20
     */
    private void updateDeliveryReceipts(List<DeliveryReceipt> deliveryReceipts) {
        for (DeliveryReceipt deliveryReceipt : deliveryReceipts) {
            deliveryReceipt.setDeliveryStatus(DeliveryStatus.RECEIVED_GOODS_TYPE.getCode());
            deliveryReceipt.setBtnsStatus(BtnStatus.NO_AVAILABLE_STATUS.getCode());
            deliveryReceipt.setDeliveryDate(LocalDate.now());
        }
        biz.updateBatchById(deliveryReceipts);
    }

    /**
     * 查询批量收货单信息
     *
     * @param modifyDto 修改数据
     * @return {@link List }<{@link DeliveryReceipt }>
     * @author lifuhao
     * @date 2024/10/30 16:09:19
     */
    private List<DeliveryReceipt> batchConfirmDeliveryReceipts(DeliveryReceiptModifyDto modifyDto) {
        List<DeliveryReceipt> deliveryReceipts = new ArrayList<>();
        if (CollUtil.isNotEmpty(modifyDto.getIdList())) {
            deliveryReceipts = biz.queryList(DeliveryReceiptQueryDto.builder().idList(modifyDto.getIdList()).build());
            if (CollUtil.isEmpty(deliveryReceipts)) {
                deliveryReceipts = biz.queryList(DeliveryReceiptQueryDto.builder().shippingOrderDetailsIdList(modifyDto.getShippingOrderDetailsIds()).build());
            }
        }
        if (CollUtil.isEmpty(deliveryReceipts)) {
            throw new ServiceException("收货单不存在");
        }
        List<DeliveryReceipt> deliveryReceiptList = deliveryReceipts.stream().filter(d -> d.getDeliveryStatus().equals(DeliveryStatus.RECEIVED_GOODS_TYPE.getCode())).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(deliveryReceiptList)) {
            throw new ServiceException("当前收货单有已确认收货的，请勿重复操作");
        }
        return deliveryReceipts;
    }

    /**
     * 收据统计
     *
     * @param queryDeliveryReceiptDto 查询交货收据dto
     * @return {@link PageInfo }<{@link DeliveryReceiptViewDto }>
     * @author lifuhao
     * @date 2024/07/09 10:30:53
     */
    @Override
    public PageInfo<DeliveryReceiptViewDto> receiptStatistics(DeliveryReceiptQueryDto queryDeliveryReceiptDto) {
        return deliveryReceiptQueryUtil.receiptStatistics(queryDeliveryReceiptDto);
    }

    /**
     * 收货统计导出
     *
     * @param deliveryReceiptQueryDto 收货查询dto
     * @param response                回答
     * @author lifuhao
     * @date 2024/07/09 16:03:19
     */
    @Override
    public void receiptExport(DeliveryReceiptQueryDto deliveryReceiptQueryDto, HttpServletResponse response) {
        deliveryReceiptQueryUtil.receiptExport(deliveryReceiptQueryDto, response);
    }

    /**
     * 批量添加
     *
     * @param deliveryReceiptAddDtos 交货收据添加数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/07/19 16:59:30
     */
    @Override
    public Boolean batchAdd(List<DeliveryReceiptAddDto> deliveryReceiptAddDtos) {
        try {
            List<DeliveryReceipt> deliveryReceipts = biz.batchAdd(deliveryReceiptAddDtos);
            // 2. 保存检验单
            List<QualityReceiptAddDto> qualityReceiptAddDtos = new ArrayList<>();
            Map<String, List<QualityReceipt>> qualityReceiptMap = new HashMap<>();
            List<String> shippingOrderIdList = deliveryReceipts.stream().map(DeliveryReceipt::getShippingOrderId).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(shippingOrderIdList)) {
                List<QualityReceipt> qualityReceipts = qualityReceiptBiz.queryList(QualityReceiptQueryDto.builder().shippingOrderIdList(shippingOrderIdList).build());
                qualityReceiptMap = qualityReceipts.stream().collect(Collectors.groupingBy(QualityReceipt::getShippingOrderId));
            }
            String qualityNumber = this.getNumber(NumberType.ZJ.getCode());
            for (DeliveryReceipt deliveryReceipt : deliveryReceipts) {
                QualityReceiptAddDto qualityReceiptAddDto = QualityReceiptAddDto.builder()
                        .tenantId(TenantEnum.CHANGTING.getCode())
                        .qualityCode(qualityReceiptMap.containsKey(deliveryReceipt.getShippingOrderId()) ?
                                qualityReceiptMap.get(deliveryReceipt.getShippingOrderId()).get(0).getQualityCode() : qualityNumber)
                        .deliveryId(deliveryReceipt.getId())
                        .appearanceQualityStatus(QualityStatus.QUALITY_STATUS_NOT_OK.getCode())
                        .fabricType(deliveryReceipt.getMaterialType())
                        .btnsStatus(BtnStatus.AVAILABLE_STATUS.getCode())
                        .creator(deliveryReceipt.getCreator())
                        .createName(deliveryReceipt.getCreateName())
                        .createTime(LocalDateTime.now())
                        .updater(deliveryReceipt.getUpdater())
                        .updateName(deliveryReceipt.getUpdateName())
                        .updateTime(LocalDateTime.now())
                        .shippingOrderId(deliveryReceipt.getShippingOrderId())
                        .shippingOrderDetailsId(deliveryReceipt.getShippingOrderDetailsId())
                        .chemicalQualityStatus(QualityStatus.QUALITY_STATUS_NOT_OK.getCode())
                        .appearanceQualityStatus(QualityStatus.QUALITY_STATUS_NOT_OK.getCode())
                        .build();
                qualityReceiptAddDtos.add(qualityReceiptAddDto);
            }
            qualityReceiptBiz.batchAdd(qualityReceiptAddDtos);

        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }

        return Boolean.TRUE;
    }

    /**
     * 公共扫描接口
     *
     * @param scanCodeQueryVo 扫描码查询vo
     * @return {@link List }<{@link ShippingOrderDetailsViewDto }>
     * @author lifuhao
     * @date 2024/07/25 20:54:09
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<ShippingOrderDetailsViewDto> publicScanningInterface(ScanCodeQueryVo scanCodeQueryVo) {
        return deliveryReceiptQueryUtil.publicScanningInterface(scanCodeQueryVo);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean handBatchConfirmReceipt(List<DeliveryReceiptModifyDto> modifyDtoList) {

        // 获取批量发货明细id
        List<String> shippingOrderDetailsIdList = getShippingOrderDetailsIdList(modifyDtoList);

        // 收货数量键值对
        Map<String, BigDecimal> deliverySumMap = modifyDtoList.stream().filter(m -> m.getDeliverySum() != null)
                .collect(Collectors.toMap(DeliveryReceiptModifyDto::getShippingOrderDetailsId, DeliveryReceiptModifyDto::getDeliverySum));

        // 根据发货单明细id查询发货单
        List<DeliveryReceipt> deliveryReceipts = batchConfirmDeliveryReceipts(shippingOrderDetailsIdList);
        if (CollUtil.isEmpty(deliveryReceipts)) {
            return false;
        }
        // 收货数量校验
        deliveryReceiptsInit(deliveryReceipts, deliverySumMap);

        // 批量收货
        this.batchConfirm(deliveryReceipts);

        return Boolean.TRUE;
    }

    @Override
    public RestResult<ObjectNode> handSecondaryConfirmation(List<DeliveryReceiptModifyDto> modifyDtoList) {
        // 获取批量发货明细id
        List<String> shippingOrderDetailsIdList = getShippingOrderDetailsIdList(modifyDtoList);

        ObjectNode columns = JsonUtils.createJson();
        String prompt = null;
        List<String> promptList = new ArrayList<>();
        // 查询当前已经扫描的卷 判断同缸下的卷是否全部扫描完成，如果没有扫描完成 给予提示  缸号9528，缺少2卷，请确认！
        List<DeliveryReceipt> deliveryReceiptList = biz.queryList(DeliveryReceiptQueryDto.builder().shippingOrderDetailsIdList(shippingOrderDetailsIdList).build());
        if (CollUtil.isNotEmpty(deliveryReceiptList)) {
            // 获取缸号集合，发货单id集合
            List<String> shippingOrderIdList = deliveryReceiptList.stream().map(DeliveryReceipt::getShippingOrderId).distinct().collect(Collectors.toList());
            List<String> deliveryDyelotList = deliveryReceiptList.stream().map(DeliveryReceipt::getDeliveryDyelot).distinct().collect(Collectors.toList());

            // 查询当前未确认收货的卷
            List<DeliveryReceipt> receiptList = biz.queryList(DeliveryReceiptQueryDto.builder().shippingOrderIdList(shippingOrderIdList)
                    .deliveryStatus(DeliveryStatus.WAITING_FOR_RECEIVING_GOODS_TYPE.getCode())
                    .deliveryDyelotList(deliveryDyelotList).build());
            // 总的收货单 按缸号-订单号分组
            Map<String, List<DeliveryReceipt>> allDeliveryReceiptMap = receiptList.stream().collect(Collectors.groupingBy(d -> d.getDeliveryDyelot() + "&" + d.getShippingOrderId()));

            // 当前提交的收货单
            Map<String, List<DeliveryReceipt>> nowDeliveryReceiptMap = deliveryReceiptList.stream().collect(Collectors.groupingBy(d -> d.getDeliveryDyelot() + "&" + d.getShippingOrderId()));

            // 遍历判断当前提交的收货单是否全部扫描完成
            allDeliveryReceiptMap.forEach((key, value) -> {
                if (nowDeliveryReceiptMap.containsKey(key)) {
                    List<DeliveryReceipt> nowValue = nowDeliveryReceiptMap.get(key);
                    BigDecimal allDeliverySum = value.stream().map(DeliveryReceipt::getDeliverySum).reduce(BigDecimal.ZERO, BigDecimal::add);
                    BigDecimal nowDeliverySum = nowValue.stream().map(DeliveryReceipt::getDeliverySum).reduce(BigDecimal.ZERO, BigDecimal::add);
                    if (value.size() > nowValue.size()) {
                        BigDecimal difference = allDeliverySum.subtract(nowDeliverySum);
                        promptList.add("缸号" + key.split("&")[0] + "缺少" + (value.size() - nowValue.size()) + "卷，数量为:" + difference + "");
                    }
                }
            });
        }
        if (CollUtil.isNotEmpty(promptList)) {
            prompt = String.join(",", promptList);
            prompt = prompt + "，请确认！";
        }
        columns.put("prompt", prompt);

        return RestResult.success(columns);
    }

    /**
     * 根据条件获取发货单栈板管理信息
     *
     * @param queryDeliveryReceiptDto 查询收货数据
     * @return {@link PageInfo }<{@link DeliveryReceiptViewDto }>
     * @author lifuhao
     * @date 2024/12/18 10:27:03
     */
    @Override
    public PageInfo<DeliveryReceiptViewDto> queryListDeliveryPallet(DeliveryReceiptQueryDto queryDeliveryReceiptDto) {
        return deliveryReceiptQueryUtil.queryListDeliveryPallet(queryDeliveryReceiptDto);
    }

    /**
     * 查询栈板分配详细信息
     *
     * @param queryDeliveryReceiptDto 查询收货数据
     * @return {@link List }<{@link ObjectNode }>
     * @author lifuhao
     * @date 2024/12/18 16:22:44
     */
    @Override
    public List<ObjectNode> queryPalletDetail(DeliveryReceiptQueryDto queryDeliveryReceiptDto) {
        return deliveryReceiptQueryUtil.queryPalletDetail(queryDeliveryReceiptDto);
    }

    /**
     * 根据发货单id查询缸号集合信息
     *
     * @param queryDeliveryReceiptDto 查询收货数据
     * @return {@link List }<{@link String }>
     * @author lifuhao
     * @date 2024/12/18 16:41:19
     */
    @Override
    public List<ObjectNode> queryDeliveryDyelotList(DeliveryReceiptQueryVo queryDeliveryReceiptDto) {
        return deliveryReceiptQueryUtil.queryDeliveryDyelotList(queryDeliveryReceiptDto);
    }

    /**
     * 新增或编辑栈板分配信息
     *
     * @param objectNodes 对象节点
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/18 19:05:54
     */
    @Override
    public Boolean addorUpdatePallet(List<ObjectNode> objectNodes) {
        if (CollUtil.isEmpty(objectNodes)) {
            return false;
        }
        List<DeliveryReceipt> updateDeliveryReceiptList = new ArrayList<>();
        List<DeliveryReceipt> deliveryReceiptArrayList = new ArrayList<>();
        for (ObjectNode objectNode : objectNodes) {
            boolean id = objectNode.has("id");
            boolean data = objectNode.has("data");
            if (!id) {
                throw new ServiceException("栈板编号不能为空");
            }
            if (!data) {
                throw new ServiceException("数据不能为空");
            }

            //转换数据
            ArrayNode dataList = objectNode.withArray("data");
            List<DeliveryReceipt> deliveryReceipts = JSONArray.parseArray(JSON.toJSONString(dataList), DeliveryReceipt.class);
            if (CollUtil.isEmpty(deliveryReceipts)) {
                return false;
            }
            for (DeliveryReceipt deliveryReceipt : deliveryReceipts) {
                deliveryReceipt.setPalletNumber(objectNode.get("id").asText());
                deliveryReceipt.setAllocationPersonnel(LoginHelper.getUsername());
                deliveryReceipt.setAllocationTime(LocalDateTime.now());
                updateDeliveryReceiptList.add(deliveryReceipt);
            }
            deliveryReceiptArrayList.addAll(deliveryReceipts);
        }

        List<String> idList = deliveryReceiptArrayList.stream().map(DeliveryReceipt::getId).distinct().toList();
        // 过滤栈板分配数据被删除的
        String shippingOrderId = deliveryReceiptArrayList.get(0).getShippingOrderId();
        List<DeliveryReceipt> deliveryReceipts1 = biz.queryList(DeliveryReceiptQueryDto.builder().shippingOrderId(shippingOrderId).build());
        List<String> deleteIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(deliveryReceipts1)) {
            deleteIdList = deliveryReceipts1.stream().map(DeliveryReceipt::getId).distinct().toList();
        }

        //过滤出提交数据中没有的id
        List<String> updateIdList = deleteIdList.stream().filter(s -> !idList.contains(s)).toList();
        // 清除其他面料的栈板编号数据
        if (CollUtil.isNotEmpty(updateIdList)) {
            UpdateWrapper<DeliveryReceipt> updateWrapper = new UpdateWrapper<>();
            updateWrapper.lambda().in(DeliveryReceipt::getId, updateIdList)
                    .set(DeliveryReceipt::getPalletNumber, null)
                    .set(DeliveryReceipt::getAllocationPersonnel, null)
                    .set(DeliveryReceipt::getAllocationTime, null);
            biz.update(updateWrapper);
        }

        if (CollUtil.isNotEmpty(updateDeliveryReceiptList)) {
            biz.updateBatchById(updateDeliveryReceiptList);
        }
        return Boolean.TRUE;
    }

    /**
     * 批量更新对应的发货单状态
     *
     * @param deliveryReceipt                    交货收据
     * @param shippingOrderDetailsViewDtoMap     运输订单详细信息查看dto地图
     * @param updateShippingOrderDetailsViewDtos 更新装运订单详细信息查看dtos
     * @author lifuhao
     * @date 2024/10/30 16:19:03
     */
    private static void updateShippingOrderDetailsStatus(DeliveryReceipt deliveryReceipt, Map<String, ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtoMap, List<ShippingOrderDetailsViewDto> updateShippingOrderDetailsViewDtos) {
        if (shippingOrderDetailsViewDtoMap.containsKey(deliveryReceipt.getShippingOrderDetailsId())) {
            ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = shippingOrderDetailsViewDtoMap.get(deliveryReceipt.getShippingOrderDetailsId());
            shippingOrderDetailsViewDto.setDeliveryStatus(1);
            updateShippingOrderDetailsViewDtos.add(shippingOrderDetailsViewDto);
        }
    }

    private Map<String, ShippingOrderDetailsViewDto> getShippingOrderDetailsViewDtoMap(List<String> shippingOrderDetailsIdList) {
        Map<String, ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(shippingOrderDetailsIdList)) {
            List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos =
                    shippingOrderDetailsClient.queryList(ShippingOrderDetailsQueryDto.builder().idList(shippingOrderDetailsIdList).build());
            shippingOrderDetailsViewDtoMap = shippingOrderDetailsViewDtos.stream().collect(Collectors.toMap(ShippingOrderDetailsViewDto::getId, Function.identity()));
        }
        return shippingOrderDetailsViewDtoMap;
    }

    private static void deliveryReceiptsInit(List<DeliveryReceipt> deliveryReceipts, Map<String, BigDecimal> deliverySumMap) {
        for (DeliveryReceipt deliveryReceipt : deliveryReceipts) {
            deliveryReceipt.setDeliveryStatus(DeliveryStatus.RECEIVED_GOODS_TYPE.getCode());
            deliveryReceipt.setBtnsStatus(BtnStatus.NO_AVAILABLE_STATUS.getCode());
            if (deliverySumMap.containsKey(deliveryReceipt.getShippingOrderDetailsId())) {
                BigDecimal realityDeliverySum = deliverySumMap.get(deliveryReceipt.getShippingOrderDetailsId());
                if (deliveryReceipt.getDeliverySum() != null) {
                    if (realityDeliverySum.compareTo(deliveryReceipt.getDeliverySum()) > 0) {
                        throw new ServiceException(deliveryReceipt.getDeliveryNo() + "收货数量不能大于发货数量,请核对");
                    }
                }
                deliveryReceipt.setDeliverySum(realityDeliverySum);
            }
            deliveryReceipt.setDeliveryDate(LocalDate.now());
        }
    }

    /**
     * 获取已经确认收货生成入库单的数据
     *
     * @param shippingOrderIds 装运订单id
     * @return {@link Map }<{@link String }, {@link List }<{@link InReceipt }>>
     * @author lifuhao
     * @date 2024/10/30 16:15:58
     */
    private Map<String, List<InReceipt>> getInReceiptMap(List<String> shippingOrderIds) {
        Map<String, List<InReceipt>> inReceiptMap = new HashMap<>();
        if (CollUtil.isNotEmpty(shippingOrderIds)) {
            List<InReceipt> inReceipts = inReceiptBiz.queryList(InReceiptQueryDto.builder().shippingOrderIdList(shippingOrderIds).build());
            if (CollUtil.isNotEmpty(inReceipts)) {
                inReceiptMap = inReceipts.stream().collect(Collectors.groupingBy(InReceipt::getShippingOrderId));
            }
        }
        return inReceiptMap;
    }

    private static List<String> getShippingOrderDetailsIdList(List<DeliveryReceiptModifyDto> modifyDtoList) {
        if (CollUtil.isEmpty(modifyDtoList)) {
            throw new ServiceException("参数不能为空");
        }
        List<String> shippingOrderDetailsIdList = modifyDtoList.stream()
                .map(DeliveryReceiptModifyDto::getShippingOrderDetailsId)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        if (CollUtil.isEmpty(shippingOrderDetailsIdList)) {
            throw new ServiceException("ShippingOrderDetailsId参数不能为空");
        }
        return shippingOrderDetailsIdList;
    }

    private List<DeliveryReceipt> batchConfirmDeliveryReceipts(List<String> shippingOrderDetailsIdList) {
        List<DeliveryReceipt> deliveryReceipts = biz.queryList(DeliveryReceiptQueryDto.builder().shippingOrderDetailsIdList(shippingOrderDetailsIdList).build());
        if (CollUtil.isEmpty(deliveryReceipts)) {
            throw new ServiceException("收货单不存在");
        }
        List<DeliveryReceipt> deliveryReceiptList = deliveryReceipts.stream().filter(d -> d.getDeliveryStatus().equals(DeliveryStatus.RECEIVED_GOODS_TYPE.getCode()))
                .collect(Collectors.toList());
        if (CollUtil.isNotEmpty(deliveryReceiptList)) {
            throw new ServiceException("当前收货单有已确认收货的，请勿重复操作");
        }
        return deliveryReceipts;
    }


    /**
     * 保存导入数据
     *
     * @param importList 导入的数据列表，包括多个 EasyPoiDeliveryReceipt 对象
     */
    private void saveImportData(List<EasyPoiDeliveryReceipt> importList) {

        // 1.统一校验
        verification(importList);

        // 2.保存数据
        List<DeliveryReceiptAddDto> deliveryReceiptAddDtos = new ArrayList<>();
        try {
            //循环转换 保存收货单和检验单
            for (EasyPoiDeliveryReceipt easyPoiDeliveryReceipt : importList) {
                DeliveryReceiptAddDto deliveryReceiptAddDto = new DeliveryReceiptAddDto();
                BeanUtils.copyProperties(easyPoiDeliveryReceipt, deliveryReceiptAddDto);
                deliveryReceiptAddDto.setId(null);
                deliveryReceiptAddDto.setCreateName(null);
                deliveryReceiptAddDto.setCreator(null);
                deliveryReceiptAddDto.setUpdateTime(null);
                deliveryReceiptAddDto.setUpdateName(null);
                deliveryReceiptAddDto.setUpdater(null);
                deliveryReceiptAddDto.setDelFlag(Boolean.FALSE);
                deliveryReceiptAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
                deliveryReceiptAddDto.setDeliveryNo(this.getNumber(NumberType.SH.getCode()));
                deliveryReceiptAddDto.setDeliveryStatus(DeliveryStatus.WAITING_FOR_RECEIVING_GOODS_TYPE.getCode());
                deliveryReceiptAddDto.setBtnsStatus(BtnStatus.AVAILABLE_STATUS.getCode());
                deliveryReceiptAddDtos.add(deliveryReceiptAddDto);
            }
            biz.batchAdd(deliveryReceiptAddDtos);

        } catch (Exception e) {
            throw new ServiceException("导入失败");
        }
    }

    /**
     * 生成编码 prefix前缀
     *
     * @param prefix 前缀
     * @return {@link String }
     * @author lifuhao
     * @date 2024/10/29 20:16:24
     */
    public String getNumber(String prefix) {

        if (StrUtil.isBlank(prefix)) {
            throw new ServiceException("标识不能为空");
        }
        String datePart = LocalDate.now().format(DATE_FORMATTER);
        SecureRandom random = new SecureRandom();
        int i = random.nextInt(9000);
        //补0
        String iStr = String.format("%04d", i);
        //生成单号
        String number = prefix + datePart + iStr;

        if (NumberType.SH.getCode().equals(prefix)) {
            List<DeliveryReceipt> deliveryReceipts = biz.queryList(DeliveryReceiptQueryDto.builder().deliveryNo(number).build());
            if (CollUtil.isNotEmpty(deliveryReceipts)) {
                getNumber(prefix);
            }
        }
        if (NumberType.RK.getCode().equals(prefix)) {
            List<InReceipt> inReceipts = inReceiptBiz.queryList(InReceiptQueryDto.builder().inReceiptCode(number).build());
            if (CollUtil.isNotEmpty(inReceipts)) {
                getNumber(prefix);
            }
        }
        if (NumberType.ZJ.getCode().equals(prefix)) {
            List<QualityReceipt> qualityReceipts = qualityReceiptBiz.queryList(QualityReceiptQueryDto.builder().qualityCode(number).build());
            if (CollUtil.isNotEmpty(qualityReceipts)) {
                getNumber(prefix);
            }
        }
        if (NumberType.DB.getCode().equals(prefix)) {
            List<TransferReceipt> transferReceipts = transferReceiptBiz.queryList(TransferReceiptQueryDto.builder().transferOrderNumber(number).build());
            if (CollUtil.isNotEmpty(transferReceipts)) {
                getNumber(prefix);
            }
        }
        return number;
    }

    /**
     * 校验数据合法性
     *
     * @param importList 待校验的EasyPoiDeliveryReceipt列表
     */
    private void verification(List<EasyPoiDeliveryReceipt> importList) {

        int count = 0;
        for (EasyPoiDeliveryReceipt easyPoiDeliveryReceipt : importList) {
            count++;
            List<String> checkedField = new ArrayList<>();
            List<String> changedField = new ArrayList<>();

            checkVerificationField(easyPoiDeliveryReceipt, changedField);

            checkReturnException(count, easyPoiDeliveryReceipt, checkedField, changedField);

        }
    }

    private void checkReturnException(int count, EasyPoiDeliveryReceipt easyPoiDeliveryReceipt, List<String> checkedField, List<String> changedField) {
        if (CollUtil.isNotEmpty(changedField)) {
            checkedField.add("第" + count + "行(" + String.join(",", changedField) + ")列为空");
        }
        if (easyPoiDeliveryReceipt.getDeliverySum().compareTo(BigDecimal.ZERO) <= 0) {
            throw new CheckedException("第" + count + "行收货总数量必须大于0");
        }

        if (CollUtil.isNotEmpty(checkedField)) {
            throw new CheckedException(String.join(",", checkedField) + ",请补齐数据");
        }

        List<DeliveryReceipt> deliveryReceipts = biz
                .queryList(DeliveryReceiptQueryDto.builder().eqProcureBatchCode(easyPoiDeliveryReceipt.getProcureBatchCode()).build());

        if (!deliveryReceipts.isEmpty()) {
            throw new ServiceException("第" + count + "行批次号已存在，请检查");
        }

        List<DataCustomerViewDto> dataCustomerViewDtos = dataCustomerClient
                .queryList(DataCustomerQueryDto.builder().eqName(easyPoiDeliveryReceipt.getCustomer()).build());

        if (CollUtil.isEmpty(dataCustomerViewDtos)) {
            throw new ServiceException("第" + count + "行供应商不存在，请检查");
        }

        List<ModelViewDto> modelViewDtos = productModelClient
                .queryAllModelList(ModelQueryDto.builder().eqModelCode(easyPoiDeliveryReceipt.getModelCode()).build());

        if (CollUtil.isEmpty(modelViewDtos)) {
            throw new ServiceException("第" + count + "行款号不存在，请检查");
        }
        if (!easyPoiDeliveryReceipt.getStyleClassifyName().equals(modelViewDtos.get(0).getStyleClassifyName())) {
            throw new ServiceException("第" + count + "行品名不匹配，请检查");
        }

        List<ModelBomViewDto> modelBomViewDtos = productModelBomClient
                .queryList(ModelBomQueryDto
                        .builder()
                        .modelId(modelViewDtos.get(0).getId())
                        .eqMaterialCode(easyPoiDeliveryReceipt.getMaterialCode())
                        .build());

        if (CollUtil.isEmpty(modelBomViewDtos)) {
            throw new ServiceException("第" + count + "行当前款号没有该物料编码，请检查");
        }

        if (easyPoiDeliveryReceipt.getMaterialName().equals(modelBomViewDtos.get(0).getMaterialName())) {
            throw new ServiceException("第" + count + "行物料名称不匹配，请检查");
        }

        List<ModelColourGroupViewDto> modelColourGroupViewDtos =
                productModelColourGroupClient
                        .queryList(ModelColourGroupQueryDto
                                .builder()
                                .modelId(modelViewDtos.get(0).getId())
                                .colourArticleNo(easyPoiDeliveryReceipt.getArticleNo())
                                .build());

        if (CollUtil.isEmpty(modelColourGroupViewDtos)) {
            throw new ServiceException("第" + count + "行当前款号没有该货号，请检查");
        }
    }

    private void checkVerificationField(EasyPoiDeliveryReceipt easyPoiDeliveryReceipt, List<String> changedField) {
        checkVerificationField(easyPoiDeliveryReceipt.getProcureCode(), changedField, "关联采购订单编号");
        checkVerificationField(easyPoiDeliveryReceipt.getProcureBatchCode(), changedField, "关联采购订单批次号");
        checkVerificationField(easyPoiDeliveryReceipt.getDeliveryDyelot(), changedField, "缸号");
        checkVerificationField(easyPoiDeliveryReceipt.getDeliverySum(), changedField, "收货总数量");
        checkVerificationField(easyPoiDeliveryReceipt.getArticleNo(), changedField, "货号");
        checkVerificationField(easyPoiDeliveryReceipt.getColor(), changedField, "颜色");
        checkVerificationField(easyPoiDeliveryReceipt.getWidth(), changedField, "门幅");
        checkVerificationField(easyPoiDeliveryReceipt.getGram(), changedField, "克重");
        checkVerificationField(easyPoiDeliveryReceipt.getPackaging(), changedField, "包装信息");
        checkVerificationField(easyPoiDeliveryReceipt.getGrade(), changedField, "等级");
        checkVerificationField(easyPoiDeliveryReceipt.getPrice(), changedField, "价格");
        checkVerificationField(easyPoiDeliveryReceipt.getUnit(), changedField, "单位");
        checkVerificationField(easyPoiDeliveryReceipt.getMaterialName(), changedField, "物料名称");
        checkVerificationField(easyPoiDeliveryReceipt.getMaterialCode(), changedField, "物料编号");
        checkVerificationField(easyPoiDeliveryReceipt.getMaterialType(), changedField, "物料类型");
        checkVerificationField(easyPoiDeliveryReceipt.getMaterialType(), changedField, "物料类型");
        checkVerificationField(easyPoiDeliveryReceipt.getModelCode(), changedField, "款号");
        checkVerificationField(easyPoiDeliveryReceipt.getStyleClassifyName(), changedField, "品名");
        checkVerificationField(easyPoiDeliveryReceipt.getCustomer(), changedField, "供应商名称");
    }

    private void checkVerificationField(Object checkFieldName, List<String> changedField, String addStr) {
        if (ObjectUtil.isEmpty(checkFieldName)) {
            changedField.add(addStr);
        }
    }
}
