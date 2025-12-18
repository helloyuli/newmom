package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.wms.dto.add.FabricPickingDetailAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingDetailModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailViewDto;
import com.cnatii.mom.wms.biz.FabricPickingDetailBiz;
import com.cnatii.mom.wms.dao.FabricPickingDetailDao;
import com.cnatii.mom.wms.entity.FabricPickingDetail;
import com.cnatii.mom.wms.mapper.FabricPickingDetailMapper;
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
 * 领料单明细 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Slf4j
@Transactional(rollbackFor = Exception.class)
@Service
public class FabricPickingDetailBizImpl extends ServiceImpl<FabricPickingDetailDao, FabricPickingDetail> implements FabricPickingDetailBiz {

    private final FabricPickingDetailDao dao;

    @Autowired(required = false)
    public FabricPickingDetailBizImpl(FabricPickingDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增领料单明细信息
     *
     * @param addFabricPickingDetailDto 新增领料单明细信息
     * @return 新增领料单明细信息
     */
    @Override
    public Boolean add(FabricPickingDetailAddDto addFabricPickingDetailDto) {
        FabricPickingDetail info = FabricPickingDetailMapper.INSTANCE.addDto2Entity(addFabricPickingDetailDto);

        info.setId(StringUtils.defaultString(info.getId()));

        info.setFabricPickingId(StringUtils.defaultString(info.getFabricPickingId()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setMaterialColor(StringUtils.defaultString(info.getMaterialColor()));
        info.setInventoryUnit(StringUtils.defaultString(info.getInventoryUnit()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增领料单明细信息
     *
     * @param addFabricPickingDetailDtoList 批量新增领料单明细信息
     * @return 批量新增领料单明细信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<FabricPickingDetailAddDto> addFabricPickingDetailDtoList) {
        List<FabricPickingDetail> infoList = FabricPickingDetailMapper.INSTANCE.addDtoList2Entity(addFabricPickingDetailDtoList);

        for (FabricPickingDetail info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));

            info.setFabricPickingId(StringUtils.defaultString(info.getFabricPickingId()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setMaterialColor(StringUtils.defaultString(info.getMaterialColor()));
            info.setInventoryUnit(StringUtils.defaultString(info.getInventoryUnit()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));
        }
        VOUtil.fillCreateList(infoList);
        return saveBatch(infoList);
    }


    /**
     * 更新领料单明细信息
     *
     * @param modifyFabricPickingDetailDto 更新领料单明细信息
     * @return 更新领料单明细信息
     */
    @Override
    public Boolean update(FabricPickingDetailModifyDto modifyFabricPickingDetailDto) {
        FabricPickingDetail info = FabricPickingDetailMapper.INSTANCE.modifyDto2Entity(modifyFabricPickingDetailDto);

        UpdateWrapper<FabricPickingDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(FabricPickingDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除领料单明细信息
     *
     * @param id 领料单明细Id
     * @return 删除领料单明细信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<FabricPickingDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FabricPickingDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询领料单明细 信息
     *
     * @param queryFabricPickingDetailDto 查询领料单明细dto
     * @return 领料单明细 信息
     */
    @Override
    public FabricPickingDetail queryByModel(FabricPickingDetailQueryDto queryFabricPickingDetailDto) {
        QueryWrapper<FabricPickingDetail> queryWrapper = buildQueryWrapper(queryFabricPickingDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据领料单明细ID查询领料单明细信息
     *
     * @param id 领料单明细ID
     * @return 根据领料单明细ID查询领料单明细信息
     */
    @Override
    public FabricPickingDetail queryById(String id) {
        QueryWrapper<FabricPickingDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(FabricPickingDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询领料单明细列表（不分页）
     *
     * @param queryFabricPickingDetailDto 查询领料单明细dto
     * @return 领料单明细列表
     */
    @Override
    public List<FabricPickingDetail> queryList(FabricPickingDetailQueryDto queryFabricPickingDetailDto) {

        // 1、查询领料单明细列表信息
        return dao.selectList(buildQueryWrapper(queryFabricPickingDetailDto));
    }


    /**
     * 分页查询领料单明细列表
     *
     * @param queryFabricPickingDetailDto 查询领料单明细dto
     * @return 领料单明细列表
     */
    @Override
    public PageInfo<FabricPickingDetailViewDto> queryFabricPickingDetailPage(FabricPickingDetailQueryDto queryFabricPickingDetailDto) {
        if (queryFabricPickingDetailDto.getIndex() != null && queryFabricPickingDetailDto.getSize() != null) {
            PageHelper.startPage(queryFabricPickingDetailDto.getIndex(), queryFabricPickingDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询领料单明细列表信息
        List<FabricPickingDetail> infoList = dao.selectList(buildQueryWrapper(queryFabricPickingDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<FabricPickingDetail> srcPageInfo = new PageInfo<>(infoList);

        return FabricPickingDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<FabricPickingDetail> buildQueryWrapper(FabricPickingDetailQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
