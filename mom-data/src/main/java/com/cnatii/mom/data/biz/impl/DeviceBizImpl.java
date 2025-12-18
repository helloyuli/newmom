package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataDeviceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDeviceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.DeviceBiz;
import com.cnatii.mom.data.dao.DeviceDao;
import com.cnatii.mom.data.entity.Device;
import com.cnatii.mom.data.mapper.DeviceMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 设备信息表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Service
public class DeviceBizImpl extends ServiceImpl<DeviceDao, Device> implements DeviceBiz {

    private final DeviceDao dao;

    @Autowired(required = false)
    public DeviceBizImpl(DeviceDao dao) {
        this.dao = dao;
    }


    /**
     * 新增设备信息表信息
     *
     * @param addDeviceDto 新增设备信息表信息
     * @return 新增设备信息表信息
     */
    @Override
    public Boolean add(DataDeviceAddDto addDeviceDto) {
        Device info = DeviceMapper.INSTANCE.addDto2Entity(addDeviceDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setDeviceCode(StringUtils.defaultString(info.getDeviceCode()));
        info.setDeviceName(StringUtils.defaultString(info.getDeviceName()));
        info.setSpecNo(StringUtils.defaultString(info.getSpecNo()));
        info.setDeviceTypeId(StringUtils.defaultString(info.getDeviceTypeId()));
        info.setManufacturer(StringUtils.defaultString(info.getManufacturer()));
        info.setSupplier(StringUtils.defaultString(info.getSupplier()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增设备信息表信息
     *
     * @param addDeviceDtoList 批量新增设备信息表信息
     * @return 批量新增设备信息表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataDeviceAddDto> addDeviceDtoList) {
        List<Device> infoList = DeviceMapper.INSTANCE.addDtoList2Entity(addDeviceDtoList);

        int size = infoList.size();
        int count = 0;
        for (Device info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDeviceCode(StringUtils.defaultString(info.getDeviceCode()));
            info.setDeviceName(StringUtils.defaultString(info.getDeviceName()));
            info.setSpecNo(StringUtils.defaultString(info.getSpecNo()));
            info.setDeviceTypeId(StringUtils.defaultString(info.getDeviceTypeId()));
            info.setManufacturer(StringUtils.defaultString(info.getManufacturer()));
            info.setSupplier(StringUtils.defaultString(info.getSupplier()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新设备信息表信息
     *
     * @param modifyDeviceDto 更新设备信息表信息
     * @return 更新设备信息表信息
     */
    @Override
    public Boolean update(DataDeviceModifyDto modifyDeviceDto) {
        Device info = DeviceMapper.INSTANCE.modifyDto2Entity(modifyDeviceDto);

        UpdateWrapper<Device> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Device::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除设备信息表信息
     *
     * @param id 设备信息表Id
     * @return 删除设备信息表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Device> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Device::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询设备信息表 信息
     *
     * @param queryDeviceDto 查询设备信息表dto
     * @return 设备信息表 信息
     */
    @Override
    public Device queryByModel(DataDeviceQueryDto queryDeviceDto) {
        QueryWrapper<Device> queryWrapper = buildQueryWrapper(queryDeviceDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据设备信息表ID查询设备信息表信息
     *
     * @param id 设备信息表ID
     * @return 根据设备信息表ID查询设备信息表信息
     */
    @Override
    public Device queryById(String id) {
        QueryWrapper<Device> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Device::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询设备信息表列表（不分页）
     *
     * @param queryDeviceDto 查询设备信息表dto
     * @return 设备信息表列表
     */
    @Override
    public List<Device> queryList(DataDeviceQueryDto queryDeviceDto) {

        // 1、查询设备信息表列表信息
        return dao.selectList(buildQueryWrapper(queryDeviceDto));
    }


    /**
     * 分页查询设备信息表列表
     *
     * @param queryDeviceDto 查询设备信息表dto
     * @return 设备信息表列表
     */
    @Override
    public PageInfo<DataDeviceViewDto> queryDevicePage(DataDeviceQueryDto queryDeviceDto) {
        if (queryDeviceDto.getIndex() != null && queryDeviceDto.getSize() != null) {
            PageHelper.startPage(queryDeviceDto.getIndex(), queryDeviceDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询设备信息表列表信息
        List<Device> infoList = dao.selectList(buildQueryWrapper(queryDeviceDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Device> srcPageInfo = new PageInfo<>(infoList);

        return DeviceMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询设备信息表条件信息
     *
     * @param queryDeviceDto 查询设备信息表dto
     * @return 查询设备信息表条件
     */
    private QueryWrapper<Device> buildQueryWrapper(DataDeviceQueryDto queryDeviceDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDeviceDto);
    }
}
