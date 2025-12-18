package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SizeGroupMeasureAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupMeasureModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupMeasureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupMeasureViewDto;
import com.cnatii.mom.pdm.biz.SizeGroupMeasureBiz;
import com.cnatii.mom.pdm.dao.SizeGroupMeasureDao;
import com.cnatii.mom.pdm.entity.SizeGroupMeasure;
import com.cnatii.mom.pdm.mapper.SizeGroupMeasureMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式尺寸库-关联尺码 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-07-04
 */
@Service
public class SizeGroupMeasureBizImpl extends ServiceImpl<SizeGroupMeasureDao, SizeGroupMeasure> implements SizeGroupMeasureBiz {

    private final SizeGroupMeasureDao dao;

    @Autowired(required = false)
    public SizeGroupMeasureBizImpl(SizeGroupMeasureDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式尺寸库-关联尺码信息
     *
     * @param addSizeGroupMeasureDto 新增款式尺寸库-关联尺码信息
     * @return 新增款式尺寸库-关联尺码信息
     */
    @Override
    public Boolean add(SizeGroupMeasureAddDto addSizeGroupMeasureDto) {
        SizeGroupMeasure info = SizeGroupMeasureMapper.INSTANCE.addDto2Entity(addSizeGroupMeasureDto);
        if (addSizeGroupMeasureDto.getIsAutoFillSpecial() != null && addSizeGroupMeasureDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSizeGroupMeasureDto.getIsAutoFill() != null && addSizeGroupMeasureDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setSizeGroupId(StringUtils.defaultString(info.getSizeGroupId()));
        info.setSizeDetailName(StringUtils.defaultString(info.getSizeDetailName()));
        info.setSizeDetailCode(StringUtils.defaultString(info.getSizeDetailCode()));
        info.setDataSizeId(StringUtils.defaultString(info.getDataSizeId()));
        info.setDataSizeName(StringUtils.defaultString(info.getDataSizeName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式尺寸库-关联尺码信息
     *
     * @param addSizeGroupMeasureDtoList 批量新增款式尺寸库-关联尺码信息
     * @return 批量新增款式尺寸库-关联尺码信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SizeGroupMeasureAddDto> addSizeGroupMeasureDtoList) {
        List<SizeGroupMeasure> infoList = SizeGroupMeasureMapper.INSTANCE.addDtoList2Entity(addSizeGroupMeasureDtoList);
        if (addSizeGroupMeasureDtoList.get(0).getIsAutoFill() != null && addSizeGroupMeasureDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSizeGroupMeasureDtoList.get(0).getIsAutoFillSpecial() != null && addSizeGroupMeasureDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SizeGroupMeasure info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSizeGroupId(StringUtils.defaultString(info.getSizeGroupId()));
            info.setSizeDetailName(StringUtils.defaultString(info.getSizeDetailName()));
            info.setSizeDetailCode(StringUtils.defaultString(info.getSizeDetailCode()));
            info.setDataSizeId(StringUtils.defaultString(info.getDataSizeId()));
            info.setDataSizeName(StringUtils.defaultString(info.getDataSizeName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式尺寸库-关联尺码信息
     *
     * @param modifySizeGroupMeasureDto 更新款式尺寸库-关联尺码信息
     * @return 更新款式尺寸库-关联尺码信息
     */
    @Override
    public Boolean update(SizeGroupMeasureModifyDto modifySizeGroupMeasureDto) {
        SizeGroupMeasure info = SizeGroupMeasureMapper.INSTANCE.modifyDto2Entity(modifySizeGroupMeasureDto);
        if (modifySizeGroupMeasureDto.getIsAutoFillSpecial() != null && modifySizeGroupMeasureDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySizeGroupMeasureDto.getIsAutoFill() != null && modifySizeGroupMeasureDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SizeGroupMeasure> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SizeGroupMeasure::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式尺寸库-关联尺码信息
     *
     * @param id 款式尺寸库-关联尺码Id
     * @return 删除款式尺寸库-关联尺码信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SizeGroupMeasure> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SizeGroupMeasure::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式尺寸库-关联尺码 信息
     *
     * @param querySizeGroupMeasureDto 查询款式尺寸库-关联尺码dto
     * @return 款式尺寸库-关联尺码 信息
     */
    @Override
    public SizeGroupMeasure queryByModel(SizeGroupMeasureQueryDto querySizeGroupMeasureDto) {
        QueryWrapper<SizeGroupMeasure> queryWrapper = buildQueryWrapper(querySizeGroupMeasureDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式尺寸库-关联尺码ID查询款式尺寸库-关联尺码信息
     *
     * @param id 款式尺寸库-关联尺码ID
     * @return 根据款式尺寸库-关联尺码ID查询款式尺寸库-关联尺码信息
     */
    @Override
    public SizeGroupMeasure queryById(String id) {
        QueryWrapper<SizeGroupMeasure> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SizeGroupMeasure::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式尺寸库-关联尺码列表（不分页）
     *
     * @param querySizeGroupMeasureDto 查询款式尺寸库-关联尺码dto
     * @return 款式尺寸库-关联尺码列表
     */
    @Override
    public List<SizeGroupMeasure> queryList(SizeGroupMeasureQueryDto querySizeGroupMeasureDto) {

        // 1、查询款式尺寸库-关联尺码列表信息
        return dao.selectList(buildQueryWrapper(querySizeGroupMeasureDto));
    }


    /**
     * 分页查询款式尺寸库-关联尺码列表
     *
     * @param querySizeGroupMeasureDto 查询款式尺寸库-关联尺码dto
     * @return 款式尺寸库-关联尺码列表
     */
    @Override
    public PageInfo<SizeGroupMeasureViewDto> querySizeGroupMeasurePage(SizeGroupMeasureQueryDto querySizeGroupMeasureDto) {
        if (querySizeGroupMeasureDto.getIndex() != null && querySizeGroupMeasureDto.getSize() != null) {
            PageHelper.startPage(querySizeGroupMeasureDto.getIndex(), querySizeGroupMeasureDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式尺寸库-关联尺码列表信息
        List<SizeGroupMeasure> infoList = dao.selectList(buildQueryWrapper(querySizeGroupMeasureDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SizeGroupMeasure> srcPageInfo = new PageInfo<>(infoList);

        return SizeGroupMeasureMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式尺寸库-关联尺码条件信息
     *
     * @param querySizeGroupMeasureDto 查询款式尺寸库-关联尺码dto
     * @return 查询款式尺寸库-关联尺码条件
     */
    private QueryWrapper<SizeGroupMeasure> buildQueryWrapper(SizeGroupMeasureQueryDto querySizeGroupMeasureDto) {

        return QueryWrapperUtil.buildQueryWrapper(querySizeGroupMeasureDto);
    }
}
