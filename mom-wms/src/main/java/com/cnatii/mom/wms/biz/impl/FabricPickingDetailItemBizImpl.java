package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.wms.dto.add.FabricPickingDetailItemAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingDetailItemModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailItemQueryDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailItemViewDto;
import com.cnatii.mom.wms.biz.FabricPickingDetailItemBiz;
import com.cnatii.mom.wms.dao.FabricPickingDetailItemDao;
import com.cnatii.mom.wms.entity.FabricPickingDetail;
import com.cnatii.mom.wms.entity.FabricPickingDetailItem;
import com.cnatii.mom.wms.mapper.FabricPickingDetailItemMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 发货单明细 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Slf4j
@Transactional(rollbackFor = Exception.class)
@Service
public class FabricPickingDetailItemBizImpl extends ServiceImpl<FabricPickingDetailItemDao, FabricPickingDetailItem> implements FabricPickingDetailItemBiz {

    private final FabricPickingDetailItemDao dao;

    @Autowired(required = false)
    public FabricPickingDetailItemBizImpl(FabricPickingDetailItemDao dao) {
        this.dao = dao;
    }


    /**
     * 新增发货单明细信息
     *
     * @param addFabricPickingDetailItemDto 新增发货单明细信息
     * @return 新增发货单明细信息
     */
    @Override
    public Boolean add(FabricPickingDetailItemAddDto addFabricPickingDetailItemDto) {
        FabricPickingDetailItem info = FabricPickingDetailItemMapper.INSTANCE.addDto2Entity(addFabricPickingDetailItemDto);

        info.setId(StringUtils.defaultString(info.getId()));
        
        info.setFabricPickingDetailId(StringUtils.defaultString(info.getFabricPickingDetailId()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setMaterialColor(StringUtils.defaultString(info.getMaterialColor()));
        info.setUnit(StringUtils.defaultString(info.getUnit()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增发货单明细信息
     *
     * @param addFabricPickingDetailItemDtoList 批量新增发货单明细信息
     * @return 批量新增发货单明细信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<FabricPickingDetailItemAddDto> addFabricPickingDetailItemDtoList) {
        List<FabricPickingDetailItem> infoList = FabricPickingDetailItemMapper.INSTANCE.addDtoList2Entity(addFabricPickingDetailItemDtoList);

        int size = infoList.size();
        int count = 0;
        for (FabricPickingDetailItem info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            
            info.setFabricPickingDetailId(StringUtils.defaultString(info.getFabricPickingDetailId()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setMaterialColor(StringUtils.defaultString(info.getMaterialColor()));
            info.setUnit(StringUtils.defaultString(info.getUnit()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新发货单明细信息
     *
     * @param modifyFabricPickingDetailItemDto 更新发货单明细信息
     * @return 更新发货单明细信息
     */
    @Override
    public Boolean update(FabricPickingDetailItemModifyDto modifyFabricPickingDetailItemDto) {
        FabricPickingDetailItem info = FabricPickingDetailItemMapper.INSTANCE.modifyDto2Entity(modifyFabricPickingDetailItemDto);

        UpdateWrapper<FabricPickingDetailItem> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(FabricPickingDetailItem::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除发货单明细信息
     *
     * @param id 发货单明细Id
     * @return 删除发货单明细信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<FabricPickingDetailItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FabricPickingDetailItem::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询发货单明细 信息
     *
     * @param queryFabricPickingDetailItemDto 查询发货单明细dto
     * @return 发货单明细 信息
     */
    @Override
    public FabricPickingDetailItem queryByModel(FabricPickingDetailItemQueryDto queryFabricPickingDetailItemDto) {
        QueryWrapper<FabricPickingDetailItem> queryWrapper = buildQueryWrapper(queryFabricPickingDetailItemDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据发货单明细ID查询发货单明细信息
     *
     * @param id 发货单明细ID
     * @return 根据发货单明细ID查询发货单明细信息
     */
    @Override
    public FabricPickingDetailItem queryById(String id) {
        QueryWrapper<FabricPickingDetailItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FabricPickingDetailItem::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询发货单明细列表（不分页）
     *
     * @param queryFabricPickingDetailItemDto 查询发货单明细dto
     * @return 发货单明细列表
     */
    @Override
    public List<FabricPickingDetailItem> queryList(FabricPickingDetailItemQueryDto queryFabricPickingDetailItemDto) {

        // 1、查询发货单明细列表信息
        return dao.selectList(buildQueryWrapper(queryFabricPickingDetailItemDto));
    }


    /**
     * 分页查询发货单明细列表
     *
     * @param queryFabricPickingDetailItemDto 查询发货单明细dto
     * @return 发货单明细列表
     */
    @Override
    public PageInfo<FabricPickingDetailItemViewDto> queryFabricPickingDetailItemPage(FabricPickingDetailItemQueryDto queryFabricPickingDetailItemDto) {
        if (queryFabricPickingDetailItemDto.getIndex() != null && queryFabricPickingDetailItemDto.getSize() != null) {
            PageHelper.startPage(queryFabricPickingDetailItemDto.getIndex(), queryFabricPickingDetailItemDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询发货单明细列表信息
        List<FabricPickingDetailItem> infoList = dao.selectList(buildQueryWrapper(queryFabricPickingDetailItemDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<FabricPickingDetailItem> srcPageInfo = new PageInfo<>(infoList);

        return FabricPickingDetailItemMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<FabricPickingDetailItem> buildQueryWrapper(FabricPickingDetailItemQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
