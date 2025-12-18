package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.BrandStandardRatioAddDto;
import com.cnatii.mom.common.data.dto.modify.BrandStandardRatioModifyDto;
import com.cnatii.mom.common.data.dto.query.BrandStandardRatioQueryDto;
import com.cnatii.mom.common.data.dto.view.BrandStandardRatioViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.data.biz.BrandStandardRatioBiz;
import com.cnatii.mom.data.dao.BrandStandardRatioDao;
import com.cnatii.mom.data.entity.BrandStandardRatio;
import com.cnatii.mom.data.mapper.BrandStandardRatioMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 品牌订单标准比例表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-04-03
 */
@Service
public class BrandStandardRatioBizImpl extends ServiceImpl<BrandStandardRatioDao, BrandStandardRatio> implements BrandStandardRatioBiz {

    private final BrandStandardRatioDao dao;

    @Autowired(required = false)
    public BrandStandardRatioBizImpl(BrandStandardRatioDao dao) {
        this.dao = dao;
    }


    /**
     * 新增品牌订单标准比例表信息
     *
     * @param addBrandStandardRatioDto 新增品牌订单标准比例表信息
     * @return 新增品牌订单标准比例表信息
     */
    @Override
    public Boolean add(BrandStandardRatioAddDto addBrandStandardRatioDto) {
        BrandStandardRatio info = BrandStandardRatioMapper.INSTANCE.addDto2Entity(addBrandStandardRatioDto);
        if (addBrandStandardRatioDto.getIsAutoFillSpecial() != null && addBrandStandardRatioDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addBrandStandardRatioDto.getIsAutoFill() != null && addBrandStandardRatioDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandCategories(StringUtils.defaultString(info.getBrandCategories()));
        info.setOrderCategory(StringUtils.defaultString(info.getOrderCategory()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增品牌订单标准比例表信息
     *
     * @param addBrandStandardRatioDtoList 批量新增品牌订单标准比例表信息
     * @return 批量新增品牌订单标准比例表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<BrandStandardRatioAddDto> addBrandStandardRatioDtoList) {
        List<BrandStandardRatio> infoList = BrandStandardRatioMapper.INSTANCE.addDtoList2Entity(addBrandStandardRatioDtoList);
        if (addBrandStandardRatioDtoList.get(0).getIsAutoFill() != null && addBrandStandardRatioDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addBrandStandardRatioDtoList.get(0).getIsAutoFillSpecial() != null && addBrandStandardRatioDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (BrandStandardRatio info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandCategories(StringUtils.defaultString(info.getBrandCategories()));
            info.setOrderCategory(StringUtils.defaultString(info.getOrderCategory()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新品牌订单标准比例表信息
     *
     * @param modifyBrandStandardRatioDto 更新品牌订单标准比例表信息
     * @return 更新品牌订单标准比例表信息
     */
    @Override
    public Boolean update(BrandStandardRatioModifyDto modifyBrandStandardRatioDto) {
        BrandStandardRatio info = BrandStandardRatioMapper.INSTANCE.modifyDto2Entity(modifyBrandStandardRatioDto);
        if (modifyBrandStandardRatioDto.getIsAutoFillSpecial() != null && modifyBrandStandardRatioDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyBrandStandardRatioDto.getIsAutoFill() != null && modifyBrandStandardRatioDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<BrandStandardRatio> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(BrandStandardRatio::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除品牌订单标准比例表信息
     *
     * @param id 品牌订单标准比例表Id
     * @return 删除品牌订单标准比例表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<BrandStandardRatio> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BrandStandardRatio::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询品牌订单标准比例表 信息
     *
     * @param queryBrandStandardRatioDto 查询品牌订单标准比例表dto
     * @return 品牌订单标准比例表 信息
     */
    @Override
    public BrandStandardRatio queryByModel(BrandStandardRatioQueryDto queryBrandStandardRatioDto) {
        QueryWrapper<BrandStandardRatio> queryWrapper = buildQueryWrapper(queryBrandStandardRatioDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据品牌订单标准比例表ID查询品牌订单标准比例表信息
     *
     * @param id 品牌订单标准比例表ID
     * @return 根据品牌订单标准比例表ID查询品牌订单标准比例表信息
     */
    @Override
    public BrandStandardRatio queryById(String id) {
        QueryWrapper<BrandStandardRatio> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BrandStandardRatio::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询品牌订单标准比例表列表（不分页）
     *
     * @param queryBrandStandardRatioDto 查询品牌订单标准比例表dto
     * @return 品牌订单标准比例表列表
     */
    @Override
    public List<BrandStandardRatio> queryList(BrandStandardRatioQueryDto queryBrandStandardRatioDto) {

        // 1、查询品牌订单标准比例表列表信息
        return dao.selectList(buildQueryWrapper(queryBrandStandardRatioDto));
    }


    /**
     * 分页查询品牌订单标准比例表列表
     *
     * @param queryDto 查询品牌订单标准比例表dto
     * @return 品牌订单标准比例表列表
     */
    @Override
    public PageInfo<BrandStandardRatioViewDto> queryBrandStandardRatioPage(BrandStandardRatioQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询品牌订单标准比例表列表信息
        List<BrandStandardRatio> infoList = dao.selectList(buildQueryWrapper(queryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<BrandStandardRatio> srcPageInfo = new PageInfo<>(infoList);
        return BrandStandardRatioMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询品牌订单标准比例表条件信息
     *
     * @param queryBrandStandardRatioDto 查询品牌订单标准比例表dto
     * @return 查询品牌订单标准比例表条件
     */
    private QueryWrapper<BrandStandardRatio> buildQueryWrapper(BrandStandardRatioQueryDto queryBrandStandardRatioDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryBrandStandardRatioDto);
    }
}
