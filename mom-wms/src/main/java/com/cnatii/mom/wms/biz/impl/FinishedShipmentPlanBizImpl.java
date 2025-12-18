package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.wms.dto.add.FinishedShipmentPlanAddDto;
import com.cnatii.mom.common.wms.dto.modify.FinishedShipmentPlanModifyDto;
import com.cnatii.mom.common.wms.dto.query.FinishedShipmentPlanQueryDto;
import com.cnatii.mom.common.wms.dto.view.FinishedShipmentPlanViewDto;
import com.cnatii.mom.wms.biz.FinishedShipmentPlanBiz;
import com.cnatii.mom.wms.dao.FinishedShipmentPlanDao;
import com.cnatii.mom.wms.entity.FinishedShipmentPlan;
import com.cnatii.mom.wms.mapper.FinishedShipmentPlanMapper;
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
 * 成品仓出货计划表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Service
public class FinishedShipmentPlanBizImpl extends ServiceImpl<FinishedShipmentPlanDao, FinishedShipmentPlan> implements FinishedShipmentPlanBiz {

    private final FinishedShipmentPlanDao dao;

    @Autowired(required = false)
    public FinishedShipmentPlanBizImpl(FinishedShipmentPlanDao dao) {
        this.dao = dao;
    }


    /**
     * 新增成品仓出货计划表信息
     *
     * @param addFinishedShipmentPlanDto 新增成品仓出货计划表信息
     * @return 新增成品仓出货计划表信息
     */
    @Override
    public Boolean add(FinishedShipmentPlanAddDto addFinishedShipmentPlanDto) {
        FinishedShipmentPlan info = FinishedShipmentPlanMapper.INSTANCE.addDto2Entity(addFinishedShipmentPlanDto);
        if (addFinishedShipmentPlanDto.getIsAutoFillSpecial() != null && addFinishedShipmentPlanDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
        info.setPoNum(StringUtils.defaultString(info.getPoNum()));
        info.setRowNo(StringUtils.defaultString(info.getRowNo()));
        info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
        info.setWarehouseName(StringUtils.defaultString(info.getWarehouseName()));
        info.setQuarterlyAttribute(StringUtils.defaultString(info.getQuarterlyAttribute()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增成品仓出货计划表信息
     *
     * @param addFinishedShipmentPlanDtoList 批量新增成品仓出货计划表信息
     * @return 批量新增成品仓出货计划表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<FinishedShipmentPlanAddDto> addFinishedShipmentPlanDtoList) {
        List<FinishedShipmentPlan> infoList = FinishedShipmentPlanMapper.INSTANCE.addDtoList2Entity(addFinishedShipmentPlanDtoList);
        if (addFinishedShipmentPlanDtoList.get(0).getIsAutoFillSpecial() != null && addFinishedShipmentPlanDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (FinishedShipmentPlan info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
            info.setPoNum(StringUtils.defaultString(info.getPoNum()));
            info.setRowNo(StringUtils.defaultString(info.getRowNo()));
            info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
            info.setWarehouseName(StringUtils.defaultString(info.getWarehouseName()));
            info.setQuarterlyAttribute(StringUtils.defaultString(info.getQuarterlyAttribute()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新成品仓出货计划表信息
     *
     * @param modifyFinishedShipmentPlanDto 更新成品仓出货计划表信息
     * @return 更新成品仓出货计划表信息
     */
    @Override
    public Boolean update(FinishedShipmentPlanModifyDto modifyFinishedShipmentPlanDto) {
        FinishedShipmentPlan info = FinishedShipmentPlanMapper.INSTANCE.modifyDto2Entity(modifyFinishedShipmentPlanDto);
        if (modifyFinishedShipmentPlanDto.getIsAutoFillSpecial() != null && modifyFinishedShipmentPlanDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<FinishedShipmentPlan> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(FinishedShipmentPlan::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除成品仓出货计划表信息
     *
     * @param id 成品仓出货计划表Id
     * @return 删除成品仓出货计划表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<FinishedShipmentPlan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FinishedShipmentPlan::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询成品仓出货计划表 信息
     *
     * @param queryFinishedShipmentPlanDto 查询成品仓出货计划表dto
     * @return 成品仓出货计划表 信息
     */
    @Override
    public FinishedShipmentPlan queryByModel(FinishedShipmentPlanQueryDto queryFinishedShipmentPlanDto) {
        QueryWrapper<FinishedShipmentPlan> queryWrapper = buildQueryWrapper(queryFinishedShipmentPlanDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据成品仓出货计划表ID查询成品仓出货计划表信息
     *
     * @param id 成品仓出货计划表ID
     * @return 根据成品仓出货计划表ID查询成品仓出货计划表信息
     */
    @Override
    public FinishedShipmentPlan queryById(String id) {
        QueryWrapper<FinishedShipmentPlan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FinishedShipmentPlan::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询成品仓出货计划表列表（不分页）
     *
     * @param queryFinishedShipmentPlanDto 查询成品仓出货计划表dto
     * @return 成品仓出货计划表列表
     */
    @Override
    public List<FinishedShipmentPlan> queryList(FinishedShipmentPlanQueryDto queryFinishedShipmentPlanDto) {

        // 1、查询成品仓出货计划表列表信息
        return dao.selectList(buildQueryWrapper(queryFinishedShipmentPlanDto));
    }


    /**
     * 分页查询成品仓出货计划表列表
     *
     * @param queryFinishedShipmentPlanDto 查询成品仓出货计划表dto
     * @return 成品仓出货计划表列表
     */
    @Override
    public PageInfo<FinishedShipmentPlanViewDto> queryFinishedShipmentPlanPage(FinishedShipmentPlanQueryDto queryFinishedShipmentPlanDto) {
        if (queryFinishedShipmentPlanDto.getIndex() != null && queryFinishedShipmentPlanDto.getSize() != null) {
            PageHelper.startPage(queryFinishedShipmentPlanDto.getIndex(), queryFinishedShipmentPlanDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询成品仓出货计划表列表信息
        List<FinishedShipmentPlan> infoList = dao.selectList(buildQueryWrapper(queryFinishedShipmentPlanDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<FinishedShipmentPlan> srcPageInfo = new PageInfo<>(infoList);

        return FinishedShipmentPlanMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询成品仓出货计划表条件信息
     *
     * @param queryFinishedShipmentPlanDto 查询成品仓出货计划表dto
     * @return 查询成品仓出货计划表条件
     */
    private QueryWrapper<FinishedShipmentPlan> buildQueryWrapper(FinishedShipmentPlanQueryDto queryFinishedShipmentPlanDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryFinishedShipmentPlanDto);
    }
}
