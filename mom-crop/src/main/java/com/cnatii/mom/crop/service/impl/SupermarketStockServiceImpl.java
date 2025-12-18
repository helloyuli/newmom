package com.cnatii.mom.crop.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.crop.dto.query.SupermarketStockQueryDto;
import com.cnatii.mom.common.crop.dto.view.SupermarketStockViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.crop.biz.SupermarketStockBiz;
import com.cnatii.mom.crop.entity.SupermarketStock;
import com.cnatii.mom.crop.mapper.SupermarketStockMapper;
import com.cnatii.mom.crop.service.SupermarketStockService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁片库存表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-11-11
 */
@Service
public class SupermarketStockServiceImpl implements SupermarketStockService {

    @Resource
    private SupermarketStockBiz biz;

    @Resource
    private ProductModelClient productModelClient;
    @Override
    public PageInfo<SupermarketStockViewDto> querySupermarketStockPage(SupermarketStockQueryDto querySupermarketStockDto) {

        PageInfo<SupermarketStockViewDto> dtoPageInfo = biz.querySupermarketStockPage(querySupermarketStockDto);
        if (dtoPageInfo == null) {
            return null;
        }

        List<String> modelIdList = dtoPageInfo.getList().stream().map(SupermarketStockViewDto::getModelId).distinct().toList();

        Map<String, ModelViewDto> modelViewDtoMap;
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelViewDtos)){
            modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }else {
            modelViewDtoMap = new HashMap<>();
        }

        dtoPageInfo.getList().forEach(dto -> {
            ModelViewDto modelViewDto = modelViewDtoMap.get(dto.getModelId());
            if (modelViewDto != null) {
                dto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                dto.setBrandName(modelViewDto.getBrandName());
            }
        });

        return dtoPageInfo;
    }

    @Override
    public SupermarketStockViewDto queryById(String id) {

        SupermarketStock supermarketStock = biz.queryById(id);
        if (supermarketStock == null){
            return null;
        }
        SupermarketStockViewDto viewSupermarketStockDto = SupermarketStockMapper.INSTANCE.entity2ViewDto(supermarketStock);

        ModelViewDto modelViewDto = productModelClient.queryById(supermarketStock.getModelId());
        if (modelViewDto != null){
            viewSupermarketStockDto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
            viewSupermarketStockDto.setBrandName(modelViewDto.getBrandName());
        }

        return viewSupermarketStockDto;
    }
}
