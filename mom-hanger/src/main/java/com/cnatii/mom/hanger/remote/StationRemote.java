package com.cnatii.mom.hanger.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.hanger.dto.query.HangerStationQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerStationViewDto;
import com.cnatii.mom.hanger.biz.StationBiz;
import com.cnatii.mom.hanger.entity.Station;
import com.cnatii.mom.hanger.mapper.StationMapper;
import com.cnatii.mom.hanger.service.StationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author admin
 */
@RequiredArgsConstructor
@RestController
@Slf4j
@RequestMapping("/remote/station")
public class StationRemote {

    private final StationService stationService;
    private final StationBiz biz;


    /**
     * 定时清除吊挂站位登录信息
     */
    @GetMapping("/clear-station-user")
    public String clearStationCurrentUser(String stationCode) {
        stationService.clearStationCurrentUser(stationCode);
        return "success";
    }

    /**
     * 站位查询列表
     *
     * @param queryStationDto 查询站dto
     * @return {@link List }<{@link HangerStationViewDto }>
     */
    @PostMapping("/queryList")
    public List<HangerStationViewDto> queryList(@RequestBody HangerStationQueryDto queryStationDto){
        List<Station> stations = biz.queryList(queryStationDto);
        if (CollUtil.isEmpty(stations)){
           return null;
        }
        return StationMapper.INSTANCE.entityList2ViewDtoList(stations);
    }

}
