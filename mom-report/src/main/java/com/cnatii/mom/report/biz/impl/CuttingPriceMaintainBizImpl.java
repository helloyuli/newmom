package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.CuttingPriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.CuttingPriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.CuttingPriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.CuttingPriceMaintainViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.CuttingPriceMaintainBiz;
import com.cnatii.mom.report.dao.CuttingPriceMaintainDao;
import com.cnatii.mom.report.entity.CuttingPriceMaintain;
import com.cnatii.mom.report.mapper.CuttingPriceMaintainMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁剪单价维护表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Service
public class CuttingPriceMaintainBizImpl extends ServiceImpl<CuttingPriceMaintainDao, CuttingPriceMaintain> implements CuttingPriceMaintainBiz {

    private final CuttingPriceMaintainDao dao;

    @Autowired(required = false)
    public CuttingPriceMaintainBizImpl(CuttingPriceMaintainDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪单价维护表信息
     *
     * @param addCuttingPriceMaintainDto 新增裁剪单价维护表信息
     * @return 新增裁剪单价维护表信息
     */
    @Override
    public Boolean add(CuttingPriceMaintainAddDto addCuttingPriceMaintainDto) {
        CuttingPriceMaintain info = CuttingPriceMaintainMapper.INSTANCE.addDto2Entity(addCuttingPriceMaintainDto);
        if (addCuttingPriceMaintainDto.getIsAutoFillSpecial() != null && addCuttingPriceMaintainDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addCuttingPriceMaintainDto.getIsAutoFill() != null && addCuttingPriceMaintainDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMonth(StringUtils.defaultString(info.getMonth()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setOrderSumNum(StringUtils.defaultString(info.getOrderSumNum()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁剪单价维护表信息
     *
     * @param addCuttingPriceMaintainDtoList 批量新增裁剪单价维护表信息
     * @return 批量新增裁剪单价维护表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<CuttingPriceMaintainAddDto> addCuttingPriceMaintainDtoList) {
        List<CuttingPriceMaintain> infoList = CuttingPriceMaintainMapper.INSTANCE.addDtoList2Entity(addCuttingPriceMaintainDtoList);
        if (addCuttingPriceMaintainDtoList.get(0).getIsAutoFill() != null && addCuttingPriceMaintainDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addCuttingPriceMaintainDtoList.get(0).getIsAutoFillSpecial() != null && addCuttingPriceMaintainDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (CuttingPriceMaintain info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMonth(StringUtils.defaultString(info.getMonth()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setOrderSumNum(StringUtils.defaultString(info.getOrderSumNum()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新裁剪单价维护表信息
     *
     * @param modifyCuttingPriceMaintainDto 更新裁剪单价维护表信息
     * @return 更新裁剪单价维护表信息
     */
    @Override
    public Boolean update(CuttingPriceMaintainModifyDto modifyCuttingPriceMaintainDto) {
        CuttingPriceMaintain info = CuttingPriceMaintainMapper.INSTANCE.modifyDto2Entity(modifyCuttingPriceMaintainDto);
        if (modifyCuttingPriceMaintainDto.getIsAutoFillSpecial() != null && modifyCuttingPriceMaintainDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyCuttingPriceMaintainDto.getIsAutoFill() != null && modifyCuttingPriceMaintainDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<CuttingPriceMaintain> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CuttingPriceMaintain::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪单价维护表信息
     *
     * @param id 裁剪单价维护表Id
     * @return 删除裁剪单价维护表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<CuttingPriceMaintain> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CuttingPriceMaintain::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪单价维护表 信息
     *
     * @param queryCuttingPriceMaintainDto 查询裁剪单价维护表dto
     * @return 裁剪单价维护表 信息
     */
    @Override
    public CuttingPriceMaintain queryByModel(CuttingPriceMaintainQueryDto queryCuttingPriceMaintainDto) {
        QueryWrapper<CuttingPriceMaintain> queryWrapper = buildQueryWrapper(queryCuttingPriceMaintainDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪单价维护表ID查询裁剪单价维护表信息
     *
     * @param id 裁剪单价维护表ID
     * @return 根据裁剪单价维护表ID查询裁剪单价维护表信息
     */
    @Override
    public CuttingPriceMaintain queryById(String id) {
        QueryWrapper<CuttingPriceMaintain> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CuttingPriceMaintain::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪单价维护表列表（不分页）
     *
     * @param queryCuttingPriceMaintainDto 查询裁剪单价维护表dto
     * @return 裁剪单价维护表列表
     */
    @Override
    public List<CuttingPriceMaintain> queryList(CuttingPriceMaintainQueryDto queryCuttingPriceMaintainDto) {

        // 1、查询裁剪单价维护表列表信息
        return dao.selectList(buildQueryWrapper(queryCuttingPriceMaintainDto));
    }


    /**
     * 分页查询裁剪单价维护表列表
     *
     * @param queryCuttingPriceMaintainDto 查询裁剪单价维护表dto
     * @return 裁剪单价维护表列表
     */
    @Override
    public PageInfo<CuttingPriceMaintainViewDto> queryCuttingPriceMaintainPage(CuttingPriceMaintainQueryDto queryCuttingPriceMaintainDto) {
        if (queryCuttingPriceMaintainDto.getIndex() != null && queryCuttingPriceMaintainDto.getSize() != null) {
            PageHelper.startPage(queryCuttingPriceMaintainDto.getIndex(), queryCuttingPriceMaintainDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪单价维护表列表信息
        List<CuttingPriceMaintain> infoList = dao.selectList(buildQueryWrapper(queryCuttingPriceMaintainDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CuttingPriceMaintain> srcPageInfo = new PageInfo<>(infoList);

        return CuttingPriceMaintainMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<CuttingPriceMaintain> buildQueryWrapper(CuttingPriceMaintainQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
