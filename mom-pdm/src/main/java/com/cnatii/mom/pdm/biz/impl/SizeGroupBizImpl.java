package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SizeGroupAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupViewDto;
import com.cnatii.mom.pdm.biz.SizeGroupBiz;
import com.cnatii.mom.pdm.dao.SizeGroupDao;
import com.cnatii.mom.pdm.entity.SizeGroup;
import com.cnatii.mom.pdm.mapper.SizeGroupMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式尺寸库 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class SizeGroupBizImpl extends ServiceImpl<SizeGroupDao, SizeGroup> implements SizeGroupBiz {

    private final SizeGroupDao dao;

    @Autowired(required = false)
    public SizeGroupBizImpl(SizeGroupDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式尺寸库信息
     *
     * @param addSizeGroupDto 新增款式尺寸库信息
     * @return 新增款式尺寸库信息
     */
    @Override
    public Boolean add(SizeGroupAddDto addSizeGroupDto) {
        SizeGroup info = SizeGroupMapper.INSTANCE.addDto2Entity(addSizeGroupDto);
        if (addSizeGroupDto.getIsAutoFillSpecial() != null && addSizeGroupDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSizeGroupDto.getIsAutoFill() != null && addSizeGroupDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setSexCode(StringUtils.defaultString(info.getSexCode()));
        info.setSexName(StringUtils.defaultString(info.getSexName()));
        info.setUdClothingName(StringUtils.defaultString(info.getUdClothingName()));
        info.setUdClothingCode(StringUtils.defaultString(info.getUdClothingCode()));
        info.setKnitWovenName(StringUtils.defaultString(info.getKnitWovenName()));
        info.setKnitWovenCode(StringUtils.defaultString(info.getKnitWovenCode()));
        info.setVersonName(StringUtils.defaultString(info.getVersonName()));
        info.setMeasureList(StringUtils.defaultString(info.getMeasureList()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式尺寸库信息
     *
     * @param addSizeGroupDtoList 批量新增款式尺寸库信息
     * @return 批量新增款式尺寸库信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SizeGroupAddDto> addSizeGroupDtoList) {
        List<SizeGroup> infoList = SizeGroupMapper.INSTANCE.addDtoList2Entity(addSizeGroupDtoList);
        if (addSizeGroupDtoList.get(0).getIsAutoFill() != null && addSizeGroupDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSizeGroupDtoList.get(0).getIsAutoFillSpecial() != null && addSizeGroupDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SizeGroup info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setSexCode(StringUtils.defaultString(info.getSexCode()));
            info.setSexName(StringUtils.defaultString(info.getSexName()));
            info.setUdClothingName(StringUtils.defaultString(info.getUdClothingName()));
            info.setUdClothingCode(StringUtils.defaultString(info.getUdClothingCode()));
            info.setKnitWovenName(StringUtils.defaultString(info.getKnitWovenName()));
            info.setKnitWovenCode(StringUtils.defaultString(info.getKnitWovenCode()));
            info.setVersonName(StringUtils.defaultString(info.getVersonName()));
            info.setMeasureList(StringUtils.defaultString(info.getMeasureList()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式尺寸库信息
     *
     * @param modifySizeGroupDto 更新款式尺寸库信息
     * @return 更新款式尺寸库信息
     */
    @Override
    public Boolean update(SizeGroupModifyDto modifySizeGroupDto) {
        SizeGroup info = SizeGroupMapper.INSTANCE.modifyDto2Entity(modifySizeGroupDto);
        if (modifySizeGroupDto.getIsAutoFillSpecial() != null && modifySizeGroupDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySizeGroupDto.getIsAutoFill() != null && modifySizeGroupDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SizeGroup> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SizeGroup::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式尺寸库信息
     *
     * @param id 款式尺寸库Id
     * @return 删除款式尺寸库信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SizeGroup> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SizeGroup::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式尺寸库 信息
     *
     * @param querySizeGroupDto 查询款式尺寸库dto
     * @return 款式尺寸库 信息
     */
    @Override
    public SizeGroup queryByModel(SizeGroupQueryDto querySizeGroupDto) {
        QueryWrapper<SizeGroup> queryWrapper = buildQueryWrapper(querySizeGroupDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式尺寸库ID查询款式尺寸库信息
     *
     * @param id 款式尺寸库ID
     * @return 根据款式尺寸库ID查询款式尺寸库信息
     */
    @Override
    public SizeGroup queryById(String id) {
        QueryWrapper<SizeGroup> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SizeGroup::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式尺寸库列表（不分页）
     *
     * @param querySizeGroupDto 查询款式尺寸库dto
     * @return 款式尺寸库列表
     */
    @Override
    public List<SizeGroup> queryList(SizeGroupQueryDto querySizeGroupDto) {

        // 1、查询款式尺寸库列表信息
        return dao.selectList(buildQueryWrapper(querySizeGroupDto));
    }


    /**
     * 分页查询款式尺寸库列表
     *
     * @param querySizeGroupDto 查询款式尺寸库dto
     * @return 款式尺寸库列表
     */
    @Override
    public PageInfo<SizeGroupViewDto> querySizeGroupPage(SizeGroupQueryDto querySizeGroupDto) {
        if (querySizeGroupDto.getIndex() != null && querySizeGroupDto.getSize() != null) {
            PageHelper.startPage(querySizeGroupDto.getIndex(), querySizeGroupDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式尺寸库列表信息
        List<SizeGroup> infoList = dao.selectList(buildQueryWrapper(querySizeGroupDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SizeGroup> srcPageInfo = new PageInfo<>(infoList);

        return SizeGroupMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式尺寸库条件信息
     *
     * @param querySizeGroupDto 查询款式尺寸库dto
     * @return 查询款式尺寸库条件
     */
    private QueryWrapper<SizeGroup> buildQueryWrapper(SizeGroupQueryDto querySizeGroupDto) {


        return QueryWrapperUtil.buildQueryWrapper(querySizeGroupDto);
    }
}
