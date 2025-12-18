package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.InstructFormBedNumAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormBedNumModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedNumQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormBedNumViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.crop.biz.InstructFormBedNumBiz;
import com.cnatii.mom.crop.dao.InstructFormBedNumDao;
import com.cnatii.mom.crop.entity.InstructFormBedNum;
import com.cnatii.mom.crop.mapper.InstructFormBedNumMapper;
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
public class InstructFormBedNumBizImpl extends ServiceImpl<InstructFormBedNumDao, InstructFormBedNum> implements InstructFormBedNumBiz {

    private final InstructFormBedNumDao dao;

    @Autowired(required = false)
    public InstructFormBedNumBizImpl(InstructFormBedNumDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪任务床次唛架信息
     *
     * @param addInstructFormBedNumDto 新增裁剪任务床次唛架信息
     * @return 新增裁剪任务床次唛架信息
     */
    @Override
    public Boolean add(InstructFormBedNumAddDto addInstructFormBedNumDto) {
        InstructFormBedNum info = InstructFormBedNumMapper.INSTANCE.addDto2Entity(addInstructFormBedNumDto);
        if (addInstructFormBedNumDto.getIsAutoFillSpecial() != null && addInstructFormBedNumDto.getIsAutoFillSpecial()) {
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
        info.setCropInstructFormMarkerPropId(StringUtils.defaultString(info.getCropInstructFormMarkerPropId()));
        info.setCropInstructFormBedId(StringUtils.defaultString(info.getCropInstructFormBedId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁剪任务床次唛架信息
     *
     * @param addInstructFormBedNumDtoList 批量新增裁剪任务床次唛架信息
     * @return 批量新增裁剪任务床次唛架信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructFormBedNumAddDto> addInstructFormBedNumDtoList) {
        List<InstructFormBedNum> infoList = InstructFormBedNumMapper.INSTANCE.addDtoList2Entity(addInstructFormBedNumDtoList);
        if (addInstructFormBedNumDtoList.get(0).getIsAutoFillSpecial() != null && addInstructFormBedNumDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (InstructFormBedNum info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setProductInstructCropId(StringUtils.defaultString(info.getProductInstructCropId()));
            info.setProductInstructCropCode(StringUtils.defaultString(info.getProductInstructCropCode()));
            info.setProductMarkerPropId(StringUtils.defaultString(info.getProductMarkerPropId()));
            info.setCropInstructFormMarkerPropId(StringUtils.defaultString(info.getCropInstructFormMarkerPropId()));
            info.setCropInstructFormBedId(StringUtils.defaultString(info.getCropInstructFormBedId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新裁剪任务床次唛架信息
     *
     * @param modifyInstructFormBedNumDto 更新裁剪任务床次唛架信息
     * @return 更新裁剪任务床次唛架信息
     */
    @Override
    public Boolean update(InstructFormBedNumModifyDto modifyInstructFormBedNumDto) {
        InstructFormBedNum info = InstructFormBedNumMapper.INSTANCE.modifyDto2Entity(modifyInstructFormBedNumDto);
        if (modifyInstructFormBedNumDto.getIsAutoFillSpecial() != null && modifyInstructFormBedNumDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<InstructFormBedNum> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructFormBedNum::getId, info.getId());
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
        QueryWrapper<InstructFormBedNum> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormBedNum::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪任务床次唛架 信息
     *
     * @param queryInstructFormBedNumDto 查询裁剪任务床次唛架dto
     * @return 裁剪任务床次唛架 信息
     */
    @Override
    public InstructFormBedNum queryByModel(InstructFormBedNumQueryDto queryInstructFormBedNumDto) {
        QueryWrapper<InstructFormBedNum> queryWrapper = buildQueryWrapper(queryInstructFormBedNumDto);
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
    public InstructFormBedNum queryById(String id) {
        QueryWrapper<InstructFormBedNum> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructFormBedNum::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪任务床次唛架列表（不分页）
     *
     * @param queryInstructFormBedNumDto 查询裁剪任务床次唛架dto
     * @return 裁剪任务床次唛架列表
     */
    @Override
    public List<InstructFormBedNum> queryList(InstructFormBedNumQueryDto queryInstructFormBedNumDto) {

        // 1、查询裁剪任务床次唛架列表信息
        return dao.selectList(buildQueryWrapper(queryInstructFormBedNumDto));
    }


    /**
     * 分页查询裁剪任务床次唛架列表
     *
     * @param queryInstructFormBedNumDto 查询裁剪任务床次唛架dto
     * @return 裁剪任务床次唛架列表
     */
    @Override
    public PageInfo<InstructFormBedNumViewDto> queryInstructFormBedNumPage(InstructFormBedNumQueryDto queryInstructFormBedNumDto) {
        if (queryInstructFormBedNumDto.getIndex() != null && queryInstructFormBedNumDto.getSize() != null) {
            PageHelper.startPage(queryInstructFormBedNumDto.getIndex(), queryInstructFormBedNumDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪任务床次唛架列表信息
        List<InstructFormBedNum> infoList = dao.selectList(buildQueryWrapper(queryInstructFormBedNumDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructFormBedNum> srcPageInfo = new PageInfo<>(infoList);

        return InstructFormBedNumMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询明细条件信息
     * @param queryDto
     * @return
     */
    private QueryWrapper<InstructFormBedNum> buildQueryWrapper(InstructFormBedNumQueryDto queryDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
