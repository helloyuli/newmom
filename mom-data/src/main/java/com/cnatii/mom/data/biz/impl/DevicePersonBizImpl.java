package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DevicePersonAddDto;
import com.cnatii.mom.common.data.dto.modify.DevicePersonModifyDto;
import com.cnatii.mom.common.data.dto.query.DevicePersonQueryDto;
import com.cnatii.mom.common.data.dto.view.DevicePersonViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.data.biz.DevicePersonBiz;
import com.cnatii.mom.data.dao.DevicePersonDao;
import com.cnatii.mom.data.entity.DevicePerson;
import com.cnatii.mom.data.mapper.DevicePersonMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 设备操作员表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-05-09
 */
@Service
public class DevicePersonBizImpl extends ServiceImpl<DevicePersonDao, DevicePerson> implements DevicePersonBiz {

    private final DevicePersonDao dao;

    @Autowired(required = false)
    public DevicePersonBizImpl(DevicePersonDao dao) {
        this.dao = dao;
    }


    /**
     * 新增设备操作员表信息
     *
     * @param addDevicePersonDto 新增设备操作员表信息
     * @return 新增设备操作员表信息
     */
    @Override
    public Boolean add(DevicePersonAddDto addDevicePersonDto) {
        DevicePerson info = DevicePersonMapper.INSTANCE.addDto2Entity(addDevicePersonDto);
        if (addDevicePersonDto.getIsAutoFillSpecial() != null && addDevicePersonDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addDevicePersonDto.getIsAutoFill() != null && addDevicePersonDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPersonType(StringUtils.defaultString(info.getPersonType()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setUserName(StringUtils.defaultString(info.getUserName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增设备操作员表信息
     *
     * @param addDevicePersonDtoList 批量新增设备操作员表信息
     * @return 批量新增设备操作员表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DevicePersonAddDto> addDevicePersonDtoList) {
        List<DevicePerson> infoList = DevicePersonMapper.INSTANCE.addDtoList2Entity(addDevicePersonDtoList);
        if (addDevicePersonDtoList.get(0).getIsAutoFill() != null && addDevicePersonDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addDevicePersonDtoList.get(0).getIsAutoFillSpecial() != null && addDevicePersonDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (DevicePerson info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPersonType(StringUtils.defaultString(info.getPersonType()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setUserName(StringUtils.defaultString(info.getUserName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新设备操作员表信息
     *
     * @param modifyDevicePersonDto 更新设备操作员表信息
     * @return 更新设备操作员表信息
     */
    @Override
    public Boolean update(DevicePersonModifyDto modifyDevicePersonDto) {
        DevicePerson info = DevicePersonMapper.INSTANCE.modifyDto2Entity(modifyDevicePersonDto);
        if (modifyDevicePersonDto.getIsAutoFillSpecial() != null && modifyDevicePersonDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyDevicePersonDto.getIsAutoFill() != null && modifyDevicePersonDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<DevicePerson> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DevicePerson::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除设备操作员表信息
     *
     * @param id 设备操作员表Id
     * @return 删除设备操作员表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DevicePerson> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DevicePerson::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询设备操作员表 信息
     *
     * @param queryDevicePersonDto 查询设备操作员表dto
     * @return 设备操作员表 信息
     */
    @Override
    public DevicePerson queryByModel(DevicePersonQueryDto queryDevicePersonDto) {
        QueryWrapper<DevicePerson> queryWrapper = buildQueryWrapper(queryDevicePersonDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据设备操作员表ID查询设备操作员表信息
     *
     * @param id 设备操作员表ID
     * @return 根据设备操作员表ID查询设备操作员表信息
     */
    @Override
    public DevicePerson queryById(String id) {
        QueryWrapper<DevicePerson> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DevicePerson::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询设备操作员表列表（不分页）
     *
     * @param queryDevicePersonDto 查询设备操作员表dto
     * @return 设备操作员表列表
     */
    @Override
    public List<DevicePerson> queryList(DevicePersonQueryDto queryDevicePersonDto) {

        // 1、查询设备操作员表列表信息
        return dao.selectList(buildQueryWrapper(queryDevicePersonDto));
    }


    /**
     * 分页查询设备操作员表列表
     *
     * @param queryDevicePersonDto 查询设备操作员表dto
     * @return 设备操作员表列表
     */
    @Override
    public PageInfo<DevicePersonViewDto> queryDevicePersonPage(DevicePersonQueryDto queryDevicePersonDto) {
        if (queryDevicePersonDto.getIndex() != null && queryDevicePersonDto.getSize() != null) {
            PageHelper.startPage(queryDevicePersonDto.getIndex(), queryDevicePersonDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询设备操作员表列表信息
        List<DevicePerson> infoList = dao.selectList(buildQueryWrapper(queryDevicePersonDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DevicePerson> srcPageInfo = new PageInfo<>(infoList);

        return DevicePersonMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询设备操作员表条件信息
     *
     * @param queryDevicePersonDto 查询设备操作员表dto
     * @return 查询设备操作员表条件
     */
    private QueryWrapper<DevicePerson> buildQueryWrapper(DevicePersonQueryDto queryDevicePersonDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryDevicePersonDto);
    }
}
