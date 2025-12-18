package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.data.dto.add.DevicePersonAddDto;
import com.cnatii.mom.common.data.dto.modify.DevicePersonModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceQueryDto;
import com.cnatii.mom.common.data.dto.query.DevicePersonQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceViewDto;
import com.cnatii.mom.common.data.dto.view.DevicePersonViewDto;
import com.cnatii.mom.data.biz.DeviceBiz;
import com.cnatii.mom.data.biz.DevicePersonBiz;
import com.cnatii.mom.data.entity.Device;
import com.cnatii.mom.data.entity.DevicePerson;
import com.cnatii.mom.data.mapper.DeviceMapper;
import com.cnatii.mom.data.mapper.DevicePersonMapper;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 设备表 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-09-07
 */
@RestController
@RequestMapping("/remote/data_device_person")
public class DevicePersonRemote {

    private final DevicePersonBiz biz;
    @Resource
    private AccountUserClient accountClient;

    public DevicePersonRemote(DevicePersonBiz biz) {
        this.biz = biz;
    }

    /**
     * 查询设备操作员表列表
     * @return 设备操作员表列表
     */
    @PostMapping("/queryList")
    List<DevicePersonViewDto> queryList(@RequestBody DevicePersonQueryDto queryDto){
        List<DevicePerson> devicePersonList = biz.queryList(queryDto);
        return CollUtil.isEmpty(devicePersonList) ? null : DevicePersonMapper.INSTANCE.entityList2ViewDtoList(devicePersonList);
    }

    /**
     * 更新设备操作员表
     * @param personModifyDto 设备操作员表
     * @return 是否成功
     */
    @PostMapping("/updateDevicePerson")
    Boolean updateDevicePerson(@RequestBody DevicePersonModifyDto personModifyDto){

        if (StrUtil.isBlank(personModifyDto.getDeviceId())){
            return false;
        }

        List<DevicePerson> devicePersonList = biz.queryList(DevicePersonQueryDto.builder().personType(personModifyDto.getPersonType()).deviceId(personModifyDto.getDeviceId()).build());
        if (CollUtil.isNotEmpty(devicePersonList)){
            biz.removeBatchByIds(devicePersonList);
        }

        //新增操作人员信息
        List<AccountUserViewDto> userViewDtos = accountClient.queryList(AccountUserQueryDto.builder().idList(personModifyDto.getOperatePersonList()).build());
        if (CollUtil.isEmpty(userViewDtos)){
            return false;
        }

        //处理修改操作人
        List<DevicePersonAddDto> addDtos = new ArrayList<>(userViewDtos.size());
        userViewDtos.forEach(user -> {
            addDtos.add(DevicePersonAddDto.builder()
                    .deviceId(personModifyDto.getDeviceId())
                    .personType(personModifyDto.getPersonType())
                    .userId(user.getId())
                    .userName(user.getName())
                    .build());
        });
        return biz.batchAdd(addDtos);
    }
}
