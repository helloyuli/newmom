package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataDevicePositionAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDevicePositionModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDevicePositionQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDevicePositionViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.DevicePositionBiz;
import com.cnatii.mom.data.dao.DevicePositionDao;
import com.cnatii.mom.data.entity.DevicePosition;
import com.cnatii.mom.data.mapper.DevicePositionMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 设备位置表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Service
public class DevicePositionBizImpl extends ServiceImpl<DevicePositionDao, DevicePosition> implements DevicePositionBiz {

    private final DevicePositionDao dao;

    @Autowired(required = false)
    public DevicePositionBizImpl(DevicePositionDao dao) {
        this.dao = dao;
    }


    /**
     * 新增设备位置表信息
     *
     * @param addDevicePositionDto 新增设备位置表信息
     * @return 新增设备位置表信息
     */
    @Override
    public Boolean add(DataDevicePositionAddDto addDevicePositionDto) {
        DevicePosition info = DevicePositionMapper.INSTANCE.addDto2Entity(addDevicePositionDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setPosCode(StringUtils.defaultString(info.getPosCode()));
        info.setPosName(StringUtils.defaultString(info.getPosName()));
        info.setPosRegion(StringUtils.defaultString(info.getPosRegion()));
        info.setPosCurator(StringUtils.defaultString(info.getPosCurator()));
        info.setCuratorPhone(StringUtils.defaultString(info.getCuratorPhone()));
        info.setRemarks(StringUtils.defaultString(info.getRemarks()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增设备位置表信息
     *
     * @param addDevicePositionDtoList 批量新增设备位置表信息
     * @return 批量新增设备位置表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataDevicePositionAddDto> addDevicePositionDtoList) {
        List<DevicePosition> infoList = DevicePositionMapper.INSTANCE.addDtoList2Entity(addDevicePositionDtoList);

        int size = infoList.size();
        int count = 0;
        for (DevicePosition info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPosCode(StringUtils.defaultString(info.getPosCode()));
            info.setPosName(StringUtils.defaultString(info.getPosName()));
            info.setPosRegion(StringUtils.defaultString(info.getPosRegion()));
            info.setPosCurator(StringUtils.defaultString(info.getPosCurator()));
            info.setCuratorPhone(StringUtils.defaultString(info.getCuratorPhone()));
            info.setRemarks(StringUtils.defaultString(info.getRemarks()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新设备位置表信息
     *
     * @param modifyDevicePositionDto 更新设备位置表信息
     * @return 更新设备位置表信息
     */
    @Override
    public Boolean update(DataDevicePositionModifyDto modifyDevicePositionDto) {
        DevicePosition info = DevicePositionMapper.INSTANCE.modifyDto2Entity(modifyDevicePositionDto);

        UpdateWrapper<DevicePosition> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DevicePosition::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除设备位置表信息
     *
     * @param id 设备位置表Id
     * @return 删除设备位置表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DevicePosition> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DevicePosition::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询设备位置表 信息
     *
     * @param queryDevicePositionDto 查询设备位置表dto
     * @return 设备位置表 信息
     */
    @Override
    public DevicePosition queryByModel(DataDevicePositionQueryDto queryDevicePositionDto) {
        QueryWrapper<DevicePosition> queryWrapper = buildQueryWrapper(queryDevicePositionDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据设备位置表ID查询设备位置表信息
     *
     * @param id 设备位置表ID
     * @return 根据设备位置表ID查询设备位置表信息
     */
    @Override
    public DevicePosition queryById(String id) {
        QueryWrapper<DevicePosition> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DevicePosition::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询设备位置表列表（不分页）
     *
     * @param queryDevicePositionDto 查询设备位置表dto
     * @return 设备位置表列表
     */
    @Override
    public List<DevicePosition> queryList(DataDevicePositionQueryDto queryDevicePositionDto) {

        // 1、查询设备位置表列表信息
        return dao.selectList(buildQueryWrapper(queryDevicePositionDto));
    }


    /**
     * 分页查询设备位置表列表
     *
     * @param queryDevicePositionDto 查询设备位置表dto
     * @return 设备位置表列表
     */
    @Override
    public PageInfo<DataDevicePositionViewDto> queryDevicePositionPage(DataDevicePositionQueryDto queryDevicePositionDto) {
        if (queryDevicePositionDto.getIndex() != null && queryDevicePositionDto.getSize() != null) {
            PageHelper.startPage(queryDevicePositionDto.getIndex(), queryDevicePositionDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询设备位置表列表信息
        List<DevicePosition> infoList = dao.selectList(buildQueryWrapper(queryDevicePositionDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DevicePosition> srcPageInfo = new PageInfo<>(infoList);

        return DevicePositionMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询设备位置表条件信息
     *
     * @param queryDevicePositionDto 查询设备位置表dto
     * @return 查询设备位置表条件
     */
    private QueryWrapper<DevicePosition> buildQueryWrapper(DataDevicePositionQueryDto queryDevicePositionDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryDevicePositionDto);
    }
}
