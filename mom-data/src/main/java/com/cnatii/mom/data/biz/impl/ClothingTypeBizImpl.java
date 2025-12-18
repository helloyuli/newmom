package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.ClothingTypeAddDto;
import com.cnatii.mom.common.data.dto.modify.ClothingTypeModifyDto;
import com.cnatii.mom.common.data.dto.query.ClothingTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.ClothingTypeViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.ClothingTypeBiz;
import com.cnatii.mom.data.dao.ClothingTypeDao;
import com.cnatii.mom.data.entity.ClothingType;
import com.cnatii.mom.data.mapper.ClothingTypeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 针布类别 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-12-01
 */
@Service
public class ClothingTypeBizImpl extends ServiceImpl<ClothingTypeDao, ClothingType> implements ClothingTypeBiz {

    private final ClothingTypeDao dao;

    @Autowired(required = false)
    public ClothingTypeBizImpl(ClothingTypeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增针布类别信息
     *
     * @param addClothingTypeDto 新增针布类别信息
     * @return 新增针布类别信息
     */
    @Override
    public Boolean add(ClothingTypeAddDto addClothingTypeDto) {
        ClothingType info = ClothingTypeMapper.INSTANCE.addDto2Entity(addClothingTypeDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增针布类别信息
     *
     * @param addClothingTypeDtoList 批量新增针布类别信息
     * @return 批量新增针布类别信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ClothingTypeAddDto> addClothingTypeDtoList) {
        List<ClothingType> infoList = ClothingTypeMapper.INSTANCE.addDtoList2Entity(addClothingTypeDtoList);

        int size = infoList.size();
        int count = 0;
        for (ClothingType info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新针布类别信息
     *
     * @param modifyClothingTypeDto 更新针布类别信息
     * @return 更新针布类别信息
     */
    @Override
    public Boolean update(ClothingTypeModifyDto modifyClothingTypeDto) {
        ClothingType info = ClothingTypeMapper.INSTANCE.modifyDto2Entity(modifyClothingTypeDto);

        UpdateWrapper<ClothingType> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ClothingType::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除针布类别信息
     *
     * @param id 针布类别Id
     * @return 删除针布类别信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ClothingType> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ClothingType::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询针布类别 信息
     *
     * @param queryClothingTypeDto 查询针布类别dto
     * @return 针布类别 信息
     */
    @Override
    public ClothingType queryByModel(ClothingTypeQueryDto queryClothingTypeDto) {
        QueryWrapper<ClothingType> queryWrapper = buildQueryWrapper(queryClothingTypeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据针布类别ID查询针布类别信息
     *
     * @param id 针布类别ID
     * @return 根据针布类别ID查询针布类别信息
     */
    @Override
    public ClothingType queryById(String id) {
        QueryWrapper<ClothingType> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ClothingType::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询针布类别列表（不分页）
     *
     * @param queryClothingTypeDto 查询针布类别dto
     * @return 针布类别列表
     */
    @Override
    public List<ClothingType> queryList(ClothingTypeQueryDto queryClothingTypeDto) {

        // 1、查询针布类别列表信息
        return dao.selectList(buildQueryWrapper(queryClothingTypeDto));
    }


    /**
     * 分页查询针布类别列表
     *
     * @param queryClothingTypeDto 查询针布类别dto
     * @return 针布类别列表
     */
    @Override
    public PageInfo<ClothingTypeViewDto> queryClothingTypePage(ClothingTypeQueryDto queryClothingTypeDto) {
        if (queryClothingTypeDto.getIndex() != null && queryClothingTypeDto.getSize() != null) {
            PageHelper.startPage(queryClothingTypeDto.getIndex(), queryClothingTypeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询针布类别列表信息
        List<ClothingType> infoList = dao.selectList(buildQueryWrapper(queryClothingTypeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ClothingType> srcPageInfo = new PageInfo<>(infoList);

        return ClothingTypeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询针布类别条件信息
     *
     * @param queryClothingTypeDto 查询针布类别dto
     * @return 查询针布类别条件
     */
    private QueryWrapper<ClothingType> buildQueryWrapper(ClothingTypeQueryDto queryClothingTypeDto) {
        QueryWrapper<ClothingType> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryClothingTypeDto);


        if (StrUtil.isNotBlank(queryClothingTypeDto.getNameCode())) {
            queryWrapper.or().like("name", queryClothingTypeDto.getNameCode());
        }


        return queryWrapper;
    }
}
