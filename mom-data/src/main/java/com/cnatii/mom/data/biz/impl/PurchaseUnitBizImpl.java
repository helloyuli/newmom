package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.data.dto.add.PurchaseUnitAddDto;
import com.cnatii.mom.common.data.dto.modify.PurchaseUnitModifyDto;
import com.cnatii.mom.common.data.dto.query.PurchaseUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.PurchaseUnitViewDto;
import com.cnatii.mom.data.biz.PurchaseUnitBiz;
import com.cnatii.mom.data.dao.PurchaseUnitDao;
import com.cnatii.mom.data.entity.PurchaseUnit;
import com.cnatii.mom.data.mapper.PurchaseUnitMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 计量单位采购单位关联表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-08-02
 */
@Service
public class PurchaseUnitBizImpl extends ServiceImpl<PurchaseUnitDao, PurchaseUnit> implements PurchaseUnitBiz {

    private final PurchaseUnitDao dao;

    @Autowired(required = false)
    public PurchaseUnitBizImpl(PurchaseUnitDao dao) {
        this.dao = dao;
    }


    /**
     * 新增计量单位采购单位关联表信息
     *
     * @param addPurchaseUnitDto 新增计量单位采购单位关联表信息
     * @return 新增计量单位采购单位关联表信息
     */
    @Override
    public Boolean add(PurchaseUnitAddDto addPurchaseUnitDto) {
        PurchaseUnit info = PurchaseUnitMapper.INSTANCE.addDto2Entity(addPurchaseUnitDto);
        if (addPurchaseUnitDto.getIsAutoFillSpecial() != null && addPurchaseUnitDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setUnitId(StringUtils.defaultString(info.getUnitId()));
        info.setUnitCode(StringUtils.defaultString(info.getUnitCode()));
        info.setUnitName(StringUtils.defaultString(info.getUnitName()));
        info.setPurchaseUnit(StringUtils.defaultString(info.getPurchaseUnit()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增计量单位采购单位关联表信息
     *
     * @param addPurchaseUnitDtoList 批量新增计量单位采购单位关联表信息
     * @return 批量新增计量单位采购单位关联表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PurchaseUnitAddDto> addPurchaseUnitDtoList) {
        List<PurchaseUnit> infoList = PurchaseUnitMapper.INSTANCE.addDtoList2Entity(addPurchaseUnitDtoList);
        if (addPurchaseUnitDtoList.get(0).getIsAutoFillSpecial() != null && addPurchaseUnitDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (PurchaseUnit info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setUnitId(StringUtils.defaultString(info.getUnitId()));
            info.setUnitCode(StringUtils.defaultString(info.getUnitCode()));
            info.setUnitName(StringUtils.defaultString(info.getUnitName()));
            info.setPurchaseUnit(StringUtils.defaultString(info.getPurchaseUnit()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新计量单位采购单位关联表信息
     *
     * @param modifyPurchaseUnitDto 更新计量单位采购单位关联表信息
     * @return 更新计量单位采购单位关联表信息
     */
    @Override
    public Boolean update(PurchaseUnitModifyDto modifyPurchaseUnitDto) {
        PurchaseUnit info = PurchaseUnitMapper.INSTANCE.modifyDto2Entity(modifyPurchaseUnitDto);
        if (modifyPurchaseUnitDto.getIsAutoFillSpecial() != null && modifyPurchaseUnitDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PurchaseUnit> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PurchaseUnit::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除计量单位采购单位关联表信息
     *
     * @param id 计量单位采购单位关联表Id
     * @return 删除计量单位采购单位关联表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PurchaseUnit> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PurchaseUnit::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询计量单位采购单位关联表 信息
     *
     * @param queryPurchaseUnitDto 查询计量单位采购单位关联表dto
     * @return 计量单位采购单位关联表 信息
     */
    @Override
    public PurchaseUnit queryByModel(PurchaseUnitQueryDto queryPurchaseUnitDto) {
        QueryWrapper<PurchaseUnit> queryWrapper = buildQueryWrapper(queryPurchaseUnitDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据计量单位采购单位关联表ID查询计量单位采购单位关联表信息
     *
     * @param id 计量单位采购单位关联表ID
     * @return 根据计量单位采购单位关联表ID查询计量单位采购单位关联表信息
     */
    @Override
    public PurchaseUnit queryById(String id) {
        QueryWrapper<PurchaseUnit> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PurchaseUnit::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询计量单位采购单位关联表列表（不分页）
     *
     * @param queryPurchaseUnitDto 查询计量单位采购单位关联表dto
     * @return 计量单位采购单位关联表列表
     */
    @Override
    public List<PurchaseUnit> queryList(PurchaseUnitQueryDto queryPurchaseUnitDto) {

        // 1、查询计量单位采购单位关联表列表信息
        return dao.selectList(buildQueryWrapper(queryPurchaseUnitDto));
    }


    /**
     * 分页查询计量单位采购单位关联表列表
     *
     * @param queryPurchaseUnitDto 查询计量单位采购单位关联表dto
     * @return 计量单位采购单位关联表列表
     */
    @Override
    public PageInfo<PurchaseUnitViewDto> queryPurchaseUnitPage(PurchaseUnitQueryDto queryPurchaseUnitDto) {
        if (queryPurchaseUnitDto.getIndex() != null && queryPurchaseUnitDto.getSize() != null) {
            PageHelper.startPage(queryPurchaseUnitDto.getIndex(), queryPurchaseUnitDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询计量单位采购单位关联表列表信息
        List<PurchaseUnit> infoList = dao.selectList(buildQueryWrapper(queryPurchaseUnitDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PurchaseUnit> srcPageInfo = new PageInfo<>(infoList);

        return PurchaseUnitMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询计量单位采购单位关联表条件信息
     *
     * @param queryPurchaseUnitDto 查询计量单位采购单位关联表dto
     * @return 查询计量单位采购单位关联表条件
     */
    private QueryWrapper<PurchaseUnit> buildQueryWrapper(PurchaseUnitQueryDto queryPurchaseUnitDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryPurchaseUnitDto);
    }
}
