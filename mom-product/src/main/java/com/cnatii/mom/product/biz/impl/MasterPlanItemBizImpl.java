package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.MasterPlanItemAddDto;
import com.cnatii.mom.common.product.dto.modify.MasterPlanItemModifyDto;
import com.cnatii.mom.common.product.dto.query.MasterPlanItemQueryDto;
import com.cnatii.mom.common.product.dto.view.MasterPlanItemViewDto;
import com.cnatii.mom.product.biz.MasterPlanItemBiz;
import com.cnatii.mom.product.dao.MasterPlanItemDao;
import com.cnatii.mom.product.entity.MasterPlanItem;
import com.cnatii.mom.product.mapper.MasterPlanItemMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 主计划表订单明细表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
@Service
public class MasterPlanItemBizImpl extends ServiceImpl<MasterPlanItemDao, MasterPlanItem> implements MasterPlanItemBiz {

    private final MasterPlanItemDao dao;

    @Autowired(required = false)
    public MasterPlanItemBizImpl(MasterPlanItemDao dao) {
        this.dao = dao;
    }


    /**
     * 新增主计划表订单明细表信息
     *
     * @param addMasterPlanItemDto 新增主计划表订单明细表信息
     * @return 新增主计划表订单明细表信息
     */
    @Override
    public Boolean add(MasterPlanItemAddDto addMasterPlanItemDto) {
        MasterPlanItem info = MasterPlanItemMapper.INSTANCE.addDto2Entity(addMasterPlanItemDto);
        if (addMasterPlanItemDto.getIsAutoFillSpecial() != null && addMasterPlanItemDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addMasterPlanItemDto.getIsAutoFill() != null && addMasterPlanItemDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setHangerLineId(StringUtils.defaultString(info.getHangerLineId()));
        info.setHangerLineCode(StringUtils.defaultString(info.getHangerLineCode()));
        info.setHangerLineName(StringUtils.defaultString(info.getHangerLineName()));
        info.setWaitOrderPoolId(StringUtils.defaultString(info.getWaitOrderPoolId()));
        info.setMasterPlanId(StringUtils.defaultString(info.getMasterPlanId()));
        info.setOrderId(StringUtils.defaultString(info.getOrderId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增主计划表订单明细表信息
     *
     * @param addMasterPlanItemDtoList 批量新增主计划表订单明细表信息
     * @return 批量新增主计划表订单明细表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MasterPlanItemAddDto> addMasterPlanItemDtoList) {
        List<MasterPlanItem> infoList = MasterPlanItemMapper.INSTANCE.addDtoList2Entity(addMasterPlanItemDtoList);
        if (addMasterPlanItemDtoList.get(0).getIsAutoFill() != null && addMasterPlanItemDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addMasterPlanItemDtoList.get(0).getIsAutoFillSpecial() != null && addMasterPlanItemDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (MasterPlanItem info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setHangerLineId(StringUtils.defaultString(info.getHangerLineId()));
            info.setHangerLineCode(StringUtils.defaultString(info.getHangerLineCode()));
            info.setHangerLineName(StringUtils.defaultString(info.getHangerLineName()));
            info.setWaitOrderPoolId(StringUtils.defaultString(info.getWaitOrderPoolId()));
            info.setMasterPlanId(StringUtils.defaultString(info.getMasterPlanId()));
            info.setOrderId(StringUtils.defaultString(info.getOrderId()));


        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新主计划表订单明细表信息
     *
     * @param modifyMasterPlanItemDto 更新主计划表订单明细表信息
     * @return 更新主计划表订单明细表信息
     */
    @Override
    public Boolean update(MasterPlanItemModifyDto modifyMasterPlanItemDto) {
        MasterPlanItem info = MasterPlanItemMapper.INSTANCE.modifyDto2Entity(modifyMasterPlanItemDto);
        if (modifyMasterPlanItemDto.getIsAutoFillSpecial() != null && modifyMasterPlanItemDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyMasterPlanItemDto.getIsAutoFill() != null && modifyMasterPlanItemDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MasterPlanItem> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MasterPlanItem::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除主计划表订单明细表信息
     *
     * @param id 主计划表订单明细表Id
     * @return 删除主计划表订单明细表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MasterPlanItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanItem::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询主计划表订单明细表 信息
     *
     * @param queryMasterPlanItemDto 查询主计划表订单明细表dto
     * @return 主计划表订单明细表 信息
     */
    @Override
    public MasterPlanItem queryByModel(MasterPlanItemQueryDto queryMasterPlanItemDto) {
        QueryWrapper<MasterPlanItem> queryWrapper = buildQueryWrapper(queryMasterPlanItemDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据主计划表订单明细表ID查询主计划表订单明细表信息
     *
     * @param id 主计划表订单明细表ID
     * @return 根据主计划表订单明细表ID查询主计划表订单明细表信息
     */
    @Override
    public MasterPlanItem queryById(String id) {
        QueryWrapper<MasterPlanItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanItem::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询主计划表订单明细表列表（不分页）
     *
     * @param queryMasterPlanItemDto 查询主计划表订单明细表dto
     * @return 主计划表订单明细表列表
     */
    @Override
    public List<MasterPlanItem> queryList(MasterPlanItemQueryDto queryMasterPlanItemDto) {

        // 1、查询主计划表订单明细表列表信息
        return dao.selectList(buildQueryWrapper(queryMasterPlanItemDto));
    }


    /**
     * 分页查询主计划表订单明细表列表
     *
     * @param queryMasterPlanItemDto 查询主计划表订单明细表dto
     * @return 主计划表订单明细表列表
     */
    @Override
    public PageInfo<MasterPlanItemViewDto> queryMasterPlanItemPage(MasterPlanItemQueryDto queryMasterPlanItemDto) {
        if (queryMasterPlanItemDto.getIndex() != null && queryMasterPlanItemDto.getSize() != null) {
            PageHelper.startPage(queryMasterPlanItemDto.getIndex(), queryMasterPlanItemDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询主计划表订单明细表列表信息
        List<MasterPlanItem> infoList = dao.selectList(buildQueryWrapper(queryMasterPlanItemDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MasterPlanItem> srcPageInfo = new PageInfo<>(infoList);

        return MasterPlanItemMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询主计划表订单明细表条件信息
     *
     * @param queryMasterPlanItemDto 查询主计划表订单明细表dto
     * @return 查询主计划表订单明细表条件
     */
    private QueryWrapper<MasterPlanItem> buildQueryWrapper(MasterPlanItemQueryDto queryMasterPlanItemDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryMasterPlanItemDto);
    }
}
