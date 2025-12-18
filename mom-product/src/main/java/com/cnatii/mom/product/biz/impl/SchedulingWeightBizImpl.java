package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.SchedulingWeightAddDto;
import com.cnatii.mom.common.product.dto.modify.SchedulingWeightModifyDto;
import com.cnatii.mom.common.product.dto.query.SchedulingWeightQueryDto;
import com.cnatii.mom.common.product.dto.view.SchedulingWeightViewDto;
import com.cnatii.mom.product.biz.SchedulingWeightBiz;
import com.cnatii.mom.product.dao.SchedulingWeightDao;
import com.cnatii.mom.product.entity.SchedulingWeight;
import com.cnatii.mom.product.mapper.SchedulingWeightMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 预排产权重 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Service
public class SchedulingWeightBizImpl extends ServiceImpl<SchedulingWeightDao, SchedulingWeight> implements SchedulingWeightBiz {

    private final SchedulingWeightDao dao;

    @Autowired(required = false)
    public SchedulingWeightBizImpl(SchedulingWeightDao dao) {
        this.dao = dao;
    }


    /**
     * 新增预排产权重信息
     *
     * @param addSchedulingWeightDto 新增预排产权重信息
     * @return 新增预排产权重信息
     */
    @Override
    public Boolean add(SchedulingWeightAddDto addSchedulingWeightDto) {
        SchedulingWeight info = SchedulingWeightMapper.INSTANCE.addDto2Entity(addSchedulingWeightDto);
        if (addSchedulingWeightDto.getIsAutoFillSpecial() != null && addSchedulingWeightDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSchedulingWeightDto.getIsAutoFill() != null && addSchedulingWeightDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增预排产权重信息
     *
     * @param addSchedulingWeightDtoList 批量新增预排产权重信息
     * @return 批量新增预排产权重信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SchedulingWeightAddDto> addSchedulingWeightDtoList) {
        List<SchedulingWeight> infoList = SchedulingWeightMapper.INSTANCE.addDtoList2Entity(addSchedulingWeightDtoList);
        if (addSchedulingWeightDtoList.get(0).getIsAutoFill() != null && addSchedulingWeightDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (SchedulingWeight info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新预排产权重信息
     *
     * @param modifySchedulingWeightDto 更新预排产权重信息
     * @return 更新预排产权重信息
     */
    @Override
    public Boolean update(SchedulingWeightModifyDto modifySchedulingWeightDto) {
        SchedulingWeight info = SchedulingWeightMapper.INSTANCE.modifyDto2Entity(modifySchedulingWeightDto);
        if (modifySchedulingWeightDto.getIsAutoFillSpecial() != null && modifySchedulingWeightDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySchedulingWeightDto.getIsAutoFill() != null && modifySchedulingWeightDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SchedulingWeight> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SchedulingWeight::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除预排产权重信息
     *
     * @param id 预排产权重Id
     * @return 删除预排产权重信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SchedulingWeight> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SchedulingWeight::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 拨号
     *
     * @param ids 身份证件
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 15:50:18
     */
    @Override
    public Boolean batchdelete(List<String> ids) {
        QueryWrapper<SchedulingWeight> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(SchedulingWeight::getId, ids);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询预排产权重 信息
     *
     * @param querySchedulingWeightDto 查询预排产权重dto
     * @return 预排产权重 信息
     */
    @Override
    public SchedulingWeight queryByModel(SchedulingWeightQueryDto querySchedulingWeightDto) {
        QueryWrapper<SchedulingWeight> queryWrapper = buildQueryWrapper(querySchedulingWeightDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据预排产权重ID查询预排产权重信息
     *
     * @param id 预排产权重ID
     * @return 根据预排产权重ID查询预排产权重信息
     */
    @Override
    public SchedulingWeight queryById(String id) {
        QueryWrapper<SchedulingWeight> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SchedulingWeight::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询预排产权重列表（不分页）
     *
     * @param querySchedulingWeightDto 查询预排产权重dto
     * @return 预排产权重列表
     */
    @Override
    public List<SchedulingWeight> queryList(SchedulingWeightQueryDto querySchedulingWeightDto) {

        // 1、查询预排产权重列表信息
        return dao.selectList(buildQueryWrapper(querySchedulingWeightDto));
    }


    /**
     * 分页查询预排产权重列表
     *
     * @param querySchedulingWeightDto 查询预排产权重dto
     * @return 预排产权重列表
     */
    @Override
    public PageInfo<SchedulingWeightViewDto> querySchedulingWeightPage(SchedulingWeightQueryDto querySchedulingWeightDto) {
        if (querySchedulingWeightDto.getIndex() != null && querySchedulingWeightDto.getSize() != null) {
            PageHelper.startPage(querySchedulingWeightDto.getIndex(), querySchedulingWeightDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询预排产权重列表信息
        List<SchedulingWeight> infoList = dao.selectList(buildQueryWrapper(querySchedulingWeightDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SchedulingWeight> srcPageInfo = new PageInfo<>(infoList);

        return SchedulingWeightMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询预排产权重条件信息
     *
     * @param querySchedulingWeightDto 查询预排产权重dto
     * @return 查询预排产权重条件
     */
    private QueryWrapper<SchedulingWeight> buildQueryWrapper(SchedulingWeightQueryDto querySchedulingWeightDto) {

        return QueryWrapperUtil.buildQueryWrapper(querySchedulingWeightDto);
    }
}
