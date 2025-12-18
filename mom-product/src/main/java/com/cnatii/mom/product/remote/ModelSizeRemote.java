package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;
import com.cnatii.mom.product.biz.ModelSizeBiz;
import com.cnatii.mom.product.entity.ModelSize;
import com.cnatii.mom.product.mapper.ModelSizeMapper;
import com.cnatii.mom.product.service.ModelSizeService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author hcy
 */
@RestController
@RequestMapping("/remote/productModelSize")
public class ModelSizeRemote {

    private final ModelSizeBiz modelSizeBiz;
    private final ModelSizeService modelSizeService;

    @Resource
    private DataSizeClient sizeClient;

    @Autowired
    public ModelSizeRemote(ModelSizeBiz modelSizeBiz, ModelSizeService modelSizeService) {
        this.modelSizeBiz = modelSizeBiz;
        this.modelSizeService = modelSizeService;
    }


    /**
     * 按照条件查询尺码列表
     * @param queryDto 查询条件
     * @return 返回列表
     */
    @PostMapping(value = "/queryList")
    public List<ModelSizeViewDto> queryList(@RequestBody ModelSizeQueryDto queryDto) {
        return modelSizeService.queryList(queryDto);
        /*
        List<ModelSize> modelSizeList = modelSizeBiz.queryList(queryDto);
        if (CollUtil.isEmpty(modelSizeList)) {
            return null;
        }

        return ModelSizeMapper.INSTANCE.entityList2ViewDtoList(modelSizeList);*/
    }


    /**
     * 按照条件查询尺码
     * @param queryDto 查询条件
     * @return 返回
     */
    @PostMapping(value = "/queryByModel")
    public ModelSizeViewDto queryByModel(@RequestBody ModelSizeQueryDto queryDto) {
        ModelSize modelSize = modelSizeBiz.queryByModel(queryDto);
        if (ObjectUtil.isEmpty(modelSize)) {
            return null;
        }
        return ModelSizeMapper.INSTANCE.entity2ViewDto(modelSize);
    }


    /**
     *  批量查询尺码列表
     *
     * @param queryDto 查询条件
     * @return {@link List }<{@link ModelSizeViewDto }>
     */
    @PostMapping(value = "/querySizeList")
    public List<ModelSizeViewDto> querySizeList(@RequestBody ModelSizeQueryDto queryDto) {
        List<ModelSize> modelSizeList = modelSizeBiz.queryList(queryDto);
        if (CollUtil.isEmpty(modelSizeList)) {
            return null;
        }

        List<ModelSizeViewDto> modelSizeViewDtoList = ModelSizeMapper.INSTANCE.entityList2ViewDtoList(modelSizeList);
        List<String> sizeIdList = new ArrayList<>(modelSizeViewDtoList.size());
        Map<String, ModelSizeViewDto> sizeViewDtoMap = new HashMap<>(modelSizeViewDtoList.size());

        for (ModelSizeViewDto sizeViewDto : modelSizeViewDtoList) {
            sizeIdList.add(sizeViewDto.getDataSizeId());
            sizeViewDtoMap.put(sizeViewDto.getDataSizeId(), sizeViewDto);
        }

        // 提取尺码主键
        DataSizeQueryDto dataSizeQueryDto = DataSizeQueryDto.builder().idList(sizeIdList).build();
        dataSizeQueryDto.setSortColumn("+sort");
        List<DataSizeViewDto> dataSizeViewDtoList = sizeClient.querySizeList(dataSizeQueryDto);
        if (CollUtil.isEmpty(dataSizeViewDtoList)) {
            return modelSizeViewDtoList;
        }
        return dataSizeViewDtoList.stream()
                .map(sizeViewDto -> sizeViewDtoMap.get(sizeViewDto.getId()))
                .filter(ObjectUtil::isNotEmpty)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }

}
