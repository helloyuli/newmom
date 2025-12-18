package com.cnatii.mom.hanger.async;

import com.cnatii.mom.common.hanger.dto.add.DoneLogAddDto;
import com.cnatii.mom.hanger.entity.Carrier;
import com.cnatii.mom.hanger.entity.Line;
import com.cnatii.mom.hanger.entity.Station;
import com.cnatii.mom.hanger.entity.StationOrbit;
import com.cnatii.mom.hanger.service.CarrierLogService;
import com.cnatii.mom.hanger.service.CarrierService;
import com.cnatii.mom.hanger.service.StationOrbitService;
import com.cnatii.mom.hanger.service.YieldDayService;
import com.cnatii.mom.hanger.vo.input.YieldDaySumVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 异步执行方法类
 * @author admin
 */
@RequiredArgsConstructor
@Component
@Slf4j
public class HangerAsync {

    private final YieldDayService yieldDayService;
    private final StationOrbitService stationOrbitService;
    private final CarrierLogService  carrierLogService;
    private final CarrierService carrierService;

    /**
     * 异步加入吊挂记工统计数据
     * @param yieldDaySumVo
     * @param line
     * @param station
     */
    @Async("asyncTaskExecutor")
    public void asyncGatherDayYield(YieldDaySumVo yieldDaySumVo, Line line, Station station) {
        log.info("异步执行方法 asyncGatherDayYield; yieldDaySumVo:{}", yieldDaySumVo);
        yieldDayService.gatherDayYield(yieldDaySumVo, line, station);
    }


    /**
     * 当衣架in时，更改站位和轨道衣架数量
     */
    @Async("asyncTaskExecutor")
    public void asyncDealWithCarrierIn(String orbitId, String stationId) {
        log.info("异步执行方法 asyncDealWithCarrierIn; orbitId:{}, stationId:{}", orbitId, stationId);
        stationOrbitService.dealWithCarrierIn(orbitId, stationId);
    }

    /**
     * 当衣架out时，更改站位和轨道衣架数量
     */
    // 异步导致站位衣架分配不平衡, 暂时先注释, 后面用Redis来做
    //@Async("asyncTaskExecutor")
    public void asyncDealWithCarrierOut(String carrierCode, Station current, Station destination, StationOrbit orbit, StationOrbit nextOrbit) {
        log.info("执行方法 asyncDealWithCarrierOut; 衣架号: {}, currentStation: {}, destinationStation: {}, orbit:{}, nextOrbit: {}",
                carrierCode, current.getStationCode(), destination.getStationCode(), orbit.getInOrbitCode(), nextOrbit.getInOrbitCode());
        stationOrbitService.dealWithCarrierOut(current, destination, orbit, nextOrbit);
    }


    /**
     * 衣架位置上报时，更改站位和轨道衣架数量
     */
    public void asyncDealWithCarrierReport(String carrierCode, Station current, Station destination, StationOrbit orbit, StationOrbit nextOrbit) {
        log.info("执行方法 asyncDealWithCarrierReport; 衣架号: {}, currentStation: {}, destinationStation: {}, orbit:{}, nextOrbit: {}",
                carrierCode, current.getStationCode(), destination.getStationCode(), orbit.getInOrbitCode(), nextOrbit.getInOrbitCode());
        stationOrbitService.dealWithCarrierReport(current, destination, orbit, nextOrbit);
    }


    /**
     * 异步新增衣架流水记录
     *
     * @param r
     * @param stationCode
     * @param assignGoalStationCode
     */
    @Async("asyncTaskExecutor")
    public void asyncAddCarrierLog(Carrier r, String stationCode, String assignGoalStationCode) {
        log.info("异步执行方法 asyncAddCarrierLog;  Carrier:{}", r);
        carrierLogService.addCarrierLog(r, stationCode, assignGoalStationCode);
    }

    /**
     * 异步更新衣架流水记录
     *
     * @param addDtoList
     */
    @Async("asyncTaskExecutor")
    public void asyncUpdateCarrierLogDo(List<DoneLogAddDto> addDtoList, Carrier r) {
        log.info("异步执行方法 asyncUpdateCarrierLogDo;  CarrierCode:{}", r.getCode());
        carrierLogService.updateCarrierLogDo(addDtoList, r);
    }

    /**
     * 异步更新衣架流水记录
     *
     * @param carrierCode
     */
    @Async("asyncTaskExecutor")
    public void asyncUpdateCarrierLogOut(String carrierCode, String stationCode, Station destination) {
        log.info("异步执行方法 asyncUpdateCarrierLogOut;  CarrierCode:{}, stationCode:{}", carrierCode, stationCode);
        carrierLogService.updateCarrierLogOut(carrierCode, stationCode, destination);
    }

    /**
     * 手拿衣架从一个站到另一个站，从主轨直接拿到站位
     * @param carrier
     * @param station
     */
    @Async("asyncTaskExecutor")
    public void asyncUpdateCarrierDo(Carrier carrier, Station station) {
        log.info("异步执行方法 asyncUpdateCarrierDo;  CarrierCode: {} ; stationCode: {}", carrier.getCode(), station.getStationCode());
        carrierService.updateCarrierDo(carrier, station);
    }

    /**
     * 异步更新衣架流水记录
     *
     * @param addDtoList
     */
    @Deprecated
    @Async("asyncTaskExecutor")
    public void asyncUpdateCarrierLog(List<DoneLogAddDto> addDtoList) {
        log.info("异步执行方法 asyncUpdateCarrierLog;  CarrierCode:{}", addDtoList.iterator().next().getCarrierCode());
        carrierLogService.updateCarrierLog(addDtoList);
    }


}
