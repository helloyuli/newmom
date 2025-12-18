package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelNodeExplainAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelNodeExplainModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelNodeExplainQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelNodeExplainViewDto;
import com.cnatii.mom.pdm.biz.ModelNodeExplainBiz;
import com.cnatii.mom.pdm.dao.ModelNodeExplainDao;
import com.cnatii.mom.pdm.entity.ModelNodeExplain;
import com.cnatii.mom.pdm.mapper.ModelNodeExplainMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式节点说明 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class ModelNodeExplainBizImpl extends ServiceImpl<ModelNodeExplainDao, ModelNodeExplain> implements ModelNodeExplainBiz {

    private final ModelNodeExplainDao dao;

    @Autowired(required = false)
    public ModelNodeExplainBizImpl(ModelNodeExplainDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式节点说明信息
     *
     * @param addModelNodeExplainDto 新增款式节点说明信息
     * @return 新增款式节点说明信息
     */
    @Override
    public Boolean add(ModelNodeExplainAddDto addModelNodeExplainDto) {
        ModelNodeExplain info = ModelNodeExplainMapper.INSTANCE.addDto2Entity(addModelNodeExplainDto);
        if (addModelNodeExplainDto.getIsAutoFillSpecial() != null && addModelNodeExplainDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelNodeExplainDto.getIsAutoFill() != null && addModelNodeExplainDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setNodeId(StringUtils.defaultString(info.getNodeId()));
        info.setNodeName(StringUtils.defaultString(info.getNodeName()));
        info.setFileUrl(StringUtils.defaultString(info.getFileUrl()));
        info.setDesignMemo(StringUtils.defaultString(info.getDesignMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式节点说明信息
     *
     * @param addModelNodeExplainDtoList 批量新增款式节点说明信息
     * @return 批量新增款式节点说明信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelNodeExplainAddDto> addModelNodeExplainDtoList) {
        List<ModelNodeExplain> infoList = ModelNodeExplainMapper.INSTANCE.addDtoList2Entity(addModelNodeExplainDtoList);
        if (addModelNodeExplainDtoList.get(0).getIsAutoFill() != null && addModelNodeExplainDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelNodeExplainDtoList.get(0).getIsAutoFillSpecial() != null && addModelNodeExplainDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelNodeExplain info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setNodeId(StringUtils.defaultString(info.getNodeId()));
            info.setNodeName(StringUtils.defaultString(info.getNodeName()));
            info.setFileUrl(StringUtils.defaultString(info.getFileUrl()));
            info.setDesignMemo(StringUtils.defaultString(info.getDesignMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式节点说明信息
     *
     * @param modifyModelNodeExplainDto 更新款式节点说明信息
     * @return 更新款式节点说明信息
     */
    @Override
    public Boolean update(ModelNodeExplainModifyDto modifyModelNodeExplainDto) {
        ModelNodeExplain info = ModelNodeExplainMapper.INSTANCE.modifyDto2Entity(modifyModelNodeExplainDto);
        if (modifyModelNodeExplainDto.getIsAutoFillSpecial() != null && modifyModelNodeExplainDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelNodeExplainDto.getIsAutoFill() != null && modifyModelNodeExplainDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelNodeExplain> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelNodeExplain::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式节点说明信息
     *
     * @param id 款式节点说明Id
     * @return 删除款式节点说明信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelNodeExplain> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelNodeExplain::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式节点说明 信息
     *
     * @param queryModelNodeExplainDto 查询款式节点说明dto
     * @return 款式节点说明 信息
     */
    @Override
    public ModelNodeExplain queryByModel(ModelNodeExplainQueryDto queryModelNodeExplainDto) {
        QueryWrapper<ModelNodeExplain> queryWrapper = buildQueryWrapper(queryModelNodeExplainDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式节点说明ID查询款式节点说明信息
     *
     * @param id 款式节点说明ID
     * @return 根据款式节点说明ID查询款式节点说明信息
     */
    @Override
    public ModelNodeExplain queryById(String id) {
        QueryWrapper<ModelNodeExplain> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelNodeExplain::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式节点说明列表（不分页）
     *
     * @param queryModelNodeExplainDto 查询款式节点说明dto
     * @return 款式节点说明列表
     */
    @Override
    public List<ModelNodeExplain> queryList(ModelNodeExplainQueryDto queryModelNodeExplainDto) {

        // 1、查询款式节点说明列表信息
        return dao.selectList(buildQueryWrapper(queryModelNodeExplainDto));
    }


    /**
     * 分页查询款式节点说明列表
     *
     * @param queryModelNodeExplainDto 查询款式节点说明dto
     * @return 款式节点说明列表
     */
    @Override
    public PageInfo<ModelNodeExplainViewDto> queryModelNodeExplainPage(ModelNodeExplainQueryDto queryModelNodeExplainDto) {
        if (queryModelNodeExplainDto.getIndex() != null && queryModelNodeExplainDto.getSize() != null) {
            PageHelper.startPage(queryModelNodeExplainDto.getIndex(), queryModelNodeExplainDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式节点说明列表信息
        List<ModelNodeExplain> infoList = dao.selectList(buildQueryWrapper(queryModelNodeExplainDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelNodeExplain> srcPageInfo = new PageInfo<>(infoList);

        return ModelNodeExplainMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式节点说明条件信息
     *
     * @param queryModelNodeExplainDto 查询款式节点说明dto
     * @return 查询款式节点说明条件
     */
    private QueryWrapper<ModelNodeExplain> buildQueryWrapper(ModelNodeExplainQueryDto queryModelNodeExplainDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryModelNodeExplainDto);
    }
}
