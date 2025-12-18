package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataDeviceTypeAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDeviceTypeModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceTypeViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.DeviceTypeBiz;
import com.cnatii.mom.data.dao.DeviceTypeDao;
import com.cnatii.mom.data.entity.DeviceType;
import com.cnatii.mom.data.mapper.DeviceTypeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 设备类型表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Service
public class DeviceTypeBizImpl extends ServiceImpl<DeviceTypeDao, DeviceType> implements DeviceTypeBiz {

    private final DeviceTypeDao dao;

    @Autowired(required = false)
    public DeviceTypeBizImpl(DeviceTypeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增设备类型表信息
     *
     * @param addDeviceTypeDto 新增设备类型表信息
     * @return 新增设备类型表信息
     */
    @Override
    public Boolean add(DataDeviceTypeAddDto addDeviceTypeDto) {
        DeviceType info = DeviceTypeMapper.INSTANCE.addDto2Entity(addDeviceTypeDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setTypeCode(StringUtils.defaultString(info.getTypeCode()));
        info.setTypeName(StringUtils.defaultString(info.getTypeName()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增设备类型表信息
     *
     * @param addDeviceTypeDtoList 批量新增设备类型表信息
     * @return 批量新增设备类型表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataDeviceTypeAddDto> addDeviceTypeDtoList) {
        List<DeviceType> infoList = DeviceTypeMapper.INSTANCE.addDtoList2Entity(addDeviceTypeDtoList);

        int size = infoList.size();
        int count = 0;
        for (DeviceType info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setTypeCode(StringUtils.defaultString(info.getTypeCode()));
            info.setTypeName(StringUtils.defaultString(info.getTypeName()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新设备类型表信息
     *
     * @param modifyDeviceTypeDto 更新设备类型表信息
     * @return 更新设备类型表信息
     */
    @Override
    public Boolean update(DataDeviceTypeModifyDto modifyDeviceTypeDto) {
        DeviceType info = DeviceTypeMapper.INSTANCE.modifyDto2Entity(modifyDeviceTypeDto);

        UpdateWrapper<DeviceType> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DeviceType::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除设备类型表信息
     *
     * @param id 设备类型表Id
     * @return 删除设备类型表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DeviceType> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DeviceType::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询设备类型表 信息
     *
     * @param queryDeviceTypeDto 查询设备类型表dto
     * @return 设备类型表 信息
     */
    @Override
    public DeviceType queryByModel(DataDeviceTypeQueryDto queryDeviceTypeDto) {
        QueryWrapper<DeviceType> queryWrapper = buildQueryWrapper(queryDeviceTypeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据设备类型表ID查询设备类型表信息
     *
     * @param id 设备类型表ID
     * @return 根据设备类型表ID查询设备类型表信息
     */
    @Override
    public DeviceType queryById(String id) {
        QueryWrapper<DeviceType> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DeviceType::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询设备类型表列表（不分页）
     *
     * @param queryDeviceTypeDto 查询设备类型表dto
     * @return 设备类型表列表
     */
    @Override
    public List<DeviceType> queryList(DataDeviceTypeQueryDto queryDeviceTypeDto) {

        // 1、查询设备类型表列表信息
        return dao.selectList(buildQueryWrapper(queryDeviceTypeDto));
    }


    /**
     * 分页查询设备类型表列表
     *
     * @param queryDeviceTypeDto 查询设备类型表dto
     * @return 设备类型表列表
     */
    @Override
    public PageInfo<DataDeviceTypeViewDto> queryDeviceTypePage(DataDeviceTypeQueryDto queryDeviceTypeDto) {
        if (queryDeviceTypeDto.getIndex() != null && queryDeviceTypeDto.getSize() != null) {
            PageHelper.startPage(queryDeviceTypeDto.getIndex(), queryDeviceTypeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询设备类型表列表信息
        List<DeviceType> infoList = dao.selectList(buildQueryWrapper(queryDeviceTypeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DeviceType> srcPageInfo = new PageInfo<>(infoList);

        return DeviceTypeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询设备类型表条件信息
     *
     * @param queryDeviceTypeDto 查询设备类型表dto
     * @return 查询设备类型表条件
     */
    private QueryWrapper<DeviceType> buildQueryWrapper(DataDeviceTypeQueryDto queryDeviceTypeDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryDeviceTypeDto);
    }
}
