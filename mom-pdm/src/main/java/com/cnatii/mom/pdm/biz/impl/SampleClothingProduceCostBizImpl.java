package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingProduceCostAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingProduceCostModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingProduceCostQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingProduceCostViewDto;
import com.cnatii.mom.pdm.biz.SampleClothingProduceCostBiz;
import com.cnatii.mom.pdm.dao.SampleClothingProduceCostDao;
import com.cnatii.mom.pdm.entity.SampleClothingProduceCost;
import com.cnatii.mom.pdm.mapper.SampleClothingProduceCostMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 样衣核算-生产成本 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-10-16
 */
@Service
public class SampleClothingProduceCostBizImpl extends ServiceImpl<SampleClothingProduceCostDao, SampleClothingProduceCost> implements SampleClothingProduceCostBiz {

    private final SampleClothingProduceCostDao dao;

    @Autowired(required = false)
    public SampleClothingProduceCostBizImpl(SampleClothingProduceCostDao dao) {
        this.dao = dao;
    }


    /**
     * 新增样衣核算-生产成本信息
     *
     * @param addSampleClothingProduceCostDto 新增样衣核算-生产成本信息
     * @return 新增样衣核算-生产成本信息
     */
    @Override
    public Boolean add(SampleClothingProduceCostAddDto addSampleClothingProduceCostDto) {
        SampleClothingProduceCost info = SampleClothingProduceCostMapper.INSTANCE.addDto2Entity(addSampleClothingProduceCostDto);
        if (addSampleClothingProduceCostDto.getIsAutoFillSpecial() != null && addSampleClothingProduceCostDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSampleClothingProduceCostDto.getIsAutoFill() != null && addSampleClothingProduceCostDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setMachineType(StringUtils.defaultString(info.getMachineType()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增样衣核算-生产成本信息
     *
     * @param addSampleClothingProduceCostDtoList 批量新增样衣核算-生产成本信息
     * @return 批量新增样衣核算-生产成本信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SampleClothingProduceCostAddDto> addSampleClothingProduceCostDtoList) {
        List<SampleClothingProduceCost> infoList = SampleClothingProduceCostMapper.INSTANCE.addDtoList2Entity(addSampleClothingProduceCostDtoList);
        if (addSampleClothingProduceCostDtoList.get(0).getIsAutoFill() != null && addSampleClothingProduceCostDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSampleClothingProduceCostDtoList.get(0).getIsAutoFillSpecial() != null && addSampleClothingProduceCostDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SampleClothingProduceCost info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setMachineType(StringUtils.defaultString(info.getMachineType()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新样衣核算-生产成本信息
     *
     * @param modifySampleClothingProduceCostDto 更新样衣核算-生产成本信息
     * @return 更新样衣核算-生产成本信息
     */
    @Override
    public Boolean update(SampleClothingProduceCostModifyDto modifySampleClothingProduceCostDto) {
        SampleClothingProduceCost info = SampleClothingProduceCostMapper.INSTANCE.modifyDto2Entity(modifySampleClothingProduceCostDto);
        if (modifySampleClothingProduceCostDto.getIsAutoFillSpecial() != null && modifySampleClothingProduceCostDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySampleClothingProduceCostDto.getIsAutoFill() != null && modifySampleClothingProduceCostDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SampleClothingProduceCost> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SampleClothingProduceCost::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除样衣核算-生产成本信息
     *
     * @param id 样衣核算-生产成本Id
     * @return 删除样衣核算-生产成本信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SampleClothingProduceCost> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SampleClothingProduceCost::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询样衣核算-生产成本 信息
     *
     * @param querySampleClothingProduceCostDto 查询样衣核算-生产成本dto
     * @return 样衣核算-生产成本 信息
     */
    @Override
    public SampleClothingProduceCost queryByModel(SampleClothingProduceCostQueryDto querySampleClothingProduceCostDto) {
        QueryWrapper<SampleClothingProduceCost> queryWrapper = buildQueryWrapper(querySampleClothingProduceCostDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据样衣核算-生产成本ID查询样衣核算-生产成本信息
     *
     * @param id 样衣核算-生产成本ID
     * @return 根据样衣核算-生产成本ID查询样衣核算-生产成本信息
     */
    @Override
    public SampleClothingProduceCost queryById(String id) {
        QueryWrapper<SampleClothingProduceCost> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SampleClothingProduceCost::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询样衣核算-生产成本列表（不分页）
     *
     * @param querySampleClothingProduceCostDto 查询样衣核算-生产成本dto
     * @return 样衣核算-生产成本列表
     */
    @Override
    public List<SampleClothingProduceCost> queryList(SampleClothingProduceCostQueryDto querySampleClothingProduceCostDto) {

        // 1、查询样衣核算-生产成本列表信息
        return dao.selectList(buildQueryWrapper(querySampleClothingProduceCostDto));
    }


    /**
     * 分页查询样衣核算-生产成本列表
     *
     * @param querySampleClothingProduceCostDto 查询样衣核算-生产成本dto
     * @return 样衣核算-生产成本列表
     */
    @Override
    public PageInfo<SampleClothingProduceCostViewDto> querySampleClothingProduceCostPage(SampleClothingProduceCostQueryDto querySampleClothingProduceCostDto) {
        if (querySampleClothingProduceCostDto.getIndex() != null && querySampleClothingProduceCostDto.getSize() != null) {
            PageHelper.startPage(querySampleClothingProduceCostDto.getIndex(), querySampleClothingProduceCostDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询样衣核算-生产成本列表信息
        List<SampleClothingProduceCost> infoList = dao.selectList(buildQueryWrapper(querySampleClothingProduceCostDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SampleClothingProduceCost> srcPageInfo = new PageInfo<>(infoList);

        return SampleClothingProduceCostMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询样衣核算-生产成本条件信息
     *
     * @param querySampleClothingProduceCostDto 查询样衣核算-生产成本dto
     * @return 查询样衣核算-生产成本条件
     */
    private QueryWrapper<SampleClothingProduceCost> buildQueryWrapper(SampleClothingProduceCostQueryDto querySampleClothingProduceCostDto) {


        return QueryWrapperUtil.buildQueryWrapper(querySampleClothingProduceCostDto);
    }
}
