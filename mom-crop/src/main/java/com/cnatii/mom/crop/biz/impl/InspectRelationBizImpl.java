package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.InspectRelationAddDto;
import com.cnatii.mom.common.crop.dto.modify.InspectRelationModifyDto;
import com.cnatii.mom.common.crop.dto.query.InspectRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InspectRelationViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.InspectRelationBiz;
import com.cnatii.mom.crop.dao.InspectRelationDao;
import com.cnatii.mom.crop.entity.InspectRelation;
import com.cnatii.mom.crop.mapper.InspectRelationMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁剪检验关联表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@Service
public class InspectRelationBizImpl extends ServiceImpl<InspectRelationDao, InspectRelation> implements InspectRelationBiz {

    private final InspectRelationDao dao;

    @Autowired(required = false)
    public InspectRelationBizImpl(InspectRelationDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪检验关联表信息
     *
     * @param addInspectRelationDto 新增裁剪检验关联表信息
     * @return 新增裁剪检验关联表信息
     */
    @Override
    public Boolean add(InspectRelationAddDto addInspectRelationDto) {
        InspectRelation info = InspectRelationMapper.INSTANCE.addDto2Entity(addInspectRelationDto);

        info.setId(StringUtils.defaultString(info.getId()));

        info.setInspectId(StringUtils.defaultString(info.getInspectId()));
        info.setQualityTestProjectId(StringUtils.defaultString(info.getQualityTestProjectId()));
        info.setQualityTestProjectCode(StringUtils.defaultString(info.getQualityTestProjectCode()));
        info.setQualityTestProjectName(StringUtils.defaultString(info.getQualityTestProjectName()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁剪检验关联表信息
     *
     * @param addInspectRelationDtoList 批量新增裁剪检验关联表信息
     * @return 批量新增裁剪检验关联表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InspectRelationAddDto> addInspectRelationDtoList) {
        List<InspectRelation> infoList = InspectRelationMapper.INSTANCE.addDtoList2Entity(addInspectRelationDtoList);

        int size = infoList.size();
        int count = 0;
        for (InspectRelation info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));

            info.setInspectId(StringUtils.defaultString(info.getInspectId()));
            info.setQualityTestProjectId(StringUtils.defaultString(info.getQualityTestProjectId()));
            info.setQualityTestProjectCode(StringUtils.defaultString(info.getQualityTestProjectCode()));
            info.setQualityTestProjectName(StringUtils.defaultString(info.getQualityTestProjectName()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新裁剪检验关联表信息
     *
     * @param modifyInspectRelationDto 更新裁剪检验关联表信息
     * @return 更新裁剪检验关联表信息
     */
    @Override
    public Boolean update(InspectRelationModifyDto modifyInspectRelationDto) {
        InspectRelation info = InspectRelationMapper.INSTANCE.modifyDto2Entity(modifyInspectRelationDto);

        UpdateWrapper<InspectRelation> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InspectRelation::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪检验关联表信息
     *
     * @param id 裁剪检验关联表Id
     * @return 删除裁剪检验关联表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InspectRelation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InspectRelation::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪检验关联表 信息
     *
     * @param queryInspectRelationDto 查询裁剪检验关联表dto
     * @return 裁剪检验关联表 信息
     */
    @Override
    public InspectRelation queryByModel(InspectRelationQueryDto queryInspectRelationDto) {
        QueryWrapper<InspectRelation> queryWrapper = buildQueryWrapper(queryInspectRelationDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪检验关联表ID查询裁剪检验关联表信息
     *
     * @param id 裁剪检验关联表ID
     * @return 根据裁剪检验关联表ID查询裁剪检验关联表信息
     */
    @Override
    public InspectRelation queryById(String id) {
        QueryWrapper<InspectRelation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InspectRelation::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪检验关联表列表（不分页）
     *
     * @param queryInspectRelationDto 查询裁剪检验关联表dto
     * @return 裁剪检验关联表列表
     */
    @Override
    public List<InspectRelation> queryList(InspectRelationQueryDto queryInspectRelationDto) {

        // 1、查询裁剪检验关联表列表信息
        return dao.selectList(buildQueryWrapper(queryInspectRelationDto));
    }


    /**
     * 分页查询裁剪检验关联表列表
     *
     * @param queryInspectRelationDto 查询裁剪检验关联表dto
     * @return 裁剪检验关联表列表
     */
    @Override
    public PageInfo<InspectRelationViewDto> queryInspectRelationPage(InspectRelationQueryDto queryInspectRelationDto) {
        if (queryInspectRelationDto.getIndex() != null && queryInspectRelationDto.getSize() != null) {
            PageHelper.startPage(queryInspectRelationDto.getIndex(), queryInspectRelationDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪检验关联表列表信息
        List<InspectRelation> infoList = dao.selectList(buildQueryWrapper(queryInspectRelationDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InspectRelation> srcPageInfo = new PageInfo<>(infoList);

        return InspectRelationMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询裁剪检验关联表条件信息
     *
     * @param queryInspectRelationDto 查询裁剪检验关联表dto
     * @return 查询裁剪检验关联表条件
     */
    private QueryWrapper<InspectRelation> buildQueryWrapper(InspectRelationQueryDto queryInspectRelationDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryInspectRelationDto);
    }
}
