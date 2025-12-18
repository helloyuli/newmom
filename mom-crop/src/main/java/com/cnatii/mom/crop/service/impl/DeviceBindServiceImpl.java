package com.cnatii.mom.crop.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson.JSON;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.DeviceBindAddDto;
import com.cnatii.mom.common.crop.dto.modify.DeviceBindModifyDto;
import com.cnatii.mom.common.crop.dto.query.DeviceBindQueryDto;
import com.cnatii.mom.common.crop.dto.view.DeviceBindViewDto;
import com.cnatii.mom.common.data.client.DataDeviceClient;
import com.cnatii.mom.common.data.client.DataDevicePersonClient;
import com.cnatii.mom.common.data.client.DataDeviceTypeClient;
import com.cnatii.mom.common.data.dto.modify.DevicePersonModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceTypeQueryDto;
import com.cnatii.mom.common.data.dto.query.DevicePersonQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceTypeViewDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import com.cnatii.mom.common.data.dto.view.DevicePersonViewDto;
import com.cnatii.mom.common.enums.data.DevicePersonType;
import com.cnatii.mom.common.enums.data.DeviceTypeEnum;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.crop.biz.DeviceBindBiz;
import com.cnatii.mom.crop.entity.DeviceBind;
import com.cnatii.mom.crop.mapper.DeviceBindMapper;
import com.cnatii.mom.crop.service.DeviceBindService;
import com.cnatii.mom.crop.vo.input.DeviceBindPostVo;
import com.cnatii.mom.crop.vo.input.DeviceBindPutVo;
import com.cnatii.mom.crop.vo.output.DeviceBindGetVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 设备绑定明细表 服务实现类
 * </p>
 *
 * @author sxm
 * @since 2023-12-01
 */

@Service
public class DeviceBindServiceImpl implements DeviceBindService {
    @Resource
    DeviceBindBiz biz;
    @Resource
    DataDeviceClient deviceClient;
    @Resource
    DataDeviceTypeClient deviceTypeClient;
    @Resource
    DataDevicePersonClient devicePersonClient;
    /**
     * 更新绑定拉布机设备列表
     * @param deviceBindAddDto
     * @return
     */
    @Override
    public Boolean updateDeviceBind(DeviceBindAddDto deviceBindAddDto) {
        //当前登录用户
        LoginUser loginUser = LoginHelper.getLoginUser();

        // 根据绑定类型和userId 查询原绑定设备信息
        List<DeviceBind> deviceBindList = biz.queryList(DeviceBindQueryDto.builder().bindType(deviceBindAddDto.getBindType()).userId(loginUser.getUserId()).build());
        if (CollUtil.isNotEmpty(deviceBindList)) {
            deviceBindList.stream().map(DeviceBind::getId).forEach(biz::delete);
        }

        List<String> deviceIdList = deviceBindAddDto.getDeviceIdList();
        List<DataDeviceViewDto> deviceViewDtoList = deviceClient.queryDeviceList(DataDeviceQueryDto.builder().idList(deviceIdList).build());
        Map<String, DataDeviceViewDto> deviceMap = deviceViewDtoList.stream().collect(Collectors.toMap(DataDeviceViewDto::getId, Function.identity()));

        List<String> deviceTypeIdList = deviceViewDtoList.stream().map(DataDeviceViewDto::getDeviceTypeId).distinct().collect(Collectors.toList());
        List<DataDeviceTypeViewDto> deviceTypeViewDtoList = deviceTypeClient.queryDeviceTypeList(DataDeviceTypeQueryDto.builder().idList(deviceTypeIdList).build());
        Map<String, String> deviceTypeMap = deviceTypeViewDtoList.stream().collect(Collectors.toMap(DataDeviceTypeViewDto::getId, DataDeviceTypeViewDto::getTypeCode));

        List<DeviceBindAddDto> bindAddDtos = new ArrayList<>();
        for (String deviceId : deviceIdList) {
            DeviceBindAddDto bindAddDto = DeviceBindAddDto.builder().build();
            DataDeviceViewDto dataDeviceViewDto = deviceMap.get(deviceId);
            bindAddDto.setBindType(deviceBindAddDto.getBindType());
            bindAddDto.setDeviceName(dataDeviceViewDto.getDeviceName());
            bindAddDto.setDeviceCode(dataDeviceViewDto.getDeviceCode());
            bindAddDto.setUserId(loginUser.getUserId());
            bindAddDto.setUserName(loginUser.getUsername());
            bindAddDto.setDeviceTypeId(dataDeviceViewDto.getDeviceTypeId());
            bindAddDto.setDeviceTypeCode(deviceTypeMap.get(dataDeviceViewDto.getDeviceTypeId()));
            bindAddDto.setDeviceId(deviceId);
            bindAddDtos.add(bindAddDto);
        }
        return biz.batchAdd(bindAddDtos);
    }

    /**
     * 查询拉布机设备列表
     */
    @Override
    public List<ObjectNode> querySpreaderDeviceList() {
        //查询设备类型为 --- >  拉布机数据
        List<DataDeviceTypeViewDto> spreaderTypeList = deviceTypeClient.queryDeviceTypeList(DataDeviceTypeQueryDto.builder().typeName("拉布机").build());
        if (CollUtil.isEmpty(spreaderTypeList)){
            //匹配类型为拉布机code的拉布机设备类型
            spreaderTypeList = deviceTypeClient.queryDeviceTypeList(DataDeviceTypeQueryDto.builder().eqTypeCode(DeviceTypeEnum.SPREADER.getCode()).build());
            if (CollUtil.isEmpty(spreaderTypeList)){
                throw new ServiceException("设备类型没有拉布机");
            }
        }
        //没有设备信息为拉布机抛异常
        List<String> spreaderTypeIdList = spreaderTypeList.stream().map(DataDeviceTypeViewDto::getId).toList();
        List<DataDeviceViewDto> dataDeviceViewDtos = deviceClient.queryDeviceList(DataDeviceQueryDto.builder().deviceTypeIdList(spreaderTypeIdList).build());
        if (CollUtil.isEmpty(dataDeviceViewDtos)){
            throw new ServiceException("设备列表没有维护拉布机类型的设备");
        }


        //组装数据
        List<ObjectNode> objectNodes = dataDeviceViewDtos.stream().map(m -> {

            ObjectNode objectNode = JsonUtils.createJson();
            objectNode.put("deviceId", m.getId());
            objectNode.put("deviceCode", m.getDeviceCode());
            objectNode.put("deviceName", m.getDeviceName());

            return objectNode;
        }).toList();


        return objectNodes;
    }

    /**
     * 查询设备绑定明细表列表
     * @param queryDeviceBindDto
     * @return
     */
    @Override
    public List<DeviceBindViewDto> queryList(DeviceBindQueryDto queryDeviceBindDto) {

        List<DeviceBind> deviceBindList = biz.queryList(queryDeviceBindDto);
        if (CollUtil.isEmpty(deviceBindList)){
            return null;
        }

        //组装数据
        List<DeviceBindViewDto> deviceBindViewDtos = DeviceBindMapper.INSTANCE.entityList2ViewDtoList(deviceBindList);

        List<String> deviceIdList = deviceBindViewDtos.stream().map(DeviceBindViewDto::getDeviceId).distinct().toList();

        List<DevicePersonViewDto> personViewDtos = devicePersonClient.queryList(DevicePersonQueryDto.builder().deviceIdList(deviceIdList).build());
        if (CollUtil.isNotEmpty(personViewDtos)){
            Map<String, Map<String, List<DevicePersonViewDto>>> devicePersonMap = personViewDtos.stream().collect(Collectors.groupingBy(DevicePersonViewDto::getDeviceId, Collectors.groupingBy(DevicePersonViewDto::getPersonType, Collectors.toList())));

            for (DeviceBindViewDto deviceBindViewDto : deviceBindViewDtos) {
                Map<String, List<DevicePersonViewDto>> listMap = devicePersonMap.get(deviceBindViewDto.getDeviceId());
                if (listMap != null){

                    List<DevicePersonViewDto> devicePersonViewDtos = null;
                    if(queryDeviceBindDto.getBindType() == 1){
                        //裁剪
                        devicePersonViewDtos = listMap.get(DevicePersonType.CROP_PERSON.getCode());
                    } else if (queryDeviceBindDto.getBindType() == 2) {
                        //拉布
                        devicePersonViewDtos = listMap.get(DevicePersonType.SPREADER_PERSON.getCode());
                    } else if (queryDeviceBindDto.getBindType() == 3) {
                        //分包
                        devicePersonViewDtos = listMap.get(DevicePersonType.SUB_PACKAGE_PERSON.getCode());
                    }

                    if (CollUtil.isNotEmpty(devicePersonViewDtos)){
                        deviceBindViewDto.setOperatePersonList(devicePersonViewDtos.stream().map(DevicePersonViewDto::getUserId).toList());
                        deviceBindViewDto.setOperatePersonNameJoin(devicePersonViewDtos.stream().map(DevicePersonViewDto::getUserName).collect(Collectors.joining(",")));

                    }

                }
            }
        }

        return deviceBindViewDtos;
    }

    /**
     * 更新设备绑定明细表
     * @param param
     * @return
     */
    @Override
    public Boolean updateBindDevicePerson(String param) {


        DeviceBindModifyDto deviceBindModifyDto = JSON.parseObject(param, DeviceBindModifyDto.class);
        //设备id
        String deviceId = deviceBindModifyDto.getDeviceId();
        //修改数据
        DevicePersonModifyDto personModifyDto = DevicePersonModifyDto.builder()
                .deviceId(deviceId)
                .operatePersonList(deviceBindModifyDto.getOperatePersonList())
                .build();
        if(deviceBindModifyDto.getBindType() == 1){
            //裁剪
            personModifyDto.setPersonType(DevicePersonType.CROP_PERSON.getCode());
        } else if (deviceBindModifyDto.getBindType() == 2) {
            //拉布
            personModifyDto.setPersonType(DevicePersonType.SPREADER_PERSON.getCode());

        } else if (deviceBindModifyDto.getBindType() == 3) {
            //分包
            personModifyDto.setPersonType(DevicePersonType.SUB_PACKAGE_PERSON.getCode());
        }
        //修改设备绑定的类型操作人
        Boolean updetaFlg = devicePersonClient.updateDevicePerson(personModifyDto);

        return updetaFlg;
    }

}
