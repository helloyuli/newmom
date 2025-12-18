package com.cnatii.mom.wms.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.wms.StockStatusEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.wms.dto.add.FinishedTransferRecordAddDto;
import com.cnatii.mom.common.wms.dto.add.PackingAreaAddDto;
import com.cnatii.mom.common.wms.dto.modify.PackingAreaModifyDto;
import com.cnatii.mom.common.wms.dto.query.PackingAreaQueryDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.common.wms.dto.view.PackingAreaViewDto;
import com.cnatii.mom.wms.biz.FinishedShipmentPlanBiz;
import com.cnatii.mom.wms.biz.FinishedTransferRecordBiz;
import com.cnatii.mom.wms.biz.PackingAreaBiz;
import com.cnatii.mom.wms.biz.WarehouseAreaBiz;
import com.cnatii.mom.wms.entity.FinishedShipmentPlan;
import com.cnatii.mom.wms.entity.PackingArea;
import com.cnatii.mom.wms.entity.WarehouseArea;
import com.cnatii.mom.wms.mapper.PackingAreaMapper;
import com.cnatii.mom.wms.service.PackingAreaService;
import com.cnatii.mom.wms.vo.input.EasyPoiPackingAreaVo;
import com.cnatii.mom.wms.vo.output.PackingAreaReportBHGetVo;
import com.cnatii.mom.wms.vo.output.PackingAreaReportGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 成品仓装箱区表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Service
@Slf4j
public class PackingAreaServiceImpl implements PackingAreaService {


    @Resource
    private PackingAreaBiz biz;

    @Resource
    private ProductModelClient modelClient;

    @Resource
    private ProductModelColourGroupClient groupClient;

    @Resource
    private DataDictionaryDetailClient dataClient;

    @Resource
    private WarehouseAreaBiz warehouseAreaBiz;

    @Resource
    private FinishedTransferRecordBiz recordBiz;

    @Resource
    private FinishedShipmentPlanBiz planBiz;


    private final String FICTITIOUS = "虚拟仓";


    /**
     * 通过excel表格导入成品仓装箱区表
     *
     * @param file 文件
     * @return {@link Boolean }
     */
    @Override
    public Boolean importArea(MultipartFile file) {
        List<EasyPoiPackingAreaVo> importList = getAreaVoList(file);
        // 提取款号信息
        List<ModelViewDto> modelList = getModelViewDtoList(importList);
        Map<String, ModelViewDto> modelViewDtoMap = modelList.stream()
                .collect(Collectors.toMap(ModelViewDto::getModelCode, Function.identity()));
        Map<String, ModelColourGroupViewDto> colourGroupViewDtoMap = getColourMap(modelList);

        // 提取箱码字段
        List<String> existCaseCodeList = getExistCaseCodeList(importList);

        int num = 1;
        List<PackingAreaAddDto> addDtoList = new ArrayList<>();

        // 当前日期
        LocalDate now = LocalDate.now();
        Set<String> uniqueKeys = new HashSet<>();
        // 错误信息列表
        List<String> errorMsg = new ArrayList<>();
        for (EasyPoiPackingAreaVo areaVo : importList) {
            num++;
            areaVo.setPackingDate(now);
            // 校验单元格空值
            checkCellNullValue(areaVo, num, errorMsg);
            if (StrUtil.isBlank(areaVo.getModelCode())
                    && StrUtil.isBlank(areaVo.getArticleNo())) {
                break;
            }

            PackingAreaAddDto packingAreaAddDto = PackingAreaMapper.INSTANCE.entity2EasyPoiVo(areaVo);
            if (checkModel(packingAreaAddDto, modelViewDtoMap,
                    errorMsg, num, colourGroupViewDtoMap)) {
                continue;
            }

            // 校验是否存在箱码
            if (StrUtil.isNotBlank(packingAreaAddDto.getCaseCode())
                    && existCaseCodeList.contains(packingAreaAddDto.getCaseCode())) {
                continue;
            }

            // 有可能行号为空，为空的话就截取箱码的前五位
            // 箱码生成的规则是采购订单号+行号+A+箱号，然后截取行号
            if (StrUtil.isBlank(packingAreaAddDto.getRowNo())
                    && StrUtil.isNotBlank(packingAreaAddDto.getCaseCode())) {
                packingAreaAddDto.setRowNo(extractRowNo(packingAreaAddDto.getCaseCode(), packingAreaAddDto.getPoNum(), num, errorMsg));
            }
            String key = packingAreaAddDto.getModelCode() + packingAreaAddDto.getArticleNo() + packingAreaAddDto.getPoNum() + packingAreaAddDto.getRowNo() + areaVo.getCaseNo();
            if (!uniqueKeys.add(key)) {
                errorMsg.add("第" + num + "行" + packingAreaAddDto.getModelCode() + "中" + packingAreaAddDto.getArticleNo() + "的采购订单号" + packingAreaAddDto.getPoNum() +
                        " 行号" + packingAreaAddDto.getRowNo() + " 箱号" + packingAreaAddDto.getCaseNo() + " 存在重复数据，请检查！");
            }
            addDtoList.add(packingAreaAddDto);
        }
        if (CollUtil.isNotEmpty(errorMsg)) {
            throw new ServiceException(errorMsg.toString());
        }
        if (CollUtil.isEmpty(addDtoList)) {
            throw new ServiceException("没有可以新增的数据");
        }

        return biz.batchAdd(addDtoList);
    }

    private static List<EasyPoiPackingAreaVo> getAreaVoList(MultipartFile file) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiPackingAreaVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiPackingAreaVo.class, params);
        } catch (Exception e) {
            throw new ServiceException("导入Excel出错");
        }
        if (CollUtil.isEmpty(importList)) {
            throw new ServiceException("没有可以导入的数据");
        }
        return importList;
    }


    /**
     *  检测箱码款式信息
     *
     * @param packingAreaAddDto 箱码信息
     * @param modelViewDtoMap 款号信息
     * @param errorMsg 错误信息
     * @param num 行数
     * @param colourGroupViewDtoMap 颜色组信息
     * @return boolean
     */
    private boolean checkModel(PackingAreaAddDto packingAreaAddDto, Map<String, ModelViewDto> modelViewDtoMap,
                               List<String> errorMsg, int num, Map<String, ModelColourGroupViewDto> colourGroupViewDtoMap) {
        // 找到匹配的款号信息和货号信息
        ModelViewDto modelViewDto = modelViewDtoMap.get(packingAreaAddDto.getModelCode());
        if (modelViewDto == null) {
            errorMsg.add("第" + num + "行款号不存在");
            return true;
        }
        packingAreaAddDto.setStyleClassifyId(modelViewDto.getStyleClassifyId());
        packingAreaAddDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
        packingAreaAddDto.setModelId(modelViewDto.getModelId());
        String articleNoKey = modelViewDto.getModelId() + "-" + packingAreaAddDto.getArticleNo();
        ModelColourGroupViewDto modelColourGroupViewDto = colourGroupViewDtoMap.get(articleNoKey);
        if (modelColourGroupViewDto == null) {
            errorMsg.add("第" + num + "行货号不存在");
            return true;
        }
        packingAreaAddDto.setColourDetails(modelColourGroupViewDto.getColourDetails());

        return false;
    }


    /**
     *  提取箱码行数
     *
     * @param boxCode 箱码
     * @param purchaseOrderNo 采购订单号
     * @param num 行数
     * @param errorMsg 错误信息
     * @return {@link String }
     */
    public String extractRowNo(String boxCode, String purchaseOrderNo, int num, List<String> errorMsg) {
        // 确保箱码以采购订单号开头
        if (!boxCode.startsWith(purchaseOrderNo)) {
            errorMsg.add("第" + num + "行箱码格式错误，无法匹配采购订单号");
        }

        // 跳过采购订单号部分
        String remaining = boxCode.substring(purchaseOrderNo.length());

        // 找到固定字符 "A" 的位置
        int indexOfA = remaining.indexOf("A");

        // 如果未找到 "A"，说明格式错误
        if (indexOfA == -1) {
            errorMsg.add("第" + num + "行箱码格式错误，无法匹配行号");
        }

        // 截取行号（从开始到 "A" 之前的部分）
        return remaining.substring(0, indexOfA);
    }

    /**
     * @param areaVo  区
     * @param num 行号
     */
    private void checkCellNullValue(EasyPoiPackingAreaVo areaVo, int num, List<String> errorMsg) {
        if (StrUtil.isBlank(areaVo.getModelCode())) {
            errorMsg.add("第" + num + "行款号为空");
        }
        if (StrUtil.isBlank(areaVo.getArticleNo())) {
            errorMsg.add("第" + num + "行货号为空");
        }
        if (StrUtil.isBlank(areaVo.getCaseCode())) {
            errorMsg.add("第" + num + "行箱号为空");
        }
        if (StrUtil.isBlank(areaVo.getPoNum())) {
            errorMsg.add("第" + num + "行采购订单号为空");
        }
        if (areaVo.getCaseNo() == null) {
            errorMsg.add("第" + num + "行箱号数量为空");
        }
        if (StrUtil.isBlank(areaVo.getMeasures())) {
            errorMsg.add("第" + num + "行尺码为空");
        }
        if (areaVo.getPackingQuantity() == null) {
            errorMsg.add("第" + num + "行装箱量为空");
        }

    }

    /**
     *  获取已存在的箱码信息
     *
     * @param importList 导入列表
     * @return {@link List }<{@link String }>
     */
    private List<String> getExistCaseCodeList(List<EasyPoiPackingAreaVo> importList) {
        // 提取箱码并去重，过滤空值
        List<String> caseCodeList = importList.stream().map(EasyPoiPackingAreaVo::getCaseCode)
                .filter(StrUtil::isNotBlank).toList();

        if (CollUtil.isEmpty(caseCodeList)) {
            throw new ServiceException("没有箱码信息");
        }

        // 查询已存在的箱码信息
        List<PackingArea> packingAreaList = biz.queryList(PackingAreaQueryDto.builder().caseCodeList(caseCodeList).build());

        return CollUtil.isNotEmpty(packingAreaList) ? packingAreaList.stream().map(PackingArea::getCaseCode).distinct().toList()
                : List.of();
    }

    /**
     *  获取色域信息
     *
     * @param modelList 款号列表
     * @return {@link Map }<{@link String }, {@link ModelColourGroupViewDto }>
     */
    private Map<String, ModelColourGroupViewDto> getColourMap(List<ModelViewDto> modelList) {
        List<String> modelIdList = modelList.stream().map(ModelViewDto::getId).toList();
        List<ModelColourGroupViewDto> colourGroupViewDtoList = groupClient
                .queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(colourGroupViewDtoList)) {
            throw new ServiceException("未查询到款式色域信息信息");
        }
        return colourGroupViewDtoList.stream()
                .collect(Collectors.toMap(colour -> colour.getModelId() + "-" + colour.getColourArticleNo(), Function.identity()));
    }

    /**
     *  获取款号信息
     *
     * @param importList 导入列表
     * @return {@link List }<{@link ModelViewDto }>
     */
    private List<ModelViewDto> getModelViewDtoList(List<EasyPoiPackingAreaVo> importList) {
        List<String> modelCodeList = importList.stream().map(EasyPoiPackingAreaVo::getModelCode).filter(StrUtil::isNotBlank).distinct().toList();

        if (CollUtil.isEmpty(modelCodeList)) {
            throw new ServiceException("导入数据款号不可为空");
        }
        // 查询大货款式信息
        List<DataDictionaryDetailViewDto> detailViewDtoList = dataClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode())
                .noMemo("1").build());
        if (CollUtil.isEmpty(detailViewDtoList)) {
            throw new ServiceException("未查询到款式阶段");
        }
        List<String> dictCodeList = detailViewDtoList.stream()
                .map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        List<ModelViewDto> modelList = modelClient.queryList(ModelQueryDto
                .builder().modelCodeList(modelCodeList).stageDictionaryDetailCodeList(dictCodeList).build());
        if (CollUtil.isEmpty(modelList)) {
            throw new ServiceException("未查询到款式信息");
        }
        return modelList;
    }


    /**
     *  导出成品仓装箱区表
     *
     * @param queryPackingAreaDto 查询区
     * @param response 响应
     */
    @Override
    public void exportArea( PackingAreaQueryDto queryPackingAreaDto, HttpServletResponse response) {

        PageInfo<PackingAreaViewDto> dtoPageInfo = this.queryPackingAreaPage(queryPackingAreaDto);
        if (dtoPageInfo == null) {
            throw new ServiceException("无数据导出");
        }

        List<EasyPoiPackingAreaVo> poiPackingAreaVos = PackingAreaMapper.INSTANCE.entityList2EasyPoiVoList(dtoPageInfo.getList());
        ExcelUtil.exportExcel(poiPackingAreaVos, "成品仓装箱区表", EasyPoiPackingAreaVo.class, response);
    }

    /**
     *  查询成品仓装箱区表
     *
     * @param queryPackingAreaDto 查询区
     * @return {@link PageInfo }<{@link PackingAreaViewDto }>
     */
    @Override
    public PageInfo<PackingAreaViewDto> queryPackingAreaPage(PackingAreaQueryDto queryPackingAreaDto) {
        // 1、查询成品仓装箱区表列表信息
        PageInfo<PackingAreaViewDto> dtoPageInfo = biz.queryPackingAreaPage(queryPackingAreaDto);
        if (dtoPageInfo == null) {
            return null;
        }

        List<PackingAreaViewDto> packingAreaViewDtoList = dtoPageInfo.getList();
        for (PackingAreaViewDto areaViewDto : packingAreaViewDtoList) {
            areaViewDto.setStockStatusName(StockStatusEnum.getNameByCode(areaViewDto.getStockStatus()));
        }

        return dtoPageInfo;
    }

    /**
     * 装箱出货
     *
     * @param modifyDto 修改区
     * @return {@link Boolean }
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean packingShipment(PackingAreaModifyDto modifyDto) {
        // 校验输入数据
        if (CollUtil.isEmpty(modifyDto.getIdList())) {
            throw new ServiceException("请提供出货数据");
        }

        // 查询出货任务
        List<PackingArea> packingAreaList = biz.queryList(PackingAreaQueryDto.builder().idList(modifyDto.getIdList()).build());
        if (CollUtil.isEmpty(packingAreaList)) {
            throw new ServiceException("未查询到成品数据");
        }
        LocalDate now = LocalDate.now();
        List<PackingArea> updateList = packingAreaList.stream()
                .filter(packingArea -> StockStatusEnum.NOT_IN_STOCK.getCode().equals(packingArea.getStockStatus()))
                .map(packingArea -> PackingArea.builder().id(packingArea.getId())
                        .stockStatus(StockStatusEnum.TO_BE_IN_STOCK.getCode()).shippingStatus(true)
                        .shippingDate(now).build()).toList();

        if (CollUtil.isEmpty(updateList)) {
            throw new ServiceException("无出货数据可更新");
        }

        // 批量更新
        return biz.updateBatchById(updateList);
    }

    /**
     *  查询箱码列表
     *
     * @param queryPackingAreaDto 查询区
     * @return {@link List }<{@link PackingAreaViewDto }>
     */
    @Override
    public List<PackingAreaViewDto> queryCaseCodeList(PackingAreaQueryDto queryPackingAreaDto) {
        if (StrUtil.isBlank(queryPackingAreaDto.getCaseCode()) || queryPackingAreaDto.getStockStatus() == null) {
            throw new ServiceException("请提供箱码和状态");
        }
        PackingArea packingArea = biz.queryByModel(PackingAreaQueryDto.builder().caseCode(queryPackingAreaDto.getCaseCode()).build());
        if (packingArea == null) {
            throw new ServiceException("未查询到箱码信息,或者当前箱码的状态不是" + StockStatusEnum.getNameByCode(queryPackingAreaDto.getStockStatus()));
        }
        // 校验这个数据是否是已经待入库和入库状态
        if (!Objects.equals(queryPackingAreaDto.getStockStatus(), packingArea.getStockStatus())) {
            throw new ServiceException("当前箱码状态为" + StockStatusEnum.getNameByCode(packingArea.getStockStatus()) + "请勿重复操作！");
        }

        if (queryPackingAreaDto.getOutStatus() != null && packingArea.getOutStatus()) {
            throw new ServiceException("箱码: " + packingArea.getCaseCode() + "已出库");
        }

        if (queryPackingAreaDto.getTransferFlag() != null && queryPackingAreaDto.getTransferFlag()) {
            // 判断当前库区是不是虚拟仓
            if (!FICTITIOUS.equals(packingArea.getWarehouseAreaName())) {
                throw new ServiceException("箱码: " + packingArea.getCaseCode() + "非虚拟仓");
            }
        }

        return Collections.singletonList(PackingAreaMapper.INSTANCE.entity2ViewDto(packingArea));
    }

    /**
     *  PDA-成品仓入库
     *
     * @param modifyDto 修改区
     * @return {@link Boolean }
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean finishedWarehouse(PackingAreaModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getIdList())) {
            throw new ServiceException("请提供出货数据");
        }

        List<PackingArea> packingAreaList = biz.queryList(PackingAreaQueryDto
                .builder().idList(modifyDto.getIdList()).build());
        if (CollUtil.isEmpty(packingAreaList)) {
            throw new ServiceException("未查询到成品入库数据");
        }

        // 查询库区
        WarehouseArea warehouseArea = warehouseAreaBiz.queryById(modifyDto.getWarehouseAreaId());
        if (warehouseArea == null) {
            throw new ServiceException("未查询到仓库信息");
        }
        LocalDate now = LocalDate.now();
        List<PackingArea> updateList = packingAreaList.stream()
                .filter(packingArea -> StockStatusEnum.TO_BE_IN_STOCK.getCode().equals(packingArea.getStockStatus()))
                .map(packingArea -> PackingArea.builder().id(packingArea.getId())
                        .stockStatus(StockStatusEnum.IN_STOCK.getCode())
                        .warehouseAreaId(warehouseArea.getId())
                        .warehouseAreaName(warehouseArea.getAreaName()).receiptDate(now).build()).toList();
        if (CollUtil.isEmpty(updateList)) {
            throw new ServiceException("无入库数据可更新");
        }

        return biz.updateBatchById(updateList);
    }

    /**
     * PDA-成品仓调拨
     *
     * @param modifyDto 修改区
     * @return {@link String }
     */
    @Override
    public String finishedTransfer(PackingAreaModifyDto modifyDto) {
        // 1.校验输入
        if (CollUtil.isEmpty(modifyDto.getIdList())) {
            throw new ServiceException("请提供调拨数据");
        }

        List<PackingArea> packingAreaList = biz.queryList(PackingAreaQueryDto.builder()
                .idList(modifyDto.getIdList()).build());

        if (CollUtil.isEmpty(packingAreaList)) {
            throw new ServiceException("未查询到调拨数据");
        }

        // 查询调拨库区
        String FINISHED_WAREHOUSE = "成品仓";
        WarehouseArea warehouseArea = warehouseAreaBiz.queryByModel(WarehouseAreaQueryDto.builder().areaName(FINISHED_WAREHOUSE).build());
        if (warehouseArea == null) {
            throw new ServiceException("未查询到调拨仓库信息");
        }


        List<String> errorList = new ArrayList<>();
        List<FinishedTransferRecordAddDto> addDtoList = new ArrayList<>();
        List<PackingArea> updateList = new ArrayList<>();
        LocalDate now = LocalDate.now();
        for (PackingArea packingArea : packingAreaList) {
            // 校验库存状态和库区是否相同
            if (!FICTITIOUS.equals(packingArea.getWarehouseAreaName())) {
                errorList.add("箱码：" +  packingArea.getCaseCode() + "非虚拟仓");
                continue;
            }

            // 封装调拨记录
            FinishedTransferRecordAddDto transferRecord = getTransferRecord(packingArea, warehouseArea, now);
            addDtoList.add(transferRecord);

            // 构建更新列表
            PackingArea updatedArea = PackingArea.builder()
                    .id(packingArea.getId())
                    .warehouseAreaId(warehouseArea.getId())
                    .warehouseAreaName(warehouseArea.getAreaName())
                    .build();
            updateList.add(updatedArea);
        }
        try {
            if (CollUtil.isNotEmpty(addDtoList)) {
                recordBiz.batchAdd(addDtoList);
                biz.updateBatchById(updateList);
            } else if (CollUtil.isNotEmpty(errorList)){
                throw new ServiceException(String.join(",", errorList));
            }
        } catch (Exception e) {
            log.error("调拨操作失败，新增或更新数据时发生错误", e);
            throw new ServiceException(e.getMessage());
        }

        return "调拨成功";
    }


    /**
     *  校验箱码
     *
     * @param packingArea 箱码
     * @param warehouseArea 库区
     * @param errorList 错误信息
     */
    private boolean validatePackingArea(PackingArea packingArea, WarehouseArea warehouseArea, List<String> errorList) {
        if (!StockStatusEnum.IN_STOCK.getCode().equals(packingArea.getStockStatus())) {
            errorList.add("箱码" + packingArea.getCaseCode() + "状态为:" +
                    StockStatusEnum.getNameByCode(packingArea.getStockStatus()) + "不法进行调拨");
            return  false;
        } else if (warehouseArea.getId().equals(packingArea.getWarehouseAreaId())) {
            errorList.add("箱码" + packingArea.getCaseCode() + "调拨仓库与原从仓库相同无法调拨");
            return  false;
        }
        return true;
    }


    /**
     *
     *  封装调拨记录
     *
     * @param packingArea 箱码
     * @param warehouseArea 库区
     * @param now  当前时间
     * @return {@link FinishedTransferRecordAddDto }
     */
    private FinishedTransferRecordAddDto getTransferRecord(PackingArea packingArea, WarehouseArea warehouseArea, LocalDate now) {
        return FinishedTransferRecordAddDto.builder()
                .packingAreaId(packingArea.getId())
                .originalAreaId(packingArea.getWarehouseAreaId())
                .modelId(packingArea.getModelId())
                .articleNo(packingArea.getArticleNo())
                .modelCode(packingArea.getModelCode())
                .poNum(packingArea.getPoNum())
                .rowNo(packingArea.getRowNo())
                .caseNo(packingArea.getCaseNo())
                .originalAreaName(packingArea.getWarehouseAreaName())
                .transferAreaId(warehouseArea.getId())
                .transferAreaName(warehouseArea.getAreaName())
                .transferDate(now)
                .measures(packingArea.getMeasures())
                .quantity(packingArea.getPackingQuantity())
                .build();
    }


    /**
     *  查询成品出库对应仓装箱区表列表
     *
     * @param queryPackingAreaDto 查询参数
     * @return {@link List }<{@link PackingAreaViewDto }>
     */
    @Override
    public List<PackingAreaViewDto> queryFinishDeliveryList(PackingAreaQueryDto queryPackingAreaDto) {
        if (StrUtil.isBlank(queryPackingAreaDto.getFinishedShipmentPlanId())) {
            throw new ServiceException("请提供出库计划ID");
        }
        PackingArea packingArea = biz.queryByModel(PackingAreaQueryDto.builder().caseCode(queryPackingAreaDto.getCaseCode()).build());
        if (packingArea == null) {
            throw new ServiceException("未查询到箱码信息或者该箱已出库");
        }

        // 查询计划
        FinishedShipmentPlan finishedShipmentPlan = planBiz.queryById(queryPackingAreaDto.getFinishedShipmentPlanId());
        if (finishedShipmentPlan == null) {
            throw new ServiceException("未查询到计划信息");
        }
        // 校验货号是否一致
        if (!Objects.equals(packingArea.getModelId() + packingArea.getArticleNo(),finishedShipmentPlan.getModelId() + finishedShipmentPlan.getArticleNo())) {
            throw new ServiceException("箱码信息与计划信息不一致,请检查：计划货号："
                    + finishedShipmentPlan.getArticleNo() + "，箱码：" + packingArea.getCaseCode());
        }

        // 校验两个数据喜采购订单号和采购订单行号是否一致
        if (!Objects.equals(packingArea.getPoNum(), finishedShipmentPlan.getPoNum()) || !Objects.equals(packingArea.getRowNo(), finishedShipmentPlan.getRowNo())) {
            throw new ServiceException("箱码信息与计划信息不一致,请检查：计划采购订单号："
                    + finishedShipmentPlan.getPoNum() + "，行：" + finishedShipmentPlan.getRowNo() + "，箱码：" + packingArea.getCaseCode());
        }

        if (packingArea.getOutStatus() != null && packingArea.getOutStatus()) {
            throw new ServiceException("箱码: " + packingArea.getCaseCode() + "已出库");
        }

        return Collections.singletonList(PackingAreaMapper.INSTANCE.entity2ViewDto(packingArea));
    }


    /**
     *  初始化查询条件
     *
     * @param queryDto 查询参数
     */
    private void initQuery(PackingAreaQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getLikeArticleNo()) && StrUtil.isBlank(queryDto.getWarehouseAreaId())) {
            LocalDate now = LocalDate.now();
            if (CollUtil.isEmpty(queryDto.getReceiptDateList()) && (queryDto.getStockStatus() != null
                    && StockStatusEnum.IN_STOCK.getCode().equals(queryDto.getStockStatus()))) {
                queryDto.setReceiptDate(now);
            }
            if (CollUtil.isEmpty(queryDto.getShippingDateList())
                    && (queryDto.getShippingStatus() != null && queryDto.getShippingStatus())) {
                queryDto.setShippingDate(now);
            }
        }
    }

    /**
     * 查询成品仓装箱区表列表
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link PackingAreaReportBHGetVo }>
     */
    @Override
    public List<PackingAreaReportBHGetVo> queryPackingAreaReportList(PackingAreaQueryDto queryDto) {
        initQuery(queryDto);

        List<PackingArea> packingAreaList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(packingAreaList)) {
            return Collections.emptyList();
        }

        // 分组
        Map<String, List<PackingArea>> packingAreaGroup = packingAreaList.stream()
                .collect(Collectors.groupingBy(pack -> pack.getModelId() + "_" + pack.getArticleNo()));

        List<PackingAreaReportBHGetVo> packingAreaReportBHGetVoList = new ArrayList<>();
        for (Map.Entry<String, List<PackingArea>> packListEntry : packingAreaGroup.entrySet()) {
            List<PackingArea> packList = packListEntry.getValue();

            PackingArea firstItem = packList.get(0);
            PackingAreaReportBHGetVo reportBHGetVo = PackingAreaReportBHGetVo.builder()
                    .modelId(firstItem.getModelId())
                    .modelCode(firstItem.getModelCode())
                    .articleNo(firstItem.getArticleNo())
                    .build();

            int total = 0;
            List<PackingAreaReportGetVo> areaReportGetVoList = new ArrayList<>();
            for (PackingArea area : packList) {
                PackingAreaReportGetVo reportGetVo = PackingAreaReportGetVo.builder()
                        .modelId(area.getModelId())
                        .modelCode(area.getModelCode())
                        .articleNo(area.getArticleNo())
                        .poNum(area.getPoNum())
                        .rowNo(area.getRowNo())
                        .measures(area.getMeasures())
                        .packingQuantity(area.getPackingQuantity())
                        .caseNo(area.getCaseNo())
                        .shippingDate(area.getShippingDate())
                        .receiptDate(area.getReceiptDate())
                        .build();
                areaReportGetVoList.add(reportGetVo);
                total++;
            }

            reportBHGetVo.setReportGetVoList(areaReportGetVoList);
            reportBHGetVo.setTotalCount(total);
            packingAreaReportBHGetVoList.add(reportBHGetVo);
        }

        return packingAreaReportBHGetVoList;
    }

    /**
     *  查询成品仓装箱区表列表
     *
     * @param queryDto 查询参数
     * @return {@link PageInfo }<{@link PackingAreaViewDto }>
     */
    @Override
    public PageInfo<PackingAreaViewDto> queryFinishReportPage(PackingAreaQueryDto queryDto) {
        PageInfo<PackingAreaViewDto> dtoPageInfo = biz.queryFinishReportPage(queryDto);
        if (dtoPageInfo == null) {
            return PageInfo.emptyPageInfo();
        }
        List<PackingAreaViewDto> infoList = dtoPageInfo.getList();

        // 提取款式信息
        Map<String, ModelViewDto> modelViewDtoMap = getModelViewDtoMap(infoList);

        for (PackingAreaViewDto packingAreaViewDto : infoList) {
            ModelViewDto modelViewDto = modelViewDtoMap.get(packingAreaViewDto.getModelId());
            if (modelViewDto != null) {
                packingAreaViewDto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                packingAreaViewDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
            }
        }

        return dtoPageInfo;
    }

    /**
     *  提取款式信息
     *
     * @param infoList 列表
     * @return {@link Map }<{@link String }, {@link ModelViewDto }>
     */
    private Map<String, ModelViewDto> getModelViewDtoMap(List<PackingAreaViewDto> infoList) {
        List<String> modelIdList = infoList.stream().map(PackingAreaViewDto::getModelId).distinct().toList();
        List<ModelViewDto> modelViewDtoList = modelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelViewDtoList)) {
            modelViewDtoMap = modelViewDtoList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }
        return modelViewDtoMap;
    }

}
