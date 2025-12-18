package com.cnatii.mom.crop.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.FeignCatchException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.CropInstructFormAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropInstructFormModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.enums.crop.CropStatus;
import com.cnatii.mom.common.enums.crop.PickingStatus;
import com.cnatii.mom.common.enums.crop.SpreaderStatus;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.ProductCropPlanTimesClient;
import com.cnatii.mom.common.product.dto.query.MatingStatisticQueryDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesQueryDto;
import com.cnatii.mom.common.product.dto.view.MatingStatisticViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import com.cnatii.mom.common.wms.client.FabricPickingClient;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingModifyDto;
import com.cnatii.mom.crop.biz.CropInstructFormBiz;
import com.cnatii.mom.crop.biz.InstructFromAllBiz;
import com.cnatii.mom.crop.entity.CropInstructForm;
import com.cnatii.mom.crop.mapper.InstructFormMapper;
import com.cnatii.mom.crop.service.CropInstructFormService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @ClassName CropCropInstructRemote
 * @Description
 * @Author fyname
 * @Date 2023-10-12 13:30
 * @Version 1.0
 */
@Slf4j
@RestController
@RequestMapping("/remote/crop_instruct_form")
public class CropInstructFromRemote {

    @Resource
    private CropInstructFormBiz cropInstructFormBiz;
    @Resource
    private CropInstructFormService service;

    @Resource
    private InstructFromAllBiz instructFromAllBiz;



    @Resource
    private ProductCropPlanTimesClient productCropPlanTimesClient;

    @Resource
    private FabricPickingClient fabricPickingClient;

    /**
     * 根据条件查询裁剪任务单 信息
     *
     * @param queryCropCropInstructFormDto 查询裁剪任务单dto
     * @return 裁剪任务单 信息
     */
    @PostMapping("/queryByModel")
    public CropInstructFormViewDto queryByModel(@RequestBody CropInstructFormQueryDto queryCropCropInstructFormDto) {
        CropInstructForm cropInstructForm = cropInstructFormBiz.queryByModel(queryCropCropInstructFormDto);
        return InstructFormMapper.INSTANCE.entity2ViewDto(cropInstructForm);

    }

    /**
     * 生成裁剪任务单
     *
     * @param cropInstructFormAddDtoList 生成裁剪任务单vo
     * @return 新增结果
     */
    @PostMapping("/addBatch")
    public List<CropInstructFormViewDto> addBatch(@RequestBody @Valid List<CropInstructFormAddDto> cropInstructFormAddDtoList) {
        log.info("CropInstructFormController#add,请求参数信息为cropInstructFormAddDtoList:{}", JsonUtils.toJsonString(cropInstructFormAddDtoList));

        Map<Integer, List<CropInstructForm>> cropInstructFormList = cropInstructFormBiz.batchAdd(cropInstructFormAddDtoList);

        List<CropInstructFormViewDto> cropInstructFormAddRemoteDtoList = new ArrayList<>();
        for (Map.Entry<Integer, List<CropInstructForm>> integerListEntry : cropInstructFormList.entrySet()) {
            if (!integerListEntry.getKey().equals(integerListEntry.getValue().size())) {
                throw new ServiceException("批量保存任务单失败");
            } else {
                cropInstructFormAddRemoteDtoList = InstructFormMapper.INSTANCE.entity2ViewDto(integerListEntry.getValue());
            }
        }

        return cropInstructFormAddRemoteDtoList;
    }


    @Operation(summary = "根据裁剪计划单号批量删除裁剪任务单")
    @GetMapping("/deleteByCropCode")
    public Boolean deleteByCropCode(@RequestParam("id") String id) {
        log.info("CropInstructFormController#add,请求参数信息为deleteByCropCode:{}", id);

        //校验是是否被操作过
        //可删除状态
//        boolean checkStatusBoolean = true;
        List<CropInstructForm> instructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().productCropPlanId(id).build());
        if (CollUtil.isEmpty(instructFormList)){
            throw new ServiceException("没有撤销数据");
        }
        instructFormList.forEach(f -> {
            if (!f.getCropStatus().equals(CropStatus.WAITCROP.getValue())
                    || !f.getSpreaderStatus().equals(SpreaderStatus.WAITALLOCATION.getValue())
                    || !f.getPickingStatus().equals(PickingStatus.ONPICKING.getValue())) {
                throw new FeignCatchException("任务单已经领过料或分配指令单或者裁剪");
            }
        });

        return cropInstructFormBiz.removeByIds(instructFormList);

        /*
        LambdaQueryWrapper<CropInstructForm> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CropInstructForm::getCropCode, code);
        cropInstructFormBiz.remove(wrapper);
        return true;
        */
    }

    @PostMapping("/queryList")
    List<CropInstructFormViewDto> queryList(@RequestBody CropInstructFormQueryDto queryCropCropInstructFormDto){
        List<CropInstructForm> instructFormList = cropInstructFormBiz.queryList(queryCropCropInstructFormDto);
        if (CollUtil.isEmpty(instructFormList)){
            return null;
        }

        return InstructFormMapper.INSTANCE.entity2ViewDto(instructFormList);
    }

    /**
     * 查询初始化lsit
     * @param queryCropCropInstructFormDto
     * @return
     */
    @PostMapping("/queryInitList")
    List<CropInstructFormViewDto> queryInitList(@RequestBody CropInstructFormQueryDto queryCropCropInstructFormDto){

        return service.queryList(queryCropCropInstructFormDto);
    }

    /**
     * 配套统计-裁剪
     *
     * @param queryDto
     * @return
     */
    @PostMapping(value = "/matingStatisticCJ")
    public List<MatingStatisticViewDto> matingStatisticCJ(@RequestBody MatingStatisticQueryDto queryDto) {
        return service.matingStatisticCJ(queryDto);
    }
    @PostMapping("/updateUsage")
    public void updateUsage(@RequestBody CropInstructFormModifyDto instructFormModifyDto){

        //按照条件查询需要更新用量的裁剪任务
        List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().id(instructFormModifyDto.getId()).productCropPlanId(instructFormModifyDto.getProductCropPlanId()).build());
        if (CollUtil.isEmpty(cropInstructFormList)){
            return;
        }

        List<String> cropPlanTimesIdList = cropInstructFormList.stream().map(CropInstructForm::getCropPlanTimesId).toList();

        List<ProductCropPlanTimesViewDto> cropPlanTimesViewDtos = productCropPlanTimesClient.queryList(ProductCropPlanTimesQueryDto.builder().idList(cropPlanTimesIdList).build());
        Map<String, ProductCropPlanTimesViewDto> cropPlanTimesViewDtoMap = cropPlanTimesViewDtos.stream().collect(Collectors.toMap(ProductCropPlanTimesViewDto::getId, Function.identity()));


        //处理更新唛架信息
        List<CropInstructForm> instructForms = new ArrayList<>();
        for (CropInstructForm instructForm : cropInstructFormList) {
            BigDecimal timesViewDtoUseYard = BigDecimal.ZERO;
            ProductCropPlanTimesViewDto cropPlanTimesViewDto = cropPlanTimesViewDtoMap.get(instructForm.getCropPlanTimesId());
            if (ObjectUtil.isNotEmpty(cropPlanTimesViewDto)){
                timesViewDtoUseYard = cropPlanTimesViewDto.getUseYard();

            }


            CropInstructForm cropInstructForm = CropInstructForm.builder().build();
            cropInstructForm.setId(instructForm.getId());
            BigDecimal historyUsedNumber = instructForm.getHistoryUsedNumber() != null ? instructForm.getHistoryUsedNumber() : instructForm.getUsedNumber();
            cropInstructForm.setHistoryUsedNumber(historyUsedNumber);
            cropInstructForm.setUsedNumber(timesViewDtoUseYard);

            instructForms.add(cropInstructForm);
        }
        cropInstructFormBiz.updateBatchById(instructForms);

        //更新面料领料单应用码数
        List<FabricPickingModifyDto> pickingModifyDtos = instructForms.stream().map(m -> FabricPickingModifyDto.builder().instructFormId(m.getId()).appNumber(m.getUsedNumber()).build()).toList();
        fabricPickingClient.updateUsage(pickingModifyDtos);

    }


    @PostMapping("/updateUsageBatch")
    public void updateUsageBatch(@RequestBody List<CropInstructFormModifyDto> instructFormModifyDtos){

        //更新面料领料单应用码数
        List<FabricPickingModifyDto> pickingModifyDtos = new ArrayList<>();
        for (CropInstructFormModifyDto cropInstructFormModifyDto : instructFormModifyDtos) {
            Boolean updateFlg = cropInstructFormBiz.update(cropInstructFormModifyDto);
            if (updateFlg){
                pickingModifyDtos.add(FabricPickingModifyDto.builder().instructFormId(cropInstructFormModifyDto.getId()).appNumber(cropInstructFormModifyDto.getUsedNumber()).build());
            }
        }
        fabricPickingClient.updateUsage(pickingModifyDtos);
    }


    @PostMapping("/update")
    Boolean update(@RequestBody CropInstructFormModifyDto cropInstructFormModifyDto){
        return cropInstructFormBiz.update(cropInstructFormModifyDto);
    }


    /**
     * 更新裁剪任务
     * @param cropInstructFormModifyDtoList
     * @return
     */
    @PostMapping("/updateBatch")
    Boolean updateBatch(@RequestBody List<CropInstructFormModifyDto> cropInstructFormModifyDtoList){

        int count = 0;
        for (CropInstructFormModifyDto cropInstructFormModifyDto : cropInstructFormModifyDtoList) {
            Boolean updateFlg = cropInstructFormBiz.update(cropInstructFormModifyDto);
            if (updateFlg){
                count ++;
            }
        }
        return count == cropInstructFormModifyDtoList.size();
    }

    /**
     * 删除裁剪任务
     * @param instructFormIdList
     * @return
     */
    @PostMapping("/deleteBatch")
    Boolean deleteBatch(@RequestBody List<String> instructFormIdList){

        //待拉布需要删除分配数据
        List<CropInstructForm> instructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(instructFormIdList).spreaderStatus(SpreaderStatus.WAITSPREADER.getValue()).build());


        boolean deleteFrom = cropInstructFormBiz.removeByIds(instructFormIdList);

        //删除成功 撤回裁剪指令单
        if (deleteFrom && CollUtil.isNotEmpty(instructFormList)){
            List<String> formIdList = instructFormList.stream().map(CropInstructForm::getId).toList();
            service.revokeAllocation(formIdList);
        }

        return deleteFrom;
    }
}
