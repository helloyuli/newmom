package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.InstructFormBedAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormBedModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormBedViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.crop.biz.InstructFormBedBiz;
import com.cnatii.mom.crop.dao.InstructFormBedDao;
import com.cnatii.mom.crop.entity.InstructFormBed;
import com.cnatii.mom.crop.mapper.InstructFormBedMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁剪任务床次唛架 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Service
public class InstructFormBedBizImpl extends ServiceImpl<InstructFormBedDao, InstructFormBed> implements InstructFormBedBiz {

    private final InstructFormBedDao dao;

    @Autowired(required = false)
    public InstructFormBedBizImpl(InstructFormBedDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪任务床次唛架信息
     *
     * @param addInstructFormBedDto 新增裁剪任务床次唛架信息
     * @return 新增裁剪任务床次唛架信息
     */
    @Override
    public Boolean add(InstructFormBedAddDto addInstructFormBedDto) {
        InstructFormBed info = InstructFormBedMapper.INSTANCE.addDto2Entity(addInstructFormBedDto);
        if (addInstructFormBedDto.getIsAutoFillSpecial() != null && addInstructFormBedDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setProductInstructCropId(StringUtils.defaultString(info.getProductInstructCropId()));
        info.setProductInstructCropCode(StringUtils.defaultString(info.getProductInstructCropCode()));
        info.setProductMarkerPropId(StringUtils.defaultString(info.getProductMarkerPropId()));
        info.setProductMarkerPropBedId(StringUtils.defaultString(info.getProductMarkerPropBedId()));
        info.setCropInstructFormMarkerPropId(StringUtils.defaultString(info.getCropInstructFormMarkerPropId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setPartCodeMemo(StringUtils.defaultString(info.getPartCodeMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁剪任务床次唛架信息
     *
     * @param addInstructFormBedDtoList 批量新增裁剪任务床次唛架信息
     * @return 批量新增裁剪任务床次唛架信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructFormBedAddDto> addInstructFormBedDtoList) {
        List<InstructFormBed> infoList = InstructFormBedMapper.INSTANCE.addDtoList2Entity(addInstructFormBedDtoList);
        if (addInstructFormBedDtoList.get(0).getIsAutoFillSpecial() != null && addInstructFormBedDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (InstructFormBed info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setProductInstructCropId(StringUtils.defaultString(info.getProductInstructCropId()));
            info.setProductInstructCropCode(StringUtils.defaultString(info.getProductInstructCropCode()));
            info.setProductMarkerPropId(StringUtils.defaultString(info.getProductMarkerPropId()));
            info.setProductMarkerPropBedId(StringUtils.defaultString(info.getProductMarkerPropBedId()));
            info.setCropInstructFormMarkerPropId(StringUtils.defaultString(info.getCropInstructFormMarkerPropId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setPartCodeMemo(StringUtils.defaultString(info.getPartCodeMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新裁剪任务床次唛架信息
     *
     * @param modifyInstructFormBedDto 更新裁剪任务床次唛架信息
     * @return 更新裁剪任务床次唛架信息
     */
    @Override
    public Boolean update(InstructFormBedModifyDto modifyInstructFormBedDto) {
        InstructFormBed info = InstructFormBedMapper.INSTANCE.modifyDto2Entity(modifyInstructFormBedDto);
        if (modifyInstructFormBedDto.getIsAutoFillSpecial() != null && modifyInstructFormBedDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<InstructFormBed> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructFormBed::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪任务床次唛架信息
     *
     * @param id 裁剪任务床次唛架Id
     * @return 删除裁剪任务床次唛架信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructFormBed> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormBed::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪任务床次唛架 信息
     *
     * @param queryInstructFormBedDto 查询裁剪任务床次唛架dto
     * @return 裁剪任务床次唛架 信息
     */
    @Override
    public InstructFormBed queryByModel(InstructFormBedQueryDto queryInstructFormBedDto) {
        QueryWrapper<InstructFormBed> queryWrapper = buildQueryWrapper(queryInstructFormBedDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪任务床次唛架ID查询裁剪任务床次唛架信息
     *
     * @param id 裁剪任务床次唛架ID
     * @return 根据裁剪任务床次唛架ID查询裁剪任务床次唛架信息
     */
    @Override
    public InstructFormBed queryById(String id) {
        QueryWrapper<InstructFormBed> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormBed::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪任务床次唛架列表（不分页）
     *
     * @param queryInstructFormBedDto 查询裁剪任务床次唛架dto
     * @return 裁剪任务床次唛架列表
     */
    @Override
    public List<InstructFormBed> queryList(InstructFormBedQueryDto queryInstructFormBedDto) {

        // 1、查询裁剪任务床次唛架列表信息
        return dao.selectList(buildQueryWrapper(queryInstructFormBedDto));
    }


    /**
     * 分页查询裁剪任务床次唛架列表
     *
     * @param queryInstructFormBedDto 查询裁剪任务床次唛架dto
     * @return 裁剪任务床次唛架列表
     */
    @Override
    public PageInfo<InstructFormBedViewDto> queryInstructFormBedPage(InstructFormBedQueryDto queryInstructFormBedDto) {
        if (queryInstructFormBedDto.getIndex() != null && queryInstructFormBedDto.getSize() != null) {
            PageHelper.startPage(queryInstructFormBedDto.getIndex(), queryInstructFormBedDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪任务床次唛架列表信息
        List<InstructFormBed> infoList = dao.selectList(buildQueryWrapper(queryInstructFormBedDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructFormBed> srcPageInfo = new PageInfo<>(infoList);

        return InstructFormBedMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询明细条件信息
     * @param queryDto
     * @return
     */
    private QueryWrapper<InstructFormBed> buildQueryWrapper(InstructFormBedQueryDto queryDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
