package com.cnatii.mom.product.remote;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.dto.query.InstructSettingSortQueryDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingSortViewDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import com.cnatii.mom.product.biz.CropPlanBiz;
import com.cnatii.mom.product.biz.CropPlanTimesBiz;
import com.cnatii.mom.product.biz.InstructSettingSortBiz;
import com.cnatii.mom.product.entity.CropPlan;
import com.cnatii.mom.product.entity.CropPlanTimes;
import com.cnatii.mom.product.entity.InstructSettingSort;
import com.cnatii.mom.product.mapper.InstructSettingSortMapper;
import com.cnatii.mom.product.service.CropPlanTimesService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 裁剪计划裁次信息内部调用控制器
 *
 * @author WangY
 * @date 2023/10/13
 */
@RestController
@RequestMapping("/remote/productCropPlanTimes")
public class CropPlanTimesRemote {

    private final CropPlanTimesService service;
    private final CropPlanTimesBiz cropPlanTimesBiz;
    private final CropPlanBiz cropPlanBiz;

    @Resource
    private InstructSettingSortBiz instructSettingSortBiz;

    @Autowired
    public CropPlanTimesRemote(CropPlanTimesService service, CropPlanTimesBiz cropPlanTimesBiz, CropPlanBiz cropPlanBiz) {
        this.service = service;
        this.cropPlanTimesBiz = cropPlanTimesBiz;
        this.cropPlanBiz = cropPlanBiz;
    }


    /**
     * 查询裁次列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ProductCropPlanTimesViewDto}>
     */
    @PostMapping("/queryList")
    public List<ProductCropPlanTimesViewDto> queryList(@RequestBody ProductCropPlanTimesQueryDto queryDto){

//        //如果不是特殊需要，查询裁剪计划一般默认启用状态
//        if (queryDto.getStopUseStatus() == null){
//            queryDto.setStopUseStatus(Boolean.FALSE);
//        }
        return service.queryList(queryDto);
    }



    /**
     * 查询单个裁次的信息
     *
     * @param queryDto 查询dto
     * @return {@link ProductCropPlanTimesViewDto}
     */
    @PostMapping("/queryModel")
    public ProductCropPlanTimesViewDto queryModel(@RequestBody ProductCropPlanTimesQueryDto queryDto){
        return service.queryModel(queryDto);
    }


    @PostMapping("/queryCountry")
    public InstructSettingSortViewDto queryCountry(@RequestBody ProductCropPlanTimesQueryDto queryDto){
//        CropPlanTimes cropPlanTimes = cropPlanTimesBiz.queryById(queryDto.getId());

        CropPlan cropPlan = cropPlanBiz.queryById(queryDto.getCropPlanId());
        if (ObjectUtil.isEmpty(cropPlan) || StrUtil.isBlank(cropPlan.getInstructFormId())){
            throw new ServiceException("工作指令单信息有误查不到");
        }

        InstructSettingSort instructSettingSort = instructSettingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().instructFormId(cropPlan.getInstructFormId()).build());
        if (ObjectUtil.isEmpty(instructSettingSort)){
            throw new ServiceException("找不到国家信息");
        }

        return InstructSettingSortMapper.INSTANCE.entity2ViewDto(instructSettingSort);
    }

}
