package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.hanger.CarrierStatus;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.hanger.dto.add.AssignGoalAddDto;
import com.cnatii.mom.common.hanger.dto.query.StationOrbitQueryDto;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.hanger.api.InaApi;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.service.AssignGoalService;
import com.cnatii.mom.hanger.vo.input.AssignGoalPostVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.*;

/**
 * <p>
 * 吊挂指定打站记录表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-12-06
 */
@Slf4j
@Service
public class AssignGoalServiceImpl implements AssignGoalService {

    @Resource
    private AssignGoalBiz assignGoalBiz;

    @Resource
    private StationBiz stationBiz;

    @Resource
    private CarrierBiz carrierBiz;

    @Resource
    private SingleFlowBiz singleFlowBiz;

    @Resource
    private LineBiz lineBiz;

    @Resource
    private InaApi inaApi;

    @Resource
    private StationOrbitBiz stationOrbitBiz;

    /**
     * 批量生成吊挂指定打站记录表
     *
     * @param postVo 生成吊挂指定打站记录表vo
     * @return 新增结果
     */
    @Override
    public Boolean bathAdd(AssignGoalPostVo postVo) {
        // 当前站位不可打到当前站位
        if (Objects.equals(postVo.getCurrentStationId(), postVo.getGoalStationId())) {
            throw new ServiceException("当前站位不可打站到自己站位");
        }

        // 1.根据当前站位ID查询站位信息
        Station currentstation = stationBiz.queryById(postVo.getCurrentStationId());

        if (!Optional.ofNullable(currentstation).isPresent()) {
            throw new ServiceException("当前站位信息不存在");
        }

        // 2.根据目标站位ID查询目标站位信息
        Station goalStation = stationBiz.queryById(postVo.getGoalStationId());

        if (!Optional.ofNullable(goalStation).isPresent()) {
            throw new ServiceException("目标站位信息不存在");
        }

        // 3.根据目标站位对应的产线ID查询产线信息
        Line goalLine = lineBiz.queryById(goalStation.getLineId());

        if (!Optional.ofNullable(goalLine).isPresent()) {
            throw new ServiceException("目标站位对应的产线未配置");
        }

        // 4.不走批量ID查询集合,防止衣架状态变更在轨和在途
        List<AssignGoalAddDto> addAssignGoalDtoList = new ArrayList<>();
        for (String carrierId : postVo.getCarrierIds()) {
            // 根据衣架ID查询衣架信息
            Carrier carrier = carrierBiz.getById(carrierId);

            if (!Optional.ofNullable(carrier).isPresent()) {
                continue;
            }

            // 判断当前衣架状态是否已经变更
            if (!Objects.equals(carrier.getStatus(), CarrierStatus.CITY.getCode())) {
                continue;
            }

            // 根据衣架对应的单件流ID查询单件流信息
            SingleFlow singleFlow = singleFlowBiz.queryById(carrier.getSingleFlowId());

            if (!Optional.ofNullable(singleFlow).isPresent()) {
                continue;
            }
            // 组合需要保存的数据
            addAssignGoalDtoList.add(combAssignGoal(currentstation, goalStation, carrier, singleFlow));
        }

        // 5.保存指定打站流水记录
        if (CollUtil.isEmpty(addAssignGoalDtoList)) {
            throw new ServiceException("衣架信息不在当前站位,请刷新列表");
        }

        Boolean flag = assignGoalBiz.batchAdd(addAssignGoalDtoList);

        // 6.调用指定打站的吊挂逻辑 (不用请求INA修改载具目的地, 在out的时候已经做判断了)
        /*if (flag) {
            addAssignGoalDtoList.forEach(i -> {
                this.assignGoalCarrier(goalLine, goalStation, i.getCarrierCode());
            });
        }*/

        return flag;
    }

    /**
     * 查询指定打站是否存在跨线打站
     *
     * @param postVo 生成吊挂指定打站记录表vo
     * @return 是否跨线
     */
    @Override
    public String checkCross(AssignGoalPostVo postVo) {
        // 1.根据当前站位ID查询站位信息
        Station currentstation = stationBiz.queryById(postVo.getCurrentStationId());

        if (!Optional.ofNullable(currentstation).isPresent()) {
            throw new ServiceException("当前站位信息不存在");
        }

        // 2.根据目标站位ID查询目标站位信息
        Station goalStation = stationBiz.queryById(postVo.getGoalStationId());

        if (!Optional.ofNullable(goalStation).isPresent()) {
            throw new ServiceException("目标站位信息不存在");
        }

        // 3.判断当前站位对应的产线和目标站位的产线是否存在跨线
        if (!Objects.equals(currentstation.getLineId(), goalStation.getLineId())) {
            return "当前站位:" + currentstation.getStationCode() + "指定打站到站位:"
                    + goalStation.getStationCode() + "存在跨线操作,请慎重选择";
        }

        return null;
    }

    /**
     * 调用指定打站的吊挂逻辑
     *
     * @param goalLine
     * @param goalStation
     * @param carrierCode
     */
    private void assignGoalCarrier(Line goalLine, Station goalStation, String carrierCode) {
        // 调用指定打站的吊挂运行逻辑
        /*inaApi.carrierChangeDestination(goalLine.getLineCode(), goalStation.getStationCode(),
                carrierCode, this.getInOrbitCode(goalStation.getId()).getInOrbitCode());*/
    }

    /**
     * 计算最优的轨道号
     *
     * @param stationId
     * @return
     */
    private StationOrbit getInOrbitCode(String stationId) {
        List<StationOrbit> stationOrbitList = stationOrbitBiz.queryList(StationOrbitQueryDto.builder().eqStationId(stationId).build());
        if (CollUtil.isEmpty(stationOrbitList)) {
            throw new ServiceException("该站位配置入站轨道:" + stationId);
        }
        // 排除满站的轨道编号
        List<StationOrbit> list1 = stationOrbitList.stream().filter(i -> CommonStringUtils.equals(i.getOrbitStatus(), "1")).toList();
        if (CollUtil.isEmpty(list1)) {
            throw new ServiceException("没有可用的轨道号, 所有的轨道号都已经满站");
        }
        return Collections.min(list1, Comparator.comparingInt(StationOrbit::getCurrentVolume));
    }

    /**
     * 组合指定打站需要保存的信息
     *
     * @param currentstation
     * @param goalStation
     * @param carrier
     * @param singleFlow
     * @return
     */
    private AssignGoalAddDto combAssignGoal(Station currentstation, Station goalStation, Carrier carrier, SingleFlow singleFlow) {
        AssignGoalAddDto addAssignGoalDto = new AssignGoalAddDto();

        // 封装单件流信息
        addAssignGoalDto.setSingleFlowId(singleFlow.getId());
        addAssignGoalDto.setSingleFlowCode(singleFlow.getSingleFlowCode());
        addAssignGoalDto.setModelCode(singleFlow.getModelCode());
        addAssignGoalDto.setArticleNo(singleFlow.getArticleNo());
        addAssignGoalDto.setMeasures(singleFlow.getMeasures());
        addAssignGoalDto.setColor(singleFlow.getColor());
        addAssignGoalDto.setCarrierId(carrier.getId());
        addAssignGoalDto.setCarrierCode(carrier.getCode());

        // 根据产线ID查询对应的产线信息
        Line line = lineBiz.queryById(currentstation.getLineId());

        // 封装产线信息
        if (Optional.ofNullable(line).isPresent()) {
            addAssignGoalDto.setLineId(line.getId());
            addAssignGoalDto.setLineCode(line.getLineCode());
            addAssignGoalDto.setLineName(line.getLineName());
        }

        // 封装当前站位信息
        addAssignGoalDto.setCurrentStationId(currentstation.getId());
        addAssignGoalDto.setCurrentStationCode(currentstation.getStationCode());
        addAssignGoalDto.setCurrentStationName(currentstation.getStationName());

        // 封装指定站位信息
        addAssignGoalDto.setGoalStationId(goalStation.getId());
        addAssignGoalDto.setGoalStationCode(goalStation.getStationCode());
        addAssignGoalDto.setGoalStationName(goalStation.getStationName());

        return addAssignGoalDto;
    }
}
