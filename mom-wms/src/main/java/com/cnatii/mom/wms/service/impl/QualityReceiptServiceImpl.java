package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.nacos.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.product.RequestBtnsStatusEnum;
import com.cnatii.mom.common.enums.product.RequestStatusEnum;
import com.cnatii.mom.common.enums.product.RequestTypeEnum;
import com.cnatii.mom.common.enums.wms.*;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.client.PurchaseOrderDetailClient;
import com.cnatii.mom.common.product.client.PurchaseRequestClient;
import com.cnatii.mom.common.product.client.ShippingOrderDetailsClient;
import com.cnatii.mom.common.product.dto.add.PurchaseRequestAddDto;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.query.PurchaseRequestQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.cnatii.mom.common.product.dto.view.PurchaseRequestViewDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.wms.dto.modify.QualityReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.QualityReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.QualityReceiptViewDto;
import com.cnatii.mom.wms.biz.DeliveryReceiptBiz;
import com.cnatii.mom.wms.biz.InReceiptBiz;
import com.cnatii.mom.wms.biz.QualityReceiptBiz;
import com.cnatii.mom.wms.entity.DeliveryReceipt;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.entity.QualityReceipt;
import com.cnatii.mom.wms.mapper.QualityReceiptMapper;
import com.cnatii.mom.wms.service.QualityReceiptService;
import com.cnatii.mom.wms.vo.output.ChemicalQualityReceiptExportVo;
import com.cnatii.mom.wms.vo.output.QualityReceiptExportVo;
import com.cnatii.mom.wms.vo.output.QualityReceiptNumberGetVo;
import com.cnatii.mom.wms.vo.query.QualityReceiptNumberVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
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
 * WMS检验单 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Service
public class QualityReceiptServiceImpl implements QualityReceiptService {

    @Resource
    private QualityReceiptBiz biz;

    @Resource
    private DeliveryReceiptBiz deliveryReceiptBiz;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private PurchaseRequestClient purchaseRequestClient;

    @Resource
    private ShippingOrderDetailsClient shippingOrderDetailsClient;

    @Resource
    private PurchaseOrderDetailClient purchaseOrderDetailClient;


    /**
     * 删除质检单 逻辑删除
     *
     * @param id
     * @param userId
     * @return
     */
    @Override
    public Boolean delete(String id, String userId) {
        //删除质检单表信息
        boolean flag = biz.update(new UpdateWrapper<QualityReceipt>().lambda().set(QualityReceipt::getDelFlag, 1).set(QualityReceipt::getUpdater, userId).set(QualityReceipt::getUpdateTime, LocalDateTime.now()).eq(QualityReceipt::getId, id));
        if (!flag) {
            return false;
        }
        return true;
    }

    /**
     * 分页查询质检单列表
     *
     * @param queryQualityReceiptDto
     * @return
     */
    @Override
    public PageInfo<QualityReceiptViewDto> queryQualityReceiptPage(QualityReceiptQueryDto queryQualityReceiptDto) {

        List<String> deliveryIds = new ArrayList<>();
        // 包装 收货单的查询条件
        DeliveryReceiptQueryDto deliveryReceiptQueryDto = new DeliveryReceiptQueryDto();
        if (StrUtil.isNotBlank(queryQualityReceiptDto.getProcureCode())
                || StrUtil.isNotBlank(queryQualityReceiptDto.getProcureBatchCode())
                || StrUtil.isNotBlank(queryQualityReceiptDto.getDeliveryDyelot())
                || StrUtil.isNotBlank(queryQualityReceiptDto.getModelCode())
                || StrUtil.isNotBlank(queryQualityReceiptDto.getStyleClassifyName())
                || StrUtil.isNotBlank(queryQualityReceiptDto.getCustomer())
                || StrUtil.isNotBlank(queryQualityReceiptDto.getDeliveryNo())
                || StrUtil.isNotBlank(queryQualityReceiptDto.getVolumeNumber())) {
            deliveryReceiptQueryDto.setProcureCode(queryQualityReceiptDto.getProcureCode());
            deliveryReceiptQueryDto.setProcureBatchCode(queryQualityReceiptDto.getProcureBatchCode());
            deliveryReceiptQueryDto.setDeliveryDyelot(queryQualityReceiptDto.getDeliveryDyelot());
            deliveryReceiptQueryDto.setModelCode(queryQualityReceiptDto.getModelCode());
            deliveryReceiptQueryDto.setStyleClassifyName(queryQualityReceiptDto.getStyleClassifyName());
            deliveryReceiptQueryDto.setCustomer(queryQualityReceiptDto.getCustomer());
            deliveryReceiptQueryDto.setDeliveryDyelot(queryQualityReceiptDto.getDeliveryDyelot());
            deliveryReceiptQueryDto.setDeliveryNo(queryQualityReceiptDto.getDeliveryNo());
            deliveryReceiptQueryDto.setVolumeNumber(queryQualityReceiptDto.getVolumeNumber());

            deliveryIds = deliveryReceiptBiz.queryList(deliveryReceiptQueryDto).stream().map(DeliveryReceipt::getId).collect(Collectors.toList());

            if (CollUtil.isEmpty(deliveryIds)) {
                return null;
            }
        }

        PageInfo<QualityReceiptViewDto> pageInfo = biz.queryQualityReceiptPage(queryQualityReceiptDto.setDeliveryIdList(deliveryIds));

        if (pageInfo == null) {
            return null;
        }

        //数据填充
        extracted(pageInfo.getList());


        return pageInfo;
    }

    /**
     * 导出外观质检单列表
     *
     * @param queryVo2Dto
     * @param response
     */
    @Override
    public void appearanceExport(QualityReceiptQueryDto queryVo2Dto, HttpServletResponse response) {


        List<QualityReceipt> entityList = biz.queryList(queryVo2Dto);
        if (CollUtil.isEmpty(entityList)) {
            throw new CheckedException("无数据导出");
        }

        // wms检验异常分类
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.ABNORMAL_TYPE.getCode()).build());

        Map<String, String> abnormalTypeMap = dataDictionaryDetailViewDtos.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName));

        List<QualityReceiptExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (QualityReceipt qualityReceipt : entityList) {
            DeliveryReceipt deliveryReceipt = deliveryReceiptBiz.queryById(qualityReceipt.getDeliveryId());
            QualityReceiptExportVo qualityReceiptExportVo = QualityReceiptExportVo.builder()
                    .qualityCode(qualityReceipt.getQualityCode())
                    .procureCode(deliveryReceipt.getProcureCode())
                    .procureBatchCode(deliveryReceipt.getProcureBatchCode())
                    .deliveryDyelot(deliveryReceipt.getDeliveryDyelot())
                    .deliverySum(deliveryReceipt.getDeliverySum())
                    .articleNo(deliveryReceipt.getArticleNo())
                    .color(deliveryReceipt.getColor())
                    .width(deliveryReceipt.getWidth())
                    .gram(deliveryReceipt.getGram())
//                    .packaging(deliveryReceipt.getPackaging())
//                    .grade(deliveryReceipt.getGrade())
//                    .price(deliveryReceipt.getPrice())
                    .unit(deliveryReceipt.getUnit())
//                    .fabricTypeName(dictionNameMap.get(qualityReceipt.getFabricType()))
//                    .materialName(deliveryReceipt.getMaterialName())
//                    .materialCode(deliveryReceipt.getMaterialCode())
                    .materialType(deliveryReceipt.getMaterialType())
                    .modelCode(deliveryReceipt.getModelCode())
                    .styleClassifyName(deliveryReceipt.getStyleClassifyName())
                    .customer(deliveryReceipt.getCustomer())
                    .qualityStatus(QualityStatus.getNameByCode(qualityReceipt.getAppearanceQualityStatus()))
                    .qualityResult(QualityResult.getNameByCode(qualityReceipt.getAppearanceQualityResult()))
                    .qualityDispose(qualityReceipt.getAppearanceQualityDispose())
                    .relaxClothDays(qualityReceipt.getRelaxClothDays())
                    .remarks(qualityReceipt.getAppearanceRemarks())
                    .estimatedLossRatio(qualityReceipt.getEstimatedLossRatio())
                    .estimatedLossQuantity(qualityReceipt.getEstimatedLossQuantity())
                    .abnormalClassification(abnormalTypeMap.containsKey(qualityReceipt.getAbnormalClassification()) ?
                            abnormalTypeMap.get(qualityReceipt.getAbnormalClassification()) : "")
                    .abnormalDescription(qualityReceipt.getAbnormalDescription())
                    .qualityUser(qualityReceipt.getAppearanceQualityUser())
                    .qualityTime(qualityReceipt.getAppearanceQualityTime())
                    .updateUser(qualityReceipt.getUpdateName())
                    .updateTime(qualityReceipt.getUpdateTime())
                    .build();

            list.add(qualityReceiptExportVo);

        }

        //导出数据
        ExcelUtil.exportExcel(list, "外观检验单信息导出", QualityReceiptExportVo.class, response);

    }

    /**
     * 外观质检单确认
     *
     * @param modifyDto
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean appearanceConfirmCheck(QualityReceiptModifyDto modifyDto) {

        if (StrUtil.isBlank(modifyDto.getId())) {
            throw new CheckedException("质检单id不能为空");
        }

        QualityReceipt qualityReceipt = biz.queryById(modifyDto.getId());
        if (Objects.isNull(qualityReceipt)) {
            throw new CheckedException("质检单不存在");
        }

        DeliveryReceipt deliveryReceipt = deliveryReceiptBiz.queryById(qualityReceipt.getDeliveryId());
        if (Objects.isNull(deliveryReceipt)) {
            throw new CheckedException("当前质检单对应的收货单不存在");
        }

        if (QualityResult.UNQUALIFIED_TYPE.getCode().equals(modifyDto.getAppearanceQualityResult()) && CollUtil.isEmpty(modifyDto.getAbnormalClassificationList())){
            throw new CheckedException("不合格，异常分类必填");
        }

        if ((QualityResult.CONCESSION_ACCEPTANCE_TYPE.getCode().equals(modifyDto.getAppearanceQualityResult()))
                && (modifyDto.getEstimatedLossRatio()==null || CollUtil.isEmpty(modifyDto.getAbnormalClassificationList()))) {
            throw new CheckedException("让步接收，异常分类和预估损耗必填");
        }

        qualityReceipt.setAppearanceQualityStatus(QualityStatus.QUALITY_STATUS_OK.getCode());
        qualityReceipt.setAppearanceQualityResult(modifyDto.getAppearanceQualityResult());
        qualityReceipt.setAppearanceQualityDispose(modifyDto.getAppearanceQualityDispose());
        qualityReceipt.setRelaxClothStatus(modifyDto.getRelaxClothStatus());
        qualityReceipt.setRelaxClothDays(modifyDto.getRelaxClothDays());
        qualityReceipt.setAppearanceRemarks(modifyDto.getAppearanceRemarks());
        qualityReceipt.setEstimatedLossRatio(modifyDto.getEstimatedLossRatio());
        qualityReceipt.setEstimatedLossQuantity(modifyDto.getEstimatedLossQuantity());
        if (CollUtil.isNotEmpty(modifyDto.getAbnormalClassificationList())) {
            qualityReceipt.setAbnormalClassification(StringUtils.join(modifyDto.getAbnormalClassificationList(), ","));
        }
        qualityReceipt.setAbnormalDescription(modifyDto.getAbnormalDescription());
        qualityReceipt.setAppearanceQualityUser(modifyDto.getCreateName());
        qualityReceipt.setAppearanceQualityTime(LocalDateTime.now());


        deliveryReceipt.setQualityStatus(modifyDto.getAppearanceQualityResult());
        deliveryReceipt.setQualityDispose(modifyDto.getAppearanceQualityDispose());
        deliveryReceipt.setRelaxClothStatus(modifyDto.getRelaxClothStatus());
        deliveryReceipt.setRelaxClothDays(modifyDto.getRelaxClothDays());

        // 走让步接收流程
        if ((QualityResult.CONCESSION_ACCEPTANCE_TYPE.getCode().equals(modifyDto.getAppearanceQualityResult()))){
            ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = shippingOrderDetailsClient.queryById(qualityReceipt.getShippingOrderDetailsId());
            if (shippingOrderDetailsViewDto!= null){
                List<PurchaseOrderDetailViewDto> purchaseOrderDetailViewDtos = purchaseOrderDetailClient.queryList(PurchaseOrderDetailQueryDto.builder().eqPurchaseOrderNumber(shippingOrderDetailsViewDto.getOrderNumber())
                        .rowNo(Integer.valueOf(deliveryReceipt.getProcureBatchCode())).build());
                if (CollUtil.isNotEmpty(purchaseOrderDetailViewDtos)){
                    PurchaseOrderDetailViewDto purchaseOrderDetailViewDto = purchaseOrderDetailViewDtos.get(0);
                    PurchaseRequestAddDto purchaseRequestAddDto = new PurchaseRequestAddDto();
                    purchaseRequestAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
                    purchaseRequestAddDto.setRequestNumber(getRequestNumber("CQ"));
                    purchaseRequestAddDto.setProcurementOrderId(purchaseOrderDetailViewDto.getProcurementOrderId());
                    purchaseRequestAddDto.setModelId(purchaseOrderDetailViewDto.getModelId());
                    purchaseRequestAddDto.setModelCode(purchaseOrderDetailViewDto.getModelCode());
                    purchaseRequestAddDto.setQuarterDictionaryDetailName(purchaseOrderDetailViewDto.getQuarterDictionaryDetailName());
                    purchaseRequestAddDto.setQuarterDictionaryDetailCode(purchaseOrderDetailViewDto.getQuarterDictionaryDetailCode());
                    purchaseRequestAddDto.setStyleClassifyName(purchaseOrderDetailViewDto.getStyleClassifyName());
                    purchaseRequestAddDto.setArticleNo(purchaseOrderDetailViewDto.getArticleNo());
                    purchaseRequestAddDto.setMaterialsFactory(purchaseOrderDetailViewDto.getMaterialsFactory());
                    purchaseRequestAddDto.setRequestStatus(RequestStatusEnum.PENDING_APPROVAL.getCode());
                    purchaseRequestAddDto.setSelectParam(purchaseRequestAddDto.getRequestNumber() + "_" + purchaseRequestAddDto.getModelCode() + "_" + purchaseRequestAddDto.getStyleClassifyName());
                    purchaseRequestAddDto.setRequestType(RequestTypeEnum.LET_GO.getCode());
                    purchaseRequestAddDto.setQualityId(qualityReceipt.getId());
                    purchaseRequestAddDto.setBtnsStatus(RequestBtnsStatusEnum.YES_BUTTON.getCode());
                    purchaseRequestClient.add(purchaseRequestAddDto);
                }
            }
        }

        // 修改质检单表信息
        biz.updateById(qualityReceipt);
        // 修改收货单表信息
        deliveryReceiptBiz.updateById(deliveryReceipt);

        return true;
    }

    /**
     * 理化确认检查
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/06/11 20:08:12
     */
    @Override
    public Boolean chemicalConfirmCheck(QualityReceiptModifyDto modifyDto) {

        if (StrUtil.isBlank(modifyDto.getId())) {
            throw new CheckedException("质检单id不能为空");
        }

        QualityReceipt qualityReceipt = biz.queryById(modifyDto.getId());
        if (Objects.isNull(qualityReceipt)) {
            throw new CheckedException("质检单不存在");
        }

        DeliveryReceipt deliveryReceipt = deliveryReceiptBiz.queryById(qualityReceipt.getDeliveryId());
        if (Objects.isNull(deliveryReceipt)) {
            throw new CheckedException("当前质检单对应的收货单不存在");
        }
        qualityReceipt.setChemicalQualityStatus(QualityStatus.QUALITY_STATUS_OK.getCode());
        qualityReceipt.setChemicalQualityResult(modifyDto.getChemicalQualityResult());
        qualityReceipt.setChemicalQualityDispose(modifyDto.getChemicalQualityDispose());
        qualityReceipt.setRelaxClothStatus(modifyDto.getRelaxClothStatus());
        qualityReceipt.setRelaxClothDays(modifyDto.getRelaxClothDays());
        qualityReceipt.setChemicalRemarks(modifyDto.getChemicalRemarks());
        qualityReceipt.setChemicalQualityUser(LoginHelper.getUsername());
        qualityReceipt.setChemicalQualityTime(LocalDateTime.now());

        // 修改质检单表信息
        biz.updateById(qualityReceipt);

        return true;
    }


    /**
     * 取消检验处理
     *
     * @param id
     * @return
     */
    @Override
    public Boolean appearanceCancelCheck(String id) {

        if (StrUtil.isBlank(id)) {
            throw new CheckedException("质检单id不能为空");
        }

        QualityReceipt qualityReceipt = biz.queryById(id);
        if (Objects.isNull(qualityReceipt)) {
            throw new CheckedException("质检单不存在");
        }

        if (qualityReceipt.getAppearanceQualityStatus() == QualityStatus.QUALITY_STATUS_NOT_OK.getCode()) {
            throw new CheckedException("当前质检单未确认 无法取消");
        }

        DeliveryReceipt deliveryReceipt = deliveryReceiptBiz.queryById(qualityReceipt.getDeliveryId());
        if (Objects.isNull(deliveryReceipt)) {
            throw new CheckedException("当前质检单对应的收货单不存在");
        }

        List<PurchaseRequestViewDto> purchaseRequestViewDtos = purchaseRequestClient.queryList(PurchaseRequestQueryDto.builder().qualityId(id).build());
        if (CollUtil.isNotEmpty(purchaseRequestViewDtos)){
            throw new CheckedException("当前检验单已经生成让步接收特殊申请单，无法取消");
        }

//        List<InReceipt> inReceipts = inReceiptBiz.queryList(InReceiptQueryDto.builder().eqDeliveryId(deliveryReceipt.getId()).build());
//        if (CollUtil.isNotEmpty(inReceipts)) {
//            throw new CheckedException("当前质检单对应的收货单已经生成入库单，无法取消检验");
//        }


        UpdateWrapper<QualityReceipt> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id", id).set("appearance_quality_status", QualityStatus.QUALITY_STATUS_NOT_OK.getCode())
                .set("appearance_quality_result", null).set("appearance_quality_dispose", "").set("appearance_remarks", "")
                .set("estimated_loss_ratio", null).set("estimated_loss_quantity", null).set("abnormal_classification", null)
                .set("abnormal_description", null).set("relax_cloth_status", null).set("relax_cloth_days", null).set("btns_status", BtnStatus.AVAILABLE_STATUS.getCode());
        biz.update(updateWrapper);

        UpdateWrapper<DeliveryReceipt> deliveryReceiptUpdateWrapper = new UpdateWrapper<>();
        deliveryReceiptUpdateWrapper.eq("id", deliveryReceipt.getId()).set("quality_status", null)
                .set("quality_dispose", null).set("relax_cloth_status", null).set("relax_cloth_days", null);
        deliveryReceiptBiz.update(deliveryReceiptUpdateWrapper);
        return true;
    }

    /**
     * 理化取消检查
     *
     * @param id 身份证件
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/06/11 20:24:14
     */
    @Override
    public Boolean chemicalCancelCheck(String id) {
        if (StrUtil.isBlank(id)) {
            throw new CheckedException("质检单id不能为空");
        }

        QualityReceipt qualityReceipt = biz.queryById(id);
        if (Objects.isNull(qualityReceipt)) {
            throw new CheckedException("质检单不存在");
        }

        if (qualityReceipt.getChemicalQualityStatus() == QualityStatus.QUALITY_STATUS_NOT_OK.getCode()) {
            throw new CheckedException("当前质检单未确认 无法取消");
        }

        DeliveryReceipt deliveryReceipt = deliveryReceiptBiz.queryById(qualityReceipt.getDeliveryId());
        if (Objects.isNull(deliveryReceipt)) {
            throw new CheckedException("当前质检单对应的收货单不存在");
        }

//        List<InReceipt> inReceipts = inReceiptBiz.queryList(InReceiptQueryDto.builder().eqDeliveryId(deliveryReceipt.getId()).build());
//        if (CollUtil.isNotEmpty(inReceipts)) {
//            throw new CheckedException("当前质检单对应的收货单已经生成入库单，无法取消检验");
//        }

        UpdateWrapper<QualityReceipt> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id", id).set("chemical_quality_status", QualityStatus.QUALITY_STATUS_NOT_OK.getCode())
                .set("chemical_quality_result", null).set("chemical_quality_dispose", "").set("chemical_remarks", "");
        biz.update(updateWrapper);

        return true;
    }

    /**
     * 理化检验导出
     *
     * @param qualityReceiptQueryDto 理化检验导出dto
     * @param response               回答
     * @author lifuhao
     * @date 2024/06/11 21:03:30
     */
    @Override
    public void chemicalExport(QualityReceiptQueryDto qualityReceiptQueryDto, HttpServletResponse response) {
        List<QualityReceipt> entityList = biz.queryList(qualityReceiptQueryDto);
        if (CollUtil.isEmpty(entityList)) {
            throw new CheckedException("无数据导出");
        }
        List<ChemicalQualityReceiptExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (QualityReceipt qualityReceipt : entityList) {
            DeliveryReceipt deliveryReceipt = deliveryReceiptBiz.queryById(qualityReceipt.getDeliveryId());
            ChemicalQualityReceiptExportVo chemicalQualityReceiptExportVo = ChemicalQualityReceiptExportVo.builder()
                    .qualityCode(qualityReceipt.getQualityCode())
                    .procureCode(deliveryReceipt.getProcureCode())
                    .procureBatchCode(deliveryReceipt.getProcureBatchCode())
                    .deliveryDyelot(deliveryReceipt.getDeliveryDyelot())
                    .deliverySum(deliveryReceipt.getDeliverySum())
                    .articleNo(deliveryReceipt.getArticleNo())
                    .color(deliveryReceipt.getColor())
                    .width(deliveryReceipt.getWidth())
                    .gram(deliveryReceipt.getGram())
//                    .packaging(deliveryReceipt.getPackaging())
//                    .grade(deliveryReceipt.getGrade())
//                    .price(deliveryReceipt.getPrice())
                    .unit(deliveryReceipt.getUnit())
//                    .materialName(deliveryReceipt.getMaterialName())
//                    .materialCode(deliveryReceipt.getMaterialCode())
                    .materialType(deliveryReceipt.getMaterialType())
                    .modelCode(deliveryReceipt.getModelCode())
                    .styleClassifyName(deliveryReceipt.getStyleClassifyName())
                    .customer(deliveryReceipt.getCustomer())
                    .qualityStatus(QualityStatus.getNameByCode(qualityReceipt.getChemicalQualityStatus()))
                    .qualityResult(QualityResult.getNameByCode(qualityReceipt.getChemicalQualityResult()))
                    .qualityDispose(qualityReceipt.getChemicalQualityDispose())
                    .relaxClothDays(qualityReceipt.getRelaxClothDays())
                    .qualityUser(qualityReceipt.getChemicalQualityUser())
                    .qualityTime(qualityReceipt.getChemicalQualityTime())
                    .remarks(qualityReceipt.getAppearanceRemarks())
                    .updateUser(qualityReceipt.getUpdateName())
                    .updateTime(qualityReceipt.getUpdateTime())
                    .build();

            list.add(chemicalQualityReceiptExportVo);

        }

        //导出数据
        ExcelUtil.exportExcel(list, "理化检验单信息导出", ChemicalQualityReceiptExportVo.class, response);
    }

    /**
     * 计算损耗
     *
     * @param qualityReceiptNumberVo 质量收据编号vo
     * @return {@link String }
     * @author lifuhao
     * @date 2024/07/01 21:53:30
     */
    @Override
    public QualityReceiptNumberGetVo calculateLosses(QualityReceiptNumberVo qualityReceiptNumberVo) {
        QualityReceiptNumberGetVo qualityReceiptNumberGetVo = new QualityReceiptNumberGetVo();
        if (qualityReceiptNumberVo.getDeliverySum() == null || qualityReceiptNumberVo.getEstimatedLossRatio() == null) {
            qualityReceiptNumberGetVo.setEstimatedLossQuantity(BigDecimal.ZERO);
        }
        if (qualityReceiptNumberVo.getEstimatedLossRatio().compareTo(BigDecimal.ZERO) <= 0) {
            qualityReceiptNumberGetVo.setEstimatedLossQuantity(qualityReceiptNumberVo.getDeliverySum()!= null? qualityReceiptNumberVo.getDeliverySum() : BigDecimal.ZERO);
        }
        if (qualityReceiptNumberVo.getDeliverySum().compareTo(BigDecimal.ZERO) <= 0) {
            qualityReceiptNumberGetVo.setEstimatedLossQuantity(BigDecimal.ZERO);
        }
        if (qualityReceiptNumberVo.getDeliverySum() != null && qualityReceiptNumberVo.getEstimatedLossRatio() != null
        && qualityReceiptNumberVo.getDeliverySum().compareTo(BigDecimal.ZERO) > 0 && qualityReceiptNumberVo.getEstimatedLossRatio().compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal ratio = qualityReceiptNumberVo.getEstimatedLossRatio().divide(new BigDecimal(100)).setScale(2, BigDecimal.ROUND_HALF_UP);
            if (ratio.compareTo(BigDecimal.ZERO) > 0){
                BigDecimal estimatedLossQuantity = qualityReceiptNumberVo.getDeliverySum().multiply(ratio).setScale(2, BigDecimal.ROUND_HALF_UP);
                qualityReceiptNumberGetVo.setEstimatedLossQuantity(estimatedLossQuantity);
            }
        }

        return qualityReceiptNumberGetVo;
    }

    @Override
    public List<QualityReceiptViewDto> queryList(QualityReceiptQueryDto queryQualityReceiptDto) {
        List<QualityReceipt> qualityReceipts = biz.queryList(queryQualityReceiptDto);
        if (CollUtil.isEmpty(qualityReceipts)){
            return new ArrayList<>();
        }
        List<QualityReceiptViewDto> qualityReceiptViewDtos = QualityReceiptMapper.INSTANCE.entityList2ViewDtoList(qualityReceipts);
        extracted(qualityReceiptViewDtos);
        return qualityReceiptViewDtos;
    }


    /**
     * 检验单数据填充方法
     *
     * @param qualityReceiptViewDtoList
     */
    private void extracted(List<QualityReceiptViewDto> qualityReceiptViewDtoList) {

        // 获取数据字典 面料类型
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.KNITTING.getCode()).build());
        // 获取数据字典 异常类型
        List<DataDictionaryDetailViewDto> abnormalTypeDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.ABNORMAL_TYPE.getCode()).build());

        Map<String, String> dictionNameMap = dataDictionaryDetailViewDtos.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName));
        Map<String, String> abnormalTypeDetailMap = abnormalTypeDetailViewDtos.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName));
        List<String> deliveryIdList = qualityReceiptViewDtoList.stream().map(QualityReceiptViewDto::getDeliveryId).distinct().collect(Collectors.toList());
        List<DeliveryReceipt> deliveryReceipts = deliveryReceiptBiz.queryList(DeliveryReceiptQueryDto.builder().idList(deliveryIdList).build());
        Map<String, DeliveryReceipt> deliveryReceiptMap = new HashMap<>();
        if (CollUtil.isNotEmpty(deliveryReceipts)) {
            deliveryReceiptMap = deliveryReceipts.stream().collect(Collectors.toMap(DeliveryReceipt::getId, Function.identity()));
        }
        for (QualityReceiptViewDto qualityReceiptViewDto : qualityReceiptViewDtoList) {
            if (dictionNameMap.containsKey(qualityReceiptViewDto.getFabricType())) {
                qualityReceiptViewDto.setFabricTypeName(dictionNameMap.get(qualityReceiptViewDto.getFabricType()));
            }
            if (deliveryReceiptMap.containsKey(qualityReceiptViewDto.getDeliveryId())) {
                DeliveryReceipt deliveryReceipt = deliveryReceiptMap.get(qualityReceiptViewDto.getDeliveryId());
                qualityReceiptViewDto.setProcureCode(deliveryReceipt.getProcureCode());
                qualityReceiptViewDto.setProcureBatchCode(deliveryReceipt.getProcureBatchCode());
                qualityReceiptViewDto.setDeliveryDyelot(deliveryReceipt.getDeliveryDyelot());
                qualityReceiptViewDto.setDeliverySum(deliveryReceipt.getDeliverySum());
                qualityReceiptViewDto.setArticleNo(deliveryReceipt.getArticleNo());
                qualityReceiptViewDto.setColor(deliveryReceipt.getColor());
                qualityReceiptViewDto.setWidth(deliveryReceipt.getWidth());
                qualityReceiptViewDto.setGram(deliveryReceipt.getGram());
                qualityReceiptViewDto.setPackaging(deliveryReceipt.getPackaging());
                qualityReceiptViewDto.setGrade(deliveryReceipt.getGrade());
                qualityReceiptViewDto.setPrice(deliveryReceipt.getPrice());
                qualityReceiptViewDto.setUnit(deliveryReceipt.getUnit());
                qualityReceiptViewDto.setMaterialName(deliveryReceipt.getMaterialName());
                qualityReceiptViewDto.setMaterialCode(deliveryReceipt.getMaterialCode());
                qualityReceiptViewDto.setMaterialType(deliveryReceipt.getMaterialType());
                qualityReceiptViewDto.setModelCode(deliveryReceipt.getModelCode());
                qualityReceiptViewDto.setStyleClassifyName(deliveryReceipt.getStyleClassifyName());
                qualityReceiptViewDto.setCustomer(deliveryReceipt.getCustomer());
                qualityReceiptViewDto.setDeliveryNo(deliveryReceipt.getDeliveryNo());
                qualityReceiptViewDto.setMaterialTypeName(DeliveryMaterialType.getNameByCode(deliveryReceipt.getMaterialType()));
                qualityReceiptViewDto.setVolumeNumber(deliveryReceipt.getVolumeNumber());
            }
            qualityReceiptViewDto.setAppearanceQualityStatusName(QualityStatus.getNameByCode(qualityReceiptViewDto.getAppearanceQualityStatus()));
            qualityReceiptViewDto.setAppearanceQualityResultName(QualityResult.getNameByCode(qualityReceiptViewDto.getAppearanceQualityResult()));
            qualityReceiptViewDto.setChemicalQualityStatusName(QualityStatus.getNameByCode(qualityReceiptViewDto.getChemicalQualityStatus()));
            qualityReceiptViewDto.setChemicalQualityResultName(QualityResult.getNameByCode(qualityReceiptViewDto.getChemicalQualityResult()));

            List<String> classificationName = new ArrayList<>();
            if (StrUtil.isNotBlank(qualityReceiptViewDto.getAbnormalClassification())) {
                List<String> codeList = Arrays.asList(qualityReceiptViewDto.getAbnormalClassification().split(","));
                for (String code : codeList) {
                    if (abnormalTypeDetailMap.containsKey(code)) {
                        classificationName.add(abnormalTypeDetailMap.get(code));
                    }
                }
            }
            if (CollUtil.isNotEmpty(classificationName)) {
                qualityReceiptViewDto.setAbnormalClassificationName(StringUtils.join(classificationName, ","));
            }
        }
    }


    /**
     * 采购申请单号，根据规则自动生成（规则FH+4位年+2位月+2位日+4位流水号，例如：CQ202403010001）
     *
     * @param prefix 标识
     * @return {@link String}
     */
    private String getRequestNumber(String prefix) {

        if (StrUtil.isBlank(prefix)) {
            throw new ServiceException("标识不能为空");
        }
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        SecureRandom random = new SecureRandom();
        int i = random.nextInt(9000);
        //补0
        String iStr = String.format("%04d", i);
        //生成单号
        String requestNumber = prefix + datePart + iStr;

        List<PurchaseRequestViewDto> purchaseRequests = purchaseRequestClient.queryList(PurchaseRequestQueryDto.builder().eqRequestNumber(requestNumber).build());
        if (CollUtil.isNotEmpty(purchaseRequests)) {
            getRequestNumber(prefix);
        }
        return requestNumber;
    }
}
