package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.enums.hanger.MqttPublishType;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.enums.hanger.Status;
import com.cnatii.mom.common.hanger.dto.add.HangerSingleFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerCarrierModifyDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.HangerSingleFlowViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.hanger.api.MesApi;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.mapper.SingleFlowMapper;
import com.cnatii.mom.hanger.mqtt.service.MqttService;
import com.cnatii.mom.hanger.mqtt.vo.MqttPublishVo;
import com.cnatii.mom.hanger.service.CarrierLogService;
import com.cnatii.mom.hanger.service.CutPiecePutOnService;
import com.cnatii.mom.hanger.service.ReceiveLogService;
import com.cnatii.mom.hanger.service.YieldDayService;
import com.cnatii.mom.hanger.vo.input.CutPiecePutOnAutoBindVo;
import com.cnatii.mom.hanger.vo.input.CutPiecePutOnBindVo;
import com.cnatii.mom.hanger.vo.input.CutPiecePutOnQuerySumVo;
import com.cnatii.mom.hanger.vo.output.CutPiecePutOnCombGetVo;
import com.cnatii.mom.hanger.vo.output.CutPiecePutOnGetVo;
import com.cnatii.mom.hanger.vo.output.SingleFlowCombGetVo;
import com.cnatii.mom.hanger.vo.output.SingleFlowGetVo;
import com.cnatii.mom.hanger.vo.query.CutPiecePutOnQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * <p>
 * 吊挂裁片上架 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-11-21
 */
@Slf4j
@Service
public class CutPiecePutOnServiceImpl implements CutPiecePutOnService {
    @Resource
    private MesApi mesApi;

    @Resource
    private SingleFlowBiz singleFlowBiz;

    @Resource
    private CarrierBiz carrierBiz;

    @Resource
    private StationBiz stationBiz;

    @Resource
    private MqttService mqttService;

    @Resource
    private CarrierLogBiz carrierLogBiz;

    @Resource
    private LineBiz lineBiz;

    @Resource
    private ReceiveLogService receiveLogService;

    @Resource
    private RankBiz rankBiz;

    @Resource
    private RankStationProcessBiz rankStationProcessBiz;

    @Resource
    private YieldDayService yieldDayService;

    @Resource
    private CarrierLogService carrierLogService;

    @Resource
    private DeviceSubscribeBiz deviceSubscribeBiz;

    @Resource
    private KanbanMaintainDetailBiz kanbanMaintainDetailBiz;

    /**
     * 根据条件查询对应的裁片信息并生成单件流数据
     *
     * @param queryVo
     * @return
     */
    @Override
    public List<SingleFlowGetVo> queryByIdAndSingleFlow(CutPiecePutOnQueryVo queryVo) {
        List<SingleFlowGetVo> singleFlowGetVoList = new ArrayList<>();

        // 1.根据菲票ID查询对应的裁片信息
        List<InstructFormPrintViewDto> instructFormPrintViewDtos = mesApi.queryInstructFormPrintById(queryVo.getId());

        if (CollUtil.isEmpty(instructFormPrintViewDtos)) {
            throw new ServiceException("菲票信息不存在");
        }

        // 菲票(小包码)只有一条信息
        InstructFormPrintViewDto instructFormPrintViewDto = instructFormPrintViewDtos.get(0);

        // 2.根据菲票信息生成对应单件流
        Boolean flag = buildSingleFlow(instructFormPrintViewDto, queryVo);

        if (!flag) {
            return singleFlowGetVoList;
        }

        // 3.根据小包码查询对应的单件流数据
        HangerSingleFlowQueryDto querySingleFlowDto = HangerSingleFlowQueryDto.builder()
                .eqMinPackageId(queryVo.getId()).build();

        List<SingleFlow> singleFlowList = singleFlowBiz.queryList(querySingleFlowDto);

        if (CollUtil.isEmpty(singleFlowList)) {
            return singleFlowGetVoList;
        }

        return SingleFlowMapper.INSTANCE.entityList2VoList(singleFlowList);
    }

    /**
     * 根据条件查询上架汇总数据
     *
     * @param queryVo 查询vo
     * @return 汇总上架数据
     */
    @Override
    public SingleFlowCombGetVo queryCutPiecePutOnCount(CutPiecePutOnQueryVo queryVo) {
        SingleFlowCombGetVo singleFlowCombGetVo = new SingleFlowCombGetVo();

        // 1.根据菲票ID查询对应的单件流信息
        HangerSingleFlowQueryDto querySingleFlowDto = HangerSingleFlowQueryDto.builder()
                .eqMinPackageId(queryVo.getId()).build();

        List<SingleFlow> singleFlowList = singleFlowBiz.queryList(querySingleFlowDto);

        if (CollUtil.isEmpty(singleFlowList)) {
            return singleFlowCombGetVo;
        }

        // 2.重新组装返回当前小包对应的单件流上架情况
        return combSingleFlow(singleFlowList);
    }

    /**
     * 绑定衣架号并更新裁片上架信息
     *
     * @param bindVo
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean bindCarrierAndPutOn(CutPiecePutOnBindVo bindVo) {
        // 1.根据衣架号查询衣架信息
        HangerCarrierQueryDto queryCarrierDto = HangerCarrierQueryDto.builder()
                .eqCode(bindVo.getCarrierCode()).build();

        Carrier carrier = carrierBiz.queryByModel(queryCarrierDto);
        log.info("bindCarrierAndPutOn carrier:{}", carrier);
        if (!Optional.ofNullable(carrier).isPresent()) {
            throw new ServiceException("衣架信息不存在");
        }

        // 2.根据ID查询单件流信息
        SingleFlow singleFlow = singleFlowBiz.queryById(bindVo.getId());
        log.info("bindCarrierAndPutOn singleFlow:{}", singleFlow);
        if (!Optional.ofNullable(singleFlow).isPresent()) {
            throw new ServiceException("单件流信息不存在");
        }

        // 3.更新单件流对应衣架和上架状态
        singleFlow.setCarrierCode(carrier.getCode());
        singleFlow.setSingleFlowStatus(Boolean.TRUE);

        // 更新单件流
        Boolean modifyFlag = singleFlowBiz.updateById(singleFlow);
        if (!modifyFlag) {
            log.error("bindCarrierAndPutOn update singleFlow fail:{}", singleFlow);
            return Boolean.FALSE;
        }

        // 查询当前货号是否已排人机
        RankQueryDto queryRankDto = RankQueryDto.builder().eqArticleNo(singleFlow.getArticleNo()).eqLineId(singleFlow.getLineId()).build();
        Rank rank = rankBiz.queryByModel(queryRankDto);
        if (Optional.ofNullable(rank).isEmpty()) {
            throw new ServiceException(singleFlow.getArticleNo() + "货号未排人机,请联系相关人员");
        }

        // 4.更新衣架信息(款号/货号/顺序号/单件流)
        HangerCarrierModifyDto modifyCarrierDto = HangerCarrierModifyDto.builder()
                .style(singleFlow.getModelCode())
                .articleNo(singleFlow.getArticleNo())
                .sort(singleFlow.getSort())
                .singleFlowId(singleFlow.getId())
                .singleFlowCode(singleFlow.getSingleFlowCode())
                .id(carrier.getId())
                .lockStatus(Boolean.TRUE)
                .rankId(rank.getId())
                .build();

        // 更新衣架信息
        modifyFlag = carrierBiz.update(modifyCarrierDto);
        if (!modifyFlag) {
            log.error("bindCarrierAndPutOn update carrier fail:{}", modifyCarrierDto);
            throw new ServiceException("更新衣架信息失败: " + carrier.getCode());
        }

        // 5.更新衣架日志log表信息(回写对应单件流信息,只有上裁站需要补录)
        CarrierLog carrierLog = carrierLogBiz.queryLatestByCarrierCode(bindVo.getCarrierCode());
        if (Optional.ofNullable(carrierLog).isPresent()) {
            carrierLog.setSingleFlowCode(singleFlow.getSingleFlowCode());
            carrierLog.setSingleFlowId(singleFlow.getId());
            carrierLogBiz.updateById(carrierLog);
        }
        // 6.返回更新状态
        return Boolean.TRUE;
    }

    /**
     * 自动绑定衣架号并更新裁片上架信息
     *
     * @param bindVo
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean autoBindCarrierAndPutOn(CutPiecePutOnAutoBindVo bindVo) {
        // 1.根据衣架号查询衣架信息
        HangerCarrierQueryDto queryCarrierDto = HangerCarrierQueryDto.builder()
                .eqCode(bindVo.getCarrierCode()).build();
        Carrier carrier = carrierBiz.queryByModel(queryCarrierDto);
        if (!Optional.ofNullable(carrier).isPresent()) {
            throw new ServiceException("衣架信息不存在");
        }

        if (carrier.getLockStatus()) {
            throw new ServiceException("当前衣架已绑定,请更换新的衣架");
        }

        // 2.根据ID查询单件流信息
        HangerSingleFlowQueryDto querySingleFlowDto = HangerSingleFlowQueryDto.builder()
                .eqMinPackageId(bindVo.getId())
                .singleFlowStatus(Boolean.FALSE)
                .build();
        SingleFlow singleFlow = singleFlowBiz.queryByModel(querySingleFlowDto);
        if (!Optional.ofNullable(singleFlow).isPresent()) {
            throw new ServiceException("当前包号已全部上架,请扫描下一包号!!!");
        }

        // 查询当前货号是否已排人机
        RankQueryDto queryRankDto = RankQueryDto.builder()
                .eqArticleNo(singleFlow.getArticleNo())
                .eqLineId(singleFlow.getLineId())
                .modelId(singleFlow.getModelId())
                .build();
        Rank rank = rankBiz.queryByModel(queryRankDto);

        if (Optional.ofNullable(rank).isEmpty()) {
            throw new ServiceException(singleFlow.getArticleNo() + "货号未排人机,请联系相关人员");
        }

        // 查询当前人机是否排挂片工序(必须排),默认挂片ID因为是唯一
        RankStationProcessQueryDto rankStationProcessQueryDto = RankStationProcessQueryDto.builder()
                .eqRankId(rank.getId())
                .eqProcessId("1736601181576282113")
                .build();
        RankStationProcess rankStationProcess = rankStationProcessBiz.queryByModel(rankStationProcessQueryDto);

        if (Optional.ofNullable(rankStationProcess).isEmpty() || Objects.equals(rankStationProcess.getStatus(), Status.DISABLE.getCode())) {
            throw new ServiceException(singleFlow.getArticleNo() + "货号未排挂片工序,请联系相关人员");
        }

        // 3.更新单件流对应衣架和上架状态
        singleFlow.setCarrierCode(carrier.getCode());
        singleFlow.setSingleFlowStatus(Boolean.TRUE);

        // 更新单件流
        Boolean modifyFlag = singleFlowBiz.updateById(singleFlow);
        if (!modifyFlag) {
            return Boolean.FALSE;
        }

        // 4.更新衣架信息(款号/货号/顺序号/单件流)
        HangerCarrierModifyDto modifyCarrierDto = HangerCarrierModifyDto.builder()
                .style(singleFlow.getModelCode())
                .articleNo(singleFlow.getArticleNo())
                .sort(singleFlow.getSort())
                .singleFlowId(singleFlow.getId())
                .singleFlowCode(singleFlow.getSingleFlowCode())
                .id(carrier.getId())
                .lockStatus(Boolean.TRUE)
                .rankId(rank.getId())
                .build();

        // 更新衣架信息
        modifyFlag = carrierBiz.update(modifyCarrierDto);

        if (!modifyFlag) {
            throw new ServiceException("更新衣架信息失败: " + carrier.getCode());
        }

        // 5.异步更新衣架日志log表信息和人机状态(回写对应单件流信息,只有上裁站需要补录)
        carrierLogService.asyncUpdateCarrierLog(bindVo.getCarrierCode(), singleFlow.getSingleFlowCode(),
                singleFlow.getId(), rank);

        // 6.返回更新状态
        return Boolean.TRUE;
    }

    /**
     * 允许衣架绑定通知前端平板
     *
     * @param carrierCode 衣架编号
     * @param stationId   站位ID
     * @return
     */
    @Override
    public Boolean noticeAllowBindCarrier(String carrierCode, String stationId) {

        if (StrUtil.isBlank(stationId) || StrUtil.isBlank(carrierCode)) {
            return Boolean.FALSE;
        }

        // 1.根据吊挂站位ID查询对应站位信息
        Station station = stationBiz.queryById(stationId);

        // 站位信息不存在直接返回false
        if (!Optional.ofNullable(station).isPresent() || StrUtil.isBlank(station.getDeviceExternalCode())) {
            log.error("noticeAllowBindCarrier#carrierCode:站位信息不存在或者订阅MAC地址为空不发送MQTT消息");
            return Boolean.FALSE;
        }

        // 2.根据衣架号查询对应衣架列表信息
        HangerCarrierQueryDto queryCarrierDto = HangerCarrierQueryDto.builder()
                .eqCode(carrierCode).build();

        Carrier carrier = carrierBiz.queryByModel(queryCarrierDto);

        // 衣架信息不存在直接返回false
        if (!Optional.ofNullable(carrier).isPresent()) {
            return Boolean.FALSE;
        }

        // 3.如果当前衣架已经锁定(已绑过裁片)则不发送MQTT消息(防止换包之后的重复绑定)
        if (carrier.getLockStatus()) {
            log.error("noticeAllowBindCarrier#carrierCode:当前衣架已经锁定(lockStatus)则不发送MQTT消息");
            return Boolean.TRUE;
        }

        // 4.发送MQTT消息返回前端对应衣架号(设备MAC地址作为主题内容)
        MqttPublishVo mqttPublishVo = MqttPublishVo.builder()
                .val(carrierCode)
                .st(MqttPublishType.PUB_CARRIER.getCode())
                .build();

        // 发送MQTT消息
        return mqttService.publishMessage(station.getDeviceExternalCode(), JsonUtils.toJsonString(mqttPublishVo));
    }

    /**
     * 判断当前衣架是否绑定成功
     *
     * @param carrierCode 衣架编号
     * @param stationId   站位ID
     * @return
     */
    @Override
    public Boolean bindCarrierIsSuccess(String carrierCode, String stationId) {
        if (StrUtil.isBlank(stationId) || StrUtil.isBlank(carrierCode)) {
            return Boolean.FALSE;
        }

        // 1.根据吊挂站位ID查询对应站位信息
        Station station = stationBiz.queryById(stationId);

        // 站位信息不存在直接返回false
        if (station == null || Optional.ofNullable(station).isEmpty()) {
            return Boolean.FALSE;
        }

        // 2.根据衣架号和站位查询对应衣架列表信息
        HangerCarrierQueryDto queryCarrierDto = HangerCarrierQueryDto.builder()
                .eqCode(carrierCode)
                .build();

        Carrier carrier = carrierBiz.queryByModel(queryCarrierDto);

        // 衣架信息不存在直接返回false
        if (!Optional.ofNullable(carrier).isPresent()) {
            return Boolean.FALSE;
        }

        // 如果是衣架锁定状态返回true
        if (carrier.getLockStatus()) {
            log.info("bindCarrierIsSuccess#carrierCode:当前衣架已经锁定(lockStatus)则返回绑定成功");
            return Boolean.TRUE;
        }

        // 已绑定单件流直接返回
        if (CommonStringUtils.isNotEmpty(carrier.getSingleFlowId())) {
            return Boolean.TRUE;
        }

        return Boolean.FALSE;
    }

    /**
     * 根据绑定信息查询上裁的下一站信息是否满站
     *
     * @param bindVo
     * @return
     */
    @Override
    public Boolean nextStationIsFull(CutPiecePutOnBindVo bindVo) {
        // 1.根据单件流ID查询单件流信息
        SingleFlow singleFlow = singleFlowBiz.queryById(bindVo.getId());

        if (!Optional.ofNullable(singleFlow).isPresent()) {
            throw new ServiceException("单件流信息不存在");
        }

        // 2.根据单件流对应的产线ID查询上裁下一站信息
        String nextRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.LINE_SHANGCAI_NEXT_STATION
                + singleFlow.getLineId();

        Station station = RedisUtils.getCacheObject(nextRedis);

        // 如果上裁站的下一站为空则直接返回未满战状态(可能人机没有进行分配)
        if (!Optional.ofNullable(station).isPresent()) {
            return Boolean.TRUE;
        }

        String fullMarkRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.LINE_SHANGCAI_NEXT_STATION_FULL_MARK
                + station.getLineId();

        // 从redis中获取下一站是否满站信息(如果有值则是满站,否则未满站)
        if (RedisUtils.isExistsObject(fullMarkRedis)) {
            return Boolean.FALSE;
        }

        return Boolean.TRUE;
    }

    /**
     * 根据菲票码生成单件流并返回信息
     *
     * @param queryVo 扫描vo
     * @return 菲票对应的单件流信息
     */
    @Override
    public CutPiecePutOnGetVo generateByScanFP(CutPiecePutOnQueryVo queryVo) {
        // 1.判断菲票对应的单件流是否已经全部上架
        HangerSingleFlowQueryDto queryDto = HangerSingleFlowQueryDto.builder()
                .eqMinPackageId(queryVo.getId())
                .build();

        List<SingleFlow> singleFlowList = singleFlowBiz.queryList(queryDto);

        // 如果已经生成单件流直接返回小包码信息
        if (CollUtil.isNotEmpty(singleFlowList)) {
            long leaveNum = singleFlowList.stream().filter(vo -> !vo.getSingleFlowStatus()).count();

            if (leaveNum <= 0) {
                throw new ServiceException("当前包号信息已全部上架,请扫描下一包号!!!");
            }

            // 封装前端需要返回的数据
            SingleFlow singleFlow = singleFlowList.get(0);
            CutPiecePutOnGetVo cutPiecePutOnGetVo = CutPiecePutOnGetVo.builder()
                    .modelCode(singleFlow.getModelCode())
                    .articleNo(singleFlow.getArticleNo())
                    .color(singleFlow.getColor())
                    .measures(singleFlow.getMeasures())
                    .nextId(singleFlow.getNextId())
                    .number(singleFlow.getNumber())
                    .build();

            return cutPiecePutOnGetVo;
        }

        // 2.根据菲票ID查询对应的裁片信息
        List<InstructFormPrintViewDto> instructFormPrintViewDtos = mesApi.queryInstructFormPrintById(queryVo.getId());

        if (CollUtil.isEmpty(instructFormPrintViewDtos)) {
            throw new ServiceException("菲票信息不存在");
        }

        // 菲票(小包码)只有一条信息
        InstructFormPrintViewDto instructFormPrintViewDto = instructFormPrintViewDtos.get(0);

        // 3.根据菲票信息生成对应单件流
        Boolean flag = buildSingleFlow(instructFormPrintViewDto, queryVo);

        if (!flag) {
            return new CutPiecePutOnGetVo();
        }

        // 4.封装前端需要返回的数据
        CutPiecePutOnGetVo cutPiecePutOnGetVo = CutPiecePutOnGetVo.builder()
                .modelCode(instructFormPrintViewDto.getModelCode())
                .articleNo(instructFormPrintViewDto.getArticleNo())
                .color(instructFormPrintViewDto.getColor())
                .measures(instructFormPrintViewDto.getMeasures())
                .nextId(instructFormPrintViewDto.getNextId())
                .number(instructFormPrintViewDto.getNumber())
                .build();

        return cutPiecePutOnGetVo;
    }

    /**
     * 根据条件查询裁片上架信息
     *
     * @param queryVo 查询vo
     * @return 上架数据
     */
    @Override
    public CutPiecePutOnCombGetVo queryCutPiecePutOn(CutPiecePutOnAutoBindVo queryVo) {
        CutPiecePutOnCombGetVo combGetVo = new CutPiecePutOnCombGetVo();

        // 1.根据菲票ID查询对应的单件流信息
        HangerSingleFlowQueryDto querySingleFlowDto = HangerSingleFlowQueryDto.builder()
                .eqMinPackageId(queryVo.getId()).build();

        List<SingleFlow> singleFlowList = singleFlowBiz.queryList(querySingleFlowDto);

        if (CollUtil.isEmpty(singleFlowList)) {
            return combGetVo;
        }

        // 2.重新组装返回当前小包对应的单件流上架情况
        SingleFlow singleFlow = singleFlowList.get(0);

        // 查询数据维护明细 获取维护的目标数量
        int dailyTargetNum = 0;
        KanbanMaintainDetailQueryDto queryDto = KanbanMaintainDetailQueryDto.builder()
                .lineId(singleFlow.getLineId())
                .maintainDate(LocalDate.now())
                .build();
        List<KanbanMaintainDetail> maintainDetailList = kanbanMaintainDetailBiz.queryList(queryDto);
        if (CollUtil.isNotEmpty(maintainDetailList)) {
            dailyTargetNum = maintainDetailList.stream().filter(item -> item.getDailyTargetQuantity() != null).mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum();
        }

        // 3.组装回显数据
        if (dailyTargetNum <= 0) {
            combGetVo.setTodayTargetNum(0);
        } else {
            combGetVo.setTodayTargetNum(dailyTargetNum);
        }
        combGetVo.setTotalNum(singleFlowList.size());

        // 当前包未上架数量
        long leaveNum = singleFlowList.stream().filter(vo -> !vo.getSingleFlowStatus()).count();
        combGetVo.setLeaveNum((int) leaveNum);

        // 当前包已上架数量
        long alreadyNum = singleFlowList.stream().filter(vo -> vo.getSingleFlowStatus()).count();
        combGetVo.setAlreadyNum((int) alreadyNum);

        // 当日已完成数量
        combGetVo.setTodayFinishedNum(yieldDayService.sumYieldDayByDateLine(LocalDate.now(), LocalDate.now(),
                singleFlow.getLineId(), "G01"));

        // 4.默认查询前5条数据
        HangerSingleFlowQueryDto querySFDto = HangerSingleFlowQueryDto.builder()
                .minPackageId(queryVo.getId())
                .singleFlowStatus(Boolean.TRUE)
                .index(1)
                .size(5)
                .build();

        PageInfo<HangerSingleFlowViewDto> pageInfo = singleFlowBiz.querySingleFlowPage(querySFDto);

        if (Optional.ofNullable(pageInfo).isPresent() && CollUtil.isNotEmpty(pageInfo.getList())) {
            List<SingleFlowGetVo> getVoList = SingleFlowMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());

            for (SingleFlowGetVo singleFlowGetVo : getVoList) {
                if (singleFlowGetVo.getSingleFlowStatus()) {
                    singleFlowGetVo.setSingleFlowStatusName("已上架");
                } else {
                    singleFlowGetVo.setSingleFlowStatusName("未上架");
                }
            }

            combGetVo.setSingleFlowViewDtoList(getVoList);
        }

        // 5.判断上裁站位的下一站是否满站
        String nextRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.LINE_SHANGCAI_NEXT_STATION
                + singleFlow.getLineId();

        Station station = RedisUtils.getCacheObject(nextRedis);

        // 如果上裁站的下一站为空则直接返回未满战状态(可能人机没有进行分配)
        if (Optional.ofNullable(station).isEmpty()) {
            combGetVo.setFullStationStatus(Boolean.TRUE);
            combGetVo.setFullStationStatusName("未满站");
            return combGetVo;
        }

        String fullMarkRedis = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.LINE_SHANGCAI_NEXT_STATION_FULL_MARK
                + station.getLineId();

        // 从redis中获取下一站是否满站信息(如果有值则是满站,否则未满站)
        if (RedisUtils.isExistsObject(fullMarkRedis)) {
            combGetVo.setFullStationStatus(Boolean.FALSE);
            combGetVo.setFullStationStatusName("已满站");
            return combGetVo;
        }

        combGetVo.setFullStationStatus(Boolean.TRUE);
        combGetVo.setFullStationStatusName("未满站");
        return combGetVo;
    }

    /**
     * 根据产线ID查询挂片款式明细汇总
     */
    @Override
    public List<CutPiecePutOnGetVo> queryPutOnSumDetails(CutPiecePutOnQuerySumVo sumVo) {
        // 如果产线ID为空根据mac地址反查绑定产线
        if (StrUtil.isBlank(sumVo.getLineId())) {
            DeviceSubscribe deviceSubscribe = deviceSubscribeBiz.queryByModel(DeviceSubscribeQueryDto.builder()
                    .deviceMac(sumVo.getDeviceExternalCode()).build());

            if (deviceSubscribe != null && Optional.ofNullable(deviceSubscribe).isPresent()) {
                sumVo.setLineId(deviceSubscribe.getLineId());
            }
        }

        // 1.根据产线查询当天已挂片工序产量集合
        YieldDayQueryDto yieldDayQueryDto = YieldDayQueryDto.builder()
                .lineId(sumVo.getLineId())
                .startDayDate(LocalDate.now())
                .endDayDate(LocalDate.now())
                .eqProcessLibCode("G01")
                .build();
        List<YieldDay> yieldDayList = yieldDayService.queryList(yieldDayQueryDto);

        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }

        // 2.初始化前端需要返回的数据
        List<CutPiecePutOnGetVo> cutPiecePutOnGetVos = new ArrayList<>();
        for (YieldDay yieldDay : yieldDayList) {
            CutPiecePutOnGetVo cutPiecePutOnGetVo = CutPiecePutOnGetVo.builder()
                    .modelCode(yieldDay.getModelCode())
                    .articleNo(yieldDay.getArticleNo())
                    .color(yieldDay.getColor())
                    .measures(yieldDay.getMeasures())
                    .number(yieldDay.getDayNum())
                    .build();

            cutPiecePutOnGetVos.add(cutPiecePutOnGetVo);
        }

        return cutPiecePutOnGetVos;
    }

    /**
     * 重新组装返回前端的结构
     *
     * @param singleFlowList
     * @return
     */
    private SingleFlowCombGetVo combSingleFlow(List<SingleFlow> singleFlowList) {
        // 1.获取单个单件流信息
        SingleFlow singleFlow = singleFlowList.get(0);

        // 2.组装回显数据
        SingleFlowCombGetVo singleFlowCombGetVo = new SingleFlowCombGetVo();
        singleFlowCombGetVo.setTotalNum(singleFlow.getNumber());
        singleFlowCombGetVo.setPgNumber(singleFlow.getPgNumber());
        singleFlowCombGetVo.setNextId(singleFlow.getNextId());

        // 当前包未上架数量
        long leaveNum = singleFlowList.stream().filter(vo -> !vo.getSingleFlowStatus()).count();
        singleFlowCombGetVo.setLeaveNum((int) leaveNum);

        // 当日已完成数量
        HangerSingleFlowQueryDto querySingleFlowDto = HangerSingleFlowQueryDto.builder()
                .singleFlowStatus(Boolean.TRUE)
                .startCreateTime(LocalDateTimeUtil.getDayStart(LocalDateTime.now()))
                .endCreateTime(LocalDateTimeUtil.getDayEnd(LocalDateTime.now()))
                .build();

        List<SingleFlow> singleFlowCount = singleFlowBiz.queryList(querySingleFlowDto);

        singleFlowCombGetVo.setTodayFinishedNum(singleFlowCount.size());

        // 3.返回组装后数据
        return singleFlowCombGetVo;
    }

    /**
     * 根据菲票对应的信息创建对应的单件流数据
     *
     * @param instructFormPrintViewDto 菲票信息
     * @param queryVo                  扫描信息
     * @return
     */
    private Boolean buildSingleFlow(InstructFormPrintViewDto instructFormPrintViewDto, CutPiecePutOnQueryVo queryVo) {
        // 1.根据产线ID和设备MAC查询对应的产线信息
        String lineId = queryVo.getLineId();

        // 如果产线ID为空根据mac地址反查绑定产线
        if (StrUtil.isBlank(lineId)) {
            DeviceSubscribe deviceSubscribe = deviceSubscribeBiz.queryByModel(DeviceSubscribeQueryDto.builder()
                    .deviceMac(queryVo.getDeviceExternalCode()).build());

            if (deviceSubscribe != null && Optional.ofNullable(deviceSubscribe).isPresent()) {
                lineId = deviceSubscribe.getLineId();
            }
        }

        // 根据产线ID查询产线信息
        Line line = lineBiz.queryById(lineId);
        if (!Optional.ofNullable(line).isPresent()) {
            return Boolean.FALSE;
        }

        //生成单件流前(判断该款 + 货号 + 产线是否生成人机排位)
        //判断款id 是否未空，防止手工菲票没有modelId
        //多判断几遍，吊挂不敢乱弄
        if (instructFormPrintViewDto != null && StrUtil.isNotBlank(instructFormPrintViewDto.getModelId()) && StrUtil.isNotBlank(queryVo.getLineId())) {
            Rank rank = rankBiz.queryByModel(RankQueryDto.builder()
                    .eqArticleNo(instructFormPrintViewDto.getArticleNo())
                    .modelId(instructFormPrintViewDto.getModelId())
                    .lineId(line.getId())
                    .build());
            //没有人机排位校验
            if (Objects.isNull(rank)) {
                throw new ServiceException("该货号未生成人机排位:" + instructFormPrintViewDto.getArticleNo());
            }
        }

        // 2.需要生成的单件流数量
        int number = instructFormPrintViewDto.getNumber();

        if (number <= 0) {
            return Boolean.FALSE;
        }

        // 3.批量初始化需要生成的单件流
        List<HangerSingleFlowAddDto> addSingleFlowDtoList = new ArrayList<>();

        for (int i = 1; i <= number; i++) {
            HangerSingleFlowAddDto singleFlowDto = SingleFlowMapper.INSTANCE.print2SingleFlow(instructFormPrintViewDto);
            singleFlowDto.setSingleFlowCode(generateSingleFlowCode(i));
            singleFlowDto.setSingleFlowStatus(Boolean.FALSE);
            singleFlowDto.setMinPackageId(instructFormPrintViewDto.getId());
            singleFlowDto.setLineId(line.getId());
            singleFlowDto.setLineCode(line.getLineCode());
            singleFlowDto.setLineName(line.getLineName());

            addSingleFlowDtoList.add(singleFlowDto);
        }

        // 4.保存对应的单件流
        Boolean flag = singleFlowBiz.batchAdd(addSingleFlowDtoList);

        if (!flag) {
            return Boolean.FALSE;
        }

        // 5.添加领裁日志
        ReceiveLog receiveLog = ReceiveLog.builder()
                .modelId(instructFormPrintViewDto.getModelId())
                .articleNo(instructFormPrintViewDto.getArticleNo())
                .lineId(line.getId())
                .lineCode(line.getLineCode())
                .lineName(line.getLineName())
                .printId(instructFormPrintViewDto.getId())
                .nextId(instructFormPrintViewDto.getNextId())
                .num(number)
                .build();

        receiveLogService.addReceiveLog(receiveLog);

        // 6.返回处理状态
        return Boolean.TRUE;
    }

    /**
     * 生成裁片上架单件流编码
     *
     * @return string
     */
    public static String generateSingleFlowCode(int currentSerialNumber) {
        // 吊挂对应单件流编码标识
        String HANGER_SINGLE_FLOW = "SF";

        // 返回对应的编码值
        return HANGER_SINGLE_FLOW + String.format("%04d", currentSerialNumber);
    }
}
