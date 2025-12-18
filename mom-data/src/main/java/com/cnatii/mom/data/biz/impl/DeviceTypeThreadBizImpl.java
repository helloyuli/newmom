package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DeviceTypeThreadAddDto;
import com.cnatii.mom.common.data.dto.modify.DeviceTypeThreadModifyDto;
import com.cnatii.mom.common.data.dto.query.DeviceTypeThreadQueryDto;
import com.cnatii.mom.common.data.dto.view.DeviceTypeThreadViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.data.biz.DeviceTypeThreadBiz;
import com.cnatii.mom.data.dao.DeviceTypeThreadDao;
import com.cnatii.mom.data.entity.DeviceTypeThread;
import com.cnatii.mom.data.mapper.DeviceTypeThreadMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 设备类型线材配置表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-11-10
 */
@Service
public class DeviceTypeThreadBizImpl extends ServiceImpl<DeviceTypeThreadDao, DeviceTypeThread> implements DeviceTypeThreadBiz {

    private final DeviceTypeThreadDao dao;

    @Autowired(required = false)
    public DeviceTypeThreadBizImpl(DeviceTypeThreadDao dao) {
        this.dao = dao;
    }


    /**
     * 新增设备类型线材配置表信息
     *
     * @param addDeviceTypeThreadDto 新增设备类型线材配置表信息
     * @return 新增设备类型线材配置表信息
     */
    @Override
    public Boolean add(DeviceTypeThreadAddDto addDeviceTypeThreadDto) {
        DeviceTypeThread info = DeviceTypeThreadMapper.INSTANCE.addDto2Entity(addDeviceTypeThreadDto);
        if (addDeviceTypeThreadDto.getIsAutoFillSpecial() != null && addDeviceTypeThreadDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setDeviceTypeId(StringUtils.defaultString(info.getDeviceTypeId()));
        info.setThreadType(StringUtils.defaultString(info.getThreadType()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增设备类型线材配置表信息
     *
     * @param addDeviceTypeThreadDtoList 批量新增设备类型线材配置表信息
     * @return 批量新增设备类型线材配置表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DeviceTypeThreadAddDto> addDeviceTypeThreadDtoList) {
        List<DeviceTypeThread> infoList = DeviceTypeThreadMapper.INSTANCE.addDtoList2Entity(addDeviceTypeThreadDtoList);
        if (addDeviceTypeThreadDtoList.get(0).getIsAutoFillSpecial() != null && addDeviceTypeThreadDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (DeviceTypeThread info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDeviceTypeId(StringUtils.defaultString(info.getDeviceTypeId()));
            info.setThreadType(StringUtils.defaultString(info.getThreadType()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新设备类型线材配置表信息
     *
     * @param modifyDeviceTypeThreadDto 更新设备类型线材配置表信息
     * @return 更新设备类型线材配置表信息
     */
    @Override
    public Boolean update(DeviceTypeThreadModifyDto modifyDeviceTypeThreadDto) {
        DeviceTypeThread info = DeviceTypeThreadMapper.INSTANCE.modifyDto2Entity(modifyDeviceTypeThreadDto);
        if (modifyDeviceTypeThreadDto.getIsAutoFillSpecial() != null && modifyDeviceTypeThreadDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<DeviceTypeThread> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DeviceTypeThread::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除设备类型线材配置表信息
     *
     * @param id 设备类型线材配置表Id
     * @return 删除设备类型线材配置表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DeviceTypeThread> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DeviceTypeThread::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询设备类型线材配置表 信息
     *
     * @param queryDeviceTypeThreadDto 查询设备类型线材配置表dto
     * @return 设备类型线材配置表 信息
     */
    @Override
    public DeviceTypeThread queryByModel(DeviceTypeThreadQueryDto queryDeviceTypeThreadDto) {
        QueryWrapper<DeviceTypeThread> queryWrapper = buildQueryWrapper(queryDeviceTypeThreadDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据设备类型线材配置表ID查询设备类型线材配置表信息
     *
     * @param id 设备类型线材配置表ID
     * @return 根据设备类型线材配置表ID查询设备类型线材配置表信息
     */
    @Override
    public DeviceTypeThread queryById(String id) {
        QueryWrapper<DeviceTypeThread> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DeviceTypeThread::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询设备类型线材配置表列表（不分页）
     *
     * @param queryDeviceTypeThreadDto 查询设备类型线材配置表dto
     * @return 设备类型线材配置表列表
     */
    @Override
    public List<DeviceTypeThread> queryList(DeviceTypeThreadQueryDto queryDeviceTypeThreadDto) {

        // 1、查询设备类型线材配置表列表信息
        return dao.selectList(buildQueryWrapper(queryDeviceTypeThreadDto));
    }


    /**
     * 分页查询设备类型线材配置表列表
     *
     * @param queryDeviceTypeThreadDto 查询设备类型线材配置表dto
     * @return 设备类型线材配置表列表
     */
    @Override
    public PageInfo<DeviceTypeThreadViewDto> queryDeviceTypeThreadPage(DeviceTypeThreadQueryDto queryDeviceTypeThreadDto) {
        if (queryDeviceTypeThreadDto.getIndex() != null && queryDeviceTypeThreadDto.getSize() != null) {
            PageHelper.startPage(queryDeviceTypeThreadDto.getIndex(), queryDeviceTypeThreadDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询设备类型线材配置表列表信息
        List<DeviceTypeThread> infoList = dao.selectList(buildQueryWrapper(queryDeviceTypeThreadDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DeviceTypeThread> srcPageInfo = new PageInfo<>(infoList);

        return DeviceTypeThreadMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询设备类型线材配置表条件信息
     *
     * @param queryDeviceTypeThreadDto 查询设备类型线材配置表dto
     * @return 查询设备类型线材配置表条件
     */
    private QueryWrapper<DeviceTypeThread> buildQueryWrapper(DeviceTypeThreadQueryDto queryDeviceTypeThreadDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryDeviceTypeThreadDto);
    }
}
