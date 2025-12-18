package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.DeviceBindAddDto;
import com.cnatii.mom.common.crop.dto.modify.DeviceBindModifyDto;
import com.cnatii.mom.common.crop.dto.query.DeviceBindQueryDto;
import com.cnatii.mom.common.crop.dto.view.DeviceBindViewDto;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.DeviceBindBiz;
import com.cnatii.mom.crop.dao.DeviceBindDao;
import com.cnatii.mom.crop.entity.DeviceBind;
import com.cnatii.mom.crop.mapper.DeviceBindMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 设备绑定明细表 服务实现类
 * </p>
 *
 * @author sxm
 * @since 2023-12-01
 */
@Service
public class DeviceBindBizImpl extends ServiceImpl<DeviceBindDao, DeviceBind> implements DeviceBindBiz {

    private final DeviceBindDao dao;

    @Autowired(required = false)
    public DeviceBindBizImpl(DeviceBindDao dao) {
        this.dao = dao;
    }


    /**
     * 新增设备绑定明细表信息
     *
     * @param addDeviceBindDto 新增设备绑定明细表信息
     * @return 新增设备绑定明细表信息
     */
    @Override
    public Boolean add(DeviceBindAddDto addDeviceBindDto) {
        DeviceBind info = DeviceBindMapper.INSTANCE.addDto2Entity(addDeviceBindDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setUserName(StringUtils.defaultString(info.getUserName()));
        info.setDeviceId(StringUtils.defaultString(info.getDeviceId()));
        info.setDeviceName(StringUtils.defaultString(info.getDeviceName()));
        info.setDeviceCode(StringUtils.defaultString(info.getDeviceCode()));
        info.setDeviceTypeId(StringUtils.defaultString(info.getDeviceTypeId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增设备绑定明细表信息
     *
     * @param addDeviceBindDtoList 批量新增设备绑定明细表信息
     * @return 批量新增设备绑定明细表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DeviceBindAddDto> addDeviceBindDtoList) {
        List<DeviceBind> infoList = DeviceBindMapper.INSTANCE.addDtoList2Entity(addDeviceBindDtoList);

        int size = infoList.size();
        int count = 0;
        for (DeviceBind info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setUserName(StringUtils.defaultString(info.getUserName()));
            info.setDeviceId(StringUtils.defaultString(info.getDeviceId()));
            info.setDeviceName(StringUtils.defaultString(info.getDeviceName()));
            info.setDeviceCode(StringUtils.defaultString(info.getDeviceCode()));
            info.setDeviceTypeId(StringUtils.defaultString(info.getDeviceTypeId()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新设备绑定明细表信息
     *
     * @param modifyDeviceBindDto 更新设备绑定明细表信息
     * @return 更新设备绑定明细表信息
     */
    @Override
    public Boolean update(DeviceBindModifyDto modifyDeviceBindDto) {
        DeviceBind info = DeviceBindMapper.INSTANCE.modifyDto2Entity(modifyDeviceBindDto);

        UpdateWrapper<DeviceBind> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DeviceBind::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除设备绑定明细表信息
     *
     * @param id 设备绑定明细表Id
     * @return 删除设备绑定明细表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DeviceBind> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DeviceBind::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询设备绑定明细表 信息
     *
     * @param queryDeviceBindDto 查询设备绑定明细表dto
     * @return 设备绑定明细表 信息
     */
    @Override
    public DeviceBind queryByModel(DeviceBindQueryDto queryDeviceBindDto) {
        QueryWrapper<DeviceBind> queryWrapper = buildQueryWrapper(queryDeviceBindDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据设备绑定明细表ID查询设备绑定明细表信息
     *
     * @param id 设备绑定明细表ID
     * @return 根据设备绑定明细表ID查询设备绑定明细表信息
     */
    @Override
    public DeviceBind queryById(String id) {
        QueryWrapper<DeviceBind> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DeviceBind::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询设备绑定明细表列表（不分页）
     *
     * @param queryDeviceBindDto 查询设备绑定明细表dto
     * @return 设备绑定明细表列表
     */
    @Override
    public List<DeviceBind> queryList(DeviceBindQueryDto queryDeviceBindDto) {

        // 1、查询设备绑定明细表列表信息
        return dao.selectList(buildQueryWrapper(queryDeviceBindDto));
    }


    /**
     * 分页查询设备绑定明细表列表
     *
     * @param queryDeviceBindDto 查询设备绑定明细表dto
     * @return 设备绑定明细表列表
     */
    @Override
    public PageInfo<DeviceBindViewDto> queryDeviceBindPage(DeviceBindQueryDto queryDeviceBindDto) {
        if (queryDeviceBindDto.getIndex() != null && queryDeviceBindDto.getSize() != null) {
            PageHelper.startPage(queryDeviceBindDto.getIndex(), queryDeviceBindDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询设备绑定明细表列表信息
        List<DeviceBind> infoList = dao.selectList(buildQueryWrapper(queryDeviceBindDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DeviceBind> srcPageInfo = new PageInfo<>(infoList);

        return DeviceBindMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询设备绑定明细表条件信息
     *
     * @param queryDeviceBindDto 查询设备绑定明细表dto
     * @return 查询设备绑定明细表条件
     */
    private QueryWrapper<DeviceBind> buildQueryWrapper(DeviceBindQueryDto queryDeviceBindDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryDeviceBindDto);
    }
}
