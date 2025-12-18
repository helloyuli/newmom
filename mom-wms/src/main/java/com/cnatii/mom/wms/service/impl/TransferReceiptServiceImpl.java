package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.wms.HandScanType;
import com.cnatii.mom.common.enums.wms.InOutStatus;
import com.cnatii.mom.common.enums.wms.TransferResultStatus;
import com.cnatii.mom.common.enums.wms.TransferStatus;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.client.OrderClient;
import com.cnatii.mom.common.product.client.ProductModelBomClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.wms.dto.add.*;
import com.cnatii.mom.common.wms.dto.query.*;
import com.cnatii.mom.common.wms.dto.view.StockDetailsReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.StockReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.TransferReceiptViewDto;
import com.cnatii.mom.wms.biz.*;
import com.cnatii.mom.wms.entity.*;
import com.cnatii.mom.wms.mapper.TransferReceiptMapper;
import com.cnatii.mom.wms.service.StockDetailsReceiptService;
import com.cnatii.mom.wms.service.TransferReceiptService;
import com.cnatii.mom.wms.vo.output.StockReceiptExportVo;
import com.cnatii.mom.wms.vo.output.TransferReceiptExportVo;
import com.cnatii.mom.wms.vo.query.ScanCodeQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.BeanUtils;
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
 * 物料调拨单 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-07-08
 */
@Service
public class TransferReceiptServiceImpl implements TransferReceiptService {

    @Resource
    private TransferReceiptBiz transferReceiptBiz;

    @Resource
    private StockReceiptBiz stockReceiptBiz;

    @Resource
    private StockDetailsReceiptBiz stockDetailsReceiptBiz;

    @Resource
    private OutInDetailsBiz outInDetailsBiz;

    @Resource
    private OutInReceiptBiz outInReceiptBiz;

    @Resource
    private WarehouseLocationBiz warehouseLocationBiz;

    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private ProductModelBomClient productModelBomClient;

    @Resource
    private RelaxClothBiz relaxClothBiz;

    @Resource
    private OutReceiptBiz outReceiptBiz;

    @Resource
    private StockDetailsReceiptService stockDetailsReceiptService;

    private final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");


    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/07/08 19:29:40
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean add(TransferReceiptAddDto addDto) {

        addDto.setStockQuantity(addDto.getTransferStockQuantity() == null ? BigDecimal.ZERO : addDto.getTransferStockQuantity());

        //202406241-3_202406241  货号_款号
        String[] artclNoModelCodeArr = new String[2];
        if (StrUtil.isNotBlank(addDto.getTransferArticleNo())) {
            artclNoModelCodeArr = addDto.getTransferArticleNo().split("_");
        } else {
            throw new CheckedException("请选择款号和货号！");
        }

        List<TransferReceiptAddDto> transferReceiptAddDtos = new ArrayList<>();
        if (CollUtil.isNotEmpty(addDto.getStockDetailsReceiptGetVos())) {
            List<StockDetailsReceiptViewDto> stockDetailsReceiptGetVos = addDto.getStockDetailsReceiptGetVos();
            String modelCode = artclNoModelCodeArr[1];
            String articleNo = artclNoModelCodeArr[0];

            ModelViewDto modelViewDto = productModelClient.queryByCode(modelCode);
            if (modelViewDto == null) {
                throw new ServiceException("款号不存在！");
            }
            List<ModelBomViewDto> modelBomViewDtos = productModelBomClient.queryList(ModelBomQueryDto.builder().modelId(modelViewDto.getId()).build());
            List<String> materialCodes = new ArrayList<>();
            if (CollUtil.isNotEmpty(modelBomViewDtos)) {
                materialCodes = modelBomViewDtos.stream().map(ModelBomViewDto::getMaterialCode).distinct().collect(Collectors.toList());
            }
            List<String> finalMaterialCodes = materialCodes;
            List<String> noMaterialCodeList = stockDetailsReceiptGetVos.stream().filter(s -> !finalMaterialCodes.contains(s.getMaterialCode())).map(StockDetailsReceiptViewDto::getMaterialName).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(noMaterialCodeList)) {
                throw new ServiceException("目标款号的BOM不存在:" + String.join(",", noMaterialCodeList) + "请检查！");
            }


            List<StockDetailsReceiptViewDto> detailsReceiptViewDtos = stockDetailsReceiptGetVos.stream().filter(s -> s.getModelCode().equals(modelCode) && s.getArticleNo().equals(articleNo)).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(detailsReceiptViewDtos)) {
                throw new ServiceException("调拨单和被调拨单款号货号一致,无需调拨 请检查再提交");
            }
            String transferOrderNumber = getTransferOrderNumber("DB");
            for (StockDetailsReceiptViewDto stockDetailsReceiptViewDto : stockDetailsReceiptGetVos) {
                if (stockDetailsReceiptViewDto.getTransferQuantity() == null) {
                    throw new ServiceException("调拨数量不能为空！");
                }
                if (stockDetailsReceiptViewDto.getTransferQuantity().compareTo(stockDetailsReceiptViewDto.getStockQuantity()) > 0) {
                    throw new ServiceException("调拨数量不能大于库存数量,请核对！");
                }

                TransferReceiptAddDto transferReceiptAddDto = new TransferReceiptAddDto();
                BeanUtils.copyProperties(stockDetailsReceiptViewDto, transferReceiptAddDto);
                transferReceiptAddDto.setTransferOrderNumber(transferOrderNumber);
                transferReceiptAddDto.setTransferModelCode(artclNoModelCodeArr[1]);
                transferReceiptAddDto.setTransferArticleNo(artclNoModelCodeArr[0]);
                transferReceiptAddDto.setTransferStatus(0);
                transferReceiptAddDto.setStockDetailsReceiptId(stockDetailsReceiptViewDto.getId());
                transferReceiptAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
                transferReceiptAddDto.setUpdateTime(null);
                transferReceiptAddDto.setUpdater(null);
                transferReceiptAddDto.setUpdateName(null);
                transferReceiptAddDto.setCreateName(null);
                transferReceiptAddDto.setCreator(null);
                transferReceiptAddDtos.add(transferReceiptAddDto);
            }

        }
        if (CollUtil.isNotEmpty(transferReceiptAddDtos)) {
            transferReceiptBiz.batchAdd(transferReceiptAddDtos);
        }
        return Boolean.TRUE;
    }

    /**
     * 审核ok
     *
     * @param transferReceiptQueryDto 修改dto
     * @return boolean
     * @author lifuhao
     * @date 2024/07/08 19:33:47
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void auditOk(TransferReceiptQueryDto transferReceiptQueryDto) {

        //校验状态
        List<TransferReceipt> transferReceipts = getCheckTransferReceipts(transferReceiptQueryDto);

        if (transferReceiptQueryDto.getTransferResult() == 0) {
            for (TransferReceipt transferReceipt : transferReceipts) {
                transferReceipt.setTransferStatus(1);
                transferReceipt.setTransferResult(transferReceiptQueryDto.getTransferResult());
                transferReceipt.setRemarks(transferReceiptQueryDto.getRemarks());
                transferReceipt.setReviewedBy(LoginHelper.getUsername());
                transferReceipt.setAuditTime(LocalDateTime.now());
            }
            transferReceiptBiz.updateBatchById(transferReceipts);
            return;
        } else {
            for (TransferReceipt transferReceipt : transferReceipts) {
                transferReceipt.setTransferStatus(TransferStatus.AUDIT_OK.getCode());
                transferReceipt.setTransferResult(transferReceiptQueryDto.getTransferResult());
                transferReceipt.setRemarks(transferReceiptQueryDto.getRemarks());
                transferReceipt.setReviewedBy(LoginHelper.getUsername());
                transferReceipt.setAuditTime(LocalDateTime.now());
            }
            transferReceiptBiz.updateBatchById(transferReceipts);
        }


        Map<String, StockDetailsReceipt> stringStockDetailsReceiptMap = new HashMap<>();
        Map<String, WarehouseLocation> locationMap = new HashMap<>();
        Map<String, StockReceipt> stockReceiptMap = new HashMap<>();
        if (CollUtil.isNotEmpty(transferReceipts)) {
            List<String> stockDetailsIds = transferReceipts.stream().map(TransferReceipt::getStockDetailsReceiptId).distinct().toList();
            List<StockDetailsReceipt> stockDetailsReceipts = stockDetailsReceiptBiz.queryList(StockDetailsReceiptQueryDto.builder().idList(stockDetailsIds).build());
            if (CollUtil.isNotEmpty(stockDetailsReceipts)) {
                stringStockDetailsReceiptMap = stockDetailsReceipts.stream().collect(Collectors.toMap(StockDetailsReceipt::getId, Function.identity()));
                List<String> stockReceiptIds = stockDetailsReceipts.stream().map(StockDetailsReceipt::getStockReceiptId).distinct().toList();
                List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto.builder().idList(stockReceiptIds).build());
                if (CollUtil.isNotEmpty(stockReceipts)) {
                    stockReceiptMap = stockReceipts.stream().collect(Collectors.toMap(StockReceipt::getId, Function.identity()));
                    List<String> locationIdList = stockReceipts.stream().map(StockReceipt::getLocationId).filter(StrUtil::isNotBlank).toList();
                    if (CollUtil.isNotEmpty(locationIdList)) {
                        List<WarehouseLocation> warehouseLocationList = warehouseLocationBiz.queryList(WarehouseLocationQueryDto.builder().idList(locationIdList).build());
                        if (CollUtil.isNotEmpty(warehouseLocationList)) {
                            locationMap = warehouseLocationList.stream().collect(Collectors.toMap(WarehouseLocation::getId, Function.identity()));
                        }
                    }
                }
            }
        }

        List<StockReceipt> stockReceiptUpdateList = new ArrayList<>();
        List<OutInDetails> updateOutInDetails = new ArrayList<>();
        List<OutInDetailsAddDto> addDtoArrayList = new ArrayList<>();
        List<OutInReceipt> updateOutInReceipts = new ArrayList<>();
        List<OutInReceiptAddDto> addOutInReceiptAddDtos = new ArrayList<>();
        List<StockReceiptAddDto> stockReceiptAddList = new ArrayList<>();
        List<StockDetailsReceiptAddDto> addStockDetailsReceiptAddDtos = new ArrayList<>();
        List<StockDetailsReceipt> updateStockDetailsReceipts = new ArrayList<>();

        for (TransferReceipt transferReceipt : transferReceipts) {
            if (stringStockDetailsReceiptMap.containsKey(transferReceipt.getStockDetailsReceiptId())) {

                StockDetailsReceipt stockDetailsReceipt = stringStockDetailsReceiptMap.get(transferReceipt.getStockDetailsReceiptId());
                if (!stockReceiptMap.containsKey(stockDetailsReceipt.getStockReceiptId())) {
                    continue;
                }
                StockReceipt stockReceipt = stockReceiptMap.get(stockDetailsReceipt.getStockReceiptId());
                // 1.被调出的物料库存扣减
                // 调拨出库逻辑
                transferOutStock(transferReceipt, stockReceipt, stockDetailsReceipt, stockReceiptUpdateList, updateOutInDetails,
                        addDtoArrayList, updateOutInReceipts, addOutInReceiptAddDtos, updateStockDetailsReceipts);

                // 2.被调入的物料库存增加
                // 调拨入库逻辑
                transferInStock(transferReceipt, stockReceipt, stockDetailsReceipt, locationMap, stockReceiptAddList, stockReceiptUpdateList,
                        updateOutInDetails, addDtoArrayList, updateOutInReceipts, addOutInReceiptAddDtos, addStockDetailsReceiptAddDtos);

            }
        }
        // 更新库存
        auditOkAddOrUpdate(stockReceiptUpdateList, updateOutInDetails, addDtoArrayList, updateOutInReceipts, addOutInReceiptAddDtos, stockReceiptAddList, addStockDetailsReceiptAddDtos, updateStockDetailsReceipts);
    }

    /**
     * 调拨单审核通过后，更新库存信息
     *
     * @param stockReceiptUpdateList
     * @param updateOutInDetails
     * @param addDtoArrayList
     * @param updateOutInReceipts
     * @param addOutInReceiptAddDtos
     * @param stockReceiptAddList
     * @param addStockDetailsReceiptAddDtos
     * @param updateStockDetailsReceipts
     */
    private void auditOkAddOrUpdate(List<StockReceipt> stockReceiptUpdateList, List<OutInDetails> updateOutInDetails, List<OutInDetailsAddDto> addDtoArrayList, List<OutInReceipt> updateOutInReceipts, List<OutInReceiptAddDto> addOutInReceiptAddDtos, List<StockReceiptAddDto> stockReceiptAddList, List<StockDetailsReceiptAddDto> addStockDetailsReceiptAddDtos, List<StockDetailsReceipt> updateStockDetailsReceipts) {
        if (CollUtil.isNotEmpty(stockReceiptAddList)) {
            stockReceiptBiz.batchAdd(stockReceiptAddList);
        }
        if (CollUtil.isNotEmpty(stockReceiptUpdateList)) {
            stockReceiptBiz.updateBatchById(stockReceiptUpdateList);
        }
        if (CollUtil.isNotEmpty(addStockDetailsReceiptAddDtos)) {
            stockDetailsReceiptBiz.batchAdd(addStockDetailsReceiptAddDtos);
        }
        if (CollUtil.isNotEmpty(updateStockDetailsReceipts)) {
            stockDetailsReceiptBiz.updateBatchById(updateStockDetailsReceipts);
        }
        if (CollUtil.isNotEmpty(updateOutInDetails)) {
            outInDetailsBiz.updateBatchById(updateOutInDetails);
        }
        if (CollUtil.isNotEmpty(addDtoArrayList)) {
            outInDetailsBiz.batchAdd(addDtoArrayList);
        }
        if (CollUtil.isNotEmpty(updateOutInReceipts)) {
            outInReceiptBiz.updateBatchById(updateOutInReceipts);
        }
        if (CollUtil.isNotEmpty(addOutInReceiptAddDtos)) {
            outInReceiptBiz.batchAdd(addOutInReceiptAddDtos);
        }
    }

    /**
     * 获取待审核调拨单
     *
     * @param transferReceiptQueryDto
     * @return
     */
    private List<TransferReceipt> getCheckTransferReceipts(TransferReceiptQueryDto transferReceiptQueryDto) {
        if (CollUtil.isEmpty(transferReceiptQueryDto.getIdList())) {
            throw new ServiceException("请选择要审核的调拨单！");
        }

        List<TransferReceipt> transferReceipts = transferReceiptBiz.queryList(TransferReceiptQueryDto.builder().idList(transferReceiptQueryDto.getIdList()).build());

        if (CollUtil.isEmpty(transferReceipts)) {
            throw new ServiceException("调拨单不存在！");
        }
        List<TransferReceipt> transferReceiptList = transferReceipts.stream().filter(t -> TransferStatus.AUDIT_OK.getCode().equals(t.getTransferStatus())).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(transferReceiptList)) {
            throw new ServiceException("存在已审核的调拨单，请勿重复审核！");
        }
        return transferReceipts;
    }

    /**
     * 查询调拨单分页数据 分页
     *
     * @param queryTransferReceiptDto 查询转账收据dto
     * @return {@link PageInfo }<{@link TransferReceiptViewDto }>
     * @author lifuhao
     * @date 2024/07/09 17:22:59
     */
    @Override
    public PageInfo<TransferReceiptViewDto> queryTransferReceiptPage(TransferReceiptQueryDto queryTransferReceiptDto) {

        //获取查询日期区间
        if (CollUtil.isNotEmpty(queryTransferReceiptDto.getAuditTimeList())) {
            List<String> dayDates = queryTransferReceiptDto.getAuditTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0).toString()).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1).toString()).atStartOfDay();
            queryTransferReceiptDto.setStartAuditTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryTransferReceiptDto.setEndAuditTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }

        PageInfo<TransferReceiptViewDto> transferReceiptViewDtoPageInfo = transferReceiptBiz.queryTransferReceiptPage(queryTransferReceiptDto);
        if (transferReceiptViewDtoPageInfo == null) {
            return null;
        }
        for (TransferReceiptViewDto transferReceiptViewDto : transferReceiptViewDtoPageInfo.getList()) {
            transferReceiptViewDto.setTransferStatusName(TransferStatus.getNameByCode(transferReceiptViewDto.getTransferStatus()));
            transferReceiptViewDto.setTransferResultName(TransferResultStatus.getNameByCode(transferReceiptViewDto.getTransferResult()));
            transferReceiptViewDto.setBtnsStatus(transferReceiptViewDto.getTransferStatus());
        }


        return transferReceiptViewDtoPageInfo;
    }

    /**
     * 导出
     *
     * @param transferReceiptQueryDto 转账收据查询dto
     * @param response                回答
     * @author lifuhao
     * @date 2024/07/09 18:57:17
     */
    @Override
    public void export(TransferReceiptQueryDto transferReceiptQueryDto, HttpServletResponse response) {
        PageInfo<TransferReceiptViewDto> transferReceiptViewDtoPageInfo = transferReceiptBiz.queryTransferReceiptPage(transferReceiptQueryDto);

        if (transferReceiptViewDtoPageInfo == null) {
            throw new CheckedException("无数据导出");
        }

        List<TransferReceiptExportVo> list = new ArrayList<>();
        for (TransferReceiptViewDto transferReceiptViewDto : transferReceiptViewDtoPageInfo.getList()) {
            TransferReceiptExportVo transferReceiptExportVo = new TransferReceiptExportVo();
            BeanUtils.copyProperties(transferReceiptViewDto, transferReceiptExportVo);
            transferReceiptExportVo.setTransferStatus(TransferStatus.getNameByCode(transferReceiptViewDto.getTransferStatus()));
            transferReceiptExportVo.setTransferResult(TransferResultStatus.getNameByCode(transferReceiptViewDto.getTransferResult()));
            list.add(transferReceiptExportVo);
        }


        //导出数据
        ExcelUtil.exportExcel(list, "调拨单信息导出", TransferReceiptExportVo.class, response);
    }

    /**
     * 手动确认调拨
     *
     * @param scanCodeQueryVo 扫描码查询vo
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/02 09:10:02
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean handConfirmAuditOk(ScanCodeQueryVo scanCodeQueryVo) {
        if (StrUtil.isBlank(scanCodeQueryVo.getQrCode())) {
            throw new ServiceException("请扫描条码！");
        }
        RelaxCloth relaxCloth = new RelaxCloth();
        OutReceipt outReceipt = new OutReceipt();
        if (StrUtil.isNotBlank(scanCodeQueryVo.getRelaxClothId())) {
            relaxCloth = relaxClothBiz.queryById(scanCodeQueryVo.getRelaxClothId());
        }
        if (StrUtil.isNotBlank(scanCodeQueryVo.getOutReceiptId())) {
            outReceipt = outReceiptBiz.queryById(scanCodeQueryVo.getOutReceiptId());
        }

        handConfir(scanCodeQueryVo, relaxCloth, outReceipt);
        return Boolean.TRUE;
    }

    /**
     * 手持确认
     *
     * @param scanCodeQueryVo 扫描码查询vo
     * @param relaxCloth      松紧布
     * @param outReceipt      外出收据
     * @author lifuhao
     * @date 2024/08/02 09:34:53
     */
    private void handConfir(ScanCodeQueryVo scanCodeQueryVo, RelaxCloth relaxCloth, OutReceipt outReceipt) {
        if (relaxCloth == null && outReceipt == null) {
            throw new ServiceException("未找到对应订单");
        }
        String materialCode = null;
        String articleNo = null;
        String modelCode = null;
        if (relaxCloth != null && outReceipt == null) {
            materialCode = relaxCloth.getMaterialCode();
            articleNo = relaxCloth.getArticleNo();
            modelCode = relaxCloth.getModelCode();
        }
        if (relaxCloth == null && outReceipt != null) {
            materialCode = outReceipt.getMaterialCode();
            articleNo = outReceipt.getArticleNo();
            modelCode = outReceipt.getModelCode();
        }


        List<StockDetailsReceiptViewDto> stockDetailsReceiptViewDtos = stockDetailsReceiptService.queryList(StockDetailsReceiptQueryDto.builder().shippingOrderDetailsId(scanCodeQueryVo.getQrCode()).build());
        if (CollUtil.isEmpty(stockDetailsReceiptViewDtos)) {
            throw new ServiceException("未查到库存信息");
        }

        // 先校验下 和当前松布任务是否是相同的物料 如不同则提示
        String finalMaterialCode = materialCode;
        List<StockDetailsReceiptViewDto> detailsReceiptViewDtos = stockDetailsReceiptViewDtos.stream().filter(s ->
                s.getMaterialCode().equals(finalMaterialCode)).collect(Collectors.toList());
        if (CollUtil.isEmpty(detailsReceiptViewDtos)) {
            throw new ServiceException("当前订单物料与松布物料不匹配，请核对");
        }
        // 扫的订单信息可能存在多个不同款的库存信息(由调拨生成）
        String finalArticleNo = articleNo;
        String finalModelCode = modelCode;
        List<StockDetailsReceiptViewDto> detailsReceiptViewDtoList = detailsReceiptViewDtos.stream()
                .filter(s -> s.getArticleNo().equals(finalArticleNo) && s.getModelCode().equals(finalModelCode)).collect(Collectors.toList());


        // 物料相同 款号不相同
        List<StockDetailsReceiptViewDto> meterialStockDetailsReceiptViewDtos = stockDetailsReceiptViewDtos.stream().filter(s ->
                !s.getModelCode().equals(finalModelCode) &&
                        s.getMaterialCode().equals(finalMaterialCode)).collect(Collectors.toList());

        // 先判断是否有当前出库单对应款的库存信息 如有则可以去松布了 如果有其它款的并且物料相同的 走调拨逻辑
        StockDetailsReceiptViewDto stockDetailsReceiptViewDto = new StockDetailsReceiptViewDto();
        if (CollUtil.isEmpty(detailsReceiptViewDtoList) && CollUtil.isNotEmpty(meterialStockDetailsReceiptViewDtos)) {
            stockDetailsReceiptViewDto = meterialStockDetailsReceiptViewDtos.get(0);
            commonTransfer(outReceipt, relaxCloth, stockDetailsReceiptViewDto, Boolean.TRUE);
        } else {
            throw new ServiceException("调拨失败，未找到不同款的库存信息，请核对");
        }
    }

    /**
     * 公共调拨逻辑处理
     *
     * @param outReceipt                 外出收据
     * @param stockDetailsReceiptViewDto 库存明细收货清单
     * @author lifuhao
     * @date 2024/07/26 21:42:15
     */
    private void commonTransfer(OutReceipt outReceipt, RelaxCloth relaxCloth, StockDetailsReceiptViewDto stockDetailsReceiptViewDto, Boolean isOut) {
        TransferReceiptAddDto transferReceiptAddDto = new TransferReceiptAddDto();
        BeanUtils.copyProperties(stockDetailsReceiptViewDto, transferReceiptAddDto);
        transferReceiptAddDto.setTransferOrderNumber(getTransferOrderNumber("DB"));
        if (Objects.isNull(outReceipt) && !Objects.isNull(relaxCloth)) {
            transferReceiptAddDto.setTransferModelCode(relaxCloth.getModelCode());
            transferReceiptAddDto.setTransferArticleNo(relaxCloth.getArticleNo());
        } else {
            transferReceiptAddDto.setTransferModelCode(outReceipt.getModelCode());
            transferReceiptAddDto.setTransferArticleNo(outReceipt.getArticleNo());
        }
        transferReceiptAddDto.setTransferQuantity(stockDetailsReceiptViewDto.getStockQuantity());
        transferReceiptAddDto.setStockDetailsReceiptId(stockDetailsReceiptViewDto.getId());
        transferReceiptAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
//        transferReceiptAddDto.setTransferStatus(TransferStatus.AUDIT_OK.getCode());
        transferReceiptAddDto.setTransferResult(TransferResultStatus.PASS.getCode());
        transferReceiptAddDto.setUpdateTime(null);
        transferReceiptAddDto.setUpdater(null);
        transferReceiptAddDto.setUpdateName(null);
        transferReceiptAddDto.setCreateName(null);
        transferReceiptAddDto.setCreator(null);
        TransferReceipt transferReceipt = transferReceiptBiz.addDto(transferReceiptAddDto);

        TransferReceiptQueryDto transferReceiptQueryDto = TransferReceiptMapper.INSTANCE.queryDto2EntityTo(transferReceipt);
        transferReceiptQueryDto.setIdList(Arrays.asList(transferReceipt.getId()));

        this.auditOk(transferReceiptQueryDto);

    }


    /**
     * 库存转移
     *
     * @param transferReceipt        转账收据
     * @param stockReceipt           库存收据
     * @param locationMap            位置图
     * @param stockReceiptAddList    库存收据添加列表
     * @param stockReceiptUpdateList 库存收据更新列表
     * @param updateOutInDetails     更新详细信息
     * @param addDtoArrayList        将dto添加到数组列表
     * @param updateOutInReceipts    更新出入库
     * @param addOutInReceiptAddDtos 在收货中添加dto
     * @author lifuhao
     * @date 2024/07/08 21:11:33
     */
    private void transferInStock(TransferReceipt transferReceipt, StockReceipt stockReceipt, StockDetailsReceipt stockDetailsReceipt, Map<String, WarehouseLocation> locationMap,
                                 List<StockReceiptAddDto> stockReceiptAddList, List<StockReceipt> stockReceiptUpdateList, List<OutInDetails> updateOutInDetails,
                                 List<OutInDetailsAddDto> addDtoArrayList, List<OutInReceipt> updateOutInReceipts, List<OutInReceiptAddDto> addOutInReceiptAddDtos, List<StockDetailsReceiptAddDto> addStockDetailsReceiptAddDtos) {

        // 保存入库明细
        StockDetailsReceiptAddDto s = new StockDetailsReceiptAddDto();
        s.setTenantId(TenantEnum.CHANGTING.getCode());
        s.setStockQuantity(transferReceipt.getTransferQuantity());
        s.setDeliveryDyelot(stockReceipt.getDeliveryDyelot());
        s.setColor(stockDetailsReceipt.getColor());
        s.setWidth(stockDetailsReceipt.getWidth());
        s.setGram(stockDetailsReceipt.getGram());
        s.setUnit(stockDetailsReceipt.getUnit());
        s.setMaterialType(stockDetailsReceipt.getMaterialType());
        s.setVolumeNumber(stockDetailsReceipt.getVolumeNumber());
        s.setInReceiptId(stockDetailsReceipt.getId());
        s.setShippingOrderDetailsId(stockDetailsReceipt.getShippingOrderDetailsId());


        // 2.1保存库存信息
        List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto
                .builder()
                .eqAreaId(stockReceipt.getAreaId())
                .eqLocationId(stockReceipt.getLocationId())
                .eqWarehouseId(stockReceipt.getWarehouseId())
                .materialCode(transferReceipt.getMaterialCode())
                .materialName(transferReceipt.getMaterialName())
                .modelCode(transferReceipt.getTransferModelCode())
                .articleNo(transferReceipt.getTransferArticleNo())
                .deliveryDyelot(stockReceipt.getDeliveryDyelot())
                .isItNull(true)
                .build());
        if (CollUtil.isEmpty(stockReceipts)) {
            StockReceiptAddDto stockReceiptAddDto = new StockReceiptAddDto();
            BeanUtils.copyProperties(stockReceipt, stockReceiptAddDto);
            stockReceiptAddDto.setId(IdUtil.getSnowflakeNextIdStr());
            stockReceiptAddDto.setStockQuantity(transferReceipt.getTransferQuantity());
            stockReceiptAddDto.setInputUserName(LoginHelper.getUsername());
            stockReceiptAddDto.setInputTime(LocalDateTime.now());
            stockReceiptAddDto.setModelCode(transferReceipt.getTransferModelCode());
            stockReceiptAddDto.setArticleNo(transferReceipt.getTransferArticleNo());
            if (locationMap.containsKey(stockReceipt.getLocationId())) {
                stockReceiptAddDto.setMinStock(transferReceipt.getTransferQuantity());
                stockReceiptAddDto.setMaxStock(transferReceipt.getTransferQuantity());
            }
            stockReceiptAddDto.setUpdateName(null);
            stockReceiptAddDto.setUpdater(null);
            stockReceiptAddDto.setUpdateTime(null);
            stockReceiptAddDto.setCreateName(null);
            stockReceiptAddDto.setCreator(null);
            s.setStockReceiptId(stockReceiptAddDto.getId());
//            addStockDetailsReceiptAddDtos.add(s);
            stockReceiptAddList.add(stockReceiptAddDto);
        } else {
            StockReceipt stockReceiptUpdate = stockReceipts.get(0);
            BigDecimal stockQuantity = stockReceiptUpdate.getStockQuantity().add(transferReceipt.getTransferQuantity());
            stockReceiptUpdate.setStockQuantity(stockQuantity);
            s.setStockReceiptId(stockReceiptUpdate.getId());
//            addStockDetailsReceiptAddDtos.add(s);
            stockReceiptUpdateList.add(stockReceiptUpdate);
        }
        StockDetailsReceipt detailsReceipt = stockDetailsReceiptBiz.add(s);

        // 2.2更新入库单明细
        List<OutInDetails> outInDetails = outInDetailsBiz.queryList(OutInDetailsQueryDto.builder()
                .eqWarehouseId(stockReceipt.getWarehouseId())
                .eqWarehouseAreaId(stockReceipt.getAreaId())
                .eqWarehouseLocationId(stockReceipt.getLocationId())
                .inoutReceiptType("4")
                .inoutStatus(InOutStatus.IN_STATUS.getCode())
                .dyelot(stockReceipt.getDeliveryDyelot())
                .articleNo(transferReceipt.getTransferArticleNo())
                .materialType(stockReceipt.getMaterialType())
                .modelCode(transferReceipt.getTransferModelCode())
                .materialCode(transferReceipt.getMaterialCode())
                .materialName(transferReceipt.getMaterialName())
                .volumeNumber(stockDetailsReceipt.getVolumeNumber())
                .stockDetailsReceiptId(detailsReceipt.getId())
                .isItNull(true).build());
        if (CollUtil.isNotEmpty(outInDetails)) {
            OutInDetails outInDetailsInfo = outInDetails.get(0);
            outInDetailsInfo.setInoutStatus(InOutStatus.IN_STATUS.getCode());
            outInDetailsInfo.setInoutReceiptType("4");
            outInDetailsInfo.setOperationsQuantity(outInDetailsInfo.getOperationsQuantity().add(transferReceipt.getTransferQuantity()));
            updateOutInDetails.add(outInDetailsInfo);
        } else {
            // 新增入库明细
            OutInDetailsAddDto outInDetailsAddDto = new OutInDetailsAddDto();
            BeanUtils.copyProperties(stockReceipt, outInDetailsAddDto);
            outInDetailsAddDto.setWarehouseAreaId(stockReceipt.getAreaId());
            outInDetailsAddDto.setWarehouseLocationId(stockReceipt.getLocationId());
            outInDetailsAddDto.setInoutStatus(InOutStatus.IN_STATUS.getCode());
            outInDetailsAddDto.setInoutReceiptType("4");
            outInDetailsAddDto.setOperationsQuantity(transferReceipt.getTransferQuantity());
            outInDetailsAddDto.setDyelot(stockReceipt.getDeliveryDyelot());
            outInDetailsAddDto.setArticleNo(transferReceipt.getTransferArticleNo());
            outInDetailsAddDto.setModelCode(transferReceipt.getTransferModelCode());
            outInDetailsAddDto.setStyleClassifyName(stockReceipt.getStyleClassifyName());
            outInDetailsAddDto.setUpdateName(null);
            outInDetailsAddDto.setUpdater(null);
            outInDetailsAddDto.setUpdateTime(null);
            outInDetailsAddDto.setCreateName(null);
            outInDetailsAddDto.setCreator(null);
            outInDetailsAddDto.setVolumeNumber(stockDetailsReceipt.getVolumeNumber());
            outInDetailsAddDto.setStockDetailsReceiptId(detailsReceipt.getId());
            addDtoArrayList.add(outInDetailsAddDto);
        }

        // 2.3更新出库汇总明细
        List<OutInReceipt> outInReceipts = outInReceiptBiz.queryList(OutInReceiptQueryDto.builder()
                .eqWarehouseId(stockReceipt.getWarehouseId())
                .eqWarehouseAreaId(stockReceipt.getAreaId())
                .eqWarehouseLocationId(stockReceipt.getLocationId())
                .dyelot(stockReceipt.getDeliveryDyelot())
                .articleNo(transferReceipt.getTransferArticleNo())
                .modelCode(transferReceipt.getTransferModelCode())
                .isItNull(true)
                .build());

        if (CollUtil.isNotEmpty(outInReceipts)) {
            // 存在相同库位相同款的出入库单，更新出入库汇总的入库数量
            OutInReceipt outInReceipt = outInReceipts.get(0);
            outInReceipt.setInputQuantity(outInReceipt.getInputQuantity().add(transferReceipt.getTransferQuantity()));
            outInReceipt.setStockQuantity(outInReceipt.getStockQuantity().add(transferReceipt.getTransferQuantity()));
            updateOutInReceipts.add(outInReceipt);
        } else {
            // 新增出入库汇总
            OutInReceiptAddDto outInReceiptAddDto = new OutInReceiptAddDto();
            BeanUtils.copyProperties(stockReceipt, outInReceiptAddDto);
            outInReceiptAddDto.setWarehouseAreaId(stockReceipt.getAreaId());
            outInReceiptAddDto.setWarehouseLocationId(stockReceipt.getLocationId());
            outInReceiptAddDto.setInputQuantity(transferReceipt.getTransferQuantity());
            outInReceiptAddDto.setOutQuantity(BigDecimal.ZERO);
            outInReceiptAddDto.setStockQuantity(transferReceipt.getTransferQuantity());
            outInReceiptAddDto.setDyelot(stockReceipt.getDeliveryDyelot());
            outInReceiptAddDto.setArticleNo(transferReceipt.getTransferArticleNo());
            outInReceiptAddDto.setModelCode(transferReceipt.getTransferModelCode());
//                    outInReceiptAddDto.setStyleClassifyName(stockReceipt.getStyleClassifyName());
            outInReceiptAddDto.setUpdateName(null);
            outInReceiptAddDto.setUpdater(null);
            outInReceiptAddDto.setUpdateTime(null);
            outInReceiptAddDto.setCreateName(null);
            outInReceiptAddDto.setCreator(null);
            addOutInReceiptAddDtos.add(outInReceiptAddDto);
        }
    }

    /**
     * 调拨出库
     *
     * @param transferReceipt        转账收据
     * @param stockReceipt           库存收据
     * @param stockReceiptUpdateList 库存收据更新列表
     * @param updateOutInDetails     更新详细信息
     * @param addDtoArrayList        将dto添加到数组列表
     * @param updateOutInReceipts    更新出入库
     * @param addOutInReceiptAddDtos 在收货中添加dto
     * @author lifuhao
     * @date 2024/07/08 20:26:31
     */
    private void transferOutStock(TransferReceipt transferReceipt, StockReceipt stockReceipt, StockDetailsReceipt stockDetailsReceipt, List<StockReceipt> stockReceiptUpdateList,
                                  List<OutInDetails> updateOutInDetails, List<OutInDetailsAddDto> addDtoArrayList, List<OutInReceipt> updateOutInReceipts,
                                  List<OutInReceiptAddDto> addOutInReceiptAddDtos, List<StockDetailsReceipt> updateStockDetailsReceipts) {
        if (stockDetailsReceipt.getStockQuantity().compareTo(transferReceipt.getTransferQuantity()) < 0) {
            throw new ServiceException(transferReceipt.getTransferOrderNumber() + "要调拨的库存数量不足,审核失败");
        }

        // 1.1 被调出的物料库存扣减
        stockReceipt.setStockQuantity(stockReceipt.getStockQuantity().subtract(transferReceipt.getTransferQuantity()));
        stockReceiptUpdateList.add(stockReceipt);

        // 1.1 被调出的物料库存扣减
        stockDetailsReceipt.setStockQuantity(stockDetailsReceipt.getStockQuantity().subtract(transferReceipt.getTransferQuantity()));
        updateStockDetailsReceipts.add(stockDetailsReceipt);

        // 1.2 出入库明细表更新
        List<OutInDetails> outInDetails = outInDetailsBiz.queryList(OutInDetailsQueryDto.builder()
                .eqWarehouseId(stockReceipt.getWarehouseId())
                .eqWarehouseAreaId(stockReceipt.getAreaId())
                .eqWarehouseLocationId(stockReceipt.getLocationId())
                .inoutStatus(InOutStatus.OUT_STATUS.getCode())
                .inoutReceiptType("4")
                .articleNo(stockReceipt.getArticleNo())
                .dyelot(stockReceipt.getDeliveryDyelot())
                .modelCode(stockReceipt.getModelCode())
                .materialCode(stockReceipt.getMaterialCode())
                .materialName(stockReceipt.getMaterialName())
                .volumeNumber(stockDetailsReceipt.getVolumeNumber())
                .stockDetailsReceiptId(stockDetailsReceipt.getId())
                .isItNull(true).build());

        if (CollUtil.isNotEmpty(outInDetails)) {
            OutInDetails outInDetailsInfo = outInDetails.get(0);
            outInDetailsInfo.setOperationsQuantity(outInDetailsInfo.getOperationsQuantity().add(transferReceipt.getTransferQuantity()));
            updateOutInDetails.add(outInDetailsInfo);
        } else {
            // 新增出库明细
            OutInDetailsAddDto outInDetailsAddDto = new OutInDetailsAddDto();
            BeanUtils.copyProperties(stockReceipt, outInDetailsAddDto);
            outInDetailsAddDto.setWarehouseAreaId(stockReceipt.getAreaId());
            outInDetailsAddDto.setWarehouseLocationId(stockReceipt.getLocationId());
            outInDetailsAddDto.setInoutStatus(InOutStatus.OUT_STATUS.getCode());
            outInDetailsAddDto.setInoutReceiptType("4");
            outInDetailsAddDto.setOperationsQuantity(transferReceipt.getTransferQuantity());
            outInDetailsAddDto.setDyelot(stockReceipt.getDeliveryDyelot());
            outInDetailsAddDto.setUpdateName(null);
            outInDetailsAddDto.setUpdater(null);
            outInDetailsAddDto.setUpdateTime(null);
            outInDetailsAddDto.setCreateName(null);
            outInDetailsAddDto.setCreator(null);
            outInDetailsAddDto.setVolumeNumber(stockDetailsReceipt.getVolumeNumber());
            outInDetailsAddDto.setStockDetailsReceiptId(stockDetailsReceipt.getId());
            addDtoArrayList.add(outInDetailsAddDto);
        }

        // 1.3 出入库汇总表更新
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
            outInReceipt.setOutQuantity(outInReceipt.getOutQuantity().add(transferReceipt.getTransferQuantity()));
            outInReceipt.setStockQuantity(outInReceipt.getStockQuantity().compareTo(transferReceipt.getTransferQuantity()) > 0 ?
                    outInReceipt.getStockQuantity().subtract(transferReceipt.getTransferQuantity()) : BigDecimal.ZERO);
            updateOutInReceipts.add(outInReceipt);
        } else {

            // 新增出入库汇总
            OutInReceiptAddDto outInReceiptAddDto = new OutInReceiptAddDto();
            BeanUtils.copyProperties(stockReceipt, outInReceiptAddDto);
            outInReceiptAddDto.setWarehouseLocationId(stockReceipt.getLocationId());
            outInReceiptAddDto.setOutQuantity(transferReceipt.getTransferQuantity());
            outInReceiptAddDto.setInputQuantity(BigDecimal.ZERO);
            outInReceiptAddDto.setStockQuantity(BigDecimal.ZERO);
            outInReceiptAddDto.setDyelot(stockReceipt.getDeliveryDyelot());
            outInReceiptAddDto.setUpdateName(null);
            outInReceiptAddDto.setUpdater(null);
            outInReceiptAddDto.setUpdateTime(null);
            outInReceiptAddDto.setCreateName(null);
            outInReceiptAddDto.setCreator(null);
            addOutInReceiptAddDtos.add(outInReceiptAddDto);
        }
    }

    /**
     * 获取调拨单号
     *
     * @param prefix 标识
     * @return {@link String}
     */
    private String getTransferOrderNumber(String prefix) {

        if (StrUtil.isBlank(prefix)) {
            throw new ServiceException("标识不能为空");
        }
        String datePart = LocalDate.now().format(DATE_FORMATTER);
        SecureRandom random = new SecureRandom();
        int i = random.nextInt(9000);
        //补0
        String iStr = String.format("%04d", i);
        //生成单号
        String transferOrderNumber = prefix + datePart + iStr;

        List<TransferReceipt> transferReceipts = transferReceiptBiz.queryList(TransferReceiptQueryDto.builder().transferOrderNumber(transferOrderNumber).build());
        if (CollUtil.isNotEmpty(transferReceipts)) {
            getTransferOrderNumber(prefix);
        }
        return transferOrderNumber;
    }
}
