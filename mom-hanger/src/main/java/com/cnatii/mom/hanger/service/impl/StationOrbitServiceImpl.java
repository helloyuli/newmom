package com.cnatii.mom.hanger.service.impl;


import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.InaException;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.hanger.dto.modify.HangerStationModifyDto;
import com.cnatii.mom.common.hanger.dto.modify.StationOrbitModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RefreshCycleQueryDto;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.hanger.biz.StationBiz;
import com.cnatii.mom.hanger.biz.StationOrbitBiz;
import com.cnatii.mom.hanger.entity.RefreshCycle;
import com.cnatii.mom.hanger.entity.Station;
import com.cnatii.mom.hanger.entity.StationOrbit;
import com.cnatii.mom.hanger.service.RefreshCycleService;
import com.cnatii.mom.hanger.service.StationOrbitService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * <p>
 * 吊挂站位轨道配置 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-12-12
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class StationOrbitServiceImpl implements StationOrbitService {


    private final StationOrbitBiz stationOrbitBiz;
    private final StationBiz stationBiz;
    private final RefreshCycleService refreshCycleService;

    /**
     * in点只是对当前站位的数量 在途-1, 在轨+1, 总数量不变
     * @param orbitId
     * @param stationId
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void dealWithCarrierIn(String orbitId, String stationId) {
        this.updateStationOrbitVolumeAtIn(orbitId);
        this.updateStationVolumeAtIn(stationId);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void dealWithCarrierOut(Station current, Station destination, StationOrbit orbit, StationOrbit nextOrbit) {
        // 查询周期配置数据的时间
        String updateTime = this.getUpdateTime();
        // 修改轨道号的衣架数量
        this.updateStationOrbitVolumeAtOut(orbit, nextOrbit, updateTime);
        // 修改站位的衣架数量
        this.updateStationVolumeAtOut(current, destination, updateTime);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void dealWithCarrierReport(Station current, Station destination, StationOrbit orbit, StationOrbit nextOrbit) {
        // 查询周期配置数据的时间
        String updateTime = this.getUpdateTime();
        // 修改轨道号的衣架数量
        this.updateStationOrbitVolumeAtOut(orbit, nextOrbit, updateTime) ;
        // 修改站位的衣架数量
        this.updateStationVolumeAtOut(current, destination, updateTime);
    }


    /**
     * in点更新站位轨道的当前衣架数量
     *
     * @param orbitId
     */
    private void updateStationOrbitVolumeAtIn(String orbitId) {
        if (CommonStringUtils.isEmpty(orbitId)) {
            log.error("轨道ID不能为空");
            return;
        }
        StationOrbit orbit = stationOrbitBiz.getById(orbitId);
        if (Objects.isNull(orbit)) {
            log.error("未找到对应轨道信息, orbitId:{}", orbitId);
            return;
        }
        stationOrbitBiz.updateCarrierCountIn(orbitId);
    }


    private String getUpdateTime() {
        Integer days = RedisUtils.getCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.REFRESH_CYCLE_DAY);
        if (Objects.isNull(days)) {
            RefreshCycleQueryDto queryDto = RefreshCycleQueryDto.builder().build();
            RefreshCycle cycle = refreshCycleService.queryByModel(queryDto);
            if (Objects.isNull(cycle)) {
                throw new InaException("没有配置周期信息, 请联系管理员");
            }
            days = cycle.getCycleDays();
            RedisUtils.setCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.REFRESH_CYCLE_DAY, days, Duration.ofHours(4));
        }
        //当前时间往前天数
        LocalDateTime dateTime = LocalDateTime.now().minusDays(days);
        return CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD, dateTime) + " 00:00:00";
    }


    /**
     * 给双要使用 记录当前线体的上裁站的下一站是否满站
     *
     */
    private void recordShangCaiNextStationFullMark(String lineId, String stationId, boolean delFlag) {
        String shangcaiNextStationRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.LINE_SHANGCAI_NEXT_STATION + lineId;
        if (RedisUtils.isExistsObject(shangcaiNextStationRedis)) {
            // 当前线体上裁站的 下一站
            Station abc = RedisUtils.getCacheObject(shangcaiNextStationRedis);
            // 如果该站是当前线体 上裁站的下一站
            if (Objects.equals(stationId, abc.getId())) {
                String fullMarkRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.LINE_SHANGCAI_NEXT_STATION_FULL_MARK + lineId;
                if (delFlag) {
                    // 删除满站的标记
                    RedisUtils.deleteObject(fullMarkRedis);
                } else {
                    // 标记已经满站了
                    RedisUtils.incrAtomicValue(fullMarkRedis);
                }
            }
        }
    }

    /**
     * in点更新站位的当前衣架数量
     *
     * @param stationId
     */
    private void updateStationVolumeAtIn(String stationId) {
        if (CommonStringUtils.isEmpty(stationId)) {
            log.error("站位ID不能为空");
            return;
        }
        Station station = stationBiz.getById(stationId);
        if (Objects.isNull(station)) {
            log.error("未找到对应站位信息, stationId:{}", stationId);
            return;
        }
        stationBiz.updateCarrierCountIn(stationId);
    }

    private void updateStationOrbitVolumeAtOut(StationOrbit orbit, StationOrbit nextOrbit, String updateTime) {

        // 查询在轨数
        int orbitOnTrck = stationOrbitBiz.queryOrbitOntrckVolm(orbit.getInOrbitCode(), updateTime);
        // 查询在途数
        int orbitOnTransit = stationOrbitBiz.queryOrbitOntransitVolm(orbit.getInOrbitCode(), updateTime);
        StationOrbitModifyDto dto = new StationOrbitModifyDto();
        dto.setId(orbit.getId());
        //在轨
        dto.setOnTrackVolume(orbitOnTrck);
        //在途
        dto.setOnTransitVolume(orbitOnTransit);
        //总计衣架数
        dto.setCurrentVolume(orbitOnTrck + orbitOnTransit);
        if (dto.getCurrentVolume() >= orbit.getMaxVolume()) {
            dto.setOrbitStatus("2");
            dto.setOrbitStatusName("满站");
        } else {
            dto.setOrbitStatus("1");
            dto.setOrbitStatusName("正常");
        }
        stationOrbitBiz.update(dto);
        //也刷新下一站总计衣架
        int nextOrbitOnTrck = stationOrbitBiz.queryOrbitOntrckVolm(nextOrbit.getInOrbitCode(), updateTime);
        int nextOrbitOnTransit = stationOrbitBiz.queryOrbitOntransitVolm(nextOrbit.getInOrbitCode(), updateTime);
        StationOrbitModifyDto nextDto = new StationOrbitModifyDto();
        nextDto.setId(nextOrbit.getId());
        nextDto.setOnTrackVolume(nextOrbitOnTrck);
        nextDto.setOnTransitVolume(nextOrbitOnTransit);
        nextDto.setCurrentVolume(nextOrbitOnTrck + nextOrbitOnTransit);
        if (nextDto.getCurrentVolume() >= nextOrbit.getMaxVolume()) {
            nextDto.setOrbitStatus("2");
            nextDto.setOrbitStatusName("满站");
        } else {
            nextDto.setOrbitStatus("1");
            nextDto.setOrbitStatusName("正常");
        }
        stationOrbitBiz.update(nextDto);
    }

    private void updateStationVolumeAtOut(Station station, Station destination, String updateTime) {

        int onTrck = stationBiz.queryOntrckVolm(station.getId(), updateTime);
        int onTransit = stationBiz.queryOntransitVolm(station.getId(), updateTime);
        HangerStationModifyDto dto = new HangerStationModifyDto();
        dto.setId(station.getId());
        dto.setOnTrackVolume(onTrck);
        dto.setOnTransitVolume(onTransit);
        dto.setCurrentVolume(onTrck + onTransit);
        if (dto.getCurrentVolume() >= station.getMaxVolume()) {
            dto.setStationStatus("2");
            dto.setStationStatusName("满站");
        } else {
            this.recordShangCaiNextStationFullMark(station.getLineId(), station.getId(), true);
            dto.setStationStatus("1");
            dto.setStationStatusName("正常");
        }
        dto.setUpdateTime(LocalDateTime.now());
        stationBiz.update(dto);

        //同时刷新下一站总计衣架
        int nextOnTrack = stationBiz.queryOntrckVolm(destination.getId(), updateTime);
        int nextOnTransit = stationBiz.queryOntransitVolm(destination.getId(), updateTime);
        HangerStationModifyDto nextDto = new HangerStationModifyDto();
        nextDto.setId(destination.getId());
        nextDto.setOnTrackVolume(nextOnTrack);
        nextDto.setOnTransitVolume(nextOnTransit);
        nextDto.setCurrentVolume(nextOnTrack + nextOnTransit);
        if (nextDto.getCurrentVolume() >= destination.getMaxVolume()) {
            nextDto.setStationStatus("2");
            nextDto.setStationStatusName("满站");
        } else {
            nextDto.setStationStatus("1");
            nextDto.setStationStatusName("正常");
        }
        nextDto.setUpdateTime(LocalDateTime.now());
        stationBiz.update(nextDto);
    }


}
