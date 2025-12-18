package com.cnatii.mom.product.biz.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.SalesOrderHisAddDto;
import com.cnatii.mom.common.product.dto.modify.SalesOrderHisModifyDto;
import com.cnatii.mom.common.product.dto.query.SalesOrderHisQueryDto;
import com.cnatii.mom.common.product.dto.view.SalesOrderHisViewDto;
import com.cnatii.mom.product.biz.SalesOrderHisBiz;
import com.cnatii.mom.product.dao.SalesOrderHisDao;
import com.cnatii.mom.product.entity.SalesOrderHis;
import com.cnatii.mom.product.mapper.SalesOrderHisMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 销售订单变更记录 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
@Service
public class SalesOrderHisBizImpl extends ServiceImpl<SalesOrderHisDao, SalesOrderHis> implements SalesOrderHisBiz {

    private final SalesOrderHisDao dao;

    @Autowired(required = false)
    public SalesOrderHisBizImpl(SalesOrderHisDao dao) {
        this.dao = dao;
    }


    /**
     * 新增销售订单变更记录信息
     *
     * @param addSalesOrderHisDto 新增销售订单变更记录信息
     * @return 新增销售订单变更记录信息
     */
    @Override
    public Boolean add(SalesOrderHisAddDto addSalesOrderHisDto) {
        SalesOrderHis info = SalesOrderHisMapper.INSTANCE.addDto2Entity(addSalesOrderHisDto);
        if (addSalesOrderHisDto.getIsAutoFillSpecial() != null && addSalesOrderHisDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setSalesOrderId(StringUtils.defaultString(info.getSalesOrderId()));
        info.setChangeDate(StringUtils.defaultString(info.getChangeDate()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticeleNo(StringUtils.defaultString(info.getArticeleNo()));
        info.setCountryName(StringUtils.defaultString(info.getCountryName()));
        info.setDeliveryDate(StringUtils.defaultString(info.getDeliveryDate()));
        info.setSizeDetail(StringUtils.defaultString(info.getSizeDetail()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增销售订单变更记录信息
     *
     * @param addSalesOrderHisDtoList 批量新增销售订单变更记录信息
     * @return 批量新增销售订单变更记录信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SalesOrderHisAddDto> addSalesOrderHisDtoList) {
        List<SalesOrderHis> infoList = SalesOrderHisMapper.INSTANCE.addDtoList2Entity(addSalesOrderHisDtoList);
        if (addSalesOrderHisDtoList.get(0).getIsAutoFillSpecial() != null && addSalesOrderHisDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (SalesOrderHis info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSalesOrderId(StringUtils.defaultString(info.getSalesOrderId()));
            info.setChangeDate(StringUtils.defaultString(info.getChangeDate()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticeleNo(StringUtils.defaultString(info.getArticeleNo()));
            info.setCountryName(StringUtils.defaultString(info.getCountryName()));
            info.setDeliveryDate(StringUtils.defaultString(info.getDeliveryDate()));
            info.setSizeDetail(StringUtils.defaultString(info.getSizeDetail()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新销售订单变更记录信息
     *
     * @param modifySalesOrderHisDto 更新销售订单变更记录信息
     * @return 更新销售订单变更记录信息
     */
    @Override
    public Boolean update(SalesOrderHisModifyDto modifySalesOrderHisDto) {
        SalesOrderHis info = SalesOrderHisMapper.INSTANCE.modifyDto2Entity(modifySalesOrderHisDto);
        if (modifySalesOrderHisDto.getIsAutoFillSpecial() != null && modifySalesOrderHisDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SalesOrderHis> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SalesOrderHis::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除销售订单变更记录信息
     *
     * @param id 销售订单变更记录Id
     * @return 删除销售订单变更记录信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SalesOrderHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SalesOrderHis::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询销售订单变更记录 信息
     *
     * @param querySalesOrderHisDto 查询销售订单变更记录dto
     * @return 销售订单变更记录 信息
     */
    @Override
    public SalesOrderHis queryByModel(SalesOrderHisQueryDto querySalesOrderHisDto) {
        QueryWrapper<SalesOrderHis> queryWrapper = buildQueryWrapper(querySalesOrderHisDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据销售订单变更记录ID查询销售订单变更记录信息
     *
     * @param id 销售订单变更记录ID
     * @return 根据销售订单变更记录ID查询销售订单变更记录信息
     */
    @Override
    public SalesOrderHis queryById(String id) {
        QueryWrapper<SalesOrderHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SalesOrderHis::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询销售订单变更记录列表（不分页）
     *
     * @param querySalesOrderHisDto 查询销售订单变更记录dto
     * @return 销售订单变更记录列表
     */
    @Override
    public List<SalesOrderHis> queryList(SalesOrderHisQueryDto querySalesOrderHisDto) {

        // 1、查询销售订单变更记录列表信息
        return dao.selectList(buildQueryWrapper(querySalesOrderHisDto));
    }


    /**
     * 分页查询销售订单变更记录列表
     *
     * @param querySalesOrderHisDto 查询销售订单变更记录dto
     * @return 销售订单变更记录列表
     */
    @Override
    public PageInfo<SalesOrderHisViewDto> querySalesOrderHisPage(SalesOrderHisQueryDto querySalesOrderHisDto) {
        if (querySalesOrderHisDto.getIndex() != null && querySalesOrderHisDto.getSize() != null) {
            PageHelper.startPage(querySalesOrderHisDto.getIndex(), querySalesOrderHisDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询销售订单变更记录列表信息
        List<SalesOrderHis> infoList = dao.selectList(buildQueryWrapper(querySalesOrderHisDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SalesOrderHis> srcPageInfo = new PageInfo<>(infoList);

        return SalesOrderHisMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询销售订单变更记录条件信息
     *
     * @param querySalesOrderHisDto 查询销售订单变更记录dto
     * @return 查询销售订单变更记录条件
     */
    private QueryWrapper<SalesOrderHis> buildQueryWrapper(SalesOrderHisQueryDto querySalesOrderHisDto) {
        return QueryWrapperUtil.buildQueryWrapper(querySalesOrderHisDto);
    }
}