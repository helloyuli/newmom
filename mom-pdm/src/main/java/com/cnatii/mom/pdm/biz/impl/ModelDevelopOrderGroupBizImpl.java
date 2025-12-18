package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelDevelopOrderGroupAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelDevelopOrderGroupModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDevelopOrderGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDevelopOrderGroupViewDto;
import com.cnatii.mom.pdm.biz.ModelDevelopOrderGroupBiz;
import com.cnatii.mom.pdm.dao.ModelDevelopOrderGroupDao;
import com.cnatii.mom.pdm.entity.ModelDevelopOrderGroup;
import com.cnatii.mom.pdm.mapper.ModelDevelopOrderGroupMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 开发订单货号表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-05
 */
@Service
public class ModelDevelopOrderGroupBizImpl extends ServiceImpl<ModelDevelopOrderGroupDao, ModelDevelopOrderGroup> implements ModelDevelopOrderGroupBiz {

    private final ModelDevelopOrderGroupDao dao;

    @Autowired(required = false)
    public ModelDevelopOrderGroupBizImpl(ModelDevelopOrderGroupDao dao) {
        this.dao = dao;
    }


    /**
     * 新增开发订单货号表信息
     *
     * @param addModelDevelopOrderGroupDto 新增开发订单货号表信息
     * @return 新增开发订单货号表信息
     */
    @Override
    public Boolean add(ModelDevelopOrderGroupAddDto addModelDevelopOrderGroupDto) {
        ModelDevelopOrderGroup info = ModelDevelopOrderGroupMapper.INSTANCE.addDto2Entity(addModelDevelopOrderGroupDto);
        if (addModelDevelopOrderGroupDto.getIsAutoFillSpecial() != null && addModelDevelopOrderGroupDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelDevelopOrderGroupDto.getIsAutoFill() != null && addModelDevelopOrderGroupDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setColorGroupId(StringUtils.defaultString(info.getColorGroupId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColorName(StringUtils.defaultString(info.getColorName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增开发订单货号表信息
     *
     * @param addModelDevelopOrderGroupDtoList 批量新增开发订单货号表信息
     * @return 批量新增开发订单货号表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelDevelopOrderGroupAddDto> addModelDevelopOrderGroupDtoList) {
        List<ModelDevelopOrderGroup> infoList = ModelDevelopOrderGroupMapper.INSTANCE.addDtoList2Entity(addModelDevelopOrderGroupDtoList);
        if (addModelDevelopOrderGroupDtoList.get(0).getIsAutoFill() != null && addModelDevelopOrderGroupDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelDevelopOrderGroupDtoList.get(0).getIsAutoFillSpecial() != null && addModelDevelopOrderGroupDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelDevelopOrderGroup info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setColorGroupId(StringUtils.defaultString(info.getColorGroupId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColorName(StringUtils.defaultString(info.getColorName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新开发订单货号表信息
     *
     * @param modifyModelDevelopOrderGroupDto 更新开发订单货号表信息
     * @return 更新开发订单货号表信息
     */
    @Override
    public Boolean update(ModelDevelopOrderGroupModifyDto modifyModelDevelopOrderGroupDto) {
        ModelDevelopOrderGroup info = ModelDevelopOrderGroupMapper.INSTANCE.modifyDto2Entity(modifyModelDevelopOrderGroupDto);
        if (modifyModelDevelopOrderGroupDto.getIsAutoFillSpecial() != null && modifyModelDevelopOrderGroupDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelDevelopOrderGroupDto.getIsAutoFill() != null && modifyModelDevelopOrderGroupDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelDevelopOrderGroup> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelDevelopOrderGroup::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除开发订单货号表信息
     *
     * @param id 开发订单货号表Id
     * @return 删除开发订单货号表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelDevelopOrderGroup> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelDevelopOrderGroup::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询开发订单货号表 信息
     *
     * @param queryModelDevelopOrderGroupDto 查询开发订单货号表dto
     * @return 开发订单货号表 信息
     */
    @Override
    public ModelDevelopOrderGroup queryByModel(ModelDevelopOrderGroupQueryDto queryModelDevelopOrderGroupDto) {
        QueryWrapper<ModelDevelopOrderGroup> queryWrapper = buildQueryWrapper(queryModelDevelopOrderGroupDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据开发订单货号表ID查询开发订单货号表信息
     *
     * @param id 开发订单货号表ID
     * @return 根据开发订单货号表ID查询开发订单货号表信息
     */
    @Override
    public ModelDevelopOrderGroup queryById(String id) {
        QueryWrapper<ModelDevelopOrderGroup> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelDevelopOrderGroup::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询开发订单货号表列表（不分页）
     *
     * @param queryModelDevelopOrderGroupDto 查询开发订单货号表dto
     * @return 开发订单货号表列表
     */
    @Override
    public List<ModelDevelopOrderGroup> queryList(ModelDevelopOrderGroupQueryDto queryModelDevelopOrderGroupDto) {

        // 1、查询开发订单货号表列表信息
        return dao.selectList(buildQueryWrapper(queryModelDevelopOrderGroupDto));
    }


    /**
     * 分页查询开发订单货号表列表
     *
     * @param queryModelDevelopOrderGroupDto 查询开发订单货号表dto
     * @return 开发订单货号表列表
     */
    @Override
    public PageInfo<ModelDevelopOrderGroupViewDto> queryModelDevelopOrderGroupPage(ModelDevelopOrderGroupQueryDto queryModelDevelopOrderGroupDto) {
        if (queryModelDevelopOrderGroupDto.getIndex() != null && queryModelDevelopOrderGroupDto.getSize() != null) {
            PageHelper.startPage(queryModelDevelopOrderGroupDto.getIndex(), queryModelDevelopOrderGroupDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询开发订单货号表列表信息
        List<ModelDevelopOrderGroup> infoList = dao.selectList(buildQueryWrapper(queryModelDevelopOrderGroupDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelDevelopOrderGroup> srcPageInfo = new PageInfo<>(infoList);

        return ModelDevelopOrderGroupMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    @Override
    public PageInfo<ModelDevelopOrderGroupViewDto> queryTaskAndProocessPage(ModelDevelopOrderGroupQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        QueryWrapper<ModelDevelopOrderGroup> queryWrapper = getOrderGroupQueryWrapper(queryDto);
        // 1、查询开发订单货号表列表信息
        List<ModelDevelopOrderGroup> infoList = dao.queryTaskAndGroupPage(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelDevelopOrderGroup> srcPageInfo = new PageInfo<>(infoList);

        return ModelDevelopOrderGroupMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件构造器
     *
     * @param queryDto 查询dto
     * @return {@link QueryWrapper }<{@link ModelDevelopOrderGroup }>
     */
    private static QueryWrapper<ModelDevelopOrderGroup> getOrderGroupQueryWrapper(ModelDevelopOrderGroupQueryDto queryDto) {
        QueryWrapper<ModelDevelopOrderGroup> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("a.del_flag", 0);
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.like("a.model_code", queryDto.getModelCode());
        }
        if (StrUtil.isNotBlank(queryDto.getLikeModelCode())) {
            queryWrapper.like("a.model_code", queryDto.getLikeModelCode());
        }
        if (StrUtil.isNotBlank(queryDto.getSeriesName())){
            queryWrapper.eq("a.series_name", queryDto.getSeriesName());
        }
        if (StrUtil.isNotBlank(queryDto.getQuarterDictionaryDetailCode())) {
            queryWrapper.eq("b.quarter_dictionary_detail_code", queryDto.getQuarterDictionaryDetailCode());
        }

        if (StrUtil.isNotBlank(queryDto.getBrandId())) {
            queryWrapper.eq("b.brand_id", queryDto.getBrandId());
        }
        if (StrUtil.isNotBlank(queryDto.getStageDictionaryDetailCode())) {
            queryWrapper.eq("b.stage_dictionary_detail_code", queryDto.getStageDictionaryDetailCode());
        }

        if (queryDto.getDevelopOrderStatus() != null) {
            queryWrapper.eq("b.develop_order_status", queryDto.getDevelopOrderStatus());
        }
        if (queryDto.getKnitWovenCode() != null) {
            queryWrapper.eq("a.knit_woven_code", queryDto.getKnitWovenCode());
        }
        if (queryDto.getBusinessPieceId() != null) {
            queryWrapper.eq("a.business_piece_id", queryDto.getBusinessPieceId());
        }

        if (queryDto.getConfirmStatus()!= null){
            queryWrapper.eq("a.confirm_status", queryDto.getConfirmStatus());
        }

        if (StringUtils.isBlank(queryDto.getSortColumn())) {
            queryWrapper.orderByDesc("a.create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }
        return queryWrapper;
    }

    /**
     * 根据条件分页查询开发订单货号表列表（不分页）
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelDevelopOrderGroupViewDto }>
     */
    @Override
    public List<ModelDevelopOrderGroupViewDto> queryTaskAndProocessList(ModelDevelopOrderGroupQueryDto queryDto) {
        List<ModelDevelopOrderGroup> modelDevelopOrderGroups = dao.queryTaskAndGroupPage(getOrderGroupQueryWrapper(queryDto));
        return ModelDevelopOrderGroupMapper.INSTANCE.entityList2ViewDtoList(modelDevelopOrderGroups);
    }

    /**
     * 组装查询开发订单货号表条件信息
     *
     * @param queryModelDevelopOrderGroupDto 查询开发订单货号表dto
     * @return 查询开发订单货号表条件
     */
    private QueryWrapper<ModelDevelopOrderGroup> buildQueryWrapper(ModelDevelopOrderGroupQueryDto queryModelDevelopOrderGroupDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryModelDevelopOrderGroupDto);
    }
}
