package com.cnatii.mom.hanger.ina.service;

import com.cnatii.mom.hanger.ina.vo.*;

import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;

/**
 * @author liyang
 */
public interface InaService {

    /**
     * 用户登录
     *
     * @param param 参数
     * @return {@link Map }<{@link String }, {@link Object }>
     */
    Map<String, Object> userLogin(InaLoginParam param);

    /**
     * 用户注销
     *
     * @param token 代币
     * @throws UnsupportedEncodingException 不支持编码异常
     */
    void userLogout(String token) throws UnsupportedEncodingException;

    /**
     * 衣架进站in
     *
     * @param param 参数
     */
    void carrierIn(InaCarrierParam param);

    /**
     * 衣架出站out
     *
     * @param param 参数
     * @return {@link Map }<{@link String }, {@link Object }>
     */
    Map<String, Object> carrierOut(InaCarrierParam param);

    /**
     * 载具出站许可
     *
     * @param param 参数
     * @return {@link Map }<{@link String }, {@link Object }>
     */
    Map<String, Object> carrierExitrequest(InaCarrierParam param);

    /**
     * 查询衣架信息
     *
     * @param param 参数
     * @return {@link List }<{@link HangerQuery }>
     */
    List<HangerQuery> carrierQuery(InaCarrierParam param);

    /**
     * 单个载具信息查询
     *
     * @param carrierCode 载波编码
     * @return {@link HangerQuery }
     */
    HangerQuery carrierQuerySingle(String carrierCode);

    /**
     * 载具重定位
     *
     * @param param 参数
     * @return {@link HangerLocation }
     */
    HangerLocation carrierRelocation(InaCarrierParam param);

    /**
     * 衣架do点操作
     *
     * @param param 参数
     */
    void carrierDo(InaCarrierParam param);

    /**
     * 查询站位员工登陆信息
     *
     * @param param 参数
     * @return {@link Map }<{@link String }, {@link Object }>
     */
    Map<String, Object> stationEmployeeSingle(InaCarrierParam param);

    /**
     * KP工序返工
     *
     * @param param 参数
     * @return {@link List }<{@link Receive }>
     */
    List<Receive> kpQualityOperation(InaCarrierParam param);

    /**
     * 清除redis信息
     *
     * @param key key
     * @return {@link Boolean }
     */
    Boolean delRedisKey(String key);

    /**
     * KP按站位返工
     *
     * @param param 参数
     */
    void kpQualityStation(InaCarrierParam param);

    /**
     * 新增redis信息
     *
     * @param key   key
     * @param type  类型
     * @param value 值
     * @return {@link Boolean }
     * @throws ClassNotFoundException 未找到类异常
     */
    Boolean addKey(String key, String type, Object value) throws ClassNotFoundException;

    /**
     * 清理衣架redis流水信息
     *
     * @param carrierCode 衣架号
     */
    void delRedisInfoByCarrierCode(String carrierCode);

    /**
     * 载具位置上报
     *
     * @param param 参数
     */
    void carrierReaderReport(InaCarrierParam param);

    /**
     * 设备属性
     *
     * @param param 参数
     */
    void deviceAttribute(DeviceAttributeParam param);

    /**
     * 后道鸟勾衣架载具感应
     *
     * @param param 参数
     */
    void carrierIronBhookInduction(InaIronBhookParam param);

    /**
     * 停用站位更改目的站
     *
     * @param disableStationChangeList 停用站位
     */
    void changeDestinStation(List<DisableStationChangeParam> disableStationChangeList);

    /**
     * 查询当前线所有在线用户
     *
     * @param param 参数
     * @return {@link Map }<{@link String }, {@link Object }>
     */
    List<Map<String, Object>> stationEmployee(InaCarrierParam param);
}
