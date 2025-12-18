package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.data.client.DataBasicInfoConfigClient;
import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.client.DataCustomerClient;
import com.cnatii.mom.common.data.client.DataMaterialClient;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.BasicInfoConfigCodeEnum;
import com.cnatii.mom.common.enums.data.FabricType;
import com.cnatii.mom.common.enums.data.MaterialType;
import com.cnatii.mom.common.enums.hanger.Status;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import com.cnatii.mom.common.product.dto.add.OperationRecordsAddDto;
import com.cnatii.mom.common.product.dto.add.PurchaseDetailRateAddDto;
import com.cnatii.mom.common.product.dto.add.PurchaseOrderDetailAddDto;
import com.cnatii.mom.common.product.dto.add.PurchaseRequestAddDto;
import com.cnatii.mom.common.product.dto.modify.PurchaseOrderDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.resource.client.ResourceOssClient;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.common.third.client.ThirdEScmClient;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmAccessoriesDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmFabricDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmQueryMaterialDto;
import com.cnatii.mom.common.third.dto.sap.ThirdSapPurchaseOrderDto;
import com.cnatii.mom.common.third.dto.sap.ThirdSapPurchaseOrderRspDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.ModelBomMapper;
import com.cnatii.mom.product.mapper.PurchaseDetailRateMapper;
import com.cnatii.mom.product.mapper.PurchaseOrderDetailMapper;
import com.cnatii.mom.product.service.LossesRuleService;
import com.cnatii.mom.product.service.PurchaseOrderDetailService;
import com.cnatii.mom.product.vo.input.EasyPoiMrpDetailVo;
import com.cnatii.mom.product.vo.input.EasyPoiPurchaseOrderDetailVo;
import com.cnatii.mom.product.vo.input.PurchaseOrderDetailLossUpdateExportVo;
import com.cnatii.mom.product.vo.input.PurchaseOrderDetailPostVo;
import com.cnatii.mom.product.vo.output.*;
import com.cnatii.mom.product.vo.query.PurchaseOrderDetailQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 采购订单明细表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-05-08
 */
@Service
@Slf4j
public class PurchaseOrderDetailServiceImpl implements PurchaseOrderDetailService {

    @Resource
    private PurchaseOrderDetailBiz purchaseOrderDetailBiz;

    @Resource
    private ProcurementOrderBiz procurementOrderBiz;

    @Resource
    private ProcurementArticleBiz procurementArticleBiz;

    @Resource
    private PurchaseDetailRateBiz purchaseDetailRateBiz;

    @Resource
    private LossesRuleService lossesRuleService;
    @Resource
    private ThirdEScmClient eScmClient;

    @Resource
    private ResourceOssClient ossClient;

    @Resource
    private PurchaseRequestBiz purchaseRequestBiz;

    @Resource
    private OperationRecordsBiz operationRecordsBiz;

    @Resource
    private DataBrandClient dataBrandClient;

    @Resource
    private EmailRecordBiz emailRecordBiz;

    @Resource
    private DataCustomerClient dataCustomerClient;

    @Resource
    private OrderBiz orderBiz;

    @Resource
    private ModelBomBiz modelBomBiz;

    @Resource
    private ModelBomItemBiz modelBomItemBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;

    private final String CQ_CODE = "CQ";

    @Resource
    private ModelSizeBiz modelSizeBiz;

    @Resource
    private OrderDetailsBiz orderDetailsBiz;

    @Resource
    private DataMaterialClient dataMaterialClient;

    @Resource
    private MessageClient messageClient;

    @Resource
    private ThirdSapClient thirdSapClient;

    /**
     * 更新物料详情中的预下单数
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateProQuantity(PurchaseOrderDetailModifyDto modifyDto) {
        PurchaseOrderDetail purchaseOrderDetail = purchaseOrderDetailBiz.queryById(modifyDto.getId());
        ProcurementArticle article = procurementArticleBiz.queryById(purchaseOrderDetail.getPurchaseOrderArticleId());
        article.setPreOrderQuantity(modifyDto.getPreOrderQuantity());
        return procurementArticleBiz.updateById(article);
    }

    /**
     * 材料详情导出表格
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    @Override
    public void materialDetailExportExcel(PurchaseOrderDetailQueryDto queryDto, HttpServletResponse response) {
        if (CollUtil.isEmpty(queryDto.getProcurementOrderIdList())) {
            throw new CheckedException("待采订单主键列表不能为空");
        }

        List<PurchaseOrderDetailViewDto> viewDtoList = this.queryList(queryDto);
        List<PurchaseOrderDetailViewDto> purchaseOrderDetailViewDtos = new ArrayList<>();
        if (CollUtil.isNotEmpty(viewDtoList)) {
            purchaseOrderDetailViewDtos = viewDtoList.stream().sorted(Comparator.comparing(PurchaseOrderDetailViewDto::getArticleNo)
                    .thenComparing(p -> "-".equals(p.getUsePart()) ? null : p.getUsePart(), Comparator.nullsLast(Comparator.naturalOrder()))).collect(Collectors.toList());
        }

        AtomicInteger i = new AtomicInteger(1);
        purchaseOrderDetailViewDtos.stream().collect(Collectors.groupingBy(PurchaseOrderDetailViewDto::getPurchaseOrderArticleId)).forEach((articleId, tmpList) -> {
            for (PurchaseOrderDetailViewDto purchaseOrderDetailViewDto : tmpList) {
                purchaseOrderDetailViewDto.setRowNo(i.getAndIncrement());
            }
        });
        List<PurchaseOrderDetailExportVo> exportVoList = PurchaseOrderDetailMapper.INSTANCE.viewDtoList2ExportVoList(purchaseOrderDetailViewDtos);
        exportVoList.sort(Comparator.comparing(PurchaseOrderDetailExportVo::getRowNo));
        if (CollUtil.isEmpty(exportVoList)) {
            throw new CheckedException("无数据可导出");
        }
        ExcelUtil.exportExcel(exportVoList, "待采购订单采购详情导出", PurchaseOrderDetailExportVo.class, response);
    }

    /**
     * mrp计算详情excel导出
     *
     * @param queryDto 查询dto
     * @param response 回答
     */
    @Override
    public void mrpDetailExportExcel(PurchaseOrderDetailQueryDto queryDto, HttpServletResponse response) {
        if (CollUtil.isEmpty(queryDto.getProcurementOrderIdList())) {
            throw new CheckedException("待采订单主键列表不能为空");
        }
        List<PurchaseOrderDetailViewDto> viewDtoList = this.queryList(PurchaseOrderDetailQueryDto
                .builder().procurementOrderIdList(queryDto.getProcurementOrderIdList()).build());
        List<PurchaseDetailRate> rateList = null;
        if (CollUtil.isNotEmpty(viewDtoList)) {
            List<String> detailIdList = viewDtoList.stream().map(PurchaseOrderDetailViewDto::getId).distinct().toList();
            if (CollUtil.isNotEmpty(detailIdList)) {
                rateList = purchaseDetailRateBiz.queryList(PurchaseDetailRateQueryDto.builder().purchaseDetailIdList(detailIdList).build());
            }
        }
        Workbook sheets = this.exportMrpExcel(viewDtoList, rateList);
        try {
            response.setContentType("application/vnd.ms-excel;charset=utf-8");
            response.setHeader("content-disposition", "attachment;fileName=" + URLEncoder.encode("MRP导出.xls", StandardCharsets.UTF_8));
            ServletOutputStream os = response.getOutputStream();
            sheets.write(os);
            os.close();
            sheets.close();
        } catch (Exception e) {
            log.error("MRP导出报错:{}", e.getMessage());
            throw new CheckedException("MRP导出报错");
        }
    }

    /**
     * 导出MRP表格
     *
     * @param viewDtoList 查看dto列表
     * @param rateList    费率表
     */
    private Workbook exportMrpExcel(List<PurchaseOrderDetailViewDto> viewDtoList, List<PurchaseDetailRate> rateList) {
        //写入表头
        List<ExcelExportEntity> colList = new ArrayList<>();
        ExcelExportEntity colEntity = new ExcelExportEntity("季度", "quarter");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("品名", "styleClassifyName");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("货号", "articleNo");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("供应商简称", "materialsFactory");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("物料类型", "materialType");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("商品编号", "productCode");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("物料编号", "materialNo");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("物料名称", "materialName");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("物料详情", "fabricDetail");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("颜色部位", "colorPart");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("用法部位", "usePart");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("部位代码", "partCode");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("对色标准", "colorComparisonStandard");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("撞色标准", "clashingColorInformation");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("损耗", "wastage");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("成衣数", "finishQuantity");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("库存数量", "stockQuantity");
        colList.add(colEntity);

        colEntity = new ExcelExportEntity("扣减库存数量", "deductStockQuantity");
        colList.add(colEntity);

        //处理利率信息
        handleRateListAdd(rateList, colList);

        //写入数据
        List<Map<String, Object>> list = new ArrayList<>();
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (PurchaseOrderDetailViewDto viewDto : viewDtoList) {
                Map<String, Object> row = new HashMap<>();
                row.put("quarter", viewDto.getQuarterDictionaryDetailName());
                row.put("articleNo", viewDto.getArticleNo());
                row.put("materialsFactory", viewDto.getMaterialsFactory());
                row.put("materialType", viewDto.getMaterialType());
                row.put("productCode", viewDto.getProductCode());
                row.put("materialNo", viewDto.getMaterialNo());
                row.put("materialName", viewDto.getMaterialName());
                row.put("fabricDetail", viewDto.getFabricDetail());
                row.put("colorPart", viewDto.getColorPart());
                row.put("usePart", viewDto.getUsePart());
                row.put("partCode", viewDto.getPartCode());
                row.put("colorComparisonStandard", viewDto.getColorComparisonStandard());
                row.put("clashingColorInformation", viewDto.getClashingColorInformation());
                row.put("wastage", viewDto.getWastage());
                row.put("finishQuantity", viewDto.getFinishQuantity());
                row.put("stockQuantity", viewDto.getStockQuantity());
                row.put("deductStockQuantity", viewDto.getDeductStockQuantity());
                row.put("styleClassifyName", viewDto.getStyleClassifyName());
                //处理差异和数量
                handleRowDiffAndOrderNumber(viewDto, row);
                list.add(row);
            }
        }
        // 处理空数据情况，添加一条空记录以避免ExcelExportUtil出错
        if (list.isEmpty()) {
            Map<String, Object> emptyRow = new HashMap<>();
            // 为所有列添加空值
            for (ExcelExportEntity entity : colList) {
                emptyRow.put((String) entity.getKey(), "");
            }
            list.add(emptyRow);
        }
        return ExcelExportUtil.exportExcel(new ExportParams(), colList,
                list);
    }

    private static void handleRowDiffAndOrderNumber(PurchaseOrderDetailViewDto viewDto, Map<String, Object> row) {
        if (CollUtil.isNotEmpty(viewDto.getRateList())) {
            for (PurchaseDetailRateViewDto tmpRate : viewDto.getRateList().stream().sorted(Comparator.comparing(PurchaseDetailRateViewDto::getCreateTime).reversed()).toList()) {
                if (tmpRate.getPassRate() != null) {
                    row.put(tmpRate.getPassRateCode(), tmpRate.getPassRate().setScale(4, BigDecimal.ROUND_HALF_UP));
                } else {
                    row.put(tmpRate.getPassRateCode(), tmpRate.getPassRate());
                }
                if (tmpRate.getSingleQuantity() != null) {
                    row.put(tmpRate.getPassRateCode() + "_order_number", tmpRate.getSingleQuantity().stripTrailingZeros().toPlainString());
                } else {
                    row.put(tmpRate.getPassRateCode() + "_order_number", tmpRate.getSingleQuantity());
                }
                if (tmpRate.getDifferent() != null) {
                    row.put(tmpRate.getPassRateCode() + "_diff", tmpRate.getDifferent().stripTrailingZeros().toPlainString());
                } else {
                    row.put(tmpRate.getPassRateCode() + "_diff", tmpRate.getDifferent());
                }
            }
        }
    }

    private static void handleRateListAdd(List<PurchaseDetailRate> rateList, List<ExcelExportEntity> colList) {
        ExcelExportEntity colEntity;
        if (CollUtil.isNotEmpty(rateList)) {
            List<PurchaseDetailRate> checkRate = rateList.stream().collect(Collectors.groupingBy(PurchaseDetailRate::getPassRateCode))
                    .entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, j -> j.getValue().get(0))).values().stream().toList();
            if (CollUtil.isNotEmpty(checkRate)) {
                checkRate = checkRate.stream().sorted(Comparator.comparing(PurchaseDetailRate::getCreateTime)).collect(Collectors.toList());
                for (int i = 0; i < checkRate.size(); i++) {
                    //公共料率表头赋值
                    if (CommonRate.SYSTEM.getCode().equals(checkRate.get(i).getPassRateCode())) {
                        ExcelExportEntity tmpColEntity = new ExcelExportEntity("料率(系统)", CommonRate.SYSTEM.getCode());
                        colList.add(tmpColEntity);
                    }
                    //导入料率表头赋值
                    if (!CommonRate.SYSTEM.getCode().equals(checkRate.get(i).getPassRateCode())) {
                        colEntity = new ExcelExportEntity("料率(" + checkRate.get(i).getPassRateName() + ")", checkRate.get(i).getPassRateCode());
                        colList.add(colEntity);

                        colEntity = new ExcelExportEntity("下单数(" + checkRate.get(i).getPassRateName() + ")", checkRate.get(i).getPassRateCode() + "_order_number");
                        colList.add(colEntity);

                        if (i == checkRate.size() - 1) {
                            colEntity = new ExcelExportEntity("差值", checkRate.get(i).getPassRateCode() + "_diff");
                            colList.add(colEntity);
                        }

                    }
                }
            }
        }
    }

    /**
     * 材料详情导入表格
     *
     * @param file 文件
     * @return {@link Boolean}
     */
    @Override
    public Boolean materialDetailImportExcel(MultipartFile file, PurchaseOrderDetailQueryDto queryDto) {
        List<EasyPoiPurchaseOrderDetailVo> purchaseOrderList = getImportDataList(file, queryDto);
        if (purchaseOrderList == null) {
            return false;
        }
        //导入数据做键值对
        Map<String, EasyPoiPurchaseOrderDetailVo> importMap = purchaseOrderList.stream().collect(Collectors.toMap(i -> i.getArticleNo() + "-" + i.getMaterialsFactory() + "-" + i.getMaterialName(), Function.identity()));
        //2.查询所有的货号数据集
        List<ProcurementArticle> articleList = procurementArticleBiz.queryList(ProcurementArticleQueryDto.builder().procurementOrderIdList(queryDto.getProcurementOrderIdList()).build());
        //3. 查询所有的详情数据集
        List<PurchaseOrderDetail> detailList = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder().procurementOrderIdList(queryDto.getProcurementOrderIdList()).build());

        List<PurchaseOrderDetailViewDto> updateArticleList = new ArrayList<>();
        if (CollUtil.isNotEmpty(detailList)) {
            for (PurchaseOrderDetail tmpDetail : detailList) {
                if (CollUtil.isNotEmpty(importMap)) {
                    EasyPoiPurchaseOrderDetailVo tmpImportVo = importMap.get(tmpDetail.getArticleNo() + "-" + tmpDetail.getMaterialsFactory() + "-" + tmpDetail.getMaterialName());
                    if (tmpImportVo != null) {
                        //插入更新预下单数的数据集
                        PurchaseOrderDetailViewDto tmpUpdateVo = new PurchaseOrderDetailViewDto();
                        tmpUpdateVo.setId(tmpDetail.getId());
                        tmpUpdateVo.setPurchaseOrderArticleId(tmpDetail.getPurchaseOrderArticleId());
                        tmpUpdateVo.setPreOrderQuantity(tmpImportVo.getPreOrderQuantity());
                        updateArticleList.add(tmpUpdateVo);
                        //其他信息做覆盖
                        tmpDetail.setCoordinateMaterialDeliveryDate(tmpImportVo.getCoordinateMaterialDeliveryDate());
                        tmpDetail.setFirstDeliveryDate(tmpImportVo.getFirstDeliveryDate());
                        tmpDetail.setDeliveryScheduleTracking(tmpImportVo.getDeliveryScheduleTracking());
                        tmpDetail.setLatestMaterialDate(tmpImportVo.getLatestMaterialDate());
                        tmpDetail.setBatchBoardInformation(tmpImportVo.getBatchBoardInformation());
                        tmpDetail.setOrderCondition(tmpImportVo.getOrderCondition());
                    }
                }
            }
        }
        Map<String, List<PurchaseOrderDetailViewDto>> updateMap = null;
        if (CollUtil.isNotEmpty(updateArticleList)) {
            updateMap = updateArticleList.stream().collect(Collectors.groupingBy(PurchaseOrderDetailViewDto::getPurchaseOrderArticleId));
        }

        if (CollUtil.isNotEmpty(articleList)) {
            for (ProcurementArticle article : articleList) {
                if (CollUtil.isNotEmpty(updateMap)) {
                    List<PurchaseOrderDetailViewDto> tmpDetailList = updateMap.get(article.getId());
                    if (CollUtil.isNotEmpty(tmpDetailList)) {
                        article.setPreOrderQuantity(tmpDetailList.stream().mapToLong(PurchaseOrderDetailViewDto::getPreOrderQuantity).max().orElse(0));
                    }
                }
            }

        }
        if (CollUtil.isNotEmpty(articleList)) {
            procurementArticleBiz.updateBatchById(articleList);
        }
        if (CollUtil.isNotEmpty(detailList)) {
            purchaseOrderDetailBiz.updateBatchById(detailList);
        }
        return true;
    }

    private static List<EasyPoiPurchaseOrderDetailVo> getImportDataList(MultipartFile file, PurchaseOrderDetailQueryDto queryDto) {
        if (CollUtil.isEmpty(queryDto.getProcurementOrderIdList())) {
            throw new CheckedException("数据集主键列表不能为空");
        }

        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiPurchaseOrderDetailVo> purchaseOrderList;
        try {
            purchaseOrderList = ExcelImportUtil.importExcel(fileStream, EasyPoiPurchaseOrderDetailVo.class, params);
        } catch (Exception e) {
            log.error("待采订单导入失败:{}", e.getMessage());
            return null;
        }
        //删除空白行
        if (CollUtil.isNotEmpty(purchaseOrderList)) {
            purchaseOrderList = purchaseOrderList.stream().filter(i -> StrUtil.isNotBlank(i.getArticleNo())).toList();
        }
        //1. 校验导入数据
        if (CollUtil.isEmpty(purchaseOrderList)) {
            throw new CheckedException("表格为空，无可导入的数据");
        }
        //校验货号，供应商，物料名称不能为空
        List<EasyPoiPurchaseOrderDetailVo> checkList = purchaseOrderList.stream().filter(i -> StrUtil.isBlank(i.getArticleNo()) || StrUtil.isBlank(i.getMaterialsFactory()) || StrUtil.isBlank(i.getMaterialName())).toList();
        if (CollUtil.isNotEmpty(checkList)) {
            throw new CheckedException("存在货号/供应商简称/物料名称为空的记录");
        }
        //校验导入的物料是否重复
        List<String> errorMsg = new ArrayList<>();
        purchaseOrderList.stream().collect(Collectors.groupingBy(i -> i.getArticleNo() + "-" + i.getMaterialsFactory() + "-" + i.getMaterialName())).forEach((k, v) -> {
            if (CollUtil.isNotEmpty(v) && v.size() > 1) {
                String[] param = k.split("-");
                errorMsg.add("货号:" + param[0] + "，供应商简称:" + param[1] + "，物料名称:" + param[2]);
            }
        });
        if (CollUtil.isNotEmpty(errorMsg)) {
            throw new CheckedException(String.join(",", errorMsg) + ",在表格中存在 数据重复");
        }
        return purchaseOrderList;
    }

    /**
     * mrp计算详情页导入料率
     *
     * @param file     文件
     * @param queryDto 查询dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean mrpDetailImportExcel(MultipartFile file, PurchaseOrderDetailQueryDto queryDto) {
        List<EasyPoiMrpDetailVo> purchaseOrderList = getEasyPoiMrpDetailVos(file, queryDto);
        if (purchaseOrderList == null) {
            return false;
        }
        String generateRateName = generateRateName(queryDto.getProcurementOrderIdList());
        List<String> rateNameList = checkData(purchaseOrderList, generateRateName);
        // 校验尺码
        sizeRangeVerification(queryDto, purchaseOrderList);
        // 导入尺码区间的话 可能会有多条不同尺码区间的相同的数据，逻辑处理后要去重
        List<EasyPoiMrpDetailVo> newPurchaseOrderList = purchaseOrderList.stream().distinct().toList();


        Map<String, List<PurchaseDetailRate>> purchaseDetailRateNameMap = new HashMap<>();
        List<PurchaseDetailRate> purchaseDetailRateList = purchaseDetailRateBiz.queryList(PurchaseDetailRateQueryDto.builder().procurementOrderIdList(queryDto.getProcurementOrderIdList()).passRateName(rateNameList.get(0)).build());
        if (CollUtil.isNotEmpty(purchaseDetailRateList)) {
            purchaseDetailRateNameMap = purchaseDetailRateList.stream().collect(Collectors.groupingBy(PurchaseDetailRate::getProcurementOrderId));
        }
        //获取所有料率
        List<PurchaseDetailRate> purchaseDetailRates = purchaseDetailRateBiz.queryList(PurchaseDetailRateQueryDto.builder().procurementOrderIdList(queryDto.getProcurementOrderIdList()).build());
        Map<String, List<PurchaseDetailRate>> purchaseDetailRateMap = new HashMap<>();
        if (CollUtil.isNotEmpty(purchaseDetailRates)) {
            purchaseDetailRateMap = purchaseDetailRates.stream().collect(Collectors.groupingBy(s -> s.getPurchaseDetailId()));
        }
        //2. 查询出所有的数据
        List<PurchaseOrderDetail> detailList = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder()
                .procurementOrderIdList(queryDto.getProcurementOrderIdList()).build());
        //3. 料率做键值对
        Map<String, List<EasyPoiMrpDetailVo>> rateMap = newPurchaseOrderList.stream().collect(Collectors.groupingBy(i -> StrUtil.trim(i.getModelCode()) + "+" + StrUtil.trim(i.getMaterialsFactory()) + "+" + StrUtil.trim(i.getMaterialName()) + "+" + StrUtil.trim(i.getUsePart()) + "+" + StrUtil.trim(i.getPartCode())));
        //4. 新增记录
        List<PurchaseDetailRateAddDto> batchAddList = new ArrayList<>();
        //生成料率code键值对
        Map<String, String> rateCodeMap = new HashMap<>();
        for (String rateName : newPurchaseOrderList.stream().map(EasyPoiMrpDetailVo::getRateName).distinct().toList()) {
            rateCodeMap.put(rateName, RandomUtil.randomString(5));
        }
        if (CollUtil.isNotEmpty(detailList)) {
            for (PurchaseOrderDetail tmpDetail : detailList) {
                if (CollUtil.isNotEmpty(rateMap)) {
                    String rateKey = tmpDetail.getModelCode() + "+" + tmpDetail.getMaterialsFactory() + "+" + tmpDetail.getMaterialName() + "+" + tmpDetail.getUsePart() + "+" + (StrUtil.isNotBlank(tmpDetail.getPartCode()) ? tmpDetail.getPartCode() : "FL");
                    List<String> rateNames = new ArrayList<>();
                    if (purchaseDetailRateMap.containsKey(tmpDetail.getId())) {
                        List<PurchaseDetailRate> purchaseDetailRateNameList = purchaseDetailRateMap.get(tmpDetail.getId());
                        if (CollUtil.isNotEmpty(purchaseDetailRateNameList)) {
                            rateNames = purchaseDetailRateNameList.stream().map(PurchaseDetailRate::getPassRateName).distinct().collect(Collectors.toList());
                        }
                    }

                    List<EasyPoiMrpDetailVo> tmpImportRateList = rateMap.get(rateKey);
                    if (CollUtil.isNotEmpty(tmpImportRateList)) {
                        for (EasyPoiMrpDetailVo tmpRateVo : tmpImportRateList) {
                            if (!rateNames.contains(tmpRateVo.getRateName())) {
                                PurchaseDetailRateAddDto tmpAddDto = getPurchaseDetailRateAddDto(tmpDetail, tmpRateVo, purchaseDetailRateNameMap, rateCodeMap);
                                batchAddList.add(tmpAddDto);
                            }
                        }
                    } else {
                        // 没有匹配到料率 料率值默认为null
                        PurchaseDetailRateAddDto tmpAddDto = new PurchaseDetailRateAddDto();
                        tmpAddDto.setPurchaseDetailId(tmpDetail.getId());
                        tmpAddDto.setProcurementOrderId(tmpDetail.getProcurementOrderId());
                        tmpAddDto.setPurchaseOrderArticleId(tmpDetail.getPurchaseOrderArticleId());
                        tmpAddDto.setArticleNo(tmpDetail.getArticleNo());
                        tmpAddDto.setPassRateName(generateRateName);
                        tmpAddDto.setPassRateCode("rate_" + rateCodeMap.get(generateRateName));
                        batchAddList.add(tmpAddDto);
                    }
                }
            }
        }

        if (CollUtil.isNotEmpty(batchAddList)) {
            purchaseDetailRateBiz.batchAdd(batchAddList);
        }
        List<OperationRecordsAddDto> addDtoList = getOperationRecordsAddDtos(queryDto, newPurchaseOrderList);
        operationRecordsBiz.batchAdd(addDtoList);
        return true;
    }

    private static List<OperationRecordsAddDto> getOperationRecordsAddDtos(PurchaseOrderDetailQueryDto queryDto, List<EasyPoiMrpDetailVo> newPurchaseOrderList) {
        List<OperationRecordsAddDto> addDtoList = new ArrayList<>();
        for (String id : queryDto.getProcurementOrderIdList()) {
            OperationRecordsAddDto addDto = new OperationRecordsAddDto();
            addDto.setProcurementOrderId(id);
            addDto.setNodeStatus(RecordsStatusEnum.INITIATOR.getCode());
            addDto.setRemark("新增料率,料率名称(" + newPurchaseOrderList.stream().map(EasyPoiMrpDetailVo::getRateName).distinct().collect(Collectors.joining(",")) + ")");
            addDtoList.add(addDto);
        }
        return addDtoList;
    }

    private static List<EasyPoiMrpDetailVo> getEasyPoiMrpDetailVos(MultipartFile file, PurchaseOrderDetailQueryDto queryDto) {
        if (CollUtil.isEmpty(queryDto.getProcurementOrderIdList())) {
            throw new CheckedException("数据集主键列表不能为空");
        }
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiMrpDetailVo> purchaseOrderList = null;
        try {
            purchaseOrderList = ExcelImportUtil.importExcel(fileStream, EasyPoiMrpDetailVo.class, params);
        } catch (Exception e) {
            log.error("料率导入失败:{}", e.getMessage());
            return null;
        }
        //去除空行
        purchaseOrderList = purchaseOrderList.stream().filter(i -> StrUtil.isNotBlank(i.getUsePart())).toList();
        //1. 校验导入数据
        if (CollUtil.isEmpty(purchaseOrderList)) {
            throw new CheckedException("表格为空，无可导入的数据");
        }
        return purchaseOrderList;
    }

    private static PurchaseDetailRateAddDto getPurchaseDetailRateAddDto(PurchaseOrderDetail tmpDetail, EasyPoiMrpDetailVo tmpRateVo, Map<String, List<PurchaseDetailRate>> purchaseDetailRateNameMap, Map<String, String> rateCodeMap) {
        PurchaseDetailRateAddDto tmpAddDto = new PurchaseDetailRateAddDto();
        tmpAddDto.setPurchaseDetailId(tmpDetail.getId());
        tmpAddDto.setProcurementOrderId(tmpDetail.getProcurementOrderId());
        tmpAddDto.setPurchaseOrderArticleId(tmpDetail.getPurchaseOrderArticleId());
        tmpAddDto.setArticleNo(tmpDetail.getArticleNo());
        tmpAddDto.setPassRateName(tmpRateVo.getRateName());
        String rateCode = null;
        if (purchaseDetailRateNameMap.containsKey(tmpDetail.getProcurementOrderId())) {
            List<PurchaseDetailRate> rateList = purchaseDetailRateNameMap.get(tmpDetail.getProcurementOrderId());
            if (CollUtil.isNotEmpty(rateList)) {
                rateCode = rateList.get(0).getPassRateCode();
            }
        }
        if (rateCode != null) {
            tmpAddDto.setPassRateCode(rateCode);
        } else {
            tmpAddDto.setPassRateCode("rate_" + rateCodeMap.get(tmpRateVo.getRateName()));
        }
        tmpAddDto.setPassRate(tmpRateVo.getRate());
        // 保存尺码区间
        tmpAddDto.setSizeRange(tmpRateVo.getSizeRange());
        tmpAddDto.setPassRateMontage(tmpRateVo.getPassRateMontage());
        return tmpAddDto;
    }

    private static List<String> checkData(List<EasyPoiMrpDetailVo> purchaseOrderList, String generateRateName) {
        //去除导入之后带的换行符
        for (EasyPoiMrpDetailVo easyPoiMrpDetailVo : purchaseOrderList) {
            easyPoiMrpDetailVo.setModelCode(StrUtil.trim(easyPoiMrpDetailVo.getModelCode()));
            easyPoiMrpDetailVo.setArticleNo(StrUtil.trim(easyPoiMrpDetailVo.getArticleNo()));
            easyPoiMrpDetailVo.setMaterialsFactory(StrUtil.trim(easyPoiMrpDetailVo.getMaterialsFactory()));
            easyPoiMrpDetailVo.setMaterialNo(StrUtil.trim(easyPoiMrpDetailVo.getMaterialNo()));
            easyPoiMrpDetailVo.setMaterialName(StrUtil.trim(easyPoiMrpDetailVo.getMaterialName()));
            easyPoiMrpDetailVo.setRateName(generateRateName);
            if (StrUtil.isBlank(easyPoiMrpDetailVo.getPartCode())) {
                // 针对没有用法部位的辅料，做一个标识用于匹配
                easyPoiMrpDetailVo.setPartCode("FL");
            }
            easyPoiMrpDetailVo.setUsePart(StrUtil.trim(easyPoiMrpDetailVo.getUsePart()));
        }
        //非空校验
        for (EasyPoiMrpDetailVo easyPoiMrpDetailVo : purchaseOrderList) {
            if (StrUtil.isBlank(easyPoiMrpDetailVo.getModelCode()) ||
                    StrUtil.isBlank(easyPoiMrpDetailVo.getMaterialName()) ||
                    StrUtil.isBlank(easyPoiMrpDetailVo.getMaterialsFactory()) ||
                    StrUtil.isBlank(easyPoiMrpDetailVo.getUsePart())) {
                throw new CheckedException("存在款号/供应商/物料名称/用法部位为空的记录，请补全后重新导入");
            }
        }
        //对最小维度进行校验
        List<String> checkRepeatList = new ArrayList<>();
        purchaseOrderList.stream().collect(Collectors.groupingBy(i -> i.getModelCode() + "+" + i.getMaterialsFactory() + "+" + i.getMaterialName() + "+" + i.getUsePart() + "+" + i.getPartCode() + "+" + i.getRateName())).forEach((k, tmpList) -> {
            if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                String[] split = k.split("\\+");
                checkRepeatList.add("款号:" + split[0] + ",供应商简称:" + split[1] + ",物料名称:" + split[2] + ",用法部位" + split[3] + ",料率:" + split[5]);
            }
        });
        if (CollUtil.isNotEmpty(checkRepeatList)) {
            throw new CheckedException(CollUtil.join(checkRepeatList, ",") + "在表格内重复");
        }
        List<String> rateNameList = purchaseOrderList.stream().map(EasyPoiMrpDetailVo::getRateName).distinct().collect(Collectors.toList());
        if (rateNameList.size() > 1) {
            throw new CheckedException("料率名称请保持一致！");
        }
        return rateNameList;
    }

    /**
     * 尺寸范围验证
     *
     * @param queryDto          查询dto
     * @param purchaseOrderList 采购订单列表
     * @author lifuhao
     * @date 2024/09/11 14:43:01
     */
    private void sizeRangeVerification(PurchaseOrderDetailQueryDto queryDto, List<EasyPoiMrpDetailVo> purchaseOrderList) {
        // 1.获取对应款式的尺码信息
        List<String> sizeErrorList = new ArrayList<>();
        Map<String, List<ModelSize>> modelSizeListMap = new HashMap<>();
        Map<String, Model> modelMap = new HashMap<>();
        List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(queryDto.getProcurementOrderIdList()).build());
        if (CollUtil.isNotEmpty(procurementOrders)) {
            List<String> modelIdList = procurementOrders.stream().filter(i -> StrUtil.isNotBlank(i.getModelId())).map(ProcurementOrder::getModelId).distinct().collect(Collectors.toList());
            if (CollUtil.isNotEmpty(modelIdList)) {
                List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
                if (CollUtil.isNotEmpty(models)) {
                    modelMap = models.stream().collect(Collectors.toMap(Model::getModelCode, Function.identity()));
                }
                List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelIdList(modelIdList).build());
                if (CollUtil.isNotEmpty(modelSizes)) {
                    modelSizeListMap = modelSizes.stream().collect(Collectors.groupingBy(ModelSize::getModelId));
                }
            }
        }
        // 2.导入的数据根据款式来校验
        Map<String, List<EasyPoiMrpDetailVo>> easyPoiMrpDetailVoMap = purchaseOrderList.stream().collect(Collectors.groupingBy(EasyPoiMrpDetailVo::getModelCode));
        Map<String, List<ModelSize>> finalModelSizeListMap = modelSizeListMap;
        Map<String, Model> finalModelMap = modelMap;
        easyPoiMrpDetailVoMap.forEach((k, v) -> {
            if (!finalModelMap.containsKey(k)) {
                return;
            }
            String modelId = finalModelMap.get(k).getId();
            if (!finalModelSizeListMap.containsKey(modelId)) {
                return;
            }
            List<ModelSize> modelSizeInfoList = finalModelSizeListMap.get(modelId);
            List<String> modelSizes = modelSizeInfoList.stream().sorted(Comparator.comparing(ModelSize::getSort)).map(ModelSize::getDataSizeName).distinct().toList();
            Set<String> sizesSet = new HashSet<>();
            v.forEach(i -> {
                // 部位代码包含"("就认为有尺码区间
                if (i.getPartCode().contains("(")) {
                    handle(k, i, modelSizes, sizesSet, sizeErrorList);
                }
            });
        });

        if (CollUtil.isNotEmpty(sizeErrorList)) {
            throw new CheckedException(CollUtil.join(sizeErrorList, ",") + "，请检查尺码是否正确");
        }

        // 3. 去除尺码区间 重新赋值
        Map<String, List<EasyPoiMrpDetailVo>> easyPoiMrpDetailVoMap2 = purchaseOrderList.stream().collect(Collectors.groupingBy(p -> p.getModelCode() + "+" + p.getMaterialsFactory() + "+" + p.getMaterialName() + "+" + p.getUsePart()));
        easyPoiMrpDetailVoMap2.forEach((k, v) -> {
            handle(v);
        });
    }

    private static void handle(List<EasyPoiMrpDetailVo> v) {
        List<String> sizeRangeList = new ArrayList<>();
        List<BigDecimal> passRateMontageList = new ArrayList<>();
        for (EasyPoiMrpDetailVo easyPoiMrpDetailVo : v) {
            if (easyPoiMrpDetailVo.getPartCode().contains("(")) {
                String partCode = easyPoiMrpDetailVo.getPartCode();
                // 找到括号的位置
                int startIndex = partCode.indexOf("(");
                // 提取括号前的字符
                String prefix = partCode.substring(0, startIndex);
                // 提取括号内的内容
                String content = partCode.substring(startIndex + 1, partCode.length() - 1);
                sizeRangeList.add(content);
                passRateMontageList.add(easyPoiMrpDetailVo.getRate());
            }
        }
        for (EasyPoiMrpDetailVo easyPoiMrpDetailVo : v) {
            if (easyPoiMrpDetailVo.getPartCode().contains("(")) {
                // 提取括号前的字符
                String prefix = easyPoiMrpDetailVo.getPartCode().substring(0, easyPoiMrpDetailVo.getPartCode().indexOf("("));
                easyPoiMrpDetailVo.setPartCode(StrUtil.isNotBlank(prefix) ? prefix : "FL");

                easyPoiMrpDetailVo.setSizeRange(StrUtil.join(",", sizeRangeList));
                easyPoiMrpDetailVo.setPassRateMontage(StrUtil.join(",", passRateMontageList));
                BigDecimal rateAll = passRateMontageList.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
                if (rateAll.compareTo(BigDecimal.ZERO) > 0) {
                    easyPoiMrpDetailVo.setRate(rateAll.divide(new BigDecimal(sizeRangeList.size()), 2, BigDecimal.ROUND_HALF_UP));
                } else {
                    easyPoiMrpDetailVo.setRate(BigDecimal.ZERO);
                }
            }
        }
    }

    private static void handle(String k, EasyPoiMrpDetailVo i, List<String> modelSizes, Set<String> sizesSet, List<String> sizeErrorList) {
        String partCode = i.getPartCode();
        String code = partCode.substring(0, partCode.indexOf("("));
        String[] range = partCode.substring(partCode.indexOf("(") + 1, partCode.indexOf(")")).split("-");
        int startIndex = modelSizes.indexOf(range[0].toUpperCase());
        int endIndex = modelSizes.indexOf(range[1].toUpperCase());
        if (startIndex != -1 && endIndex != -1 && startIndex <= endIndex) {
            // 先判断是否有尺码区间重叠的情况
            for (int i1 = startIndex; i1 <= endIndex; i1++) {
                if (!sizesSet.add(code + "-" + i.getModelCode() + "-" + i.getMaterialName() + "-" + i.getUsePart() + "-" + i.getMaterialsFactory() + "-" + modelSizes.get(i1))) {
                    sizeErrorList.add("款号:" + k + ",物料名称:" + i.getMaterialName() + ",用法部位:" + i.getUsePart() + ",尺码区间:" + partCode + "，存在重复的尺码");
                    return;
                }
            }
        } else {
            sizeErrorList.add("款号:" + k + ",物料名称:" + i.getMaterialName() + ",用法部位:" + i.getUsePart() + ",尺码区间:" + partCode + "，款尺码库不存在该尺码");
        }
    }

    /**
     * 生成料率名称
     *
     * @param procurementOrderIdList 采购订单id列表
     * @author lifuhao
     * @date 2024/08/30 09:51:27
     */
    private String generateRateName(List<String> procurementOrderIdList) {
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyMMdd"));
        int t = new SecureRandom().nextInt(99);
        //补0
        String iStr = String.format("%02d", t);
        if (CollUtil.isNotEmpty(procurementOrderIdList)) {
            List<PurchaseDetailRate> purchaseDetailRates = purchaseDetailRateBiz
                    .queryList(PurchaseDetailRateQueryDto.builder().procurementOrderIdList(procurementOrderIdList).build());
            if (CollUtil.isNotEmpty(purchaseDetailRates)) {
                List<PurchaseDetailRate> purchaseDetailRateList = purchaseDetailRates.stream()
                        .filter(rate -> !rate.getPassRateName().equals("料率(系统)"))
                        .sorted(Comparator.comparing(PurchaseDetailRate::getPassRateName).reversed()).distinct().collect(Collectors.toList());

                if (CollUtil.isNotEmpty(purchaseDetailRateList)) {
                    String passRateName = purchaseDetailRateList.get(0).getPassRateName();
                    if (passRateName.contains("_")) {
                        String[] split = passRateName.split("_");
                        Integer num = Integer.parseInt(split[1]);
                        iStr = String.format("%02d", num + 1);
                    } else {
                        Integer num = 1;
                        iStr = String.format("%02d", num);
                    }
                } else {
                    Integer num = 1;
                    iStr = String.format("%02d", num);
                }
            }
        }
        //生成单号
        String number = datePart + "_" + iStr;
        return number;
    }

    /**
     * 待采订单列表查询
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link PurchaseOrderDetailViewDto}>
     */
    @Override
    public List<PurchaseOrderDetailViewDto> queryList(PurchaseOrderDetailQueryDto queryDto) {

        if (StrUtil.isNotBlank(queryDto.getQuarterDictionaryDetailCode())) {
            List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().quarterDictionaryDetailCode(queryDto.getQuarterDictionaryDetailCode()).build());
            if (CollUtil.isNotEmpty(procurementOrders)) {
                List<String> orderIdList = procurementOrders.stream().map(ProcurementOrder::getId).distinct().toList();
                queryDto.setProcurementOrderIdList(orderIdList);
            }
        }

        // 根据请求头的appId获取供应商简称 做数据查询隔离
        if (StrUtil.isNotBlank(queryDto.getAppId())) {
            List<DataCustomerViewDto> dataCustomerViewDtos = dataCustomerClient.queryList(DataCustomerQueryDto.builder().appId(queryDto.getAppId()).build());
            if (CollUtil.isEmpty(dataCustomerViewDtos)) {
                return null;
            }
            queryDto.setMaterialsFactory(dataCustomerViewDtos.get(0).getSimpleName());
        }

        List<PurchaseOrderDetail> purchaseOrderDetails = purchaseOrderDetailBiz.queryList(queryDto);
        if (CollUtil.isEmpty(purchaseOrderDetails)) {
            return null;
        }
        List<PurchaseOrderDetailViewDto> viewDtoList = PurchaseOrderDetailMapper.INSTANCE.entityList2ViewDtoList(purchaseOrderDetails);
        initListResult(viewDtoList);

        return viewDtoList;
    }

    /**
     * 待采订单列表查询(动态)
     *
     * @param queryDto 查询dto
     * @return {@link JSONArray}
     */
    @Override
    public JSONArray queryOrderDetailList(PurchaseOrderDetailQueryDto queryDto) {
        List<PurchaseOrderDetailViewDto> viewDtoList = this.queryList(queryDto);
        List<PurchaseOrderDetailViewDto> purchaseOrderDetailViewDtos = new ArrayList<>();
        if (CollUtil.isNotEmpty(viewDtoList)) {
            purchaseOrderDetailViewDtos = viewDtoList.stream().sorted(Comparator.comparing(PurchaseOrderDetailViewDto::getArticleNo)
                    .thenComparing(p -> "-".equals(p.getUsePart()) ? null : p.getUsePart(), Comparator.nullsLast(Comparator.naturalOrder()))).collect(Collectors.toList());
        }
        return initConfig(purchaseOrderDetailViewDtos);
    }

    /**
     * 根据条件查询采购订单MRP计算列表查询
     *
     * @param queryDto 查询dto
     * @return {@link JSONArray}
     */
    @Override
    public JSONObject queryMrpDetailList(PurchaseOrderDetailQueryDto queryDto) {
        List<PurchaseOrderDetailViewDto> viewDtoList = this.queryList(queryDto);
        List<PurchaseOrderDetailViewDto> purchaseOrderDetailViewDtos = new ArrayList<>();
        if (CollUtil.isNotEmpty(viewDtoList)) {
            purchaseOrderDetailViewDtos = viewDtoList.stream().sorted(Comparator.comparing(PurchaseOrderDetailViewDto::getArticleNo)
                    .thenComparing(p -> "-".equals(p.getUsePart()) ? null : p.getUsePart(), Comparator.nullsLast(Comparator.naturalOrder()))).collect(Collectors.toList());
        }
        return initMrpConfig(purchaseOrderDetailViewDtos);
    }

    /**
     * 初始化mrp列表
     *
     * @param viewDtoList 查看dto列表
     * @return {@link JSONArray}
     */
    private JSONObject initMrpConfig(List<PurchaseOrderDetailViewDto> viewDtoList) {
        JSONObject returnObj = JSONUtil.createObj();
        //tableConfig
        JSONObject tableConfig = JSONUtil.createObj();
        //1. 表头
        JSONArray columns = JSONUtil.createArray();
        JSONObject columnObj = JSONUtil.createObj();
        columnObj.set("title", "季度");
        columnObj.set("dataIndex", "quarter");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "品名");
        columnObj.set("dataIndex", "styleClassifyName");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "货号");
        columnObj.set("dataIndex", "articleNo");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "供应商简称");
        columnObj.set("filter", true);
        columnObj.set("dataIndex", "materialsFactory");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "物料类型");
        columnObj.set("dataIndex", "materialType");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "商品编号");
        columnObj.set("dataIndex", "productCode");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "物料编号");
        columnObj.set("filter", true);
        columnObj.set("dataIndex", "materialNo");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "物料名称");
        columnObj.set("filter", true);
        columnObj.set("dataIndex", "materialName");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "物料详情");
        columnObj.set("filter", true);
        columnObj.set("dataIndex", "fabricDetail");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "颜色(部位)");
        columnObj.set("dataIndex", "colorPart");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "用法部位");
        columnObj.set("dataIndex", "usePart");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "部位代码");
        columnObj.set("dataIndex", "partCode");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "对色标准");
        columnObj.set("dataIndex", "colorComparisonStandard");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "撞色信息");
        columnObj.set("dataIndex", "clashingColorInformation");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "损耗");
        columnObj.set("dataIndex", "wastage");
        columnObj.set("valueType", "number");
//        JSONObject fieldProps = JSONUtil.createObj();
//        fieldProps.set("edit", Boolean.TRUE);
//        JSONObject modalConfig = JSONUtil.createObj();
//        modalConfig.set("title", "损耗");
//        modalConfig.set("targetId", "mrp-computation-order-purchasing-relevance-purchase-manager-tabs-table-wastage-edit");
//        fieldProps.set("modalConfig", modalConfig);
//        columnObj.set("fieldProps", fieldProps);
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "成衣数");
        columnObj.set("dataIndex", "finishQuantity");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "库存数");
        columnObj.set("dataIndex", "stockQuantity");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "扣减库存数");
        columnObj.set("dataIndex", "deductStockQuantity");
        columns.add(columnObj);

        columnObj = JSONUtil.createObj();
        columnObj.set("title", "料率(系统)");
        columnObj.set("dataIndex", "systemRate");
        columnObj.set("filter", true);
        columns.add(columnObj);

        List<String> purchaseDetailRateNames = getPurchaseDetailRateNames(viewDtoList);
        for (int i = 0; i < purchaseDetailRateNames.size(); i++) {
            String rateKeys = purchaseDetailRateNames.get(i);
            String[] rateCodeAndName = rateKeys.split("-");
            String code = rateCodeAndName[0];
            String name = rateCodeAndName[1];
            //导入料率表头赋值
            if (!CommonRate.SYSTEM.getCode().equals(code)) {
                columnObj = JSONUtil.createObj();
                columnObj.set("title", "料率(" + name + ")");
                columnObj.set("dataIndex", code);
                columnObj.set("filter", true);
                columnObj.set("valueType", "edit_title_table");
                columnObj.set("width", 180);
                columns.add(columnObj);

                columnObj = JSONUtil.createObj();
                columnObj.set("title", "下单数(" + name + ")");
                columnObj.set("dataIndex", code + "_order_number");
                columnObj.set("filter", true);
                columnObj.set("valueType", "check_table");
                columnObj.set("width", 180);
                columns.add(columnObj);
            }
        }
        Set<String> rateCodeSet = new HashSet<>();
        for (PurchaseOrderDetailViewDto purchaseOrderDetailViewDto : viewDtoList) {
            List<PurchaseDetailRateViewDto> rateList = purchaseOrderDetailViewDto.getRateList();
            if (CollUtil.isNotEmpty(rateList)) {
                PurchaseDetailRateViewDto purchaseDetailRateViewDto = rateList.get(rateList.size() - 1);
                if (rateCodeSet.add(purchaseDetailRateViewDto.getPassRateCode())) {
                    columnObj = JSONUtil.createObj();
                    columnObj.set("title", "差值");
                    columnObj.set("dataIndex", purchaseDetailRateViewDto.getPassRateCode() + "_diff");
                    columns.add(columnObj);
                }
            }

        }

        tableConfig.set("columns", columns);
        //2. 数据
        JSONArray dataSource = JSONUtil.createArray();
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (PurchaseOrderDetailViewDto viewDto : viewDtoList) {
                JSONObject tmpObj = getEntries(viewDto);
                dataSource.add(tmpObj);
            }
        }
        tableConfig.set("dataSource", dataSource);
        tableConfig.set("rowKey", "id");
        tableConfig.set("isCanDrawerColVW", true);
        tableConfig.set("isShowIndex", Boolean.FALSE);
        tableConfig.set("isHideOperation", Boolean.TRUE);
        returnObj.set("tableConfig", tableConfig);
        return returnObj;
    }

    private static JSONObject getEntries(PurchaseOrderDetailViewDto viewDto) {
        JSONObject tmpObj = JSONUtil.createObj();
        tmpObj.set("id", viewDto.getId());
        tmpObj.set("quarter", viewDto.getQuarterDictionaryDetailName());
        tmpObj.set("styleClassifyName", viewDto.getStyleClassifyName());
        tmpObj.set("articleNo", viewDto.getArticleNo());
        tmpObj.set("materialsFactory", viewDto.getMaterialsFactory());
        tmpObj.set("materialType", viewDto.getMaterialType());
        tmpObj.set("productCode", viewDto.getProductCode());
        tmpObj.set("materialNo", viewDto.getMaterialNo());
        tmpObj.set("materialName", viewDto.getMaterialName());
        tmpObj.set("fabricDetail", viewDto.getFabricDetail());
        tmpObj.set("colorPart", viewDto.getColorPart());
        tmpObj.set("usePart", viewDto.getUsePart());
        tmpObj.set("partCode", viewDto.getPartCode());
        tmpObj.set("colorComparisonStandard", viewDto.getColorComparisonStandard());
        tmpObj.set("clashingColorInformation", viewDto.getClashingColorInformation());
        tmpObj.set("wastage", viewDto.getWastage());
        tmpObj.set("finishQuantity", viewDto.getFinishQuantity());
        tmpObj.set("stockQuantity", viewDto.getStockQuantity());
        tmpObj.set("deductStockQuantity", viewDto.getDeductStockQuantity());
        tmpObj.set("systemRate", viewDto.getSystemRate() != null ? viewDto.getSystemRate().stripTrailingZeros().toPlainString() : null);
        //如果存在驳回，则回显红色
        if (viewDto.getRejectFlag() == 1) {
            tmpObj.set("rowColorType", 1);
        }
        if (CollUtil.isNotEmpty(viewDto.getRateList())) {
            for (PurchaseDetailRateViewDto rateDto : viewDto.getRateList()) {
                tmpObj.set(rateDto.getPassRateCode(), rateDto.getPassRate() != null ? rateDto.getPassRate().stripTrailingZeros().toPlainString() : 0);
                tmpObj.set(rateDto.getPassRateCode() + "_diff", rateDto.getDifferent() == null ? 0 : rateDto.getDifferent().stripTrailingZeros().toPlainString());
                if (rateDto.getSingleQuantity() != null) {
                    tmpObj.set(rateDto.getPassRateCode() + "_order_number", rateDto.getSingleQuantity().stripTrailingZeros().toPlainString());
                    //这里只是借用一下这个枚举，禁用启用在这无意义
                    if (Status.DISABLE.getCode().equals(rateDto.getChooseFlag())) {
                        tmpObj.set(rateDto.getPassRateCode() + "_order_number_checkConfig", Boolean.TRUE);
                        tmpObj.set(rateDto.getPassRateCode() + "_checkConfig", Boolean.TRUE);
                    }
                    if (Status.ABLE.getCode().equals(rateDto.getChooseFlag())) {
                        tmpObj.set(rateDto.getPassRateCode() + "_order_number_checkConfig", Boolean.FALSE);
                        tmpObj.set(rateDto.getPassRateCode() + "_checkConfig", Boolean.FALSE);
                    }
                }
            }
        }
        return tmpObj;
    }

    private List<String> getPurchaseDetailRateNames(List<PurchaseOrderDetailViewDto> viewDtoList) {
        List<String> purchaseDetailRateNames = new ArrayList<>();
        List<String> productOrderIdList = viewDtoList.stream().map(PurchaseOrderDetailViewDto::getProcurementOrderId).distinct().collect(Collectors.toList());
        if (CollUtil.isNotEmpty(productOrderIdList)) {
            List<PurchaseDetailRate> purchaseDetailRates = purchaseDetailRateBiz.queryList(PurchaseDetailRateQueryDto.builder().procurementOrderIdList(productOrderIdList).delFlag(false).build());
            if (CollUtil.isNotEmpty(purchaseDetailRates)) {
                purchaseDetailRateNames = purchaseDetailRates.stream().filter(p -> p.getPassRateCode() != null && p.getPassRateName() != null).map(p -> p.getPassRateCode() + "-" + p.getPassRateName()).distinct().collect(Collectors.toList());
            }
        }
        return purchaseDetailRateNames;
    }


    /**
     * 跨行动态配置实现类
     *
     * @param viewDtoList 查看dto列表
     * @return {@link JSONArray}
     */
    private JSONArray initConfig(List<PurchaseOrderDetailViewDto> viewDtoList) {
        JSONArray returnArray = JSONUtil.createArray();
        if (CollUtil.isNotEmpty(viewDtoList)) {
            viewDtoList.stream().collect(Collectors.groupingBy(PurchaseOrderDetailViewDto::getPurchaseOrderArticleId)).forEach((articleId, tmpList) -> {
                JSONArray tmpArticleArray = new JSONArray();
                for (int i = 0; i < tmpList.size(); i++) {
                    JSONObject tmpObj = JSONUtil.parseObj(tmpList.get(i));
                    if (i == 0) {
                        tmpObj.set("modelCode_cellConfig", getRowSpan(tmpList.size()));
                        tmpObj.set("articleNo_cellConfig", getRowSpan(tmpList.size()));
                        tmpObj.set("countryName_cellConfig", getRowSpan(tmpList.size()));
                        tmpObj.set("quarterDictionaryDetailName_cellConfig", getRowSpan(tmpList.size()));
                        tmpObj.set("styleClassifyName_cellConfig", getRowSpan(tmpList.size()));
                        tmpObj.set("preOrderQuantity_cellConfig", getRowSpan(tmpList.size()));
                        tmpObj.set("accurateQuantity_cellConfig", getRowSpan(tmpList.size()));
                    } else {
                        tmpObj.set("modelCode_cellConfig", getRowSpan(0));
                        tmpObj.set("articleNo_cellConfig", getRowSpan(0));
                        tmpObj.set("countryName_cellConfig", getRowSpan(0));
                        tmpObj.set("quarterDictionaryDetailName_cellConfig", getRowSpan(0));
                        tmpObj.set("styleClassifyName_cellConfig", getRowSpan(0));
                        tmpObj.set("preOrderQuantity_cellConfig", getRowSpan(0));
                        tmpObj.set("accurateQuantity_cellConfig", getRowSpan(0));
                    }
                    //如果存在驳回的记录，给红色
                    if (tmpList.get(i).getRejectFlag() != null && tmpList.get(i).getRejectFlag() == 1) {
                        tmpObj.set("rowColorType", 1);
                    }
                    tmpArticleArray.add(tmpObj);
                }
                if (CollUtil.isNotEmpty(tmpArticleArray)) {
                    returnArray.addAll(tmpArticleArray);
                }
            });
        }
        return returnArray;
    }

    /**
     * 获取跨行对象
     *
     * @param rowNum 行号
     * @return {@link JSONObject }
     */
    private JSONObject getRowSpan(Integer rowNum) {
        JSONObject rowNumObj = JSONUtil.createObj();
        rowNumObj.set("rowSpan", rowNum);
        return rowNumObj;
    }


    /**
     * 初始化列表查询
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<PurchaseOrderDetailViewDto> viewDtoList) {
        if (CollUtil.isEmpty(viewDtoList)) {
            return;
        }

        // 获取订单类型
        Map<String, PurchaseRequest> purchaseRequestMap = getPurchaseRequestMap(viewDtoList);

        // 获取邮件次数
        Map<String, List<EmailRecord>> emailRecordList = getEmailRecordList(viewDtoList);

        //待采订单货号键值对
        Map<String, ProcurementArticle> articleMap = getArticleMap(viewDtoList);
        //待采订单键值对
        Map<String, ProcurementOrder> orderMap = getProcurementOrderMap(viewDtoList);
        //料率键值对
        Map<String, List<PurchaseDetailRate>> rateMap = getRateMap(viewDtoList);

        Map<String, DataBrandViewDto> dataBrandViewDtoMap = new HashMap<>();
        List<DataBrandViewDto> dataBrandViewDtos = dataBrandClient.queryList(DataBrandQueryDto.builder().build());
        if (CollUtil.isNotEmpty(dataBrandViewDtos)) {
            dataBrandViewDtoMap = dataBrandViewDtos.stream().collect(Collectors.toMap(DataBrandViewDto::getId, Function.identity()));
        }


        for (PurchaseOrderDetailViewDto dto : viewDtoList) {
            // 订单类型回写
            if (purchaseRequestMap.containsKey(dto.getRequestOrderId())) {
                PurchaseRequest purchaseRequest = purchaseRequestMap.get(dto.getRequestOrderId());
                dto.setRequestType(RequestTypeEnum.getNameByCode(purchaseRequest.getRequestType()));
                if (purchaseRequest.getRequestType().equals(RequestTypeEnum.LET_GO.getCode())) {
                    dto.setFreeFlag("是");
                }
            }

            // 邮件发送次数
            if (emailRecordList.containsKey(dto.getPurchaseOrderNumber())) {
                dto.setFrequency(emailRecordList.get(dto.getPurchaseOrderNumber()).size());
            }

            //订单状态中文
            dto.setOrderStatusName(DetailStatusEnum.getNameByCode(dto.getOrderStatus()));

            // 冗余0去除
            dto.setOrderConverNumber(dto.getOrderConverNumber() != null ? new BigDecimal(dto.getOrderConverNumber().stripTrailingZeros().toPlainString()) : null);
            dto.setOrderConverRate(dto.getOrderConverRate() != null ? new BigDecimal(dto.getOrderConverRate().stripTrailingZeros().toPlainString()) : null);

            //物料详情
            dto.setFabricDetail(dto.getMaterialName() + " " + dto.getFabricFinish() + " " + dto.getFabricFunctionality());

            if (CollUtil.isNotEmpty(articleMap)) {
                ProcurementArticle article = articleMap.get(dto.getPurchaseOrderArticleId());
                if (article != null) {
                    dto.setPreOrderQuantity(article.getPreOrderQuantity());
                    dto.setAccurateQuantity(article.getAccurateQuantity());
                }
            }
            //料率回写
            if (CollUtil.isNotEmpty(rateMap)) {
                initRate(dto, rateMap);
            }
            if (CollUtil.isNotEmpty(orderMap)) {
                initOrderData(dto, orderMap, dataBrandViewDtoMap);
            }
        }
    }

    private Map<String, List<PurchaseDetailRate>> getRateMap(List<PurchaseOrderDetailViewDto> viewDtoList) {
        List<String> detailIdList = viewDtoList.stream().map(PurchaseOrderDetailViewDto::getId).toList();
        Map<String, List<PurchaseDetailRate>> rateMap = null;
        if (CollUtil.isNotEmpty(detailIdList)) {
            List<PurchaseDetailRate> rateList = purchaseDetailRateBiz.queryList(PurchaseDetailRateQueryDto.builder().purchaseDetailIdList(detailIdList).delFlag(false).build());
            if (CollUtil.isNotEmpty(rateList)) {
                rateMap = rateList.stream().collect(Collectors.groupingBy(PurchaseDetailRate::getPurchaseDetailId));
            }
        }
        return rateMap;
    }

    private Map<String, ProcurementOrder> getProcurementOrderMap(List<PurchaseOrderDetailViewDto> viewDtoList) {
        List<String> procurementOrderIdList = viewDtoList.stream().map(PurchaseOrderDetailViewDto::getProcurementOrderId).distinct().toList();
        Map<String, ProcurementOrder> orderMap = null;
        if (CollUtil.isNotEmpty(procurementOrderIdList)) {
            List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(procurementOrderIdList).build());
            if (CollUtil.isNotEmpty(procurementOrders)) {
                orderMap = procurementOrders.stream().collect(Collectors.toMap(ProcurementOrder::getId, Function.identity()));
            }
        }
        return orderMap;
    }

    private Map<String, ProcurementArticle> getArticleMap(List<PurchaseOrderDetailViewDto> viewDtoList) {
        List<String> articleIdList = viewDtoList.stream().map(PurchaseOrderDetailViewDto::getPurchaseOrderArticleId).distinct().toList();
        Map<String, ProcurementArticle> articleMap = null;
        if (CollUtil.isNotEmpty(articleIdList)) {
            List<ProcurementArticle> procurementArticles = procurementArticleBiz.queryList(ProcurementArticleQueryDto.builder().idList(articleIdList).build());
            if (CollUtil.isNotEmpty(procurementArticles)) {
                articleMap = procurementArticles.stream().collect(Collectors.toMap(ProcurementArticle::getId, Function.identity()));
            }
        }
        return articleMap;
    }

    private Map<String, List<EmailRecord>> getEmailRecordList(List<PurchaseOrderDetailViewDto> viewDtoList) {
        Map<String, List<EmailRecord>> emailRecordList = new HashMap<>();
        List<String> purchaseOrderNumberList = viewDtoList.stream().map(PurchaseOrderDetailViewDto::getPurchaseOrderNumber).distinct().collect(Collectors.toList());
        List<EmailRecord> emailRecords = emailRecordBiz.queryList(EmailRecordQueryDto.builder().purchaseOrderNumberList(purchaseOrderNumberList).build());
        if (CollUtil.isNotEmpty(emailRecords)) {
            emailRecordList = emailRecords.stream().collect(Collectors.groupingBy(EmailRecord::getPurchaseOrderNumber));
        }
        return emailRecordList;
    }

    private Map<String, PurchaseRequest> getPurchaseRequestMap(List<PurchaseOrderDetailViewDto> viewDtoList) {
        List<String> requsetOrderIdList = viewDtoList.stream().map(PurchaseOrderDetailViewDto::getRequestOrderId).distinct().collect(Collectors.toList());
        List<PurchaseRequest> purchaseRequests = purchaseRequestBiz.queryList(PurchaseRequestQueryDto.builder().idList(requsetOrderIdList).build());
        Map<String, PurchaseRequest> purchaseRequestMap = new HashMap<>();
        if (CollUtil.isNotEmpty(purchaseRequests)) {
            purchaseRequestMap = purchaseRequests.stream().collect(Collectors.toMap(PurchaseRequest::getId, Function.identity()));
        }
        return purchaseRequestMap;
    }

    private static void initOrderData(PurchaseOrderDetailViewDto dto, Map<String, ProcurementOrder> orderMap, Map<String, DataBrandViewDto> dataBrandViewDtoMap) {
        ProcurementOrder procurementOrder = orderMap.get(dto.getProcurementOrderId());
        if (procurementOrder != null) {
            if (dataBrandViewDtoMap.containsKey(procurementOrder.getBrandId())) {
                DataBrandViewDto dataBrandViewDto = dataBrandViewDtoMap.get(procurementOrder.getBrandId());
                dto.setBrandName(dataBrandViewDto.getBrandName());
            }
            dto.setBrandId(procurementOrder.getBrandId());
            dto.setStyleClassifyId(procurementOrder.getStyleClassifyId());
            dto.setStyleClassifyName(procurementOrder.getStyleClassifyName());
            dto.setQuarterDictionaryDetailCode(procurementOrder.getQuarterDictionaryDetailCode());
            dto.setQuarterDictionaryDetailName(procurementOrder.getQuarterDictionaryDetailName());
            dto.setStageDictionaryDetailCode(procurementOrder.getStageDictionaryDetailCode());
            dto.setStageDictionaryDetailName(procurementOrder.getStageDictionaryDetailName());
            dto.setCountryCode(procurementOrder.getCountryCode());
            dto.setCountryName(procurementOrder.getCountryName());
        }
    }

    private static void initRate(PurchaseOrderDetailViewDto dto, Map<String, List<PurchaseDetailRate>> rateMap) {
        List<PurchaseDetailRate> rates = rateMap.get(dto.getId());
        if (CollUtil.isNotEmpty(rates)) {
            for (PurchaseDetailRate rate : rates) {
                if (CommonRate.SYSTEM.getCode().equals(rate.getPassRateCode())) {
                    dto.setSystemRate(rate.getPassRate() != null ? rate.getPassRate().stripTrailingZeros() : null);
                }
//                            if (CommonRate.OK.getCode().equals(rate.getPassRateCode())) {
//                                dto.setTureRate(rate.getPassRate());
//                            }
            }
            rates = rates.stream().sorted(Comparator.comparing(BaseEntity::getCreateTime)).toList();
            dto.setRateList(PurchaseDetailRateMapper.INSTANCE.entityList2ViewDtoList(rates));
        }
    }


    /**
     * 同步面料信息
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean syncFabric(PurchaseOrderDetailAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getProcurementOrderIdList())) {
            return Boolean.TRUE;
        }
        //获取所有的待采订单的主表信息
        List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(addDto.getProcurementOrderIdList()).build());

        Map<String, List<Order>> insertProcurementOrderMap = new HashMap<>();
        Map<String, Model> sponsorModelMap = new HashMap<>();
        Map<String, List<ModelBomItem>> modelBomItemMap = new HashMap<>();
        Map<String, List<ModelBom>> modelBomMap = new HashMap<>();
        // 筛选出订单类型为赞助订单的走赞助逻辑
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().procurementOrderIdList(addDto.getProcurementOrderIdList()).build());
        if (CollUtil.isNotEmpty(orders)) {
            List<String> sponsorModelIdList = orders.stream().map(Order::getStyleId).distinct().collect(Collectors.toList());
            if (CollUtil.isNotEmpty(sponsorModelIdList)) {
                // 获取款式数据
                List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(sponsorModelIdList).build());
                if (CollUtil.isNotEmpty(models)) {
                    sponsorModelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
                }
                // 获取款式bom数据
                List<ModelBom> modelBoms = modelBomBiz.queryList(ModelBomQueryDto.builder().modelIdList(sponsorModelIdList).build());
                if (CollUtil.isNotEmpty(modelBoms)) {
                    List<String> modelBomIdList = modelBoms.stream().map(ModelBom::getId).toList();

                    // 赞助订单过滤掉非面料的物料
                    List<String> materialCodeList = modelBoms.stream().filter(i -> StrUtil.isNotBlank(i.getMaterialCode())).map(ModelBom::getMaterialCode).toList();
                    // 查询面料基础数据表 过滤大类名称为辅料的
                    List<DataMaterialViewDto> dataMaterialViewDtos = dataMaterialClient.queryByCode(materialCodeList);
                    Map<String, List<DataMaterialViewDto>> dataMaterialMap = new HashMap<>();
                    if (CollUtil.isNotEmpty(dataMaterialViewDtos)) {
                        dataMaterialMap = dataMaterialViewDtos.stream().filter(i -> StrUtil.isNotBlank(i.getCode())).collect(Collectors.groupingBy(DataMaterialViewDto::getCode));
                    }
                    List<ModelBom> modelBomsNewList = new ArrayList<>();
                    for (ModelBom modelBom : modelBoms) {
                        if (dataMaterialMap.containsKey(modelBom.getMaterialCode())) {
                            List<DataMaterialViewDto> dataMaterialViewDtoList = dataMaterialMap.get(modelBom.getMaterialCode());
                            DataMaterialViewDto dataMaterialViewDto = dataMaterialViewDtoList.get(0);
                            if (DefaultMaterialType.ML.getName().equals(dataMaterialViewDto.getBigCategoryName())) {
                                modelBomsNewList.add(modelBom);
                            }
                        }
                    }
                    // 封装款式bom键值对数据
                    if (CollUtil.isNotEmpty(modelBomsNewList)) {
                        modelBomMap = modelBomsNewList.stream().collect(Collectors.groupingBy(ModelBom::getModelId));
                    }

                    // 封装款式bom明细键值对数据
                    List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelBomIdList(modelBomIdList).build());
                    if (CollUtil.isNotEmpty(modelBomItems)) {
                        modelBomItemMap = modelBomItems.stream().collect(Collectors.groupingBy(ModelBomItem::getModelId));
                    }
                }
            }
            Map<String, Model> finalmodelMap = sponsorModelMap;
            insertProcurementOrderMap = orders.stream().filter(i -> StrUtil.isNotBlank(i.getProcurementOrderId()) && finalmodelMap.containsKey(i.getStyleId())
                    && finalmodelMap.get(i.getStyleId()).getBrandName().contains("赞助")).collect(Collectors.groupingBy(Order::getProcurementOrderId));
        }


        if (CollUtil.isNotEmpty(procurementOrders)) {
            handleData(addDto, procurementOrders, insertProcurementOrderMap, sponsorModelMap, modelBomItemMap, modelBomMap);
            return true;
        }
        return false;
    }

    private void handleData(PurchaseOrderDetailAddDto addDto, List<ProcurementOrder> procurementOrders, Map<String, List<Order>> insertProcurementOrderMap, Map<String, Model> sponsorModelMap, Map<String, List<ModelBomItem>> modelBomItemMap, Map<String, List<ModelBom>> modelBomMap) {
        //获取所有的待采购货号表的子表信息
        Map<String, List<ProcurementArticle>> articleMap = getMap(procurementOrders);
        //获取所有详情表的
        Map<String, List<PurchaseOrderDetail>> orderArticleMap = getArticleMap(addDto);
        //品牌键值对
        Map<String, DataBrandViewDto> brandMap = getBrandMap(procurementOrders);
        // 款式键值对
        Map<String, Model> modelMap = getModelMap(procurementOrders);
        Map<String, List<ProcurementArticle>> finalArticleMap = articleMap;
        List<PurchaseOrderDetailAddDto> batchAddList = new ArrayList<>();
        List<PurchaseDetailRateAddDto> batchRateList = new ArrayList<>();
        Map<String, List<PurchaseOrderDetail>> finalOrderArticleMap = orderArticleMap;
        Map<String, DataBrandViewDto> finalBrandMap = brandMap;
        Map<String, Model> finalModelMap = modelMap;
        Map<String, List<Order>> finalInsertProcurementOrderMap = insertProcurementOrderMap;
        Map<String, Model> finalSponsorModelMap = sponsorModelMap;
        Map<String, List<ModelBomItem>> finalModelBomItemMap = modelBomItemMap;
        Map<String, List<ModelBom>> finalModelBomMap = modelBomMap;

        final List<ThirdEScmFabricDto>[] escmFabricDtoArrayList = new List[]{new ArrayList<>()};
        // 如果是批量编辑的话，只需要按照品牌，阶段，季度去ESCM同步物料信息，不再加款号，要不然很慢
        if (procurementOrders.size() > 3) {
            ThirdEScmQueryMaterialDto selectParam = getThirdEScmQueryMaterialDto(finalBrandMap, procurementOrders);
            escmFabricDtoArrayList[0] = eScmClient.getFabricInfo(selectParam);
        }

        procurementOrders.stream().collect(Collectors.groupingBy(ProcurementOrder::getModelId))
                .forEach((modelId, tmpProcurementOrderList) -> {
                    //损耗键值对  要加品牌
                    List<LossesRuleViewDto> ruleList = lossesRuleService.queryList(LossesRuleQueryDto.builder().status(Boolean.TRUE)
                            .brandId(tmpProcurementOrderList.get(0).getBrandId()).delFlag(Boolean.FALSE).build());
                    Map<String, List<LossViewDto>> ruleMap = new HashMap<>();
                    if (CollUtil.isNotEmpty(ruleList)) {
                        ruleMap = ruleList.stream().collect(Collectors.toMap(LossesRuleViewDto::getFabricType, LossesRuleViewDto::getLossViewDtos));
                    }

                    Model model = null;
                    if (CollUtil.isNotEmpty(finalModelMap) && finalModelMap.containsKey(modelId)) {
                        model = finalModelMap.get(modelId);
                    }

                    List<ThirdEScmFabricDto> fabricInfo = new ArrayList<>();
                    if (escmFabricDtoArrayList.length > 0) {
                        fabricInfo = escmFabricDtoArrayList[0];
                    }

                    // 赞助订单逻辑处理
                    if (finalInsertProcurementOrderMap.containsKey(tmpProcurementOrderList.get(0).getId())) {
                        fabricInfo = new ArrayList<>();
                        sponsorModelBomMethod(modelId, model, finalModelBomItemMap, finalModelBomMap, finalSponsorModelMap, fabricInfo);
                    } else {
                        fabricInfo = getThirdEScmFabricDtos(tmpProcurementOrderList, fabricInfo, finalBrandMap, model);
                    }

                    //筛选只有面料信息
                    if (CollUtil.isNotEmpty(fabricInfo)) {
                        fabricInfo = fabricInfo.stream().filter(i -> DefaultMaterialType.ML.getName().equals(i.getMaterialsType())).toList();
                    }

                    List<ProcurementArticle> tmpArticleList = null;
                    if (CollUtil.isNotEmpty(finalArticleMap)) {
                        tmpArticleList = finalArticleMap.get(modelId);
                    }

                    if (CollUtil.isNotEmpty(tmpArticleList)) {
                        for (ProcurementArticle tmpArticle : tmpArticleList) {
                            handleProcurementArticle(tmpArticle, fabricInfo, ruleMap, finalOrderArticleMap, batchRateList, batchAddList);
                        }
                    }
                });
        //新增数据处理
        handleDataBatchAddInit(procurementOrders, batchAddList, batchRateList);
    }

    private void handleDataBatchAddInit(List<ProcurementOrder> procurementOrders, List<PurchaseOrderDetailAddDto> batchAddList, List<PurchaseDetailRateAddDto> batchRateList) {
        if (CollUtil.isNotEmpty(batchAddList)) {
            purchaseOrderDetailBiz.batchAdd(batchAddList);
        }
        if (CollUtil.isNotEmpty(batchRateList)) {
            purchaseDetailRateBiz.batchAdd(batchRateList);
        }
        if (CollUtil.isNotEmpty(procurementOrders)) {
            for (ProcurementOrder procurementOrder : procurementOrders) {
                if (procurementOrder.getApprovalStatus().equals(ApprovalStatusEnum.DELETE.getCode())) {
                    procurementOrder.setApprovalStatus(ApprovalStatusEnum.TO_BE_SUBMITTED.getCode());
                }
            }
            procurementOrderBiz.updateBatchById(procurementOrders);
        }
    }

    private Map<String, List<ProcurementArticle>> getMap(List<ProcurementOrder> procurementOrders) {
        List<ProcurementArticle> procurementArticles = procurementArticleBiz.queryList(ProcurementArticleQueryDto.builder()
                .procurementOrderIdList(procurementOrders.stream().map(ProcurementOrder::getId).toList()).build());
        Map<String, List<ProcurementArticle>> articleMap = null;
        if (CollUtil.isNotEmpty(procurementArticles)) {
            articleMap = procurementArticles.stream().collect(Collectors.groupingBy(ProcurementArticle::getModelId));
        }
        return articleMap;
    }

    private Map<String, List<PurchaseOrderDetail>> getArticleMap(PurchaseOrderDetailAddDto addDto) {
        List<PurchaseOrderDetail> existDetailList = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder().procurementOrderIdList(addDto.getProcurementOrderIdList()).build());
        Map<String, List<PurchaseOrderDetail>> orderArticleMap = null;
        if (CollUtil.isNotEmpty(existDetailList)) {
            orderArticleMap = existDetailList.stream().collect(Collectors.groupingBy(p -> p.getMaterialsFactory() + "-" + p.getPurchaseOrderArticleId()));
        }
        return orderArticleMap;
    }

    private Map<String, DataBrandViewDto> getBrandMap(List<ProcurementOrder> procurementOrders) {
        List<String> brandIdList = procurementOrders.stream().map(ProcurementOrder::getBrandId).distinct().toList();
        Map<String, DataBrandViewDto> brandMap = null;
        if (CollUtil.isNotEmpty(brandIdList)) {
            List<DataBrandViewDto> brandList = dataBrandClient.queryList(DataBrandQueryDto.builder().idList(brandIdList).build());
            if (CollUtil.isNotEmpty(brandList)) {
                brandMap = brandList.stream().collect(Collectors.toMap(DataBrandViewDto::getId, Function.identity()));
            }
        }
        return brandMap;
    }

    private Map<String, Model> getModelMap(List<ProcurementOrder> procurementOrders) {
        List<String> modelIdList = procurementOrders.stream().map(ProcurementOrder::getModelId).distinct().toList();
        Map<String, Model> modelMap = null;
        if (CollUtil.isNotEmpty(modelIdList)) {
            List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isNotEmpty(modelList)) {
                modelMap = modelList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
            }
        }
        return modelMap;
    }

    private List<ThirdEScmFabricDto> getThirdEScmFabricDtos(List<ProcurementOrder> tmpProcurementOrderList, List<ThirdEScmFabricDto> fabricInfo, Map<String, DataBrandViewDto> finalBrandMap, Model model) {
        // 正常同步面料信息逻辑
        // fabricInfo为空的话就是单个去同步的 加上款号
        if (CollUtil.isEmpty(fabricInfo)) {
            ThirdEScmQueryMaterialDto selectParam = getThirdEScmQueryMaterialDto(finalBrandMap, tmpProcurementOrderList);
            if (model != null) {
                selectParam.setStyleNo(model.getModelCode());
            }
            fabricInfo = eScmClient.getFabricInfo(selectParam);
        }
        return fabricInfo;
    }

    private static void handleProcurementArticle(ProcurementArticle tmpArticle, List<ThirdEScmFabricDto> fabricInfo, Map<String, List<LossViewDto>> ruleMap, Map<String, List<PurchaseOrderDetail>> finalOrderArticleMap, List<PurchaseDetailRateAddDto> batchRateList, List<PurchaseOrderDetailAddDto> batchAddList) {
        List<ThirdEScmFabricDto> existFabric = fabricInfo.stream().filter(i ->
                StrUtil.replace(i.getPreStyleNoNum(), "-", "").equals(StrUtil.replace(tmpArticle.getArticleNo(), "-", ""))).toList();
        if (CollUtil.isNotEmpty(existFabric)) {
            // 根据材料厂再分下组
            Map<String, List<ThirdEScmFabricDto>> tmpFabricMap = existFabric.stream().collect(Collectors.groupingBy(t -> t.getFabricFactory(), Collectors.toList()));

            Map<String, List<LossViewDto>> finalRuleMap = ruleMap;
            tmpFabricMap.forEach((factory, tmpFabricList) -> {
                //获取已有的物料
                List<String> existOrderFabric = new ArrayList<>();
                if (CollUtil.isNotEmpty(finalOrderArticleMap)) {
                    List<PurchaseOrderDetail> orderDetails = finalOrderArticleMap.get(factory + "-" + tmpArticle.getId());
                    if (CollUtil.isNotEmpty(orderDetails)) {
                        existOrderFabric.addAll(orderDetails.stream().map(i -> i.getMaterialsFactory() + "-" + i.getMaterialName() + "-" + (StrUtil.isBlank(i.getUsePart()) ? "*" : i.getUsePart())).toList());
                    }
                }


                int rowNum = 1;
                for (ThirdEScmFabricDto tmpExistFabric : tmpFabricList) {

                    //如果有之前添加过，则不从1开始
                    if (CollUtil.isNotEmpty(existOrderFabric)) {
                        rowNum = existOrderFabric.size();
                    }
                    if (CollUtil.isNotEmpty(existOrderFabric)) {
                        //如果当前物料添加过则不继续添加，如果没添加过则新增
                        if (existOrderFabric.contains(tmpExistFabric.getFabricFactory() + "-" + tmpExistFabric.getFabricName() + "-" + (StrUtil.isBlank(tmpExistFabric.getPartName()) ? "*" : tmpExistFabric.getPartName()))) {
                            continue;
                        }
                    }
                    //插入详情数据
                    PurchaseOrderDetailAddDto tmpAdd = new PurchaseOrderDetailAddDto();
                    batchAddList.add(tmpAdd);

                    tmpAdd.setId(IdUtil.getSnowflakeNextIdStr());
                    tmpAdd.setRowNo(rowNum);
                    rowNum++;
                    //新增数据设置
                    setPurchaseOrderDetailAdd(tmpArticle, tmpExistFabric, tmpAdd);
                    //设置面料损耗
                    purchaseOrderDetailWastageSet(tmpArticle, finalRuleMap, tmpExistFabric, tmpAdd);
                    //新增数据设置
                    setPurchaseDetailRateAdd(tmpArticle, batchRateList, tmpExistFabric, tmpAdd);

                }
            });
        }
    }

    private static void setPurchaseOrderDetailAdd(ProcurementArticle tmpArticle, ThirdEScmFabricDto tmpExistFabric, PurchaseOrderDetailAddDto tmpAdd) {
        tmpAdd.setProcurementOrderId(tmpArticle.getProcurementOrderId());
        tmpAdd.setPurchaseOrderArticleId(tmpArticle.getId());
        tmpAdd.setModelId(tmpArticle.getModelId());
        tmpAdd.setModelCode(tmpArticle.getModelCode());
        tmpAdd.setArticleNo(tmpArticle.getArticleNo());
        tmpAdd.setMaterialsFactory(tmpExistFabric.getFabricFactory());
        tmpAdd.setProductCode(tmpExistFabric.getTextureNo());
        tmpAdd.setMaterialName(tmpExistFabric.getFabricName());
        tmpAdd.setColorPart(tmpExistFabric.getPreColorName());
        tmpAdd.setColorComparisonStandard(tmpExistFabric.getFabricColor_Sta());
        tmpAdd.setClashingColorInformation(tmpExistFabric.getDyeColor());
        tmpAdd.setUsePart(tmpExistFabric.getPartName());
        tmpAdd.setPartCode(tmpExistFabric.getPartNo());
        if (StrUtil.isNotBlank(tmpExistFabric.getPrice())) {
            tmpAdd.setPrice(new BigDecimal(tmpExistFabric.getPrice()));
        } else {
            tmpAdd.setPrice(new BigDecimal(0));
        }
        tmpAdd.setUnit(tmpExistFabric.getPriceUnit());
        tmpAdd.setIngredient(tmpExistFabric.getYarnProportion());
        tmpAdd.setYarnCount(tmpExistFabric.getYarnPeriod());
        tmpAdd.setFabricWidth(StrUtil.isNotBlank(tmpExistFabric.getWidth()) ? new BigDecimal(tmpExistFabric.getWidth()) : new BigDecimal(0));
        tmpAdd.setGrammage(StrUtil.isNotBlank(tmpExistFabric.getWeight()) ? new BigDecimal(tmpExistFabric.getWeight()) : new BigDecimal(0));
        tmpAdd.setDensity(tmpExistFabric.getDensity());
        tmpAdd.setFabricFunctionality(tmpExistFabric.getFunctional());
        tmpAdd.setFabricFinish(tmpExistFabric.getFinishingWay());
        tmpAdd.setPrintProperties(tmpExistFabric.getIndEmpDlPro());
        tmpAdd.setPrintTemperature(StrUtil.isNotBlank(tmpExistFabric.getPrintedOvertem()) ? Integer.valueOf(tmpExistFabric.getPrintedOvertem()) : 0);
        tmpAdd.setFabricCheckMemo(tmpExistFabric.getGroupViewML());
        tmpAdd.setFabricColorMatch(tmpExistFabric.getMatchColor());
        tmpAdd.setOriginalModelCode(tmpArticle.getModelCode());
        tmpAdd.setMemo(tmpExistFabric.getMemoPriceDl());
        tmpAdd.setMaterialType(tmpExistFabric.getMaterialType());
        tmpAdd.setMaterialNo(tmpExistFabric.getFabricNo());
        tmpAdd.setFinishQuantity(tmpArticle.getAccurateQuantity() - (Objects.isNull(tmpArticle.getPreOrderQuantity()) ? 0 : tmpArticle.getPreOrderQuantity()));
    }

    private static void setPurchaseDetailRateAdd(ProcurementArticle tmpArticle, List<PurchaseDetailRateAddDto> batchRateList, ThirdEScmFabricDto tmpExistFabric, PurchaseOrderDetailAddDto tmpAdd) {
        //料率系统
        PurchaseDetailRateAddDto rateAddDto = new PurchaseDetailRateAddDto();
        rateAddDto.setProcurementOrderId(tmpArticle.getProcurementOrderId());
        rateAddDto.setPurchaseOrderArticleId(tmpArticle.getId());
        rateAddDto.setArticleNo(tmpArticle.getArticleNo());
        rateAddDto.setPurchaseDetailId(tmpAdd.getId());
        rateAddDto.setPassRateName("料率(系统)");
        rateAddDto.setPassRateCode(CommonRate.SYSTEM.getCode());
        rateAddDto.setPassRate(StrUtil.isBlank(tmpExistFabric.getUrate()) ? new BigDecimal(0) : new BigDecimal(tmpExistFabric.getUrate()));
        batchRateList.add(rateAddDto);
    }

    /**
     * 确定针织梭织
     * @param tmpExistFabric
     * @return
     */
    private static String getFabricType(String tmpExistFabric) {
        String fabricType = "";
        if (StrUtil.isNotBlank(tmpExistFabric)) {
            if (tmpExistFabric.contains(FabricType.ZZ01.getName())) {
                fabricType = FabricType.ZZ01.getCode();
            }
            if (tmpExistFabric.contains(FabricType.SZ02.getName())) {
                fabricType = FabricType.SZ02.getCode();
            }
        }
        return fabricType;
    }

    /**
     * 设置面料损耗
     * @param tmpArticle
     * @param finalRuleMap
     * @param fabricType
     * @param tmpAdd
     */
    private static void purchaseOrderDetailWastageSet(ProcurementArticle tmpArticle, Map<String, List<LossViewDto>> finalRuleMap, ThirdEScmFabricDto tmpExistFabric, PurchaseOrderDetailAddDto tmpAdd) {

        // 确定针织梭织
        String fabricType = getFabricType(tmpExistFabric.getMaterialType());


        if (CollUtil.isNotEmpty(finalRuleMap) && StrUtil.isNotBlank(fabricType)) {
            // 先匹配用法部位为“机绗棉” 的损耗维护信息
            List<LossViewDto> tmpLossList = new ArrayList<>();
            if (StrUtil.isNotBlank(tmpAdd.getUsePart())) {
                if (tmpAdd.getUsePart().contains(FabricType.XJ03.getName()) && finalRuleMap.containsKey(FabricType.XJ03.getCode())) {
                    tmpLossList = finalRuleMap.get(FabricType.XJ03.getCode());
                } else if (tmpAdd.getUsePart().contains(FabricType.XJ04.getName()) && finalRuleMap.containsKey(FabricType.XJ04.getCode())) {
                    tmpLossList = finalRuleMap.get(FabricType.XJ04.getCode());
                }
            }
            if (CollUtil.isEmpty(tmpLossList)) {
                tmpLossList = finalRuleMap.get(fabricType);
            }
            if (CollUtil.isNotEmpty(tmpLossList)) {
                List<LossViewDto> compareLoss = tmpLossList.stream().sorted(Comparator.comparingInt(LossViewDto::getOrderQuantityGt).reversed()).toList();
                for (LossViewDto loss : compareLoss) {
                    if (tmpArticle.getAccurateQuantity().compareTo(Long.valueOf(loss.getOrderQuantityGt())) > 0) {
                        tmpAdd.setWastage(loss.getLossValue());
                        break;
                    }
                }
            }
        }
    }

    /**
     * 获取第三个escm查询条件dto
     *
     * @param finalBrandMap     最终品牌地图
     * @param procurementOrders 采购订单
     * @return {@link ThirdEScmQueryMaterialDto }
     * @author lifuhao
     * @date 2024/10/10 15:19:33
     */
    private ThirdEScmQueryMaterialDto getThirdEScmQueryMaterialDto(Map<String, DataBrandViewDto> finalBrandMap, List<ProcurementOrder> procurementOrders) {
        String escmBrandName = "";
        if (CollUtil.isNotEmpty(finalBrandMap)) {
            DataBrandViewDto dataBrandViewDto = finalBrandMap.get(procurementOrders.get(0).getBrandId());
            if (dataBrandViewDto != null) {
                escmBrandName = dataBrandViewDto.getEscmBrandName();
            }
        }
        if (StrUtil.isBlank(escmBrandName)) {
            throw new CheckedException("品牌名称匹配失败");
        }

        String orderBatchName = "";
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().procurementOrderId(procurementOrders.get(0).getId()).build());
        if (CollUtil.isNotEmpty(orders)) {
            orderBatchName = orders.get(0).getOrderBatchName();
        }

        // 没有的传空字符串
        ThirdEScmQueryMaterialDto selectParam = ThirdEScmQueryMaterialDto.builder()
                .brand(escmBrandName)
                .styleNum("")
                .orderBatch(orderBatchName)
                .Stage(procurementOrders.get(0).getStageDictionaryDetailName())
                .Season(procurementOrders.get(0).getQuarterDictionaryDetailName())
                .build();

        return selectParam;
    }


    /**
     * 赞助商模型bom方法
     *
     * @param modelId              型号id
     * @param modelBomItemMap      模型bom项目图
     * @param modelBomMap          bom模型图
     * @param finalSponsorModelMap 最终赞助商模型图
     * @param fabricInfo           织物信息
     * @author lifuhao
     * @date 2024/09/10 19:56:32
     */
    private static void sponsorModelBomMethod(String modelId, Model model, Map<String, List<ModelBomItem>> modelBomItemMap, Map<String, List<ModelBom>> modelBomMap, Map<String, Model> finalSponsorModelMap, List<ThirdEScmFabricDto> fabricInfo) {
        Map<String, List<ModelBomItem>> modelBomItemListMap = new HashMap<>();
        if (modelBomItemMap.containsKey(modelId)) {
            List<ModelBomItem> modelBomItems = modelBomItemMap.get(modelId);
            modelBomItemListMap = modelBomItems.stream().collect(Collectors.groupingBy(ModelBomItem::getModelBomId));
        }

        Map<String, ModelBom> modelBomMapEntity;
        if (modelBomMap.containsKey(modelId)) {
            List<ModelBom> modelBoms = modelBomMap.get(modelId);
            modelBomMapEntity = modelBoms.stream().collect(Collectors.toMap(ModelBom::getId, Function.identity()));
        } else {
            modelBomMapEntity = new HashMap<>();
        }
        modelBomItemListMap.forEach((modelBomId, modelBomItemList) -> {
            if (modelBomMapEntity.containsKey(modelBomId)) {
                ModelBom modelBomViewDto = modelBomMapEntity.get(modelBomId);
                for (ModelBomItem modelBomItem : modelBomItemList) {
                    ThirdEScmFabricDto ts = new ThirdEScmFabricDto();
                    if (!finalSponsorModelMap.containsKey(modelId)) {
                        continue;
                    }
                    if (StrUtil.isBlank(modelBomViewDto.getCustomerName()) || StrUtil.isBlank(modelBomViewDto.getMaterialName())) {
                        continue;
                    }
                    Model sponsorModel = finalSponsorModelMap.get(modelId);
                    ts.setBrand(sponsorModel.getBrandName());
                    ts.setSeason(sponsorModel.getQuarterDictionaryDetailName());
                    ts.setStage(sponsorModel.getStageDictionaryDetailName());
                    ts.setPreStyleNoNum(modelBomItem.getColourArticleNo());
                    ts.setPreFactory(sponsorModel.getDevelopDictionaryDetailName());
                    ts.setFabricFactory(modelBomViewDto.getCustomerName());
                    ts.setMaterialsType(DefaultMaterialType.ML.getName());
                    ts.setFabricNo(modelBomViewDto.getMaterialCode());
                    ts.setFabricName(modelBomViewDto.getMaterialName());
                    ts.setTextureNo("");
                    ts.setPreColorName(modelBomItem.getItemColour());
                    ts.setPartNo(modelBomViewDto.getEscmPartCode());
                    ts.setPartName(modelBomViewDto.getUsedPart());
                    ts.setYarnProportion("");
                    ts.setYarnPeriod("");
                    ts.setWidth(modelBomViewDto.getWidth());
                    ts.setWeight(modelBomViewDto.getWeight());
                    ts.setFunctional(modelBomViewDto.getFabricFunctionality());
                    ts.setFabricQty("");
                    ts.setUrate(modelBomViewDto.getRate() != null ? modelBomViewDto.getRate().toString() : "");
                    ts.setPriceUnit(modelBomViewDto.getUnit());
                    ts.setFabricColor_Sta("");
                    ts.setFinishingWay(modelBomViewDto.getFabricFinish());
                    ts.setPrice(modelBomViewDto.getPrice() != null ? modelBomViewDto.getPrice().toString() : "");
                    ts.setGroupViewML("");
                    ts.setDensity("");
                    ts.setIndEmpDlPro("");
                    ts.setPrintedOvertem("");
                    if (model != null) {
                        ts.setMaterialType(model.getKnitWovenDictionaryDetailName());
                    }
                    fabricInfo.add(ts);
                }
            }
        });
    }

    /**
     * 同步配件列表
     *
     * @param addDto 添加dto
     */
    @Override
    public List<ThirdEScmAccessoriesGetVo> syncAccessoriesList(PurchaseOrderDetailAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getProcurementOrderIdList())) {
            throw new CheckedException("待采订单提交主键缺失");
        }
        //获取所有的待采订单的主表信息
        List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(addDto.getProcurementOrderIdList()).build());
        List<ThirdEScmAccessoriesDto> accessoriesInfoAllList = new ArrayList<>();
        if (CollUtil.isNotEmpty(procurementOrders)) {
            //品牌键值对
            Map<String, DataBrandViewDto> brandMap = getBrandMap(procurementOrders);
            //款式以及货号的键值对
            List<String> modelIdList = procurementOrders.stream().map(ProcurementOrder::getModelId).distinct().toList();
            Map<String, Model> finalModelMap = getStringModelMap(modelIdList);
            final List<ThirdEScmAccessoriesDto>[] escmFabricDtoArrayList = new List[]{new ArrayList<>()};
            // 如果是批量编辑的话，只需要按照品牌，阶段，季度去ESCM同步辅料信息，不再循环加款号查询，要不然很慢
            if (procurementOrders.size() > 3) {
                ThirdEScmQueryMaterialDto selectParam = getThirdEScmQueryMaterialDto(brandMap, procurementOrders);
                escmFabricDtoArrayList[0] = eScmClient.getAccessoriesInfo(selectParam);
            }
            List<ThirdEScmAccessoriesDto> accessoriesInfo = escmFabricDtoArrayList[0];
            if (CollUtil.isNotEmpty(accessoriesInfo)) {
                setPreStyleNoNum(brandMap, procurementOrders, accessoriesInfo);
                accessoriesInfoAllList.addAll(accessoriesInfo);
            } else {
                // 循环款号去同步
                procurementOrders.stream().collect(Collectors.groupingBy(ProcurementOrder::getModelId)).forEach((modelId, tmpProcurementOrderList) -> {
                    Model model = null;
                    if (CollUtil.isNotEmpty(finalModelMap) && finalModelMap.containsKey(modelId)) {
                        model = finalModelMap.get(modelId);
                    }
                    //同步辅料信息
                    List<ThirdEScmAccessoriesDto> accessoriesDtoList = getThirdEScmAccessoriesDtos(tmpProcurementOrderList, brandMap, procurementOrders, model);
                    accessoriesInfoAllList.addAll(accessoriesDtoList);
                });
            }
        }
        List<ThirdEScmAccessoriesGetVo> getVoList = PurchaseOrderDetailMapper.INSTANCE.accessoriesDto2AccessoriesVo(accessoriesInfoAllList);
        if (CollUtil.isNotEmpty(getVoList) && CollUtil.isNotEmpty(procurementOrders)) {
            getVoList = getThirdEScmAccessoriesGetVos(procurementOrders, getVoList);
        }
        return getVoList;
    }

    private Map<String, Model> getStringModelMap(List<String> modelIdList) {
        Map<String, Model> modelMap = null;
        if (CollUtil.isNotEmpty(modelIdList)) {
            List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isNotEmpty(models)) {
                modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
            }
        }
        Map<String, Model> finalModelMap = modelMap;
        return finalModelMap;
    }

    private static List<ThirdEScmAccessoriesGetVo> getThirdEScmAccessoriesGetVos(List<ProcurementOrder> procurementOrders, List<ThirdEScmAccessoriesGetVo> getVoList) {
        if (procurementOrders.size() == 1) {
            //筛选只有当前款,羽,棉的列表
            getVoList = getVoList.stream().filter(getVo -> (StrUtil.isNotBlank(getVo.getPreStyleNo()) && getVo.getPreStyleNo().equals(procurementOrders.get(0).getModelCode()))
                    && (StrUtil.isNotBlank(getVo.getAccName()) && (getVo.getAccName().contains(DefaultMaterialName.YU.getName()) ||
                    getVo.getAccName().contains(DefaultMaterialName.MAIN.getName()) || getVo.getAccName().contains(DefaultMaterialName.RONG.getName())))).toList();
        } else {
            //多个订单不做款号过滤
            getVoList = getVoList.stream().filter(getVo -> (StrUtil.isNotBlank(getVo.getPreStyleNo()))
                    && (StrUtil.isNotBlank(getVo.getAccName()) && (getVo.getAccName().contains(DefaultMaterialName.YU.getName()) ||
                    getVo.getAccName().contains(DefaultMaterialName.MAIN.getName()) || getVo.getAccName().contains(DefaultMaterialName.RONG.getName())))).toList();
        }
        //需要增加一个行号，给前端当唯一键，无实际意义
        for (int i = 0; i < getVoList.size(); i++) {
            getVoList.get(i).setRowNo(i + 1);
        }
        return getVoList;
    }

    private List<ThirdEScmAccessoriesDto> getThirdEScmAccessoriesDtos(List<ProcurementOrder> tmpProcurementOrderList, Map<String, DataBrandViewDto> finalBrandMap, List<ProcurementOrder> procurementOrders, Model model) {
        List<ThirdEScmAccessoriesDto> accessoriesDtoList = new ArrayList<>();
        // accessoriesInfo为空 则加款号
        if (CollUtil.isEmpty(accessoriesDtoList)) {
            ThirdEScmQueryMaterialDto selectParam = getThirdEScmQueryMaterialDto(finalBrandMap, procurementOrders);
            if (model != null) {
                selectParam.setStyleNo(model.getModelCode());
            }
            accessoriesDtoList = eScmClient.getAccessoriesInfo(selectParam);
        }

        setPreStyleNoNum(finalBrandMap, tmpProcurementOrderList, accessoriesDtoList);
        return accessoriesDtoList;
    }

    /**
     * 货号 转换
     *
     * @param finalBrandMap     品牌
     * @param procurementOrders 采购订单
     * @param accessoriesInfo   配件信息
     * @author lifuhao
     * @date 2024/10/23 11:07:20
     */
    private static void setPreStyleNoNum(Map<String, DataBrandViewDto> finalBrandMap, List<ProcurementOrder> procurementOrders, List<ThirdEScmAccessoriesDto> accessoriesInfo) {
        String escmBrandName = "";
        if (CollUtil.isNotEmpty(finalBrandMap)) {
            DataBrandViewDto dataBrandViewDto = finalBrandMap.get(procurementOrders.get(0).getBrandId());
            if (dataBrandViewDto != null) {
                escmBrandName = dataBrandViewDto.getEscmBrandName();
            }
        }
        if (CollUtil.isNotEmpty(accessoriesInfo) && escmBrandName.contains("斐乐")) {
            for (ThirdEScmAccessoriesDto thirdEScmAccessoriesDto : accessoriesInfo) {
                thirdEScmAccessoriesDto.setPreStyleNoNum(thirdEScmAccessoriesDto.getPreStyleNoNum().replace("-", ""));
            }
        }
    }

    /**
     * 提交配件清单
     *
     * @param postVo 邮政信箱
     */
    @Override
    public void submitAccessoriesList(PurchaseOrderDetailPostVo postVo) {
        if (CollUtil.isEmpty(postVo.getProcurementOrderIdList())) {
            throw new CheckedException("待采订单提交主键缺失");
        }

        List<String> existMaterial = new ArrayList<>();
        Map<String, List<PurchaseOrderDetail>> detailMap = new HashMap<>();
        Map<String, ProcurementArticle> articleMap = new HashMap<>();
        //辅料提交 数据处理公共方法
        dataProcessing(postVo, existMaterial, detailMap, articleMap);

        List<PurchaseOrderDetailAddDto> addDtoList = new ArrayList<>();
        List<PurchaseDetailRateAddDto> rateDtoList = new ArrayList<>();

        //处理批量提交数据
        handleSubmitAddBatch(postVo, articleMap, detailMap, existMaterial, addDtoList, rateDtoList);

        //保存数据
        if (CollUtil.isNotEmpty(addDtoList)) {
            purchaseOrderDetailBiz.batchAdd(addDtoList);
        }
        if (CollUtil.isNotEmpty(rateDtoList)) {
            purchaseDetailRateBiz.batchAdd(rateDtoList);
        }
    }

    private static void handleSubmitAddBatch(PurchaseOrderDetailPostVo postVo, Map<String, ProcurementArticle> articleMap, Map<String, List<PurchaseOrderDetail>> detailMap, List<String> existMaterial, List<PurchaseOrderDetailAddDto> addDtoList, List<PurchaseDetailRateAddDto> rateDtoList) {
        for (String procurementOrderId : postVo.getProcurementOrderIdList()) {
            //遍历选择的物料
            if (CollUtil.isNotEmpty(postVo.getAccessoriesList())) {
                postVo.getAccessoriesList().stream().filter(t -> StrUtil.isNotBlank(t.getPreStyleNoNum()) && StrUtil.isNotBlank(t.getLSupplier()))
                        .collect(Collectors.groupingBy(t -> t.getPreStyleNoNum() + "_" + t.getLSupplier())).forEach((key, tmpList) -> {
                            String articleNo = tmpList.get(0).getPreStyleNoNum();
                            String devFactory = tmpList.get(0).getLSupplier();

                            //获取当前货号的
                            ProcurementArticle procurementArticle = getProcurementArticle(procurementOrderId, articleMap, articleNo);
                            if (procurementArticle == null) {
                                return;
//                                throw new CheckedException("存在和当前采购订单无法匹配的货号:" + articleNo);
                            }
                            //获取最大行号
                            int rowNum = getRowNum(detailMap, procurementArticle, devFactory);
                            //校验重复的物料
                            List<String> errorMsg = getErrorMsg(procurementOrderId, tmpList, existMaterial);
                            if (CollUtil.isNotEmpty(errorMsg)) {
                                throw new CheckedException(StrUtil.join(",", errorMsg) + " 以上货号对应的物料在当前待采订单中已存在");
                            }
                            //处理批量新增数据
                            handleAddDetailRateAndPurchaseOrder(existMaterial, addDtoList, rateDtoList, procurementOrderId, tmpList, procurementArticle, rowNum);

                        });
            }
        }
    }

    private static void handleAddDetailRateAndPurchaseOrder(List<String> existMaterial, List<PurchaseOrderDetailAddDto> addDtoList, List<PurchaseDetailRateAddDto> rateDtoList, String procurementOrderId, List<ThirdEScmAccessoriesGetVo> tmpList, ProcurementArticle procurementArticle, int rowNum) {
        //添加新增记录
        for (ThirdEScmAccessoriesGetVo thirdEScmAccessoriesGetVo : tmpList) {
            //校验是否存在当前物料
            if (CollUtil.isNotEmpty(existMaterial) && existMaterial.contains(thirdEScmAccessoriesGetVo.getPreStyleNoNum() + "-" + procurementOrderId +
                    "-" + thirdEScmAccessoriesGetVo.getLSupplier() + "-" + thirdEScmAccessoriesGetVo.getAccName())) {
                continue;
            }
            PurchaseOrderDetailAddDto tmpAddDto = new PurchaseOrderDetailAddDto();
            tmpAddDto.setId(IdUtil.getSnowflakeNextIdStr());
            tmpAddDto.setModelId(procurementArticle.getModelId());
            tmpAddDto.setModelCode(procurementArticle.getModelCode());
            tmpAddDto.setArticleNo(thirdEScmAccessoriesGetVo.getPreStyleNoNum());
            tmpAddDto.setUsePart(thirdEScmAccessoriesGetVo.getPartName());
            tmpAddDto.setPartCode(thirdEScmAccessoriesGetVo.getPartNo());
            tmpAddDto.setPrice(StrUtil.isBlank(thirdEScmAccessoriesGetVo.getPriceX()) ? new BigDecimal("0") : new BigDecimal(thirdEScmAccessoriesGetVo.getPriceX()));
            tmpAddDto.setRowNo(rowNum);
            tmpAddDto.setProcurementOrderId(procurementArticle.getProcurementOrderId());
            tmpAddDto.setPurchaseOrderArticleId(procurementArticle.getId());
            tmpAddDto.setMaterialsFactory(thirdEScmAccessoriesGetVo.getLSupplier());
            tmpAddDto.setMaterialName(thirdEScmAccessoriesGetVo.getAccName());
            tmpAddDto.setMaterialNo(thirdEScmAccessoriesGetVo.getAccNo());
            tmpAddDto.setColorPart(thirdEScmAccessoriesGetVo.getPreColor());
            tmpAddDto.setMaterialType(MaterialType.ZF02.getName());
            tmpAddDto.setFinishQuantity(procurementArticle.getAccurateQuantity() - (Objects.isNull(procurementArticle.getPreOrderQuantity()) ? 0
                    : procurementArticle.getPreOrderQuantity()));
            addDtoList.add(tmpAddDto);

            //料率系统
            PurchaseDetailRateAddDto rateAddDto = new PurchaseDetailRateAddDto();
            rateAddDto.setProcurementOrderId(tmpAddDto.getProcurementOrderId());
            rateAddDto.setPurchaseOrderArticleId(tmpAddDto.getPurchaseOrderArticleId());
            rateAddDto.setArticleNo(tmpAddDto.getArticleNo());
            rateAddDto.setPurchaseDetailId(tmpAddDto.getId());
            rateAddDto.setPassRateName("料率(系统)");
            rateAddDto.setPassRateCode(CommonRate.SYSTEM.getCode());
            rateAddDto.setPassRate(StrUtil.isBlank(thirdEScmAccessoriesGetVo.getPurWaiMaterial()) ? new BigDecimal(0)
                    : new BigDecimal(thirdEScmAccessoriesGetVo.getPurWaiMaterial()));
            rateDtoList.add(rateAddDto);
            rowNum++;
        }
    }

    private static int getRowNum(Map<String, List<PurchaseOrderDetail>> detailMap, ProcurementArticle procurementArticle, String devFactory) {
        //获取当前已有的物料清单
        List<PurchaseOrderDetail> existsDetails = null;
        if (CollUtil.isNotEmpty(detailMap) && detailMap.containsKey(procurementArticle.getId() + "_" + devFactory)) {
            existsDetails = detailMap.get(procurementArticle.getId() + "_" + devFactory);
        }

        //获取最大行号
        int rowNum = 1;
        if (CollUtil.isNotEmpty(existsDetails)) {
            rowNum = rowNum + existsDetails.stream().mapToInt(PurchaseOrderDetail::getRowNo).max().orElse(0);
        }
        return rowNum;
    }

    private static List<String> getErrorMsg(String procurementOrderId, List<ThirdEScmAccessoriesGetVo> tmpList, List<String> existMaterial) {
        List<String> errorMsg = new ArrayList<>();
        tmpList.stream().collect(Collectors.groupingBy(ThirdEScmAccessoriesGetVo::getPreStyleNoNum)).forEach((checkArticleNo, checkList) -> {
            List<String> checkMaterialName = new ArrayList<>();
            for (ThirdEScmAccessoriesGetVo bom : checkList) {
                //校验是否存在当前物料
                if (CollUtil.isNotEmpty(existMaterial) && existMaterial.contains(bom.getPreStyleNoNum() + "-" + procurementOrderId +
                        "-" + bom.getLSupplier() + "-" + bom.getAccName())) {
                    checkMaterialName.add(bom.getAccName());
                }
            }
            if (CollUtil.isNotEmpty(checkMaterialName)) {
                errorMsg.add("货号：" + checkArticleNo + " 物料：" + StrUtil.join(",", checkMaterialName));
            }
        });
        return errorMsg;
    }

    /**
     * 辅料(衬)列表
     *
     * @param addDto 添加dto
     * @return {@link List }<{@link ModelBomGetVo }>
     */
    @Override
    public List<ModelBomGetVo> syncBomList(PurchaseOrderDetailAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getProcurementOrderIdList())) {
            throw new CheckedException("待采订单提交主键缺失");
        }
        //从采购订单获取所有的订单的款
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().procurementOrderIdList(addDto.getProcurementOrderIdList()).build());
        if (CollUtil.isEmpty(orders)) {
            throw new CheckedException("获取销售订单数据异常");
        }
        List<String> modelIdList = orders.stream().map(Order::getStyleId).distinct().toList();
        //获取所有款的bom(货号维度)
        List<ModelBomViewDto> viewDtoList = modelBomBiz.selectFabricByModelIdList(modelIdList, null);
        if (CollUtil.isEmpty(viewDtoList)) {
            return null;
        }
        //通过"衬"字进行筛选
        viewDtoList = viewDtoList.stream().filter(i -> i.getMaterialName().contains(DefaultMaterialName.CHEN.getName()) ||
                i.getMaterialName().contains(DefaultMaterialName.PU.getName())).toList();
        if (CollUtil.isNotEmpty(viewDtoList)) {
            initBomList(viewDtoList);
        }
        //需要增加一个行号，给前端当唯一键，无实际意义
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (int i = 0; i < viewDtoList.size(); i++) {
                viewDtoList.get(i).setRowNo(i + 1);
            }
        }
        return ModelBomMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
    }


    /**
     * 初始化bom列表
     *
     * @param viewDtoList 查看dto列表
     */
    private void initBomList(List<ModelBomViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {

            List<String> customerIdList = viewDtoList.stream().map(ModelBomViewDto::getCustomerId).distinct().toList();
            Map<String, DataCustomerViewDto> customerMap = null;
            if (CollUtil.isNotEmpty(customerIdList)) {
                List<DataCustomerViewDto> dataCustomerViewDtoList = dataCustomerClient.queryList(DataCustomerQueryDto.builder().idList(customerIdList).build());
                if (CollUtil.isNotEmpty(dataCustomerViewDtoList)) {
                    customerMap = dataCustomerViewDtoList.stream().collect(Collectors.toMap(DataCustomerViewDto::getId, Function.identity()));
                }
            }

            for (ModelBomViewDto modelBomViewDto : viewDtoList) {
                if (CollUtil.isNotEmpty(customerMap) && customerMap.containsKey(modelBomViewDto.getCustomerId())) {
                    DataCustomerViewDto dataCustomerViewDto = customerMap.get(modelBomViewDto.getCustomerId());
                    modelBomViewDto.setSimpleName(dataCustomerViewDto.getSimpleName());
                }
            }
        }
    }

    /**
     * 提交辅料(衬)列表
     *
     * @param postVo 邮政信箱
     */
    @Override
    public void submitBomList(PurchaseOrderDetailPostVo postVo) {
        if (CollUtil.isEmpty(postVo.getProcurementOrderIdList())) {
            throw new CheckedException("待采订单提交主键缺失");
        }

        List<String> existMaterial = new ArrayList<>();
        Map<String, List<PurchaseOrderDetail>> detailMap = new HashMap<>();
        Map<String, ProcurementArticle> articleMap = new HashMap<>();
        //辅料提交 数据处理公共方法
        dataProcessing(postVo, existMaterial, detailMap, articleMap);

        List<PurchaseOrderDetailAddDto> addDtoList = new ArrayList<>();
        List<PurchaseDetailRateAddDto> rateDtoList = new ArrayList<>();
        // 遍历待采购销售订单
        for (String orderId : postVo.getProcurementOrderIdList()) {
            //遍历选择的物料
            if (CollUtil.isNotEmpty(postVo.getModelBomList())) {
                postVo.getModelBomList().stream().filter(m -> StrUtil.isNotBlank(m.getArticleNo()) && StrUtil.isNotBlank(m.getSimpleName()))
                        .collect(Collectors.groupingBy(m -> m.getArticleNo() + "_" + m.getSimpleName())).forEach((key, tmpList) -> {
                            String articleNo = tmpList.get(0).getArticleNo();
                            String simpleName = tmpList.get(0).getSimpleName();
                            ProcurementArticle procurementArticle = getProcurementArticle(orderId, articleMap, articleNo);
                            if (procurementArticle == null) {
                                return;
//                                throw new CheckedException("存在和当前采购订单无法匹配的货号:" + articleNo);
                            }
                            //获取当前已有的物料清单
                            int rowNum = getRowNum(detailMap, procurementArticle, simpleName);
                            //校验重复的物料
                            checkData(orderId, tmpList, existMaterial);

                            //添加新增记录
                            for (ModelBomGetVo bom : tmpList) {
                                //校验是否存在当前物料
                                if (CollUtil.isNotEmpty(existMaterial) && existMaterial.contains(bom.getArticleNo() + "-" + orderId + "-" +
                                        bom.getSimpleName() + "-" + bom.getMaterialName())) {
                                    continue;
                                }
                                PurchaseOrderDetailAddDto tmpAddDto = new PurchaseOrderDetailAddDto();
                                tmpAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                                tmpAddDto.setModelId(procurementArticle.getModelId());
                                tmpAddDto.setModelCode(procurementArticle.getModelCode());
                                tmpAddDto.setArticleNo(articleNo);
                                tmpAddDto.setUsePart(bom.getUsedPart());
                                tmpAddDto.setPartCode(bom.getEscmPartCode());
                                tmpAddDto.setRowNo(rowNum);
                                tmpAddDto.setProcurementOrderId(procurementArticle.getProcurementOrderId());
                                tmpAddDto.setPurchaseOrderArticleId(procurementArticle.getId());
                                tmpAddDto.setMaterialsFactory(bom.getSimpleName());
                                tmpAddDto.setMaterialName(bom.getMaterialName());
                                tmpAddDto.setMaterialNo(bom.getMaterialCode());
                                tmpAddDto.setColorPart(bom.getMaterialColor());
                                tmpAddDto.setMaterialType(MaterialType.ZF02.getName());
                                tmpAddDto.setFinishQuantity(procurementArticle.getAccurateQuantity() - (Objects.isNull(procurementArticle.getPreOrderQuantity())
                                        ? 0 : procurementArticle.getPreOrderQuantity()));
                                tmpAddDto.setUnit(bom.getUnit());
                                tmpAddDto.setPrice(bom.getPrice());
                                addDtoList.add(tmpAddDto);

                                //料率系统
                                PurchaseDetailRateAddDto rateAddDto = new PurchaseDetailRateAddDto();
                                rateAddDto.setProcurementOrderId(tmpAddDto.getProcurementOrderId());
                                rateAddDto.setPurchaseOrderArticleId(tmpAddDto.getPurchaseOrderArticleId());
                                rateAddDto.setArticleNo(tmpAddDto.getArticleNo());
                                rateAddDto.setPurchaseDetailId(tmpAddDto.getId());
                                rateAddDto.setPassRateName("料率(系统)");
                                rateAddDto.setPassRateCode(CommonRate.SYSTEM.getCode());
                                rateAddDto.setPassRate(bom.getRate());
                                rateDtoList.add(rateAddDto);
                                rowNum++;
                            }
                        });
            }
        }
        //保存数据
        if (CollUtil.isNotEmpty(addDtoList)) {
            purchaseOrderDetailBiz.batchAdd(addDtoList);
        }
        if (CollUtil.isNotEmpty(rateDtoList)) {
            purchaseDetailRateBiz.batchAdd(rateDtoList);
        }
    }

    private static ProcurementArticle getProcurementArticle(String orderId, Map<String, ProcurementArticle> articleMap, String articleNo) {
        ProcurementArticle procurementArticle = null;
        if (CollUtil.isNotEmpty(articleMap) && articleMap.containsKey(articleNo + "-" + orderId)) {
            procurementArticle = articleMap.get(articleNo + "-" + orderId);
        }
        return procurementArticle;
    }

    private static void checkData(String orderId, List<ModelBomGetVo> tmpList, List<String> existMaterial) {
        List<String> errorMsg = new ArrayList<>();
        tmpList.stream().collect(Collectors.groupingBy(ModelBomGetVo::getArticleNo)).forEach((checkArticleNo, checkList) -> {
            List<String> checkMaterialName = new ArrayList<>();
            for (ModelBomGetVo bom : checkList) {
                //校验是否存在当前物料
                if (CollUtil.isNotEmpty(existMaterial) && existMaterial.contains(bom.getArticleNo() + "-" + orderId + "-" + bom.getSimpleName() + "-" + bom.getMaterialName())) {
                    checkMaterialName.add(bom.getMaterialName());
                }
            }
            if (CollUtil.isNotEmpty(checkMaterialName)) {
                errorMsg.add("货号：" + checkArticleNo + " 物料：" + StrUtil.join(",", checkMaterialName));
            }
        });
        if (CollUtil.isNotEmpty(errorMsg)) {
            throw new CheckedException(StrUtil.join(",", errorMsg) + " 以上货号对应的物料在当前待采订单中已存在");
        }
    }

    /**
     * 辅料提交 数据处理公共方法
     *
     * @param postVo        邮政信箱
     * @param existMaterial 现有材料
     * @param detailMap     详细地图
     * @param articleMap    文章地图
     * @author lifuhao
     * @date 2024/08/29 15:43:28
     */
    private void dataProcessing(PurchaseOrderDetailPostVo postVo, List<String> existMaterial, Map<String, List<PurchaseOrderDetail>> detailMap,
                                Map<String, ProcurementArticle> articleMap) {
        //获取所有颜色表的数据
        List<ProcurementArticle> articleList = procurementArticleBiz.queryList(ProcurementArticleQueryDto.builder().procurementOrderIdList(postVo.getProcurementOrderIdList()).build());
        if (CollUtil.isNotEmpty(articleList)) {
            articleMap.putAll(articleList.stream().collect(Collectors.toMap(s -> s.getArticleNo() + "-" + s.getProcurementOrderId(), Function.identity())));
        }

        //获取已有的配件清单做键值对
        List<PurchaseOrderDetail> purchaseOrderDetails = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder()
                .procurementOrderIdList(postVo.getProcurementOrderIdList()).build());
        if (CollUtil.isNotEmpty(purchaseOrderDetails)) {
            existMaterial.addAll(purchaseOrderDetails.stream().map(i -> i.getArticleNo() + "-" + i.getProcurementOrderId() + "-" + i.getMaterialsFactory() + "-" + i.getMaterialName()).toList());
            detailMap.putAll(purchaseOrderDetails.stream().collect(Collectors.groupingBy(p -> p.getPurchaseOrderArticleId() + "_" + p.getMaterialsFactory())));
        }
    }

    /**
     * 邮件发送文件获取
     *
     * @param queryVo 主键列表
     * @return {@link Boolean}
     */
    @Override
    public PurchaseOrderDetailFileVo emailSendingFileUrl(PurchaseOrderDetailQueryVo queryVo) {
        if (CollUtil.isEmpty(queryVo.getIdList())) {
            return null;
        }

        //1. 查询数据
        List<PurchaseOrderDetailViewDto> purchaseOrderDetails = this.queryList(PurchaseOrderDetailQueryDto.builder().idList(queryVo.getIdList()).build());
        if (CollUtil.isEmpty(purchaseOrderDetails)) {
            return null;
        }

        List<String> procurementOrderIdList = purchaseOrderDetails.stream().map(PurchaseOrderDetailViewDto::getProcurementOrderId).distinct().collect(Collectors.toList());

        List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(procurementOrderIdList).build());
        List<String> brandNameList = procurementOrders.stream().map(ProcurementOrder::getBrandName).distinct().collect(Collectors.toList());
        List<String> quarterDictionaryDetailNameList = procurementOrders.stream().map(ProcurementOrder::getQuarterDictionaryDetailName).distinct().collect(Collectors.toList());

        //2.生成Excel文件并获取字节流
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        exportPurchaseOrderOs(purchaseOrderDetails, out);
        byte[] excelBytes = out.toByteArray();

        // 品牌+季度+日期
        String fileName = String.join("/", brandNameList) + "-" + String.join("/", quarterDictionaryDetailNameList) + "-" + DateUtil.format(new Date(), "yyyyMMddHHmmss");

        //3.通过字节流上传至oss得到文件url
        String fileUrl = ossClient.remoteUploadFile(fileName, ".xls", "application/x-xls", excelBytes);

        //4.返回文件url
        PurchaseOrderDetailFileVo purchaseOrderDetailFileVo = new PurchaseOrderDetailFileVo();
        purchaseOrderDetailFileVo.setUrl(fileUrl);
        purchaseOrderDetailFileVo.setFileName(fileName);


        List<BasicInfoConfigDto> basicInfoConfigDtos = dataBasicInfoConfigClient.queryListByParentCode(LoginHelper.getTenantId(), BasicInfoConfigCodeEnum.EMAILWORKNO.getCode());

        // 领导邮箱默认回写
        if (CollUtil.isNotEmpty(basicInfoConfigDtos)) {
            List<String> codeList = basicInfoConfigDtos.stream().filter(i -> StrUtil.isNotBlank(i.getCode())).map(BasicInfoConfigDto::getCode).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(codeList)) {
                List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().workNo(codeList.get(0)).build());
                if (CollUtil.isNotEmpty(accountUserViewDtos)) {
//                    List<String> emailList = accountUserViewDtos.stream().filter(i -> StrUtil.isNotBlank(i.getEmail())).map(AccountUserViewDto::getEmail).collect(Collectors.toList());
                    purchaseOrderDetailFileVo.setCcemailList(accountUserViewDtos.get(0).getEmail());
                }
            }

        }

        return purchaseOrderDetailFileVo;
    }


    /**
     * 订单查询导出excel
     *
     * @param purchaseOrderDetailQueryDto 采购订单明细查询dto
     * @param response                    回答
     * @author lifuhao
     * @date 2024/05/18 10:17:29
     */
    @Override
    public void orderInquiryExportExcel(PurchaseOrderDetailQueryDto purchaseOrderDetailQueryDto, HttpServletResponse response) {
        List<DataCustomerViewDto> dataCustomerViewDtos = dataCustomerClient.queryList(DataCustomerQueryDto.builder().relatedAccounts(LoginHelper.getUserId()).build());

        // 供应商简称列表
        List<String> simpleNameList = dataCustomerViewDtos.stream().map(DataCustomerViewDto::getSimpleName).distinct().collect(Collectors.toList());

        if (CollUtil.isEmpty(simpleNameList)) {
            throw new CheckedException("无数据可导出");
        }
        purchaseOrderDetailQueryDto.setOutOrderInfoFlag(Boolean.TRUE);
        purchaseOrderDetailQueryDto.setMaterialsFactoryList(simpleNameList);
        List<PurchaseOrderDetailViewDto> viewDtoList = this.queryList(purchaseOrderDetailQueryDto);

        List<PurchaseOrderDetailsExcelGetVo> excelGetVos = PurchaseOrderDetailMapper.INSTANCE.viewDtoList2ExportGetVoList(viewDtoList);
        if (CollUtil.isEmpty(excelGetVos)) {
            throw new CheckedException("无数据可导出");
        }
        for (PurchaseOrderDetailsExcelGetVo excelGetVo : excelGetVos) {
            excelGetVo.setShipmentQuantity(excelGetVo.getOrderConverNumber());
        }
        ExcelUtil.exportExcel(excelGetVos, "订单查询导出", PurchaseOrderDetailsExcelGetVo.class, response);
    }

    /**
     * 采购订单导出excel
     *
     * @param purchaseOrderDetailQueryDto 采购订单明细查询dto
     * @param response                    回答
     * @author lifuhao
     * @date 2024/05/18 14:30:40
     */
    @Override
    public void purchaseOrderExportExcel(PurchaseOrderDetailQueryDto purchaseOrderDetailQueryDto, HttpServletResponse response) {
        if (purchaseOrderDetailQueryDto.getOrderStatus() == null) {
            purchaseOrderDetailQueryDto.setOrderStatusList(Arrays.asList(DetailStatusEnum.TO_BE_PURCHASED.getCode(), DetailStatusEnum.ORDER_PASS.getCode()));
        }
        if (encapsulateQueryConditions(purchaseOrderDetailQueryDto)) {
            throw new CheckedException("无数据可导出");
        }
        List<PurchaseOrderDetailViewDto> viewDtoList = this.queryList(purchaseOrderDetailQueryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            throw new CheckedException("无数据可导出");
        }
        List<PurchaseOrderExportVo> excelGetVos = getPurchaseOrderExportVos(viewDtoList);
        ExcelUtil.exportExcel(excelGetVos, "采购订单导出", PurchaseOrderExportVo.class, response);
    }

    /**
     * 计算mrp
     *
     * @param queryDto 查询dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean computeMrp(PurchaseOrderDetailQueryDto queryDto) {
        if (CollUtil.isEmpty(queryDto.getProcurementOrderIdList())) {
            throw new CheckedException("销售单主键列表不能为空");
        }
        List<PurchaseOrderDetailViewDto> viewDtoList = this.queryList(queryDto);
        List<PurchaseDetailRate> updateList = new ArrayList<>();

        //  新增的计算下单数方法
        newCalculateSingleQuantity(queryDto, viewDtoList, updateList);

//        if (CollUtil.isNotEmpty(viewDtoList)) {
//            for (PurchaseOrderDetailViewDto viewDto : viewDtoList) {
//                if (CollUtil.isNotEmpty(viewDto.getRateList())) {
//                    BigDecimal lastOrderNum = new BigDecimal(0);
//                    //需要过滤系统料率
//                    viewDto.getRateList().removeIf(rate -> rate.getPassRateCode().equals(CommonRate.SYSTEM.getCode()));
//                    for (int i = 0; i < viewDto.getRateList().size(); i++) {
//                        PurchaseDetailRateViewDto tmpRate = viewDto.getRateList().get(i);
//                        PurchaseDetailRate updateRate = new PurchaseDetailRate();
//                        updateRate.setId(tmpRate.getId());
//                        updateRate.setSingleQuantity(computeQuantity(tmpRate.getPassRate(), viewDto.getWastage(), viewDto.getFinishQuantity(), viewDto.getDeductStockQuantity()));
//                        if (i > 0) {
//                            updateRate.setDifferent(updateRate.getSingleQuantity().subtract(lastOrderNum));
//                        } else {
//                            updateRate.setDifferent(new BigDecimal(0));
//                        }
//                        lastOrderNum = updateRate.getSingleQuantity();
//                        updateList.add(updateRate);
//                    }
//
//                }
//            }
//        }
        if (CollUtil.isNotEmpty(updateList)) {
            purchaseDetailRateBiz.updateBatchById(updateList);
        }
        return true;
    }

    /**
     * 新）计算下单数方法
     *
     * @param queryDto    查询dto
     * @param viewDtoList 查看dto列表
     * @author lifuhao
     * @date 2024/09/11 20:16:51
     */
    private void newCalculateSingleQuantity(PurchaseOrderDetailQueryDto queryDto, List<PurchaseOrderDetailViewDto> viewDtoList, List<PurchaseDetailRate> updateList) {
        List<String> modelIdList = viewDtoList.stream().map(PurchaseOrderDetailViewDto::getModelId).distinct().toList();
        List<PurchaseDetailRate> purchaseDetailRateList = purchaseDetailRateBiz.queryList(PurchaseDetailRateQueryDto.builder().procurementOrderIdList(queryDto.getProcurementOrderIdList()).build());
        if (CollUtil.isEmpty(purchaseDetailRateList)) {
            throw new CheckedException("料率不存在");
        }
        // 1.获取当前款式的尺码信息
        List<String> modelSizeList = new ArrayList<>();
        List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelSizes)) {
            modelSizeList = modelSizes.stream().sorted(Comparator.comparing(ModelSize::getSort)).map(ModelSize::getDataSizeName).distinct().toList();
        }
        // 2.获取订单详情尺码对应的数量
        Map<String, List<OrderDetails>> orderDetailsMap = new HashMap<>();
        Map<String, List<Order>> orderMap = new HashMap<>();
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().procurementOrderIdList(queryDto.getProcurementOrderIdList()).build());
        if (CollUtil.isNotEmpty(orders)) {
            orderMap = orders.stream().collect(Collectors.groupingBy(Order::getProcurementOrderId));
            List<String> orderIdList = orders.stream().map(Order::getId).distinct().toList();
            List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());
            if (CollUtil.isNotEmpty(orderDetails)) {
                orderDetailsMap = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getOrderId));
            }
        }

        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (PurchaseOrderDetailViewDto viewDto : viewDtoList) {
                Map<String, List<OrderDetails>> orderDetailsMaps = new HashMap<>();
                if (orderMap.containsKey(viewDto.getProcurementOrderId())) {
                    List<Order> order = orderMap.get(viewDto.getProcurementOrderId());
                    List<OrderDetails> orderDetails = orderDetailsMap.get(order.get(0).getId());
                    // 3.根据货号+尺码分组
                    orderDetailsMaps = orderDetails.stream().collect(Collectors.groupingBy(i -> i.getArticleNo() + "-" + i.getMeasures()));
                }

                if (CollUtil.isNotEmpty(viewDto.getRateList())) {
                    if (handleData(updateList, viewDto, modelSizeList, orderDetailsMaps)) {
                        return;
                    }
                }
            }
        }
    }

    private boolean handleData(List<PurchaseDetailRate> updateList, PurchaseOrderDetailViewDto viewDto, List<String> modelSizeList, Map<String, List<OrderDetails>> orderDetailsMaps) {
        BigDecimal lastOrderNum = new BigDecimal(0);
        //需要过滤系统料率
        viewDto.getRateList().removeIf(rate -> rate.getPassRateCode().equals(CommonRate.SYSTEM.getCode()));
        for (int i = 0; i < viewDto.getRateList().size(); i++) {
            PurchaseDetailRateViewDto tmpRate = viewDto.getRateList().get(i);
            PurchaseDetailRate updateRate = new PurchaseDetailRate();
            updateRate.setId(tmpRate.getId());
            // 4.存在尺码范围，下单数 = (则按照尺码范围获取对应的数量合计*尺码料率*损耗)合计 - 库存数量
            if (tmpRate.getSizeRange() != null && tmpRate.getPassRateMontage() != null) {
                if (handleSizeData(viewDto, modelSizeList, orderDetailsMaps, tmpRate, updateRate)) {
                    return true;
                }
            } else {
                // 5.不存在尺码范围 原有计算逻辑不变
                updateRate.setSingleQuantity(computeQuantity(tmpRate.getPassRate(), viewDto.getWastage(), viewDto.getFinishQuantity(), viewDto.getDeductStockQuantity()));
            }
            if (i > 0) {
                updateRate.setDifferent(updateRate.getSingleQuantity().subtract(lastOrderNum));
            } else {
                updateRate.setDifferent(new BigDecimal(0));
            }
            lastOrderNum = updateRate.getSingleQuantity();
            updateList.add(updateRate);
        }
        return false;
    }

    private static boolean handleSizeData(PurchaseOrderDetailViewDto viewDto, List<String> modelSizeList, Map<String, List<OrderDetails>> orderDetailsMaps, PurchaseDetailRateViewDto tmpRate, PurchaseDetailRate updateRate) {
        // tmpRate.getSizeRange()  XL-3XL,XS-L,4XL-5XL
        String[] rateArr = tmpRate.getSizeRange().split(",");
        // tmpRate.getPassRateMontage() 0.1,0.11,0.12
        String[] paasRateArr = tmpRate.getPassRateMontage().split(",");
        if (rateArr.length != paasRateArr.length) {
            return true;
        }
        // 合计尺码范围数量
        BigDecimal singleQuantity = new BigDecimal(0);

        for (int i1 = 0; i1 < rateArr.length; i1++) {
            String[] parts = rateArr[i1].split("-");
            if (CollUtil.isEmpty(modelSizeList)) {
                return true;
            }
            int startIndex = modelSizeList.indexOf(parts[0].toUpperCase());
            int endIndex = modelSizeList.indexOf(parts[1].toUpperCase());
            // 根据款式尺码遍历获取尺码范围内的尺码  XL-3XL 得到  XL,XL,3XL
            List<String> sizesInRange = new ArrayList<>();
            if (startIndex != -1 && endIndex != -1 && startIndex <= endIndex) {
                for (int j = startIndex; j <= endIndex; j++) {
                    sizesInRange.add(modelSizeList.get(j));
                }
            }
            Long numberAll = 0L;
            for (String measure : sizesInRange) {
                String measureKey = viewDto.getArticleNo() + "-" + measure;
                if (orderDetailsMaps.containsKey(measureKey)) {
                    List<OrderDetails> orderDetails = orderDetailsMaps.get(measureKey);
                    numberAll += orderDetails.get(0).getNumber();
                }
            }
            if (numberAll == null || paasRateArr[i1] == null || viewDto.getWastage() == null) {

            } else {
                BigDecimal quantity = new BigDecimal(paasRateArr[i1]).multiply(BigDecimal.valueOf(numberAll)).multiply(viewDto.getWastage());
                singleQuantity = singleQuantity.add(quantity);
            }
        }
        updateRate.setSingleQuantity(singleQuantity.subtract(BigDecimal.valueOf(viewDto.getDeductStockQuantity())));
        return false;
    }

    /**
     * 提交申请
     *
     * @param param 参数
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean submitApply(String param) {
        //1. 解析参数
        List<PurchaseDetailRate> resolveRate = resolveParam(param);
        if (CollUtil.isEmpty(resolveRate)) {
            return true;
        }

        List<String> detailIdList = resolveRate.stream().map(PurchaseDetailRate::getPurchaseDetailId).distinct().toList();
        if (CollUtil.isEmpty(detailIdList)) {
            return false;
        }
        List<PurchaseOrderDetail> purchaseOrderDetails = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder().idList(detailIdList).build());

        // 1.料率更新
        updateDetailRate(detailIdList, resolveRate);

        // 2. 下单数, 下单料率回填
        updatePurchaseOrderDetailQuantity(resolveRate, purchaseOrderDetails);


        //3. 生成申请任务
        addAndUpdatePurchaseRequest(purchaseOrderDetails);


        return true;
    }

    private void addAndUpdatePurchaseRequest(List<PurchaseOrderDetail> purchaseOrderDetails) {
        Map<String, ProcurementOrder> procurementOrderMap = new HashMap<>();
        List<String> procurementOrderIdList = purchaseOrderDetails
                .stream().map(PurchaseOrderDetail::getProcurementOrderId).distinct().collect(Collectors.toList());

        List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(procurementOrderIdList).build());
        if (CollUtil.isNotEmpty(procurementOrders)) {
            procurementOrderMap = procurementOrders.stream().collect(Collectors.toMap(ProcurementOrder::getId, Function.identity()));
        }

        List<PurchaseRequestAddDto> purchaseRequestAddDtos = new ArrayList<>();
        List<PurchaseOrderDetail> purchaseOrderDetailAddList = new ArrayList<>();
        // 根据款式+货号+供应商+采购销售订单主键进行分组
        Map<String, List<PurchaseOrderDetail>> purchaseOrderDetailMap = purchaseOrderDetails
                .stream()
                .collect(Collectors.groupingBy(purchaseOrderDetail -> purchaseOrderDetail.getModelId() + "-" + purchaseOrderDetail.getArticleNo() + "-" + purchaseOrderDetail.getMaterialsFactory() + "-" + purchaseOrderDetail.getProcurementOrderId()));
        Map<String, ProcurementOrder> finalPorModelCodeMap = procurementOrderMap;

        Set<String> procurementOrderIds = new HashSet<>();
        List<PurchaseRequest> purchaseRequestUpdateList = new ArrayList<>();
        Set<String> requestNumberList = new HashSet<>();
        Set<String> modelCodeList = new HashSet<>();
        if (CollUtil.isNotEmpty(purchaseOrderDetailMap)) {
            purchaseOrderDetailMap.forEach((key, value) -> {


                ProcurementOrder procurementOrder = finalPorModelCodeMap.get(value.get(0).getProcurementOrderId());
                if (CollUtil.isNotEmpty(value)) {
                    PurchaseOrderDetail orderDetail = value.get(0);

                    // 判断是否是二次提交
                    List<PurchaseRequest> purchaseRequests = purchaseRequestBiz.queryList(PurchaseRequestQueryDto.builder()
                            .procurementOrderId(orderDetail.getProcurementOrderId())
                            .modelId(orderDetail.getModelId())
                            .articleNo(orderDetail.getArticleNo())
                            .materialsFactory(orderDetail.getMaterialsFactory())
                            .build());

                    if (CollUtil.isNotEmpty(purchaseRequests)) {
                        // 二次提交，更新申请单状态
                        for (PurchaseRequest purchaseRequest : purchaseRequests) {
                            if (purchaseRequest.getRequestStatus().equals(RequestStatusEnum.REJECT.getCode())) {
                                purchaseRequest.setRequestStatus(RequestStatusEnum.PENDING_APPROVAL.getCode());
                                purchaseRequest.setBtnsStatus(RequestBtnsStatusEnum.YES_BUTTON.getCode());

                                // 被驳回的 再次提交申请才会 变更待采订单的状态为待审批   通过的只做料率相关的更新
                                procurementOrderIds.add(orderDetail.getProcurementOrderId());
                            }
                            purchaseRequest.setProcurementOrderId(orderDetail.getProcurementOrderId());
                            purchaseRequest.setModelId(orderDetail.getModelId());
                            purchaseRequest.setModelCode(orderDetail.getModelCode());
                            purchaseRequest.setQuarterDictionaryDetailName(procurementOrder.getQuarterDictionaryDetailName());
                            purchaseRequest.setQuarterDictionaryDetailCode(procurementOrder.getQuarterDictionaryDetailCode());
                            purchaseRequest.setStyleClassifyName(procurementOrder.getStyleClassifyName());
                            purchaseRequest.setArticleNo(orderDetail.getArticleNo());
                            purchaseRequest.setMaterialsFactory(orderDetail.getMaterialsFactory());
                            purchaseRequest.setApplicantName(orderDetail.getCreateName());
                            purchaseRequest.setApplicationTime(orderDetail.getCreateTime());
                            purchaseRequest.setSelectParam(purchaseRequest.getRequestNumber() + "_" + purchaseRequest.getModelCode() + "_" + purchaseRequest.getStyleClassifyName());
                        }
                        requestNumberList.addAll(purchaseRequests.stream().map(PurchaseRequest::getRequestNumber).distinct().toList());
                        modelCodeList.addAll(purchaseRequests.stream().map(PurchaseRequest::getModelCode).distinct().toList());
                        purchaseRequestUpdateList.addAll(purchaseRequests);
                    } else {
                        // 首次提交，生成申请单
                        PurchaseRequestAddDto purchaseRequestAddDto = new PurchaseRequestAddDto();
                        purchaseRequestAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                        purchaseRequestAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
                        purchaseRequestAddDto.setRequestNumber(getRequestNumber(CQ_CODE));
                        purchaseRequestAddDto.setProcurementOrderId(orderDetail.getProcurementOrderId());
                        purchaseRequestAddDto.setModelId(orderDetail.getModelId());
                        purchaseRequestAddDto.setModelCode(orderDetail.getModelCode());
                        purchaseRequestAddDto.setQuarterDictionaryDetailName(procurementOrder.getQuarterDictionaryDetailName());
                        purchaseRequestAddDto.setQuarterDictionaryDetailCode(procurementOrder.getQuarterDictionaryDetailCode());
                        purchaseRequestAddDto.setStyleClassifyName(procurementOrder.getStyleClassifyName());
                        purchaseRequestAddDto.setArticleNo(orderDetail.getArticleNo());
                        purchaseRequestAddDto.setMaterialsFactory(orderDetail.getMaterialsFactory());
                        purchaseRequestAddDto.setApplicantName(orderDetail.getCreateName());
                        purchaseRequestAddDto.setApplicationTime(orderDetail.getCreateTime());
                        purchaseRequestAddDto.setBtnsStatus(RequestBtnsStatusEnum.YES_BUTTON.getCode());
                        purchaseRequestAddDto.setRequestStatus(RequestStatusEnum.PENDING_APPROVAL.getCode());
                        purchaseRequestAddDto.setSelectParam(purchaseRequestAddDto.getRequestNumber() + "_" + purchaseRequestAddDto.getModelCode() + "_" + purchaseRequestAddDto.getStyleClassifyName());
                        purchaseRequestAddDtos.add(purchaseRequestAddDto);

                        //5. 采购申请主键和申请单号回填
                        value.forEach(purchaseOrderDetail -> {
                            purchaseOrderDetail.setRequestNumber(purchaseRequestAddDto.getRequestNumber());
                            purchaseOrderDetail.setRequestOrderId(purchaseRequestAddDto.getId());
                            purchaseOrderDetailAddList.add(purchaseOrderDetail);
                        });
                        requestNumberList.add(purchaseRequestAddDto.getRequestNumber());
                        modelCodeList.add(purchaseRequestAddDto.getModelCode());
                        procurementOrderIds.add(orderDetail.getProcurementOrderId());
                    }
                }
            });

        }
        if (CollUtil.isNotEmpty(procurementOrderIds)) {
            // 更新待采购订单状态
            procurementOrderBiz.update(new LambdaUpdateWrapper<ProcurementOrder>()
                    .set(ProcurementOrder::getApprovalStatus, ApprovalStatusEnum.PENDING_APPROVAL.getCode())
                    .in(ProcurementOrder::getId, procurementOrderIds));
        }


        if (CollUtil.isNotEmpty(purchaseRequestUpdateList)) {
            purchaseRequestBiz.updateBatchById(purchaseRequestUpdateList);
        }
        if (CollUtil.isNotEmpty(purchaseRequestAddDtos)) {
            purchaseRequestBiz.batchAdd(purchaseRequestAddDtos);
        }
        if (CollUtil.isNotEmpty(purchaseOrderDetailAddList)) {
            purchaseOrderDetailBiz.updateBatchById(purchaseOrderDetailAddList);
        }

        //记录LOG
        addOperationRecords(purchaseRequestUpdateList, purchaseRequestAddDtos);

        // 推送消息
        pushMessage(requestNumberList, modelCodeList);
    }

    private void pushMessage(Set<String> requestNumberList, Set<String> modelCodeList) {
        if (CollUtil.isNotEmpty(requestNumberList) || CollUtil.isNotEmpty(modelCodeList)) {
            // 钉钉,邮件消息通知
            //获取要通知得用户列表
            List<String> userIdList = new ArrayList<>();
            // 抄送采购经理
            List<BasicInfoConfigDto> basicInfoConfigDtos = dataBasicInfoConfigClient.queryListByParentCode(LoginHelper.getTenantId(), BasicInfoConfigCodeEnum.EMAILWORKNO.getCode());
            if (CollUtil.isNotEmpty(basicInfoConfigDtos)) {
                List<String> codeList = basicInfoConfigDtos.stream().filter(i -> StrUtil.isNotBlank(i.getCode())).map(BasicInfoConfigDto::getCode).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(codeList)) {
                    List<AccountUserViewDto> accountUserViewDtoList = accountUserClient.queryList(AccountUserQueryDto.builder().workNoList(codeList).build());
                    if (CollUtil.isNotEmpty(accountUserViewDtoList)) {
                        userIdList = accountUserViewDtoList.stream().map(AccountUserViewDto::getId).toList();
                    }
                }
            }
            //组装通知得文案以及通知消息
            MessageAddDto messageAddDto = new MessageAddDto();
            messageAddDto.setMsgType(MsgType.NOTICE.getCode());
            messageAddDto.setTopic("采购申请提交审核通知");
            messageAddDto.setContent("已收到款号为【" + StringUtils.join(modelCodeList, ",") + "】的采购申请，申请单号为【" + StringUtils.join(requestNumberList, ",") + "】，请及时审核。");
            messageAddDto.setChannelList(CollUtil.toList(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
            messageAddDto.setRecipientList(userIdList);
            messageClient.addMessage(messageAddDto);
        }
    }

    private void addOperationRecords(List<PurchaseRequest> purchaseRequestUpdateList, List<PurchaseRequestAddDto> purchaseRequestAddDtos) {
        List<OperationRecordsAddDto> logList = new ArrayList<>();
        if (CollUtil.isNotEmpty(purchaseRequestUpdateList)) {
            purchaseRequestUpdateList.stream().collect(Collectors.groupingBy(PurchaseRequest::getProcurementOrderId)).forEach((procurementOrderId, tmpList) -> {
                OperationRecordsAddDto addDto = new OperationRecordsAddDto();
                addDto.setProcurementOrderId(procurementOrderId);
                addDto.setNodeStatus(RecordsStatusEnum.INITIATOR.getCode());
                addDto.setRemark("采购申请单:" + tmpList.stream().map(PurchaseRequest::getRequestNumber).collect(Collectors.joining(",")) + " 提交审核");
                logList.add(addDto);
            });
        }
        if (CollUtil.isNotEmpty(purchaseRequestAddDtos)) {
            purchaseRequestAddDtos.stream().collect(Collectors.groupingBy(PurchaseRequestAddDto::getProcurementOrderId)).forEach((procurementOrderId, tmpList) -> {
                OperationRecordsAddDto addDto = new OperationRecordsAddDto();
                addDto.setProcurementOrderId(procurementOrderId);
                addDto.setNodeStatus(RecordsStatusEnum.INITIATOR.getCode());
                addDto.setRemark("生成采购申请单:" + tmpList.stream().map(PurchaseRequestAddDto::getRequestNumber).collect(Collectors.joining(",")) + " 提交审核");
                logList.add(addDto);
            });
        }
        operationRecordsBiz.batchAdd(logList);
    }

    private void updatePurchaseOrderDetailQuantity(List<PurchaseDetailRate> resolveRate, List<PurchaseOrderDetail> purchaseOrderDetails) {
        List<PurchaseOrderDetail> purchaseOrderDetailUpdateList = new ArrayList<>();
        Map<String, PurchaseDetailRate> purchaseDetailRateMap = resolveRate
                .stream()
                .filter(i -> i.getChooseFlag().equals(1))
                .collect(Collectors.toMap(PurchaseDetailRate::getPurchaseDetailId, Function.identity()));

        List<String> errorMsg = new ArrayList<>();
        if (CollUtil.isNotEmpty(purchaseOrderDetails)) {
            handleData(purchaseOrderDetails, purchaseDetailRateMap, errorMsg, purchaseOrderDetailUpdateList);
        }
        purchaseOrderDetailBiz.updateBatchById(purchaseOrderDetailUpdateList.stream().filter(i -> StrUtil.isNotBlank(i.getId())).toList());
    }

    private void updateDetailRate(List<String> detailIdList, List<PurchaseDetailRate> resolveRate) {
        Map<String, PurchaseDetailRate> selectRateMap = null;
        if (CollUtil.isNotEmpty(detailIdList)) {
            List<PurchaseDetailRate> selectRateList = purchaseDetailRateBiz.queryList(PurchaseDetailRateQueryDto.builder().purchaseDetailIdList(detailIdList).build());
            if (CollUtil.isNotEmpty(selectRateList)) {
                selectRateMap = selectRateList.stream().collect(Collectors.toMap(i -> i.getPurchaseDetailId() + "-" + i.getPassRateCode(), Function.identity()));
            }
        }
        //2. 解析料率列表对id进行回填并更新所有的选择状态
        if (CollUtil.isNotEmpty(selectRateMap)) {
            for (PurchaseDetailRate purchaseDetailRate : resolveRate) {
                PurchaseDetailRate tmpRate = selectRateMap.get(purchaseDetailRate.getPurchaseDetailId() + "-" + purchaseDetailRate.getPassRateCode());
                if (tmpRate != null) {
                    purchaseDetailRate.setId(tmpRate.getId());
                }
            }
            purchaseDetailRateBiz.updateBatchById(resolveRate.stream().filter(i -> StrUtil.isNotBlank(i.getId())).toList());
        }
    }

    private static void handleData(List<PurchaseOrderDetail> purchaseOrderDetails, Map<String, PurchaseDetailRate> purchaseDetailRateMap, List<String> errorMsg, List<PurchaseOrderDetail> purchaseOrderDetailUpdateList) {
        //如果没有匹配到下单数的数据不能忽略，要统计出来进行报错。
        for (PurchaseOrderDetail purchaseOrderDetail : purchaseOrderDetails) {
            if (!purchaseDetailRateMap.containsKey(purchaseOrderDetail.getId())) {
                errorMsg.add("货号:" + purchaseOrderDetail.getArticleNo() + " 行号:" + purchaseOrderDetail.getRowNo());
            }
        }
        if (CollUtil.isNotEmpty(errorMsg)) {
            throw new CheckedException(String.join(",", errorMsg) + " 没有选择下单数。");
        }

        for (PurchaseOrderDetail purchaseOrderDetail : purchaseOrderDetails) {
            PurchaseDetailRate purchaseDetailRate = purchaseDetailRateMap.get(purchaseOrderDetail.getId());
            purchaseOrderDetail.setOrderConverNumber(purchaseDetailRate.getSingleQuantity());
            purchaseOrderDetail.setOrderConverRate(purchaseDetailRate.getPassRate());
            purchaseOrderDetail.setRejectFlag(0);
            purchaseOrderDetailUpdateList.add(purchaseOrderDetail);
        }
    }


    /**
     * 查询采购订单详细信息页面
     *
     * @param queryPurchaseOrderDetailDto 查询采购订单详细信息dto
     * @return {@link PageInfo }<{@link PurchaseOrderDetailViewDto }>
     * @author lifuhao
     * @date 2024/05/21 16:45:44
     */
    @Override
    public PageInfo<PurchaseOrderDetailViewDto> queryPurchaseOrderDetailPage(PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto) {

        // 封装查询条件
        if (encapsulateQueryConditions(queryPurchaseOrderDetailDto)) {
            return null;
        }

        PageInfo<PurchaseOrderDetailViewDto> purchaseOrderDetailViewDtoPageInfo = purchaseOrderDetailBiz
                .queryPurchaseOrderDetailPage(queryPurchaseOrderDetailDto);

        if (purchaseOrderDetailViewDtoPageInfo == null) {
            return null;
        }

        initListResult(purchaseOrderDetailViewDtoPageInfo.getList());

        return purchaseOrderDetailViewDtoPageInfo;
    }

    private boolean encapsulateQueryConditions(PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto) {
        //获取查询日期区间
        if (CollUtil.isNotEmpty(queryPurchaseOrderDetailDto.getSendingTimeList())) {
            List<String> dayDates = queryPurchaseOrderDetailDto.getSendingTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0).toString()).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1).toString()).atStartOfDay();
            queryPurchaseOrderDetailDto.setStartPurchaseTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryPurchaseOrderDetailDto.setEndPurchaseTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }
        if (StrUtil.isNotBlank(queryPurchaseOrderDetailDto.getStyleClassifyName()) ||
                CollUtil.isNotEmpty(queryPurchaseOrderDetailDto.getStageDictionaryDetailCodeList()) ||
                CollUtil.isNotEmpty(queryPurchaseOrderDetailDto.getBrandIdList()) ||
                StrUtil.isNotBlank(queryPurchaseOrderDetailDto.getQuarterDictionaryDetailCode())) {
            ProcurementOrderQueryDto procurementOrderQueryDto = new ProcurementOrderQueryDto();
            procurementOrderQueryDto.setStyleClassifyName(queryPurchaseOrderDetailDto.getStyleClassifyName());
            procurementOrderQueryDto.setStageList(queryPurchaseOrderDetailDto.getStageDictionaryDetailCodeList());
            procurementOrderQueryDto.setBrandIdList(queryPurchaseOrderDetailDto.getBrandIdList());
            procurementOrderQueryDto.setQuarterDictionaryDetailCode(queryPurchaseOrderDetailDto.getQuarterDictionaryDetailCode());
            List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(procurementOrderQueryDto);
            if (CollUtil.isEmpty(procurementOrders)) {
                return true;
            }
            List<String> idList = procurementOrders.stream().map(ProcurementOrder::getId).distinct().collect(Collectors.toList());
            queryPurchaseOrderDetailDto.setProcurementOrderIdList(idList);
        }
        return false;
    }

    /**
     * 查询供应商采购订单信息 根据当前账户的供应商限制查询
     *
     * @param queryPurchaseOrderDetailDto 查询采购订单详细信息dto
     * @return {@link PageInfo }<{@link PurchaseOrderDetailViewDto }>
     * @author lifuhao
     * @date 2024/06/14 15:35:45
     */
    @Override
    public PageInfo<PurchaseOrderDetailViewDto> queryOutPurchaseOrderDetailPage(PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto) {
        queryPurchaseOrderDetailDto.setOutOrderInfoFlag(Boolean.TRUE);
        List<DataCustomerViewDto> dataCustomerViewDtos = dataCustomerClient.queryList(DataCustomerQueryDto.builder().relatedAccounts(LoginHelper.getUserId()).build());

        // 供应商简称列表
        List<String> simpleNameList = dataCustomerViewDtos.stream().map(DataCustomerViewDto::getSimpleName).distinct().collect(Collectors.toList());

        if (CollUtil.isEmpty(simpleNameList)) {
            return null;
        }

        // 季度查询
        if (StrUtil.isNotBlank(queryPurchaseOrderDetailDto.getQuarterDictionaryDetailCode())
                || CollUtil.isNotEmpty(queryPurchaseOrderDetailDto.getBrandIdList())) {
            List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder()
                    .quarterDictionaryDetailCode(queryPurchaseOrderDetailDto.getQuarterDictionaryDetailCode())
                    .brandIdList(queryPurchaseOrderDetailDto.getBrandIdList()).build());
            if (CollUtil.isEmpty(procurementOrders)) {
                return null;
            }
            if (CollUtil.isNotEmpty(procurementOrders)) {
                List<String> procurementOrderIdList = procurementOrders.stream().map(ProcurementOrder::getId).distinct().toList();
                if (CollUtil.isNotEmpty(procurementOrderIdList)) {
                    queryPurchaseOrderDetailDto.setProcurementOrderIdList(procurementOrderIdList);
                }
            }
        }

        PageInfo<PurchaseOrderDetailViewDto> purchaseOrderDetailViewDtoPageInfo = purchaseOrderDetailBiz
                .queryPurchaseOrderDetailPage(queryPurchaseOrderDetailDto.setMaterialsFactoryList(simpleNameList));

        if (purchaseOrderDetailViewDtoPageInfo == null) {
            return null;
        }

        initListResult(purchaseOrderDetailViewDtoPageInfo.getList());

        return purchaseOrderDetailViewDtoPageInfo;
    }

    /**
     * 同步面料价格
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/01 14:51:38
     */
    @Override
    public Boolean syncFabricPrice(PurchaseOrderDetailAddDto addDto) {

        //返回
        AtomicBoolean returnBoolean = new AtomicBoolean(Boolean.FALSE);

        if (CollUtil.isEmpty(addDto.getProcurementOrderIdList())) {
            return returnBoolean.get();
        }
        //获取所有的待采订单的主表信息
        List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(addDto.getProcurementOrderIdList()).build());
        if (CollUtil.isNotEmpty(procurementOrders)) {

            //获取所有详情表的
            List<PurchaseOrderDetail> existDetailList = purchaseOrderDetailBiz.queryList(PurchaseOrderDetailQueryDto.builder().procurementOrderIdList(addDto.getProcurementOrderIdList()).build());
            Map<String, List<PurchaseOrderDetail>> orderArticleMap;
            if (CollUtil.isNotEmpty(existDetailList)) {
                orderArticleMap = existDetailList.stream().collect(Collectors.groupingBy(i -> i.getMaterialsFactory() + "-" + i.getMaterialName() + "-" + i.getUsePart()));
            } else {
                throw new ServiceException("请先同步面料信息后再操作更新单价");
            }
            //品牌键值对
            Map<String, DataBrandViewDto> brandMap = getBrandMap(procurementOrders);
            List<PurchaseOrderDetail> updatePurchaseOrderDetailList = new ArrayList<>();
            Map<String, DataBrandViewDto> finalBrandMap = brandMap;
            procurementOrders.stream().collect(Collectors.groupingBy(ProcurementOrder::getModelId)).forEach((modelId, tmpProcurementOrderList) -> {
                //同步面料信息
                List<ThirdEScmFabricDto> fabricInfo;
                String escmBrandName = "";
                if (CollUtil.isNotEmpty(finalBrandMap)) {
                    DataBrandViewDto dataBrandViewDto = finalBrandMap.get(tmpProcurementOrderList.get(0).getBrandId());
                    if (dataBrandViewDto != null) {
                        escmBrandName = dataBrandViewDto.getEscmBrandName();
                    }
                }
                if (StrUtil.isBlank(escmBrandName)) {
                    throw new CheckedException("品牌名称匹配失败");
                }
                fabricInfo = eScmClient.getFabricInfo(ThirdEScmQueryMaterialDto.builder()
                        .brand(escmBrandName)
                        .Stage(tmpProcurementOrderList.get(0).getStageDictionaryDetailName())
                        .Season(tmpProcurementOrderList.get(0).getQuarterDictionaryDetailName())
                        .build());
                //筛选只有面料信息
//                if (CollUtil.isNotEmpty(fabricInfo)) {
//                    fabricInfo = fabricInfo.stream().filter(i -> DefaultMaterialType.ML.getName().equals(i.getMaterialsType())).toList();
//                }
                Map<String, List<ThirdEScmFabricDto>> fabricInfoList = fabricInfo.stream().collect(Collectors.groupingBy(f -> f.getFabricFactory() + "-" + f.getFabricName() + "-" + f.getPartNo()));
                fabricInfoList.forEach((key, value) -> {
//                    // 只筛选存在的 去更新最新单价
//                    String tmpExistKey = tmpExistFabric.getFabricFactory() + "-" + tmpExistFabric.getFabricName() + "-" + tmpExistFabric.getPartNo();
                    if (orderArticleMap.containsKey(key)) {
                        List<PurchaseOrderDetail> purchaseOrderDetailList = orderArticleMap.get(key);
                        for (PurchaseOrderDetail purchaseOrderDetail : purchaseOrderDetailList) {
                            if (StrUtil.isNotBlank(value.get(0).getPrice())) {
                                purchaseOrderDetail.setPrice(new BigDecimal(value.get(0).getPrice()));
                            } else {
                                purchaseOrderDetail.setPrice(new BigDecimal(0));
                            }
                        }
                        boolean addAll = updatePurchaseOrderDetailList.addAll(purchaseOrderDetailList);
                        returnBoolean.set(addAll);
                    }
                });
            });

            // 更新采购订单详情
            if (CollUtil.isNotEmpty(updatePurchaseOrderDetailList)) {
                boolean updated = purchaseOrderDetailBiz.updateBatchById(updatePurchaseOrderDetailList);
                returnBoolean.set(updated);

            }
        }

        return returnBoolean.get();
    }

    /**
     * 损耗更新导入
     *
     * @param file     文件
     * @param queryDto 查询dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/15 15:23:44
     */
    @Override
    public Boolean lossUpdateImport(MultipartFile file, PurchaseOrderDetailQueryDto queryDto) {

        if (CollUtil.isEmpty(queryDto.getProcurementOrderIdList())) {
            throw new CheckedException("数据集主键列表不能为空");
        }
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<PurchaseOrderDetailLossUpdateExportVo> lossUpdateExportVos = null;
        try {
            lossUpdateExportVos = ExcelImportUtil.importExcel(fileStream, PurchaseOrderDetailLossUpdateExportVo.class, params);
        } catch (Exception e) {
            log.error("更新损耗导入失败:" + e.getMessage());
            return false;
        }
        if (CollUtil.isEmpty(lossUpdateExportVos)) {
            return false;
        }
        for (PurchaseOrderDetailLossUpdateExportVo lossUpdateExportVo : lossUpdateExportVos) {
            if (StrUtil.isBlank(lossUpdateExportVo.getUsePart())) {
                lossUpdateExportVo.setUsePart("-");
            }
        }
        List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(queryDto.getProcurementOrderIdList()).build());
        Map<String, ProcurementOrder> procurementOrderMap = new HashMap<>();
        if (CollUtil.isNotEmpty(procurementOrders)) {
            procurementOrderMap = procurementOrders.stream().collect(Collectors.toMap(ProcurementOrder::getId, Function.identity()));
        }

        // 过滤 根据 供应商简称(为空用“*”代替)+物料编号+用法部位+货号+国家 分组
        Map<String, List<PurchaseOrderDetailLossUpdateExportVo>> lossUpdateExportVoMap = lossUpdateExportVos.stream().filter(i -> StrUtil.isNotBlank(i.getMaterialNo()) && StrUtil.isNotBlank(i.getArticleNo()))
                .collect(Collectors.groupingBy(i -> StrUtil.isBlank(i.getMaterialsFactory()) ? "*" : i.getMaterialsFactory() + "-" + i.getMaterialNo() + "-" + i.getUsePart() + "-" + i.getArticleNo() + "-" + i.getCountryName()));

        List<PurchaseOrderDetail> purchaseOrderDetailList = purchaseOrderDetailBiz.queryList(queryDto);

        for (PurchaseOrderDetail purchaseOrderDetail : purchaseOrderDetailList) {
            String countryName = "";
            if (procurementOrderMap.containsKey(purchaseOrderDetail.getProcurementOrderId())) {
                countryName = procurementOrderMap.get(purchaseOrderDetail.getProcurementOrderId()).getCountryName();
            }
            // 开始匹配
            String key = StrUtil.isBlank(purchaseOrderDetail.getMaterialsFactory()) ? "*" : purchaseOrderDetail.getMaterialsFactory() + "-" + purchaseOrderDetail.getMaterialNo() + "-" + purchaseOrderDetail.getUsePart() +
                    "-" + purchaseOrderDetail.getArticleNo() + "-" + countryName;
            if (lossUpdateExportVoMap.containsKey(key)) {
                List<PurchaseOrderDetailLossUpdateExportVo> lossUpdateExportVoList = lossUpdateExportVoMap.get(key);
                purchaseOrderDetail.setWastage(lossUpdateExportVoList.get(0).getWastage());
            }
        }
        purchaseOrderDetailBiz.updateBatchById(purchaseOrderDetailList);
        return Boolean.TRUE;
    }

    /**
     * 删除
     *
     * @param id 身份证件
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/15 16:41:05
     */
    @Override
    public Boolean delete(String id) {
        // 验证是否已经下发审批  已下发审批不允许删除
        PurchaseOrderDetail purchaseOrderDetail = purchaseOrderDetailBiz.queryById(id);
        List<PurchaseRequest> purchaseRequests = purchaseRequestBiz.queryList(PurchaseRequestQueryDto.builder().eqProcurementOrderId(purchaseOrderDetail.getProcurementOrderId()).build());
        if (CollUtil.isNotEmpty(purchaseRequests)) {
            throw new ServiceException("该采购订单已经下发审批，不允许删除");
        }
        // 删除物料明细
        purchaseOrderDetailBiz.remove(new QueryWrapper<PurchaseOrderDetail>().lambda().eq(PurchaseOrderDetail::getId, purchaseOrderDetail.getId()));
        // 删除采购订单详情料率表
        purchaseDetailRateBiz.remove(new QueryWrapper<PurchaseDetailRate>().lambda().eq(PurchaseDetailRate::getPurchaseDetailId, purchaseOrderDetail.getId()));

        return Boolean.TRUE;
    }

    /**
     * 更新损耗
     *
     * @param purchaseOrderDetailQueryDto 采购订单明细查询dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/15 19:12:33
     */
    @Override
    public Boolean updateLoss(PurchaseOrderDetailQueryDto purchaseOrderDetailQueryDto) {
        if (CollUtil.isEmpty(purchaseOrderDetailQueryDto.getProcurementOrderIdList())) {
            return Boolean.FALSE;
        }

        // 采购货号键值对
        List<ProcurementArticle> procurementArticles = procurementArticleBiz.queryList(ProcurementArticleQueryDto.builder()
                .procurementOrderIdList(purchaseOrderDetailQueryDto.getProcurementOrderIdList()).build());
        Map<String, List<ProcurementArticle>> procurementArticleMap = new HashMap<>();
        if (CollUtil.isNotEmpty(procurementArticles)) {
            procurementArticleMap = procurementArticles.stream().collect(Collectors.groupingBy(ProcurementArticle::getArticleNo));
        }

        // 采购订单明细键值对
        Map<String, List<PurchaseOrderDetail>> purchaseOrderDetailMap = new HashMap<>();
        List<PurchaseOrderDetail> purchaseOrderDetailList = purchaseOrderDetailBiz.queryList(purchaseOrderDetailQueryDto);
        if (CollUtil.isNotEmpty(purchaseOrderDetailList)) {
            purchaseOrderDetailMap = purchaseOrderDetailList.stream().collect(Collectors.groupingBy(PurchaseOrderDetail::getProcurementOrderId));
        }

        List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder()
                .idList(purchaseOrderDetailQueryDto.getProcurementOrderIdList()).build());

        for (ProcurementOrder procurementOrder : procurementOrders) {
            //损耗键值对  要加品牌
            List<LossesRuleViewDto> ruleList = lossesRuleService.queryList(LossesRuleQueryDto.builder().status(Boolean.TRUE)
                    .brandId(procurementOrder.getBrandId()).delFlag(Boolean.FALSE).build());
            Map<String, List<LossViewDto>> ruleMap = new HashMap<>();
            if (CollUtil.isNotEmpty(ruleList)) {
                ruleMap = ruleList.stream().collect(Collectors.toMap(LossesRuleViewDto::getFabricType, LossesRuleViewDto::getLossViewDtos));
            }
            if (purchaseOrderDetailMap.containsKey(procurementOrder.getId())) {
                List<PurchaseOrderDetail> purchaseOrderDetails = purchaseOrderDetailMap.get(procurementOrder.getId());
                for (PurchaseOrderDetail purchaseOrderDetail : purchaseOrderDetails) {

                    List<ProcurementArticle> procurementArticleList = new ArrayList<>();
                    if (procurementArticleMap.containsKey(purchaseOrderDetail.getArticleNo())) {
                        procurementArticleList = procurementArticleMap.get(purchaseOrderDetail.getArticleNo());
                    }

                    // 确定针织梭织
                    String fabricType = getFabricType(purchaseOrderDetail);

                    //设置面料损耗
                    if (CollUtil.isNotEmpty(ruleMap) && StrUtil.isNotBlank(fabricType)) {
                        // 先匹配用法部位为“机绗棉"，"捆" 的损耗维护信息
                        List<LossViewDto> tmpLossList = getLossList(purchaseOrderDetail, ruleMap, fabricType);
                        if (CollUtil.isNotEmpty(tmpLossList)) {
                            List<LossViewDto> compareLoss = tmpLossList.stream().sorted(Comparator.comparingInt(LossViewDto::getOrderQuantityGt).reversed()).toList();
                            for (LossViewDto loss : compareLoss) {
                                if (procurementArticleList.get(0).getAccurateQuantity().compareTo(Long.valueOf(loss.getOrderQuantityGt())) > 0) {
                                    purchaseOrderDetail.setWastage(loss.getLossValue());
                                    break;
                                }
                            }
                        }
                    }

                }
            }
        }
        purchaseOrderDetailBiz.updateBatchById(purchaseOrderDetailList);
        return Boolean.TRUE;
    }

    private static List<LossViewDto> getLossList(PurchaseOrderDetail purchaseOrderDetail, Map<String, List<LossViewDto>> ruleMap, String fabricType) {
        List<LossViewDto> tmpLossList = new ArrayList<>();
        if (StrUtil.isNotBlank(purchaseOrderDetail.getUsePart())) {
            if (purchaseOrderDetail.getUsePart().contains(FabricType.XJ03.getName()) && ruleMap.containsKey(FabricType.XJ03.getCode())) {
                tmpLossList = ruleMap.get(FabricType.XJ03.getCode());
            } else if (purchaseOrderDetail.getUsePart().contains(FabricType.XJ04.getName()) && ruleMap.containsKey(FabricType.XJ04.getCode())) {
                tmpLossList = ruleMap.get(FabricType.XJ04.getCode());
            }
        }
        if (CollUtil.isEmpty(tmpLossList)) {
            tmpLossList = ruleMap.get(fabricType);
        }
        return tmpLossList;
    }

    //确定针织梭织
    private static String getFabricType(PurchaseOrderDetail purchaseOrderDetail) {
        String fabricType = getFabricType(purchaseOrderDetail.getMaterialType());
        return fabricType;
    }

    /**
     * 更新料率
     *
     * @param param 对象节点
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/18 10:22:26
     */
    @Override
    public Boolean updatePurchaseRate(String param) {
        List<PurchaseOrderDetail> updatePurchaseOrderDetailList = new ArrayList<>();
        List<PurchaseDetailRate> updatePurchaseDetailRateList = new ArrayList<>();
        // 解析参数
        analyzeParameters(param, updatePurchaseOrderDetailList, updatePurchaseDetailRateList);

        // 修改提交
        if (CollUtil.isNotEmpty(updatePurchaseDetailRateList)) {
            purchaseDetailRateBiz.updateBatchById(updatePurchaseDetailRateList);
        }
        if (CollUtil.isNotEmpty(updatePurchaseOrderDetailList)) {
            purchaseOrderDetailBiz.updateBatchById(updatePurchaseOrderDetailList);
        }

        return Boolean.TRUE;
    }

    @Override
    public Boolean dynamicHeaderImport(MultipartFile file, PurchaseOrderDetailQueryDto queryDto) {
        List<LinkedHashMap<String, Object>> importMapList = getImportMapList(file);
        if (CollUtil.isEmpty(importMapList)) {
            return false;
        }

        Map<String, String> wastageMap = new HashMap<>();
        Map<String, Map<String, String>> updateRateMap = getUpdateRateMap(importMapList, wastageMap);

        List<PurchaseOrderDetail> purchaseOrderDetailList = purchaseOrderDetailBiz.queryList(queryDto);
        Map<String, List<PurchaseDetailRate>> purchaseDetailRateMap = getDetailRateMap(purchaseOrderDetailList);

        List<PurchaseOrderDetail> updatePurchaseOrderDetailList = new ArrayList<>();
        List<PurchaseDetailRate> updatePurchaseDetailRateList = new ArrayList<>();
        for (PurchaseOrderDetail purchaseOrderDetail : purchaseOrderDetailList) {

            String updateKey = purchaseOrderDetail.getMaterialsFactory() + "-" + purchaseOrderDetail.getMaterialNo() + "-" + purchaseOrderDetail.getUsePart() + "-" + purchaseOrderDetail.getArticleNo() + "-" + purchaseOrderDetail.getPartCode();
            if (wastageMap.containsKey(updateKey)) {
                purchaseOrderDetail.setWastage(new BigDecimal(wastageMap.get(updateKey)));
                updatePurchaseOrderDetailList.add(purchaseOrderDetail);
            }
            if (updateRateMap.containsKey(updateKey)) {
                List<PurchaseDetailRate> purchaseDetailRateList = purchaseDetailRateMap.get(purchaseOrderDetail.getId());
                Map<String, String> rateMap = updateRateMap.get(updateKey);
                for (String rateName : rateMap.keySet()) {
                    if (rateName.contains("料率(系统)")) {
                        PurchaseDetailRate purchaseDetailRate = purchaseDetailRateList.stream().filter(i -> "料率(系统)".equals(i.getPassRateName())).collect(Collectors.toList()).stream().findFirst().orElse(null);
                        if (purchaseDetailRate != null) {
                            PurchaseDetailRate newPurchaseDetailRate = new PurchaseDetailRate();
                            newPurchaseDetailRate.setPassRate(new BigDecimal(rateMap.get(rateName)));
                            newPurchaseDetailRate.setId(purchaseDetailRate.getId());
                            updatePurchaseDetailRateList.add(newPurchaseDetailRate);
                        }
                    } else {
                        int startIndex = rateName.indexOf('(');
                        int endIndex = rateName.indexOf(')');
                        if (startIndex != -1 && endIndex != -1 && startIndex < endIndex) {
                            String passRateName = rateName.substring(startIndex + 1, endIndex);
                            PurchaseDetailRate purchaseDetailRate = purchaseDetailRateList.stream().filter(i -> passRateName.equals(i.getPassRateName())).collect(Collectors.toList()).stream().findFirst().orElse(null);
                            if (purchaseDetailRate != null) {
                                PurchaseDetailRate newPurchaseDetailRate = new PurchaseDetailRate();
                                newPurchaseDetailRate.setPassRate(new BigDecimal(rateMap.get(rateName)));
                                newPurchaseDetailRate.setId(purchaseDetailRate.getId());
                                updatePurchaseDetailRateList.add(newPurchaseDetailRate);
                            }
                        }
                    }
                }
            }
        }

        if (CollUtil.isNotEmpty(updatePurchaseOrderDetailList)) {
            purchaseOrderDetailBiz.updateBatchById(updatePurchaseOrderDetailList);
        }
        if (CollUtil.isNotEmpty(updatePurchaseDetailRateList)) {
            purchaseDetailRateBiz.updateBatchById(updatePurchaseDetailRateList);
        }
        return true;
    }

    private Map<String, List<PurchaseDetailRate>> getDetailRateMap(List<PurchaseOrderDetail> purchaseOrderDetailList) {
        Map<String, List<PurchaseDetailRate>> purchaseDetailRateMap = new HashMap<>();
        if (CollUtil.isNotEmpty(purchaseOrderDetailList)) {
            List<String> purchaseDetailIdList = purchaseOrderDetailList.stream().map(PurchaseOrderDetail::getId).distinct().toList();
            List<PurchaseDetailRate> purchaseDetailRateList = purchaseDetailRateBiz.queryList(PurchaseDetailRateQueryDto.builder().purchaseDetailIdList(purchaseDetailIdList).build());
            purchaseDetailRateMap = purchaseDetailRateList.stream().collect(Collectors.groupingBy(PurchaseDetailRate::getPurchaseDetailId));
        }
        return purchaseDetailRateMap;
    }

    private static Map<String, Map<String, String>> getUpdateRateMap(List<LinkedHashMap<String, Object>> importMapList, Map<String, String> wastageMap) {
        Map<String, Map<String, String>> updateRateMap = new HashMap<>();
        for (LinkedHashMap<String, Object> map : importMapList) {
            String materialsFactory = map.get("供应商简称").toString();
            String materialNo = map.get("物料编号").toString();
            String usePart = map.get("用法部位").toString();
            String articleNo = map.get("货号").toString();
            String partCode = map.get("部位代码").toString();
            String updateKey = materialsFactory + "-" + materialNo + "-" + usePart + "-" + articleNo + "-" + partCode;
            wastageMap.put(updateKey, map.get("损耗").toString());

            Map<String, String> passRateMap = new HashMap<>();
            map.keySet().stream().filter(key -> key.contains("料率")).forEach(key -> {
                if (map.get(key) != null) {
                    passRateMap.put(key, map.get(key).toString());
                }
            });
            updateRateMap.put(updateKey, passRateMap);
        }
        return updateRateMap;
    }

    private static List<LinkedHashMap<String, Object>> getImportMapList(MultipartFile file) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<Object> objectList = null;
        List<LinkedHashMap<String, Object>> importMapList = new ArrayList<>();
        try {
            importMapList = ExcelImportUtil.importExcel(fileStream, Map.class, params);
        } catch (Exception e) {
            throw new ServiceException("导入Excel出错");
        }
        return importMapList;
    }

    /**
     * 将采购订单详细信息同步到sap
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link String }>
     * @author lifuhao
     * @date 2025/05/09 17:05:18
     */
    @Override
    public RestResult<String> syncPurchaseOrderDetailToSap(PurchaseOrderDetailQueryDto queryVo) {
        SyncPurchaseToSapREsult result = getSyncPurchaseToSapREsult(queryVo);

        List<ThirdSapPurchaseOrderDto> thirdSapPurchaseOrderDtoList = new ArrayList<>();
        for (PurchaseOrderDetail purchaseOrderDetail : result.purchaseOrderDetails()) {
            //创建采购订单 回传SAP - 采购订单回传DTO
            ThirdSapPurchaseOrderDto thirdSapPurchaseOrderDto = getThirdSapPurchaseOrderDto(purchaseOrderDetail, result);
            thirdSapPurchaseOrderDtoList.add(thirdSapPurchaseOrderDto);
        }

        //获取sap信息：创建采购单推送SAP
        Map<String, ThirdSapPurchaseOrderRspDto> thirdMap = getStringThirdSapPurchaseOrderRspDtoMap(thirdSapPurchaseOrderDtoList);

        //入库回传SAP所需凭证字段EBELN,EBELP  这个时候要保存起来
        for (PurchaseOrderDetail purchaseOrderDetail : result.purchaseOrderDetails()) {
            if (thirdMap.containsKey(purchaseOrderDetail.getPurchaseOrderNumber())) {
                ThirdSapPurchaseOrderRspDto thirdSapPurchaseOrderRspDto = thirdMap.get(purchaseOrderDetail.getPurchaseOrderNumber());
                if (StrUtil.isNotBlank(thirdSapPurchaseOrderRspDto.getEbeln()) && StrUtil.isNotBlank(thirdSapPurchaseOrderRspDto.getEbelp())) {
                    purchaseOrderDetail.setEbelnEbelp(thirdSapPurchaseOrderRspDto.getEbeln() + "," + thirdSapPurchaseOrderRspDto.getEbelp());
                }
            }
        }
        if (CollUtil.isNotEmpty(thirdMap)) {
            purchaseOrderDetailBiz.updateBatchById(result.purchaseOrderDetails());
        }
        return RestResult.success("回传SAP成功");
    }

    /**
     * 创建采购订单 回传SAP - 采购订单回传DTO
     * @param purchaseOrderDetail
     * @param result
     * @return
     */
    private static ThirdSapPurchaseOrderDto getThirdSapPurchaseOrderDto(PurchaseOrderDetail purchaseOrderDetail, SyncPurchaseToSapREsult result) {
        DataCustomerViewDto dataCustomerViewDto = result.dataCustomerViewDtoMap().containsKey(purchaseOrderDetail.getMaterialsFactory()) ? result.dataCustomerViewDtoMap().get(purchaseOrderDetail.getMaterialsFactory()).get(0) : null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        ProcurementArticle procurementArticle = result.articleMap().getOrDefault(purchaseOrderDetail.getPurchaseOrderArticleId(), null);
        ProcurementOrder procurementOrder = result.procurementOrderMap().getOrDefault(purchaseOrderDetail.getProcurementOrderId(), null);

        DataMaterialViewDto dataMaterialViewDto = new DataMaterialViewDto();
        if (result.materialMap().containsKey(purchaseOrderDetail.getMaterialNo())) {
            List<DataMaterialViewDto> dataMaterialViewDtoList = result.materialMap().get(purchaseOrderDetail.getMaterialNo());
            if (CollUtil.isNotEmpty(dataMaterialViewDtoList)) {
                dataMaterialViewDto = dataMaterialViewDtoList.get(0);
            }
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
                .lifnr(dataCustomerViewDto != null ? dataCustomerViewDto.getCode() : "")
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

    /**
     * 获取sap信息：创建采购单推送SAP
     * @param thirdSapPurchaseOrderDtoList
     * @return
     */
    private Map<String, ThirdSapPurchaseOrderRspDto> getStringThirdSapPurchaseOrderRspDtoMap(List<ThirdSapPurchaseOrderDto> thirdSapPurchaseOrderDtoList) {
        List<ThirdSapPurchaseOrderRspDto> thirdSapPurchaseOrderRspDtos = thirdSapClient.pushSapPurchaseOrder(thirdSapPurchaseOrderDtoList);
        Map<String, ThirdSapPurchaseOrderRspDto> thirdMap = new HashMap<>();
        if (CollUtil.isNotEmpty(thirdSapPurchaseOrderRspDtos)) {
            List<ThirdSapPurchaseOrderRspDto> list = thirdSapPurchaseOrderRspDtos.stream().filter(i -> "S03".equals(i.getMsgType())).toList();
            if (CollUtil.isNotEmpty(list)) {
                throw new CheckedException("同步到SAP失败，失败原因:" + list.get(0).getMsgText());
            }
            thirdMap.putAll(thirdSapPurchaseOrderRspDtos.stream().filter(i -> StrUtil.isNotBlank(i.getMesEbeln())).collect(Collectors.toMap(ThirdSapPurchaseOrderRspDto::getMesEbeln, Function.identity())));
        }
        return thirdMap;
    }

    private SyncPurchaseToSapREsult getSyncPurchaseToSapREsult(PurchaseOrderDetailQueryDto queryVo) {
        if (CollUtil.isEmpty(queryVo.getIdList())) {
            throw new CheckedException("请选择需要同步的采购订单明细");
        }
        List<PurchaseOrderDetail> purchaseOrderDetails = purchaseOrderDetailBiz.queryList(queryVo);
        if (CollUtil.isEmpty(purchaseOrderDetails)) {
            throw new CheckedException("查询数据为空");
        }

        List<String> articleIdList = purchaseOrderDetails.stream().map(PurchaseOrderDetail::getPurchaseOrderArticleId).distinct().toList();
        Map<String, ProcurementArticle> articleMap = new HashMap<>();
        if (CollUtil.isNotEmpty(articleIdList)) {
            List<ProcurementArticle> procurementArticles = procurementArticleBiz.queryList(ProcurementArticleQueryDto.builder().idList(articleIdList).build());
            if (CollUtil.isNotEmpty(procurementArticles)) {
                articleMap = procurementArticles.stream().collect(Collectors.toMap(ProcurementArticle::getId, Function.identity()));
            }
        }
        Map<String, List<DataMaterialViewDto>> materialMap = new HashMap<>();
        List<String> escmCodeList = purchaseOrderDetails.stream().map(PurchaseOrderDetail::getMaterialNo).distinct().collect(Collectors.toList());
        if (CollUtil.isNotEmpty(escmCodeList)) {
            List<DataMaterialViewDto> dataMaterialViewDtos = dataMaterialClient.queryList(DataMaterialQueryDto.builder().escmCodeList(escmCodeList).bigCategoryName(MaterialType.ZF01.getName()).build());
            if (CollUtil.isNotEmpty(dataMaterialViewDtos)) {
                materialMap = dataMaterialViewDtos.stream().collect(Collectors.groupingBy(DataMaterialViewDto::getEscmCode));
            }
        }

        List<ProcurementOrder> procurementOrders = procurementOrderBiz.queryList(ProcurementOrderQueryDto.builder().idList(purchaseOrderDetails.stream().map(PurchaseOrderDetail::getProcurementOrderId).distinct().toList()).build());
        Map<String, ProcurementOrder> procurementOrderMap = new HashMap<>();
        if (CollUtil.isNotEmpty(procurementOrders)) {
            procurementOrderMap = procurementOrders.stream().collect(Collectors.toMap(ProcurementOrder::getId, Function.identity()));
        }

        Map<String, List<DataCustomerViewDto>> dataCustomerViewDtoMap = new HashMap<>();
        List<String> materialFactoryList = purchaseOrderDetails.stream().map(PurchaseOrderDetail::getMaterialsFactory).distinct().collect(Collectors.toList());
        if (CollUtil.isNotEmpty(materialFactoryList)) {
            List<DataCustomerViewDto> dataCustomerViewDtos = dataCustomerClient.queryList(DataCustomerQueryDto.builder().nameList(materialFactoryList).build());
            if (CollUtil.isNotEmpty(dataCustomerViewDtos)) {
                dataCustomerViewDtoMap = dataCustomerViewDtos.stream().collect(Collectors.groupingBy(DataCustomerViewDto::getSimpleName));
            }
        }
        SyncPurchaseToSapREsult result = new SyncPurchaseToSapREsult(purchaseOrderDetails, articleMap, materialMap, procurementOrderMap, dataCustomerViewDtoMap);
        return result;
    }

    private record SyncPurchaseToSapREsult(List<PurchaseOrderDetail> purchaseOrderDetails, Map<String, ProcurementArticle> articleMap, Map<String, List<DataMaterialViewDto>> materialMap, Map<String, ProcurementOrder> procurementOrderMap, Map<String, List<DataCustomerViewDto>> dataCustomerViewDtoMap) {
    }

    /**
     * 分析参数
     *
     * @param param                         param
     * @param updatePurchaseOrderDetailList 更新采购订单明细表
     * @param updatePurchaseDetailRateList  更新采购明细费率列表
     * @author lifuhao
     * @date 2024/09/19 15:14:01
     */
    private void analyzeParameters(String param, List<PurchaseOrderDetail> updatePurchaseOrderDetailList, List<PurchaseDetailRate> updatePurchaseDetailRateList) {
        if (StrUtil.isBlank(param)) {
            throw new CheckedException("修改失败，参数异常");
        }
        JSONObject rootObj = JSONUtil.parseObj(param);
        JSONObject tableConfig = rootObj.getJSONObject("tableConfig");
        if (tableConfig != null) {
            JSONArray dataSource = tableConfig.getJSONArray("dataSource");
            JSONArray columns = tableConfig.getJSONArray("columns");
            Map<String, String> updateRateNameMap = new HashMap<>();
            // 是否需要修改料率名称
            isUpdateRateName(columns, updateRateNameMap);

            if (dataSource != null) {
                // 循环处理数据
                loopProcessingData(updatePurchaseOrderDetailList, updatePurchaseDetailRateList, dataSource,updateRateNameMap);
            }
        }
    }

    /**
     * 循环处理数据
     * @param updatePurchaseOrderDetailList
     * @param updatePurchaseDetailRateList
     * @param dataSource
     * @param updateRateNameMap
     */
    private void loopProcessingData(List<PurchaseOrderDetail> updatePurchaseOrderDetailList,
                                    List<PurchaseDetailRate> updatePurchaseDetailRateList, JSONArray dataSource,
                                    Map<String, String> updateRateNameMap) {
        // 获取料率键值对
        Map<String, List<PurchaseDetailRate>> rateMap = getRateMap(dataSource);

        for (int i = 0; i < dataSource.size(); i++) {
            JSONObject row = dataSource.getJSONObject(i);
            if (row != null) {
                updatePurchaseOrderDetailList.add(PurchaseOrderDetail.builder().id(row.getStr("id")).wastage(row.getBigDecimal("wastage")).build());
                Map<String, String> diffMap = new HashMap<>();
                for (String key : row.keySet()) {
                    if (key.contains("_diff")) {
                        String rateCodeKey = key.split("_diff")[0];
                        diffMap.put(rateCodeKey, StrUtil.isBlank(row.getStr(rateCodeKey)) ? "0" : row.getStr(rateCodeKey));
                    }
                }
                String id = row.getStr("id");
                if (rateMap.containsKey(id)) {
                    List<PurchaseDetailRate> purchaseDetailRateList = rateMap.get(id);
                    for (PurchaseDetailRate purchaseDetailRate : purchaseDetailRateList) {
                        if (diffMap.containsKey(purchaseDetailRate.getPassRateCode())) {
                            String passRate = diffMap.get(purchaseDetailRate.getPassRateCode());
                            purchaseDetailRate.setPassRate("0".equals(passRate) ? BigDecimal.ZERO : new BigDecimal(passRate));
                        }
                        if (updateRateNameMap.containsKey(purchaseDetailRate.getPassRateCode())) {
                            String passRateName = updateRateNameMap.get(purchaseDetailRate.getPassRateCode());
                            purchaseDetailRate.setPassRateName(passRateName);
                        }
                    }
                    updatePurchaseDetailRateList.addAll(purchaseDetailRateList);
                }
            }
        }
    }

    /**
     * 获取料率键值对
     * @param dataSource 请求参数
     * @return
     */
    private Map<String, List<PurchaseDetailRate>> getRateMap(JSONArray dataSource) {
        Map<String, List<PurchaseDetailRate>> rateMap = new HashMap<>();
        List<String> purchaseDetailIdList = dataSource.stream().map(item -> ((JSONObject) item).getStr("id")).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(purchaseDetailIdList)) {
            List<PurchaseDetailRate> purchaseDetailRates = purchaseDetailRateBiz.queryList(PurchaseDetailRateQueryDto.builder().purchaseDetailIdList(purchaseDetailIdList).build());
            if (CollUtil.isNotEmpty(purchaseDetailRates)) {
                rateMap = purchaseDetailRates.stream().collect(Collectors.groupingBy(PurchaseDetailRate::getPurchaseDetailId));
            }
        }
        return rateMap;
    }

    /**
     * 判断是否需要修改料率名称
     * @param columns
     * @param updateRateNameMap
     */
    private static void isUpdateRateName(JSONArray columns, Map<String, String> updateRateNameMap) {
        if (columns != null) {
            // 这里的逻辑 只判断 是否需要修改料率名称
            for (int i = 0; i < columns.size(); i++) {
                JSONObject row = columns.getJSONObject(i);
                if (row.get("title").toString().contains("料率")) {
                    String passRateCode = row.get("dataIndex").toString();
                    String passRateName = row.get("title").toString();
                    // 料率(20240914_04)
                    // 把()里面的数据提取出
                    int startIndex = passRateName.indexOf('(');
                    int endIndex = passRateName.indexOf(')');
                    if (startIndex != -1 && endIndex != -1 && startIndex < endIndex) {
                        updateRateNameMap.put(passRateCode, passRateName.substring(startIndex + 1, endIndex));
                    }
                }
            }
        }
    }

    /**
     * 解析参数
     *
     * @param param 参数
     * @return {@link List}<{@link PurchaseDetailRate}>
     */
    private List<PurchaseDetailRate> resolveParam(String param) {
        if (StrUtil.isBlank(param)) {
            throw new CheckedException("提交失败，参数异常");
        }
        List<PurchaseDetailRate> returnList = new ArrayList<>();
        Set<String> messageList = new HashSet<>();
        if (StrUtil.isNotBlank(param)) {
            JSONObject rootObj = JSONUtil.parseObj(param);

            JSONObject tableConfig = rootObj.getJSONObject("tableConfig");
            if (tableConfig != null) {
                JSONArray dataSource = tableConfig.getJSONArray("dataSource");
                if (CollUtil.isNotEmpty(dataSource)) {
                    for (int i = 0; i < dataSource.size(); i++) {
                        JSONObject row = dataSource.getJSONObject(i);
                        if (row != null) {
                            AtomicInteger flowingIdInteger = new AtomicInteger(1);
                            for (String key : row.keySet()) {
                                if (key.contains("_order_number_checkConfig")) {
                                    PurchaseDetailRate tmpRate = new PurchaseDetailRate();
                                    tmpRate.setPurchaseDetailId(row.getStr("id"));
                                    tmpRate.setPassRateCode(key.replace("_order_number_checkConfig", ""));
                                    tmpRate.setPassRate(row.getBigDecimal(key.replace("_order_number_checkConfig", "")));
                                    tmpRate.setSingleQuantity(row.getBigDecimal(key.replace("_order_number_checkConfig", "") + "_order_number"));
                                    tmpRate.setChooseFlag(row.getBool(key) ? 1 : 0);
                                    returnList.add(tmpRate);
                                    flowingIdInteger.getAndIncrement();
                                }
                            }
                            if (flowingIdInteger.get() == 1) {
                                // 没有导入料率
                                messageList.add("货号" + row.getStr("articleNo") + "物料名称" + row.getStr("materialName") + "没有选择下单数");
                            }
                            // 没有损耗值
                            if (!row.containsKey("wastage")) {
                                messageList.add("货号" + row.getStr("articleNo") + "物料名称" + row.getStr("materialName") + "没有损耗值");
                            }
                        }
                    }
                }
            }

        }
        if (CollUtil.isEmpty(returnList)) {
            throw new CheckedException("没有可选择的下单数，请导入料率并进行MRP计算，再进行提交。");
        }
        if (CollUtil.isNotEmpty(messageList)) {
            if (messageList.size() < 5) {
                throw new ServiceException(String.join(",", messageList));
            } else {
                throw new ServiceException("部分物料没有损耗值或没有导入料率，请检查");
            }
        }
        return returnList;
    }

    /**
     * 计算下单数
     * MRP计算物料下单数=料率*损耗*成衣数-库存
     *
     * @param rate           料率
     * @param wastage        损耗
     * @param finishQuantity 成衣数
     * @param stockQuantity  库存
     * @return {@link BigDecimal}
     */
    private BigDecimal computeQuantity(BigDecimal rate, BigDecimal wastage, Long finishQuantity, Long stockQuantity) {
        if (rate == null || wastage == null || finishQuantity == null || stockQuantity == null) {
            return BigDecimal.ZERO;
        }
        long diffFinishQuantity = finishQuantity - stockQuantity;
        return rate.multiply(wastage).multiply(new BigDecimal(diffFinishQuantity)).setScale(0, RoundingMode.UP);
    }

    /**
     * 生成Excel文件并获取字节流
     *
     * @param purchaseOrderDetails
     * @param out
     */
    public void exportPurchaseOrderOs(List<PurchaseOrderDetailViewDto> purchaseOrderDetails, ByteArrayOutputStream out) {
        List<PurchaseOrderExportVo> excelGetVos = getPurchaseOrderExportVos(purchaseOrderDetails);
        //导出数据
        ExcelUtil.exportExcel(excelGetVos, "采购订单", PurchaseOrderExportVo.class, false, out);
    }

    /**
     * 获取采购订单出口vos
     *
     * @param viewDtoList 采购订单详细信息
     * @return {@link List }<{@link PurchaseOrderExportVo }>
     * @author lifuhao
     * @date 2024/05/18 15:20:33
     */
    private List<PurchaseOrderExportVo> getPurchaseOrderExportVos(List<PurchaseOrderDetailViewDto> viewDtoList) {
        List<PurchaseOrderExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (PurchaseOrderDetailViewDto purchaseOrderDetail : viewDtoList) {
            PurchaseOrderExportVo purchaseOrderExportVo = new PurchaseOrderExportVo();
            BeanUtil.copyProperties(purchaseOrderDetail, purchaseOrderExportVo);
            if (purchaseOrderDetail.getOrderConverRate() != null) {
                purchaseOrderExportVo.setOrderConverRate(purchaseOrderDetail.getOrderConverRate().stripTrailingZeros().toPlainString());
            }
            if (purchaseOrderDetail.getOrderConverNumber() != null) {
                purchaseOrderExportVo.setOrderConverNumber(purchaseOrderDetail.getOrderConverNumber().stripTrailingZeros().toPlainString());
            }
//            purchaseOrderExportVo.setOrderStatus(DetailStatusEnum.ORDER_PASS.getName());
//            purchaseOrderExportVo.setPurchaseQuantity(purchaseOrderDetail.getOrderConverNumber() != null ? purchaseOrderDetail.getOrderConverNumber() : BigDecimal.ZERO);
            list.add(purchaseOrderExportVo);
        }
        return list;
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

        List<PurchaseRequest> purchaseRequests = purchaseRequestBiz.queryList(PurchaseRequestQueryDto.builder().eqRequestNumber(requestNumber).build());
        if (CollUtil.isNotEmpty(purchaseRequests)) {
            getRequestNumber(prefix);
        }
        return requestNumber;
    }

}
