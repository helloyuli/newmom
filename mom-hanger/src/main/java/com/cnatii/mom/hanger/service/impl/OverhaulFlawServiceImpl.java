package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.enums.hanger.ClassRoom;
import com.cnatii.mom.common.enums.hanger.FlawType;
import com.cnatii.mom.common.enums.hanger.LineType;
import com.cnatii.mom.common.enums.hanger.OverhaulType;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.dto.add.OverhaulFlawAddDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlawViewDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlowByDayViewDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlowProcessViewDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulViewDto;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.service.OverhaulFlawService;
import com.cnatii.mom.hanger.service.YieldDayService;
import com.cnatii.mom.hanger.vo.input.OverhaulFlawCombPostVo;
import com.cnatii.mom.hanger.vo.output.OverhaulFlawExportVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 检修疵点记录表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Slf4j
@Service
public class OverhaulFlawServiceImpl implements OverhaulFlawService {
    @Resource
    private OverhaulFlawBiz overhaulFlawBiz;
    @Resource
    private OverhaulBiz overhaulBiz;
    @Resource
    private DoneLogBiz doneLogBiz;
    @Resource
    private RankProcessFlowBiz rankProcessFlowBiz;
    @Resource
    private AccountUserClient userClient;
    @Resource
    private YieldDayService yieldDayService;
    @Resource
    private YieldDayBiz yieldDayBiz;
    @Resource
    private StationBiz stationBiz;
    @Resource
    private LineBiz lineBiz;
    @Resource
    private CarrierBiz carrierBiz;
    @Resource
    private SingleFlowBiz singleFlowBiz;
    @Resource
    private QualityProjectBiz qualityProjectBiz;
    @Resource
    private OverhaulStatisticsBiz overhaulStatisticsBiz;
    /**
     * 批量保存检修对应的工序疵点内容
     *
     * @param l       检修表
     * @param carrier 衣架信息
     */
    @Override
    public List<OverhaulFlawAddDto> batchAddByOverhaul(List<OverhaulFlawCombPostVo> postVos, Overhaul l,
                                                       Carrier carrier, Station station, String rankId) {
        List<OverhaulFlawAddDto> overhaulFlawAddDtos = new ArrayList<>();
        List<OverhaulFlawAddDto> result = new ArrayList<>();

        // 为了统计检修工序数量
        List<String> processLibList = new ArrayList<>();

        // 为了统计检修疵点数量
        List<String> flawList = new ArrayList<>();

        Set<String> flawIdSet = postVos.stream().map(OverhaulFlawCombPostVo::getFlawId).collect(Collectors.toSet());
        List<QualityProject> qualityList = qualityProjectBiz.queryList(QualityProjectQueryDto.builder()
                .idList(flawIdSet.stream().toList()).build());
        if (CollUtil.isEmpty(qualityList)) {
            log.error("OverhaulFlawServiceImpl#batchAddByOverhaul查询质检项为空, flawId:{}", flawIdSet);
            throw new ServiceException("查询质检项为空");
        }
        Map<String, QualityProject> qualityMap = qualityList.stream().collect(Collectors.toMap(QualityProject::getId, item -> item));

        // 查询工序线外工序流信息
        Set<String> processIdSet = postVos.stream().map(OverhaulFlawCombPostVo::getProcessLibId).collect(Collectors.toSet());
        RankProcessFlowQueryDto flowQueryDto = RankProcessFlowQueryDto.builder()
                .eqArticleNo(carrier.getArticleNo())
                .processIdList(processIdSet.stream().toList())
                .eqRankId(rankId)
                .build();
        List<RankProcessFlow> processFlowList = rankProcessFlowBiz.queryList(flowQueryDto);
        Map<String, RankProcessFlow> processMap = processFlowList.stream().collect(Collectors.toMap(RankProcessFlow::getProcessId, item -> item, (k1, k2) -> k1));

        // 根据工序ID、单件流ID、衣架号查询对应的吊挂流水记录
        DoneLogQueryDto queryDoneLogDto = DoneLogQueryDto.builder()
                .carrierId(carrier.getId())
                .eqArticleNo(carrier.getArticleNo())
                .singleFlowId(carrier.getSingleFlowId())
                .processLibIdList(processIdSet.stream().toList())
                .build();
        List<DoneLog> doneLogList = doneLogBiz.queryList(queryDoneLogDto);
        Map<String, DoneLog> doneMap = doneLogList.stream().collect(Collectors.toMap(DoneLog::getProcessLibId, item -> item));

        // 1.循环初始化需要保存的数据
        for (OverhaulFlawCombPostVo combPostVo : postVos) {
            // 根据疵点ID查询疵点内容
            QualityProject qualityTestProject = qualityMap.get(combPostVo.getFlawId());
            if (Objects.isNull(qualityTestProject)) {
                log.error("OverhaulFlawServiceImpl#batchAddByOverhaul新增工序疵点查询质检项为空");
                continue;
            }

            // 初始化需要保存的工序疵点内容
            OverhaulFlawAddDto addOverhaulFlawDto = new OverhaulFlawAddDto();
            addOverhaulFlawDto.setOverhaulId(l.getId());
            addOverhaulFlawDto.setFlawId(qualityTestProject.getId());
            addOverhaulFlawDto.setFlawCode(qualityTestProject.getCode());
            addOverhaulFlawDto.setFlawName(qualityTestProject.getName());
            addOverhaulFlawDto.setFinishStatus(Boolean.FALSE);
            addOverhaulFlawDto.setLineType(combPostVo.getLineType());
            addOverhaulFlawDto.setLineId(station.getLineId());
            addOverhaulFlawDto.setModelCode(l.getModelCode());
            addOverhaulFlawDto.setArticleNo(l.getArticleNo());
            addOverhaulFlawDto.setMeasures(l.getMeasures());
            if (Objects.equals(combPostVo.getLineType(), LineType.OUT_LINE.getCode())) {
                RankProcessFlow processFlow = processMap.get(combPostVo.getProcessLibId());
                if (Objects.isNull(processFlow)) {
                    log.error("OverhaulFlawServiceImpl#batchAddByOverhaul新增疵点工序查询人机排位工序流为空: {}", flowQueryDto);
                    continue;
                }
                addOverhaulFlawDto.setProcessLibId(processFlow.getProcessId());
                addOverhaulFlawDto.setProcessLibName(processFlow.getProcessName());
                addOverhaulFlawDto.setSortNum(processFlow.getSortNum());
                addOverhaulFlawDto.setStationId(station.getId());
                // 检修工序集合
                if (CollUtil.isEmpty(processLibList)) {
                    processLibList.add(processFlow.getProcessId());
                } else if (!processLibList.contains(processFlow.getProcessId())) {
                    processLibList.add(processFlow.getProcessId());
                }
            } else {
                DoneLog doneLog = doneMap.get(combPostVo.getProcessLibId());
                if (Objects.isNull(doneLog)) {
                    log.error("OverhaulFlawServiceImpl#batchAddByOverhaul新增疵点工序查询吊挂流水为空");
                    continue;
                }
                addOverhaulFlawDto.setStationId(doneLog.getCurrentStationId());
                addOverhaulFlawDto.setStationCode(doneLog.getCurrentStationCode());
                addOverhaulFlawDto.setProcessLibId(doneLog.getProcessLibId());
                addOverhaulFlawDto.setProcessLibCode(doneLog.getProcessLibCode());
                addOverhaulFlawDto.setProcessLibName(doneLog.getProcessLibName());
                addOverhaulFlawDto.setSortNum(doneLog.getSortNum());
                addOverhaulFlawDto.setUserId(doneLog.getUserId());
                addOverhaulFlawDto.setUserName(doneLog.getUserName());
                addOverhaulFlawDto.setWorkNo(doneLog.getWorkNo());
                // 认人不是认站
            /*    Station todoStation = this.getTodoStation(doneLog.getUserId(), doneLog.getCurrentStationId());
                addOverhaulFlawDto.setStationId(todoStation.getId());
                addOverhaulFlawDto.setStationCode(todoStation.getStationCode());
                addOverhaulFlawDto.setDoneStationId(doneLog.getCurrentStationId());
                addOverhaulFlawDto.setDoneStationCode(doneLog.getCurrentStationCode());
*/
                // 检修工序集合
                if (CollUtil.isEmpty(processLibList)) {
                    processLibList.add(doneLog.getProcessLibId());
                } else if (!processLibList.contains(doneLog.getProcessLibId())) {
                    processLibList.add(doneLog.getProcessLibId());
                }
                result.add(addOverhaulFlawDto);
            }

            // 疵点项集合
            flawList.add(qualityTestProject.getId());

            // 重组需要保存的工序疵点内容
            overhaulFlawAddDtos.add(addOverhaulFlawDto);
        }

        // 如果为空则直接返回
        if (CollUtil.isEmpty(overhaulFlawAddDtos)) {
            log.error("OverhaulFlawServiceImpl#batchAddByOverhaul新增检修工序疵点信息为空");
            return null;
        }

        // 2.批量保存检修工序疵点信息
        if (!overhaulFlawBiz.batchAdd(overhaulFlawAddDtos)) {
            throw new ServiceException("批量新增疵点失败");
        }

        // 3.更新对应的检修表工序数量和疵点数量
        Overhaul overhaul = Overhaul.builder()
                .id(l.getId())
                .processNum(processLibList.size())
                .flawNum(flawList.size())
                .build();
        if (!overhaulBiz.updateById(overhaul)) {
            throw new ServiceException("更新疵点数量失败");
        }
        return result;
    }

    /**
     * 认人不认站
     *
     * @param userId
     * @param doneStationId
     * @return
     */
    private Station getTodoStation(String userId, String doneStationId) {
        Station station = stationBiz.queryById(doneStationId);
        if (Objects.isNull(station)) {
            log.error("OverhaulFlawServiceImpl#getTodoStation 站位不存在:{}", doneStationId);
            throw new ServiceException("不存在的站位");
        }
        // 如果登录站位的人和做工的人是同一人
        if (Objects.equals(station.getCurrentUserId(), userId)) {
            return station;
        }
        // 如果不是同一个人, 查询做工的人登录了哪些站位
        List<Station> stationList = stationBiz.queryList(HangerStationQueryDto.builder().eqCurrentUserId(userId).build());
        if (CollUtil.isEmpty(stationList)) {
            log.info("做工的人没有登录任何站位:");
            return station;
        }
        return stationList.iterator().next();
    }

    /**
     * 根据id集合查询对应的质检项数据
     *
     * @param queryOverhaulFlawDto
     * @return
     */
    @Override
    public List<OverhaulFlaw> queryList(OverhaulFlawQueryDto queryOverhaulFlawDto) {
        return overhaulFlawBiz.queryList(queryOverhaulFlawDto);
    }

    /**
     * 根据ID更新检修项状态
     *
     * @param overhaulFlaw
     * @return
     */
    @Override
    public Boolean updateById(OverhaulFlaw overhaulFlaw) {
        return overhaulFlawBiz.updateById(overhaulFlaw);
    }

    /**
     * 根据产线查询当日线内4大疵点信息(后期走本地查询)
     *
     * @param lineId
     * @return
     */
    @Override
    public Map<String, Integer> queryDayFlawTestRate(String lineId, LocalDateTime startDateTime, LocalDateTime endDateTime) {
        Map<String, Integer> flawMap = new HashMap<>();

        // 脱线
        String flawTxId = "1731912576795226114";
        OverhaulFlawQueryDto queryTxDto = OverhaulFlawQueryDto.builder()
                .eqFlawId(flawTxId)
                .startCreateTime(startDateTime)
                .endCreateTime(endDateTime)
                .lineId(lineId)
                .build();
        List<OverhaulFlaw> flawTxList = overhaulFlawBiz.queryList(queryTxDto);

        Integer flawTxNum = 0;
        if (CollUtil.isNotEmpty(flawTxList)) {
            flawTxNum = flawTxList.size();
        }

        // 漏标
        String flawLbId = "1731912518926413825";
        OverhaulFlawQueryDto queryLbDto = OverhaulFlawQueryDto.builder()
                .eqFlawId(flawLbId)
                .lineId(lineId)
                .startCreateTime(startDateTime)
                .endCreateTime(endDateTime)
                .build();
        List<OverhaulFlaw> flawLbList = overhaulFlawBiz.queryList(queryLbDto);

        Integer flawLbNum = 0;
        if (CollUtil.isNotEmpty(flawLbList)) {
            flawLbNum = flawLbList.size();
        }

        // 车住
        String flawCzId = "1731912466619248641";
        OverhaulFlawQueryDto queryCzDto = OverhaulFlawQueryDto.builder()
                .eqFlawId(flawCzId)
                .lineId(lineId)
                .startCreateTime(startDateTime)
                .endCreateTime(endDateTime)
                .build();
        List<OverhaulFlaw> flawCzList = overhaulFlawBiz.queryList(queryCzDto);

        Integer flawCzNum = 0;
        if (CollUtil.isNotEmpty(flawCzList)) {
            flawCzNum = flawCzList.size();
        }

        // 爆口
        String flawBkId = "1731912397635530754";
        OverhaulFlawQueryDto queryBkDto = OverhaulFlawQueryDto.builder()
                .eqFlawId(flawBkId)
                .lineId(lineId)
                .startCreateTime(startDateTime)
                .endCreateTime(endDateTime)
                .build();
        List<OverhaulFlaw> flawBkList = overhaulFlawBiz.queryList(queryBkDto);

        Integer flawBkNum = 0;
        if (CollUtil.isNotEmpty(flawBkList)) {
            flawBkNum = flawBkList.size();
        }

        // 总疵点数
        Integer flawNum = flawBkNum + flawCzNum + flawLbNum + flawTxNum;

        // 合格数
        Integer flawHgNum = yieldDayService.sumYieldDayByDateLine(startDateTime.toLocalDate(), endDateTime.toLocalDate(),
                lineId, "J01");

        if (flawHgNum == 0) {
            flawHgNum = 500 + flawNum;
        } else if (flawHgNum <= flawNum) {
            flawHgNum = flawHgNum * 3;
        }

        // 总产量
        Integer quantityNum = flawNum + flawHgNum;

        if (quantityNum.compareTo(0) <= 0) {
            return flawMap;
        }

        // 封装前端返回数据
        Integer flawTxRate = 0;
        if (flawTxNum > 0) {
            flawTxRate = flawTxNum * 100 / quantityNum;
            flawMap.put("脱线", flawTxRate);
        }

        Integer flawCzRate = 0;
        if (flawCzNum > 0) {
            flawCzRate = flawCzNum * 100 / quantityNum;
            flawMap.put("车住", flawCzRate);
        }

        Integer flawBkRate = 0;
        if (flawBkNum > 0) {
            flawBkRate = flawBkNum * 100 / quantityNum;
            flawMap.put("爆口", flawBkRate);
        }

        Integer flawLbRate = 0;
        if (flawLbNum > 0) {
            flawLbRate = flawLbNum * 100 / quantityNum;
            flawMap.put("漏标", flawLbRate);
        }

        flawMap.put("合格", 100 - flawTxRate - flawCzRate - flawBkRate - flawLbRate);
        return flawMap;
    }

    /**
     * @Description: 移动端工厂品质率分析报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public Object queryAllFlawAnalysisByToday() {
        LocalDateTime now = LocalDateTime.now();
        // 查询瑕疵件数数据
        List<Overhaul> overhaulList = queryToDayFlaw(null, now, now, null);
        // 查询合格数据
        List<YieldDay> yieldDayList = yieldDayService.queryList(YieldDayQueryDto.builder().startDayDate(now.toLocalDate()).endDayDate(now.toLocalDate()).eqProcessLibCode("J01").build());
        JSONObject jb = new JSONObject();
        if (CollUtil.isEmpty(overhaulList)) {
            jb.put("rate", 100);
            return jb;
        }
        // 根据单件流id分组  单个单件流为一件
        Map<String, List<Overhaul>> map = overhaulList.stream().collect(Collectors.groupingBy(Overhaul::getSingleFlowId));
        if (CollUtil.isEmpty(yieldDayList)) {
            jb.put("rate", 0);
            return jb;
        }
        int flawHgNum = yieldDayList.stream().mapToInt(YieldDay::getDayNum).sum();
        int flawNum = map.size();
        // 合格率
        jb.put("rate", getYieldRate(flawHgNum, flawNum));
        return jb;
    }

    /**
     * @Description: 移动端工厂品质率分析报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public Object queryAllFlawAnalysisByTodayV2(OverhaulFlawAssistQueryDto queryDto) {
        // 默认当天
        LocalDate day = ObjectUtil.defaultIfNull(queryDto.getDay(), LocalDate.now());
        List<String> lineIdList = new ArrayList<>();
        if (StrUtil.isNotBlank(queryDto.getLineId())) {
            lineIdList.add(queryDto.getLineId());
        }
        // 查询瑕疵件数数据
        List<Overhaul> overhaulList = queryToDayFlaw(lineIdList, day.atTime(LocalTime.MIN), day.atTime(LocalTime.MAX), queryDto.getOverhaulType());
        // 查询合格数据
        List<YieldDay> yieldDayList = yieldDayService.queryList(YieldDayQueryDto.builder().lineId(queryDto.getLineId()).startDayDate(day).endDayDate(day).eqProcessLibCode("J01").build());

        JSONObject jb = new JSONObject();

        // 返修数
        int repairNum = 0;
        // 合格数
        int flawHgNum = 0;
        if (CollUtil.isNotEmpty(overhaulList)) {
            // 根据单件流id分组  单个单件流为一件
            Map<String, List<Overhaul>> map = overhaulList.stream().collect(Collectors.groupingBy(Overhaul::getSingleFlowId));
            repairNum = map.keySet().size();
        }

        if (CollUtil.isNotEmpty(yieldDayList)) {
            flawHgNum = yieldDayList.stream().mapToInt(YieldDay::getDayNum).sum();
        }
        // 检验数
        jb.put("totalNum", repairNum + flawHgNum);
        jb.put("repairNum", repairNum);
        Integer yieldRate = getYieldRate(flawHgNum, repairNum);
        jb.put("rate", yieldRate);

        // 当天前一天
        LocalDate yesterday = day.minusDays(1);
        // 查询瑕疵件数数据
        // 默认组检
        Integer overhaulType = queryDto.getOverhaulType();
        if (overhaulType == null) {
            overhaulType = OverhaulType.GROP.getCode();
        }
        OverhaulQueryDto queryBkDto = OverhaulQueryDto.builder()
                .lineIdList(lineIdList)
                .startCreateTime(yesterday.atTime(LocalTime.MIN))
                .endCreateTime(yesterday.atTime(LocalTime.MAX))
                .overhaulType(overhaulType)
                .build();
        OverhaulViewDto overhaulViewDto = overhaulBiz.querySingleFlowCount(queryBkDto);
        // 查询合格数据
        List<YieldDay> yesterdayYieldDayList = yieldDayService.queryList(YieldDayQueryDto.builder().lineId(queryDto.getLineId()).startDayDate(yesterday).endDayDate(yesterday).eqProcessLibCode("J01").build());
        // 返修数
        int yesterdayRepairNum = 0;
        // 合格数
        int yesterdayFlawHgNum = 0;
        if (overhaulViewDto != null) {
            // 根据单件流id分组  单个单件流为一件
//            Map<String, List<Overhaul>> map = yesterdayOverhaulList.stream().collect(Collectors.groupingBy(Overhaul::getSingleFlowId));
//            yesterdayRepairNum = map.keySet().size();
            yesterdayRepairNum = overhaulViewDto.getSingleCount();
        }

        if (CollUtil.isNotEmpty(yesterdayYieldDayList)) {
            yesterdayFlawHgNum = yesterdayYieldDayList.stream().mapToInt(YieldDay::getDayNum).sum();
        }
        Integer yesterdayYieldRate = getYieldRate(yesterdayFlawHgNum, yesterdayRepairNum);
        jb.put("compareRate", yieldRate - yesterdayYieldRate);
        return jb;
    }


    /**
     * @Description: 移动端品质排名
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public Object queryFlawRank(OverhaulFlawAssistQueryDto queryDto) {
        LocalDate now = LocalDate.now();
        LocalDate startDate = now;
        LocalDate endDate = now;
        if (queryDto.getDay() != null) {
            startDate = queryDto.getDay();
            endDate = queryDto.getDay();
        } else if (queryDto.getMonth() != null) {
            // 当月初到当月末
            startDate = queryDto.getMonth().withDayOfMonth(1);
            endDate = queryDto.getMonth().with(TemporalAdjusters.lastDayOfMonth());
        }
        List<String> allLineId = ClassRoom.getAllLineId();
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            allLineId = queryDto.getLineIdList();
        }
        // 查询合格数据
        List<YieldDay> yieldDayList = yieldDayBiz.queryList(YieldDayQueryDto.builder().lineIdList(allLineId).startDayDate(startDate).endDayDate(endDate).eqProcessLibCode("J01").build());
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        // 查询瑕疵件数数据
        List<Overhaul> overhaulList = queryToDayFlaw(allLineId, startDate.atTime(LocalTime.MIN), endDate.atTime(LocalTime.MAX), queryDto.getOverhaulType());
        List<Line> lineList = lineBiz.queryList(HangerLineQueryDto.builder().idList(allLineId).build());
        Map<String, String> lineMap = lineList.stream().collect(Collectors.toMap(Line::getId, Line::getLineName));

        JSONArray ja = new JSONArray();
        for (String lineId : allLineId) {
            JSONObject jb = new JSONObject();
            ja.add(jb);
            jb.put("lineId", lineId);
            String lineName = lineMap.get(lineId);
            jb.put("lineName", lineName);

            int repairNum = 0;
            if (CollUtil.isNotEmpty(overhaulList)) {
                // 属于本课的质检数据
                List<Overhaul> thisFlawList = overhaulList.stream().filter(item -> lineId.equals(item.getLineId())).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(thisFlawList)) {
                    // 根据单件流id分组  单个单件流为一件
                    Map<String, List<Overhaul>> map = thisFlawList.stream().collect(Collectors.groupingBy(Overhaul::getSingleFlowId));
                    repairNum = map.keySet().size();
                }
            }
            jb.put("repairNum", repairNum);
            int flawHgNum = 0;
            if (CollUtil.isNotEmpty(yieldDayList)) {
                // 属于本课的合格数据
                List<YieldDay> thisyieldList = yieldDayList.stream().filter(item -> lineId.equals(item.getLineId())).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(thisyieldList)) {
                    flawHgNum = thisyieldList.stream().mapToInt(YieldDay::getDayNum).sum();
                }
            }
            jb.put("flawHgNum", flawHgNum);
            jb.put("total", repairNum + flawHgNum);
            // 合格率
            jb.put("rate", getYieldRate(flawHgNum, repairNum));
        }
        if (queryDto.getSort() == null || queryDto.getSort() == 1) {
            // 根据rate字段对JSON数组进行倒序
            ja.sort(Comparator.comparingInt(json -> JSONObject.parseObject(String.valueOf(json)).getInteger("rate")).reversed());
        } else {
            // 根据rate字段对JSON数组进行升序
            ja.sort(Comparator.comparingInt(json -> JSONObject.parseObject(String.valueOf(json)).getInteger("rate")));
        }
        return ja;
    }

    /**
     * @Description: 移动端工厂近七天品质率分析V2
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public Object queryNearlySevenDaysFlawAnalysisV2(OverhaulFlawAssistQueryDto queryDto) {
        // 最近有组检产量的7天，包含今日
        List<LocalDate> localDateList = yieldDayBiz.queryLastYieldDay(null);
        // 查询返回的是降序的时间，看板展示的升序
        localDateList = localDateList.stream().sorted(Comparator.comparing(Function.identity())).collect(Collectors.toList());
        // 查询瑕疵件数数据
//        List<Overhaul> overhaulList = queryToDayFlaw(null, localDateList.get(0).atTime(LocalTime.MIN), localDateList.get(localDateList.size() - 1).atTime(LocalTime.MAX), queryDto.getOverhaulType());
        // 默认组检
        Integer overhaulType = queryDto.getOverhaulType();
        LocalDateTime startTime = localDateList.get(0).atTime(LocalTime.MIN);
        LocalDateTime endTime = localDateList.get(localDateList.size() - 1).atTime(LocalTime.MAX);
        if (overhaulType == null) {
            overhaulType = OverhaulType.GROP.getCode();
        }
        OverhaulQueryDto queryBkDto = OverhaulQueryDto.builder()
                .startCreateTime(LocalDateTimeUtil.getDayStart(startTime))
                .endCreateTime(LocalDateTimeUtil.getDayEnd(endTime))
                .overhaulType(overhaulType)
                .build();

        // 查询瑕疵件数数据
        List<OverhaulViewDto> overhaulList = overhaulBiz.queryRepairNumByDay(queryBkDto);

        Map<LocalDate, List<OverhaulViewDto>> overhaulMap = new HashMap<>();
        if (CollUtil.isNotEmpty(overhaulList)) {
            overhaulMap = overhaulList.stream().collect(Collectors.groupingBy(OverhaulViewDto::getDayDate));
        }
        // 查询合格数据
        List<YieldDay> yieldDayList = yieldDayService.queryList(YieldDayQueryDto.builder().startDayDate(localDateList.get(0)).endDayDate(localDateList.get(localDateList.size() - 1)).eqProcessLibCode("J01").build());
        Map<LocalDate, List<YieldDay>> yieldMap = yieldDayList.stream().collect(Collectors.groupingBy(YieldDay::getDayDate));
        JSONArray jsonArray = new JSONArray();
        for (LocalDate day : localDateList) {
            JSONObject jb = new JSONObject();
            jb.put("dateFormatter", day.format(DateTimeFormatter.ofPattern("MM/dd")));
            // 当天合格数
            int flawHgNum = yieldMap.get(day).stream().mapToInt(YieldDay::getDayNum).sum();
            // 当天检修数
            List<OverhaulViewDto> overhaulsToday = overhaulMap.get(day);
            int repairNum = 0;
            if (CollUtil.isNotEmpty(overhaulsToday)) {
                // 根据单件流id分组  单个单件流为一件
//                Map<String, List<Overhaul>> map = overhaulsToday.stream().collect(Collectors.groupingBy(Overhaul::getSingleFlowId));
                repairNum = overhaulsToday.stream().mapToInt(OverhaulViewDto::getSingleCount).sum();
            }
            jb.put("yieldRate", getYieldRate(flawHgNum, repairNum));
            jsonArray.add(jb);
        }
        return jsonArray;
    }

    /**
     * @Description: 移动端合格率报表总览
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public Object queryAllFlawAnalysisV2(OverhaulFlawAssistQueryDto queryDto) {
        LocalDate day = queryDto.getDay();
        JSONArray ja = new JSONArray();
        // 查询瑕疵件数数据
        List<Overhaul> overhaulList = queryToDayFlaw(null, day.atTime(LocalTime.MIN), day.atTime(LocalTime.MAX), queryDto.getOverhaulType());
        // 查询合格数据
        List<YieldDay> yieldDayList = yieldDayService.queryList(YieldDayQueryDto.builder().startDayDate(day).endDayDate(day).eqProcessLibCode("J01").build());

        for (ClassRoom classRoom : ClassRoom.values()) {
            JSONObject jb = new JSONObject();
            jb.put("classRoomName", classRoom.getName());
            jb.put("classRoomCode", classRoom.getCode());
            ja.add(jb);
            int repairNum = 0;
            if (CollUtil.isNotEmpty(overhaulList)) {
                // 属于本课的质检数据
                List<Overhaul> thisFlawList = overhaulList.stream().filter(item -> classRoom.getLineIdListByCode(classRoom.getCode()).contains(item.getLineId())).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(thisFlawList)) {
                    // 根据单件流id分组  单个单件流为一件
                    Map<String, List<Overhaul>> map = thisFlawList.stream().collect(Collectors.groupingBy(Overhaul::getSingleFlowId));
                    repairNum = map.keySet().size();
                }
            }
            jb.put("repairNum", repairNum);
            int flawHgNum = 0;
            if (CollUtil.isNotEmpty(yieldDayList)) {
                // 属于本课的合格数据
                List<YieldDay> thisyieldList = yieldDayList.stream().filter(item -> classRoom.getLineIdListByCode(classRoom.getCode()).contains(item.getLineId())).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(thisyieldList)) {
                    flawHgNum = thisyieldList.stream().mapToInt(YieldDay::getDayNum).sum();
                }
            }
            jb.put("flawHgNum", flawHgNum);
            jb.put("total", repairNum + flawHgNum);
            // 合格率
            jb.put("rate", getYieldRate(flawHgNum, repairNum));
        }
        return ja;
    }

    /**
     * @Description: 移动端今日生产一课-生产三课平均合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public JSONArray queryOverhaulFlawByToDay() {
        JSONArray ja = new JSONArray();
        LocalDateTime now = LocalDateTime.now();
        // 查询瑕疵件数数据
        List<Overhaul> overhaulList = queryToDayFlaw(null, now, now, null);
        // 查询合格数据
        List<YieldDay> yieldDayList = yieldDayService.queryList(YieldDayQueryDto.builder().startDayDate(now.toLocalDate()).endDayDate(now.toLocalDate()).eqProcessLibCode("J01").build());

        for (ClassRoom line : ClassRoom.values()) {
            JSONObject jb = new JSONObject();
            jb.put("classRoomName", line.getName());
            jb.put("classRoomCode", line.getCode());
            ja.add(jb);
            if (CollUtil.isEmpty(overhaulList)) {
                jb.put("rate", 100);
                continue;
            }
            if (CollUtil.isEmpty(yieldDayList)) {
                jb.put("rate", 0);
                continue;
            }
            // 属于本课的质检数据
            List<Overhaul> thisFlawList = overhaulList.stream().filter(item -> line.getLineIdList().contains(item.getLineId())).collect(Collectors.toList());
            if (CollUtil.isEmpty(thisFlawList)) {
                jb.put("rate", 100);
                continue;
            }
            // 根据单件流id分组  单个单件流为一件
            Map<String, List<Overhaul>> map = thisFlawList.stream().collect(Collectors.groupingBy(Overhaul::getSingleFlowId));
            // 属于本课的合格数据
            List<YieldDay> thisyieldList = yieldDayList.stream().filter(item -> line.getLineIdList().contains(item.getLineId())).collect(Collectors.toList());
            if (CollUtil.isEmpty(thisyieldList)) {
                jb.put("rate", 0);
                continue;
            }
            int flawHgNum = thisyieldList.stream().mapToInt(YieldDay::getDayNum).sum();
            int flawNum = map.keySet().size();
            // 合格率
            jb.put("rate", getYieldRate(flawHgNum, flawNum));
        }
        return ja;
    }

    /**
     * @Description: 移动端今日某课室下所有组的合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public JSONArray queryFlawAnalysisByClassRoom(Integer classRoomCode, LocalDate day) {
        List<String> LineIdList = ClassRoom.getLineIdListByCode(classRoomCode);
        if (CollUtil.isEmpty(LineIdList)) {
            throw new ServiceException("未找到当前生产课下的产线");
        }
        List<Line> lineList = lineBiz.queryList(HangerLineQueryDto.builder().idList(LineIdList).build());
        if (CollUtil.isEmpty(lineList)) {
            throw new ServiceException("未找到当前生产课下的产线");
        }
        JSONArray ja = new JSONArray();
        Map<String, String> lineMap = lineList.stream().collect(Collectors.toMap(Line::getId, Line::getLineName));
        // 查询瑕疵数据
        List<Overhaul> overhaulList = queryToDayFlaw(LineIdList, day.atTime(LocalTime.MIN), day.atTime(LocalTime.MAX), null);
        // 查询合格数据
        List<YieldDay> yieldDayList = yieldDayService.queryList(YieldDayQueryDto.builder().lineIdList(LineIdList).startDayDate(day).endDayDate(day).eqProcessLibCode("J01").build());

        for (String lineId : LineIdList) {
            String lineName = lineMap.get(lineId);
            JSONObject jb = new JSONObject();
            ja.add(jb);
            jb.put("lineId", lineId);
            jb.put("lineName", lineName);
            if (CollUtil.isEmpty(overhaulList)) {
                jb.put("rate", 100);
                continue;
            }
            if (CollUtil.isEmpty(yieldDayList)) {
                jb.put("rate", 0);
                continue;
            }
            // 属于本课的质检数据
            List<Overhaul> thisFlawList = overhaulList.stream().filter(item -> lineId.equals(item.getLineId())).collect(Collectors.toList());
            if (CollUtil.isEmpty(thisFlawList)) {
                jb.put("rate", 100);
                continue;
            }
            // 根据单件流id分组  单个单件流为一件
            Map<String, List<Overhaul>> map = thisFlawList.stream().collect(Collectors.groupingBy(Overhaul::getSingleFlowId));
            // 属于本课的合格数据
            List<YieldDay> thisyieldList = yieldDayList.stream().filter(item -> lineId.equals(item.getLineId())).collect(Collectors.toList());
            if (CollUtil.isEmpty(thisyieldList)) {
                jb.put("rate", 0);
                continue;
            }
            int flawHgNum = thisyieldList.stream().mapToInt(YieldDay::getDayNum).sum();
            int flawNum = map.size();

            jb.put("rate", getYieldRate(flawHgNum, flawNum));
        }
        return ja;
    }

    /**
     * 当天所有组的合格率
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OverhaulFlowByDayViewDto }>
     */
    @Override
    public List<OverhaulFlowByDayViewDto> queryFlowAnalysisByDay(OverhaulFlawAssistQueryDto queryDto) {
        List<String> LineIdList = ClassRoom.getAllLineId();
        LocalDate day = queryDto.getDay();
        if (CollUtil.isEmpty(LineIdList)) {
            throw new ServiceException("未找到当前生产课下的产线");
        }
        List<Line> lineList = lineBiz.queryList(HangerLineQueryDto.builder().idList(LineIdList).build());
        if (CollUtil.isEmpty(lineList)) {
            throw new ServiceException("未找到当前生产课下的产线");
        }
//        JSONArray ja = new JSONArray();
        List<OverhaulFlowByDayViewDto> returnList = new ArrayList<>();
        Map<String, String> lineMap = lineList.stream().collect(Collectors.toMap(Line::getId, Line::getLineName));
        // 查询瑕疵数据
        // 默认组检
        Integer overhaulType = queryDto.getOverhaulType();
        if (overhaulType == null) {
            overhaulType = OverhaulType.GROP.getCode();
        }
        OverhaulQueryDto queryBkDto = OverhaulQueryDto.builder()
                .lineIdList(LineIdList)
                .startCreateTime(day.atTime(LocalTime.MIN))
                .endCreateTime(day.atTime(LocalTime.MAX))
                .overhaulType(overhaulType)
                .build();
        List<OverhaulViewDto> overhaulList =  overhaulBiz.querySingleFlowByLineId(queryBkDto);
        // 查询合格数据
        List<YieldDay> yieldDayList = yieldDayService.queryList(YieldDayQueryDto.builder().lineIdList(LineIdList).startDayDate(day).endDayDate(day).eqProcessLibCode("J01").build());

        for (String lineId : LineIdList) {
            OverhaulFlowByDayViewDto viewDto = new OverhaulFlowByDayViewDto();
            viewDto.setLineId(lineId);
            String lineName = lineMap.get(lineId);
            viewDto.setLineName(lineName);
            int repairNum = 0;
            if (CollUtil.isNotEmpty(overhaulList)) {
                // 属于本课的质检数据
                OverhaulViewDto flowViewDto = overhaulList.stream().filter(item -> lineId.equals(item.getLineId())).findFirst().orElse(null);
                if (flowViewDto != null) {
                    // 根据单件流id分组  单个单件流为一件
//                    Map<String, List<Overhaul>> map = thisFlawList.stream().collect(Collectors.groupingBy(Overhaul::getSingleFlowId));
                    repairNum = flowViewDto.getSingleCount();
                }
            }
            viewDto.setRepairNum(repairNum);
            int flawHgNum = 0;
            if (CollUtil.isNotEmpty(yieldDayList)) {
                // 属于本课的合格数据
                List<YieldDay> thisyieldList = yieldDayList.stream().filter(item -> lineId.equals(item.getLineId())).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(thisyieldList)) {
                    flawHgNum = thisyieldList.stream().mapToInt(YieldDay::getDayNum).sum();
                }
            }
            viewDto.setFlawHgNum(flawHgNum);
            viewDto.setTotal(repairNum + flawHgNum);
            viewDto.setRate(getYieldRate(flawHgNum, repairNum));
            returnList.add(viewDto);
        }
        return returnList;
    }

    /**
     * @Description: 移动端今日某课室下所有组的合格率报表V2
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public JSONArray queryFlawAnalysisByClassRoomV2(OverhaulFlawAssistQueryDto queryDto) {
        List<String> LineIdList = ClassRoom.getLineIdListByCode(queryDto.getClassRoomCode());
        LocalDate day = queryDto.getDay();
        if (CollUtil.isEmpty(LineIdList)) {
            throw new ServiceException("未找到当前生产课下的产线");
        }
        List<Line> lineList = lineBiz.queryList(HangerLineQueryDto.builder().idList(LineIdList).build());
        if (CollUtil.isEmpty(lineList)) {
            throw new ServiceException("未找到当前生产课下的产线");
        }
        JSONArray ja = new JSONArray();
        Map<String, String> lineMap = lineList.stream().collect(Collectors.toMap(Line::getId, Line::getLineName));
        // 查询瑕疵数据
        List<Overhaul> overhaulList = queryToDayFlaw(LineIdList, day.atTime(LocalTime.MIN), day.atTime(LocalTime.MAX), queryDto.getOverhaulType());
        // 查询合格数据
        List<YieldDay> yieldDayList = yieldDayService.queryList(YieldDayQueryDto.builder().lineIdList(LineIdList).startDayDate(day).endDayDate(day).eqProcessLibCode("J01").build());

        for (String lineId : LineIdList) {
            JSONObject jb = new JSONObject();
            ja.add(jb);
            jb.put("lineId", lineId);
            String lineName = lineMap.get(lineId);
            jb.put("lineName", lineName);

            int repairNum = 0;
            if (CollUtil.isNotEmpty(overhaulList)) {
                // 属于本课的质检数据
                List<Overhaul> thisFlawList = overhaulList.stream().filter(item -> lineId.equals(item.getLineId())).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(thisFlawList)) {
                    // 根据单件流id分组  单个单件流为一件
                    Map<String, List<Overhaul>> map = thisFlawList.stream().collect(Collectors.groupingBy(Overhaul::getSingleFlowId));
                    repairNum = map.keySet().size();
                }
            }
            jb.put("repairNum", repairNum);
            int flawHgNum = 0;
            if (CollUtil.isNotEmpty(yieldDayList)) {
                // 属于本课的合格数据
                List<YieldDay> thisyieldList = yieldDayList.stream().filter(item -> lineId.equals(item.getLineId())).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(thisyieldList)) {
                    flawHgNum = thisyieldList.stream().mapToInt(YieldDay::getDayNum).sum();
                }
            }
            jb.put("flawHgNum", flawHgNum);
            jb.put("total", repairNum + flawHgNum);
            // 合格率
            jb.put("rate", getYieldRate(flawHgNum, repairNum));
        }
        return ja;
    }

    /**
     * @Description: 移动端某日合格率最差的五个组的报表V2
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public Object queryWorstFlawAnalysisV2(LocalDate day) {
        List<String> allLineId = ClassRoom.getAllLineId();
        List<Line> lineList = lineBiz.queryList(HangerLineQueryDto.builder().idList(allLineId).build());
        Map<String, String> lineMap = lineList.stream().collect(Collectors.toMap(Line::getId, Line::getLineName));
        // 查询瑕疵数据
        List<Overhaul> overhaulList = queryToDayFlaw(allLineId, day.atTime(LocalTime.MIN), day.atTime(LocalTime.MAX), null);
        // 查询合格数据
        List<YieldDay> yieldDayList = yieldDayService.queryList(YieldDayQueryDto.builder().lineIdList(allLineId).startDayDate(day).endDayDate(day).eqProcessLibCode("J01").build());

        JSONArray ja = new JSONArray();
        for (String lineId : allLineId) {
            // 如果该产线未生产  则不做计算
            if (CollUtil.isEmpty(yieldDayList)) {
                continue;
            }

            JSONObject jb = new JSONObject();
            ja.add(jb);
            jb.put("lineId", lineId);
            String lineName = lineMap.get(lineId);
            jb.put("lineName", lineName);

            int flawHgNum = 0;
            // 属于本课的合格数据
            List<YieldDay> thisyieldList = yieldDayList.stream().filter(item -> lineId.equals(item.getLineId())).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(thisyieldList)) {
                flawHgNum = thisyieldList.stream().mapToInt(YieldDay::getDayNum).sum();
            }
            jb.put("flawHgNum", flawHgNum);

            int repairNum = 0;
            if (CollUtil.isNotEmpty(overhaulList)) {
                // 属于本课的质检数据
                List<Overhaul> thisFlawList = overhaulList.stream().filter(item -> lineId.equals(item.getLineId())).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(thisFlawList)) {
                    // 根据单件流id分组  单个单件流为一件
                    Map<String, List<Overhaul>> map = thisFlawList.stream().collect(Collectors.groupingBy(Overhaul::getSingleFlowId));
                    repairNum = map.size();
                }
            }
            jb.put("repairNum", repairNum);

            jb.put("total", repairNum + flawHgNum);
            // 合格率
            jb.put("rate", getYieldRate(flawHgNum, repairNum));
        }
        // 根据rate字段对JSON数组进行升序
        ja.sort(Comparator.comparingInt(json -> JSONObject.parseObject(String.valueOf(json)).getInteger("rate")));
        // 合格率最差的五个产线
        if (ja.size() <= 5) {
            return ja;
        }
        return ja.subList(0, Math.min(5, ja.size()));
    }

    /**
     * 获取产线合格率
     *
     * @param lineIdList
     * @param day
     * @return
     */
    @Override
    public Map<String, Integer> queryFlawAnalysisMapByLineIdList(List<String> lineIdList, LocalDate day) {
        // 查询瑕疵数据
        List<Overhaul> overhaulList = queryToDayFlaw(lineIdList, day.atTime(LocalTime.MIN), day.atTime(LocalTime.MAX), null);
        Map<String, List<Overhaul>> overhaulListMap = overhaulList.stream().collect(Collectors.groupingBy(Overhaul::getLineId, Collectors.toList()));
        Map<String, Integer> flawMap = new HashMap<>();
        for (String lineIdkey : overhaulListMap.keySet()) {
            overhaulList = overhaulListMap.get(lineIdkey);

            // 查询合格数据
            List<YieldDay> yieldDayList = yieldDayService.queryList(YieldDayQueryDto.builder().lineId(lineIdkey).startDayDate(day).endDayDate(day).eqProcessLibCode("J01").build());
            if (CollUtil.isEmpty(overhaulList)) {
                flawMap.put(lineIdkey, 100);
                return flawMap;
            }
            if (CollUtil.isEmpty(yieldDayList)) {
                flawMap.put(lineIdkey, 0);
                return flawMap;
            }
            // 属于本课的质检数据
            List<Overhaul> thisFlawList = overhaulList.stream().filter(item -> lineIdkey.equals(item.getLineId())).collect(Collectors.toList());
            if (CollUtil.isEmpty(thisFlawList)) {
                flawMap.put(lineIdkey, 100);
                return flawMap;
            }
            // 根据单件流id分组  单个单件流为一件
            Map<String, List<Overhaul>> map = thisFlawList.stream().collect(Collectors.groupingBy(Overhaul::getSingleFlowId));
            // 属于本课的合格数据
            List<YieldDay> thisyieldList = yieldDayList.stream().filter(item -> lineIdkey.equals(item.getLineId())).collect(Collectors.toList());
            if (CollUtil.isEmpty(thisyieldList)) {
                flawMap.put(lineIdkey, 0);
                return flawMap;
            }
            int flawHgNum = thisyieldList.stream().mapToInt(YieldDay::getDayNum).sum();
            int flawNum = map.size();
            flawMap.put(lineIdkey, getYieldRate(flawHgNum, flawNum));
        }
        return flawMap;
    }


    /**
     * @Description: 移动端今日某课室下某组的合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public JSONObject queryFlawAnalysisByLine(OverhaulFlawAssistQueryDto queryDto) {
        String lineId = queryDto.getLineId();
        LocalDate day = queryDto.getDay();
        Line line = lineBiz.queryByModel(HangerLineQueryDto.builder().id(lineId).build());
        if (line == null) {
            throw new ServiceException("未找到当前班组");
        }
        /** 1、查询瑕疵数据表格 */
        // 获取瑕疵件数
        List<Overhaul> overhaulList = queryToDayFlaw(Collections.singletonList(lineId), day.atTime(LocalTime.MIN), day.atTime(LocalTime.MAX), queryDto.getOverhaulType());
        // 获取瑕疵次数
        List<OverhaulFlaw> overhaulFlawList = queryToDayFlawCount(Collections.singletonList(lineId), day.atTime(0, 0, 0), day.atTime(23, 59, 59));
        // 查询合格数据
        List<YieldDay> yieldDayList = yieldDayService.queryList(YieldDayQueryDto.builder().lineId(lineId).startDayDate(day).endDayDate(day).eqProcessLibCode("J01").build());

        int flawNum = 0;
        if (CollUtil.isNotEmpty(overhaulList)) {
            // 根据单件流id分组  单个单件流为一件
            Map<String, List<Overhaul>> map = overhaulList.stream().collect(Collectors.groupingBy(Overhaul::getSingleFlowId));
            flawNum = map.keySet().size();
        }
        int yieldDayNum = 0;
        if (CollUtil.isNotEmpty(yieldDayList)) {
            yieldDayNum = yieldDayList.stream().mapToInt(YieldDay::getDayNum).sum();
        }

        // 总产量
        int quantityNum = yieldDayNum + flawNum;
        // 表格信息
        JSONObject resultJb = new JSONObject();
        resultJb.put("lineName", line.getLineName());
        resultJb.put("quantityNum", quantityNum);
        resultJb.put("flawNum", flawNum);
        // 合格率
        resultJb.put("yieldRate", quantityNum == 0 ? 0 : yieldDayNum * 100 / quantityNum);
        /** 2、饼图信息 */
        JSONArray ja = new JSONArray();
        // 四大疵点占比
        double flawRateSum = 0.00;
        Integer flawCount = 0;
        for (FlawType flawType : FlawType.values()) {
            JSONObject jb = new JSONObject();
            ja.add(jb);
            jb.put("flawName", flawType.getName());
            if (CollUtil.isEmpty(overhaulFlawList)) {
                // 占比
                jb.put("rate", 0);
                // 疵点返修数量
                jb.put("count", 0);
                continue;
            }
            List<OverhaulFlaw> thisFlawList = overhaulFlawList.stream().filter(item -> flawType.getId().equals(item.getFlawId())).collect(Collectors.toList());
            int thisFlawNum = thisFlawList.size();
            flawCount += thisFlawNum;
            double rate = NumberUtil.div(thisFlawNum, overhaulFlawList.size(), 2);
            flawRateSum += rate;
            // 占比
            jb.put("rate", rate);
            // 疵点返修数量
            jb.put("count", thisFlawNum);
        }
        // 其他疵点占比
        JSONObject otherJb = new JSONObject();
        ja.add(otherJb);
        otherJb.put("flawName", "其他");
        // 其他占比 = 100-四大疵点占比
        otherJb.put("rate", (double) 100 - flawRateSum);
        otherJb.put("count", CollUtil.isEmpty(overhaulFlawList) ? 0 : overhaulFlawList.size() - flawCount);
        resultJb.put("pieView", ja);

        /** 3、瑕疵信息表格 */
        if (CollUtil.isEmpty(overhaulFlawList)) {
            return resultJb;
        }
        //获取吊挂返修处理统计表并获取键值对
        List<OverhaulStatistics> overhaulStatistics = overhaulStatisticsBiz.queryList(OverhaulStatisticsQueryDto.builder()
                .lineId(lineId).reportDate(day).build());
        Map<String, List<OverhaulStatistics>> statisticsMap = new HashMap<>();
        if (CollUtil.isNotEmpty(overhaulStatistics)) {
            statisticsMap = overhaulStatistics.stream().collect(Collectors.groupingBy(i -> i.getModelCode() + "-" + i.getProcessId()));
        }
        // 按工序分组
        Map<String, List<OverhaulFlaw>> flawByProcessMap = overhaulFlawList.stream().collect(Collectors.groupingBy(i->i.getModelCode() + "-" + i.getProcessLibId()));
        JSONArray flawTableJa = new JSONArray();
        JSONArray finalFlawTableJa = flawTableJa;
        Map<String, List<OverhaulStatistics>> finalStatisticsMap = statisticsMap;
        flawByProcessMap.forEach((tmpParam, list) -> {
//            List<OverhaulFlaw> notFinishList = list.stream().filter(item -> item.getFinishStatus().equals(Boolean.FALSE)).toList();
            boolean zeroFlag = true;
            OverhaulFlaw overhaulFlaw = list.get(0);
            JSONObject jb = new JSONObject();
            jb.put("modelCode", overhaulFlaw.getModelCode());
            jb.put("processId", overhaulFlaw.getProcessLibId());
            jb.put("processCode", overhaulFlaw.getProcessLibCode());
            jb.put("processName", overhaulFlaw.getProcessLibName());
            JSONArray bedProcessUser = new JSONArray();
            list.stream().collect(Collectors.groupingBy(i->i.getStationCode() + i.getUserId())).forEach((stationUser, tmpList)->{
                OverhaulFlaw tmpStationUser = tmpList.get(0);
                JSONObject tmpUser = new JSONObject();
                tmpUser.put("stationCode", tmpStationUser.getStationCode());
                tmpUser.put("userName", tmpStationUser.getUserName());
                tmpUser.put("reWorkCount", tmpList.size());
                bedProcessUser.add(tmpUser);
            });
            jb.put("stationList", bedProcessUser);
            jb.put("count", list.size());
            if (CollUtil.isNotEmpty(finalStatisticsMap) && finalStatisticsMap.containsKey(tmpParam)) {
                List<OverhaulStatistics> tmpStatistics = finalStatisticsMap.get(tmpParam);
                int tmpStatisticsCount = tmpStatistics.stream().mapToInt(OverhaulStatistics::getHandleOverhaulNum).sum();
                jb.put("statisticsCount", list.size() - tmpStatisticsCount);
                if (list.size() - tmpStatisticsCount == 0) {
                    zeroFlag = false;
                }
            }else {
                jb.put("statisticsCount", list.size());
            }
            jb.put("state", "待解决");
            if (zeroFlag) {
                finalFlawTableJa.add(jb);
            }
        });
        // 按次数降序
        flawTableJa = flawTableJa.stream().sorted(Comparator.comparingInt(e -> JSONObject.parseObject(e.toString()).getInteger("count")).reversed()).collect(Collectors.toCollection(JSONArray::new));
        resultJb.put("flawList", flawTableJa);
        return resultJb;
    }


    /**
     * 按日查询工序返修次数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OverhaulFlowProcessViewDto }>
     */
    @Override
    public List<OverhaulFlowProcessViewDto> queryFlawAnalysisProcessByDay(OverhaulFlawAssistQueryDto queryDto) {
        List<String> lineIdList = ClassRoom.getAllLineId();
        LocalDate day = queryDto.getDay();
        List<Line> lineList = lineBiz.queryList(HangerLineQueryDto.builder().idList(lineIdList).build());
        if (CollUtil.isEmpty(lineList)) {
            throw new ServiceException("未找到当前班组");
        }
        Map<String, Line> lineMap = new HashMap<>();
        if (CollUtil.isNotEmpty(lineList)) {
            lineMap = lineList.stream().collect(Collectors.toMap(Line::getId, Function.identity()));
        }
        // 获取瑕疵次数
        List<OverhaulFlawViewDto> overhaulFlawList = overhaulFlawBiz.getOverhaulFlawByLineIdAndCreateTime(OverhaulFlawQueryDto.builder()
                .lineIdList(lineIdList)
                .startCreateTime(day.atTime(0, 0, 0))
                .endCreateTime(day.atTime(23, 59, 59))
                .build());
        if (CollUtil.isEmpty(overhaulFlawList)) {
            return null;
        }
        //获取吊挂返修处理统计表并获取键值对
        List<OverhaulStatistics> overhaulStatistics = overhaulStatisticsBiz.queryList(OverhaulStatisticsQueryDto.builder()
                .lineIdList(lineIdList).reportDate(day).build());
        Map<String, List<OverhaulStatistics>> statisticsMap = new HashMap<>();
        if (CollUtil.isNotEmpty(overhaulStatistics)) {
            statisticsMap = overhaulStatistics.stream().collect(Collectors.groupingBy(OverhaulStatistics::getLineId));
        }
        List<OverhaulFlowProcessViewDto> returnList = new ArrayList<>();
        //产线维度
        Map<String, Line> finalLineMap = lineMap;
        Map<String, List<OverhaulStatistics>> finalStatisticsMap = statisticsMap;
        overhaulFlawList.stream().collect(Collectors.groupingBy(OverhaulFlawViewDto::getLineId)).forEach((lineId, tmpList)->{
            //获取处理统计表的键值对
            Map<String, List<OverhaulStatistics>> tmpStatisticsMap;
            if (CollUtil.isNotEmpty(finalStatisticsMap) && finalStatisticsMap.containsKey(lineId)) {
                List<OverhaulStatistics> tmpStatistics = finalStatisticsMap.get(lineId);
                if (CollUtil.isNotEmpty(tmpStatistics)) {
                    tmpStatisticsMap = tmpStatistics.stream().collect(Collectors.groupingBy(i -> i.getModelCode() + "-" + i.getProcessId()));
                } else {
                    tmpStatisticsMap = new HashMap<>();
                }
            } else {
                tmpStatisticsMap = new HashMap<>();
            }
            //工序维度
//            tmpList.stream().collect(Collectors.groupingBy(i->i.getModelCode() + "-" + i.getProcessLibId())).forEach((tmpParam, tmpProcessList)->{
            tmpList.forEach(overhaulFlaw -> {
                boolean zeroFlag = true;
                OverhaulFlowProcessViewDto tmpView = new OverhaulFlowProcessViewDto();
                tmpView.setLineId(overhaulFlaw.getLineId());
                if (CollUtil.isNotEmpty(finalLineMap) && finalLineMap.containsKey(overhaulFlaw.getLineId())) {
                    tmpView.setLineName(finalLineMap.get(overhaulFlaw.getLineId()).getLineName());
                }
                tmpView.setProcessId(overhaulFlaw.getProcessLibId());
                tmpView.setProcessName(overhaulFlaw.getProcessLibName());
                tmpView.setProcessCode(overhaulFlaw.getProcessLibCode());
                tmpView.setCount(overhaulFlaw.getSize());
                if (CollUtil.isNotEmpty(tmpStatisticsMap) && tmpStatisticsMap.containsKey(overhaulFlaw.getModelCode() + "-" + overhaulFlaw.getProcessLibId())) {
                    List<OverhaulStatistics> tmpStatistics = tmpStatisticsMap.get(overhaulFlaw.getModelCode() + "-" + overhaulFlaw.getProcessLibId());
                    int tmpStatisticsCount = tmpStatistics.stream().mapToInt(OverhaulStatistics::getHandleOverhaulNum).sum();
                    tmpView.setStatisticsCount(overhaulFlaw.getSize() - tmpStatisticsCount);
                    if (overhaulFlaw.getSize() - tmpStatisticsCount == 0) {
                        zeroFlag = false;
                    }
                }else {
                    tmpView.setStatisticsCount(overhaulFlaw.getSize());
                }
                tmpView.setState("待解决");
                if (zeroFlag) {
                    returnList.add(tmpView);
                }
            });
        });
        return returnList;
    }

    /**
     * 检修疵点记录表分页查询
     */
    @Override
    public PageInfo<OverhaulFlawViewDto> queryOverhaulFlawPage(OverhaulFlawQueryDto queryOverhaulFlawDto) {
        PageInfo<OverhaulFlawViewDto> overhaulFlawViewDtoPageInfo = overhaulFlawBiz.queryOverhaulFlawPage(queryOverhaulFlawDto);
        if (Objects.isNull(overhaulFlawViewDtoPageInfo)) {
            return null;
        }
        Map<String, String> userNameMap = userClient
                .queryList(new AccountUserQueryDto())
                .stream()
                .collect(Collectors.toMap(AccountUserViewDto::getId, AccountUserViewDto::getName));
        Map<String, String> stationNameMap = stationBiz
                .queryList(new HangerStationQueryDto())
                .stream()
                .collect(Collectors.toMap(Station::getId, Station::getStationName));

        for (OverhaulFlawViewDto overhaulFlawViewDto : overhaulFlawViewDtoPageInfo.getList()) {
            overhaulFlawViewDto.setFinishStatusName(overhaulFlawViewDto.getFinishStatus() ? "是" : "否");
            overhaulFlawViewDto.setStationName(stationNameMap.get(overhaulFlawViewDto.getStationId()));
            overhaulFlawViewDto.setUserName(userNameMap.getOrDefault(overhaulFlawViewDto.getUserId(), ""));
        }
        return overhaulFlawViewDtoPageInfo;
    }

    /**
     * 导出瑕疵检修记录表
     */
    @Override
    public void export(OverhaulFlawQueryDto queryVo2Dto, HttpServletResponse response) {
        List<OverhaulFlaw> overhaulFlaws = overhaulFlawBiz.queryList(queryVo2Dto);
        if (Objects.isNull(overhaulFlaws)) {
            throw new CheckedException("无数据导出");
        }
        Map<String, String> stationNameMap = stationBiz
                .queryList(new HangerStationQueryDto())
                .stream()
                .collect(Collectors.toMap(Station::getId, Station::getStationName));
        List<OverhaulFlawExportVo> list = new ArrayList<>();
        // 封装要导出的数据
        for (OverhaulFlaw overhaulFlaw : overhaulFlaws) {
            OverhaulFlawExportVo overhaulExportVo = OverhaulFlawExportVo
                    .builder()
                    .processLibName(overhaulFlaw.getProcessLibName())
                    .processLibCode(overhaulFlaw.getProcessLibCode())
                    .sortNum(overhaulFlaw.getSortNum())
                    .flawName(overhaulFlaw.getFlawName())
                    .flawCode(overhaulFlaw.getFlawCode())
                    .finishStatusName(overhaulFlaw.getFinishStatus() ? "是" : "否")
                    .stationName(stationNameMap.get(overhaulFlaw.getStationId()))
                    .createName(overhaulFlaw.getCreateName())
                    .createTime(overhaulFlaw.getCreateTime())
                    .updateName(overhaulFlaw.getUpdateName())
                    .updateTime(overhaulFlaw.getUpdateTime())
                    .build();

            list.add(overhaulExportVo);
        }
        //导出数据
        ExcelUtil.exportExcel(list, "瑕疵检修记录表导出", OverhaulFlawExportVo.class, response);
    }

    /**
     * 根据款号查询当日四大项返修合格率
     *
     * @param modelcode
     * @param startDateTime
     * @param endDateTime
     * @return
     */
    @Override
    public Map<String, Integer> queryModelCodeDayFlawTestRate(List<String> modelcode, LocalDateTime startDateTime, LocalDateTime endDateTime) {
        Map<String, Integer> flawMap = new HashMap<>();
        List<String> flawTxId = new ArrayList<>();
        flawTxId.add("1731912576795226114");
        flawTxId.add("1731912518926413825");
        flawTxId.add("1731912466619248641");
        flawTxId.add("1731912397635530754");
        OverhaulFlawQueryDto queryTxDto = OverhaulFlawQueryDto.builder()
                .flawIdList(flawTxId)
                .startCreateTime(startDateTime)
                .endCreateTime(endDateTime)
                .modelCodeList(modelcode)
                .build();
        List<OverhaulFlaw> flawTxList = overhaulFlawBiz.queryList(queryTxDto);

        Map<String, List<OverhaulFlaw>> modelCodeMap = flawTxList.stream().collect(Collectors.groupingBy(OverhaulFlaw::getModelCode));

        int flawTxNum = 0;
        int flawLbNum = 0;
        int flawCzNum = 0;
        int flawBkNum = 0;
        for (String modelCode : modelCodeMap.keySet()) {
            List<OverhaulFlaw> overhaulFlaws = modelCodeMap.get(modelCode);
            // 脱线
            flawTxNum = Math.toIntExact(overhaulFlaws.stream()
                    .filter(flaw -> flaw.getId().equals("1731912576795226114"))
                    .count());
            // 漏标
            flawLbNum = Math.toIntExact(overhaulFlaws.stream()
                    .filter(flaw -> flaw.getId().equals("1731912518926413825"))
                    .count());
            // 车住
            flawCzNum = Math.toIntExact(overhaulFlaws.stream()
                    .filter(flaw -> flaw.getId().equals("1731912466619248641"))
                    .count());
            // 爆口
            flawBkNum = Math.toIntExact(overhaulFlaws.stream()
                    .filter(flaw -> flaw.getId().equals("1731912397635530754"))
                    .count());

            // 总疵点数
            int flawNum = flawBkNum + flawCzNum + flawLbNum + flawTxNum;

            YieldDayQueryDto queryDto = YieldDayQueryDto.builder()
                    .modelCode(modelCode)
                    .startDayDate(startDateTime.toLocalDate())
                    .endDayDate(endDateTime.toLocalDate())
                    .eqProcessLibCode("J01")
                    .build();

            // 合格数
            List<YieldDay> yieldDayList = yieldDayService.queryList(queryDto);
            int flawHgNum = 0;
            if (CollUtil.isNotEmpty(yieldDayList)) {
                flawHgNum = yieldDayList.stream().mapToInt(YieldDay::getDayNum).sum();
            }

            if (flawHgNum == 0) {
                flawHgNum = 500 + flawNum;
            } else if (flawHgNum <= flawNum) {
                flawHgNum = flawHgNum * 3;
            }
            // 总产量
            Integer quantityNum = flawNum + flawHgNum;
            if (quantityNum.compareTo(0) <= 0) {
                return flawMap;
            }
            // 封装前端返回数据
            int flawTxRate = 0;
            if (flawTxNum > 0) {
                flawTxRate = flawTxNum * 100 / quantityNum;
            }
            int flawCzRate = 0;
            if (flawCzNum > 0) {
                flawCzRate = flawCzNum * 100 / quantityNum;
            }
            int flawBkRate = 0;
            if (flawBkNum > 0) {
                flawBkRate = flawBkNum * 100 / quantityNum;
            }
            int flawLbRate = 0;
            if (flawLbNum > 0) {
                flawLbRate = flawLbNum * 100 / quantityNum;
            }
            flawMap.put(modelCode, 100 - flawTxRate - flawCzRate - flawBkRate - flawLbRate);
        }
        return flawMap;
    }

    /**
     * 根据衣架ID查询单件流已做和未做的质检工序信息
     *
     * @param carrierId 衣架ID
     * @return 衣架号对应单件流工序信息
     */
    @Override
    public List<OverhaulFlaw> queryOverhaulFlawsByCarrierId(String carrierId) {
        List<OverhaulFlaw> overhaulFlawList = new ArrayList<>();

        // 1.根据衣架号查询对应衣架列表信息
        Carrier carrier = carrierBiz.queryById(carrierId);

        if (!Optional.ofNullable(carrier).isPresent()) {
            throw new ServiceException("衣架信息不存在");
        }
        // 2.根据衣架当前对应的单件流ID查询单件流信息
        SingleFlow singleFlow = singleFlowBiz.queryById(carrier.getSingleFlowId());

        if (!Optional.ofNullable(singleFlow).isPresent()) {
            throw new ServiceException("衣架对应的单件流信息不存在");
        }
        // 3.根据衣架编号和单件流ID查询对应质检信息
        OverhaulQueryDto queryOverhaulDto = OverhaulQueryDto.builder()
                .eqCarrierCode(carrier.getCode())
                .eqSingleFlowId(singleFlow.getId())
                .build();
        Overhaul overhaul = overhaulBiz.queryByModel(queryOverhaulDto);

        if (!Optional.ofNullable(overhaul).isPresent()) {
            return overhaulFlawList;
        }
        // 4.根据质检id查询对应质检工序信息
        OverhaulFlawQueryDto overhaulFlawDto = new OverhaulFlawQueryDto();
        overhaulFlawDto.setOverhaulId(overhaul.getId());
        overhaulFlawDto.setSortColumn("-sortNum");
        overhaulFlawList = overhaulFlawBiz.queryList(overhaulFlawDto);

        // 5.返回质检工序信息
        return overhaulFlawList;
    }
    /**
     * @Description: 瑕疵的检修件数
     * @Author: sxm
     * @Date: 2024/4/7 16:33
     */
    private List<Overhaul> queryToDayFlaw(List<String> lineIdList, LocalDateTime startTime, LocalDateTime endTime, Integer overhaulType) {
        // 默认组检
        if (overhaulType == null) {
            overhaulType = OverhaulType.GROP.getCode();
        }
        OverhaulQueryDto queryBkDto = OverhaulQueryDto.builder()
//                .flawIdList(FlawType.getFlawIdList())
                .lineIdList(lineIdList)
                .startCreateTime(LocalDateTimeUtil.getDayStart(startTime))
                .endCreateTime(LocalDateTimeUtil.getDayEnd(endTime))
                .overhaulType(overhaulType)
                .build();

        return overhaulBiz.queryList(queryBkDto);
    }
    /**
     * @Description: 瑕疵的检修次数数据
     * @Author: sxm
     * @Date: 2024/4/7 16:33
     */
    private List<OverhaulFlaw> queryToDayFlawCount(List<String> lineIdList, LocalDateTime startTime, LocalDateTime endTime) {
        OverhaulFlawQueryDto queryBkDto = OverhaulFlawQueryDto.builder()
//                .flawIdList(FlawType.getFlawIdList())
                .lineIdList(lineIdList)
                .startCreateTime(LocalDateTimeUtil.getDayStart(startTime))
                .endCreateTime(LocalDateTimeUtil.getDayEnd(endTime))
                .build();

        return overhaulFlawBiz.queryList(queryBkDto);
    }
    /**
     * @Description: 获取合格率
     * @Author: sxm
     * @Date: 2024/4/8 11:25
     */
    private Integer getYieldRate(Integer flawHgNum, Integer flawNum) {
        /* 移动端要求真实 ==!
        if (flawHgNum == 0) {
            flawHgNum = 500 + flawNum;
        } else if (flawHgNum <= flawNum) {
            flawHgNum = flawHgNum * 3;
        }*/
        // 总产量
        int quantityNum = flawNum + flawHgNum;

        if (quantityNum == 0) {
            return 0;
        }
        // 合格率
        return flawHgNum * 100 / quantityNum;
    }
}
