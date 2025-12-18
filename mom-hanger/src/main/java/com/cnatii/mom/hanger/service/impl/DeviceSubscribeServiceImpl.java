package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.hanger.MqttPublishType;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.hanger.dto.add.DeviceSubscribeAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DeviceSubscribeModifyDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerStationModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DeviceSubscribeQueryDto;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.hanger.biz.DeviceSubscribeBiz;
import com.cnatii.mom.hanger.biz.StationBiz;
import com.cnatii.mom.hanger.entity.DeviceSubscribe;
import com.cnatii.mom.hanger.entity.Station;
import com.cnatii.mom.hanger.mqtt.service.MqttService;
import com.cnatii.mom.hanger.mqtt.vo.MqttPublishVo;
import com.cnatii.mom.hanger.service.DeviceSubscribeService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * <p>
 * 设备订阅表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-12-07
 */
@Service
public class DeviceSubscribeServiceImpl implements DeviceSubscribeService {
    @Resource
    private DeviceSubscribeBiz biz;

    @Resource
    private StationBiz stationBiz;

    @Resource
    private MqttService mqttService;

    /**
     * 查询设备是否已经订阅
     *
     * @param mac mac地址
     * @return 是否绑定
     */
    @Override
    public Boolean isBandDeviceSub(String mac) {
        if (StrUtil.isBlank(mac)) {
            throw new ServiceException("设备订阅MAC地址不可为空");
        }

        // 1.根据MAC地址查询设备订阅表是否已经存在
        DeviceSubscribeQueryDto queryDto = DeviceSubscribeQueryDto.builder().deviceMac(mac).build();

        DeviceSubscribe deviceSubscribe = biz.queryByModel(queryDto);

        // 2.如果为空则新增返回前端提醒
        if (!Optional.ofNullable(deviceSubscribe).isPresent()) {
            DeviceSubscribeAddDto addDto = DeviceSubscribeAddDto.builder().deviceMac(mac).build();
            Boolean flag = biz.add(addDto);

            if (!flag) {
                throw new ServiceException("保存设备订阅MAC失败");
            }

            // 如果新增成功提醒前端进行设备订阅配置
            throw new ServiceException("MAC地址为:" + mac + "设备未订阅,请去PC端进行设备订阅");
        }

        // 3.如果已经存在查询是否已经配置对应的站位和菜单功能
        if (StrUtil.isBlank(deviceSubscribe.getStationId())) {
            throw new ServiceException("MAC地址为:" + mac + "设备未绑定站位,请去PC端进行站位绑定");
        }

        if (StrUtil.isBlank(deviceSubscribe.getMenuId())) {
            throw new ServiceException("MAC地址为:" + mac + "设备未绑定菜单,请去PC端进行菜单绑定");
        }

        return Boolean.TRUE;
    }

    /**
     * 设备绑定和解绑
     *
     * @param modifyDto 更新设备订阅表vo
     * @return 更新结果
     */
    @Override
    public Boolean switchBind(DeviceSubscribeModifyDto modifyDto) {
        // 1.根据ID查询设备订阅信息
        DeviceSubscribe deviceSubscribe = biz.queryById(modifyDto.getId());

        if (!Optional.ofNullable(deviceSubscribe).isPresent()) {
            throw new ServiceException("设备订阅信息不存在");
        }

        // 2.判断当前信息是否维护完整
        if (StrUtil.isBlank(deviceSubscribe.getLineId())) {
            throw new ServiceException("设备订阅产线不可为空");
        }

        if (StrUtil.isBlank(deviceSubscribe.getStationId())) {
            throw new ServiceException("设备订阅站位不可为空");
        }

        if (StrUtil.isBlank(deviceSubscribe.getMenuId())) {
            throw new ServiceException("设备订阅类型不可为空");
        }

        // 3.根据站位ID查询对应的站位信息
        Station station = stationBiz.queryById(deviceSubscribe.getStationId());

        if (!Optional.ofNullable(station).isPresent()) {
            throw new ServiceException("设备订阅站位信息不存在");
        }

        // 如果站位对应的MAC地址不为空说明已经绑定其他设备,必须先解绑后绑定
        if (modifyDto.getSubStatus() && StrUtil.isNotBlank(station.getDeviceExternalCode())) {
            throw new ServiceException("当前站位已经绑定其他设备,请先解绑后再绑定");
        }

        // 4.状态为false是解绑,清除设备对应的产线ID、站位ID、菜单ID、站位功能对应的MAC;为true时则更新站位对应的MAC。
        if (modifyDto.getSubStatus()) {
            station.setDeviceExternalCode(deviceSubscribe.getDeviceMac());
        } else {
            station.setDeviceExternalCode(null);

            deviceSubscribe.setLineId(null);
            deviceSubscribe.setStationId(null);
            deviceSubscribe.setMenuId(null);
        }

        // 更新站位信息
        Boolean flag = stationBiz.updateByParam(station);

        if (!flag) {
            return Boolean.FALSE;
        }

        // 5.更新相应的状态
        deviceSubscribe.setSubStatus(modifyDto.getSubStatus());
        flag = biz.updateByParam(deviceSubscribe);

        if (!flag) {
            return Boolean.FALSE;
        }

        // 6.发送MQTT消息
        MqttPublishVo mqttPublishVo = new MqttPublishVo();

        if (modifyDto.getSubStatus()) {
            mqttPublishVo.setSt(MqttPublishType.PUB_DEVICE_BAND.getCode());
            mqttPublishVo.setVal(deviceSubscribe.getMenuId());
        } else {
            mqttPublishVo.setSt(MqttPublishType.PUB_DEVICE_NOBAND.getCode());
            mqttPublishVo.setVal(deviceSubscribe.getMenuId());
        }
        // 清除redis缓存
        String stationRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.STATION_INFO + station.getStationCode();
        if (RedisUtils.isExistsObject(stationRedisKey)) {
            RedisUtils.deleteObject(stationRedisKey);
        }
        return mqttService.publishMessage(deviceSubscribe.getDeviceMac(), JsonUtils.toJsonString(mqttPublishVo));
    }
}
