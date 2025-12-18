package com.cnatii.mom.wms.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.wms.dto.add.WarehouseAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseModifyDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseViewDto;
import com.cnatii.mom.wms.biz.WarehouseBiz;
import com.cnatii.mom.wms.dao.WarehouseDao;
import com.cnatii.mom.wms.entity.Warehouse;
import com.cnatii.mom.wms.mapper.WarehouseMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * WMS仓库表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Service
public class WarehouseBizImpl extends ServiceImpl<WarehouseDao, Warehouse> implements WarehouseBiz {

    private final WarehouseDao dao;

    @Autowired(required = false)
    public WarehouseBizImpl(WarehouseDao dao) {
        this.dao = dao;
    }


    /**
     * 新增WMS仓库表信息
     *
     * @param addWarehouseDto 新增WMS仓库表信息
     * @return 新增WMS仓库表信息
     */
    @Override
    public Boolean add(WarehouseAddDto addWarehouseDto) {
        Warehouse info = WarehouseMapper.INSTANCE.addDto2Entity(addWarehouseDto);
        if (addWarehouseDto.getIsAutoFillSpecial() != null && addWarehouseDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addWarehouseDto.getIsAutoFill() != null && addWarehouseDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setWarehouseCode(StringUtils.defaultString(info.getWarehouseCode()));
        info.setWarehouseName(StringUtils.defaultString(info.getWarehouseName()));
        info.setWarehouseType(StringUtils.defaultString(info.getWarehouseType()));
        info.setWarehouseAddres(StringUtils.defaultString(info.getWarehouseAddres()));
        info.setWarehouseUnit(StringUtils.defaultString(info.getWarehouseUnit()));
        info.setContacter(StringUtils.defaultString(info.getContacter()));
        info.setContacterPhone(StringUtils.defaultString(info.getContacterPhone()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增WMS仓库表信息
     *
     * @param addWarehouseDtoList 批量新增WMS仓库表信息
     * @return 批量新增WMS仓库表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WarehouseAddDto> addWarehouseDtoList) {
        List<Warehouse> infoList = WarehouseMapper.INSTANCE.addDtoList2Entity(addWarehouseDtoList);
        if (addWarehouseDtoList.get(0).getIsAutoFill() != null && addWarehouseDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (Warehouse info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWarehouseCode(StringUtils.defaultString(info.getWarehouseCode()));
            info.setWarehouseName(StringUtils.defaultString(info.getWarehouseName()));
            info.setWarehouseType(StringUtils.defaultString(info.getWarehouseType()));
            info.setWarehouseAddres(StringUtils.defaultString(info.getWarehouseAddres()));
            info.setWarehouseUnit(StringUtils.defaultString(info.getWarehouseUnit()));
            info.setContacter(StringUtils.defaultString(info.getContacter()));
            info.setContacterPhone(StringUtils.defaultString(info.getContacterPhone()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新WMS仓库表信息
     *
     * @param modifyWarehouseDto 更新WMS仓库表信息
     * @return 更新WMS仓库表信息
     */
    @Override
    public Boolean update(WarehouseModifyDto modifyWarehouseDto) {
        Warehouse info = WarehouseMapper.INSTANCE.modifyDto2Entity(modifyWarehouseDto);
        if (modifyWarehouseDto.getIsAutoFillSpecial() != null && modifyWarehouseDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyWarehouseDto.getIsAutoFill() != null && modifyWarehouseDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<Warehouse> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Warehouse::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除WMS仓库表信息
     *
     * @param id WMS仓库表Id
     * @return 删除WMS仓库表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Warehouse> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Warehouse::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询WMS仓库表 信息
     *
     * @param queryWarehouseDto 查询WMS仓库表dto
     * @return WMS仓库表 信息
     */
    @Override
    public Warehouse queryByModel(WarehouseQueryDto queryWarehouseDto) {
        QueryWrapper<Warehouse> queryWrapper = buildQueryWrapper(queryWarehouseDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据WMS仓库表ID查询WMS仓库表信息
     *
     * @param id WMS仓库表ID
     * @return 根据WMS仓库表ID查询WMS仓库表信息
     */
    @Override
    public Warehouse queryById(String id) {
        QueryWrapper<Warehouse> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Warehouse::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询WMS仓库表列表（不分页）
     *
     * @param queryWarehouseDto 查询WMS仓库表dto
     * @return WMS仓库表列表
     */
    @Override
    public List<Warehouse> queryList(WarehouseQueryDto queryWarehouseDto) {

        // 1、查询WMS仓库表列表信息
        return dao.selectList(buildQueryWrapper(queryWarehouseDto));
    }


    /**
     * 分页查询WMS仓库表列表
     *
     * @param queryWarehouseDto 查询WMS仓库表dto
     * @return WMS仓库表列表
     */
    @Override
    public PageInfo<WarehouseViewDto> queryWarehousePage(WarehouseQueryDto queryWarehouseDto) {
        if (queryWarehouseDto.getIndex() != null && queryWarehouseDto.getSize() != null) {
            PageHelper.startPage(queryWarehouseDto.getIndex(), queryWarehouseDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询WMS仓库表列表信息
        List<Warehouse> infoList = dao.selectList(buildQueryWrapper(queryWarehouseDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Warehouse> srcPageInfo = new PageInfo<>(infoList);

        return WarehouseMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 获取最大编号
     */
    @Override
    public String queryMaxCode() {
        return dao.selectMaxWarehouseCoder();
    }


    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<Warehouse> buildQueryWrapper(WarehouseQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
