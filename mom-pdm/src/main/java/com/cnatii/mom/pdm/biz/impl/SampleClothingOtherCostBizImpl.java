package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingOtherCostAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingOtherCostModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingOtherCostQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingOtherCostViewDto;
import com.cnatii.mom.pdm.biz.SampleClothingOtherCostBiz;
import com.cnatii.mom.pdm.dao.SampleClothingOtherCostDao;
import com.cnatii.mom.pdm.entity.SampleClothingOtherCost;
import com.cnatii.mom.pdm.mapper.SampleClothingOtherCostMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 样衣核算-其他成本 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-10-16
 */
@Service
public class SampleClothingOtherCostBizImpl extends ServiceImpl<SampleClothingOtherCostDao, SampleClothingOtherCost> implements SampleClothingOtherCostBiz {

    private final SampleClothingOtherCostDao dao;

    @Autowired(required = false)
    public SampleClothingOtherCostBizImpl(SampleClothingOtherCostDao dao) {
        this.dao = dao;
    }


    /**
     * 新增样衣核算-其他成本信息
     *
     * @param addSampleClothingOtherCostDto 新增样衣核算-其他成本信息
     * @return 新增样衣核算-其他成本信息
     */
    @Override
    public Boolean add(SampleClothingOtherCostAddDto addSampleClothingOtherCostDto) {
        SampleClothingOtherCost info = SampleClothingOtherCostMapper.INSTANCE.addDto2Entity(addSampleClothingOtherCostDto);
        if (addSampleClothingOtherCostDto.getIsAutoFillSpecial() != null && addSampleClothingOtherCostDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSampleClothingOtherCostDto.getIsAutoFill() != null && addSampleClothingOtherCostDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProjectName(StringUtils.defaultString(info.getProjectName()));
        info.setProjectDescribe(StringUtils.defaultString(info.getProjectDescribe()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增样衣核算-其他成本信息
     *
     * @param addSampleClothingOtherCostDtoList 批量新增样衣核算-其他成本信息
     * @return 批量新增样衣核算-其他成本信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SampleClothingOtherCostAddDto> addSampleClothingOtherCostDtoList) {
        List<SampleClothingOtherCost> infoList = SampleClothingOtherCostMapper.INSTANCE.addDtoList2Entity(addSampleClothingOtherCostDtoList);
        if (addSampleClothingOtherCostDtoList.get(0).getIsAutoFill() != null && addSampleClothingOtherCostDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSampleClothingOtherCostDtoList.get(0).getIsAutoFillSpecial() != null && addSampleClothingOtherCostDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SampleClothingOtherCost info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProjectName(StringUtils.defaultString(info.getProjectName()));
            info.setProjectDescribe(StringUtils.defaultString(info.getProjectDescribe()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新样衣核算-其他成本信息
     *
     * @param modifySampleClothingOtherCostDto 更新样衣核算-其他成本信息
     * @return 更新样衣核算-其他成本信息
     */
    @Override
    public Boolean update(SampleClothingOtherCostModifyDto modifySampleClothingOtherCostDto) {
        SampleClothingOtherCost info = SampleClothingOtherCostMapper.INSTANCE.modifyDto2Entity(modifySampleClothingOtherCostDto);
        if (modifySampleClothingOtherCostDto.getIsAutoFillSpecial() != null && modifySampleClothingOtherCostDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySampleClothingOtherCostDto.getIsAutoFill() != null && modifySampleClothingOtherCostDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SampleClothingOtherCost> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SampleClothingOtherCost::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除样衣核算-其他成本信息
     *
     * @param id 样衣核算-其他成本Id
     * @return 删除样衣核算-其他成本信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SampleClothingOtherCost> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SampleClothingOtherCost::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询样衣核算-其他成本 信息
     *
     * @param querySampleClothingOtherCostDto 查询样衣核算-其他成本dto
     * @return 样衣核算-其他成本 信息
     */
    @Override
    public SampleClothingOtherCost queryByModel(SampleClothingOtherCostQueryDto querySampleClothingOtherCostDto) {
        QueryWrapper<SampleClothingOtherCost> queryWrapper = buildQueryWrapper(querySampleClothingOtherCostDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据样衣核算-其他成本ID查询样衣核算-其他成本信息
     *
     * @param id 样衣核算-其他成本ID
     * @return 根据样衣核算-其他成本ID查询样衣核算-其他成本信息
     */
    @Override
    public SampleClothingOtherCost queryById(String id) {
        QueryWrapper<SampleClothingOtherCost> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SampleClothingOtherCost::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询样衣核算-其他成本列表（不分页）
     *
     * @param querySampleClothingOtherCostDto 查询样衣核算-其他成本dto
     * @return 样衣核算-其他成本列表
     */
    @Override
    public List<SampleClothingOtherCost> queryList(SampleClothingOtherCostQueryDto querySampleClothingOtherCostDto) {

        // 1、查询样衣核算-其他成本列表信息
        return dao.selectList(buildQueryWrapper(querySampleClothingOtherCostDto));
    }


    /**
     * 分页查询样衣核算-其他成本列表
     *
     * @param querySampleClothingOtherCostDto 查询样衣核算-其他成本dto
     * @return 样衣核算-其他成本列表
     */
    @Override
    public PageInfo<SampleClothingOtherCostViewDto> querySampleClothingOtherCostPage(SampleClothingOtherCostQueryDto querySampleClothingOtherCostDto) {
        if (querySampleClothingOtherCostDto.getIndex() != null && querySampleClothingOtherCostDto.getSize() != null) {
            PageHelper.startPage(querySampleClothingOtherCostDto.getIndex(), querySampleClothingOtherCostDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询样衣核算-其他成本列表信息
        List<SampleClothingOtherCost> infoList = dao.selectList(buildQueryWrapper(querySampleClothingOtherCostDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SampleClothingOtherCost> srcPageInfo = new PageInfo<>(infoList);

        return SampleClothingOtherCostMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询样衣核算-其他成本条件信息
     *
     * @param querySampleClothingOtherCostDto 查询样衣核算-其他成本dto
     * @return 查询样衣核算-其他成本条件
     */
    private QueryWrapper<SampleClothingOtherCost> buildQueryWrapper(SampleClothingOtherCostQueryDto querySampleClothingOtherCostDto) {


        return QueryWrapperUtil.buildQueryWrapper(querySampleClothingOtherCostDto);
    }
}
