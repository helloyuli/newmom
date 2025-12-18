package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.common.data.dto.add.DataDevicePositionAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDevicePositionModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDevicePositionQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDevicePositionViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.data.biz.DataDictionaryDetailBiz;
import com.cnatii.mom.data.biz.DevicePositionBiz;
import com.cnatii.mom.data.entity.DevicePosition;
import com.cnatii.mom.data.entity.DictionaryDetail;
import com.cnatii.mom.data.mapper.DevicePositionMapper;
import com.cnatii.mom.data.service.DevicePositionService;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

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
public class DevicePositionServiceImpl implements DevicePositionService {

    private final DevicePositionBiz biz;
    private final DataDictionaryDetailBiz dataDictionaryDetailBiz;

    public DevicePositionServiceImpl(DevicePositionBiz biz, DataDictionaryDetailBiz dataDictionaryDetailBiz) {
        this.biz = biz;
        this.dataDictionaryDetailBiz = dataDictionaryDetailBiz;
    }

    @Override
    public PageInfo<DataDevicePositionViewDto> queryDevicePositionPage(DataDevicePositionQueryDto queryDto) {

        PageInfo<DataDevicePositionViewDto> pageInfo = biz.queryDevicePositionPage(queryDto);
        if (pageInfo == null) {
            return null;
        }

        List<DataDevicePositionViewDto> list = pageInfo.getList();



        return pageInfo;
    }

    @Override
    public List<DataDevicePositionViewDto> queryList(DataDevicePositionQueryDto queryDto) {
        List<DevicePosition> devicePositionList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(devicePositionList)){
            return null;
        }

        List<DataDevicePositionViewDto> list = DevicePositionMapper.INSTANCE.entityList2ViewDtoList(devicePositionList);

        initListResult(list);

        return list;
    }


    @Override
    public Boolean add(DataDevicePositionAddDto addDto) {
        DictionaryDetail dictionaryDetail = dataDictionaryDetailBiz.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVICE_REGION.getCode()).dictCode(addDto.getPosRegionCode()).build());
        if(ObjectUtil.isNotEmpty(dictionaryDetail)){
            addDto.setPosRegion(dictionaryDetail.getDictName());
        }
        return biz.add(addDto);
    }

    @Override
    public Boolean update(DataDevicePositionModifyDto modifyDto) {
        DictionaryDetail dictionaryDetail = dataDictionaryDetailBiz.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVICE_REGION.getCode()).dictCode(modifyDto.getPosRegionCode()).build());
        if(ObjectUtil.isNotEmpty(dictionaryDetail)){
            modifyDto.setPosRegion(dictionaryDetail.getDictName());
        }
        return biz.update(modifyDto);
    }

    private void initListResult(List<DataDevicePositionViewDto> list) {
        for (DataDevicePositionViewDto positionViewDto : list) {
            positionViewDto.setDevicePositionName(positionViewDto.getPosRegionCode()+"[" + positionViewDto.getPosRegion()+"-"+positionViewDto.getPosName() + "]");
        }
    }
}
