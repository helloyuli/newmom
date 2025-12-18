package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataReceiveWarehouseAddDto;
import com.cnatii.mom.common.data.dto.modify.DataReceiveWarehouseModifyDto;
import com.cnatii.mom.common.data.dto.query.DataReceiveWarehouseQueryDto;
import com.cnatii.mom.common.data.dto.view.DataReceiveWarehouseViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.ReceiveWarehouseBiz;
import com.cnatii.mom.data.dao.ReceiveWarehouseDao;
import com.cnatii.mom.data.entity.ReceiveWarehouse;
import com.cnatii.mom.data.mapper.ReceiveWarehouseMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 收货仓 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class ReceiveWarehouseBizImpl extends ServiceImpl<ReceiveWarehouseDao, ReceiveWarehouse> implements ReceiveWarehouseBiz {

    private final ReceiveWarehouseDao dao;

    @Autowired(required = false)
    public ReceiveWarehouseBizImpl(ReceiveWarehouseDao dao) {
        this.dao = dao;
    }


    /**
     * 新增收货仓信息
     *
     * @param addReceiveWarehouseDto 新增收货仓信息
     * @return 新增收货仓信息
     */
    @Override
    public Boolean add(DataReceiveWarehouseAddDto addReceiveWarehouseDto) {
        ReceiveWarehouse info = ReceiveWarehouseMapper.INSTANCE.addDto2Entity(addReceiveWarehouseDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setSource(StringUtils.defaultString(info.getSource()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));
        
        


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增收货仓信息
     *
     * @param addReceiveWarehouseDtoList 批量新增收货仓信息
     * @return 批量新增收货仓信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataReceiveWarehouseAddDto> addReceiveWarehouseDtoList) {
        List<ReceiveWarehouse> infoList = ReceiveWarehouseMapper.INSTANCE.addDtoList2Entity(addReceiveWarehouseDtoList);

        int size = infoList.size();
        int count = 0;
        for (ReceiveWarehouse info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setSource(StringUtils.defaultString(info.getSource()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新收货仓信息
     *
     * @param modifyReceiveWarehouseDto 更新收货仓信息
     * @return 更新收货仓信息
     */
    @Override
    public Boolean update(DataReceiveWarehouseModifyDto modifyReceiveWarehouseDto) {
        ReceiveWarehouse info = ReceiveWarehouseMapper.INSTANCE.modifyDto2Entity(modifyReceiveWarehouseDto);


        UpdateWrapper<ReceiveWarehouse> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ReceiveWarehouse::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除收货仓信息
     *
     * @param id 收货仓Id
     * @return 删除收货仓信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ReceiveWarehouse> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReceiveWarehouse::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询收货仓 信息
     *
     * @param queryReceiveWarehouseDto 查询收货仓dto
     * @return 收货仓 信息
     */
    @Override
    public ReceiveWarehouse queryByModel(DataReceiveWarehouseQueryDto queryReceiveWarehouseDto) {
        QueryWrapper<ReceiveWarehouse> queryWrapper = buildQueryWrapper(queryReceiveWarehouseDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据收货仓ID查询收货仓信息
     *
     * @param id 收货仓ID
     * @return 根据收货仓ID查询收货仓信息
     */
    @Override
    public ReceiveWarehouse queryById(String id) {
        QueryWrapper<ReceiveWarehouse> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReceiveWarehouse::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询收货仓列表（不分页）
     *
     * @param queryReceiveWarehouseDto 查询收货仓dto
     * @return 收货仓列表
     */
    @Override
    public List<ReceiveWarehouse> queryList(DataReceiveWarehouseQueryDto queryReceiveWarehouseDto) {

        // 1、查询收货仓列表信息
        return dao.selectList(buildQueryWrapper(queryReceiveWarehouseDto));
    }


    /**
     * 分页查询收货仓列表
     *
     * @param queryReceiveWarehouseDto 查询收货仓dto
     * @return 收货仓列表
     */
    @Override
    public PageInfo<DataReceiveWarehouseViewDto> queryReceiveWarehousePage(DataReceiveWarehouseQueryDto queryReceiveWarehouseDto) {
        if (queryReceiveWarehouseDto.getIndex() != null && queryReceiveWarehouseDto.getSize() != null) {
            PageHelper.startPage(queryReceiveWarehouseDto.getIndex(), queryReceiveWarehouseDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询收货仓列表信息
        List<ReceiveWarehouse> infoList = dao.selectList(buildQueryWrapper(queryReceiveWarehouseDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ReceiveWarehouse> srcPageInfo = new PageInfo<>(infoList);

        return ReceiveWarehouseMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询收货仓条件信息
     *
     * @param queryReceiveWarehouseDto 查询收货仓dto
     * @return 查询收货仓条件
     */
    private QueryWrapper<ReceiveWarehouse> buildQueryWrapper(DataReceiveWarehouseQueryDto queryReceiveWarehouseDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryReceiveWarehouseDto);
    }
}
