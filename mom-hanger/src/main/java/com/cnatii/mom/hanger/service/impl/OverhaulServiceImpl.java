package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.hanger.*;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.dto.add.OverhaulAddDto;
import com.cnatii.mom.common.hanger.dto.add.OverhaulFlawAddDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.OverhaulViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.mapper.OverhaulFlawMapper;
import com.cnatii.mom.hanger.mqtt.service.MqttService;
import com.cnatii.mom.hanger.mqtt.vo.MqttPublishVo;
import com.cnatii.mom.hanger.service.OverhaulFlawService;
import com.cnatii.mom.hanger.service.OverhaulService;
import com.cnatii.mom.hanger.service.YieldDayService;
import com.cnatii.mom.hanger.vo.input.OverhaulCombPostVo;
import com.cnatii.mom.hanger.vo.output.*;
import com.cnatii.mom.hanger.vo.query.OverhaulCountQueryVo;
import com.cnatii.mom.hanger.vo.query.OverhaulQueryProcessVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jodd.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

/**
 * <p>
 * 吊挂检修表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Slf4j
@Service
public class OverhaulServiceImpl implements OverhaulService {
    @Resource
    private SingleFlowBiz singleFlowBiz;

    @Resource
    private CarrierBiz carrierBiz;

    @Resource
    private StationBiz stationBiz;

    @Resource
    private MqttService mqttService;

    @Resource
    private OverhaulBiz overhaulBiz;

    @Resource
    private OverhaulFlawService overhaulFlawService;

    @Resource
    private OverhaulFlawBiz overhaulFlawBiz;

    @Resource
    private DoneLogBiz doneLogBiz;

    @Resource
    private LineBiz lineBiz;

    @Resource
    private StationOrbitBiz stationOrbitBiz;

    @Resource
    private RankProcessFlowBiz rankProcessFlowBiz;

    @Resource
    private RankBiz rankBiz;

    @Resource
    private YieldDayService yieldDayService;

    @Resource
    private DeviceSubscribeBiz deviceSubscribeBiz;

    /**
     * 新增并更新吊挂检修表
     *
     * @param postVo 生成吊挂检修表vo
     * @return 新增结果
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean addAndUpdate(OverhaulCombPostVo postVo) {
        // 1.根据衣架号查询对应的衣架信息
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(postVo.getCarrierCode()).build());
        if (Objects.isNull(carrier)) {
            throw new ServiceException("衣架信息不存在");
        }

        // 2.根据衣架当前对应的单件流ID查询单件流信息
        SingleFlow singleFlow = singleFlowBiz.queryById(carrier.getSingleFlowId());
        if (Objects.isNull(singleFlow)) {
            throw new ServiceException("衣架对应的单件流信息不存在");
        }

        // 3.如果站位ID为空根据mac地址反查绑定站位ID
        if (StrUtil.isBlank(postVo.getStationId())) {
            DeviceSubscribe deviceSubscribe = deviceSubscribeBiz.queryByModel(DeviceSubscribeQueryDto.builder()
                    .deviceMac(postVo.getDeviceExternalCode()).build());

            if (deviceSubscribe != null && Optional.ofNullable(deviceSubscribe).isPresent()) {
                postVo.setStationId(deviceSubscribe.getStationId());
            }
        }

        // 吊挂站位ID查询对应站位信息
        Station station = stationBiz.queryById(postVo.getStationId());
        // 站位信息不存在直接返回false
        if (Objects.isNull(station)) {
            throw new ServiceException("检修选择的站位信息不存在");
        }

        String rankId = this.getRankId(carrier, singleFlow);
        Rank rank = rankBiz.queryById(rankId);

        // 4.如果当前单件流对应的检修类型已经存在则更新,否则新增
        OverhaulQueryDto queryOverhaulDto = OverhaulQueryDto.builder()
                .eqSingleFlowId(singleFlow.getId())
                .eqCarrierCode(carrier.getCode())
                .overhaulType(postVo.getOverhaulType())
                .lineType(postVo.getLineType())
                .finishStatus(OverhaulFinishStatus.NOT.getCode())
                .build();
        // 兼容 总检 组检返修中的返修功能 (返修站不可能在标记线外工序了)
        if (Objects.equals(postVo.getOverhaulType(), OverhaulType.REPAIR.getCode())) {
            queryOverhaulDto.setOverhaulType(null);
            queryOverhaulDto.setOverhaulTypeList(List.of(OverhaulType.GROP.getCode(), OverhaulType.REPAIR.getCode(),
                    OverhaulType.FINAL.getCode(), OverhaulType.MIDDLE.getCode()));
        }

        List<Overhaul> overhaulList = overhaulBiz.queryList(queryOverhaulDto);
        if (CollUtil.isNotEmpty(overhaulList)) {
            // 如果有检修未完成, 则把未完成的检修废弃
            overhaulBiz.updateFinishByIdList(overhaulList.stream().map(Overhaul::getId).collect(Collectors.toList()));
        }

        OverhaulAddDto addDto = combAddOverhaul(singleFlow, station, postVo, rank.getLineId());
        String overhaulId = overhaulBiz.add(addDto);
        Overhaul l = overhaulBiz.queryById(overhaulId);

        List<OverhaulFlawAddDto> dtoList = overhaulFlawService.batchAddByOverhaul(postVo.getOverhaulFlawCombPostVos(), l, carrier, station, rankId);
        // 组检/总检/中检直接选择工序返修(不去返修站位)
        if (Objects.equals(l.getOverhaulType(), OverhaulType.GROP.getCode())) {
            this.directRepairStation(l, dtoList, station, GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_GROUP_CHECK + l.getCarrierCode(), carrier);
        } else if (Objects.equals(l.getOverhaulType(), OverhaulType.FINAL.getCode())) {
            this.directRepairStation(l, dtoList, station, GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_FINAL_CHECK + l.getCarrierCode(), carrier);
        } else if (Objects.equals(l.getOverhaulType(), OverhaulType.REPAIR.getCode())) {
            // 先打到返修站位 在选择返修工序
            this.backRepairStation(l, dtoList);
        } else if (Objects.equals(l.getOverhaulType(), OverhaulType.MIDDLE.getCode())) {
            this.directRepairStation(l, dtoList, station, GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_MIDDLE_CHECK + l.getCarrierCode(), carrier);
        } else {
            throw new ServiceException("不存在的检修类型");
        }

        // 如果是返修的就不能更改目的站
        String changeDestinationFlagRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_CHANGE_DESTINATION_FLAG + l.getCarrierCode();
        RedisUtils.deleteObject(changeDestinationFlagRedis);
        return Boolean.TRUE;
    }

    /**
     * 终检打普通站位返修, 返修完成后先进入组检站位, 再进入总检站
     *
     * @param finalCheckRedis
     * @param dtoList
     * @param a
     * @param c
     */
    private void finalCheckAddGroupCheck(String finalCheckRedis, List<OverhaulFlawAddDto> dtoList, Deque<Station> a, Carrier c) {
        String key = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_FINAL_CHECK + c.getCode();
        if (Objects.equals(key, finalCheckRedis)) {
            // 如果返修站位里 包括组检站位, 则不处理
            Set<String> idSet = new HashSet<>();
            dtoList.forEach(i -> {
                if (CommonStringUtils.isNotEmpty(i.getStationId())) {
                    idSet.add(i.getStationId());
                }
            });
            List<Station> stationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(idSet.stream().toList())
                    .build());
            AtomicBoolean flag = new AtomicBoolean(false);
            stationList.forEach(i -> {
                if (Objects.equals(i.getStationTypeCode(), StationType.QC.getCode())) {
                    flag.set(true);
                }
            });
            if (flag.get()) {
                // 如果返修站位里包括组检站位, 则不处理
                log.info("总检打返修到普通站位, 包括组检站位, 则不处理; 衣架号:{}, 返修信息站位:{}", c.getCode(), a);
                return;
            }

            // 查询该衣架所有做过的站位, 如果有组检站位, 把组检站位放到最后一个
            DoneLogQueryDto queryDtoA = DoneLogQueryDto.builder().eqCarrierId(c.getId())
                    .eqArticleNo(c.getArticleNo()).singleFlowId(c.getSingleFlowId())
                    .build();
            queryDtoA.setSortColumn("+sortNum");
            List<DoneLog> doneLogListA = doneLogBiz.queryList(queryDtoA);
            if (CollUtil.isEmpty(doneLogListA)) {
                return;
            }
            Set<String> stationIdSet = doneLogListA.stream().map(DoneLog::getCurrentStationId).collect(Collectors.toSet());
            List<Station> qcStationList = stationBiz.queryList(HangerStationQueryDto.builder().idList(stationIdSet.stream().toList())
                    .eqstationTypeCode(StationType.QC.getCode()).build());
            // 完成的工序里有组检 返修的时候才会走组检 (防止有的人机排位没有组检工序)
            if (CollUtil.isNotEmpty(qcStationList)) {
                // 所有返修站位的 line_id
                Set<String> lineIdSet = stationList.stream().map(Station::getLineId).collect(Collectors.toSet());
                List<Line> lineList = lineBiz.queryList(HangerLineQueryDto.builder().idList(lineIdSet.stream().toList()).build());
                // line 的线体类型
                Set<String> lineTypeSet = lineList.stream().map(Line::getLineTypeCode).collect(Collectors.toSet());
                // 如果返修的工序里只有后整线的工序, 则不需要加组检
                if (lineTypeSet.size() == 1 && Objects.equals(lineTypeSet.iterator().next(), HangerLineType.HOU_DAO.getCode())) {
                    return;
                }

                // 1. 普通站位返修 + 大烫返修 -> 中间加上 组检 ; 2. 普通站位返修 + 组检
                // 把组检工序放到 dtoList里, 在后面的 addRedisInfo 方法会把返修工序排序并放到返修redis里
                doneLogListA.forEach(i -> {
                    // 完成的工序里有组检工序
                    if (Objects.equals(i.getCurrentStationId(), qcStationList.iterator().next().getId())) {
                        OverhaulFlawAddDto o = this.flawAddDto(i);
                        dtoList.add(o);
                    }
                });
                log.info("总检打返修加上组检站位. 衣架号:{}, 组检信息:{}", c.getCode(), qcStationList);
                return;
            }
            log.info("总检打返修到普通站位, 完成的工序里没有组检. 衣架号:{}, 站位idList:{}", c.getCode(), stationIdSet);
        }
    }

    private OverhaulFlawAddDto flawAddDto(DoneLog g) {
        OverhaulFlawAddDto dto = new OverhaulFlawAddDto();
        dto.setStationCode(g.getCurrentStationCode());
        dto.setSortNum(g.getSortNum());
        dto.setStationId(g.getCurrentStationId());
        dto.setProcessLibId(g.getProcessLibId());
        return dto;
    }

    /**
     * 组检 or 总检 直接选择工序返修
     *
     * @param l
     * @param dtoList
     * @param station
     * @param redisKey
     */
    private void directRepairStation(Overhaul l, List<OverhaulFlawAddDto> dtoList, Station station, String redisKey, Carrier carrier) {
        if (Objects.equals(l.getFinishStatus(), OverhaulFinishStatus.NOT.getCode()) && CollUtil.isNotEmpty(dtoList)) {
            Deque<Station> a = new ArrayDeque<>();

            // 1.兼容场景：总检打返修到组检,组检完成后到总检。
            String finalRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_FINAL_CHECK + l.getCarrierCode();
            log.info("兼容场景：总检打返修到组检,组检完成后到总检,finalRedis:{},{}", finalRedis, l.getCarrierCode());

            // 2.判断是否从总检打返修到组检站位(如果是取出总检站位,并删除总检redisKey)
            if (Objects.equals(l.getOverhaulType(), OverhaulType.GROP.getCode()) && RedisUtils.isExistsObject(finalRedis)) {
                Deque<Station> finalDeque = RedisUtils.getCacheObject(finalRedis);
                log.info("兼容场景：总检打返修到组检,组检完成后到总检,finalDeque:{},{}", JsonUtils.toJsonString(finalDeque.getLast()), l.getCarrierCode());

                if (Optional.ofNullable(finalDeque.getLast()).isPresent()) {
                    a.push(finalDeque.getLast());
                }

                RedisUtils.deleteObject(finalRedis);
            }

            // 放入当前操作检查站位
            a.push(station);

            // 终检打普通站位返修, 返修完成后先进入组检站位, 再进入总检站
            this.finalCheckAddGroupCheck(redisKey, dtoList, a, carrier);
            log.info("兼容场景：总检打返修到组检,组检完成后到总检,新链表站位:{},{}", JsonUtils.toJsonString(a), l.getCarrierCode());

            RedisUtils.setCacheObject(redisKey, a, Duration.ofDays(20));
            this.addRedisInfo(l, dtoList, redisKey);
        }
    }

    /**
     * 返修站位的处理
     *
     * @param l
     * @param dtoList
     */
    private void backRepairStation(Overhaul l, List<OverhaulFlawAddDto> dtoList) {
        if (Objects.equals(l.getFinishStatus(), OverhaulFinishStatus.NOT.getCode()) && CollUtil.isNotEmpty(dtoList)) {
            String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION + l.getCarrierCode();
            // KP站位 打到 返修站 的情况
            if (RedisUtils.isExistsObject(redisKey)) {
                this.addRedisInfo(l, dtoList, redisKey);
                return;
            }
            // 中检站位 打到 返修站 的情况
            redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_MIDDLE_CHECK + l.getCarrierCode();
            if (RedisUtils.isExistsObject(redisKey)) {
                this.addRedisInfo(l, dtoList, redisKey);
                return;
            }
            // 组检站位 打到 返修站 的情况
            redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_GROUP_CHECK + l.getCarrierCode();
            if (RedisUtils.isExistsObject(redisKey)) {
                this.addRedisInfo(l, dtoList, redisKey);
                return;
            }
            // 总检站位 打到 返修站 的情况
            redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_FINAL_CHECK + l.getCarrierCode();
            if (RedisUtils.isExistsObject(redisKey)) {
                this.addRedisInfo(l, dtoList, redisKey);
            }
        }
    }

    private void addRedisInfo(Overhaul l, List<OverhaulFlawAddDto> dtoList, String redisKey) {
        log.info("放入 站位返修的 站位, 衣架号: {}", l.getCarrierCode());
        dtoList.sort((o2, o1) -> Integer.compare(o1.getSortNum(), o2.getSortNum()));
        log.info("需要 站位返修的 站位, 返修的工序: {}", dtoList);
        // 站位去重 and 有序
        Set<Station> stationSet = new LinkedHashSet<>();
        Map<String, List<String>> map = dtoList.stream().collect(Collectors.groupingBy(OverhaulFlawAddDto::getStationCode,
                Collectors.mapping(OverhaulFlawAddDto::getProcessLibId, Collectors.toList())));
        dtoList.forEach(i -> {
            if (CommonStringUtils.isNotEmpty(i.getStationId())) {
                stationSet.add(stationBiz.queryById(i.getStationId()));
            }
        });
        if (CollUtil.isEmpty(stationSet)) {
            return;
        }
        Deque<Station> a = null;
        String kpQualityStationBackRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_BACK + l.getCarrierCode();
        // 返修中的返修情况
        if (RedisUtils.isExistsObject(kpQualityStationBackRedis)) {
            log.info("返修中的返修放入数据, 衣架号: {}", l.getCarrierCode());
            Map<String, Object> repairMap = RedisUtils.getCacheObject(kpQualityStationBackRedis);
            String stationId = (String) repairMap.get("firstStationId");
            log.info("返修中的返修放入数据, 初始站位id: {}", stationId);
            a = new ArrayDeque<>();
            if (CommonStringUtils.isNotEmpty(stationId)) {
                a.push(stationBiz.queryById(stationId));
            }
        } else {
            a = RedisUtils.getCacheObject(redisKey);
        }
        Deque<Station> finalA = a;
        stationSet.forEach(finalA::push);
        log.info("返修衣架放入的站位信息, 衣架号: {}, 站位信息: {}", l.getCarrierCode(), finalA);

        // 排除重复返修站位数据(如果返修中的工序站位正好和打kp站位一致,会导致重复进站)
        Set<String> positions = new HashSet<>();
        Deque<Station> duplicateFinalA = new ArrayDeque<>();
        for (Station station : finalA) {
            if (positions.add(station.getStationCode())) {
                duplicateFinalA.add(station);
            }
        }
        finalA = duplicateFinalA;
        log.info("去重后返修衣架放入的站位信息, 衣架号: {}, 站位信息: {}", l.getCarrierCode(), finalA);

        // 把这些站位放到redis 里
        RedisUtils.setCacheObject(redisKey, finalA, Duration.ofDays(20));
        // 放入 检修id, 返修完成后用来更新检修数据状态
        String stationOverhaulRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_OVERHAUL + l.getCarrierCode();
        RedisUtils.setCacheObject(stationOverhaulRedis, l.getId(), Duration.ofDays(20));
        // 放入 检修子表信息
        String stationOverhaulFlawRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_OVERHAUL_FLAW + l.getCarrierCode();
        RedisUtils.setCacheObject(stationOverhaulFlawRedis, map, Duration.ofDays(20));
        // 二次返修的数据使用, 删除之前放入的数据
        RedisUtils.deleteObject(kpQualityStationBackRedis);
    }

    /**
     * 通知前端平板返回检修衣架信息
     *
     * @param carrierCode 衣架编号
     * @param stationId   站位ID
     * @return
     */
    @Override
    public Boolean noticeAllowOverhaul(String carrierCode, String stationId) {
        // 1.根据吊挂站位ID查询对应站位信息
        Station station = stationBiz.queryById(stationId);

        // 站位信息不存在直接返回
        if (!Optional.ofNullable(station).isPresent()) {
            return Boolean.FALSE;
        }

        // 2.根据衣架号查询对应衣架列表信息
        HangerCarrierQueryDto queryCarrierDto = HangerCarrierQueryDto.builder()
                .eqCode(carrierCode)
                .build();

        Carrier carrier = carrierBiz.queryByModel(queryCarrierDto);

        // 衣架信息不存在直接返回
        if (!Optional.ofNullable(carrier).isPresent()) {
            return Boolean.FALSE;
        }

        // 3.发送MQTT消息返回前端对应衣架号(设备MAC地址作为主题内容)
        MqttPublishVo mqttPublishVo = MqttPublishVo.builder()
                .val(carrierCode)
                .st(MqttPublishType.PUB_CARRIER.getCode())
                .build();
        if (CommonStringUtils.isEmpty(station.getDeviceExternalCode())) {
            log.info("站位没有设备信息, stationCode:{}", station.getStationCode());
            return Boolean.FALSE;
        }
        // 发送MQTT消息
        return mqttService.publishMessage(station.getDeviceExternalCode(), JsonUtils.toJsonString(mqttPublishVo));
    }

    /**
     * 根据衣架号查询单件流所做的工序信息
     *
     * @param queryVo 检修衣架号对应工序VO
     * @return 衣架号对应单件流工序信息
     */
    @Override
    public OverhaulSingleFlowGetVo getOverhaulSingleFlowGetVo(OverhaulQueryProcessVo queryVo) {
        // 1.根据衣架号查询对应衣架列表信息
        HangerCarrierQueryDto queryCarrierDto = HangerCarrierQueryDto.builder()
                .eqCode(queryVo.getCarrierCode())
                .build();
        Carrier carrier = carrierBiz.queryByModel(queryCarrierDto);

        // 衣架信息不存在直接返回
        if (Optional.ofNullable(carrier).isEmpty()) {
            throw new ServiceException("检修衣架号信息不存在");
        }

        // 2.根据衣架当前对应的单件流ID查询单件流信息
        SingleFlow singleFlow = singleFlowBiz.queryById(carrier.getSingleFlowId());

        if (Optional.ofNullable(singleFlow).isEmpty()) {
            throw new ServiceException("衣架对应的单件流信息不存在");
        }

        // 3.查询吊挂流水表找出单件流所走的工序信息
        DoneLogQueryDto queryDoneLogDto = DoneLogQueryDto.builder()
                .singleFlowId(singleFlow.getId())
                .eqCarrierCode(carrier.getCode())
                .build();
        queryDoneLogDto.setSortColumn("+sortNum");
        List<DoneLog> doneLogList = doneLogBiz.queryList(queryDoneLogDto);

        // 4.封装当前检修返回数据
        OverhaulSingleFlowGetVo singleFlowGetVo = this.combSingleFlowProcess(doneLogList, singleFlow, queryVo);

        // 5.封装线外工序
        if (Objects.equals(queryVo.getOverhaulType(), OverhaulType.GROP.getCode())
                || Objects.equals(queryVo.getOverhaulType(), OverhaulType.MIDDLE.getCode())
                || Objects.equals(queryVo.getOverhaulType(), OverhaulType.FINAL.getCode())) {
            // 放入所有的线外工序
            this.combOutLieProcessAll(singleFlowGetVo, carrier, singleFlow, queryVo.getOverhaulType());
        } else if (Objects.equals(queryVo.getOverhaulType(), OverhaulType.REPAIR.getCode())) {
            // 放入标记过的线外工序
            this.combOutLieProcessRemark(singleFlowGetVo, carrier, singleFlow.getId());
        }

        return singleFlowGetVo;
    }

    private void combOutLieProcessRemark(OverhaulSingleFlowGetVo singleFlowGetVo, Carrier carrier, String singleFlowId) {
        Overhaul overhaul = overhaulBiz.queryByModel(OverhaulQueryDto.builder()
                .eqCarrierCode(carrier.getCode())
                .singleFlowId(singleFlowId)
                .overhaulTypeList(List.of(OverhaulType.GROP.getCode(), OverhaulType.MIDDLE.getCode()))
                .overhaulStatus(Boolean.FALSE)
                .finishStatus(OverhaulFinishStatus.NOT.getCode())
                .build());
        if (Objects.isNull(overhaul)) {
            return;
        }

        List<OverhaulFlaw> list = overhaulFlawService.queryList(OverhaulFlawQueryDto.builder()
                .overhaulId(overhaul.getId())
                .lineType(LineType.OUT_LINE.getCode())
                .finishStatus(Boolean.FALSE)
                .build());
        if (CollUtil.isEmpty(list)) {
            return;
        }

        Map<String, List<OverhaulFlaw>> map = list.stream().collect(Collectors.groupingBy(OverhaulFlaw::getProcessLibId));
        Map<String, String> processMap = list.stream().collect(Collectors.toMap(OverhaulFlaw::getProcessLibId, OverhaulFlaw::getProcessLibName, (k1, k2) -> k2));
        List<OutLineProcessGetVo> overhaulProcessGetVos = new ArrayList<>();
        map.forEach((k, v) -> {
            OutLineProcessGetVo vo = new OutLineProcessGetVo();
            vo.setProcessLibId(k);
            vo.setProcessLibName(processMap.get(k));
            vo.setOverhaulFlawList(OverhaulFlawMapper.INSTANCE.entityList2VoList(v));

            overhaulProcessGetVos.add(vo);
        });

        singleFlowGetVo.setOutLineProcessGetVos(overhaulProcessGetVos);
    }

    private void combOutLieProcessAll(OverhaulSingleFlowGetVo singleFlowGetVo, Carrier carrier, SingleFlow singleFlow, Integer overhaulType) {
        // 查询所有线外的工序
        RankProcessFlowQueryDto queryDto = RankProcessFlowQueryDto.builder()
                .articleNo(carrier.getArticleNo())
                .rankId(this.getRankId(carrier, singleFlow))
                .modelId(singleFlow.getModelId())
                .lineType(LineType.OUT_LINE.getCode().byteValue())
                .build();
        queryDto.setSortColumn("+sortNum");
        List<RankProcessFlow> rankProcessFlowList = rankProcessFlowBiz.queryList(queryDto);

        if (CollUtil.isNotEmpty(rankProcessFlowList)) {
            List<OutLineProcessGetVo> overhaulProcessGetVos = new ArrayList<>();
            // 循环处理单件流所走的工序信息
            for (RankProcessFlow dto : rankProcessFlowList) {
                OutLineProcessGetVo vo = new OutLineProcessGetVo();
                vo.setProcessLibId(dto.getProcessId());
                vo.setProcessLibName(dto.getProcessName());
                vo.setFinishStatus(Boolean.FALSE);

                overhaulProcessGetVos.add(vo);
            }

            // 查询单件流对应的检修信息
            OverhaulQueryDto overhaulQueryDto = OverhaulQueryDto.builder()
                    .overhaulType(overhaulType)
                    .eqSingleFlowId(singleFlowGetVo.getSingleFlowId())
                    .overhaulStatus(Boolean.FALSE)
                    .finishStatus(OverhaulFinishStatus.NOT.getCode())
                    .build();

            Overhaul overhaul = overhaulBiz.queryByModel(overhaulQueryDto);

            // 如果为空直接返回数据
            if (Optional.ofNullable(overhaul).isEmpty()) {
                singleFlowGetVo.setOutLineProcessGetVos(overhaulProcessGetVos);
                return;
            }

            // 根据检修主表ID查询检修工序信息
            OverhaulFlawQueryDto queryOverhaulFlawDto = OverhaulFlawQueryDto.builder()
                    .eqOverhaulId(overhaul.getId())
                    .lineType(LineType.IN_LINE.getCode())
                    .finishStatus(Boolean.FALSE)
                    .build();

            List<OverhaulFlaw> overhaulFlawList = overhaulFlawBiz.queryList(queryOverhaulFlawDto);

            if (CollUtil.isEmpty(overhaulFlawList)) {
                singleFlowGetVo.setOutLineProcessGetVos(overhaulProcessGetVos);
                return;
            }

            // 匹配检修前端显示颜色标记(后期优化逻辑)
            for (OutLineProcessGetVo outLineProcessGetVo : overhaulProcessGetVos) {
                for (OverhaulFlaw overhaulFlaw : overhaulFlawList) {
                    if (Objects.equals(outLineProcessGetVo.getProcessLibId(), overhaulFlaw.getProcessLibId())) {
                        outLineProcessGetVo.setFinishStatus(Boolean.TRUE);
                    }
                }
            }

            singleFlowGetVo.setOutLineProcessGetVos(overhaulProcessGetVos);
        }
    }

    /**
     * 获取人机排位id
     *
     * @param r
     * @return
     */
    private String getRankId(Carrier r, SingleFlow singleFlow) {
        if (CommonStringUtils.isNotEmpty(r.getRankId())) {
            return r.getRankId();
        }
        //人机排位信息
        String rankRedisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_RANK + r.getCode();
        Rank rank = RedisUtils.getCacheObject(rankRedisKey);
        if (Objects.isNull(rank)) {
            // 查询当前货号是否已排人机
            RankQueryDto queryRankDto = RankQueryDto.builder()
                    .eqArticleNo(singleFlow.getArticleNo())
                    .eqLineId(singleFlow.getLineId())
                    .modelId(singleFlow.getModelId())
                    .build();
            rank = rankBiz.queryByModel(queryRankDto);
            if (Objects.isNull(rank)) {
                throw new ServiceException(singleFlow.getArticleNo() + "货号未排人机,请联系相关人员");
            }
        }
        return rank.getId();
    }

    /**
     * 返修工序完成后更新检修状态
     *
     * @param overhaulFlawIds 检修项ID集合
     * @return
     */
    @Override
    public Boolean updateOverhaulStatus(List<String> overhaulFlawIds) {
        log.info("更新检修状态#updateOverhaulStatus#overhaulFlawIds:{}", JsonUtils.toJsonString(overhaulFlawIds));

        // 1.检修项为空直接返回
        if (CollUtil.isEmpty(overhaulFlawIds)) {
            log.info("更新检修状态#updateOverhaulStatus#overhaulFlawIds:集合ID为空");
            return Boolean.FALSE;
        }

        // 2.根据id集合查询对应的质检项数据
        OverhaulFlawQueryDto queryOverhaulFlawDto = OverhaulFlawQueryDto.builder()
                .idList(overhaulFlawIds)
                .build();

        List<OverhaulFlaw> viewDtoList = overhaulFlawService.queryList(queryOverhaulFlawDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            log.info("更新检修状态#updateOverhaulStatus#overhaulFlawIds:集合ID为空");
            return Boolean.FALSE;
        }

        // 2.根据检修项循环更新状态
        for (OverhaulFlaw overhaulFlaw : viewDtoList) {
            overhaulFlaw.setFinishStatus(Boolean.TRUE);
            overhaulFlawService.updateById(overhaulFlaw);
        }

        // 3.根据检修ID查询对应的检修项是否全部完成(全部完成后更新检修状态)
        String overhaulId = viewDtoList.get(0).getOverhaulId();

        OverhaulFlawQueryDto overhaulFlawDto = OverhaulFlawQueryDto.builder()
                .overhaulId(overhaulId)
                .finishStatus(Boolean.FALSE)
                .build();

        List<OverhaulFlaw> overhaulFlawList = overhaulFlawService.queryList(overhaulFlawDto);

        // 如果不为空说明没有检修完成,不更新检修表状态
        if (CollUtil.isNotEmpty(overhaulFlawList)) {
            return Boolean.TRUE;
        }

        // 4.更新检修表状态根据ID
        Overhaul overhaul = Overhaul.builder().id(overhaulId).finishStatus(OverhaulFinishStatus.YES.getCode()).build();

        // 返回状态变更结果
        return overhaulBiz.updateById(overhaul);
    }

    /**
     * 吊挂检修统计
     *
     * @param queryVo 吊挂检修统计VO
     * @return 吊挂检修统计
     */
    @Override
    public OverhaulCountGetVo getCountBystationId(OverhaulCountQueryVo queryVo) {
        // 1.如果站位ID为空根据mac地址反查绑定站位ID
        if (StrUtil.isBlank(queryVo.getStationId())) {
            DeviceSubscribe deviceSubscribe = deviceSubscribeBiz.queryByModel(DeviceSubscribeQueryDto.builder()
                    .deviceMac(queryVo.getDeviceExternalCode()).build());

            if (deviceSubscribe != null && Optional.ofNullable(deviceSubscribe).isPresent()) {
                queryVo.setStationId(deviceSubscribe.getStationId());
            }
        }

        // 根据站位ID查询站位信息
        Station station = stationBiz.queryById(queryVo.getStationId());
        if (Objects.isNull(station)) {
            throw new ServiceException("不存在的站位");
        }

        OverhaulCountGetVo overhaulCountGetVo = new OverhaulCountGetVo();
        overhaulCountGetVo.setStationStatusName(station.getStationStatusName());

        // 2.吊挂检修合格数
        Integer overhaulQualifiedNum = yieldDayService.sumYieldDayByDateStation(LocalDate.now(),
                LocalDate.now(), queryVo.getStationId());
        overhaulCountGetVo.setOverhaulQualifiedNum(overhaulQualifiedNum);

        // 3.根据当前站位ID查询统计(默认当天)
        OverhaulQueryDto queryOverhaulDto = OverhaulQueryDto.builder()
                .eqStationId(queryVo.getStationId())
                .overhaulType(queryVo.getOverhaulType())
                .startCreateTime(LocalDateTimeUtil.getDayStart(LocalDateTime.now()))
                .endCreateTime(LocalDateTimeUtil.getDayEnd(LocalDateTime.now()))
                .build();

        List<Overhaul> overhaulList = overhaulBiz.queryList(queryOverhaulDto);

        // 根据类型封装目标产量
        if (Objects.equals(OverhaulType.GROP, queryVo.getOverhaulType())
                || Objects.equals(OverhaulType.FINAL.getCode(), queryVo.getOverhaulType())) {
            overhaulCountGetVo.setObjectiveNum(500);
        } else {
            overhaulCountGetVo.setObjectiveNum(0);
        }

        if (CollUtil.isEmpty(overhaulList)) {
            overhaulCountGetVo.setOverhaulFlawNum(0);
            overhaulCountGetVo.setOverhaulQualifiedRate("100%");
            overhaulCountGetVo.setFinishNum(overhaulQualifiedNum);

            return overhaulCountGetVo;
        }

        // 4.统计组装数据内容(去除重复返修多条情况)
        List<Overhaul> overhaulFlawNumList = overhaulList.stream().collect(Collectors.toMap(Overhaul::getSingleFlowId,
                        overhaul -> overhaul, (oldValue, newValue) -> oldValue)).values().stream()
                .collect(Collectors.toList());

        // 吊挂检修疵点数
        Integer flawNum = overhaulFlawNumList.size();
        overhaulCountGetVo.setOverhaulFlawNum(flawNum);

        // 已完成总数(合格数+返修数)
        Integer finisNum = overhaulQualifiedNum + flawNum;
        overhaulCountGetVo.setFinishNum(finisNum);

        // 吊挂检修合格率
        double overhaulRate = Math.round((double) overhaulQualifiedNum * 100 / finisNum);
        overhaulCountGetVo.setOverhaulQualifiedRate(overhaulRate + "%");

        // 查询当前站位衣架数量
        overhaulCountGetVo.setCurrentVolume(station.getCurrentVolume());
        overhaulCountGetVo.setOnTrackVolume(station.getOnTrackVolume());
        overhaulCountGetVo.setOnTransitVolume(station.getOnTransitVolume());

        // 3.返回统计数据结果
        return overhaulCountGetVo;
    }

    /**
     * 衣架去返修站
     *
     * @param carrierCode
     * @param overhaulType
     * @param stationId
     * @return
     */
    private Boolean backRepair(String carrierCode, Integer overhaulType, String stationId) {
        Carrier carrier = carrierBiz.queryByModel(HangerCarrierQueryDto.builder().eqCode(carrierCode).build());
        if (Objects.isNull(carrier)) {
            throw new ServiceException("不存在的衣架编码!");
        }

        // 1.吊挂站位ID查询对应站位信息
        Station station = stationBiz.queryById(stationId);
        // 站位信息不存在
        if (Objects.isNull(station)) {
            throw new ServiceException("衣架去返修站-检修选择的站位信息不存在");
        }

        // 2.根据衣架当前对应的单件流ID查询单件流信息
        SingleFlow singleFlow = singleFlowBiz.queryById(carrier.getSingleFlowId());
        if (Objects.isNull(singleFlow)) {
            throw new ServiceException("衣架对应的单件流信息不存在");
        }

        //人机排位信息
        String rankId = this.getRankId(carrier, singleFlow);
        Rank rank = rankBiz.queryById(rankId);
        if (Objects.isNull(rank)) {
            log.error("该衣架没有人机排位信息: carrier:{}", carrier);
            throw new ServiceException("该衣架没有人机排位信息");
        }

        // 查询对应产线信息
        Line line = lineBiz.queryById(rank.getLineId());

        // 查询返修站信息
        Station wxStation = stationBiz.queryByModel(HangerStationQueryDto.builder()
                .lineId(line.getId())
                .eqstationTypeCode(StationType.WEI_XIU.getCode())
                .build()
        );

        if (Objects.isNull(wxStation)) {
            log.error("该产线不存在返修站位, 请联系管理员, line:{}", line);
            throw new ServiceException("该产线不存在返修站位, 请联系管理员");
        }

        if (Objects.equals(overhaulType, OverhaulType.GROP.getCode())) {
            // 使用 先进后出的队列 记录当前衣架将要去哪些站位
            Deque<Station> a = new ArrayDeque<>();
            // 兼容场景：总检打返修到组检,组检完成后到总检。
            String finalRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_FINAL_CHECK + carrier.getCode();
            if (RedisUtils.isExistsObject(finalRedis)) {
                Deque<Station> finalDeque = RedisUtils.getCacheObject(finalRedis);
                if (Optional.ofNullable(finalDeque.getLast()).isPresent()) {
                    a.push(finalDeque.getLast());
                }
                RedisUtils.deleteObject(finalRedis);
            }

            a.push(station);
            a.push(wxStation);
            // 把需要返修的站位 放到redis中
            String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_GROUP_CHECK + carrier.getCode();
            RedisUtils.setCacheObject(redisKey, a, Duration.ofDays(20));
        } else if (Objects.equals(overhaulType, OverhaulType.FINAL.getCode())) {
            // 使用 先进后出的队列 记录当前衣架将要去哪些站位
            Deque<Station> a = new ArrayDeque<>();
            a.push(station);

            // 总检打到返修站,线下返修完成后先去组检再去总检
            Station groupStation = stationBiz.queryByModel(HangerStationQueryDto.builder()
                    .lineId(line.getId()).eqstationTypeCode(StationType.QC.getCode()).build());

            a.push(groupStation);
            a.push(wxStation);

            // 把需要返修的站位 放到redis中
            String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_FINAL_CHECK + carrier.getCode();
            RedisUtils.setCacheObject(redisKey, a, Duration.ofDays(20));
        } else if (Objects.equals(overhaulType, OverhaulType.MIDDLE.getCode())) {
            // 使用 先进后出的队列 记录当前衣架将要去哪些站位
            Deque<Station> a = new ArrayDeque<>();
            a.push(station);
            a.push(wxStation);
            // 把需要返修的站位 放到redis中
            String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_MIDDLE_CHECK + carrier.getCode();
            RedisUtils.setCacheObject(redisKey, a, Duration.ofDays(20));
        } else {
            throw new ServiceException("不存在的检修类型");
        }
        // 如果是返修的就不能更改目的站
        String changeDestinationFlagRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.CARRIER_CHANGE_DESTINATION_FLAG + carrier.getCode();
        RedisUtils.deleteObject(changeDestinationFlagRedis);
        return Boolean.TRUE;
    }

    @Override
    public Boolean doneOutLineProcess(String code) {
        // 1.根据衣架号查询对应衣架列表信息
        HangerCarrierQueryDto queryCarrierDto = HangerCarrierQueryDto.builder().eqCode(code).build();

        Carrier carrier = carrierBiz.queryByModel(queryCarrierDto);
        // 衣架信息不存在直接返回
        if (!Optional.ofNullable(carrier).isPresent()) {
            throw new ServiceException("检修衣架号信息不存在");
        }

        // 2.根据衣架当前对应的单件流ID查询单件流信息
        SingleFlow singleFlow = singleFlowBiz.queryById(carrier.getSingleFlowId());
        if (!Optional.ofNullable(singleFlow).isPresent()) {
            throw new ServiceException("衣架对应的单件流信息不存在");
        }

        Overhaul overhaul = overhaulBiz.queryByModel(OverhaulQueryDto.builder()
                .eqCarrierCode(carrier.getCode())
                .singleFlowId(singleFlow.getId())
                .lineType(LineType.OUT_LINE.getCode())
                .overhaulStatus(Boolean.FALSE)
                .finishStatus(OverhaulFinishStatus.NOT.getCode())
                .build());
        if (Objects.isNull(overhaul)) {
            return Boolean.FALSE;
        }
        List<OverhaulFlaw> list = overhaulFlawService.queryList(OverhaulFlawQueryDto.builder()
                .overhaulId(overhaul.getId())
                .lineType(LineType.OUT_LINE.getCode())
                .finishStatus(Boolean.FALSE)
                .build());
        if (CollUtil.isEmpty(list)) {
            return Boolean.FALSE;
        }
        if (overhaulFlawBiz.updateByIdList(list.stream().map(OverhaulFlaw::getId).collect(Collectors.toList()))) {
            overhaul.setFinishStatus(OverhaulFinishStatus.YES.getCode());
            overhaul.setUpdateTime(LocalDateTime.now());
            return overhaulBiz.updateById(overhaul);
        }
        return Boolean.FALSE;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean backRepairNew(OverhaulCombPostVo postVo) {
        // 只有线外工序不为空才会新增检修表
        if (CollUtil.isNotEmpty(postVo.getOverhaulFlawCombPostVos())) {
            if (!this.addAndUpdate(postVo)) {
                return Boolean.FALSE;
            }
        }

        // 如果站位ID为空根据mac地址反查绑定站位ID
        if (StrUtil.isBlank(postVo.getStationId())) {
            DeviceSubscribe deviceSubscribe = deviceSubscribeBiz.queryByModel(DeviceSubscribeQueryDto.builder()
                    .deviceMac(postVo.getDeviceExternalCode()).build());

            if (deviceSubscribe != null && Optional.ofNullable(deviceSubscribe).isPresent()) {
                postVo.setStationId(deviceSubscribe.getStationId());
            }
        }

        return this.backRepair(postVo.getCarrierCode(), postVo.getOverhaulType(), postVo.getStationId());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void doneBackRepair(String overhaulId) {
        Overhaul overhaul = overhaulBiz.queryById(overhaulId);
        if (Objects.isNull(overhaul)) {
            return;
        }
        overhaul.setFinishStatus(OverhaulFinishStatus.YES.getCode());
        overhaul.setUpdateTime(LocalDateTime.now());
        overhaulBiz.updateById(overhaul);

        List<OverhaulFlaw> list = overhaulFlawService.queryList(OverhaulFlawQueryDto.builder()
                .overhaulId(overhaul.getId())
                .lineType(LineType.IN_LINE.getCode())
                .finishStatus(Boolean.FALSE)
                .build());
        if (CollUtil.isNotEmpty(list)) {
            overhaulFlawBiz.updateByIdList(list.stream().map(OverhaulFlaw::getId).collect(Collectors.toList()));
        }
    }

    @Override
    public void doneProcessId(String overhaulId, List<String> processIdList) {
        if (CommonStringUtils.isNotEmpty(overhaulId) && CollUtil.isNotEmpty(processIdList)) {
            log.info("出站更新质检子表的工序信息, 检修id: {}, 工序id: {}", overhaulId, processIdList);
            List<OverhaulFlaw> list = overhaulFlawService.queryList(OverhaulFlawQueryDto.builder()
                    .overhaulId(overhaulId)
                    .lineType(LineType.IN_LINE.getCode())
                    .processLibIdList(processIdList)
                    .finishStatus(Boolean.FALSE)
                    .build());
            if (CollUtil.isNotEmpty(list)) {
                overhaulFlawBiz.updateByIdList(list.stream().map(OverhaulFlaw::getId).collect(Collectors.toList()));
            }
        }
    }

    @Override
    public OverhaulRepairInRepairGetVo repairInRepair(String carrierCode) {
        // 1.根据衣架号查询对应衣架列表信息
        HangerCarrierQueryDto queryCarrierDto = HangerCarrierQueryDto.builder().eqCode(carrierCode).build();
        Carrier carrier = carrierBiz.queryByModel(queryCarrierDto);

        // 衣架信息不存在直接返回
        if (Objects.nonNull(carrier)) {
            throw new ServiceException("检修衣架号信息不存在");
        }

        // 查询是否有kP返修信息
        String kpQualityStationBackRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.INA_CARRIER_KP_QUALITY_STATION_BACK + carrier.getCode();
        if (!RedisUtils.isExistsObject(kpQualityStationBackRedis)) {
            return null;
        }
        Map<String, Object> map = RedisUtils.getCacheObject(kpQualityStationBackRedis);
        OverhaulRepairInRepairGetVo vo = new OverhaulRepairInRepairGetVo();
        vo.setCarrierCode(carrierCode);
        vo.setStationCode(map.get("stationCode").toString());
        vo.setProcessLibName(map.get("processLibName").toString());
        String overhaulId = map.get("overhaulId").toString();

        // 查询正在返修中的工序
        OverhaulFlawQueryDto flawQueryDto = OverhaulFlawQueryDto.builder().eqOverhaulId(overhaulId)
                .build();
        flawQueryDto.setSortColumn("+sortNum");
        List<OverhaulFlaw> flawList = overhaulFlawBiz.queryList(flawQueryDto);
        if (CollUtil.isEmpty(flawList)) {
            return null;
        }

        // 组合返修中的返修工序
        List<OverhaulProcessGetVo> doneOverhaulProcessGetVos = new ArrayList<>();
        List<OverhaulProcessGetVo> willDoOverhaulProcessGetVos = new ArrayList<>();
        for (OverhaulFlaw flaw : flawList) {
            OverhaulProcessGetVo processGetVo = new OverhaulProcessGetVo();
            processGetVo.setProcessLibId(flaw.getProcessLibId());
            processGetVo.setProcessLibName(flaw.getProcessLibName());
            processGetVo.setFinishStatus(Boolean.FALSE);
            processGetVo.setStationCode(flaw.getStationCode());
            processGetVo.setFlawId(flaw.getFlawId());
            processGetVo.setLineType(flaw.getLineType());
            if (Objects.equals(flaw.getFinishStatus(), Boolean.FALSE)) {
                willDoOverhaulProcessGetVos.add(processGetVo);
            } else {
                doneOverhaulProcessGetVos.add(processGetVo);
            }
        }
        vo.setDoneOverhaulProcessGetVos(doneOverhaulProcessGetVos);
        vo.setWillDoOverhaulProcessGetVos(willDoOverhaulProcessGetVos);

        return vo;
    }

    @Override
    public List<OverhaulFlaw> getBackRepairList(OverhaulQueryProcessVo queryVo) {
        // 1.根据衣架号查询对应衣架列表信息
        HangerCarrierQueryDto queryCarrierDto = HangerCarrierQueryDto.builder()
                .eqCode(queryVo.getCarrierCode())
                .build();
        Carrier carrier = carrierBiz.queryByModel(queryCarrierDto);
        // 衣架信息不存在直接返回
        if (!Optional.ofNullable(carrier).isPresent()) {
            throw new ServiceException("检修衣架号信息不存在");
        }

        // 2.根据衣架当前对应的单件流ID查询单件流信息
        SingleFlow singleFlow = singleFlowBiz.queryById(carrier.getSingleFlowId());
        if (!Optional.ofNullable(singleFlow).isPresent()) {
            throw new ServiceException("衣架对应的单件流信息不存在");
        }
        // 查询单件流对应的检修信息
        OverhaulQueryDto queryDto = OverhaulQueryDto.builder()
                //       .overhaulType(overhaulType)
                .eqCarrierCode(queryVo.getCarrierCode())
                .eqSingleFlowId(singleFlow.getId())
                .overhaulStatus(Boolean.FALSE)
                .finishStatus(OverhaulFinishStatus.YES.getCode())
                .build();

        Overhaul overhaul = overhaulBiz.queryByModel(queryDto);
        if (Objects.isNull(overhaul)) {
            return null;
        }

        // 根据检修主表ID查询检修工序信息
        OverhaulFlawQueryDto queryOverhaulFlawDto = OverhaulFlawQueryDto.builder()
                .eqOverhaulId(overhaul.getId())
                .lineType(LineType.IN_LINE.getCode())
                .finishStatus(Boolean.TRUE)
                .build();
        List<OverhaulFlaw> overhaulFlawList = overhaulFlawBiz.queryList(queryOverhaulFlawDto);
        if (CollUtil.isEmpty(overhaulFlawList)) {
            return null;
        }
        return overhaulFlawList;
    }

    /**
     * 吊挂检修统计合格明细汇总(组检/终检)
     *
     * @param queryVo 吊挂检修统计VO
     * @return 吊挂检修统计明细汇总
     */
    @Override
    public List<OverhaulSumDetailsGetVo> queryOverhaulSumDetails(OverhaulCountQueryVo queryVo) {
        List<OverhaulSumDetailsGetVo> overhaulSumDetailsGetVos = new ArrayList<>();
        String lineId = null;
        String stationId = null;

        // 1.如果站位ID为空根据mac地址反查绑定站位ID
        if (StrUtil.isNotBlank(queryVo.getStationId())) {
            Station station = stationBiz.queryById(queryVo.getStationId());
            if (station != null && Optional.ofNullable(station).isPresent()) {
                lineId = station.getLineId();
                stationId = station.getId();
            }
        } else {
            DeviceSubscribe deviceSubscribe = deviceSubscribeBiz.queryByModel(DeviceSubscribeQueryDto.builder()
                    .deviceMac(queryVo.getDeviceExternalCode()).build());

            if (deviceSubscribe != null && Optional.ofNullable(deviceSubscribe).isPresent()) {
                lineId = deviceSubscribe.getLineId();
                stationId = deviceSubscribe.getStationId();
            }
        }

        if (StringUtil.isBlank(lineId)) {
            return overhaulSumDetailsGetVos;
        }

        // 根据不同返修类型查询不同工序代码(返修默认组检,因为返修不报工)
        String processLibCode = "J01";
        if (Objects.equals(queryVo.getOverhaulType(), OverhaulType.FINAL.getCode())) {
            processLibCode = "J02";
        } else if (Objects.equals(queryVo.getOverhaulType(), OverhaulType.MIDDLE.getCode())) {
            processLibCode = "Z01";
        }

        // 因为总检没有人机线体绑定概念,所以统计按站位统计;组检|返修|中查按线体统计
        YieldDayQueryDto yieldDayQueryDto = null;
        if (Objects.equals(queryVo.getOverhaulType(), OverhaulType.FINAL.getCode())) {
            yieldDayQueryDto = YieldDayQueryDto.builder()
                    .stationId(stationId)
                    .eqProcessLibCode(processLibCode)
                    .startDayDate(LocalDate.now())
                    .endDayDate(LocalDate.now())
                    .build();
        } else {
            yieldDayQueryDto = YieldDayQueryDto.builder()
                    .rankLineId(lineId)
                    .eqProcessLibCode(processLibCode)
                    .startDayDate(LocalDate.now())
                    .endDayDate(LocalDate.now())
                    .build();
        }

        // 2.根据维修类型查询不同数据内容
        List<YieldDay> yieldDayList = yieldDayService.queryList(yieldDayQueryDto);
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }

        // 2.初始化前端返回数据结构
        for (YieldDay yieldDay : yieldDayList) {
            OverhaulSumDetailsGetVo overhaulSumDetailsGetVo = OverhaulSumDetailsGetVo.builder()
                    .modelCode(yieldDay.getModelCode())
                    .articleNo(yieldDay.getArticleNo())
                    .color(yieldDay.getColor())
                    .measures(yieldDay.getMeasures())
                    .number(yieldDay.getDayNum())
                    .build();

            overhaulSumDetailsGetVos.add(overhaulSumDetailsGetVo);
        }

        // 按尺码分组,总件数数量累加
        overhaulSumDetailsGetVos = overhaulSumDetailsGetVos.stream().collect(Collectors.groupingBy(OverhaulSumDetailsGetVo::getMeasures))
                .entrySet().stream().map(entry -> {
                    String measures = entry.getKey();
                    int totalNumber = entry.getValue().stream().mapToInt(OverhaulSumDetailsGetVo::getNumber).sum();
                    return OverhaulSumDetailsGetVo.builder()
                            .modelCode(entry.getValue().get(0).getModelCode())
                            .articleNo(entry.getValue().get(0).getArticleNo())
                            .color(entry.getValue().get(0).getColor())
                            .measures(measures)
                            .number(totalNumber)
                            .build();
                }).collect(Collectors.toList());

        // 返回处理结果
        return overhaulSumDetailsGetVos;
    }

    /**
     * Pc端 查看检修记录列表 （分页)
     *
     * @param queryOverhaulDto
     * @return
     */
    @Override
    public PageInfo<OverhaulViewDto> queryOverhaulPage(OverhaulQueryDto queryOverhaulDto) {

        if (queryOverhaulDto.getIndex() == null && queryOverhaulDto.getSize() == null) {
            queryOverhaulDto.setIndex(1);
            queryOverhaulDto.setSize(20);
        }

        PageInfo<OverhaulViewDto> overhaulViewDtoPageInfo = overhaulBiz.queryByOverhaulFlowPage(queryOverhaulDto);

        if (Objects.isNull(overhaulViewDtoPageInfo)) {
            return null;
        }

        Map<String, String> lineNameMap = lineBiz.queryList(new HangerLineQueryDto()).stream().collect(Collectors.toMap(line -> line.getId(), line -> line.getLineName()));

        for (OverhaulViewDto overhaulViewDto : overhaulViewDtoPageInfo.getList()) {
            overhaulViewDto.setOverhaulTypeName(OverhaulType.getNameByCode(overhaulViewDto.getOverhaulType()));
            overhaulViewDto.setFinishStatusName(OverhaulStatus.getNameByCode(overhaulViewDto.getFinishStatus()));
            overhaulViewDto.setLineName(lineNameMap.get(overhaulViewDto.getLineId()));
            overhaulViewDto.setLineTypeName(OverhaulLineType.getNameByCode(overhaulViewDto.getLineType()));
        }

        return overhaulViewDtoPageInfo;
    }

    /**
     * 检修记录导出
     *
     * @param queryVo2Dto
     * @param response
     */
    @Override
    public void export(OverhaulQueryDto queryVo2Dto, HttpServletResponse response) {

        if (queryVo2Dto.getIndex() == null && queryVo2Dto.getSize() == null) {
            queryVo2Dto.setIndex(1);
            queryVo2Dto.setSize(20);
        }

        PageInfo<OverhaulViewDto> overhaulViewDtoPageInfo = overhaulBiz.queryByOverhaulFlowPage(queryVo2Dto);
        if (Objects.isNull(overhaulViewDtoPageInfo)) {
            throw new CheckedException("无数据导出");
        }

        Map<String, String> lineNameMap = lineBiz
                .queryList(new HangerLineQueryDto())
                .stream()
                .collect(Collectors.toMap(line -> line.getId(), line -> line.getLineName()));

        List<OverhaulExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (OverhaulViewDto overhaulViewDto : overhaulViewDtoPageInfo.getList()) {

            OverhaulExportVo overhaulExportVo = OverhaulExportVo
                    .builder()
                    .carrierCode(overhaulViewDto.getCarrierCode())
                    .overhaulTypeName(OverhaulType.getNameByCode(overhaulViewDto.getOverhaulType()))
                    .articleNo(overhaulViewDto.getArticleNo())
                    .color(overhaulViewDto.getColor())
                    .measures(overhaulViewDto.getMeasures())
                    .modelCode(overhaulViewDto.getModelCode())
                    .overhaulTypeName(OverhaulType.getNameByCode(overhaulViewDto.getOverhaulType()))
                    .finishStatusName(OverhaulStatus.getNameByCode(overhaulViewDto.getFinishStatus()))
                    .lineName(lineNameMap.get(overhaulViewDto.getLineId()))
                    .lineTypeName(OverhaulLineType.getNameByCode(overhaulViewDto.getLineType()))
                    .stationName(overhaulViewDto.getStationName())
                    .createName(overhaulViewDto.getCreateName())
                    .createTime(overhaulViewDto.getCreateTime())
                    .build();

            list.add(overhaulExportVo);

        }

        //导出数据
        ExcelUtil.exportExcel(list, "检修记录导出", OverhaulExportVo.class, response);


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
     * 组装单件流所做的工序信息
     *
     * @param singleFlow  单件流
     * @param doneLogList 吊挂流水记录
     * @return
     */
    private OverhaulSingleFlowGetVo combSingleFlowProcess(List<DoneLog> doneLogList, SingleFlow singleFlow, OverhaulQueryProcessVo queryVo) {
        OverhaulSingleFlowGetVo overhaulSingleFlowGetVo = new OverhaulSingleFlowGetVo();

        // 封装款色码使用单件流信息(防止吊挂流水表信息为空的情况)
        overhaulSingleFlowGetVo.setSingleFlowId(singleFlow.getId());
        overhaulSingleFlowGetVo.setSingleFlowCode(singleFlow.getSingleFlowCode());
        overhaulSingleFlowGetVo.setModelCode(singleFlow.getModelCode());
        overhaulSingleFlowGetVo.setStyleClassifyName(singleFlow.getStyleClassifyName());
        overhaulSingleFlowGetVo.setArticleNo(singleFlow.getArticleNo());
        overhaulSingleFlowGetVo.setMeasures(singleFlow.getMeasures());
        overhaulSingleFlowGetVo.setColor(singleFlow.getColor());
        overhaulSingleFlowGetVo.setCarrierCode(singleFlow.getCarrierCode());

        // 根据吊挂流水信息封装工序信息
        if (CollUtil.isEmpty(doneLogList)) {
            return overhaulSingleFlowGetVo;
        }

        List<OverhaulProcessGetVo> overhaulProcessGetVos = new ArrayList<>();

        // 循环处理单件流所走的工序信息
        for (DoneLog doneLog : doneLogList) {
            OverhaulProcessGetVo overhaulProcessGetVo = new OverhaulProcessGetVo();
            overhaulProcessGetVo.setProcessLibId(doneLog.getProcessLibId());
            overhaulProcessGetVo.setProcessLibCode(doneLog.getProcessLibCode());
            overhaulProcessGetVo.setProcessLibName(doneLog.getProcessLibName());
            // 初始化默认值为未完成
            overhaulProcessGetVo.setFinishStatus(Boolean.FALSE);

            overhaulProcessGetVos.add(overhaulProcessGetVo);
        }

        // 查询单件流对应的检修信息
        OverhaulQueryDto queryDto = OverhaulQueryDto.builder()
                //       .overhaulType(overhaulType)
                .eqCarrierCode(queryVo.getCarrierCode())
                .eqSingleFlowId(singleFlow.getId())
                .overhaulStatus(Boolean.FALSE)
                .finishStatus(OverhaulFinishStatus.YES.getCode())
                .build();

        Overhaul overhaul = overhaulBiz.queryByModel(queryDto);

        // 如果为空直接返回数据
        if (Optional.ofNullable(overhaul).isEmpty()) {
            // 赋值所走工序集合
            overhaulSingleFlowGetVo.setOverhaulProcessGetVos(overhaulProcessGetVos);

            // 返回组装数据
            return overhaulSingleFlowGetVo;
        }

        // 根据检修主表ID查询检修工序信息
        OverhaulFlawQueryDto queryOverhaulFlawDto = OverhaulFlawQueryDto.builder()
                .eqOverhaulId(overhaul.getId())
                .lineType(LineType.IN_LINE.getCode())
                .finishStatus(Boolean.TRUE)
                .build();

        List<OverhaulFlaw> overhaulFlawList = overhaulFlawBiz.queryList(queryOverhaulFlawDto);

        if (CollUtil.isEmpty(overhaulFlawList)) {
            // 赋值所走工序集合
            overhaulSingleFlowGetVo.setOverhaulProcessGetVos(overhaulProcessGetVos);

            // 返回组装数据
            return overhaulSingleFlowGetVo;
        }
        // 匹配检修前端显示颜色标记
        List<String> doneProcessIdList = overhaulFlawList.stream().map(OverhaulFlaw::getProcessLibId).toList();
        overhaulProcessGetVos.forEach(i -> {
            if (doneProcessIdList.contains(i.getProcessLibId())) {
                i.setFinishStatus(Boolean.TRUE);
            }
        });

        // 赋值所走工序集合
        overhaulSingleFlowGetVo.setOverhaulProcessGetVos(overhaulProcessGetVos);

        // 返回组装数据
        return overhaulSingleFlowGetVo;
    }

    /**
     * 组装需要保存的检修数据
     *
     * @param singleFlow 单件流
     * @param station    站位
     * @param postVo     检修类型(1:组检|2:返修:3:终检)
     * @return
     */
    private OverhaulAddDto combAddOverhaul(SingleFlow singleFlow, Station station, OverhaulCombPostVo postVo, String rankLineId) {
        OverhaulAddDto overhaulAddDto = new OverhaulAddDto();

        overhaulAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
        overhaulAddDto.setSingleFlowId(singleFlow.getId());
        overhaulAddDto.setSingleFlowCode(singleFlow.getSingleFlowCode());
        overhaulAddDto.setCarrierCode(singleFlow.getCarrierCode());
        overhaulAddDto.setOverhaulType(postVo.getOverhaulType());
        overhaulAddDto.setOverhaulStatus(Boolean.FALSE);
        overhaulAddDto.setStationId(station.getId());
        overhaulAddDto.setStationCode(station.getStationCode());
        overhaulAddDto.setStationName(station.getStationName());
        overhaulAddDto.setFinishStatus(OverhaulFinishStatus.NOT.getCode());
        overhaulAddDto.setLineType(postVo.getLineType());
        overhaulAddDto.setLineId(rankLineId);
        // 默认检修次数为1
        overhaulAddDto.setOverhaulNum(1);
        overhaulAddDto.setModelCode(singleFlow.getModelCode());
        overhaulAddDto.setArticleNo(singleFlow.getArticleNo());
        overhaulAddDto.setMeasures(singleFlow.getMeasures());

        // 返回组装数据
        return overhaulAddDto;
    }
}
