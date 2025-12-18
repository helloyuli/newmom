package com.cnatii.mom.product.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;
import com.cnatii.mom.product.biz.ModelSizeBiz;
import com.cnatii.mom.product.entity.ModelSize;
import com.cnatii.mom.product.mapper.ModelSizeMapper;
import com.cnatii.mom.product.vo.output.Header;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import com.cnatii.mom.product.service.ModelSizeService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 款式基础信息-关联尺码 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-09-26
 */
@Service
public class ModelSizeServiceImpl implements ModelSizeService {

    private final ModelSizeBiz biz;
    private final ModelSizeBiz modelSizeBiz;
    @Resource
    private DataSizeClient dataSizeClient;

    public ModelSizeServiceImpl(ModelSizeBiz biz, ModelSizeBiz modelSizeBiz) {
        this.biz = biz;
        this.modelSizeBiz = modelSizeBiz;
    }


    @Override
    public List<ModelSizeViewDto> queryList(ModelSizeQueryDto queryModelSizeDto) {

        List<ModelSize> modelSizeList = biz.queryList(queryModelSizeDto);
        if (CollUtil.isEmpty(modelSizeList)){
            return null;
        }

        List<ModelSizeViewDto> modelSizeViewDtoList = ModelSizeMapper.INSTANCE.entityList2ViewDtoList(modelSizeList);
        //尺码排序
        List<ModelSizeViewDto> sortlist = modelSizeViewDtoList.stream()
                .sorted(Comparator.comparing(ModelSizeViewDto::getSort)).toList();// 按照 SORT 字段排序

        Map<String, ModelSizeViewDto> viewDtoMap = sortlist.stream().collect(Collectors.toMap(ModelSizeViewDto::getDataSizeId, Function.identity(),(k1,k2)-> k2));

        //需要按照基础数据的尺码顺序排序
        DataSizeQueryDto sizeQueryDto = DataSizeQueryDto.builder().build();
        sizeQueryDto.setSortColumn("+sort");
        sizeQueryDto.setSizeType(modelSizeViewDtoList.get(0).getSizeDictionaryDetailCode());
        List<DataSizeViewDto> dataSizeViewDtoList = dataSizeClient.querySizeList(sizeQueryDto);
        // 构建基础数据的 ID 到 Name 映射
        Map<String, String> dataSizeMap = dataSizeViewDtoList.stream()
                .collect(Collectors.toMap(DataSizeViewDto::getId, DataSizeViewDto::getName));

        // 重新构造最终返回结果，按照 sortlist 的顺序进行组装
        List<ModelSizeViewDto> sizeViewDtos = new ArrayList<>();
        for (ModelSizeViewDto dto : sortlist) {
            String dataSizeId = dto.getDataSizeId();
            String dataSizeName = dataSizeMap.get(dataSizeId);
            if (StrUtil.isNotBlank(dataSizeName)) {
                ModelSizeViewDto newDto = new ModelSizeViewDto();
                BeanUtil.copyProperties(dto, newDto);
                newDto.setDataSizeName(dataSizeName);
                sizeViewDtos.add(newDto);
            }
        }
//        //排序需要按照基础数据那边为准
//        List<ModelSizeViewDto> sizeViewDtos = new ArrayList<>();
//        dataSizeViewDtoList.forEach(f -> {
//            ModelSizeViewDto modelSizeViewDto = viewDtoMap.get(f.getId());
//            if (ObjectUtil.isNotEmpty(modelSizeViewDto)){
//                sizeViewDtos.add(modelSizeViewDto);
//            }
//
//        });

        return sizeViewDtos;
    }
}
