package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.data.MaterialType;
import com.cnatii.mom.common.enums.wms.DeliveryMaterialType;
import com.cnatii.mom.common.product.dto.add.TableUpdateColumnLogAddDto;
import com.cnatii.mom.common.product.dto.modify.PreSampleMaterialManagementModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.PreJobViewDto;
import com.cnatii.mom.common.product.dto.view.PreSampleMaterialManagementViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.TableUpdateColumnLogMapper;
import com.cnatii.mom.product.service.PreSampleMaterialManagementService;
import com.cnatii.mom.product.service.TableUpdateColumnLogService;
import com.cnatii.mom.product.vo.output.TableUpdateColumnLogGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 封样物料管理 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Service
@RequiredArgsConstructor
public class PreSampleMaterialManagementServiceImpl implements PreSampleMaterialManagementService {

    private final PreSampleMaterialManagementBiz biz;
    private final PreJobBiz preJobBiz;
    private final PrePlanSizeBiz prePlanSizeBiz;
    private final ModelBiz modelBiz;
    private final TableUpdateColumnLogBiz tableUpdateColumnLogBiz;

    @Resource
    private TableUpdateColumnLogService tableUpdateColumnLogService;


    /**
     * 分页查询封样物料管理列表
     * @param queryPreSampleMaterialManagementDto
     * @return
     */
    @Override
    public PageInfo<PreSampleMaterialManagementViewDto> queryPreSampleMaterialManagementPage(PreSampleMaterialManagementQueryDto queryPreSampleMaterialManagementDto) {

        // 款号查询
        if (StrUtil.isNotBlank(queryPreSampleMaterialManagementDto.getLikeModelCode())){
            List<Model> models = modelBiz.queryList(ModelQueryDto.builder().likeModelCode(queryPreSampleMaterialManagementDto.getLikeModelCode()).build());
            if (CollUtil.isEmpty(models)){
                return null;
            }
            queryPreSampleMaterialManagementDto.setModelIdList(models.stream().map(Model::getId).toList());
        }

        PageInfo<PreSampleMaterialManagementViewDto> preSampleMaterialManagementViewDtoPageInfo = biz.queryPreSampleMaterialManagementPage(queryPreSampleMaterialManagementDto);
        if (preSampleMaterialManagementViewDtoPageInfo == null){
            return null;
        }
        List<String> preJobIdList = preSampleMaterialManagementViewDtoPageInfo.getList().stream().map(PreSampleMaterialManagementViewDto::getPreJobId).distinct().toList();
        List<String> modelIdList = preSampleMaterialManagementViewDtoPageInfo.getList().stream().map(PreSampleMaterialManagementViewDto::getModelId).distinct().toList();
        List<PreJob> preJobs = preJobBiz.queryList(PreJobQueryDto.builder()
                .idList(preJobIdList)
                .build());
        Map<String, Model> modelMap = new HashMap<>();
        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        if (CollUtil.isNotEmpty(models)){
            modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
        }


        // 1.查询产前会任务尺码数据
        Map<String, List<PrePlanSize>> prePlanSizeMap = new HashMap<>();
        List<PrePlanSize> prePlanSizes = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().preJobIdList(preJobIdList).build());
        if (CollUtil.isNotEmpty(prePlanSizes)) {
            prePlanSizeMap = prePlanSizes.stream().collect(Collectors.groupingBy(PrePlanSize::getPreJobId));
        }

        // 2.查询产前任务
        Map<String, PreJob> preJobMap = new HashMap<>();
        if (CollUtil.isNotEmpty(preJobs)){
            preJobMap = preJobs.stream().collect(Collectors.toMap(PreJob::getId, Function.identity()));
        }

        // 封装数据
        Map<String, PreJob> finalPreJobMap = preJobMap;
        Map<String, List<PrePlanSize>> finalPrePlanSizeMap = prePlanSizeMap;
        Map<String, Model> finalModelMap = modelMap;
        preSampleMaterialManagementViewDtoPageInfo.getList().forEach(preSampleMaterialManagementViewDto -> {
            if (finalPreJobMap.containsKey(preSampleMaterialManagementViewDto.getPreJobId())){
                PreJob preJob = finalPreJobMap.get(preSampleMaterialManagementViewDto.getPreJobId());
                preSampleMaterialManagementViewDto.setRequiredDate(preJob.getRequiredDate());
                preSampleMaterialManagementViewDto.setColor(preJob.getColor());
            }
            preSampleMaterialManagementViewDto.setMaterialTypeName(MaterialType.getNameByCode(preSampleMaterialManagementViewDto.getMaterialType()));
            if (finalPrePlanSizeMap.containsKey(preSampleMaterialManagementViewDto.getPreJobId())){
                String taskSizeNumbers = finalPrePlanSizeMap.get(preSampleMaterialManagementViewDto.getPreJobId())
                        .stream()
                        .map(prePlanSize -> prePlanSize.getMeasure() + "-" + prePlanSize.getSumNum())
                        .collect(Collectors.joining(","));
                preSampleMaterialManagementViewDto.setTaskSizeNumbers(taskSizeNumbers);
            }
            if (finalModelMap.containsKey(preSampleMaterialManagementViewDto.getModelId())){
                Model model = finalModelMap.get(preSampleMaterialManagementViewDto.getModelId());
                preSampleMaterialManagementViewDto.setModelCode(model.getModelCode());
                preSampleMaterialManagementViewDto.setStyleClassifyName(model.getStyleClassifyName());
            }
        });

        return preSampleMaterialManagementViewDtoPageInfo;
    }

    /**
     * 修改
     * @param modifyJSON
     * @return
     */
    @Override
    public Boolean update(JSONObject modifyJSON) {

        PreSampleMaterialManagementModifyDto modifyDto = modifyJSON.toJavaObject(PreSampleMaterialManagementModifyDto.class);

        if (CollUtil.isEmpty(modifyDto.getIdList()) && modifyDto.getId() != null){
            modifyDto.setIdList(List.of(modifyDto.getId()));
        }
        // 批量修改
        List<PreSampleMaterialManagement> preSampleMaterialManagements = biz.queryList(PreSampleMaterialManagementQueryDto.builder().idList(modifyDto.getIdList()).build());

        // 1.查询产前会任务尺码数据
        Map<String, Integer> prePlanSizeMap = new HashMap<>();
        List<String> preJobIdList = preSampleMaterialManagements.stream().map(PreSampleMaterialManagement::getPreJobId).distinct().toList();
        List<PrePlanSize> prePlanSizes = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().preJobIdList(preJobIdList).build());
        if (CollUtil.isNotEmpty(prePlanSizes)) {
            prePlanSizeMap.putAll(prePlanSizes.stream().collect(Collectors.groupingBy(PrePlanSize::getPreJobId,Collectors.summingInt(PrePlanSize::getSumNum))));
        }


        //字段编辑更新记录
        List<TableUpdateColumnLogAddDto> columnLogAddDtoList = new ArrayList<>();


        AtomicBoolean atomicBoolean = new AtomicBoolean(true);

        preSampleMaterialManagements.forEach(preSampleMaterialManagement -> {

            UpdateWrapper<PreSampleMaterialManagement> managementUpdateWrapper = new UpdateWrapper<>();
            managementUpdateWrapper.eq("id", preSampleMaterialManagement.getId());
            AtomicBoolean isUpdateBoolean = new AtomicBoolean(false);


            //封样单件用量
            handleSealedSampleAmountUsed(modifyDto, preSampleMaterialManagement, modifyJSON, columnLogAddDtoList, managementUpdateWrapper,isUpdateBoolean);

            //印绣花检测
            handleEmbroideryDetection(modifyDto, preSampleMaterialManagement, modifyJSON, columnLogAddDtoList, managementUpdateWrapper,isUpdateBoolean);

            //指定缸号
            handleSpecifyCylinderNumber(modifyDto, preSampleMaterialManagement, modifyJSON, columnLogAddDtoList, managementUpdateWrapper,isUpdateBoolean);

            //预计来料日期
            handleExpectedDeliveryDate(modifyDto, preSampleMaterialManagement, modifyJSON, columnLogAddDtoList, managementUpdateWrapper,isUpdateBoolean);

            //发料日期
            handleIssueDeliveryDate(modifyDto, preSampleMaterialManagement, modifyJSON, columnLogAddDtoList, managementUpdateWrapper,isUpdateBoolean);

            // 到料日期有修改
            handleDeliveryDate(modifyDto, preSampleMaterialManagement, modifyJSON, columnLogAddDtoList, managementUpdateWrapper,isUpdateBoolean);

            //每色组用量
            handleColorGroupUsed(modifyDto,preSampleMaterialManagement, modifyJSON, prePlanSizeMap, columnLogAddDtoList, managementUpdateWrapper,isUpdateBoolean);


            if (modifyJSON.containsKey("memo")){
                managementUpdateWrapper.set("memo",modifyDto.getMemo());
                isUpdateBoolean.set(true);
            }

            if (isUpdateBoolean.get()){
                boolean update = biz.update(managementUpdateWrapper);
                atomicBoolean.set(update);
            }
        });


        if (CollUtil.isNotEmpty(columnLogAddDtoList)){
            tableUpdateColumnLogBiz.batchAdd(columnLogAddDtoList);
        }

        return atomicBoolean.get();
    }

    /**
     * 查询字段更改记录
     * @param materialManagementDto
     * @return
     */
    @Override
    public List<TableUpdateColumnLogGetVo> queryUpdateColumnLogList(PreSampleMaterialManagementQueryDto materialManagementDto) {

        if (StrUtil.isBlank(materialManagementDto.getId())){
            throw new ServiceException("请选择要查询的记录");
        }


        TableUpdateColumnLogQueryDto logQueryDto = TableUpdateColumnLogQueryDto.builder()
                .businessId(materialManagementDto.getId())
                .businessTable("PreSampleMaterialManagement")
                .build();
        logQueryDto.setSortColumn("+id");

        return tableUpdateColumnLogService.queryUpdateColumnLogList(logQueryDto);


    }

    private static void handleColorGroupUsed(PreSampleMaterialManagementModifyDto modifyDto,PreSampleMaterialManagement preSampleMaterialManagement, JSONObject modifyJSON, Map<String, Integer> prePlanSizeMap, List<TableUpdateColumnLogAddDto> columnLogAddDtoList, UpdateWrapper<PreSampleMaterialManagement> managementUpdateWrapper,AtomicBoolean isUpdateBoolean) {


        if (modifyJSON.containsKey("colorGroupUsed")){
            String updateBeforeColorGroupUsed = getUpdateContent(preSampleMaterialManagement.getColorGroupUsed());
            String updateAfterColorGroupUsed = getUpdateContent(modifyDto.getColorGroupUsed());

            if (!Objects.equals(updateBeforeColorGroupUsed, updateAfterColorGroupUsed)){
                String updateColumn = "colorGroupUsed";
                String updateColumnName = "每色组用量";
                handleTableUpdateColumnLogAddLog(preSampleMaterialManagement, columnLogAddDtoList, updateColumn, updateColumnName, updateBeforeColorGroupUsed, updateAfterColorGroupUsed);

                managementUpdateWrapper.set("color_group_used", modifyDto.getColorGroupUsed());
                preSampleMaterialManagement.setColorGroupUsed(modifyDto.getColorGroupUsed());

                isUpdateBoolean.set(true);
            }

        }else if (modifyJSON.containsKey("sealedSampleAmountUsed")
                || modifyJSON.containsKey("embroideryDetection")){

            String colorGroupUsed = "";
            Integer sizeNum = prePlanSizeMap.get(preSampleMaterialManagement.getPreJobId());
            if (preSampleMaterialManagement.getSealedSampleAmountUsed() != null && preSampleMaterialManagement.getEmbroideryDetection() != null){
                //统一使用封样单件用量
                colorGroupUsed = BigDecimal.valueOf(sizeNum).multiply(preSampleMaterialManagement.getSealedSampleAmountUsed())
                        + StringUtils.defaultIfBlank(preSampleMaterialManagement.getSealedUnit(),"M")
                        +"+"
                        //默认单位为M
                        +preSampleMaterialManagement.getEmbroideryDetection()+ StringUtils.defaultIfBlank(preSampleMaterialManagement.getSealedUnit(),"M")
                        + "(印绣花)";
            }
            String updateBeforeColorGroupUsed = getUpdateContent(preSampleMaterialManagement.getColorGroupUsed());
            String updateAfterColorGroupUsed = getUpdateContent(colorGroupUsed);
            if (!Objects.equals(updateBeforeColorGroupUsed,updateAfterColorGroupUsed)){
                String updateColumn = "colorGroupUsed";
                String updateColumnName = "每色组用量";
                handleTableUpdateColumnLogAddLog(preSampleMaterialManagement, columnLogAddDtoList, updateColumn, updateColumnName, updateBeforeColorGroupUsed, updateAfterColorGroupUsed);

                managementUpdateWrapper.set("color_group_used",colorGroupUsed);

                isUpdateBoolean.set(true);

            }
        }
    }

    private static void handleDeliveryDate(PreSampleMaterialManagementModifyDto modifyDto, PreSampleMaterialManagement preSampleMaterialManagement, JSONObject modifyJSON, List<TableUpdateColumnLogAddDto> columnLogAddDtoList, UpdateWrapper<PreSampleMaterialManagement> managementUpdateWrapper,AtomicBoolean isUpdateBoolean) {
        String deliveryDateColumn = "deliveryDate";
        if (modifyJSON.containsKey(deliveryDateColumn)){
            String updateBeforeDeliveryDate = getUpdateContent(preSampleMaterialManagement.getDeliveryDate());
            String updateAfterDeliveryDate = getUpdateContent(modifyDto.getDeliveryDate());
            if (!Objects.equals(updateBeforeDeliveryDate, updateAfterDeliveryDate)){
                String updateColumnName = "到料时间";
                handleTableUpdateColumnLogAddLog(preSampleMaterialManagement, columnLogAddDtoList, deliveryDateColumn, updateColumnName, updateBeforeDeliveryDate, updateAfterDeliveryDate);

                managementUpdateWrapper.set("delivery_date", modifyDto.getDeliveryDate());
                managementUpdateWrapper.set("delivery_date_edit_time",LocalDateTime.now());
                preSampleMaterialManagement.setDeliveryDate(modifyDto.getDeliveryDate());

                isUpdateBoolean.set(true);

            }
        }
    }

    private static void handleIssueDeliveryDate(PreSampleMaterialManagementModifyDto modifyDto, PreSampleMaterialManagement preSampleMaterialManagement, JSONObject modifyJSON, List<TableUpdateColumnLogAddDto> columnLogAddDtoList, UpdateWrapper<PreSampleMaterialManagement> managementUpdateWrapper,AtomicBoolean isUpdateBoolean) {
        String issueDeliveryDateColumn = "issueDeliveryDate";
        if (modifyJSON.containsKey(issueDeliveryDateColumn)){
            String updateBeforeIssueDeliveryDate = getUpdateContent(preSampleMaterialManagement.getIssueDeliveryDate());
            String updateAfterIssueDeliveryDate = getUpdateContent(modifyDto.getIssueDeliveryDate());
            if (!Objects.equals(updateBeforeIssueDeliveryDate, updateAfterIssueDeliveryDate)){
                String updateColumnName = "发料时间";
                handleTableUpdateColumnLogAddLog(preSampleMaterialManagement, columnLogAddDtoList, issueDeliveryDateColumn, updateColumnName, updateBeforeIssueDeliveryDate, updateAfterIssueDeliveryDate);

                managementUpdateWrapper.set("issue_delivery_date", modifyDto.getIssueDeliveryDate());
                preSampleMaterialManagement.setIssueDeliveryDate(modifyDto.getIssueDeliveryDate());

                isUpdateBoolean.set(true);

            }

        }
    }

    private static void handleExpectedDeliveryDate(PreSampleMaterialManagementModifyDto modifyDto, PreSampleMaterialManagement preSampleMaterialManagement, JSONObject modifyJSON, List<TableUpdateColumnLogAddDto> columnLogAddDtoList, UpdateWrapper<PreSampleMaterialManagement> managementUpdateWrapper,AtomicBoolean isUpdateBoolean) {
        String expectedDeliveryDateColumn = "expectedDeliveryDate";
        if (modifyJSON.containsKey(expectedDeliveryDateColumn)){
            String updateBeforeExpectedDeliveryDate = getUpdateContent(preSampleMaterialManagement.getExpectedDeliveryDate());
            String updateAfterExpectedDeliveryDate = getUpdateContent(modifyDto.getExpectedDeliveryDate());
            if (!Objects.equals(updateBeforeExpectedDeliveryDate, updateAfterExpectedDeliveryDate)){
                String updateColumnName = "封样单件用量";
                handleTableUpdateColumnLogAddLog(preSampleMaterialManagement, columnLogAddDtoList, expectedDeliveryDateColumn, updateColumnName, updateBeforeExpectedDeliveryDate, updateAfterExpectedDeliveryDate);

                managementUpdateWrapper.set("expected_delivery_date", modifyDto.getExpectedDeliveryDate());
                managementUpdateWrapper.set("expected_delivery_date_edit_time",LocalDateTime.now());
                preSampleMaterialManagement.setExpectedDeliveryDate(modifyDto.getExpectedDeliveryDate());

                isUpdateBoolean.set(true);

            }
        }
    }

    private static void handleSpecifyCylinderNumber(PreSampleMaterialManagementModifyDto modifyDto, PreSampleMaterialManagement preSampleMaterialManagement, JSONObject modifyJSON, List<TableUpdateColumnLogAddDto> columnLogAddDtoList, UpdateWrapper<PreSampleMaterialManagement> managementUpdateWrapper,AtomicBoolean isUpdateBoolean) {
        String SpecifyCylinderNumberColumn = "specifyCylinderNumber";
        if (modifyJSON.containsKey(SpecifyCylinderNumberColumn)){
            String updateBeforeSpecifyCylinderNumber = getUpdateContent(preSampleMaterialManagement.getSpecifyCylinderNumber());
            String updateAfterSpecifyCylinderNumber = getUpdateContent(modifyDto.getSpecifyCylinderNumber());
            if (!Objects.equals(updateBeforeSpecifyCylinderNumber, updateAfterSpecifyCylinderNumber)){
                String updateColumnName = "指定缸号";
                handleTableUpdateColumnLogAddLog(preSampleMaterialManagement, columnLogAddDtoList, SpecifyCylinderNumberColumn, updateColumnName, updateBeforeSpecifyCylinderNumber, updateAfterSpecifyCylinderNumber);

                managementUpdateWrapper.set("specify_cylinder_number", modifyDto.getSpecifyCylinderNumber());
                managementUpdateWrapper.set("specify_cylinder_number_edit_time",LocalDateTime.now());
                preSampleMaterialManagement.setSpecifyCylinderNumber(modifyDto.getSpecifyCylinderNumber());

                isUpdateBoolean.set(true);

            }

        }
    }

    private static void handleEmbroideryDetection(PreSampleMaterialManagementModifyDto modifyDto, PreSampleMaterialManagement preSampleMaterialManagement, JSONObject modifyJSON, List<TableUpdateColumnLogAddDto> columnLogAddDtoList, UpdateWrapper<PreSampleMaterialManagement> managementUpdateWrapper,AtomicBoolean isUpdateBoolean) {
        String embroideryDetectionColumn = "embroideryDetection";
        if (modifyJSON.containsKey(embroideryDetectionColumn)) {
            String updateBeforeEmbroideryDetection = getUpdateContent(preSampleMaterialManagement.getEmbroideryDetection());
            String updateAfterEmbroideryDetection = getUpdateContent(modifyDto.getEmbroideryDetection());
            if(!Objects.equals(updateBeforeEmbroideryDetection, updateAfterEmbroideryDetection)){
                String updateColumnName = "印绣花检测";
                handleTableUpdateColumnLogAddLog(preSampleMaterialManagement, columnLogAddDtoList, embroideryDetectionColumn, updateColumnName, updateBeforeEmbroideryDetection, updateAfterEmbroideryDetection);

                managementUpdateWrapper.set("embroidery_detection", modifyDto.getEmbroideryDetection());
                preSampleMaterialManagement.setEmbroideryDetection(modifyDto.getEmbroideryDetection());

                isUpdateBoolean.set(true);

            }

        }
    }

    private static void handleSealedSampleAmountUsed(PreSampleMaterialManagementModifyDto modifyDto, PreSampleMaterialManagement preSampleMaterialManagement, JSONObject modifyJSON, List<TableUpdateColumnLogAddDto> columnLogAddDtoList, UpdateWrapper<PreSampleMaterialManagement> managementUpdateWrapper,AtomicBoolean isUpdateBoolean) {
        String sealedSampleAmountUsedColumn = "sealedSampleAmountUsed";
        if (modifyJSON.containsKey(sealedSampleAmountUsedColumn)){
            BigDecimal updateBeforeSealedSampleAmountUsed = getUpdateBigDecimalContent(preSampleMaterialManagement.getSealedSampleAmountUsed());
            BigDecimal updateAfterSealedSampleAmountUsed = getUpdateBigDecimalContent(modifyDto.getSealedSampleAmountUsed());
            if (updateBeforeSealedSampleAmountUsed.compareTo(updateAfterSealedSampleAmountUsed) != 0){
                String updateColumnName = "封样单件用量";
                handleTableUpdateColumnLogAddLog(preSampleMaterialManagement, columnLogAddDtoList, sealedSampleAmountUsedColumn, updateColumnName, updateBeforeSealedSampleAmountUsed.toString(), updateAfterSealedSampleAmountUsed.toString());

                managementUpdateWrapper.set("sealed_sample_amount_used", modifyDto.getSealedSampleAmountUsed());
                preSampleMaterialManagement.setSealedSampleAmountUsed(modifyDto.getSealedSampleAmountUsed());

                isUpdateBoolean.set(true);
            }
        }


        String sealedUnit = "sealedUnit";
        if (modifyJSON.containsKey(sealedUnit)){
            String updateBeforeSealedUnit = getUpdateContent(preSampleMaterialManagement.getSealedUnit());

            //默认单位 M
            String updateAfterSealedUnit = getUpdateContent(modifyDto.getSealedUnit());
            if (StrUtil.isBlank(updateAfterSealedUnit)){
                updateAfterSealedUnit = "M";
            }

            if (updateBeforeSealedUnit.compareTo(updateAfterSealedUnit) != 0){
                String updateColumnName = "封样单件用量单位";
                handleTableUpdateColumnLogAddLog(preSampleMaterialManagement, columnLogAddDtoList, sealedUnit, updateColumnName,updateBeforeSealedUnit , updateAfterSealedUnit);

                managementUpdateWrapper.set("sealed_unit", modifyDto.getSealedUnit());
                preSampleMaterialManagement.setSealedUnit(modifyDto.getSealedUnit());
                isUpdateBoolean.set(true);
            }
        }

    }

    private static String getUpdateContent(Object updateContent) {
        return updateContent == null ? "" : updateContent.toString();
    }

    private static BigDecimal getUpdateBigDecimalContent(BigDecimal updateContent) {
        return updateContent == null ? BigDecimal.ZERO : updateContent;
    }


    /**
     * 修改更新新增记录日志
     * @param preSampleMaterialManagement
     * @param columnLogAddDtoList
     * @param updateColumn
     * @param updateColumnName
     * @param updateBefore
     * @param updateAfter
     */
    private static void handleTableUpdateColumnLogAddLog(PreSampleMaterialManagement preSampleMaterialManagement,
                                                         List<TableUpdateColumnLogAddDto> columnLogAddDtoList,
                                                         String updateColumn,
                                                         String updateColumnName,
                                                         String updateBefore,
                                                         String updateAfter) {
        columnLogAddDtoList.add(TableUpdateColumnLogAddDto.builder()
                .businessId(preSampleMaterialManagement.getId())
                .businessTable("PreSampleMaterialManagement")
                .updateColumn(updateColumn)
                .updateColumnName(updateColumnName)
                .updateBefore(updateBefore)
                .updateAfter(updateAfter)
                .build());
    }
}
