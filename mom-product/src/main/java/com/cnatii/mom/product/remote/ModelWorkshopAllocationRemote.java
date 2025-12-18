package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopAllocationQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopAllocationViewDto;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.ModelWorkshopAllocationBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelWorkshopAllocation;
import com.cnatii.mom.product.mapper.ModelWorkshopAllocationMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 加功方案分配表feign调用
 *
 * @author WangY
 * @date 2024/10/11
 */
@RestController
@RequestMapping("/remote/product_model_workshop_allocation")
public class ModelWorkshopAllocationRemote {

    @Resource
    private ModelWorkshopAllocationBiz modelWorkshopAllocationBiz;

    @Resource
    private ModelBiz modelBiz;

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelWorkshopAllocationViewDto }>
     */
    @PostMapping("/queryList")
    public List<ModelWorkshopAllocationViewDto> queryList(@RequestBody ModelWorkshopAllocationQueryDto queryDto){
        List<ModelWorkshopAllocation> allocationList = modelWorkshopAllocationBiz.queryList(queryDto);
        List<ModelWorkshopAllocationViewDto> viewDtoList = ModelWorkshopAllocationMapper.INSTANCE.entityList2ViewDtoList(allocationList);
        if (CollUtil.isNotEmpty(viewDtoList)) {
            List<String> modelIdList = viewDtoList.stream().map(ModelWorkshopAllocationViewDto::getModelId).distinct().toList();
            List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            Map<String, Model> modelMap = null;
            if (CollUtil.isNotEmpty(models)) {
                modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
            }
            for (ModelWorkshopAllocationViewDto viewDto : viewDtoList) {
                if (CollUtil.isNotEmpty(modelMap) && modelMap.containsKey(viewDto.getModelId())) {
                    viewDto.setModelCode(modelMap.get(viewDto.getModelId()).getModelCode());
                }
            }
        }
        return viewDtoList;
    }
}
