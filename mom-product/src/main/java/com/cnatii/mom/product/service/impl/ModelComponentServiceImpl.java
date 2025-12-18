package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.client.DataComponentClient;
import com.cnatii.mom.common.data.dto.query.DataComponentQueryDto;
import com.cnatii.mom.common.data.dto.view.DataComponentViewDto;
import com.cnatii.mom.common.product.dto.add.ModelComponentAddDto;
import com.cnatii.mom.common.product.dto.add.ModelComponentListDto;
import com.cnatii.mom.common.product.dto.query.ModelComponentQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelComponentViewDto;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.ModelComponentBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelComponent;
import com.cnatii.mom.product.mapper.ModelComponentMapper;
import com.cnatii.mom.product.service.ModelComponentService;
import com.cnatii.mom.product.service.ModelService;
import com.cnatii.mom.product.vo.output.ModelComponentGetVo;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式基础信息-部件表 服务实现类
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@Service
public class ModelComponentServiceImpl implements ModelComponentService {

    private final ModelComponentBiz biz;
    private final ModelBiz modelBiz;
    private final DataComponentClient componentClient;

    @Autowired
    public ModelComponentServiceImpl(ModelComponentBiz biz, ModelBiz modelBiz, DataComponentClient componentClient) {
        this.biz = biz;
        this.modelBiz = modelBiz;
        this.componentClient = componentClient;
    }


    /**
     * 创建款式部件
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean createModelComponent(ModelComponentAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getComponentList())) {
            return true;
        }
        List<ModelComponentAddDto> componentListDtoList = new ArrayList<>();
        for (ModelComponentListDto dto : addDto.getComponentList()) {
            ModelComponentAddDto tmpAddDto = new ModelComponentAddDto();
            tmpAddDto.setModelId(addDto.getModelId());
            tmpAddDto.setComponentId(dto.getId());
            tmpAddDto.setComponentCode(dto.getCode());
            tmpAddDto.setComponentName(dto.getName());
            componentListDtoList.add(tmpAddDto);
        }
        return biz.batchAdd(componentListDtoList);
    }


    /**
     * 按照条件查询款式部件
     *
     * @param queryDto 查询dto
     * @return
     */
    @Override
    public List<ModelComponentViewDto> queryModelComponentVoList(ModelComponentQueryDto queryDto) {
        List<ModelComponent> modelComponentList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(modelComponentList)) {
            return null;
        }

        return ModelComponentMapper.INSTANCE.entityList2ViewDtoList(modelComponentList);
    }

    @Override
    public PageInfo<ModelComponentViewDto> queryPage(ModelComponentQueryDto queryModelComponentDto) {
        PageInfo<ModelComponentViewDto> modelComponentViewDtoPageInfo = biz.queryModelComponentPage(queryModelComponentDto);
        if (modelComponentViewDtoPageInfo == null) {
            return null;
        }
        initResult(modelComponentViewDtoPageInfo.getList());
        return modelComponentViewDtoPageInfo;
    }

    private void initResult(List<ModelComponentViewDto> list) {
        List<String> modelIdList = list.stream().map(ModelComponentViewDto::getModelId).distinct().collect(Collectors.toList());
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, String> modelMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelList)) {
            modelMap = modelList.stream().collect(Collectors.toMap(Model::getId, Model::getStyleClassifyName));
        }

        Map<String, DataComponentViewDto> componentMap = new HashMap<>();
        List<String> componentIdList = list.stream().map(ModelComponentViewDto::getComponentId).distinct().collect(Collectors.toList());
        List<DataComponentViewDto> componentViewDtoList = componentClient.queryList(DataComponentQueryDto.builder().idList(componentIdList).build());
        if (CollUtil.isNotEmpty(componentViewDtoList)) {
            componentMap = componentViewDtoList.stream().collect(Collectors.toMap(DataComponentViewDto::getId, Function.identity()));
        }

        for (ModelComponentViewDto model : list) {
            model.setModelType(modelMap.get(model.getModelId()));
            DataComponentViewDto componentViewDto = componentMap.get(model.getComponentId());
            if (componentViewDto != null) {
                model.setComponentType(componentViewDto.getType());
                model.setExplain(componentViewDto.getExplain());
            }
        }
    }


}
