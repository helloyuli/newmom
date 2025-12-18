package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.InstructFormRelationAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormRelationModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.InstructFormRelationBiz;
import com.cnatii.mom.crop.dao.InstructFormRelationDao;
import com.cnatii.mom.crop.entity.InstructFormRelation;
import com.cnatii.mom.crop.mapper.InstructFormRelationMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁剪床次报工记录表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-10-30
 */
@Service
public class InstructFormRelationBizImpl extends ServiceImpl<InstructFormRelationDao, InstructFormRelation> implements InstructFormRelationBiz {

    private final InstructFormRelationDao dao;

    @Autowired(required = false)
    public InstructFormRelationBizImpl(InstructFormRelationDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪床次报工记录表信息
     *
     * @param addInstructFormRelationDto 新增裁剪床次报工记录表信息
     * @return 新增裁剪床次报工记录表信息
     */
    @Override
    public Boolean add(InstructFormRelationAddDto addInstructFormRelationDto) {
        InstructFormRelation info = InstructFormRelationMapper.INSTANCE.addDto2Entity(addInstructFormRelationDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setCropCode(StringUtils.defaultString(info.getCropCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁剪床次报工记录表信息
     *
     * @param addInstructFormRelationDtoList 批量新增裁剪床次报工记录表信息
     * @return 批量新增裁剪床次报工记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructFormRelationAddDto> addInstructFormRelationDtoList) {
        List<InstructFormRelation> infoList = InstructFormRelationMapper.INSTANCE.addDtoList2Entity(addInstructFormRelationDtoList);

        int size = infoList.size();
        int count = 0;
        for (InstructFormRelation info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setCropCode(StringUtils.defaultString(info.getCropCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新裁剪床次报工记录表信息
     *
     * @param modifyInstructFormRelationDto 更新裁剪床次报工记录表信息
     * @return 更新裁剪床次报工记录表信息
     */
    @Override
    public Boolean update(InstructFormRelationModifyDto modifyInstructFormRelationDto) {
        InstructFormRelation info = InstructFormRelationMapper.INSTANCE.modifyDto2Entity(modifyInstructFormRelationDto);

        UpdateWrapper<InstructFormRelation> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructFormRelation::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪床次报工记录表信息
     *
     * @param id 裁剪床次报工记录表Id
     * @return 删除裁剪床次报工记录表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructFormRelation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormRelation::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪床次报工记录表 信息
     *
     * @param queryInstructFormRelationDto 查询裁剪床次报工记录表dto
     * @return 裁剪床次报工记录表 信息
     */
    @Override
    public InstructFormRelation queryByModel(InstructFormRelationQueryDto queryInstructFormRelationDto) {
        QueryWrapper<InstructFormRelation> queryWrapper = buildQueryWrapper(queryInstructFormRelationDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪床次报工记录表ID查询裁剪床次报工记录表信息
     *
     * @param id 裁剪床次报工记录表ID
     * @return 根据裁剪床次报工记录表ID查询裁剪床次报工记录表信息
     */
    @Override
    public InstructFormRelation queryById(String id) {
        QueryWrapper<InstructFormRelation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormRelation::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪床次报工记录表列表（不分页）
     *
     * @param queryInstructFormRelationDto 查询裁剪床次报工记录表dto
     * @return 裁剪床次报工记录表列表
     */
    @Override
    public List<InstructFormRelation> queryList(InstructFormRelationQueryDto queryInstructFormRelationDto) {

        // 1、查询裁剪床次报工记录表列表信息
        return dao.selectList(buildQueryWrapper(queryInstructFormRelationDto));
    }


    /**
     * 分页查询裁剪床次报工记录表列表
     *
     * @param queryInstructFormRelationDto 查询裁剪床次报工记录表dto
     * @return 裁剪床次报工记录表列表
     */
    @Override
    public PageInfo<InstructFormRelationViewDto> queryInstructFormRelationPage(InstructFormRelationQueryDto queryInstructFormRelationDto) {
        if (queryInstructFormRelationDto.getIndex() != null && queryInstructFormRelationDto.getSize() != null) {
            PageHelper.startPage(queryInstructFormRelationDto.getIndex(), queryInstructFormRelationDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪床次报工记录表列表信息
        List<InstructFormRelation> infoList = dao.selectList(buildQueryWrapper(queryInstructFormRelationDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructFormRelation> srcPageInfo = new PageInfo<>(infoList);

        return InstructFormRelationMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询裁剪床次报工记录表条件信息
     *
     * @param queryInstructFormRelationDto 查询裁剪床次报工记录表dto
     * @return 查询裁剪床次报工记录表条件
     */
    private QueryWrapper<InstructFormRelation> buildQueryWrapper(InstructFormRelationQueryDto queryInstructFormRelationDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryInstructFormRelationDto);
    }
}
