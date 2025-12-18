package com.cnatii.mom.hanger.service;

import com.cnatii.mom.hanger.entity.Station;
import com.cnatii.mom.hanger.entity.StationOrbit;

/**
 * <p>
 * 吊挂站位轨道配置 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-12-12
 */
public interface StationOrbitService {

    /**
     * 当衣架进站的时候更新轨道和站位衣架数量
     *
     * @param orbitId
     * @param stationId
     */
    void dealWithCarrierIn(String orbitId, String stationId);

    /**
     * 当衣架出站的时候更新轨道和站位衣架数量
     *
     * @param current
     * @param destination
     * @param orbit
     * @param nextOrbit
     */
    void dealWithCarrierOut(Station current, Station destination, StationOrbit orbit, StationOrbit nextOrbit);

    /**
     *  读卡器上报
     *
     * @param current
     * @param destination
     * @param orbit
     * @param nextOrbit
     */
    void dealWithCarrierReport(Station current, Station destination, StationOrbit orbit, StationOrbit nextOrbit);
}
