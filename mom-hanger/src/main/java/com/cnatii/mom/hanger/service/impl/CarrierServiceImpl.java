package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.hanger.CarrierStatus;
import com.cnatii.mom.common.hanger.dto.add.HangerCarrierAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerCarrierModifyDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.HangerCarrierViewDto;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.mapper.CarrierMapper;
import com.cnatii.mom.hanger.service.CarrierService;
import com.cnatii.mom.hanger.vo.output.CarrierGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * <p>
 * 吊挂衣架信息 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-09
 */
@Slf4j
@Service
public class CarrierServiceImpl implements CarrierService {
    @Resource
    private CarrierBiz biz;

    @Resource
    private LineBiz lineBiz;

    @Resource
    private StationBiz stationBiz;

    @Resource
    private SingleFlowBiz singleFlowBiz;

    @Resource
    private StationOrbitBiz stationOrbitBiz;

    @Resource
    private DeviceSubscribeBiz deviceSubscribeBiz;

    @Override
    public String add(HangerCarrierAddDto addCarrierDto) {
        long count = biz.count(new LambdaQueryWrapper<Carrier>().eq(Carrier::getCode, addCarrierDto.getCode()));
        if (count > 0) {
            throw new ServiceException("该吊挂衣架编码已存在");
        }
        return biz.add(addCarrierDto);
    }

    @Override
    public PageInfo<HangerCarrierViewDto> queryPage(HangerCarrierQueryDto queryCarrierDto) {
        // 如果站位ID为空根据mac地址反查绑定站位
        initQueryDto(queryCarrierDto);

        // 查询衣架信息
        PageInfo<HangerCarrierViewDto> pageInfo = biz.queryCarrierPage(queryCarrierDto);
        if (pageInfo == null) {
            return null;
        }

        List<String> lineIds = pageInfo.getList().stream().map(HangerCarrierViewDto::getCurrentLineId).collect(Collectors.toList());
        List<Line> lines = lineBiz.queryList(HangerLineQueryDto.builder().idList(lineIds).build());
        List<String> stationIds = pageInfo.getList().stream().map(x -> {
            List<String> ids = new ArrayList<>();
            if (StringUtils.isNotBlank(x.getCurrentStationId())) {
                ids.add(x.getCurrentStationId());
            }
            if (StringUtils.isNotBlank(x.getNextStation())) {
                ids.add(x.getNextStation());
            }
            if (StringUtils.isNotBlank(x.getPrevStationId())) {
                ids.add(x.getPrevStationId());
            }
            return ids;

        }).flatMap(List::stream).collect(Collectors.toList());
        List<Station> stationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(stationIds).build());
        for (HangerCarrierViewDto data : pageInfo.getList()) {
            fillData(data, lines, stationList);
        }

        return pageInfo;
    }

    private static void fillData(HangerCarrierViewDto data, List<Line> lines, List<Station> stationList) {
        data.setStatusName(CarrierStatus.getNameByCode(data.getStatus()));
        if (StringUtils.isNotBlank(data.getCurrentLineId())) {
            Line line = lines.stream().filter(s -> s.getId().equals(data.getCurrentLineId())).findFirst().orElse(null);
            if (line != null) {
                data.setCurrentLine(line.getLineName());
            }
        }
        if (StringUtils.isNotBlank(data.getCurrentStationId())) {
            Station line = stationList.stream().filter(s -> s.getId().equals(data.getCurrentStationId())).findFirst().orElse(null);
            if (line != null) {
                data.setCurrentStation(line.getStationName());
            }
        }
        if (StringUtils.isNotBlank(data.getPrevStationId())) {
            Station station = stationList.stream().filter(s -> s.getId().equals(data.getPrevStationId())).findFirst().orElse(null);
            if (station != null) {
                data.setPrevStation(station.getStationName());
            }
        }
        if (StringUtils.isNotBlank(data.getNextStationId())) {
            Station station = stationList.stream().filter(s -> s.getId().equals(data.getNextStationId())).findFirst().orElse(null);
            if (station != null) {
                data.setNextStation(station.getStationName());
            }
        }
    }

    private void initQueryDto(HangerCarrierQueryDto queryCarrierDto) {
        if (StrUtil.isNotBlank(queryCarrierDto.getDeviceExternalCode())) {
            DeviceSubscribe deviceSubscribe = deviceSubscribeBiz.queryByModel(DeviceSubscribeQueryDto.builder()
                    .deviceMac(queryCarrierDto.getDeviceExternalCode()).build());

            if (deviceSubscribe != null) {
                queryCarrierDto.setCurrentStationId(deviceSubscribe.getStationId());
                queryCarrierDto.setCurrentLineId(deviceSubscribe.getLineId());
            }
        }
    }

    @Override
    public Boolean removeCarrierSingleFlow(String carrierCode) {
        log.info("removeCarrierSingleFlow carrierCode:{}", carrierCode);
        Carrier carrier = biz.queryByModel(HangerCarrierQueryDto.builder().eqCode(carrierCode).build());
        LambdaUpdateWrapper<Carrier> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.eq(Carrier::getId, carrier.getId())
                .set(Carrier::getSingleFlowId, "")
                .set(Carrier::getSingleFlowCode, "")
                .set(Carrier::getArticleNo, "")
                .set(Carrier::getStyle, "")
                .set(Carrier::getNextStationId, "")
                .set(Carrier::getNextOrbitCode, "")
                .set(Carrier::getLockStatus, Boolean.FALSE)
                .set(Carrier::getRankId, "")
                .set(Carrier::getNextOprnSortnum, null)
                .set(Carrier::getNextProcessCode, "")
                .set(Carrier::getUpdateTime, LocalDateTime.now());

        return biz.update(lambdaUpdateWrapper);
    }

    @Override
    public Boolean storageRemoveCarrierSingleFlow(String carrierCode) {
        log.info("removeCarrierSingleFlow carrierCode:{}", carrierCode);
        Carrier carrier = biz.queryByModel(HangerCarrierQueryDto.builder().eqCode(carrierCode).build());
        LambdaUpdateWrapper<Carrier> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.eq(Carrier::getId, carrier.getId())
                .set(Carrier::getSingleFlowId, "")
                .set(Carrier::getSingleFlowCode, "")
                .set(Carrier::getArticleNo, "")
                .set(Carrier::getStyle, "")
                .set(Carrier::getNextStationId, "")
                .set(Carrier::getNextOrbitCode, "")
                .set(Carrier::getLockStatus, Boolean.FALSE)
                .set(Carrier::getSingleFlowMeasures, "")
                .set(Carrier::getCountryName, "")
                .set(Carrier::getHangerStorageTaskId, "")
                .set(Carrier::getSingleFlowLineName, "");

        return biz.update(lambdaUpdateWrapper);
    }

    @Override
    public Boolean removeCarrierOrbit(Carrier carrier, String nextStationId, String nextOrbitCode) {
        LambdaUpdateWrapper<Carrier> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.eq(Carrier::getId, carrier.getId())
                .set(Carrier::getPrevStationOrbitId, carrier.getStationOrbitId())
                .set(Carrier::getPrevInOrbitCode, carrier.getInOrbitCode())
                .set(Carrier::getInOrbitCode, "")
                .set(Carrier::getStationOrbitId, "")
                .set(Carrier::getNextStationId, nextStationId)
                .set(Carrier::getNextOrbitCode, nextOrbitCode)
                .set(Carrier::getLockStatus, Boolean.FALSE)
                .set(Carrier::getUpdateTime, LocalDateTime.now());
        return biz.update(lambdaUpdateWrapper);
    }

    @Override
    public Boolean upCarrierOprn(String carrierId, Integer nextSortNum) {
        LambdaUpdateWrapper<Carrier> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.eq(Carrier::getId, carrierId)
                .set(Carrier::getNextOprnSortnum, nextSortNum);
        return biz.update(lambdaUpdateWrapper);
    }

    /**
     * 根据衣架ID查询衣架信息
     *
     * @param id
     * @return
     */
    @Override
    public CarrierGetVo queryById(String id) {
        // 1.根据ID查询衣架信息
        Carrier carrier = biz.queryById(id);

        if (!Optional.ofNullable(carrier).isPresent()) {
            return null;
        }

        CarrierGetVo carrierGetVo = CarrierMapper.INSTANCE.entity2Vo(carrier);

        // 2.根据产线ID查询产线信息
        Line line = lineBiz.queryById(carrierGetVo.getCurrentLineId());

        if (Optional.ofNullable(line).isPresent()) {
            carrierGetVo.setCurrentLine(line.getLineName());
        }

        // 3.根据单件流ID查询单件流信息
        SingleFlow singleFlow = singleFlowBiz.queryById(carrier.getSingleFlowId());

        if (Optional.ofNullable(singleFlow).isPresent()) {
            carrierGetVo.setArticleNo(singleFlow.getArticleNo());
            carrierGetVo.setMeasures(singleFlow.getMeasures());
            carrierGetVo.setColor(singleFlow.getColor());
        }

        return carrierGetVo;
    }

    @Override
    public PageInfo<HangerCarrierViewDto> queryRouteInorbitCarrierPage(HangerCarrierQueryDto queryCarrierDto) {
        PageInfo<HangerCarrierViewDto> pageInfo = biz.queryStationCarrier(queryCarrierDto);
        if (pageInfo == null) {
            return null;
        }
        List<String> lineIds = pageInfo.getList().stream().map(HangerCarrierViewDto::getCurrentLineId).collect(Collectors.toList());
        List<Line> lines = lineBiz.queryList(HangerLineQueryDto.builder().idList(lineIds).build());
        List<String> stationIds = pageInfo.getList().stream().map(x -> {
            List<String> ids = new ArrayList<>();
            if (StringUtils.isNotBlank(x.getCurrentStationId())) {
                ids.add(x.getCurrentStationId());
            }
            if (StringUtils.isNotBlank(x.getNextStation())) {
                ids.add(x.getNextStation());
            }
            if (StringUtils.isNotBlank(x.getPrevStationId())) {
                ids.add(x.getPrevStationId());
            }
            return ids;

        }).flatMap(List::stream).collect(Collectors.toList());
        List<Station> stationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(stationIds).build());
        for (HangerCarrierViewDto data : pageInfo.getList()) {
            fillData(data, lines, stationList);
        }
        return pageInfo;
    }


    @Override
    public void updateCarrierDo(Carrier carrier, Station station) {
        HangerCarrierModifyDto dto = new HangerCarrierModifyDto();
        dto.setId(carrier.getId());
        dto.setUpdateTime(LocalDateTime.now());
        // 手拿衣架从一个站到另一个站位 判断
        if (!Objects.equals(carrier.getCurrentStationId(), station.getId())) {
            List<StationOrbit> stationOrbitList = stationOrbitBiz.queryList(StationOrbitQueryDto.builder().eqStationId(station.getId()).build());
            StationOrbit stationorbit = stationOrbitList.iterator().next();
            dto.setCurrentLineId(station.getLineId());
            //修改站位为当前站
            dto.setCurrentStationId(station.getId());
            dto.setStationOrbitId(stationorbit.getId());
            dto.setInOrbitCode(stationorbit.getInOrbitCode());
            dto.setStatus(CarrierStatus.CITY.getCode());
        }
        biz.update(dto);
    }

    @Override
    public Boolean updateNextProcessCode(String carrierId, String nextProcessCode) {
        LambdaUpdateWrapper<Carrier> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.eq(Carrier::getId, carrierId)
                .set(Carrier::getNextProcessCode, nextProcessCode);
        return biz.update(lambdaUpdateWrapper);
    }

    /**
     * 解锁吊挂衣架信息
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean unlockCarrier(HangerCarrierModifyDto modifyDto) {
        // 1.根据ID查询对应的衣架信息
        Carrier carrier = biz.queryById(modifyDto.getId());

        if (Optional.ofNullable(carrier).isEmpty()) {
            throw new ServiceException("衣架信息不存在");
        }

        // 2.解锁衣架绑定状态
        carrier.setLockStatus(Boolean.FALSE);
        return biz.updateById(carrier);
    }
}
