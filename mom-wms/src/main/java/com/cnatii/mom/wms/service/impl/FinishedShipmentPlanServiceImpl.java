package com.cnatii.mom.wms.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataReceiveWarehouseClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataReceiveWarehouseQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataReceiveWarehouseViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.wms.MaterialStatusEnum;
import com.cnatii.mom.common.enums.wms.StockStatusEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.wms.dto.add.FinishedShipmentPlanAddDto;
import com.cnatii.mom.common.wms.dto.modify.FinishedShipmentPlanModifyDto;
import com.cnatii.mom.common.wms.dto.query.FinishedShipmentPlanQueryDto;
import com.cnatii.mom.common.wms.dto.query.PackingAreaQueryDto;
import com.cnatii.mom.common.wms.dto.view.FinishedShipmentPlanViewDto;
import com.cnatii.mom.wms.biz.FinishedShipmentPlanBiz;
import com.cnatii.mom.wms.biz.PackingAreaBiz;
import com.cnatii.mom.wms.entity.FinishedShipmentPlan;
import com.cnatii.mom.wms.entity.PackingArea;
import com.cnatii.mom.wms.mapper.FinishedShipmentPlanMapper;
import com.cnatii.mom.wms.service.FinishedShipmentPlanService;
import com.cnatii.mom.wms.vo.input.EasyPoiFinishedShipmentPlanVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 成品仓出货计划表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Service
public class FinishedShipmentPlanServiceImpl implements FinishedShipmentPlanService {
    @Resource
    private FinishedShipmentPlanBiz biz;

    @Resource
    private DataDictionaryDetailClient dataClient;

    @Resource
    private ProductModelClient modelClient;

    @Resource
    private ProductModelColourGroupClient groupClient;

    @Resource
    private DataReceiveWarehouseClient receiveWarehouseClient;

    @Resource
    private PackingAreaBiz packingAreaBiz;


    /**
     * 通过excel表格导入出货计划表
     *
     * @param file 文件
     * @return {@link Boolean }
     */
    @Override
    public Boolean importPlan(MultipartFile file) {
        List<EasyPoiFinishedShipmentPlanVo> importList = getPlanVos(file);
        Set<String> uniqueEscmIds = new HashSet<>();
        Set<String> uniqueWarehouseNames = new HashSet<>();
        Map<String, Long> escmIdCountMap = new HashMap<>();

        checkEscmId(importList, uniqueEscmIds, escmIdCountMap, uniqueWarehouseNames);

        List<String> escmIdList = new ArrayList<>(uniqueEscmIds);
        List<String> warehouseNameList = new ArrayList<>(uniqueWarehouseNames);

        if (CollUtil.isEmpty(escmIdList)) {
            throw new ServiceException("未提取到有效的 ESCM ID");
        }
        if (CollUtil.isEmpty(warehouseNameList)) {
            throw new ServiceException("未提取到有效的仓库名称");
        }
        List<FinishedShipmentPlan> finishedShipmentPlans = biz.queryList(FinishedShipmentPlanQueryDto
                .builder().escmIdList(escmIdList).build());
        List<String> existEscmIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(finishedShipmentPlans)) {
            existEscmIdList = finishedShipmentPlans.stream().map(FinishedShipmentPlan::getEscmId).toList();
        }

        List<ModelViewDto> modelViewDtoList = getModelViewDtoList(importList);
        Map<String, ModelViewDto> modelViewDtoMap = modelViewDtoList.stream().collect(Collectors.toMap(ModelViewDto::getModelCode, Function.identity()));
        // 提取款式主键
        List<String> modelIdList = modelViewDtoList.stream().map(ModelViewDto::getId).toList();
        Map<String, ModelColourGroupViewDto> colourGroupViewDtoMap = getColourMap(modelIdList);
        // 查询收货仓
        Map<String, DataReceiveWarehouseViewDto> warehouseViewMap = getWarehouseViewMap(warehouseNameList);

        int index = 1;
        List<String> errorMsg = new ArrayList<>();
        List<FinishedShipmentPlanAddDto> planAddDtoList = new ArrayList<>();
        for (EasyPoiFinishedShipmentPlanVo planVo : importList) {
            index++;
            if (StrUtil.isBlank(planVo.getEscmId())) {
                break;
            }
            if (StrUtil.isNotBlank(planVo.getEscmId())) {
                if (existEscmIdList.contains(planVo.getEscmId())) {
                    errorMsg.add("第" + index + "行数据，ESCM编号已存在");
                    continue;
                }
            }
            // 校验空值
            checkCellNullValue(planVo, index, errorMsg);

            // 数据转换
            FinishedShipmentPlanAddDto planAddDto = FinishedShipmentPlanMapper.INSTANCE.easyPoiVo2AddDto(planVo);
            if (checkModel(modelViewDtoMap, errorMsg, index, colourGroupViewDtoMap, planAddDto)) {
                continue;
            }

            // 获取计划出库期
            DataReceiveWarehouseViewDto warehouseViewDto = warehouseViewMap.get(planAddDto.getWarehouseName());
            if (warehouseViewDto == null) {
                errorMsg.add("第" + index + "行数据，仓库不存在");
                continue;
            }
            if (planAddDto.getPlannedReceiptDate() != null) {
                planAddDto.setPlannedDeliveryDate(planAddDto.getPlannedReceiptDate().minusDays(warehouseViewDto.getAdvanceDays()));
            }
            planAddDto.setWarehouseId(warehouseViewDto.getId());
            // 物料确认状态
            String statusName = planVo.getMaterialPersonStatusName();
            planAddDto.setMaterialPersonStatus(MaterialStatusEnum.getCodeByName(statusName));
            planAddDtoList.add(planAddDto);
        }
        if (CollUtil.isNotEmpty(errorMsg)) {
            throw new ServiceException(String.join("\n", errorMsg));
        }

        if (CollUtil.isEmpty(planAddDtoList)) {
            throw new ServiceException("没有可以导入的数据");
        }

        return biz.batchAdd(planAddDtoList);
    }

    private static List<EasyPoiFinishedShipmentPlanVo> getPlanVos(MultipartFile file) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiFinishedShipmentPlanVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiFinishedShipmentPlanVo.class, params);
        } catch (Exception e) {
            throw new ServiceException("导入Excel出错");
        }
        if (CollUtil.isEmpty(importList)) {
            throw new ServiceException("没有可以导入的数据");
        }
        return importList;
    }

    /**
     *  校验ESCM ID
     *
     * @param importList 导入
     * @param uniqueEscmIds 唯一ESCM ID
     * @param escmIdCountMap ESCM ID计数
     * @param uniqueWarehouseNames 唯一仓库名称
     */
    private void checkEscmId(List<EasyPoiFinishedShipmentPlanVo> importList, Set<String> uniqueEscmIds,
                             Map<String, Long> escmIdCountMap, Set<String> uniqueWarehouseNames) {
        for (EasyPoiFinishedShipmentPlanVo vo : importList) {
            if (StrUtil.isNotBlank(vo.getEscmId())) {
                uniqueEscmIds.add(vo.getEscmId());
                escmIdCountMap.merge(vo.getEscmId(), 1L, Long::sum);
            }
            
            if (StrUtil.isNotBlank(vo.getWarehouseName())) {
                uniqueWarehouseNames.add(vo.getWarehouseName());
            }
        }

        List<String> duplicateEscmIds = escmIdCountMap.entrySet().stream().filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey).toList();

        if (CollUtil.isNotEmpty(duplicateEscmIds)) {
            String duplicateKeys = String.join(", ", duplicateEscmIds);
            throw new ServiceException("存在重复的 escmId: " + duplicateKeys);
        }
    }

    /**
     *  获取收货仓信息
     *
     * @param warehouseNameList 收货仓名称列表
     * @return {@link Map }<{@link String }, {@link Integer }>
     */
    private Map<String, DataReceiveWarehouseViewDto> getWarehouseViewMap(List<String> warehouseNameList) {
        List<DataReceiveWarehouseViewDto> warehouseViewDtoList = receiveWarehouseClient.queryList(DataReceiveWarehouseQueryDto
                .builder().nameList(warehouseNameList).build());
        if (CollUtil.isEmpty(warehouseViewDtoList)) {
            throw new ServiceException("未找到对应的收货仓");
        }
        Map<String, DataReceiveWarehouseViewDto> warehouseViewMap = new HashMap<>();
        for (DataReceiveWarehouseViewDto warehouseViewDto : warehouseViewDtoList) {
            if (warehouseViewDto.getAdvanceDays() == null) {
                warehouseViewDto.setAdvanceDays(0);
            }
            warehouseViewMap.put(warehouseViewDto.getName(), warehouseViewDto);
        }
        return warehouseViewMap;
    }


    /**
     *  检测计划款式信息
     *
     * @param planAddDto 计划
     * @param modelViewDtoMap 款号信息
     * @param errorMsg 错误信息
     * @param num 行数
     * @param colourGroupViewDtoMap 颜色组信息
     * @return boolean
     */
    private boolean checkModel(Map<String, ModelViewDto> modelViewDtoMap,
                               List<String> errorMsg, int num,
                               Map<String, ModelColourGroupViewDto> colourGroupViewDtoMap,
                               FinishedShipmentPlanAddDto planAddDto) {
        // 找到匹配的款号信息和货号信息
        ModelViewDto modelViewDto = modelViewDtoMap.get(planAddDto.getModelCode());
        if (modelViewDto == null) {
            errorMsg.add("第" + num + "行款号不存在");
            return true;
        }
        planAddDto.setBrandId(modelViewDto.getBrandId());
        planAddDto.setQuarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode());
        planAddDto.setStageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode());
        planAddDto.setModelId(modelViewDto.getId());
        // key值
        String articleNoKey = modelViewDto.getModelId() + "-" + planAddDto.getArticleNo();
        ModelColourGroupViewDto modelColourGroupViewDto = colourGroupViewDtoMap.get(articleNoKey);
        if (Optional.ofNullable(modelColourGroupViewDto).isEmpty()) {
            errorMsg.add("第" + num + "行货号不存在");
            return true;
        }
        planAddDto.setColourDetails(modelColourGroupViewDto.getColourDetails());

        return false;
    }

    /**
     * 校验空值
     *
     * @param planVo 导入计划
     * @param index 行数
     * @param errorMsg 错误信息
     */
    private void checkCellNullValue(EasyPoiFinishedShipmentPlanVo planVo, int index, List<String> errorMsg) {
        if (StrUtil.isBlank(planVo.getModelCode())) {
            errorMsg.add("第" + index + "行，款号为空");
        }
        if (StrUtil.isBlank(planVo.getArticleNo())) {
            errorMsg.add("第" + index + "行，货号为空");
        }
        if (StrUtil.isBlank(planVo.getPoNum())) {
            errorMsg.add("第" + index + "行，采购订单号为空");
        }
        if (StrUtil.isBlank(planVo.getRowNo())) {
            errorMsg.add("第" + index + "行，行号为空");
        }
        if (StrUtil.isBlank(planVo.getWarehouseName())) {
            errorMsg.add("第" + index + "行，仓库描述为空");
        }
        if (planVo.getOrderQuantity() == null) {
            errorMsg.add("第" + index + "行，订单数量为空");
        }
        if (planVo.getPlannedReceiptQuantity() == null) {
            errorMsg.add("第" + index + "行，计划入库量为空");
        }

    }


    /**
     *  获取色域信息
     *
     * @param modelIdList 款号列表
     * @return {@link Map }<{@link String }, {@link ModelColourGroupViewDto }>
     */
    private Map<String, ModelColourGroupViewDto> getColourMap(List<String> modelIdList) {
        List<ModelColourGroupViewDto> colourGroupViewDtoList = groupClient
                .queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(colourGroupViewDtoList)) {
            return new HashMap<>();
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
    private List<ModelViewDto> getModelViewDtoList(List<EasyPoiFinishedShipmentPlanVo> importList) {
        List<String> modelCodeList = importList.stream().map(EasyPoiFinishedShipmentPlanVo::getModelCode)
                .filter(StrUtil::isNotBlank).distinct().toList();

        if (CollUtil.isEmpty(modelCodeList)) {
            throw new ServiceException("导入数据款号不可为空");
        }
        // 查询大货款式信息
        List<String> dictCodeList = getDictCodeList();
        List<ModelViewDto> modelList = modelClient.queryList(ModelQueryDto
                .builder().modelCodeList(modelCodeList).stageDictionaryDetailCodeList(dictCodeList).build());
        if (CollUtil.isEmpty(modelList)) {
            throw new ServiceException("未查询到款式信息");
        }
        return modelList;
    }

    /**
     * 款式阶段列表
     *
     * @return {@link List }<{@link String }>
     */
    private List<String> getDictCodeList() {
        List<DataDictionaryDetailViewDto> detailViewDtoList = dataClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode())
                .noMemo("1").build());
        if (CollUtil.isEmpty(detailViewDtoList)) {
            throw new ServiceException("未查询到款式阶段");
        }
        return detailViewDtoList.stream()
                .map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
    }


    /**
     *
     *  导出计划
     *
     * @param queryDto 查询
     * @param response 响应
     */
    @Override
    public void exportPlan(FinishedShipmentPlanQueryDto queryDto, HttpServletResponse response) {
        PageInfo<FinishedShipmentPlanViewDto> viewDtoPageInfo = this.queryFinishedShipmentPlanPage(queryDto);
        if (viewDtoPageInfo == null) {
            throw new ServiceException("未查询到计划");
        }

        List<EasyPoiFinishedShipmentPlanVo> shipmentPlanVos = FinishedShipmentPlanMapper.INSTANCE.viewDtoList2EasyPoiVo(viewDtoPageInfo.getList());
        ExcelUtil.exportExcel(shipmentPlanVos, "出货计划", EasyPoiFinishedShipmentPlanVo.class, response);

    }

    /**
     *  查询计划
     *
     * @param queryDto 查询
     * @return {@link PageInfo }<{@link FinishedShipmentPlanViewDto }>
     */
    @Override
    public PageInfo<FinishedShipmentPlanViewDto> queryFinishedShipmentPlanPage(FinishedShipmentPlanQueryDto queryDto) {
        PageInfo<FinishedShipmentPlanViewDto> planPage = biz.queryFinishedShipmentPlanPage(queryDto);
        if (planPage == null) {
            return null;
        }
        List<FinishedShipmentPlanViewDto> planPageList = planPage.getList();

        // 提取款式主键
        initResult(planPageList);

        return planPage;
    }


    /**
     *  初始化结果
     *
     * @param planPageList 列表
     */
    private void initResult(List<FinishedShipmentPlanViewDto> planPageList) {
        List<String> modelIdList = planPageList.stream().map(FinishedShipmentPlanViewDto::getModelId).distinct().toList();
        ModelQueryDto modelQueryDto = ModelQueryDto.builder().idList(modelIdList).build();
        List<ModelViewDto> modelViewDtoList = modelClient.queryList(modelQueryDto);
        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelViewDtoList)) {
            modelViewDtoMap = modelViewDtoList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }
        for (FinishedShipmentPlanViewDto plan : planPageList) {
            ModelViewDto modelViewDto = modelViewDtoMap.get(plan.getModelId());
            if (modelViewDto != null) {
                plan.setBrandName(modelViewDto.getBrandName());
                plan.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                plan.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
            }
            plan.setMaterialPersonStatusName(MaterialStatusEnum.getNameByCode(plan.getMaterialPersonStatus()));

        }
    }


    /**
     * PDA-成品仓出库
     *
     * @param modifyDto 修改
     * @return {@link Boolean }
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean finishedDelivery(FinishedShipmentPlanModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getPackingAreaIdList())) {
            throw new ServiceException("请提供出库数据");
        }

        // 查询成品仓出库计划
        FinishedShipmentPlan shipmentPlan = biz.queryById(modifyDto.getId());
        if (shipmentPlan == null) {
            throw new ServiceException("未查询到计划");
        }
        if (shipmentPlan.getFinishStatus()) {
            throw new ServiceException("改计划已完成，请勿重复操作！");
        }

        // 查询装箱区列表
        List<PackingArea> packingAreaList = packingAreaBiz.queryList(PackingAreaQueryDto
                .builder().idList(modifyDto.getPackingAreaIdList()).stockStatus(StockStatusEnum.IN_STOCK.getCode()).build());
        if (CollUtil.isEmpty(packingAreaList)) {
            throw new ServiceException("未查询到装箱区数据");
        }

        // 获取出库数量跟订单数进行对比计算还需要出库多少件数
        Integer orderQuantity = shipmentPlan.getOrderQuantity();
        Integer deliveryQuantity = Optional.ofNullable(shipmentPlan.getDeliveryQuantity()).orElse(0);
        int surplusQuantity = orderQuantity - deliveryQuantity;

        // 累计箱数
        Integer deliveryCaseNumber = Optional.ofNullable(shipmentPlan.getDeliveryCaseNumber()).orElse(0);
        List<PackingArea> updatePackingAreaList = new ArrayList<>();
        for (PackingArea packingArea : packingAreaList) {
            // 判断当前数据库存在的装箱区数量是否还有容量：装箱量-出库量
            Integer packingQuantity = packingArea.getPackingQuantity();
            Integer outQuantity = Optional.ofNullable(packingArea.getOutQuantity()).orElse(0);
            packingQuantity -= outQuantity;
            if (packingQuantity <= 0) {
                continue;
            }

            // 计算实际使用的出库量
            int usedQuantity = Math.min(surplusQuantity, packingQuantity);

            // 然后累加出库数量，累减剩余数量，然后剩余数量减完为0则结束循环
            surplusQuantity -= usedQuantity;
            deliveryQuantity += usedQuantity;
            deliveryCaseNumber++;

            packingArea.setOutQuantity(usedQuantity);

            if (packingQuantity == usedQuantity) {
                packingArea.setOutStatus(true);
            }

            updatePackingAreaList.add(packingArea);
            if (surplusQuantity <= 0) {
                break;
            }
        }
        // 当订单数== 已出库数时，则修改计划为完成
        FinishedShipmentPlanModifyDto modify = FinishedShipmentPlanModifyDto.builder()
                .id(shipmentPlan.getId())
                .deliveryQuantity(deliveryQuantity)
                .deliveryCaseNumber(deliveryCaseNumber).deliveryStatus(true).build();
        if (orderQuantity.equals(deliveryQuantity)) {
            modify.setFinishStatus(true);
        }

        if (CollUtil.isNotEmpty(updatePackingAreaList)) {
            packingAreaBiz.updateBatchById(updatePackingAreaList);
        }
        return biz.update(modify);
    }
}
