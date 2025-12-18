package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.product.biz.MasterPlanQuarterBiz;
import com.cnatii.mom.product.dao.MasterPlanQuarterDao;
import com.cnatii.mom.product.dto.add.MasterPlanQuarterAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanQuarterModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterViewDto;
import com.cnatii.mom.product.entity.MasterPlanQuarter;
import com.cnatii.mom.product.mapper.MasterPlanQuarterMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 主计划-季度计划 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Service
public class MasterPlanQuarterBizImpl extends ServiceImpl<MasterPlanQuarterDao, MasterPlanQuarter> implements MasterPlanQuarterBiz {

    private final MasterPlanQuarterDao dao;

    @Autowired(required = false)
    public MasterPlanQuarterBizImpl(MasterPlanQuarterDao dao) {
        this.dao = dao;
    }


    /**
     * 新增主计划-季度计划信息
     *
     * @param addMasterPlanQuarterDto 新增主计划-季度计划信息
     * @return 新增主计划-季度计划信息
     */
    @Override
    public Boolean add(MasterPlanQuarterAddDto addMasterPlanQuarterDto) {
        MasterPlanQuarter info = MasterPlanQuarterMapper.INSTANCE.addDto2Entity(addMasterPlanQuarterDto);
        if (addMasterPlanQuarterDto.getIsAutoFillSpecial() != null && addMasterPlanQuarterDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
        info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增主计划-季度计划信息
     *
     * @param addMasterPlanQuarterDtoList 批量新增主计划-季度计划信息
     * @return 批量新增主计划-季度计划信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MasterPlanQuarterAddDto> addMasterPlanQuarterDtoList) {
        List<MasterPlanQuarter> infoList = MasterPlanQuarterMapper.INSTANCE.addDtoList2Entity(addMasterPlanQuarterDtoList);
        if (addMasterPlanQuarterDtoList.get(0).getIsAutoFillSpecial() != null && addMasterPlanQuarterDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MasterPlanQuarter info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
            info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新主计划-季度计划信息
     *
     * @param modifyMasterPlanQuarterDto 更新主计划-季度计划信息
     * @return 更新主计划-季度计划信息
     */
    @Override
    public Boolean update(MasterPlanQuarterModifyDto modifyMasterPlanQuarterDto) {
        MasterPlanQuarter info = MasterPlanQuarterMapper.INSTANCE.modifyDto2Entity(modifyMasterPlanQuarterDto);
        if (modifyMasterPlanQuarterDto.getIsAutoFillSpecial() != null && modifyMasterPlanQuarterDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MasterPlanQuarter> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MasterPlanQuarter::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除主计划-季度计划信息
     *
     * @param id 主计划-季度计划Id
     * @return 删除主计划-季度计划信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MasterPlanQuarter> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanQuarter::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询主计划-季度计划 信息
     *
     * @param queryMasterPlanQuarterDto 查询主计划-季度计划dto
     * @return 主计划-季度计划 信息
     */
    @Override
    public MasterPlanQuarter queryByModel(MasterPlanQuarterQueryDto queryMasterPlanQuarterDto) {
        QueryWrapper<MasterPlanQuarter> queryWrapper = buildQueryWrapper(queryMasterPlanQuarterDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据主计划-季度计划ID查询主计划-季度计划信息
     *
     * @param id 主计划-季度计划ID
     * @return 根据主计划-季度计划ID查询主计划-季度计划信息
     */
    @Override
    public MasterPlanQuarter queryById(String id) {
        QueryWrapper<MasterPlanQuarter> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanQuarter::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询主计划-季度计划列表（不分页）
     *
     * @param queryMasterPlanQuarterDto 查询主计划-季度计划dto
     * @return 主计划-季度计划列表
     */
    @Override
    public List<MasterPlanQuarter> queryList(MasterPlanQuarterQueryDto queryMasterPlanQuarterDto) {

        // 1、查询主计划-季度计划列表信息
        return dao.selectList(buildQueryWrapper(queryMasterPlanQuarterDto));
    }


    /**
     * 分页查询主计划-季度计划列表
     *
     * @param queryMasterPlanQuarterDto 查询主计划-季度计划dto
     * @return 主计划-季度计划列表
     */
    @Override
    public PageInfo<MasterPlanQuarterViewDto> queryMasterPlanQuarterPage(MasterPlanQuarterQueryDto queryMasterPlanQuarterDto) {
        if (queryMasterPlanQuarterDto.getIndex() != null && queryMasterPlanQuarterDto.getSize() != null) {
            PageHelper.startPage(queryMasterPlanQuarterDto.getIndex(), queryMasterPlanQuarterDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        queryMasterPlanQuarterDto.setSortColumn("-productionNumber,+lineId");
        // 1、查询主计划-季度计划列表信息
        List<MasterPlanQuarter> infoList = dao.selectList(buildQueryWrapper(queryMasterPlanQuarterDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        List<MasterPlanQuarterViewDto> viewDtoList = MasterPlanQuarterMapper.INSTANCE.entityList2ViewDtoList(infoList);

        return new PageInfo<>(viewDtoList);
    }




    /**
     * 组装查询主计划-季度计划条件信息
     *
     * @param queryMasterPlanQuarterDto 查询主计划-季度计划dto
     * @return 查询主计划-季度计划条件
     */
    private QueryWrapper<MasterPlanQuarter> buildQueryWrapper(MasterPlanQuarterQueryDto queryMasterPlanQuarterDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMasterPlanQuarterDto);
    }
}