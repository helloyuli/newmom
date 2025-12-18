package com.cnatii.mom.hanger.ina.service;

import com.cnatii.mom.hanger.ina.vo.InaCarrierParam;

import java.util.Map;

/**
 * @author liyang
 */
public interface InaNewService {

    /**
     * 衣架进站
     *
     * @param param param
     */
    void carrierIn(InaCarrierParam param);

    /**
     * 衣架操作点
     *
     * @param param param
     */
    void carrierDo(InaCarrierParam param);

    /**
     * 衣架出站
     *
     * @param param param
     * @return {@link Map }<{@link String }, {@link Object }>
     */
    Map<String, Object> carrierOut(InaCarrierParam param);

    /**
     * 载具位置上报
     *
     * @param param param
     */
    void carrierReaderReport(InaCarrierParam param);

    /**
     * 检查线路变化
     *
     * @param carrierCode 衣架编号
     * @param lineCode    产线编号
     * @return boolean
     */
    boolean checkLineChange(String carrierCode, String lineCode);

}
