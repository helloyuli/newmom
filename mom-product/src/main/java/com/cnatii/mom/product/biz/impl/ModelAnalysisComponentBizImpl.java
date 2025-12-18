package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisComponentAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisComponentModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisComponentQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisComponentViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisComponentBiz;
import com.cnatii.mom.product.dao.ModelAnalysisComponentDao;
import com.cnatii.mom.product.entity.ModelAnalysisComponent;
import com.cnatii.mom.product.mapper.ModelAnalysisComponentMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式工序法分析部件表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Service
public class ModelAnalysisComponentBizImpl extends ServiceImpl<ModelAnalysisComponentDao, ModelAnalysisComponent> implements ModelAnalysisComponentBiz {

    private final ModelAnalysisComponentDao dao;

    @Autowired(required = false)
    public ModelAnalysisComponentBizImpl(ModelAnalysisComponentDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式工序法分析部件表信息
     *
     * @param addModelAnalysisComponentDto 新增款式工序法分析部件表信息
     * @return 新增款式工序法分析部件表信息
     */
    @Override
    public Boolean add(ModelAnalysisComponentAddDto addModelAnalysisComponentDto) {
        ModelAnalysisComponent info = ModelAnalysisComponentMapper.INSTANCE.addDto2Entity(addModelAnalysisComponentDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
        info.setComponentId(StringUtils.defaultString(info.getComponentId()));
        info.setComponentCode(StringUtils.defaultString(info.getComponentCode()));
        info.setComponentName(StringUtils.defaultString(info.getComponentName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式工序法分析部件表信息
     *
     * @param addModelAnalysisComponentDtoList 批量新增款式工序法分析部件表信息
     * @return 批量新增款式工序法分析部件表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelAnalysisComponentAddDto> addModelAnalysisComponentDtoList) {
        List<ModelAnalysisComponent> infoList = ModelAnalysisComponentMapper.INSTANCE.addDtoList2Entity(addModelAnalysisComponentDtoList);

        int size = infoList.size();
        int count = 0;
        for (ModelAnalysisComponent info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
            info.setComponentId(StringUtils.defaultString(info.getComponentId()));
            info.setComponentCode(StringUtils.defaultString(info.getComponentCode()));
            info.setComponentName(StringUtils.defaultString(info.getComponentName()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新款式工序法分析部件表信息
     *
     * @param modifyModelAnalysisComponentDto 更新款式工序法分析部件表信息
     * @return 更新款式工序法分析部件表信息
     */
    @Override
    public Boolean update(ModelAnalysisComponentModifyDto modifyModelAnalysisComponentDto) {
        ModelAnalysisComponent info = ModelAnalysisComponentMapper.INSTANCE.modifyDto2Entity(modifyModelAnalysisComponentDto);

        UpdateWrapper<ModelAnalysisComponent> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelAnalysisComponent::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式工序法分析部件表信息
     *
     * @param id 款式工序法分析部件表Id
     * @return 删除款式工序法分析部件表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelAnalysisComponent> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisComponent::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式工序法分析部件表 信息
     *
     * @param queryModelAnalysisComponentDto 查询款式工序法分析部件表dto
     * @return 款式工序法分析部件表 信息
     */
    @Override
    public ModelAnalysisComponent queryByModel(ModelAnalysisComponentQueryDto queryModelAnalysisComponentDto) {
        QueryWrapper<ModelAnalysisComponent> queryWrapper = buildQueryWrapper(queryModelAnalysisComponentDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式工序法分析部件表ID查询款式工序法分析部件表信息
     *
     * @param id 款式工序法分析部件表ID
     * @return 根据款式工序法分析部件表ID查询款式工序法分析部件表信息
     */
    @Override
    public ModelAnalysisComponent queryById(String id) {
        QueryWrapper<ModelAnalysisComponent> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisComponent::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式工序法分析部件表列表（不分页）
     *
     * @param queryModelAnalysisComponentDto 查询款式工序法分析部件表dto
     * @return 款式工序法分析部件表列表
     */
    @Override
    public List<ModelAnalysisComponent> queryList(ModelAnalysisComponentQueryDto queryModelAnalysisComponentDto) {

        // 1、查询款式工序法分析部件表列表信息
        return dao.selectList(buildQueryWrapper(queryModelAnalysisComponentDto));
    }


    /**
     * 分页查询款式工序法分析部件表列表
     *
     * @param queryModelAnalysisComponentDto 查询款式工序法分析部件表dto
     * @return 款式工序法分析部件表列表
     */
    @Override
    public PageInfo<ModelAnalysisComponentViewDto> queryModelAnalysisComponentPage(ModelAnalysisComponentQueryDto queryModelAnalysisComponentDto) {
        if (queryModelAnalysisComponentDto.getIndex() != null && queryModelAnalysisComponentDto.getSize() != null) {
            PageHelper.startPage(queryModelAnalysisComponentDto.getIndex(), queryModelAnalysisComponentDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式工序法分析部件表列表信息
        List<ModelAnalysisComponent> infoList = dao.selectList(buildQueryWrapper(queryModelAnalysisComponentDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelAnalysisComponent> srcPageInfo = new PageInfo<>(infoList);

        return ModelAnalysisComponentMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式工序法分析部件表条件信息
     *
     * @param queryModelAnalysisComponentDto 查询款式工序法分析部件表dto
     * @return 查询款式工序法分析部件表条件
     */
    private QueryWrapper<ModelAnalysisComponent> buildQueryWrapper(ModelAnalysisComponentQueryDto queryModelAnalysisComponentDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelAnalysisComponentDto);
    }
}
