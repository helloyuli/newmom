package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataDictionaryClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.wms.RelaxClothStatus;
import com.cnatii.mom.common.product.client.ShippingOrderDetailsClient;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.common.wms.dto.add.RelaxClothDetailAddDto;
import com.cnatii.mom.common.wms.dto.modify.RelaxClothDetailModifyDto;
import com.cnatii.mom.common.wms.dto.modify.RelaxClothModifyDto;
import com.cnatii.mom.common.wms.dto.query.*;
import com.cnatii.mom.common.wms.dto.view.RelaxClothDetailViewDto;
import com.cnatii.mom.common.wms.dto.view.RelaxClothViewDto;
import com.cnatii.mom.common.wms.dto.view.StockDetailsReceiptViewDto;
import com.cnatii.mom.wms.biz.*;
import com.cnatii.mom.wms.entity.*;
import com.cnatii.mom.wms.mapper.RelaxClothDetailMapper;
import com.cnatii.mom.wms.mapper.RelaxClothMapper;
import com.cnatii.mom.wms.service.RelaxClothService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * WMS松布管理 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@Service
public class RelaxClothServiceImpl implements RelaxClothService {

    @Resource
    private RelaxClothBiz biz;

    @Resource
    private RelaxClothDetailBiz relaxClothDetailBiz;

    @Resource
    private OutReceiptBiz outReceiptBiz;

    @Resource
    private ShippingOrderDetailsClient shippingOrderDetailsClient;

    @Resource
    private DeliveryReceiptBiz deliveryReceiptBiz;

    @Resource
    private StockDetailsReceiptBiz stockDetailsReceiptBiz;

    @Resource
    private StockReceiptBiz stockReceiptBiz;

    @Resource
    private InReceiptBiz inReceiptBiz;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Override
    public PageInfo<RelaxClothViewDto> queryRelaxClothPage(RelaxClothQueryDto queryRelaxClothDto) {
        PageInfo<RelaxClothViewDto> relaxClothViewDtoPageInfo = biz.queryRelaxClothPage(queryRelaxClothDto);
        if (relaxClothViewDtoPageInfo == null){
            return null;
        }
        for (RelaxClothViewDto relaxClothViewDto : relaxClothViewDtoPageInfo.getList()) {
            if(relaxClothViewDto.getRelaxClothTime()!=null&&LocalDateTime.now().isAfter(relaxClothViewDto.getRelaxClothTime())){
                relaxClothViewDto.setRelaxClothTimeColorStatus(1);
            }

            if (StrUtil.isNotBlank(relaxClothViewDto.getReason())){
                relaxClothViewDto.setRemarkList(Arrays.asList(relaxClothViewDto.getReason().split(",")));
            }


            if (relaxClothViewDto.getPickingTime() != null && relaxClothViewDto.getRelaxClothDays() != null){
//                relaxClothViewDto.setSongbuTime(relaxClothViewDto.getPickingTime().minusDays(relaxClothViewDto.getRelaxClothDays()).minusDays(1));
            }
        }

        return relaxClothViewDtoPageInfo;
    }

    /**
     * 确认松弛布
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/06/19 11:12:19
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean confirmRelaxCloth(RelaxClothModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getRelaxClothDetailPutVos())){
            throw new ServiceException("请扫描松布二维码 进行松布!");
        }
        RelaxCloth relaxCloth = biz.queryById(modifyDto.getId());
        if (relaxCloth == null){
            throw new ServiceException("未查询到松布信息!");
        }
        // 新增松布信息
        List<RelaxClothDetailModifyDto> relaxClothDetailModifyDtoList = modifyDto.getRelaxClothDetailPutVos().stream().filter(r -> StrUtil.isEmpty(r.getId())).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(relaxClothDetailModifyDtoList)){
            List<String> shippingOrderDetailsIds = relaxClothDetailModifyDtoList.stream().map(RelaxClothDetailModifyDto::getShippingOrderDetailsId).collect(Collectors.toList());

            Map<String, ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtoMap = new HashMap<>();
            if (CollUtil.isNotEmpty(shippingOrderDetailsIds)){
                List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos = shippingOrderDetailsClient.queryList(ShippingOrderDetailsQueryDto.builder().idList(shippingOrderDetailsIds).build());
                if (CollUtil.isNotEmpty(shippingOrderDetailsViewDtos)){
                    shippingOrderDetailsViewDtoMap = shippingOrderDetailsViewDtos.stream().collect(Collectors.toMap(ShippingOrderDetailsViewDto::getId, Function.identity()));
                }
            }
            for (RelaxClothDetailModifyDto relaxClothDetailModifyDto : relaxClothDetailModifyDtoList) {
                if (shippingOrderDetailsViewDtoMap.containsKey(relaxClothDetailModifyDto.getShippingOrderDetailsId())){
                    ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = shippingOrderDetailsViewDtoMap.get(relaxClothDetailModifyDto.getShippingOrderDetailsId());
                    relaxClothDetailModifyDto.setVolumeNumber(shippingOrderDetailsViewDto.getVolumeNumber());
                    relaxClothDetailModifyDto.setDeliveryDyelot(shippingOrderDetailsViewDto.getDeliveryDyelot());
                }
                if(relaxCloth.getRelaxClothDays()!=null && relaxClothDetailModifyDto.getRelaxClothStartTime()!=null) {
                    relaxClothDetailModifyDto.setRelaxClothQuietTime(relaxClothDetailModifyDto.getRelaxClothStartTime().plusHours(relaxCloth.getRelaxClothDays()));
                    relaxClothDetailModifyDto.setRelaxClothEndTime(relaxClothDetailModifyDto.getRelaxClothQuietTime());
                }
                relaxClothDetailModifyDto.setRelaxClothId(modifyDto.getId());
                relaxClothDetailModifyDto.setTenantId(TenantEnum.CHANGTING.getCode());
            }
            List<RelaxClothDetailAddDto> relaxClothDetailAddDtos = RelaxClothDetailMapper.INSTANCE.modifyDtoList2DtoList(relaxClothDetailModifyDtoList);
            relaxClothDetailBiz.batchAdd(relaxClothDetailAddDtos);
        }

        // 编辑松布的信息
        List<RelaxClothDetailModifyDto> updateRelaxClothDetailModifyDtoList = modifyDto.getRelaxClothDetailPutVos().stream().filter(r -> StrUtil.isNotEmpty(r.getId())).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(updateRelaxClothDetailModifyDtoList)){
            List<RelaxClothDetail> updateRelaxClothDetaiList = RelaxClothDetailMapper.INSTANCE.modifyDtoList2EntityList(updateRelaxClothDetailModifyDtoList);
            relaxClothDetailBiz.updateBatchById(updateRelaxClothDetaiList);
        }
        OutReceipt outReceipt = outReceiptBiz.queryById(relaxCloth.getOutReceiptId());

        List<RelaxClothDetail> relaxClothDetails = relaxClothDetailBiz.queryList(RelaxClothDetailQueryDto.builder().relaxClothId(modifyDto.getId()).build());
        BigDecimal codeLengthTotal = relaxClothDetails.stream().filter(r -> r.getCodeLength() != null)
                .map(RelaxClothDetail::getCodeLength).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
        if (codeLengthTotal.compareTo(relaxCloth.getAppNumber())>=0){
            if (outReceipt != null){
                outReceipt.setRelaxClothResultStatus(RelaxClothStatus.YES_PACK_CLOTH_STATUS.getCode());
            }
            modifyDto.setRelaxClothResultStatus(RelaxClothStatus.YES_PACK_CLOTH_STATUS.getCode());
        }else {
            if (outReceipt != null){
                outReceipt.setRelaxClothResultStatus(RelaxClothStatus.NOT_COMPLETE_PACK_CLOTH_STATUS.getCode());
            }
            modifyDto.setRelaxClothResultStatus(RelaxClothStatus.NOT_COMPLETE_PACK_CLOTH_STATUS.getCode());
        }
        biz.update(modifyDto);
        outReceiptBiz.updateById(outReceipt);
        return Boolean.TRUE;
    }

    /**
     * 松布管理导出
     *
     * @param relaxClothQueryDto 导出 查询dto
     * @param response           回答
     * @author lifuhao
     * @date 2024/06/19 17:22:52
     */
    @Override
    public void export(RelaxClothQueryDto relaxClothQueryDto, HttpServletResponse response) {
        throw new UnsupportedOperationException();
    }

    /**
     * 按id扫描码查询
     *
     * @param id 身份证件
     * @return {@link RelaxCloth }
     * @author lifuhao
     * @date 2024/06/19 20:50:20
     */
    @Override
    public RelaxClothDetail scanCodeQueryById(String id) {
        ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = shippingOrderDetailsClient.queryById(id);

        if (shippingOrderDetailsViewDto == null){
            throw new ServiceException("未查询到相关订单信息!");
        }
        List<DeliveryReceipt> deliveryReceipts = deliveryReceiptBiz.queryList(DeliveryReceiptQueryDto.builder().procureCode(shippingOrderDetailsViewDto.getOrderNumber()).build());
        if (CollUtil.isEmpty(deliveryReceipts)){
            throw new ServiceException("当前订单未入库!");
        }
        List<InReceipt> inReceipts = inReceiptBiz.queryList(InReceiptQueryDto.builder().deliveryId(deliveryReceipts.get(0).getId()).build());
        if (CollUtil.isEmpty(inReceipts)){
            throw new ServiceException("当前订单未入库!");
        }

        //TODO 请扫描对应卷物料的数据再进行松布！


        RelaxClothDetail relaxClothDetail = new RelaxClothDetail();
        relaxClothDetail.setDeliveryDyelot(shippingOrderDetailsViewDto.getDeliveryDyelot());
        relaxClothDetail.setCodeLength(shippingOrderDetailsViewDto.getPurchaseQuantity());
        relaxClothDetail.setRelaxClothStartTime(LocalDateTime.now());

        return relaxClothDetail;
    }

    /**
     * 查询列表
     *
     * @param queryRelaxClothDto 查询松弛布dto
     * @return {@link List }<{@link RelaxCloth }>
     * @author lifuhao
     * @date 2024/07/23 14:28:51
     */
    @Override
    public List<RelaxClothViewDto> queryList(RelaxClothQueryDto queryRelaxClothDto) {
        List<RelaxCloth> relaxCloths = biz.queryList(queryRelaxClothDto);
        if (CollUtil.isEmpty(relaxCloths)){
            return new ArrayList<>();
        }
        List<RelaxClothViewDto> relaxClothViewDtos = RelaxClothMapper.INSTANCE.entityList2ViewDtoList(relaxCloths);
//        for (RelaxClothViewDto relaxClothViewDto :relaxClothViewDtos) {
//            if (relaxClothViewDto.getPickingTime() != null && relaxClothViewDto.getRelaxClothDays() != null){
//                relaxClothViewDto.setSongbuTime(relaxClothViewDto.getPickingTime().minusDays(relaxClothViewDto.getRelaxClothDays()).minusDays(1));
//            }
//        }
        if (RelaxClothStatus.NOT_PACK_CLOTH_STATUS.getCode().equals(queryRelaxClothDto.getRelaxClothResultStatus())){
            relaxClothViewDtos = relaxClothViewDtos.stream()
                    .filter(r -> LocalDateTime.now().isAfter(r.getRelaxClothTime())&& !LocalDate.now().equals(r.getRelaxClothTime()))
                    .collect(Collectors.toList());
        }
        if (queryRelaxClothDto.getCompletedStatus() !=null){
            relaxClothViewDtos = relaxClothViewDtos.stream()
                    .filter(r -> LocalDateTime.now().isBefore(r.getRelaxClothTime())&& !LocalDate.now().equals(r.getRelaxClothTime()))
                    .collect(Collectors.toList());
        }

        return relaxClothViewDtos;
    }

    /**
     * 扫描码查询
     *
     * @param queryRelaxClothDto 查询松弛布dto
     * @author lifuhao
     * @date 2024/07/23 15:21:38
     */
    @Override
    public ShippingOrderDetailsViewDto scanCodeQuery(RelaxClothQueryDto queryRelaxClothDto) {
        if (StrUtil.isEmpty(queryRelaxClothDto.getId())) {
            throw new CheckedException("松布单主表id为空");
        }
        if (StrUtil.isEmpty(queryRelaxClothDto.getShippingOrderDetailsId())) {
            throw new CheckedException("请扫描松布二维码 进行松布!");
        }
        RelaxCloth relaxCloth = biz.queryById(queryRelaxClothDto.getId());
        if (relaxCloth == null) {
            throw new CheckedException("未查询到松布信息!");
        }
        ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = shippingOrderDetailsClient.queryById(queryRelaxClothDto.getShippingOrderDetailsId());
        if (shippingOrderDetailsViewDto == null) {
            throw new CheckedException("未查询到相关订单信息!");
        }
        List<DeliveryReceipt> deliveryReceipts = deliveryReceiptBiz.queryList(DeliveryReceiptQueryDto.builder().shippingOrderDetailsId(shippingOrderDetailsViewDto.getId()).build());
        if (CollUtil.isEmpty(deliveryReceipts)) {
            throw new ServiceException("当前订单未入库!");
        }
        List<InReceipt> inReceipts = inReceiptBiz.queryList(InReceiptQueryDto.builder().deliveryId(deliveryReceipts.get(0).getId()).build());
        if (CollUtil.isEmpty(inReceipts)) {
            throw new ServiceException("当前订单未入库!");
        }
        if (!relaxCloth.getArticleNo().equals(shippingOrderDetailsViewDto.getArticleNo())
                || !relaxCloth.getMaterialCode().equals(shippingOrderDetailsViewDto.getMaterialCode())) {
            throw new ServiceException("扫描二维码订单信息与松布信息不匹配! 请检查");
        }
        if (relaxCloth.getModelCode().equals(shippingOrderDetailsViewDto.getModelCode()) &&
                relaxCloth.getArticleNo().equals(shippingOrderDetailsViewDto.getArticleNo())
                && relaxCloth.getMaterialCode().equals(shippingOrderDetailsViewDto.getMaterialCode())) {
            return shippingOrderDetailsViewDto;

        }

        if (!relaxCloth.getModelCode().equals(shippingOrderDetailsViewDto.getModelCode()) &&
                relaxCloth.getArticleNo().equals(shippingOrderDetailsViewDto.getArticleNo())
                && relaxCloth.getMaterialCode().equals(shippingOrderDetailsViewDto.getMaterialCode())) {
            // 不同款 相同物料 相同货号 二次确认是否走调拨
        }

        return null;
    }

    /**
     * 扫描松弛布
     *
     * @param queryRelaxClothDto 查询松弛布dto
     * @return {@link PageInfo }<{@link RelaxClothViewDto }>
     * @author lifuhao
     * @date 2024/07/25 20:21:30
     */
    @Override
    public PageInfo<RelaxClothDetailViewDto> scanRelaxCloth(RelaxClothQueryDto queryRelaxClothDto) {
        if (StrUtil.isEmpty(queryRelaxClothDto.getId())) {
            throw new CheckedException("松布单主表id为空");
        }
        if (StrUtil.isEmpty(queryRelaxClothDto.getShippingOrderDetailsId())){
            throw new CheckedException("请扫描松布二维码 进行松布!");
        }
        RelaxCloth relaxCloth = biz.queryById(queryRelaxClothDto.getId());
        if (relaxCloth == null) {
            throw new CheckedException("未查询到松布信息!");
        }
        ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = shippingOrderDetailsClient.queryById(queryRelaxClothDto.getShippingOrderDetailsId());
        if (shippingOrderDetailsViewDto == null) {
            throw new CheckedException("未查询到相关订单信息!");
        }
        List<DeliveryReceipt> deliveryReceipts = deliveryReceiptBiz.queryList(DeliveryReceiptQueryDto.builder().shippingOrderDetailsId(shippingOrderDetailsViewDto.getId()).build());
        if (CollUtil.isEmpty(deliveryReceipts)) {
            throw new ServiceException("收货单不存在!");
        }
        DeliveryReceipt deliveryReceipt = deliveryReceipts.get(0);
        List<InReceipt> inReceipts = inReceiptBiz.queryList(InReceiptQueryDto.builder().eqDeliveryId(deliveryReceipt.getId()).build());
        if (CollUtil.isEmpty(inReceipts)) {
            throw new ServiceException("未查到入库信息");
        }
        List<StockDetailsReceipt> stockDetailsReceipts = stockDetailsReceiptBiz.queryList(StockDetailsReceiptQueryDto.builder().inReceiptId(inReceipts.get(0).getId()).build());
        if (CollUtil.isEmpty(stockDetailsReceipts)) {
            throw new ServiceException("未查到库存信息,无法进行松布!");
        }
        List<String> stockReceiptIds = stockDetailsReceipts.stream().map(StockDetailsReceipt::getStockReceiptId).distinct().collect(Collectors.toList());
        List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto.builder()
                .modelCode(deliveryReceipt.getModelCode())
                .articleNo(deliveryReceipt.getArticleNo())
                .idList(stockReceiptIds).build());
        StockReceipt stockReceipt = stockReceipts.get(0);
        List<StockDetailsReceipt> stockDetailsReceiptList =
                stockDetailsReceipts.stream().filter(s -> s.getStockReceiptId().equals(stockReceipt.getId())).collect(Collectors.toList());

        if (!deliveryReceipt.getModelCode().equals(relaxCloth.getModelCode())) {
            throw new ServiceException("松布单与扫描的款式不一致");
            //调拨
        }
        List<RelaxClothDetailViewDto> relaxClothDetailViewDtos = new ArrayList<>();
        RelaxClothDetailViewDto relaxClothDetailViewDto = new RelaxClothDetailViewDto();
        relaxClothDetailViewDto.setModelCode(deliveryReceipt.getModelCode());
        relaxClothDetailViewDto.setArticleNo(deliveryReceipt.getArticleNo());
        relaxClothDetailViewDto.setMaterialCode(stockReceipt.getMaterialCode());
        relaxClothDetailViewDto.setMaterialName(stockReceipt.getMaterialName());
        relaxClothDetailViewDto.setDeliveryDyelot(deliveryReceipt.getDeliveryDyelot());


        relaxClothDetailViewDto.setRelaxClothStartTime(LocalDateTime.now());
//        relaxClothDetailViewDto.setCodeLength(stockReceipt.getQuantity());
        relaxClothDetailViewDtos.add(relaxClothDetailViewDto);

//
//        List<StockDetailsReceiptViewDto> stockDetailsReceiptViewDtos = new ArrayList<>();
//        StockDetailsReceiptViewDto stockDetailsReceiptViewDto = new StockDetailsReceiptViewDto();
//        BeanUtils.copyProperties(stockDetailsReceiptList.get(0), stockDetailsReceiptViewDto);
//        stockDetailsReceiptViewDto.setProcureBatchCode(deliveryReceipt.getProcureBatchCode());
//        stockDetailsReceiptViewDto.setMaterialCode(stockReceipt.getMaterialCode());
//        stockDetailsReceiptViewDto.setMaterialName(stockReceipt.getMaterialName());
//        stockDetailsReceiptViewDto.setModelCode(stockReceipt.getModelCode());
//        stockDetailsReceiptViewDto.setArticleNo(stockReceipt.getArticleNo());
//        stockDetailsReceiptViewDtos.add(stockDetailsReceiptViewDto);
//
        return null;
    }

    @Override
    public Boolean update(RelaxClothModifyDto modifyDto) {
        if (CollUtil.isNotEmpty(modifyDto.getRemarkList())){
            modifyDto.setReason(StringUtils.join(modifyDto.getRemarkList(),","));
        }
        biz.update(modifyDto);

        return Boolean.TRUE;
    }
}
