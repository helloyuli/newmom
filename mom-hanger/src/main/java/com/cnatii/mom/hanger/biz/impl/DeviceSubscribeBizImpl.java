package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.hanger.dto.add.DeviceSubscribeAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DeviceSubscribeModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DeviceSubscribeQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DeviceSubscribeViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.hanger.biz.DeviceSubscribeBiz;
import com.cnatii.mom.hanger.dao.DeviceSubscribeDao;
import com.cnatii.mom.hanger.entity.DeviceSubscribe;
import com.cnatii.mom.hanger.mapper.DeviceSubscribeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 设备订阅表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-12-07
 */
@Service
public class DeviceSubscribeBizImpl extends ServiceImpl<DeviceSubscribeDao, DeviceSubscribe> implements DeviceSubscribeBiz {

    private final DeviceSubscribeDao dao;

    @Autowired(required = false)
    public DeviceSubscribeBizImpl(DeviceSubscribeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增设备订阅表信息
     *
     * @param addDeviceSubscribeDto 新增设备订阅表信息
     * @return 新增设备订阅表信息
     */
    @Override
    public Boolean add(DeviceSubscribeAddDto addDeviceSubscribeDto) {
        DeviceSubscribe info = DeviceSubscribeMapper.INSTANCE.addDto2Entity(addDeviceSubscribeDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setDeviceMac(StringUtils.defaultString(info.getDeviceMac()));
        info.setDeviceName(StringUtils.defaultString(info.getDeviceName()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setStationId(StringUtils.defaultString(info.getStationId()));
        info.setMenuId(StringUtils.defaultString(info.getMenuId()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增设备订阅表信息
     *
     * @param addDeviceSubscribeDtoList 批量新增设备订阅表信息
     * @return 批量新增设备订阅表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DeviceSubscribeAddDto> addDeviceSubscribeDtoList) {
        List<DeviceSubscribe> infoList = DeviceSubscribeMapper.INSTANCE.addDtoList2Entity(addDeviceSubscribeDtoList);

        int size = infoList.size();
        int count = 0;
        for (DeviceSubscribe info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDeviceMac(StringUtils.defaultString(info.getDeviceMac()));
            info.setDeviceName(StringUtils.defaultString(info.getDeviceName()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setStationId(StringUtils.defaultString(info.getStationId()));
            info.setMenuId(StringUtils.defaultString(info.getMenuId()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新设备订阅表信息
     *
     * @param modifyDeviceSubscribeDto 更新设备订阅表信息
     * @return 更新设备订阅表信息
     */
    @Override
    public Boolean update(DeviceSubscribeModifyDto modifyDeviceSubscribeDto) {
        DeviceSubscribe info = DeviceSubscribeMapper.INSTANCE.modifyDto2Entity(modifyDeviceSubscribeDto);

        UpdateWrapper<DeviceSubscribe> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DeviceSubscribe::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除设备订阅表信息
     *
     * @param id 设备订阅表Id
     * @return 删除设备订阅表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DeviceSubscribe> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DeviceSubscribe::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询设备订阅表 信息
     *
     * @param queryDeviceSubscribeDto 查询设备订阅表dto
     * @return 设备订阅表 信息
     */
    @Override
    public DeviceSubscribe queryByModel(DeviceSubscribeQueryDto queryDeviceSubscribeDto) {
        QueryWrapper<DeviceSubscribe> queryWrapper = buildQueryWrapper(queryDeviceSubscribeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据设备订阅表ID查询设备订阅表信息
     *
     * @param id 设备订阅表ID
     * @return 根据设备订阅表ID查询设备订阅表信息
     */
    @Override
    public DeviceSubscribe queryById(String id) {
        QueryWrapper<DeviceSubscribe> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DeviceSubscribe::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询设备订阅表列表（不分页）
     *
     * @param queryDeviceSubscribeDto 查询设备订阅表dto
     * @return 设备订阅表列表
     */
    @Override
    public List<DeviceSubscribe> queryList(DeviceSubscribeQueryDto queryDeviceSubscribeDto) {

        // 1、查询设备订阅表列表信息
        return dao.selectList(buildQueryWrapper(queryDeviceSubscribeDto));
    }


    /**
     * 分页查询设备订阅表列表
     *
     * @param queryDeviceSubscribeDto 查询设备订阅表dto
     * @return 设备订阅表列表
     */
    @Override
    public PageInfo<DeviceSubscribeViewDto> queryDeviceSubscribePage(DeviceSubscribeQueryDto queryDeviceSubscribeDto) {
        if (queryDeviceSubscribeDto.getIndex() != null && queryDeviceSubscribeDto.getSize() != null) {
            PageHelper.startPage(queryDeviceSubscribeDto.getIndex(), queryDeviceSubscribeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询设备订阅表列表信息
        List<DeviceSubscribe> infoList = dao.selectList(buildQueryWrapper(queryDeviceSubscribeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DeviceSubscribe> srcPageInfo = new PageInfo<>(infoList);

        return DeviceSubscribeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 根据条件更新相应的信息
     *
     * @param deviceSubscribe
     * @return
     */
    @Override
    public Boolean updateByParam(DeviceSubscribe deviceSubscribe) {
        UpdateWrapper<DeviceSubscribe> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DeviceSubscribe::getId, deviceSubscribe.getId());
        updateWrapper.set("line_id", deviceSubscribe.getLineId());
        updateWrapper.set("station_id", deviceSubscribe.getStationId());
        updateWrapper.set("menu_id", deviceSubscribe.getMenuId());
        return dao.update(deviceSubscribe, updateWrapper) > 0;
    }

    /**
     * 组装查询设备订阅表条件信息
     *
     * @param queryDeviceSubscribeDto 查询设备订阅表dto
     * @return 查询设备订阅表条件
     */
    private QueryWrapper<DeviceSubscribe> buildQueryWrapper(DeviceSubscribeQueryDto queryDeviceSubscribeDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryDeviceSubscribeDto);
    }
}
