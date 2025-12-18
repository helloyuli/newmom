package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupDetailViewDto;
import com.cnatii.mom.pdm.biz.ModelSizeGroupBiz;
import com.cnatii.mom.pdm.biz.ModelSizeGroupDetailBiz;
import com.cnatii.mom.pdm.entity.ModelSizeGroup;
import com.cnatii.mom.pdm.entity.ModelSizeGroupDetail;
import com.cnatii.mom.pdm.mapper.ModelSizeGroupDetailMapper;
import com.cnatii.mom.pdm.service.ModelSizeGroupDetailService;
import com.cnatii.mom.pdm.vo.output.ModelSizeGroupDetailVo;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式尺寸详情表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@RequiredArgsConstructor
public class ModelSizeGroupDetailServiceImpl implements ModelSizeGroupDetailService {

    private final ModelSizeGroupDetailBiz biz;
    private final ModelSizeGroupBiz modelSizeGroupBiz;

    @Override
    public Boolean batchDelete(List<String> idList) {
        if (CollUtil.isNotEmpty(idList)) {
            UpdateWrapper<ModelSizeGroupDetail> updateWrapper = new UpdateWrapper<>();
            updateWrapper.in("id", idList);
            updateWrapper.set("del_flag", 1);
            biz.update(updateWrapper);
        }
        return Boolean.TRUE;
    }

    @Override
    public List<ModelSizeGroupDetailViewDto> queryList(ModelSizeGroupDetailQueryDto queryModelSizeGroupDetailDto) {
        List<ModelSizeGroupDetail> list = biz.queryList(queryModelSizeGroupDetailDto);

        return ModelSizeGroupDetailMapper.INSTANCE.entityList2ViewDtoList(list);
    }

    @Override
    public List<ModelSizeGroupDetailVo> queryDetailList(ModelSizeGroupDetailQueryDto queryModelSizeGroupDetailVo) {
        if (StringUtils.isBlank(queryModelSizeGroupDetailVo.getModelId())) {
            throw new ServiceException("款式ID不能为空");
        }
        List<ModelSizeGroup> modelSizeGroups = modelSizeGroupBiz.queryList(ModelSizeGroupQueryDto.builder()
                .modelId(queryModelSizeGroupDetailVo.getModelId())
                .country(queryModelSizeGroupDetailVo.getCountry())
                .build());
        if (CollUtil.isEmpty(modelSizeGroups)) {
            return CollUtil.newArrayList();
        }
        List<String> groupIdList = modelSizeGroups.stream().map(ModelSizeGroup::getId).toList();
        queryModelSizeGroupDetailVo.setModelSizeGroupIdList(groupIdList);
        List<ModelSizeGroupDetail> list = biz.queryList(queryModelSizeGroupDetailVo);
        List<ModelSizeGroupDetailVo> voList = ModelSizeGroupDetailMapper.INSTANCE.entityList2DetailVoList(list);
        if (CollUtil.isNotEmpty(modelSizeGroups)) {
            //转成map
            Map<String, List<ModelSizeGroup>> map = modelSizeGroups.stream().collect(Collectors.groupingBy(ModelSizeGroup::getId));
            for (ModelSizeGroupDetailVo modelSizeGroupDetailVo : voList) {
                List<ModelSizeGroup> groups = map.get(modelSizeGroupDetailVo.getModelSizeGroupId());
                if (CollUtil.isNotEmpty(groups)) {
                    ModelSizeGroup modelSizeGroup = groups.get(0);
                    modelSizeGroupDetailVo.setPartName(modelSizeGroup.getPartName());
                    modelSizeGroupDetailVo.setCountry(modelSizeGroup.getCountry());
                    modelSizeGroupDetailVo.setTolerance(modelSizeGroup.getTolerance());
                    modelSizeGroupDetailVo.setSortNum(modelSizeGroup.getSortNum());
                    modelSizeGroupDetailVo.setMeasurementMethhod(modelSizeGroup.getMeasurementMethhod());
                    modelSizeGroupDetailVo.setSpecificationUnit(modelSizeGroup.getSpecificationUnit());
                }

            }
        }
        return voList;
    }
}
