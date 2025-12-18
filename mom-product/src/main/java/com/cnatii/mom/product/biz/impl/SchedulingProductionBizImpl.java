package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.SchedulingProductionAddDto;
import com.cnatii.mom.common.product.dto.modify.SchedulingProductionModifyDto;
import com.cnatii.mom.common.product.dto.query.SchedulingProductionQueryDto;
import com.cnatii.mom.common.product.dto.view.SchedulingProductionViewDto;
import com.cnatii.mom.product.biz.SchedulingProductionBiz;
import com.cnatii.mom.product.dao.SchedulingProductionDao;
import com.cnatii.mom.product.entity.SchedulingProduction;
import com.cnatii.mom.product.mapper.SchedulingProductionMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 预排产数量 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Service
public class SchedulingProductionBizImpl extends ServiceImpl<SchedulingProductionDao, SchedulingProduction> implements SchedulingProductionBiz {

    private final SchedulingProductionDao dao;

    @Autowired(required = false)
    public SchedulingProductionBizImpl(SchedulingProductionDao dao) {
        this.dao = dao;
    }


    /**
     * 新增预排产数量信息
     *
     * @param addSchedulingProductionDto 新增预排产数量信息
     * @return 新增预排产数量信息
     */
    @Override
    public Boolean add(SchedulingProductionAddDto addSchedulingProductionDto) {
        SchedulingProduction info = SchedulingProductionMapper.INSTANCE.addDto2Entity(addSchedulingProductionDto);
        if (addSchedulingProductionDto.getIsAutoFillSpecial() != null && addSchedulingProductionDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSchedulingProductionDto.getIsAutoFill() != null && addSchedulingProductionDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增预排产数量信息
     *
     * @param addSchedulingProductionDtoList 批量新增预排产数量信息
     * @return 批量新增预排产数量信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SchedulingProductionAddDto> addSchedulingProductionDtoList) {
        List<SchedulingProduction> infoList = SchedulingProductionMapper.INSTANCE.addDtoList2Entity(addSchedulingProductionDtoList);
        if (addSchedulingProductionDtoList.get(0).getIsAutoFill() != null && addSchedulingProductionDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (SchedulingProduction info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新预排产数量信息
     *
     * @param modifySchedulingProductionDto 更新预排产数量信息
     * @return 更新预排产数量信息
     */
    @Override
    public Boolean update(SchedulingProductionModifyDto modifySchedulingProductionDto) {
        SchedulingProduction info = SchedulingProductionMapper.INSTANCE.modifyDto2Entity(modifySchedulingProductionDto);
        if (modifySchedulingProductionDto.getIsAutoFillSpecial() != null && modifySchedulingProductionDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySchedulingProductionDto.getIsAutoFill() != null && modifySchedulingProductionDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SchedulingProduction> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SchedulingProduction::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除预排产数量信息
     *
     * @param id 预排产数量Id
     * @return 删除预排产数量信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SchedulingProduction> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SchedulingProduction::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 批量删除
     *
     * @param ids ids
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 15:05:09
     */
    @Override
    public Boolean batchDelete(List<String> ids) {
        QueryWrapper<SchedulingProduction> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(SchedulingProduction::getId, ids);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询预排产数量 信息
     *
     * @param querySchedulingProductionDto 查询预排产数量dto
     * @return 预排产数量 信息
     */
    @Override
    public SchedulingProduction queryByModel(SchedulingProductionQueryDto querySchedulingProductionDto) {
        QueryWrapper<SchedulingProduction> queryWrapper = buildQueryWrapper(querySchedulingProductionDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据预排产数量ID查询预排产数量信息
     *
     * @param id 预排产数量ID
     * @return 根据预排产数量ID查询预排产数量信息
     */
    @Override
    public SchedulingProduction queryById(String id) {
        QueryWrapper<SchedulingProduction> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SchedulingProduction::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询预排产数量列表（不分页）
     *
     * @param querySchedulingProductionDto 查询预排产数量dto
     * @return 预排产数量列表
     */
    @Override
    public List<SchedulingProduction> queryList(SchedulingProductionQueryDto querySchedulingProductionDto) {

        // 1、查询预排产数量列表信息
        return dao.selectList(buildQueryWrapper(querySchedulingProductionDto));
    }


    /**
     * 分页查询预排产数量列表
     *
     * @param querySchedulingProductionDto 查询预排产数量dto
     * @return 预排产数量列表
     */
    @Override
    public PageInfo<SchedulingProductionViewDto> querySchedulingProductionPage(SchedulingProductionQueryDto querySchedulingProductionDto) {
        if (querySchedulingProductionDto.getIndex() != null && querySchedulingProductionDto.getSize() != null) {
            PageHelper.startPage(querySchedulingProductionDto.getIndex(), querySchedulingProductionDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询预排产数量列表信息
        List<SchedulingProduction> infoList = dao.selectList(buildQueryWrapper(querySchedulingProductionDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SchedulingProduction> srcPageInfo = new PageInfo<>(infoList);

        return SchedulingProductionMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询预排产数量条件信息
     *
     * @param querySchedulingProductionDto 查询预排产数量dto
     * @return 查询预排产数量条件
     */
    private QueryWrapper<SchedulingProduction> buildQueryWrapper(SchedulingProductionQueryDto querySchedulingProductionDto) {

        return QueryWrapperUtil.buildQueryWrapper(querySchedulingProductionDto);
    }
}
