package com.cnatii.mom.crop.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.crop.dto.add.AllocationCropBedAddDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormAllocationQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFromAllQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFromAllViewDto;
import com.cnatii.mom.common.data.client.DataDeviceClient;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import com.cnatii.mom.common.enums.crop.*;
import com.cnatii.mom.common.product.client.ProductModelBomClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.crop.biz.CropInstructFormBiz;
import com.cnatii.mom.crop.biz.InstructFormAllocationBiz;
import com.cnatii.mom.crop.biz.InstructFromAllBiz;
import com.cnatii.mom.crop.entity.CropInstructForm;
import com.cnatii.mom.crop.entity.InstructFormAllocation;
import com.cnatii.mom.crop.entity.InstructFromAll;
import com.cnatii.mom.crop.mapper.InstructFromAllMapper;
import com.cnatii.mom.crop.service.InstructFromAllService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁剪指令任务表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-11-10
 */
@Service
public class InstructFromAllServiceImpl implements InstructFromAllService {

    private final InstructFromAllBiz biz;

    private final ProductModelClient productModelClient;

    private final CropInstructFormBiz cropInstructFormBiz;

    private final ProductModelBomClient productModelBomClient;

    private final DataDeviceClient dataDeviceClient;

    private final InstructFormAllocationBiz instructFormAllocationBiz;

    @Autowired
    public InstructFromAllServiceImpl(InstructFromAllBiz biz, ProductModelClient productModelClient, CropInstructFormBiz cropInstructFormBiz, ProductModelBomClient productModelBomClient, DataDeviceClient dataDeviceClient, InstructFormAllocationBiz instructFormAllocationBiz) {
        this.biz = biz;
        this.productModelClient = productModelClient;
        this.cropInstructFormBiz = cropInstructFormBiz;
        this.productModelBomClient = productModelBomClient;
        this.dataDeviceClient = dataDeviceClient;
        this.instructFormAllocationBiz = instructFormAllocationBiz;
    }

    /**
     * 分页查询裁剪指令单    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link InstructFromAllViewDto}>
     */
    @Override
    public PageInfo<InstructFromAllViewDto> queryPage(InstructFromAllQueryDto queryDto) {

        if (queryDto.getSpreaderPrintStatus() != null) {
            if (queryDto.getSpreaderPrintStatus().equals(SpreaderPrintStatus.WAITALLOCATION.getValue())) {
                //未拉布直接查未拉布
                queryDto.setSpreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue());
            } else if (queryDto.getSpreaderPrintStatus().equals(SpreaderPrintStatus.WAITSPREADER.getValue())) {
                //已拉布未打菲  ---> 已拉布 、且未打菲
                queryDto.setSpreaderStatusList(Arrays.asList(SpreaderStatus.ONSPREADER.getValue().byteValue(), SpreaderStatus.PARTSPREADER.getValue().byteValue()));
                queryDto.setTicketPrintStatus(TicketPrintStatus.UNPRINTED.getValue());
            } else if (queryDto.getSpreaderPrintStatus().equals(SpreaderPrintStatus.ONSPREADER.getValue())) {
                //已拉布已打菲 ---> 已拉布、部分打菲、全部打菲
                queryDto.setSpreaderStatusList(Arrays.asList(SpreaderStatus.ONSPREADER.getValue().byteValue(), SpreaderStatus.PARTSPREADER.getValue().byteValue()));
                queryDto.setTicketPrintStatusList(Arrays.asList(TicketPrintStatus.PARTIAL_PRINTING.getValue(), TicketPrintStatus.PRINT_ALL.getValue()));

            }
        }

        //流水id是任务单的
        if (queryDto.getFlowingId() != null) {
            List<CropInstructForm> instructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().flowingId(queryDto.getFlowingId()).build());
            if (CollUtil.isNotEmpty(instructFormList)) {
                List<String> cropInstructFormAllIdList = instructFormList.stream().map(CropInstructForm::getCropInstructFormAllId).filter(Objects::nonNull).toList();
                queryDto.setIdList(cropInstructFormAllIdList);
            } else {
                return null;
            }
        }

        PageInfo<InstructFromAllViewDto> pageInfo = biz.queryInstructFromAllPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 通过主键查询裁剪指令单
     *
     * @param id id
     * @return {@link InstructFromAllViewDto}
     */
    @Override
    public InstructFromAllViewDto queryById(String id) {
        InstructFromAll instructFromAll = biz.queryById(id);
        if (instructFromAll == null) {
            return null;
        }

        InstructFromAllViewDto viewDto = InstructFromAllMapper.INSTANCE.entity2ViewDto(instructFromAll);
        initVoResult(viewDto);
        return viewDto;
    }

    /**
     * 裁剪分配
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean allocationCropBed(AllocationCropBedAddDto addDto) {


        //与产品确认该数据写死
        String deviceTypeId = "1712750409277222913";

        List<DataDeviceViewDto> dataDeviceViewDtoList = dataDeviceClient.queryDeviceList(DataDeviceQueryDto.builder().deviceTypeId(deviceTypeId).build());
        Map<String, String> deviceMap = null;
        if (CollUtil.isNotEmpty(dataDeviceViewDtoList)) {
            deviceMap = dataDeviceViewDtoList.stream().collect(Collectors.toMap(DataDeviceViewDto::getDeviceCode, DataDeviceViewDto::getDeviceName));
        }

        //修改裁剪任务单(注: 老的数据是查询裁剪任务的分配，新的功能兼容老的功能，新的功能查询裁剪任务分配表数据)
        List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().cropInstructFormAllIdList(addDto.getIdList()).build());
        if (CollUtil.isNotEmpty(cropInstructFormList)) {
            handle(addDto, cropInstructFormList, deviceMap);


        } else {
            //修改裁剪指令单分配优化
            handle(addDto, deviceMap);
        }

        //修改裁剪指令单
        List<InstructFromAll> instructFromAllList = biz.queryList(InstructFromAllQueryDto.builder().idList(addDto.getIdList()).build());
        if (CollUtil.isNotEmpty(instructFromAllList)) {
            for (InstructFromAll instructFromAll : instructFromAllList) {
                if (CollUtil.isNotEmpty(addDto.getSpreaderTime())) {
                    instructFromAll.setSpreaderStartTime(LocalDateTime.parse(addDto.getSpreaderTime().get(0), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
                    instructFromAll.setSpreaderEndTime(LocalDateTime.parse(addDto.getSpreaderTime().get(1), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
                }
                if (CollUtil.isNotEmpty(addDto.getCropTime())) {
                    instructFromAll.setCropStartTime(LocalDateTime.parse(addDto.getCropTime().get(0), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
                    instructFromAll.setCropEndTime(LocalDateTime.parse(addDto.getCropTime().get(1), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
                }
                instructFromAll.setSpreaderId(addDto.getSpreaderId());
                if (CollUtil.isNotEmpty(deviceMap)) {
                    instructFromAll.setSpreaderName(deviceMap.get(addDto.getSpreaderId()));
                }
                instructFromAll.setSpreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue());
            }
        }

        return biz.updateBatchById(instructFromAllList);
    }

    private void handle(AllocationCropBedAddDto addDto, Map<String, String> deviceMap) {
        List<InstructFormAllocation> instructFormAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().cropInstructFormAllIdList(addDto.getIdList()).build());
        if (CollUtil.isNotEmpty(instructFormAllocations)) {
            Map<String, String> finalDeviceMap = deviceMap;
            instructFormAllocations.forEach(f -> {

                if (CollUtil.isNotEmpty(addDto.getSpreaderTime())) {
                    f.setSpreaderStartTime(LocalDateTime.parse(addDto.getSpreaderTime().get(0), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
                    f.setSpreaderEndTime(LocalDateTime.parse(addDto.getSpreaderTime().get(1), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
                }
                if (CollUtil.isNotEmpty(addDto.getCropTime())) {
                    f.setCropStartTime(LocalDateTime.parse(addDto.getCropTime().get(0), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
                    f.setCropEndTime(LocalDateTime.parse(addDto.getCropTime().get(1), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
                }
                f.setSpreaderId(addDto.getSpreaderId());
                if (CollUtil.isNotEmpty(finalDeviceMap)) {
                    f.setSpreaderName(finalDeviceMap.get(addDto.getSpreaderId()));
                }
                f.setSpreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue());
            });
            boolean jobFlag = instructFormAllocationBiz.updateBatchById(instructFormAllocations);
            if (!jobFlag) {
                throw new ServiceException("分配失败");
            }
        }
    }

    private void handle(AllocationCropBedAddDto addDto, List<CropInstructForm> cropInstructFormList, Map<String, String> deviceMap) {
        for (CropInstructForm instructForm : cropInstructFormList) {
            if (CollUtil.isNotEmpty(addDto.getSpreaderTime())) {
                instructForm.setSpreaderStartTime(LocalDateTime.parse(addDto.getSpreaderTime().get(0), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
                instructForm.setSpreaderEndTime(LocalDateTime.parse(addDto.getSpreaderTime().get(1), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
            }
            if (CollUtil.isNotEmpty(addDto.getCropTime())) {
                instructForm.setCropStartTime(LocalDateTime.parse(addDto.getCropTime().get(0), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
                instructForm.setCropEndTime(LocalDateTime.parse(addDto.getCropTime().get(1), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
            }
            instructForm.setSpreaderId(addDto.getSpreaderId());
            if (CollUtil.isNotEmpty(deviceMap)) {
                instructForm.setSpreaderName(deviceMap.get(addDto.getSpreaderId()));
            }
            instructForm.setSpreaderStatus(SpreaderStatus.WAITSPREADER.getValue());
        }
        boolean jobFlag = cropInstructFormBiz.updateBatchById(cropInstructFormList);
        if (!jobFlag) {
            throw new ServiceException("分配失败");
        }
    }


    /**
     * 初始化对象查询结果   实现方法
     *
     * @param viewDto 查看dto
     */
    private void initVoResult(InstructFromAllViewDto viewDto) {
        if (viewDto != null) {
            initPartCode(viewDto);
            if (StrUtil.isNotBlank(viewDto.getModelId())) {
                ModelViewDto modelViewDto = productModelClient.queryById(viewDto.getModelId());
                if (modelViewDto != null) {
                    viewDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                    viewDto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                    viewDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                    viewDto.setImgUrlList(modelViewDto.getImgUrlList());
                }
                List<ModelBomViewDto> bomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder().modelId(viewDto.getModelId()).build());
                if (CollUtil.isNotEmpty(bomViewDtoList)) {
                    List<ModelBomViewDto> partCodeBomList = bomViewDtoList.stream().filter(i -> viewDto.getPartCode().equals(i.getPartCode())).toList();
                    if (CollUtil.isNotEmpty(partCodeBomList)) {
                        ModelBomViewDto modelBomViewDto = partCodeBomList.stream().findFirst().orElse(null);
                        if (modelBomViewDto != null) {
                            viewDto.setMaterialCode(modelBomViewDto.getMaterialCode());
                            viewDto.setMaterialName(modelBomViewDto.getMaterialName());
                        }
                    }
                }
            }
        }
    }

    /**
     * 通过主键查询裁剪指令单
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<InstructFromAllViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {

            List<String> modelIdList = viewDtoList.stream().map(InstructFromAllViewDto::getModelId).filter(StrUtil::isNotBlank).distinct().toList();
            Map<String, ModelViewDto> modelMap = getModelMap(modelIdList);

            Map<String, List<ModelBomViewDto>> modelBomMap = getBomMap(modelIdList);

            List<String> idList = viewDtoList.stream().map(InstructFromAllViewDto::getId).filter(StrUtil::isNotBlank).distinct().toList();
            Map<String, List<CropInstructForm>> instructFormMap = getInstructFormMap(idList);

            for (InstructFromAllViewDto viewDto : viewDtoList) {
                //布种展示
                initPartCode(viewDto);
                //写入前端动态显示接口
                initButtonStatus(viewDto);
                //写入时间区间
                initSpreaderTime(viewDto);
                initCropTime(viewDto);
                //写入各个状态的名称
                viewDto.setCropStatusName(CropStatus.getNameByCode(Integer.valueOf(viewDto.getCropStatus())));
                viewDto.setPickingStatusName(PickingStatus.getNameByCode(Integer.valueOf(viewDto.getPickingStatus())));
                viewDto.setSpreaderStatusName(SpreaderStatus.getNameByCode(Integer.valueOf(viewDto.getSpreaderStatus())));
                //写入款式相关信息
                initModelInfo(viewDto, modelMap);

                initStructFormInfo(viewDto, instructFormMap);

                //写入款式BOM相关信息
                initBomInfo(viewDto, modelBomMap);
            }
        }
    }

    /**
     * init部件代码
     *
     * @param viewDto 查看dto
     */
    private void initPartCode(InstructFromAllViewDto viewDto) {
        viewDto.setShowPartCode(viewDto.getPartCode());
        if (StrUtil.isNotBlank(viewDto.getPartCodeMemo())) {
            viewDto.setShowPartCode(viewDto.getPartCode() + "/" + viewDto.getPartCodeMemo());
        }
    }

    /**
     * init按钮状态
     *
     * @param viewDto 查看dto
     */
    private void initButtonStatus(InstructFromAllViewDto viewDto) {
        if (SpreaderStatus.ONSPREADER.getValue().equals(Integer.valueOf(viewDto.getSpreaderStatus())) ||
                SpreaderStatus.PARTSPREADER.getValue().equals(Integer.valueOf(viewDto.getSpreaderStatus()))) {
            viewDto.setBtnStatus(1);
        } else {
            viewDto.setBtnStatus(0);
        }
    }

    /**
     * 初始裁剪时间
     *
     * @param viewDto 查看dto
     */
    private void initCropTime(InstructFromAllViewDto viewDto) {
        if (viewDto.getCropStartTime() != null && viewDto.getCropEndTime() != null) {
            viewDto.setCropTime(CollUtil.toList(LocalDateTimeUtil.format(viewDto.getCropStartTime(), CommonDateUtils.YYYY_MM_DD_HH_MM), LocalDateTimeUtil.format(viewDto.getCropEndTime(), CommonDateUtils.YYYY_MM_DD_HH_MM)));
        }
    }

    /**
     * 初始化撒布器时间
     *
     * @param viewDto 查看dto
     */
    private void initSpreaderTime(InstructFromAllViewDto viewDto) {
        if (viewDto.getSpreaderStartTime() != null && viewDto.getSpreaderEndTime() != null) {
            viewDto.setSpreaderTime(CollUtil.toList(LocalDateTimeUtil.format(viewDto.getSpreaderStartTime(), CommonDateUtils.YYYY_MM_DD_HH_MM), LocalDateTimeUtil.format(viewDto.getSpreaderEndTime(), CommonDateUtils.YYYY_MM_DD_HH_MM)));
        }
    }

    /**
     * 初始bom信息
     *
     * @param viewDto     查看dto
     * @param modelBomMap bom模型图
     */
    private void initBomInfo(InstructFromAllViewDto viewDto, Map<String, List<ModelBomViewDto>> modelBomMap) {
        if (CollUtil.isNotEmpty(modelBomMap)) {
            List<ModelBomViewDto> bomViewDtoList = modelBomMap.get(viewDto.getModelId());
            if (CollUtil.isNotEmpty(bomViewDtoList)) {
                List<ModelBomViewDto> filterBomList = bomViewDtoList.stream().filter(i -> viewDto.getPartCode().equals(i.getPartCode())).toList();
                if (CollUtil.isNotEmpty(filterBomList)) {
                    ModelBomViewDto modelBomViewDto = filterBomList.stream().findFirst().orElse(null);
                    if (modelBomViewDto != null) {
                        viewDto.setMaterialCode(modelBomViewDto.getMaterialCode());
                        viewDto.setMaterialName(modelBomViewDto.getMaterialName());
                    }
                }
            }
        }
    }

    /**
     * init结构体表单信息
     *
     * @param viewDto         查看dto
     * @param instructFormMap 指示表格地图
     */
    private void initStructFormInfo(InstructFromAllViewDto viewDto, Map<String, List<CropInstructForm>> instructFormMap) {
        if (CollUtil.isNotEmpty(instructFormMap)) {
            List<CropInstructForm> cropInstructFormList = instructFormMap.get(viewDto.getId());
            if (CollUtil.isNotEmpty(cropInstructFormList)) {
                viewDto.setUseYard(cropInstructFormList.stream().map(CropInstructForm::getUsedNumber).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add).toEngineeringString());
                String flowingIdJoint = cropInstructFormList.stream().map(CropInstructForm::getFlowingId).filter(Objects::nonNull).map(Object::toString).collect(Collectors.joining("/"));
                viewDto.setFlowingIdJoint(flowingIdJoint);
            }

        }
    }

    /**
     * 初始化模型信息
     *
     * @param viewDto  查看dto
     * @param modelMap 模型地图
     */
    private void initModelInfo(InstructFromAllViewDto viewDto, Map<String, ModelViewDto> modelMap) {
        if (CollUtil.isNotEmpty(modelMap)) {
            ModelViewDto modelViewDto = modelMap.get(viewDto.getModelId());
            if (modelViewDto != null) {
                viewDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                viewDto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                viewDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
            }
        }
    }

    /**
     * 获取指令表映射
     *
     * @param idList id列表
     * @return {@link Map }<{@link String }, {@link List }<{@link CropInstructForm }>>
     */
    private Map<String, List<CropInstructForm>> getInstructFormMap(List<String> idList) {
        Map<String, List<CropInstructForm>> instructFormMap = null;
        if (CollUtil.isNotEmpty(idList)) {
            // 这里查询裁剪任务单，然后通过裁剪指令单分组，获得子列表的所有数据
            List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().cropInstructFormAllIdList(idList).build());
            if (CollUtil.isNotEmpty(cropInstructFormList)) {
                instructFormMap = cropInstructFormList.stream().collect(Collectors.groupingBy(CropInstructForm::getCropInstructFormAllId));
            }
        }
        return instructFormMap;
    }

    /**
     * 获取bom地图
     *
     * @param modelIdList 型号id列表
     * @return {@link Map }<{@link String }, {@link List }<{@link ModelBomViewDto }>>
     */
    private Map<String, List<ModelBomViewDto>> getBomMap(List<String> modelIdList) {
        Map<String, List<ModelBomViewDto>> modelBomMap = null;
        if (CollUtil.isNotEmpty(modelIdList)) {
            List<ModelBomViewDto> bomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder().modelIdList(modelIdList).build());
            if (CollUtil.isNotEmpty(bomViewDtoList)) {
                modelBomMap = bomViewDtoList.stream().collect(Collectors.groupingBy(ModelBomViewDto::getModelId));
            }
        }
        return modelBomMap;
    }

    /**
     * 获取模型图
     *
     * @param modelIdList 型号id列表
     * @return {@link Map }<{@link String }, {@link ModelViewDto }>
     */
    private Map<String, ModelViewDto> getModelMap(List<String> modelIdList) {
        Map<String, ModelViewDto> modelMap = null;
        if (CollUtil.isNotEmpty(modelIdList)) {
            List<ModelViewDto> modelViewDtoList = productModelClient.queryAllModelList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isNotEmpty(modelViewDtoList)) {
                modelMap = modelViewDtoList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
            }
        }
        return modelMap;
    }
}
