package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.dto.query.InstructSettingSortQueryDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanViewDto;
import com.cnatii.mom.product.biz.CropPlanBiz;
import com.cnatii.mom.product.biz.InstructSettingSortBiz;
import com.cnatii.mom.product.entity.CropPlan;
import com.cnatii.mom.product.entity.InstructSettingSort;
import com.cnatii.mom.product.mapper.CropPlanMapper;
import com.cnatii.mom.product.mapper.InstructSettingSortMapper;
import com.cnatii.mom.product.service.CropPlanService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @ClassName CropPlanRemote
 * @Description TODO
 * @Author fyname
 * @Date 2023-10-15 13:57
 * @Version 1.0
 */

@RestController
@RequestMapping("/remote/productCropPlan")
public class CropPlanRemote {

    @Resource
    private CropPlanBiz cropPlanBiz;
    @Resource
    private CropPlanService cropPlanService;

    @Resource
    private InstructSettingSortBiz instructSettingSortBiz;

    /**
     * 根据条件查询裁剪计划主表 信息
     *
     * @param queryCropPlanDto 查询裁剪计划主表dto
     * @return 裁剪计划主表 信息
     */
    @PostMapping(value = "/queryByModel")
    public ProductCropPlanViewDto queryByModel(@RequestBody ProductCropPlanQueryDto queryCropPlanDto) {
        CropPlan cropPlan = cropPlanBiz.queryByModel(queryCropPlanDto);
        return CropPlanMapper.INSTANCE.entity2ViewDto(cropPlan);
    }

    /**
     * 根据裁剪计划主键获取裁剪单号
     *
     * @param id
     * @return
     */
    @GetMapping(value = "/queryById")
    public ProductCropPlanViewDto queryById(@RequestParam("id") String id) {
        CropPlan cropPlan = cropPlanBiz.queryById(id);

        ProductCropPlanViewDto productCropPlanViewDto = CropPlanMapper.INSTANCE.entity2ViewDto(cropPlan);
        return productCropPlanViewDto;
    }

    /**
     * 按照条件查询裁剪计划
     *
     * @param queryDto
     * @return
     */
    @PostMapping(value = "/queryList")
    List<ProductCropPlanViewDto> queryList(@RequestBody ProductCropPlanQueryDto queryDto) {
        List<CropPlan> cropPlans = cropPlanBiz.queryList(queryDto);
        return CropPlanMapper.INSTANCE.entityList2ViewDtoList(cropPlans);
    }

    /**
     * 查询裁剪计划用量合计
     * @param id
     * @return
     */
    @GetMapping(value = "/querySumById")
    public ProductCropPlanViewDto querySumById(@RequestParam("id") String id) {
        return cropPlanService.queryById(id);
    }

    /**
     * 根据裁剪计划id反推查询工作指令单的国家名称
     * @param cropPlanQueryDto
     * @return
     */
    @PostMapping("/queryCountry")
    HashMap<String,String> queryCountry(@RequestBody ProductCropPlanQueryDto cropPlanQueryDto){

        if (cropPlanQueryDto.getIdList() == null){
            return null;
        }
       return cropPlanService.queryCountry(cropPlanQueryDto.getIdList());

    }

    @PostMapping("/queryBatch")
    HashMap<String,String> queryBatch(@RequestBody ProductCropPlanQueryDto cropPlanQueryDto){

        if (cropPlanQueryDto.getIdList() == null){
            return null;
        }
        return cropPlanService.queryBatch(cropPlanQueryDto.getIdList());

    }

    /**
     * 查询国家对象
     * @param cropPlanQueryDto
     * @return
     */
    @PostMapping("/queryCountryObj")
    HashMap<String,HashMap<String,String>> queryCountryObj(@RequestBody ProductCropPlanQueryDto cropPlanQueryDto){

        if (cropPlanQueryDto.getIdList() == null){
            return null;
        }
        return cropPlanService.queryCountryObj(cropPlanQueryDto.getIdList());

    }

    /**
     * 根据国家查询裁剪计划id
     * @param cropPlanQueryDto
     * @return
     */
    @PostMapping("/queryPlanIdByCountry")
    List<String> queryPlanIdByCountry(@RequestBody ProductCropPlanQueryDto cropPlanQueryDto){

        if (StrUtil.isBlank(cropPlanQueryDto.getCountry())){
            return null;
        }
        return cropPlanService.queryPlanIdByCountry(cropPlanQueryDto.getCountry());

    }


    @PostMapping("/queryPlanIdList")
    List<String> queryPlanIdList(@RequestBody ProductCropPlanQueryDto cropPlanQueryDto){

        return cropPlanService.queryPlanIdList(cropPlanQueryDto);
    }


    /**
     *  查询裁剪计划原计划
     *
     * @param cropPlanQueryDto 查询裁剪计划dto
     * @return {@link ProductCropPlanViewDto }
     */
    @PostMapping("/queryOriginalPlan")
    ProductCropPlanViewDto queryOriginalPlan(@RequestBody ProductCropPlanQueryDto cropPlanQueryDto){
        CropPlan cropPlan = cropPlanBiz.queryById(cropPlanQueryDto.getId());
        if (cropPlan == null) {
            return null;
        }
        CropPlan originPlan = cropPlanBiz.queryById(cropPlan.getOriginPlanId());
        if (originPlan == null) {
            return null;
        }


        return CropPlanMapper.INSTANCE.entity2ViewDto(originPlan);
    }
}
