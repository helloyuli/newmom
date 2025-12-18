package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.view.DeptMapViewDto;
import com.cnatii.mom.product.biz.DeptMapBiz;
import com.cnatii.mom.product.dao.DeptMapDao;
import com.cnatii.mom.product.dto.add.DeptMapAddDto;
import com.cnatii.mom.product.dto.modify.DeptMapModifyDto;
import com.cnatii.mom.product.dto.query.DeptMapQueryDto;
import com.cnatii.mom.product.entity.DeptMap;
import com.cnatii.mom.product.mapper.DeptMapMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-10-25
 */
@Service
public class DeptMapBizImpl extends ServiceImpl<DeptMapDao, DeptMap> implements DeptMapBiz {

    private final DeptMapDao dao;

    @Autowired(required = false)
    public DeptMapBizImpl(DeptMapDao dao) {
        this.dao = dao;
    }


    /**
     * 新增信息
     *
     * @param addDeptMapDto 新增信息
     * @return 新增信息
     */
    @Override
    public Boolean add(DeptMapAddDto addDeptMapDto) {
        DeptMap info = DeptMapMapper.INSTANCE.addDto2Entity(addDeptMapDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductLineId(StringUtils.defaultString(info.getProductLineId()));
        info.setProductLineCode(StringUtils.defaultString(info.getProductLineCode()));
        info.setProductLineName(StringUtils.defaultString(info.getProductLineName()));
        info.setWageCode(StringUtils.defaultString(info.getWageCode()));
        info.setWageName(StringUtils.defaultString(info.getWageName()));
        


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增信息
     *
     * @param addDeptMapDtoList 批量新增信息
     * @return 批量新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DeptMapAddDto> addDeptMapDtoList) {
        List<DeptMap> infoList = DeptMapMapper.INSTANCE.addDtoList2Entity(addDeptMapDtoList);

        int size = infoList.size();
        int count = 0;
        for (DeptMap info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductLineId(StringUtils.defaultString(info.getProductLineId()));
            info.setProductLineCode(StringUtils.defaultString(info.getProductLineCode()));
            info.setProductLineName(StringUtils.defaultString(info.getProductLineName()));
            info.setWageCode(StringUtils.defaultString(info.getWageCode()));
            info.setWageName(StringUtils.defaultString(info.getWageName()));
            
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新信息
     *
     * @param modifyDeptMapDto 更新信息
     * @return 更新信息
     */
    @Override
    public Boolean update(DeptMapModifyDto modifyDeptMapDto) {
        DeptMap info = DeptMapMapper.INSTANCE.modifyDto2Entity(modifyDeptMapDto);

        UpdateWrapper<DeptMap> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DeptMap::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DeptMap> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DeptMap::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询 信息
     *
     * @param queryDeptMapDto 查询dto
     * @return 信息
     */
    @Override
    public DeptMap queryByModel(DeptMapQueryDto queryDeptMapDto) {
        QueryWrapper<DeptMap> queryWrapper = buildQueryWrapper(queryDeptMapDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    @Override
    public DeptMap queryById(String id) {
        QueryWrapper<DeptMap> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DeptMap::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryDeptMapDto 查询dto
     * @return 列表
     */
    @Override
    public List<DeptMap> queryList(DeptMapQueryDto queryDeptMapDto) {

        // 1、查询列表信息
        return dao.selectList(buildQueryWrapper(queryDeptMapDto));
    }


    /**
     * 分页查询列表
     *
     * @param queryDeptMapDto 查询dto
     * @return 列表
     */
    @Override
    public PageInfo<DeptMapViewDto> queryDeptMapPage(DeptMapQueryDto queryDeptMapDto) {
        if (queryDeptMapDto.getIndex() != null && queryDeptMapDto.getSize() != null) {
            PageHelper.startPage(queryDeptMapDto.getIndex(), queryDeptMapDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询列表信息
        List<DeptMap> infoList = dao.selectList(buildQueryWrapper(queryDeptMapDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DeptMap> srcPageInfo = new PageInfo<>(infoList);

        return DeptMapMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDeptMapDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<DeptMap> buildQueryWrapper(DeptMapQueryDto queryDeptMapDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDeptMapDto);
    }
}
