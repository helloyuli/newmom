package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.WarehouseAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WarehouseModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WarehouseViewDto;
import com.cnatii.mom.pdm.biz.WarehouseBiz;
import com.cnatii.mom.pdm.dao.WarehouseDao;
import com.cnatii.mom.pdm.entity.Warehouse;
import com.cnatii.mom.pdm.mapper.WarehouseMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 仓库维护表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class WarehouseBizImpl extends ServiceImpl<WarehouseDao, Warehouse> implements WarehouseBiz {

    private final WarehouseDao dao;

    @Autowired(required = false)
    public WarehouseBizImpl(WarehouseDao dao) {
        this.dao = dao;
    }


    /**
     * 新增仓库维护表信息
     *
     * @param addWarehouseDto 新增仓库维护表信息
     * @return 新增仓库维护表信息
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
        info.setWarehouseCapacity(StringUtils.defaultString(info.getWarehouseCapacity()));
        info.setAvailableCapacity(StringUtils.defaultString(info.getAvailableCapacity()));
        info.setUnitCode(StringUtils.defaultString(info.getUnitCode()));
        info.setUnitName(StringUtils.defaultString(info.getUnitName()));
        info.setWarehouseAddress(StringUtils.defaultString(info.getWarehouseAddress()));
        info.setContactPerson(StringUtils.defaultString(info.getContactPerson()));
        info.setTel(StringUtils.defaultString(info.getTel()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增仓库维护表信息
     *
     * @param addWarehouseDtoList 批量新增仓库维护表信息
     * @return 批量新增仓库维护表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WarehouseAddDto> addWarehouseDtoList) {
        List<Warehouse> infoList = WarehouseMapper.INSTANCE.addDtoList2Entity(addWarehouseDtoList);
        if (addWarehouseDtoList.get(0).getIsAutoFill() != null && addWarehouseDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addWarehouseDtoList.get(0).getIsAutoFillSpecial() != null && addWarehouseDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (Warehouse info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWarehouseCode(StringUtils.defaultString(info.getWarehouseCode()));
            info.setWarehouseName(StringUtils.defaultString(info.getWarehouseName()));
            info.setWarehouseCapacity(StringUtils.defaultString(info.getWarehouseCapacity()));
            info.setAvailableCapacity(StringUtils.defaultString(info.getAvailableCapacity()));
            info.setUnitCode(StringUtils.defaultString(info.getUnitCode()));
            info.setUnitName(StringUtils.defaultString(info.getUnitName()));
            info.setWarehouseAddress(StringUtils.defaultString(info.getWarehouseAddress()));
            info.setContactPerson(StringUtils.defaultString(info.getContactPerson()));
            info.setTel(StringUtils.defaultString(info.getTel()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新仓库维护表信息
     *
     * @param modifyWarehouseDto 更新仓库维护表信息
     * @return 更新仓库维护表信息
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
     * 删除仓库维护表信息
     *
     * @param id 仓库维护表Id
     * @return 删除仓库维护表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Warehouse> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Warehouse::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询仓库维护表 信息
     *
     * @param queryWarehouseDto 查询仓库维护表dto
     * @return 仓库维护表 信息
     */
    @Override
    public Warehouse queryByModel(WarehouseQueryDto queryWarehouseDto) {
        QueryWrapper<Warehouse> queryWrapper = buildQueryWrapper(queryWarehouseDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据仓库维护表ID查询仓库维护表信息
     *
     * @param id 仓库维护表ID
     * @return 根据仓库维护表ID查询仓库维护表信息
     */
    @Override
    public Warehouse queryById(String id) {
        QueryWrapper<Warehouse> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Warehouse::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询仓库维护表列表（不分页）
     *
     * @param queryWarehouseDto 查询仓库维护表dto
     * @return 仓库维护表列表
     */
    @Override
    public List<Warehouse> queryList(WarehouseQueryDto queryWarehouseDto) {

        // 1、查询仓库维护表列表信息
        return dao.selectList(buildQueryWrapper(queryWarehouseDto));
    }


    /**
     * 分页查询仓库维护表列表
     *
     * @param queryWarehouseDto 查询仓库维护表dto
     * @return 仓库维护表列表
     */
    @Override
    public PageInfo<WarehouseViewDto> queryWarehousePage(WarehouseQueryDto queryWarehouseDto) {
        if (queryWarehouseDto.getIndex() != null && queryWarehouseDto.getSize() != null) {
            PageHelper.startPage(queryWarehouseDto.getIndex(), queryWarehouseDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询仓库维护表列表信息
        List<Warehouse> infoList = dao.selectList(buildQueryWrapper(queryWarehouseDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Warehouse> srcPageInfo = new PageInfo<>(infoList);

        return WarehouseMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public int totoalCount() {

        return dao.totoalCount();
    }


    /**
     * 组装查询仓库维护表条件信息
     *
     * @param queryWarehouseDto 查询仓库维护表dto
     * @return 查询仓库维护表条件
     */
    private QueryWrapper<Warehouse> buildQueryWrapper(WarehouseQueryDto queryWarehouseDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryWarehouseDto);
    }
}
