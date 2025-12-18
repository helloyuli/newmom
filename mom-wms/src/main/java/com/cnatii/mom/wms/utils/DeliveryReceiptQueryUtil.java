package com.cnatii.mom.wms.utils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.data.client.DataMaterialClient;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.enums.product.ShippingOrderDeliveryStatusEnum;
import com.cnatii.mom.common.enums.wms.*;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.ShippingOrderClient;
import com.cnatii.mom.common.product.client.ShippingOrderDetailsClient;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderViewDto;
import com.cnatii.mom.common.wms.dto.query.*;
import com.cnatii.mom.common.wms.dto.view.DeliveryReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.ReturnTaskDetailsReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.StockDetailsReceiptViewDto;
import com.cnatii.mom.wms.biz.*;
import com.cnatii.mom.wms.entity.*;
import com.cnatii.mom.wms.service.ReturnTaskDetailsReceiptService;
import com.cnatii.mom.wms.service.StockDetailsReceiptService;
import com.cnatii.mom.wms.vo.output.DeliveryReceiptExportVo;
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

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DeliveryReceiptQueryUtil {

    private final DeliveryReceiptBiz biz;
    private final InReceiptBiz inReceiptBiz;
    private final DeliveryReceiptBiz deliveryReceiptBiz;
    private final OutReceiptBiz outReceiptBiz;
    private final RelaxClothBiz relaxClothBiz;
    private final RelaxClothDetailBiz relaxClothDetailBiz;
    private final StockDetailsReceiptService stockDetailsReceiptService;
    private final QualityReceiptBiz qualityReceiptBiz;
    private final ReturnTaskDetailsReceiptService returnTaskDetailsReceiptService;
    @Resource
    private final ShippingOrderDetailsClient shippingOrderDetailsClient;
    @Resource
    private final ShippingOrderClient shippingOrderClient;
    @Resource
    private final DataMaterialClient dataMaterialClient;
    // 栈板管理收货状态 栈板管理分配状态
    // 待收货/待分配
    private static final Integer PALLET_STATUS_ALL_NOT_RECEIVED = 0;
    // 已收货/已分配
    private static final Integer PALLET_STATUS_ALL_RECEIVED = 1;
    // 部分收货
    private static final Integer PALLET_STATUS_PARTIAL_RECEIVED = 2;

    /**
     * 收货单分页查询数据处理
     *
     * @param queryDeliveryReceiptDto 查询收货单的条件DTO
     * @return 返回分页信息
     */
    public PageInfo<DeliveryReceiptViewDto> queryDeliveryReceiptPage(DeliveryReceiptQueryDto queryDeliveryReceiptDto) {

        //初始化查询条件
        if (initializeQuery(queryDeliveryReceiptDto)){
            return null;
        }

        PageInfo<DeliveryReceiptViewDto> pageInfo = biz.queryDeliveryReceiptPage(queryDeliveryReceiptDto);
        if (pageInfo == null) {
            return null;
        }

        // 初始化响应参数
        initParameters(pageInfo.getList());

        return pageInfo;
    }
    /**
     * 导出收货单信息
     *
     * @param queryVo2Dto 查询条件对象，用于过滤和分页导出收货单信息
     * @param response    响应对象，用于写入导出的数据
     */
    public void export(DeliveryReceiptQueryDto queryVo2Dto, HttpServletResponse response) {
        PageInfo<DeliveryReceiptViewDto> entityList = biz.queryDeliveryReceiptPage(queryVo2Dto);
        if (entityList == null) {
            throw new CheckedException("无数据导出");
        }

        Map<String, ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtoMap = new HashMap<>();
        List<String> deliveryIds = entityList.getList().stream().map(DeliveryReceiptViewDto::getShippingOrderDetailsId).distinct().collect(Collectors.toList());
        List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos = shippingOrderDetailsClient.queryList(ShippingOrderDetailsQueryDto.builder().idList(deliveryIds).build());
        if (CollUtil.isNotEmpty(shippingOrderDetailsViewDtos)) {
            shippingOrderDetailsViewDtoMap = shippingOrderDetailsViewDtos.stream().collect(Collectors.toMap(ShippingOrderDetailsViewDto::getId, Function.identity()));
        }

        List<DeliveryReceiptExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (DeliveryReceiptViewDto deliveryReceipt : entityList.getList()) {
            DeliveryReceiptExportVo deliveryReceiptExportVo = new DeliveryReceiptExportVo();
            BeanUtils.copyProperties(deliveryReceipt, deliveryReceiptExportVo);
            deliveryReceiptExportVo.setDeliveryStatus(DeliveryStatus.getNameByCode(deliveryReceipt.getDeliveryStatus()));
            deliveryReceiptExportVo.setQualityStatus(QualityResult.getNameByCode(deliveryReceipt.getQualityStatus()));
            if (shippingOrderDetailsViewDtoMap.containsKey(deliveryReceipt.getShippingOrderDetailsId())) {
                ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = shippingOrderDetailsViewDtoMap.get(deliveryReceipt.getShippingOrderDetailsId());
                deliveryReceiptExportVo.setDeliveryTime(shippingOrderDetailsViewDto.getDeliveryTime());
                deliveryReceiptExportVo.setDeliveryShipper(shippingOrderDetailsViewDto.getDeliveryShipper());
            }
            list.add(deliveryReceiptExportVo);
        }

        //导出数据
        ExcelUtil.exportExcel(list, "收货单信息导出", DeliveryReceiptExportVo.class, response);
    }

    /**
     * 收据统计
     *
     * @param queryDeliveryReceiptDto 查询交货收据dto
     * @return {@link PageInfo }<{@link DeliveryReceiptViewDto }>
     * @author lifuhao
     * @date 2024/07/09 10:30:53
     */
    public PageInfo<DeliveryReceiptViewDto> receiptStatistics(DeliveryReceiptQueryDto queryDeliveryReceiptDto) {
        //获取查询日期区间
        if (CollUtil.isNotEmpty(queryDeliveryReceiptDto.getCreateDateList())) {
            List<String> dayDates = queryDeliveryReceiptDto.getCreateDateList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0)).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1)).atStartOfDay();
            queryDeliveryReceiptDto.setStartUpdateTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryDeliveryReceiptDto.setEndUpdateTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }

        List<DeliveryReceiptViewDto> deliveryReceipts = biz.getReceiptStatistics(queryDeliveryReceiptDto);
        if (deliveryReceipts == null) {
            return null;
        }

        // 获取收货单键值对 key:收货单号
        Map<String, List<DeliveryReceipt>> deliveryReceiptMap = new HashMap<>();
        List<String> deliveryNoList = deliveryReceipts.stream().map(DeliveryReceiptViewDto::getDeliveryNo).distinct().toList();
        List<DeliveryReceipt> deliveryReceiptList = biz.queryList(DeliveryReceiptQueryDto.builder().deliveryNoList(deliveryNoList).build());
        if (CollUtil.isNotEmpty(deliveryReceiptList)) {
            deliveryReceiptMap = deliveryReceiptList.stream().collect(Collectors.groupingBy(DeliveryReceipt::getDeliveryNo));
        }

        // 最后封装数据
        for (DeliveryReceiptViewDto deliveryReceiptViewDto : deliveryReceipts) {
            deliveryReceiptViewDto.setPurchaseQuantity(deliveryReceiptViewDto.getOrderConverNumber());
            if (deliveryReceiptViewDto.getPurchaseQuantity() != null && deliveryReceiptViewDto.getDeliverySum() != null) {
                String residueQuantity = deliveryReceiptViewDto.getPurchaseQuantity().subtract(deliveryReceiptViewDto.getDeliverySum()).stripTrailingZeros().toPlainString();
                deliveryReceiptViewDto.setResidueQuantity(new BigDecimal(residueQuantity));
            }
            if (deliveryReceiptMap.containsKey(deliveryReceiptViewDto.getDeliveryNo())) {
                DeliveryReceipt deliveryReceipt = deliveryReceiptMap.get(deliveryReceiptViewDto.getDeliveryNo()).get(0);
                deliveryReceiptViewDto.setDeliveryShipper(deliveryReceipt.getCreateName());
                deliveryReceiptViewDto.setDeliveryTime(deliveryReceipt.getCreateTime());
                deliveryReceiptViewDto.setUpdater(deliveryReceipt.getUpdater());
                deliveryReceiptViewDto.setUpdateTime(deliveryReceipt.getUpdateTime());
                deliveryReceiptViewDto.setUpdateName(deliveryReceipt.getUpdateName());
            }
        }

        //计算分页数据
        PageInfo<DeliveryReceiptViewDto> pageInfo = new PageInfo<>();
        pageInfo.setPageNum(queryDeliveryReceiptDto.getIndex());
        pageInfo.setPageSize(queryDeliveryReceiptDto.getSize());
        pageInfo.setTotal(deliveryReceipts.size());
        pageInfo.setPages((int) Math.ceil((double) deliveryReceipts.size() / queryDeliveryReceiptDto.getSize()));
        if (deliveryReceipts.size() > queryDeliveryReceiptDto.getSize()) {
            pageInfo.setList(deliveryReceipts.subList((queryDeliveryReceiptDto.getIndex() - 1) * queryDeliveryReceiptDto.getSize(), queryDeliveryReceiptDto.getSize()));
        } else {
            pageInfo.setList(deliveryReceipts.subList((queryDeliveryReceiptDto.getIndex() - 1) * deliveryReceipts.size(), deliveryReceipts.size()));
        }

        return pageInfo;
    }
    /**
     * 收货统计导出
     *
     * @param deliveryReceiptQueryDto 收货查询dto
     * @param response                回答
     * @author lifuhao
     * @date 2024/07/09 16:03:19
     */
    public void receiptExport(DeliveryReceiptQueryDto deliveryReceiptQueryDto, HttpServletResponse response) {
        PageInfo<DeliveryReceiptViewDto> deliveryReceiptViewDtoPageInfo = receiptStatistics(deliveryReceiptQueryDto);
        if (deliveryReceiptViewDtoPageInfo == null) {
            throw new CheckedException("无数据导出");
        }
        List<DeliveryReceiptExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (DeliveryReceiptViewDto deliveryReceipt : deliveryReceiptViewDtoPageInfo.getList()) {
            DeliveryReceiptExportVo deliveryReceiptExportVo = new DeliveryReceiptExportVo();
            BeanUtil.copyProperties(deliveryReceipt, deliveryReceiptExportVo);
            list.add(deliveryReceiptExportVo);
        }
        //导出数据
        ExcelUtil.exportExcel(list, "收货统计导出", DeliveryReceiptExportVo.class, response);
    }

    /**
     * 公共扫描接口
     *
     * @param scanCodeQueryVo 扫描码查询vo
     * @return {@link List }<{@link ShippingOrderDetailsViewDto }>
     * @author lifuhao
     * @date 2024/07/25 20:54:09
     */
    @Transactional(rollbackFor = Exception.class)
    public List<ShippingOrderDetailsViewDto> publicScanningInterface(ScanCodeQueryVo scanCodeQueryVo) {
        if (StrUtil.isBlank(scanCodeQueryVo.getQrCode())) {
            throw new ServiceException("请扫描二维码");
        }
        // 处理二维码数据
        String qrCode = scanCodeQueryVo.getQrCode();

        // 根据手持不同的操作 进行逻辑处理
        // 收货
        if (HandScanType.DELIVERY.getCode().equals(scanCodeQueryVo.getType())) {
            return returnDelivery(qrCode);
        }

        // 入库
        if (HandScanType.IN.getCode().equals(scanCodeQueryVo.getType())) {
            return returnInReceipt(qrCode);
        }

        // 松布
        if (HandScanType.RELAXCLOTH.getCode().equals(scanCodeQueryVo.getType())) {
            return returnRelaxcloth(scanCodeQueryVo, qrCode);
        }

        // 出库
        if (HandScanType.OUT.getCode().equals(scanCodeQueryVo.getType())) {
            return returnOutReceipt(scanCodeQueryVo, qrCode);
        }

        // 退货
        if (HandScanType.RETURN.getCode().equals(scanCodeQueryVo.getType())) {
            List<ReturnTaskDetailsReceiptViewDto> returnTaskDetailsReceipts = returnTaskDetailsReceiptService.queryList(ReturnTaskDetailsReceiptQueryDto.builder().shippingOrderDetailsId(qrCode).build());
            if (CollUtil.isEmpty(returnTaskDetailsReceipts)) {
                throw new ServiceException("未查询到退货单");
            }
            List<ReturnTaskDetailsReceiptViewDto> returnTaskDetailsReceiptList = returnTaskDetailsReceipts.stream().filter(s -> Objects.equals(0, s.getReturnDetailStatus())).toList();
            if (CollUtil.isEmpty(returnTaskDetailsReceiptList)) {
                throw new ServiceException("该卷布已经完成退货，请勿重复操作");
            }
            List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos = shippingOrderDetailsClient.queryList(ShippingOrderDetailsQueryDto.builder().id(qrCode).build());
            if (CollUtil.isNotEmpty(shippingOrderDetailsViewDtos)) {
                shippingOrderDetailsViewDtos.get(0).setReturnTaskNumber(returnTaskDetailsReceiptList.get(0).getReturnTaskNumber());
                shippingOrderDetailsViewDtos.get(0).setReturnQuantity(returnTaskDetailsReceiptList.get(0).getReturnQuantity());
            }
            return shippingOrderDetailsViewDtos;
        }
        return new ArrayList<>();
    }
    /**
     * 根据条件获取发货单栈板管理信息
     *
     * @param queryDeliveryReceiptDto 查询收货数据
     * @return {@link PageInfo }<{@link DeliveryReceiptViewDto }>
     * @author lifuhao
     * @date 2024/12/18 10:27:03
     */
    public PageInfo<DeliveryReceiptViewDto> queryListDeliveryPallet(DeliveryReceiptQueryDto queryDeliveryReceiptDto) {

        List<String> shippingOrderIdList = new ArrayList<>();
        // 1.初始化查询条件
        if (initSelectList(queryDeliveryReceiptDto, shippingOrderIdList)) {
            return null;
        }
        if (CollUtil.isEmpty(shippingOrderIdList)) {
            return null;
        }

        // 2.查询收货单关联的发货单信息
        PageInfo<DeliveryReceiptViewDto> deliveryReceiptViewDtoPageInfo = biz.queryDeliveryReceiptPage(DeliveryReceiptQueryDto.builder()
                .shippingOrderIdList(shippingOrderIdList)
                .selectColumns(Arrays.asList("shipping_order_id", "customer"))
                .groupByColumns(Arrays.asList("shipping_order_id", "customer")).build());
        if (deliveryReceiptViewDtoPageInfo == null) {
            return null;
        }

        // 3.组装返回数据
        assembleResultDataList(deliveryReceiptViewDtoPageInfo);

        return deliveryReceiptViewDtoPageInfo;
    }

    /**
     * 查询栈板分配详细信息
     *
     * @param queryDeliveryReceiptDto 查询收货数据
     * @return {@link List }<{@link ObjectNode }>
     * @author lifuhao
     * @date 2024/12/18 16:22:44
     */
    public List<ObjectNode> queryPalletDetail(DeliveryReceiptQueryDto queryDeliveryReceiptDto) {
        if (StrUtil.isBlank(queryDeliveryReceiptDto.getShippingOrderId())) {
            throw new CheckedException("发货单id不能为空");
        }
        // 查询当前发货单对应的所有收货单明细数据
        List<DeliveryReceipt> deliveryReceipts = biz.queryList(DeliveryReceiptQueryDto.builder().shippingOrderId(queryDeliveryReceiptDto.getShippingOrderId()).build());

        // 过滤出已经栈板分配的数据
        List<DeliveryReceipt> deliveryReceiptList = deliveryReceipts.stream().filter(d -> StrUtil.isNotBlank(d.getPalletNumber())).sorted(Comparator.comparing(DeliveryReceipt::getPalletNumber)).toList();
        if (CollUtil.isEmpty(deliveryReceiptList)) {
            return null;
        }

        // 按照栈板编号分组
        Map<String, List<DeliveryReceipt>> palletNumberMap = deliveryReceiptList.stream().collect(Collectors.groupingBy(DeliveryReceipt::getPalletNumber));

        // 封装返回数据
        List<ObjectNode> objectNodes = new ArrayList<>();
        palletNumberMap.forEach((key, value) -> {
            ArrayNode dataList = JsonUtils.createJson().arrayNode();
            value.forEach(f -> {
                dataList.addPOJO(f); // 将每个 DTO 转换成 JSON 对象并加入 ArrayNode
            });
            ObjectNode createNode = JsonUtils.createJson();
            createNode.put("id", key);
            createNode.put("name", "栈板-" + key);
            createNode.put("rolls", value.size());
            createNode.put("data", dataList);
            objectNodes.add(createNode);
        });

        return objectNodes;
    }
    /**
     * 根据发货单id查询缸号集合信息
     *
     * @param queryDeliveryReceiptDto 查询收货数据
     * @return {@link List }<{@link String }>
     * @author lifuhao
     * @date 2024/12/18 16:41:19
     */
    public List<ObjectNode> queryDeliveryDyelotList(DeliveryReceiptQueryVo queryDeliveryReceiptDto) {
        List<DeliveryReceipt> deliveryReceipts = biz.queryList(DeliveryReceiptQueryDto.builder().shippingOrderId(queryDeliveryReceiptDto.getShippingOrderId()).build());
        if (CollUtil.isEmpty(deliveryReceipts)) {
            return new ArrayList<>();
        }
        List<ObjectNode> objectNodes = new ArrayList<>();
        List<String> deliveryDyelotList = deliveryReceipts.stream().map(DeliveryReceipt::getDeliveryDyelot).distinct().toList();
        for (String s : deliveryDyelotList) {
            ObjectNode createNode = JsonUtils.createJson();
            createNode.put("code", s);
            createNode.put("name", s);
            objectNodes.add(createNode);
        }
        return objectNodes;
    }



    /**
     * 初始化查询
     *
     * @param queryDeliveryReceiptDto 查询收货数据
     * @return boolean
     * @author lifuhao
     * @date 2024/08/28 17:32:48
     */
    private boolean initializeQuery(DeliveryReceiptQueryDto queryDeliveryReceiptDto) {
        if (CollUtil.isNotEmpty(queryDeliveryReceiptDto.getCreateDateList())) {
            List<String> dayDates = queryDeliveryReceiptDto.getCreateDateList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0)).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1)).atStartOfDay();
            queryDeliveryReceiptDto.setStartCreateTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryDeliveryReceiptDto.setEndCreateTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }

        ShippingOrderDetailsQueryDto shippingOrderDetailsQueryDto = new ShippingOrderDetailsQueryDto();
        if (StrUtil.isNotBlank(queryDeliveryReceiptDto.getShippingOrderNumber()) || StrUtil.isNotBlank(queryDeliveryReceiptDto.getDeliveryShipper())
                || CollUtil.isNotEmpty(queryDeliveryReceiptDto.getArrivalDateList())) {

            if (CollUtil.isNotEmpty(queryDeliveryReceiptDto.getArrivalDateList())) {
                List<String> dayDates = queryDeliveryReceiptDto.getArrivalDateList();
                shippingOrderDetailsQueryDto.setStartArrivalDate(LocalDate.parse(dayDates.get(0)));
                shippingOrderDetailsQueryDto.setEndArrivalDate(LocalDate.parse(dayDates.get(1)));
            }
            shippingOrderDetailsQueryDto.setShippingOrderNumber(queryDeliveryReceiptDto.getShippingOrderNumber());
            shippingOrderDetailsQueryDto.setDeliveryShipper(queryDeliveryReceiptDto.getDeliveryShipper());
            List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos = shippingOrderDetailsClient.queryList(shippingOrderDetailsQueryDto);
            if (CollUtil.isEmpty(shippingOrderDetailsViewDtos)) {
                return true;
            }
            queryDeliveryReceiptDto.setShippingOrderDetailsIdList(shippingOrderDetailsViewDtos.stream().map(ShippingOrderDetailsViewDto::getId).collect(Collectors.toList()));
        }
        return false;
    }

    /**
     * 初始化响应参数
     *
     * @param deliveryReceiptViewDtos 交货收据视图dtos
     * @author lifuhao
     * @date 2024/07/22 14:32:45
     */
    private void initParameters(List<DeliveryReceiptViewDto> deliveryReceiptViewDtos) {
        // 1.获取供应商发货单信息 用于填充发货单号
        Map<String, ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtoMap = new HashMap<>();
        List<String> deliveryIds = deliveryReceiptViewDtos.stream().map(DeliveryReceiptViewDto::getShippingOrderDetailsId).distinct().collect(Collectors.toList());
        List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos = shippingOrderDetailsClient.queryList(ShippingOrderDetailsQueryDto.builder().idList(deliveryIds).build());
        if (CollUtil.isNotEmpty(shippingOrderDetailsViewDtos)) {
            shippingOrderDetailsViewDtoMap = shippingOrderDetailsViewDtos.stream().collect(Collectors.toMap(ShippingOrderDetailsViewDto::getId, Function.identity()));
        }

        // 2.数据填充
        Map<String, ShippingOrderDetailsViewDto> finalShippingOrderDetailsViewDtoMap = shippingOrderDetailsViewDtoMap;
        deliveryReceiptViewDtos.forEach(deliveryReceiptViewDto -> {
            deliveryReceiptViewDto.setMaterialTypeName(DeliveryMaterialType.getNameByCode(deliveryReceiptViewDto.getMaterialCode()));
            deliveryReceiptViewDto.setDeliveryStatusName(DeliveryStatus.getNameByCode(deliveryReceiptViewDto.getDeliveryStatus()));
            deliveryReceiptViewDto.setQualityStatusName(QualityResult.getNameByCode(deliveryReceiptViewDto.getQualityStatus()));
            if (finalShippingOrderDetailsViewDtoMap.containsKey(deliveryReceiptViewDto.getShippingOrderDetailsId())) {
                ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = finalShippingOrderDetailsViewDtoMap.get(deliveryReceiptViewDto.getShippingOrderDetailsId());
                deliveryReceiptViewDto.setDeliveryTime(shippingOrderDetailsViewDto.getDeliveryTime());
                deliveryReceiptViewDto.setDeliveryShipper(shippingOrderDetailsViewDto.getDeliveryShipper());
                deliveryReceiptViewDto.setVolumeNumber(shippingOrderDetailsViewDto.getVolumeNumber());
                deliveryReceiptViewDto.setShippingOrderNumber(shippingOrderDetailsViewDto.getShippingOrderNumber());
                deliveryReceiptViewDto.setArrivalDate(shippingOrderDetailsViewDto.getArrivalDate());
            }
            deliveryReceiptViewDto.setMaterialQrCode(ScanCodeType.WL.getCode() + deliveryReceiptViewDto.getShippingOrderDetailsId());
        });
    }



    /**
     * 处理移动端 松布操作
     *
     * @param scanCodeQueryVo 扫描码查询vo
     * @param qrCode          二维码
     * @return {@link List }<{@link ShippingOrderDetailsViewDto }>
     * @author lifuhao
     * @date 2024/10/29 20:38:00
     */
    private List<ShippingOrderDetailsViewDto> returnRelaxcloth(ScanCodeQueryVo scanCodeQueryVo, String qrCode) {
        List<ShippingOrderDetailsViewDto> orderDetailsViewDtos = new ArrayList<>();
        // 1.松布单id 为空 则直接返回
        if (StrUtil.isBlank(scanCodeQueryVo.getRelaxClothId())) {
            return orderDetailsViewDtos;
        }
        // 查询松布单信息
        RelaxCloth relaxCloth = relaxClothBiz.queryById(scanCodeQueryVo.getRelaxClothId());
        // 根据二维码查询出库单信息
        ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = shippingOrderDetailsClient.queryById(qrCode);
        // 统一校验参数  扫都是已经入库的订单
        InReceipt inReceipt = check(shippingOrderDetailsViewDto, 2);

        // 查询库存明细
        List<StockDetailsReceiptViewDto> stockDetailsReceiptViewDtos = stockDetailsReceiptService.queryList(StockDetailsReceiptQueryDto.builder().inReceiptId(inReceipt.getId()).build());
        if (CollUtil.isEmpty(stockDetailsReceiptViewDtos)) {
            throw new ServiceException("未查到库存信息");
        }
        // 获取物料信息  mes 物料编码 转换成 escm 物料编码
        List<DataMaterialViewDto> dataMaterialViewDtos = dataMaterialClient.queryList(DataMaterialQueryDto.builder().code(relaxCloth.getMaterialCode()).build());
        String escmCode;
        if (CollUtil.isNotEmpty(dataMaterialViewDtos)) {
            escmCode = dataMaterialViewDtos.get(0).getEscmCode();
        } else {
            escmCode = "";
        }

        // 先校验下 和当前松布任务是否是相同的物料 如不同则提示
        List<StockDetailsReceiptViewDto> detailsReceiptViewDtos = stockDetailsReceiptViewDtos.stream().filter(s ->
                s.getMaterialCode().equals(escmCode)).collect(Collectors.toList());
        if (CollUtil.isEmpty(detailsReceiptViewDtos)) {
            throw new ServiceException("当前订单物料与松布物料不匹配，请核对");
        }
        // 扫的订单信息可能存在多个不同款的库存信息(由调拨生成） 此操作过滤出和当前松布任务相同款的库存信息
        List<StockDetailsReceiptViewDto> detailsReceiptViewDtoList = detailsReceiptViewDtos.stream()
                .filter(s -> s.getArticleNo().equals(relaxCloth.getArticleNo()) && s.getModelCode().equals(relaxCloth.getModelCode())).collect(Collectors.toList());

        StockDetailsReceiptViewDto stockDetailsReceiptViewDto;
        if (CollUtil.isEmpty(detailsReceiptViewDtoList)) {
            throw new ServiceException("当前扫描的订单与松布的款式不匹配，请核对");
        } else {
            if (detailsReceiptViewDtoList.get(0).getStockQuantity().compareTo(BigDecimal.ZERO) <= 0) {
                throw new ServiceException("当前库存数量不足，请核对");
            }
            stockDetailsReceiptViewDto = detailsReceiptViewDtoList.get(0);
        }
        // 填充数据
        if (stockDetailsReceiptViewDto != null) {
            shippingOrderDetailsViewDto.setStockDetailsReceiptId(stockDetailsReceiptViewDto.getId());
            shippingOrderDetailsViewDto.setPurchaseQuantity(stockDetailsReceiptViewDto.getStockQuantity());
        }
        orderDetailsViewDtos = Collections.singletonList(shippingOrderDetailsViewDto);
        // 处理响应数据
        initParams(orderDetailsViewDtos);
        return orderDetailsViewDtos;
    }

    /**
     * 处理移动端 入库操作
     *
     * @param qrCode 二维码
     * @return {@link List }<{@link ShippingOrderDetailsViewDto }>
     * @author lifuhao
     * @date 2024/10/29 20:32:23
     */
    private List<ShippingOrderDetailsViewDto> returnInReceipt(String qrCode) {
        ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = shippingOrderDetailsClient.queryById(qrCode);
        // 1.统一校验参数
        check(shippingOrderDetailsViewDto, 1);

        // 入库 按照缸号进行扫码识别，带出同一缸的未入库的卷布信息
        // 2.获取已经收货的并且是同缸号的订单
        List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos = shippingOrderDetailsClient.queryList(ShippingOrderDetailsQueryDto.builder()
                .shippingOrderId(shippingOrderDetailsViewDto.getShippingOrderId())
                .deliveryStatus(ShippingOrderDeliveryStatusEnum.RECEIVED_GOODS.getCode())
                .eqDeliveryDyelot(shippingOrderDetailsViewDto.getDeliveryDyelot())
                .eqModelCode(shippingOrderDetailsViewDto.getModelCode())
                .eqArticleNo(shippingOrderDetailsViewDto.getArticleNo())
                .eqMaterialCode(shippingOrderDetailsViewDto.getMaterialCode()).build());

        List<ShippingOrderDetailsViewDto> detailsViewDtos = new ArrayList<>();
        if (CollUtil.isNotEmpty(shippingOrderDetailsViewDtos)) {
            List<String> shippingOrderDetailsIdList = shippingOrderDetailsViewDtos.stream().map(ShippingOrderDetailsViewDto::getId).collect(Collectors.toList());
            // 3.根据发货单id查询待入库的入库单信息
            List<InReceipt> inReceipts = inReceiptBiz.queryList(InReceiptQueryDto.builder().shippingOrderDetailsIdList(shippingOrderDetailsIdList)
                    .inStatus(InStatus.T0_BE_STORED_STATUS.getCode()).build());

            List<String> inReceiptIdList = new ArrayList<>();
            if (CollUtil.isNotEmpty(inReceipts)) {
                inReceiptIdList = inReceipts.stream().map(InReceipt::getShippingOrderDetailsId).distinct().collect(Collectors.toList());
            }
            List<String> finalInReceiptIdList = inReceiptIdList;
            // 4.过滤出还未入库的订单
            detailsViewDtos = shippingOrderDetailsViewDtos.stream().filter(s -> finalInReceiptIdList.contains(s.getId())).collect(Collectors.toList());

            // 5.返回数据最后处理
            initParams(detailsViewDtos);
        }

        return detailsViewDtos;
    }

    /**
     * 处理移动端 收货操作
     *
     * @param qrCode 二维码
     * @return {@link List }<{@link ShippingOrderDetailsViewDto }>
     * @author lifuhao
     * @date 2024/10/29 20:24:46
     */
    private List<ShippingOrderDetailsViewDto> returnDelivery(String qrCode) {

        // 1.根据二维码查询出库单信息
        ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = shippingOrderDetailsClient.queryById(qrCode);

        // 2.收货扫描  按照缸号进行扫码识别，带出同一缸并且未收货的卷布信息
//        List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos = shippingOrderDetailsClient.queryList(ShippingOrderDetailsQueryDto.builder()
//                .shippingOrderId(shippingOrderDetailsViewDto.getShippingOrderId())
//                .deliveryStatus(ShippingOrderDeliveryStatusEnum.PENDING_REEEIPT_OF_GOODS.getCode())
//                .eqDeliveryDyelot(shippingOrderDetailsViewDto.getDeliveryDyelot())
//                .eqModelCode(shippingOrderDetailsViewDto.getModelCode())
//                .eqArticleNo(shippingOrderDetailsViewDto.getArticleNo())
//                .eqMaterialCode(shippingOrderDetailsViewDto.getMaterialCode()).build());
//        if (CollUtil.isEmpty(shippingOrderDetailsViewDtos)){
//            return new ArrayList<>();
//        }

        // 3.返回数据最后处理
        initParams(Arrays.asList(shippingOrderDetailsViewDto));

        return Arrays.asList(shippingOrderDetailsViewDto);
    }


    /**
     * 处理移动端 出库操作
     *
     * @param scanCodeQueryVo 扫描码查询vo
     * @param qrCode          二维码
     * @return {@link List }<{@link ShippingOrderDetailsViewDto }>
     * @author lifuhao
     * @date 2024/10/29 20:55:14
     */
    private List<ShippingOrderDetailsViewDto> returnOutReceipt(ScanCodeQueryVo scanCodeQueryVo, String qrCode) {
        List<ShippingOrderDetailsViewDto> detailsViewDtos = new ArrayList<>();
        if (StrUtil.isBlank(scanCodeQueryVo.getOutReceiptId())) {
            return detailsViewDtos;
        }
        ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = shippingOrderDetailsClient.queryById(qrCode);
        // 出库 扫的是已经入库的订单
        InReceipt inReceipt = check(shippingOrderDetailsViewDto, 2);

        // 校验是否需要松布
        OutReceipt outReceipt = outReceiptBiz.queryById(scanCodeQueryVo.getOutReceiptId());
        if (Objects.isNull(outReceipt)) {
            return null;
        }
        // 获取物料信息  mes 物料编码 转换成 escm 物料编码
        List<DataMaterialViewDto> dataMaterialViewDtos = dataMaterialClient.queryList(DataMaterialQueryDto.builder().code(outReceipt.getMaterialCode()).build());
        String escmCode;
        if (CollUtil.isNotEmpty(dataMaterialViewDtos)) {
            escmCode = dataMaterialViewDtos.get(0).getEscmCode();
        } else {
            escmCode = "";
        }

        if (!escmCode.equals(shippingOrderDetailsViewDto.getMaterialCode())) {
            throw new ServiceException("当前出库货物与出库单货物不匹配，请核对");
        }

        List<StockDetailsReceiptViewDto> stockDetailsReceiptViewDtos = stockDetailsReceiptService.queryList(StockDetailsReceiptQueryDto
                .builder().inReceiptId(inReceipt.getId()).returnStatus(0).build());

        if (CollUtil.isEmpty(stockDetailsReceiptViewDtos)) {
            throw new ServiceException("未查到库存信息");
        }

        List<StockDetailsReceiptViewDto> detailsReceiptViewDtos = stockDetailsReceiptViewDtos.stream().filter(s ->
                s.getMaterialCode().equals(escmCode)).collect(Collectors.toList());
        if (CollUtil.isEmpty(detailsReceiptViewDtos)) {
            throw new ServiceException("当前订单物料与发货物料不匹配，请核对");
        }

        // 扫的订单信息可能存在多个不同款的库存信息(由调拨生成）
        List<StockDetailsReceiptViewDto> detailsReceiptViewDtoList = detailsReceiptViewDtos.stream().filter(s -> s.getArticleNo().equals(outReceipt.getArticleNo()) &&
                s.getModelCode().equals(outReceipt.getModelCode())).collect(Collectors.toList());

        StockDetailsReceiptViewDto stockDetailsReceiptViewDto;
        if (CollUtil.isEmpty(detailsReceiptViewDtoList)) {
            throw new ServiceException("当前扫描的订单与出库的款式不匹配，请核对");
        } else {
            if (detailsReceiptViewDtoList.get(0).getStockQuantity().compareTo(BigDecimal.ZERO) <= 0) {
                throw new ServiceException("当前库存数量不足，请核对");
            }
            stockDetailsReceiptViewDto = detailsReceiptViewDtoList.get(0);
        }

        detailsViewDtos = Collections.singletonList(shippingOrderDetailsViewDto);
        initParams(detailsViewDtos);
        for (ShippingOrderDetailsViewDto orderDetailsViewDto : detailsViewDtos) {
            orderDetailsViewDto.setStockDetailsReceiptId(stockDetailsReceiptViewDto.getId());
            orderDetailsViewDto.setPurchaseQuantity(stockDetailsReceiptViewDto.getStockQuantity());
        }

        List<RelaxCloth> relaxCloths = relaxClothBiz.queryList(RelaxClothQueryDto.builder().outReceiptId(outReceipt.getId()).build());
        if (CollUtil.isNotEmpty(relaxCloths)) {
            // 有松布任务 先松布  再出库
            List<RelaxClothDetail> relaxClothDetails = relaxClothDetailBiz.queryList(RelaxClothDetailQueryDto.builder().shippingOrderDetailsId(shippingOrderDetailsViewDto.getId()).build());
            if (CollUtil.isEmpty(relaxClothDetails)) {
                throw new ServiceException("当前订单无松布记录，请先松布再出库");
            }
        }
        return detailsViewDtos;
    }
    /**
     * 初始化返回参数
     *
     * @param shippingOrderDetailsViewDtos 初始化返回参数
     * @author lifuhao
     * @date 2024/07/31 15:25:03
     */
    private void initParams(List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos) {
        List<String> shippingOrderDetailsIdList = shippingOrderDetailsViewDtos.stream().map(ShippingOrderDetailsViewDto::getId).collect(Collectors.toList());
        // 1.查询收库单信息
        List<DeliveryReceipt> deliveryReceipts = deliveryReceiptBiz.queryList(DeliveryReceiptQueryDto.builder().shippingOrderDetailsIdList(shippingOrderDetailsIdList).build());
        // 2.查询入库单信息
        List<InReceipt> inReceipts = inReceiptBiz.queryList(InReceiptQueryDto.builder().shippingOrderDetailsIdList(shippingOrderDetailsIdList).build());
        // 3.查询检验单信息
        List<QualityReceipt> qualityReceipts = qualityReceiptBiz.queryList(QualityReceiptQueryDto.builder().shippingOrderDetailsIdList(shippingOrderDetailsIdList).build());

        Map<String, DeliveryReceipt> deliveryReceiptMap = new HashMap<>();
        Map<String, InReceipt> inReceiptMap = new HashMap<>();
        Map<String, QualityReceipt> qualityReceiptMap = new HashMap<>();
        if (CollUtil.isNotEmpty(deliveryReceipts)) {
            deliveryReceiptMap = deliveryReceipts.stream().collect(Collectors.toMap(DeliveryReceipt::getShippingOrderDetailsId, Function.identity()));
        }
        if (CollUtil.isNotEmpty(inReceipts)) {
            inReceiptMap = inReceipts.stream().collect(Collectors.toMap(InReceipt::getShippingOrderDetailsId, Function.identity()));
        }
        if (CollUtil.isNotEmpty(qualityReceipts)) {
            qualityReceiptMap = qualityReceipts.stream().collect(Collectors.toMap(QualityReceipt::getShippingOrderDetailsId, Function.identity()));
        }

        // 4.填充返回移动端的数据
        for (ShippingOrderDetailsViewDto orderDetailsViewDto : shippingOrderDetailsViewDtos) {
            orderDetailsViewDto.setDeliveryStatusName(ShippingOrderDeliveryStatusEnum.getNameByCode(orderDetailsViewDto.getDeliveryStatus()));
            if (deliveryReceiptMap.containsKey(orderDetailsViewDto.getId())) {
                DeliveryReceipt deliveryReceipt = deliveryReceiptMap.get(orderDetailsViewDto.getId());
                orderDetailsViewDto.setCustomer(deliveryReceipt.getCustomer());
                orderDetailsViewDto.setDeliveryNo(deliveryReceipt.getDeliveryNo());
            }
            if (inReceiptMap.containsKey(orderDetailsViewDto.getId())) {
                InReceipt inReceipt = inReceiptMap.get(orderDetailsViewDto.getId());
                orderDetailsViewDto.setInReceiptCode(inReceipt.getInReceiptCode());
                orderDetailsViewDto.setPurchaseQuantity(inReceipt.getInQuantity());
            }
            if (qualityReceiptMap.containsKey(orderDetailsViewDto.getId())) {
                QualityReceipt qualityReceipt = qualityReceiptMap.get(orderDetailsViewDto.getId());
                orderDetailsViewDto.setAppearanceQualityResult(QualityResult.getNameByCode(qualityReceipt.getAppearanceQualityResult()));
                orderDetailsViewDto.setChemicalQualityResult(QualityResult.getNameByCode(qualityReceipt.getAppearanceQualityResult()));
            }
        }
    }


    /**
     * 组装结果数据列表
     *
     * @param deliveryReceiptViewDtoPageInfo 交货收据查看数据到页面信息
     * @author lifuhao
     * @date 2024/12/18 20:08:02
     */
    private void assembleResultDataList(PageInfo<DeliveryReceiptViewDto> deliveryReceiptViewDtoPageInfo) {
        List<String> shipppingOrderIdList = deliveryReceiptViewDtoPageInfo.getList().stream().filter(d -> StrUtil.isNotBlank(d.getShippingOrderId())).map(DeliveryReceiptViewDto::getShippingOrderId).distinct().collect(Collectors.toList());
        // 获取发货单信息map
        Map<String, List<ShippingOrderViewDto>> shippingOrderViewDtoMap = new HashMap<>();
        List<ShippingOrderViewDto> shippingOrderViewDtos = shippingOrderClient.queryList(ShippingOrderQueryDto.builder().idList(shipppingOrderIdList).build());
        if (CollUtil.isNotEmpty(shippingOrderViewDtos)) {
            shippingOrderViewDtoMap = shippingOrderViewDtos.stream().collect(Collectors.groupingBy(ShippingOrderViewDto::getId));
        }
        // 获取发货单对应所有的收货单明细
        List<DeliveryReceipt> deliveryReceipts = biz.queryList(DeliveryReceiptQueryDto.builder().shippingOrderIdList(shipppingOrderIdList).build());
        Map<String, List<DeliveryReceipt>> deliveryReceiptMap = new HashMap<>();
        if (CollUtil.isNotEmpty(deliveryReceipts)) {
            deliveryReceiptMap = deliveryReceipts.stream().filter(d -> StrUtil.isNotBlank(d.getShippingOrderId())).collect(Collectors.groupingBy(DeliveryReceipt::getShippingOrderId));
        }

        // 填充返回数据
        for (DeliveryReceiptViewDto deliveryReceiptViewDto : deliveryReceiptViewDtoPageInfo.getList()) {
            if (shippingOrderViewDtoMap.containsKey(deliveryReceiptViewDto.getShippingOrderId())) {
                ShippingOrderViewDto shippingOrderViewDto = shippingOrderViewDtoMap.get(deliveryReceiptViewDto.getShippingOrderId()).get(0);
                deliveryReceiptViewDto.setShippingOrderNumber(shippingOrderViewDto.getShippingOrderNumber());
                deliveryReceiptViewDto.setDeliveryShipper(shippingOrderViewDto.getCreateName());
                deliveryReceiptViewDto.setDeliveryTime(shippingOrderViewDto.getCreateTime());
            }
            if (deliveryReceiptMap.containsKey(deliveryReceiptViewDto.getShippingOrderId())) {
                List<DeliveryReceipt> deliveryReceiptList = deliveryReceiptMap.get(deliveryReceiptViewDto.getShippingOrderId());
                deliveryReceiptList.sort(Comparator.comparing(DeliveryReceipt::getUpdateTime, Comparator.reverseOrder()));
                List<String> procureCodeList = deliveryReceiptList.stream().map(DeliveryReceipt::getProcureCode).distinct().toList();
                List<String> articleNoList = deliveryReceiptList.stream().map(DeliveryReceipt::getArticleNo).distinct().toList();
                deliveryReceiptViewDto.setProcureCode(StrUtil.join(",", procureCodeList));
                deliveryReceiptViewDto.setArticleNo(StrUtil.join(",", articleNoList));
                deliveryReceiptViewDto.setNumberOfVolumes(deliveryReceiptList.size());
                deliveryReceiptViewDto.setAllocationPersonnel(deliveryReceiptList.get(0).getAllocationPersonnel());
                deliveryReceiptViewDto.setAllocationTime(deliveryReceiptList.get(0).getAllocationTime());

                List<DeliveryReceipt> list = deliveryReceiptList.stream().filter(d -> d.getDeliveryStatus().equals(true)).toList();
                if (list.size() == deliveryReceiptList.size()) {
                    deliveryReceiptViewDto.setDeliveryStatusName("已收货");
                    deliveryReceiptViewDto.setDeliveryStatusName_color("green");
                } else if (list.size() == 0) {
                    deliveryReceiptViewDto.setDeliveryStatusName("未收货");
                    deliveryReceiptViewDto.setDeliveryStatusName_color("red");
                } else if (list.size() < deliveryReceiptList.size()) {
                    deliveryReceiptViewDto.setDeliveryStatusName("部分收货");
                    deliveryReceiptViewDto.setDeliveryStatusName_color("orange");
                }
            }
        }
    }

    /**
     * 初始化查询条件
     *
     * @param queryDeliveryReceiptDto 查询收货数据
     * @param shippingOrderIdList     装运订单id列表
     * @return boolean
     * @author lifuhao
     * @date 2024/12/18 20:07:52
     */
    private boolean initSelectList(DeliveryReceiptQueryDto queryDeliveryReceiptDto, List<String> shippingOrderIdList) {
        if (StrUtil.isNotBlank(queryDeliveryReceiptDto.getCustomer())
                || StrUtil.isNotBlank(queryDeliveryReceiptDto.getProcureCode())
                || StrUtil.isNotBlank(queryDeliveryReceiptDto.getArticleNo())
                || queryDeliveryReceiptDto.getAllocationStatus() != null || queryDeliveryReceiptDto.getPalletStatus() != null) {

            List<DeliveryReceipt> deliveryReceipts = biz.queryList(DeliveryReceiptQueryDto.builder().customer(queryDeliveryReceiptDto.getCustomer())
                    .procureCode(queryDeliveryReceiptDto.getProcureCode())
                    .articleNo(queryDeliveryReceiptDto.getArticleNo()).build());

            // 无结果直接返回
            if (CollUtil.isEmpty(deliveryReceipts)) {
                return true;
            }

            // 获取到结果 筛选出符合收货状态 和 分配状态的发货单id
            Map<String, List<DeliveryReceipt>> deliveryReceiptMap = deliveryReceipts.stream().filter(item -> StrUtil.isNotBlank(item.getShippingOrderId())).collect(Collectors.groupingBy(DeliveryReceipt::getShippingOrderId));
            deliveryReceiptMap.forEach((key, value) -> {
                // 发货单id集合收集
                getShippingOrderIdList(queryDeliveryReceiptDto, shippingOrderIdList, key, value);
            });
        }
        return false;
    }

    /**
     * 发货单id集合收集
     *
     * @param queryDeliveryReceiptDto
     * @param shippingOrderIdList
     * @param key
     * @param value
     */
    private static void getShippingOrderIdList(DeliveryReceiptQueryDto queryDeliveryReceiptDto, List<String> shippingOrderIdList, String key, List<DeliveryReceipt> value) {
        // 过滤出已经收货的数据
        List<DeliveryReceipt> deliveryStatusList = value.stream().filter(d -> d.getDeliveryStatus().equals(true)).toList();

        // 分配状态 为ture 则可以查询
        Boolean isAllReceived = true;
        List<DeliveryReceipt> palletStatusList = value.stream().filter(d -> StrUtil.isNotBlank(d.getPalletNumber())).toList();
        if (Objects.equals(queryDeliveryReceiptDto.getAllocationStatus(), PALLET_STATUS_ALL_NOT_RECEIVED) && CollUtil.isNotEmpty(palletStatusList)
                || Objects.equals(queryDeliveryReceiptDto.getAllocationStatus(), PALLET_STATUS_ALL_RECEIVED) && CollUtil.isEmpty(palletStatusList)) {
            isAllReceived = false;
        }

        // 判断符合收货状态的发货单id
        if (isAllReceived) {
            if (Objects.equals(queryDeliveryReceiptDto.getPalletStatus(), PALLET_STATUS_ALL_NOT_RECEIVED) && CollUtil.isEmpty(deliveryStatusList)) {
                shippingOrderIdList.add(key);
            } else if (Objects.equals(queryDeliveryReceiptDto.getPalletStatus(), PALLET_STATUS_ALL_RECEIVED) && deliveryStatusList.size() == value.size()) {
                shippingOrderIdList.add(key);
            } else if (Objects.equals(queryDeliveryReceiptDto.getPalletStatus(), PALLET_STATUS_PARTIAL_RECEIVED)
                    && (CollUtil.isNotEmpty(deliveryStatusList) && deliveryStatusList.size() != value.size())) {
                shippingOrderIdList.add(key);
            }
        }
    }

    /**
     * 检查
     *
     * @param shippingOrderDetailsViewDto 发货订单信息
     * @return {@link ShippingOrderDetailsViewDto }
     * @author lifuhao
     * @date 2024/07/29 14:46:37
     */
    private InReceipt check(ShippingOrderDetailsViewDto shippingOrderDetailsViewDto, int isOut) {
        if (shippingOrderDetailsViewDto == null) {
            throw new ServiceException("未查询到发货单信息");
        }
        if (0 == isOut) {
            if (shippingOrderDetailsViewDto.getDeliveryStatus().equals(ShippingOrderDeliveryStatusEnum.RECEIVED_GOODS.getCode())) {
                throw new ServiceException("当前订单已收货，请勿重复收货");
            }
            if (shippingOrderDetailsViewDto.getDeliveryStatus().equals(ShippingOrderDeliveryStatusEnum.PENDING_SHIPMENT.getCode())) {
                throw new ServiceException("当前订单未发货，请先发货后再收货");
            }
        }
        List<DeliveryReceipt> deliveryReceipts = deliveryReceiptBiz.queryList(DeliveryReceiptQueryDto.builder().shippingOrderDetailsId(shippingOrderDetailsViewDto.getId()).build());
        if (CollUtil.isEmpty(deliveryReceipts)) {
            throw new ServiceException("未查询到收货单信息");
        }
        List<InReceipt> inReceipts = inReceiptBiz.queryList(InReceiptQueryDto.builder().deliveryId(deliveryReceipts.get(0).getId()).build());
        if (CollUtil.isEmpty(inReceipts)) {
            throw new ServiceException("未查询到入库单信息");
        }
        InReceipt inReceipt = inReceipts.get(0);
        if (1 == isOut) {
            if (inReceipt.getInStatus().equals(InStatus.RECEIVED_STATUS.getCode())) {
                throw new ServiceException("已入库，请勿重复操作");
            }
        }
        if (2 == isOut) {
            if (inReceipt.getInStatus().equals(InStatus.T0_BE_STORED_STATUS.getCode())) {
                throw new ServiceException("未入库 请先入库再操作");
            }
            List<RelaxClothDetail> relaxClothDetails = relaxClothDetailBiz.queryList(RelaxClothDetailQueryDto.builder().shippingOrderDetailsId(shippingOrderDetailsViewDto.getId()).build());
            if (CollUtil.isNotEmpty(relaxClothDetails)) {
                throw new ServiceException("当前订单已松布，请勿重复操作");
            }
        }
        shippingOrderDetailsViewDto.setCustomer(deliveryReceipts.get(0).getCustomer());
        return inReceipt;
    }

}
