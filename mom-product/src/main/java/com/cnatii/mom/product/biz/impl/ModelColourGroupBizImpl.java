package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelColourGroupAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelColourGroupModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelBomItemQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.product.biz.ModelColourGroupBiz;
import com.cnatii.mom.product.dao.ModelColourGroupDao;
import com.cnatii.mom.product.entity.ModelBomItem;
import com.cnatii.mom.product.entity.ModelColourGroup;
import com.cnatii.mom.product.mapper.ModelColourGroupMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式基础信息-关联色域 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Service
public class ModelColourGroupBizImpl extends ServiceImpl<ModelColourGroupDao, ModelColourGroup> implements ModelColourGroupBiz {

    private final ModelColourGroupDao dao;

    @Autowired(required = false)
    public ModelColourGroupBizImpl(ModelColourGroupDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式基础信息-关联色域信息
     *
     * @param addModelColourGroupDto 新增款式基础信息-关联色域信息
     * @return 新增款式基础信息-关联色域信息
     */
    @Override
    public Boolean add(ModelColourGroupAddDto addModelColourGroupDto) {
        ModelColourGroup info = ModelColourGroupMapper.INSTANCE.addDto2Entity(addModelColourGroupDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
        info.setColourDictionaryDetailName(StringUtils.defaultString(info.getColourDictionaryDetailName()));
        info.setColourDictionaryDetailCode(StringUtils.defaultString(info.getColourDictionaryDetailCode()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式基础信息-关联色域信息
     *
     * @param addModelColourGroupDtoList 批量新增款式基础信息-关联色域信息
     * @return 批量新增款式基础信息-关联色域信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelColourGroupAddDto> addModelColourGroupDtoList) {
        List<ModelColourGroup> infoList = ModelColourGroupMapper.INSTANCE.addDtoList2Entity(addModelColourGroupDtoList);

        for (ModelColourGroup info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
            info.setColourDictionaryDetailName(StringUtils.defaultString(info.getColourDictionaryDetailName()));
            info.setColourDictionaryDetailCode(StringUtils.defaultString(info.getColourDictionaryDetailCode()));
            info.setOldArticleNo(StringUtils.defaultString(info.getOldArticleNo(), info.getColourArticleNo()));
        }
        VOUtil.fillCreateList(infoList);
        this.saveBatch(infoList);
        return true;
    }


    /**
     * 更新款式基础信息-关联色域信息
     *
     * @param modifyModelColourGroupDto 更新款式基础信息-关联色域信息
     * @return 更新款式基础信息-关联色域信息
     */
    @Override
    public Boolean update(ModelColourGroupModifyDto modifyModelColourGroupDto) {
        ModelColourGroup info = ModelColourGroupMapper.INSTANCE.modifyDto2Entity(modifyModelColourGroupDto);

        UpdateWrapper<ModelColourGroup> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelColourGroup::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式基础信息-关联色域信息
     *
     * @param id 款式基础信息-关联色域Id
     * @return 删除款式基础信息-关联色域信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelColourGroup> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelColourGroup::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式基础信息-关联色域 信息
     *
     * @param queryModelColourGroupDto 查询款式基础信息-关联色域dto
     * @return 款式基础信息-关联色域 信息
     */
    @Override
    public ModelColourGroup queryByModel(ModelColourGroupQueryDto queryModelColourGroupDto) {
        QueryWrapper<ModelColourGroup> queryWrapper = buildQueryWrapper(queryModelColourGroupDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式基础信息-关联色域ID查询款式基础信息-关联色域信息
     *
     * @param id 款式基础信息-关联色域ID
     * @return 根据款式基础信息-关联色域ID查询款式基础信息-关联色域信息
     */
    @Override
    public ModelColourGroup queryById(String id) {
        QueryWrapper<ModelColourGroup> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelColourGroup::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式基础信息-关联色域列表（不分页）
     *
     * @param queryModelColourGroupDto 查询款式基础信息-关联色域dto
     * @return 款式基础信息-关联色域列表
     */
    @Override
    public List<ModelColourGroup> queryList(ModelColourGroupQueryDto queryModelColourGroupDto) {

        // 1、查询款式基础信息-关联色域列表信息
        return dao.selectList(buildQueryWrapper(queryModelColourGroupDto));
    }


    /**
     * 分页查询款式基础信息-关联色域列表
     *
     * @param queryModelColourGroupDto 查询款式基础信息-关联色域dto
     * @return 款式基础信息-关联色域列表
     */
    @Override
    public PageInfo<ModelColourGroupViewDto> queryModelColourGroupPage(ModelColourGroupQueryDto queryModelColourGroupDto) {
        if (queryModelColourGroupDto.getIndex() != null && queryModelColourGroupDto.getSize() != null) {
            PageHelper.startPage(queryModelColourGroupDto.getIndex(), queryModelColourGroupDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式基础信息-关联色域列表信息
        List<ModelColourGroup> infoList = dao.selectList(buildQueryWrapper(queryModelColourGroupDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelColourGroup> srcPageInfo = new PageInfo<>(infoList);

        return ModelColourGroupMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }
    //queryModelColourGroupByModelId

    @Override
    public PageInfo<ModelColourGroupViewDto> queryModelColourGroupByModelIdPage(ModelColourGroupQueryDto queryModelColourGroupDto) {
        if (queryModelColourGroupDto.getIndex() != null && queryModelColourGroupDto.getSize() != null) {
            PageHelper.startPage(queryModelColourGroupDto.getIndex(), queryModelColourGroupDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式基础信息-关联色域列表信息
        List<ModelColourGroupViewDto> infoList = dao.queryModelColourGroupByModelId(queryModelColourGroupDto);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelColourGroupViewDto> srcPageInfo = new PageInfo<>(infoList);

        return srcPageInfo;
    }

    @Override
    public void deleteByQueryWrapper(QueryWrapper<ModelColourGroup> colourGroupQueryWrapper) {
        dao.delete(colourGroupQueryWrapper);
    }

    @Override
    public List<ModelColourGroupViewDto> queryModelColourGroupByModelId(ModelColourGroupQueryDto queryModelColourGroupDto) {
        // 1、查询款式基础信息-关联色域列表信息
        List<ModelColourGroupViewDto> infoList = dao.queryModelColourGroupByModelId(queryModelColourGroupDto);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }
        return infoList;
    }


    /**
     * 组装查询明细条件信息
     * @param queryDto
     * @return
     */
    private QueryWrapper<ModelColourGroup> buildQueryWrapper(ModelColourGroupQueryDto queryDto) {
        QueryWrapper<ModelColourGroup> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDto,false);
        if (StrUtil.isBlank(queryDto.getSortColumn())) {
            queryWrapper.orderByAsc("sort");
        }else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }
        return queryWrapper;
    }

}
