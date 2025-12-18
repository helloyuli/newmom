package com.cnatii.mom.third.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSON;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.data.client.DataCalendarSettingClient;
import com.cnatii.mom.common.data.dto.query.CalendarSettingQueryDto;
import com.cnatii.mom.common.data.dto.view.CalendarSettingViewDto;
import com.cnatii.mom.common.enums.system.*;
import com.cnatii.mom.common.hanger.client.HangerLineDeptClient;
import com.cnatii.mom.common.hanger.client.OverhaulFlawClient;
import com.cnatii.mom.common.hanger.client.YieldDayClient;
import com.cnatii.mom.common.hanger.dto.query.LineDeptQueryDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulFlawAssistQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldAnalysisInfoQueryDto;
import com.cnatii.mom.common.hanger.dto.view.LineDeptViewDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlowByDayViewDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlowProcessViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldAnalysisViewDto;
import com.cnatii.mom.common.product.client.ProductCalendarSettingDeptClient;
import com.cnatii.mom.common.product.dto.query.CalendarSettingDeptQueryDto;
import com.cnatii.mom.common.product.dto.view.CalendarSettingDeptViewDto;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.client.WarningRoleClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.common.system.dto.modify.WarningRoleModifyDto;
import com.cnatii.mom.common.system.dto.query.WarningRoleQueryDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleTimeViewDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleViewDto;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 预警规则定时任务
 *
 * @author WangY
 * @date 2024/08/06
 */
@Slf4j
@Component
public class WarningRoleJob {

    @Resource
    private WarningRoleClient warningRoleClient;

    @Resource
    private YieldDayClient yieldDayClient;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private MessageClient messageClient;

    @Resource
    private HangerLineDeptClient hangerLineDeptClient;

    @Resource
    private ProductCalendarSettingDeptClient productCalendarSettingDeptClient;

    @Resource
    private OverhaulFlawClient overhaulFlawClient;

    @Resource
    private DataCalendarSettingClient dataCalendarSettingClient;

    /**
     * 班组品质预警定时任务
     */
    @XxlJob("groupWarningJob")
    public void groupWarningJob() {
        XxlJobHelper.log("班组品质预警规则开始");
        //1. 查询预警规则
        WarningRoleViewDto warningRoleViewDto = warningRoleClient.queryByRoleCode(WarningRoleQueryDto.builder().roleCode(WarningRoleEnum.GROUP_WARNING.getCode()).build());
        if (warningRoleViewDto == null) {
            XxlJobHelper.log("查询不到对应的班组品质预警规则");
            throw new CheckedException("查询不到对应的班组品质预警规则");
        }
        //2. 根据上次提醒时间以及提醒周期判断是否需要提醒
        if (computeNotice(warningRoleViewDto)) {
            XxlJobHelper.log("提醒时间未到，不做提醒");
            return;
        }
        //获取时间间隔
        NoticeTimeSpace timeSpace = getNoticeTimeSpace(warningRoleViewDto);

        //3. 查询业务数据拼装提醒参数
        OverhaulFlawAssistQueryDto selectParam = OverhaulFlawAssistQueryDto.builder().day(LocalDate.now()).build();
        List<OverhaulFlowByDayViewDto> beforeList = overhaulFlawClient.queryFlowAnalysisByDay(selectParam);
        //3.0.1获取查询出来的所有产线，产线的上班情况统计并进行筛选
        List<String> list = beforeList.stream().map(OverhaulFlowByDayViewDto::getLineId).toList();
        //3.0.2 产线是否上班筛选
        List<String> lineIdList = getStartWorkLineIdList(list);
        if (CollUtil.isEmpty(lineIdList)) {
            XxlJobHelper.log("没有产线上班，不做提醒");
            return;
        }
        //3.1 班组品质预警规则:合格率倒数
        String finishRate = warningRoleViewDto.getRoleItem().getString(GroupWarningRoleItem.INVERSE_PASS_RATE.getCode());
        //3.2 业务数据进行筛选
        List<OverhaulFlowByDayViewDto> afterList = beforeList.stream().filter(i -> lineIdList.contains(i.getLineId()))
                .sorted(Comparator.comparing(OverhaulFlowByDayViewDto::getRate)).limit(Integer.parseInt(finishRate)).toList();
        if (CollUtil.isEmpty(afterList)) {
            XxlJobHelper.log("没有符合预警规则的产线，不做提醒");
            return;
        }
        List<String> afterLineIdList = afterList.stream().map(OverhaulFlowByDayViewDto::getLineId).toList();
        selectParam.setLineIdList(afterLineIdList);
        //拼装正文列表
        List<NoticeCount> noticeCountList = new ArrayList<>();
        for (OverhaulFlowByDayViewDto viewDto : afterList) {
            noticeCountList.add(new NoticeCount(viewDto.getLineName(), viewDto.getRate()));
        }
        //3.4 获取通知用户
        List<String> noticeUser = getNoticeUser(warningRoleViewDto.getNoticeTeamLeaderFlag(), afterLineIdList, warningRoleViewDto.getNoticeUser(), warningRoleViewDto.getNoticePost());
        //4. 调用提醒方法
        MessageAddDto messageAddDto = getGroupWarningMessageAdd(warningRoleViewDto.getTenantId(), JSON.toJSONString(selectParam), timeSpace.startTime, timeSpace.endTime, noticeCountList, noticeUser,
                WarningRoleEnum.GROUP_WARNING.getCode(), warningRoleViewDto.getWarningCycleUnit(), finishRate);
        //4.1 发送消息
        messageClient.warningNotice(messageAddDto);
        //5. 回写提醒时间
        warningRoleClient.updateLastWarningTime(WarningRoleModifyDto.builder().id(warningRoleViewDto.getId()).build());
    }


    /**
     * 工序品质预警定时任务
     */
    @XxlJob("processWarningJob")
    public void processWarningJob() {
        XxlJobHelper.log("工序品质预警规则开始");
        //1. 查询预警规则
        WarningRoleViewDto warningRoleViewDto = warningRoleClient.queryByRoleCode(WarningRoleQueryDto.builder().roleCode(WarningRoleEnum.PROCESS_WARNING.getCode()).build());
        if (warningRoleViewDto == null) {
            XxlJobHelper.log("查询不到对应的工序品质预警规则");
            throw new CheckedException("查询不到对应的工序品质预警规则");
        }
        //2. 根据上次提醒时间以及提醒周期判断是否需要提醒
        if (computeNotice(warningRoleViewDto)) {
            XxlJobHelper.log("不符合提醒规则，当次不做预警");
            return;
        }
        //获取时间间隔
        NoticeTimeSpace timeSpace = getNoticeTimeSpace(warningRoleViewDto);

        //3. 查询业务数据拼装提醒参数
        OverhaulFlawAssistQueryDto selectParam = OverhaulFlawAssistQueryDto.builder().day(LocalDate.now()).build();
        List<OverhaulFlowProcessViewDto> beforeList = overhaulFlawClient.queryFlawAnalysisProcessByDay(selectParam);
        if (CollUtil.isEmpty(beforeList)) {
            XxlJobHelper.log("没有查询到对应工序数据,不做提醒");
            return;
        }
        //3.0.1获取查询出来的所有产线，产线的上班情况统计并进行筛选
        List<String> list = beforeList.stream().map(OverhaulFlowProcessViewDto::getLineId).toList();
        //3.0.2 产线是否上班筛选
        List<String> lineIdList = getStartWorkLineIdList(list);
        if (CollUtil.isEmpty(lineIdList)) {
            XxlJobHelper.log("没有产线上班,不做提醒");
            return;
        }
        //3.1 待处理返工次数
        String reworkCount = warningRoleViewDto.getRoleItem().getString(ProcessWarningRoleItem.REWORK_COUNT.getCode());
        //3.2 业务数据进行筛选
        List<OverhaulFlowProcessViewDto> afterList = beforeList.stream().filter(i -> lineIdList.contains(i.getLineId())).toList();
        if (CollUtil.isEmpty(afterList)) {
            XxlJobHelper.log("没有符合预警条件的产线数据,不做提醒");
            return;
        }
        //这个是每组通知，所以按组来统计
        Map<String, List<OverhaulFlowProcessViewDto>> afterMap = afterList.stream().collect(Collectors.groupingBy(OverhaulFlowProcessViewDto::getLineId));

        //获取所有产线的id
        List<String> afterLineIdList = afterList.stream().map(OverhaulFlowProcessViewDto::getLineId).distinct().toList();
        //3.4 获取通知用户
        List<NoticeWorkNo> noticeUserByLine = getNoticeUserByLine(warningRoleViewDto.getNoticeTeamLeaderFlag(), afterLineIdList, warningRoleViewDto.getNoticeUser(), warningRoleViewDto.getNoticePost());
        if (CollUtil.isNotEmpty(noticeUserByLine)) {
            for (NoticeWorkNo noticeWorkNo : noticeUserByLine) {
                if (CollUtil.isNotEmpty(noticeWorkNo.workNoList) && CollUtil.isNotEmpty(afterMap) && afterMap.containsKey(noticeWorkNo.lineId)) {
                    List<OverhaulFlowProcessViewDto> tmpAfterList = afterMap.get(noticeWorkNo.lineId);
                    List<OverhaulFlowProcessViewDto> noticeResult = tmpAfterList.stream().sorted(Comparator.comparing(OverhaulFlowProcessViewDto::getStatisticsCount, Comparator.reverseOrder())).limit(Long.parseLong(reworkCount)).toList();

                    //4. 调用提醒方法
                    selectParam.setLineId(noticeResult.get(0).getLineId());
                    selectParam.setLineName(noticeResult.get(0).getLineName());
                    MessageAddDto messageAddDto = getGroupWarningMessageAddByLine(warningRoleViewDto.getTenantId(), JSON.toJSONString(selectParam), timeSpace.startTime, timeSpace.endTime, noticeWorkNo.workNoList,
                            WarningRoleEnum.PROCESS_WARNING.getCode(), warningRoleViewDto.getWarningCycleUnit(), noticeResult, reworkCount);
                    //4.1 发送消息
                    messageClient.warningNotice(messageAddDto);

                }
            }
        }
        //5. 回写提醒时间
        warningRoleClient.updateLastWarningTime(WarningRoleModifyDto.builder().id(warningRoleViewDto.getId()).build());
    }


    /**
     * 班组达成率预警定时任务
     */
    @XxlJob("groupFinishWarningJob")
    public void groupFinishWarningJob() {
        XxlJobHelper.log("班组达成率预警规则开始");
        //1. 查询预警规则
        WarningRoleViewDto warningRoleViewDto = warningRoleClient.queryByRoleCode(WarningRoleQueryDto.builder().roleCode(WarningRoleEnum.GROUP_FINISH_WARNING.getCode()).build());
        if (warningRoleViewDto == null) {
            XxlJobHelper.log("查询不到对应的班组达成率预警规则");
            throw new CheckedException("查询不到对应的班组达成率预警规则");
        }
        //2. 根据上次提醒时间以及提醒周期判断是否需要提醒
        if (computeNotice(warningRoleViewDto)) {
            XxlJobHelper.log("不符合提醒规则，当次不做预警");
            return;
        }
        //获取时间间隔
        NoticeTimeSpace timeSpace = getNoticeTimeSpace(warningRoleViewDto);

        //3. 查询业务数据拼装提醒参数
        YieldAnalysisInfoQueryDto selectParam = YieldAnalysisInfoQueryDto.builder().day(LocalDate.now()).build();
        List<YieldAnalysisViewDto> beforeList = yieldDayClient.queryYieldAnalysisByDayV2(selectParam);
        if (CollUtil.isEmpty(beforeList)) {
            XxlJobHelper.log("没有数据，当次不做提醒");
            return;
        }
        //3.0.1获取查询出来的所有产线，产线的上班情况统计并进行筛选
        List<String> list = beforeList.stream().map(YieldAnalysisViewDto::getLineId).toList();
        //3.0.2 产线是否上班筛选
        List<String> lineIdList = getStartWorkLineIdList(list);
        if (CollUtil.isEmpty(lineIdList)) {
            XxlJobHelper.log("没有产线上班，不做提醒");
            return;
        }
        //3.1 取出班组达成率的标准
        String finishRate = warningRoleViewDto.getRoleItem().getString(GroupFinishWarningRoleItem.FINISH_RATE.getCode());
        //3.2 业务数据进行筛选
        List<YieldAnalysisViewDto> afterList = beforeList.stream().filter(i -> lineIdList.contains(i.getLineId()) &&
                new BigDecimal(finishRate).compareTo(i.getFinishRate()) > 0).toList();
        if (CollUtil.isEmpty(afterList)) {
            XxlJobHelper.log("没有产线符合预警的条件，不做提醒");
            return;
        }
        List<String> afterLineIdList = afterList.stream().map(YieldAnalysisViewDto::getLineId).toList();
        //拼装正文列表
        List<NoticeCount> noticeCountList = new ArrayList<>();
        for (YieldAnalysisViewDto yieldAnalysisViewDto : afterList) {
            noticeCountList.add(new NoticeCount(yieldAnalysisViewDto.getLineName(), yieldAnalysisViewDto.getFinishRate()));
        }
        //3.4 获取通知用户
        List<String> noticeUser = getNoticeUser(warningRoleViewDto.getNoticeTeamLeaderFlag(), afterLineIdList, warningRoleViewDto.getNoticeUser(), warningRoleViewDto.getNoticePost());
        //4. 调用提醒方法
        MessageAddDto messageAddDto = getGroupFinishWarningMessageAdd(warningRoleViewDto.getTenantId(), JSON.toJSONString(selectParam), timeSpace.startTime(), timeSpace.endTime(), noticeCountList,
                noticeUser, WarningRoleEnum.GROUP_FINISH_WARNING.getCode(), warningRoleViewDto.getWarningCycleUnit(), finishRate);
        //4.1 发送消息
        messageClient.warningNotice(messageAddDto);
        //5. 回写提醒时间
        warningRoleClient.updateLastWarningTime(WarningRoleModifyDto.builder().id(warningRoleViewDto.getId()).build());
    }

    /**
     * 获取通知时间空间
     *
     * @param warningRoleViewDto 警告角色视图dto
     * @return {@link NoticeTimeSpace }
     */
    private static NoticeTimeSpace getNoticeTimeSpace(WarningRoleViewDto warningRoleViewDto) {
        LocalDateTime startTime = null;
        LocalDateTime endTime = null;
        for (WarningRoleTimeViewDto viewDto : warningRoleViewDto.getTimeList()) {
            int startHour = viewDto.getStartTime().getHour();
            int endHour = viewDto.getEndTime().getHour();
            int currentHour = LocalTime.now().getHour();
            if (currentHour > startHour && currentHour <= endHour) {
                startTime = viewDto.getStartTime().atDate(LocalDate.now());
                endTime = viewDto.getEndTime().atDate(LocalDate.now());
                break;
            }
        }
        return new NoticeTimeSpace(startTime, endTime);
    }

    /**
     * 通知时间间隔元组
     *
     * @author WangY
     * @date 2024/08/12
     */
    private record NoticeTimeSpace(LocalDateTime startTime, LocalDateTime endTime) {
    }

    /**
     * 通知正文元组
     *
     * @author WangY
     * @date 2024/08/13
     */
    private record NoticeCount(String groupName, Object rate) {

    }

    /**
     * 根据产线得到不同通知的工号列表的元组
     *
     * @author WangY
     * @date 2024/08/13
     */
    private record NoticeWorkNo(String lineId, List<String> workNoList) {

    }


    /**
     * 计算是否通知
     *
     * @param warningRoleViewDto 警告角色视图dto
     * @return boolean
     */
    private boolean computeNotice(WarningRoleViewDto warningRoleViewDto) {
        if (Objects.equals(warningRoleViewDto.getOpenFlag(), BooleanEnum.YES.getIntCode())) {
            //必须要有时间间隔，否则不通知
            if (CollUtil.isEmpty(warningRoleViewDto.getTimeList())) {
                return true;
            }
            //计算时间间隔，如果不符合则不提醒
            return computeNoticeFlag(warningRoleViewDto);
        } else {
            return true;
        }
    }


    /**
     * 获取通知用户
     *
     * @param noticeTeamLeaderFlag 是否通知目标班组长(0-否,1-是)
     * @param afterLineIdList      行后id列表
     * @param noticeUser           通知用户主键列表
     * @param noticePost           通知岗位列表
     * @return {@link List }<{@link String }>
     */
    private List<String> getNoticeUser(Integer noticeTeamLeaderFlag, List<String> afterLineIdList, List<String> noticeUser, List<String> noticePost) {
        Set<String> noticeUserIdList = new HashSet<>();
        //1.暂时只通知指定用户和指定岗位班组长和产线暂无法关联 如果通知目标班组长,获取班组长的工号
        if (Objects.equals(BooleanEnum.YES.getCode().intValue(), noticeTeamLeaderFlag)) {
            List<LineDeptViewDto> deptList = hangerLineDeptClient.queryList(LineDeptQueryDto.builder().hangerLineIdList(afterLineIdList).build());
            if (CollUtil.isNotEmpty(deptList)) {
                noticeUserIdList.addAll(deptList.stream().map(LineDeptViewDto::getLeaderId).filter(StrUtil::isNotBlank).distinct().toList());
            }
        }
        //2. 获取指定用户的工号
        noticeUserIdList.addAll(noticeUser);
//        List<AccountUserViewDto> noticeUserList = accountUserClient.queryList(AccountUserQueryDto.builder()
//                .idList(new ArrayList<>(noticeUserIdList)).build());
//        if (CollUtil.isNotEmpty(noticeUserList)) {
//            noticeUserList.forEach(i -> noticeUserSet.add(i.getWorkNo()));
//        }
        //3. 获取指定岗位用户的工号
        if (CollUtil.isNotEmpty(noticePost)) {
            List<AccountUserViewDto> postUserList = accountUserClient.queryList(AccountUserQueryDto.builder().postIdList(noticePost).build());
            if (CollUtil.isNotEmpty(postUserList)) {
                noticeUserIdList.addAll(postUserList.stream().map(AccountUserViewDto::getId).toList());
            }
        }

        return new ArrayList<>(noticeUserIdList);
    }


    /**
     * 获取通知用户
     *
     * @param noticeTeamLeaderFlag 是否通知目标班组长(0-否,1-是)
     * @param afterLineIdList      行后id列表
     * @param noticeUser           通知用户主键列表
     * @param noticePost           通知岗位列表
     * @return {@link List }<{@link String }>
     */
    private List<NoticeWorkNo> getNoticeUserByLine(Integer noticeTeamLeaderFlag, List<String> afterLineIdList, List<String> noticeUser, List<String> noticePost) {

        Map<String, List<LineDeptViewDto>> lineMap = null;
        //1.暂时只通知指定用户和指定岗位班组长和产线暂无法关联 如果通知目标班组长,获取班组长的工号
        if (Objects.equals(BooleanEnum.YES.getCode().intValue(), noticeTeamLeaderFlag)) {
            List<LineDeptViewDto> deptList = hangerLineDeptClient.queryList(LineDeptQueryDto.builder().hangerLineIdList(afterLineIdList).build());
            if (CollUtil.isNotEmpty(deptList)) {
                lineMap = deptList.stream().collect(Collectors.groupingBy(LineDeptViewDto::getHangerLineId));
            }
        }
        //2. 获取指定用户的工号
        Set<String> noticeUserIdSet = new HashSet<>(noticeUser);
        //3. 获取指定岗位用户的工号
        if (CollUtil.isNotEmpty(noticePost)) {
            List<AccountUserViewDto> postUserList = accountUserClient.queryList(AccountUserQueryDto.builder().postIdList(noticePost).build());
            if (CollUtil.isNotEmpty(postUserList)) {
                noticeUserIdSet.addAll(postUserList.stream().map(AccountUserViewDto::getId).toList());
            }
        }
        List<NoticeWorkNo> noticeWorkNoList = new ArrayList<>();
        for (String lineId : afterLineIdList) {
            //加入公共通知的用户
            Set<String> lineNoticeUserSet = new HashSet<>(noticeUserIdSet);
            //加入当前组通知的用户
            if (CollUtil.isNotEmpty(lineMap) && lineMap.containsKey(lineId)) {
                List<LineDeptViewDto> lineDeptList = lineMap.get(lineId);
                List<String> tmpNoticeUserIdList = lineDeptList.stream().map(LineDeptViewDto::getLeaderId).filter(StrUtil::isNotBlank).toList();
                lineNoticeUserSet.addAll(tmpNoticeUserIdList);
            }
            noticeWorkNoList.add(new NoticeWorkNo(lineId, new ArrayList<>(lineNoticeUserSet)));
        }
        return noticeWorkNoList;
    }

    /**
     * 获取开始工作线id列表
     *
     * @param lineIdList 产线主键列表
     * @return {@link List }<{@link String }>
     */
    private List<String> getStartWorkLineIdList(List<String> lineIdList) {
        List<String> workLineIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(lineIdList)) {
            //1. 查询产线
            //2. 通过产线ID获取班组ID
            List<LineDeptViewDto> lineDeptList = hangerLineDeptClient.queryList(LineDeptQueryDto.builder().hangerLineIdList(lineIdList).build());
            if (CollUtil.isNotEmpty(lineDeptList)) {
                List<String> deptIdList = lineDeptList.stream().map(LineDeptViewDto::getDeptId).distinct().toList();
                Map<String, CalendarSettingDeptViewDto> calendarDeptMap = null;
                if (CollUtil.isNotEmpty(deptIdList)) {
                    //3. 获取班组的键值对
                    List<CalendarSettingDeptViewDto> calendar = productCalendarSettingDeptClient.queryList(CalendarSettingDeptQueryDto.builder()
                            .accountDeptIdList(deptIdList).solarCalendarTime(LocalDate.now()).build());

                    if (CollUtil.isNotEmpty(calendar)) {
                        calendarDeptMap = calendar.stream().collect(Collectors.toMap(CalendarSettingDeptViewDto::getAccountDeptId, Function.identity()));
                    }
                }
                //获取默认的日历
                List<CalendarSettingViewDto> defaultCalendar = dataCalendarSettingClient.queryList(CalendarSettingQueryDto.builder().startSolarCalendarTime(LocalDate.now()).build());
                CalendarSettingViewDto todayCalendar = null;
                if (CollUtil.isNotEmpty(defaultCalendar)) {
                    todayCalendar = defaultCalendar.get(0);
                }
                //通过不同产线分组，来获取上班
                Map<String, CalendarSettingDeptViewDto> finalCalendarDeptMap = calendarDeptMap;
                CalendarSettingViewDto finalTodayCalendar = todayCalendar;
                lineDeptList.stream().collect(Collectors.groupingBy(LineDeptViewDto::getHangerLineId)).forEach((lineId, tmpDeptList) -> {
                    for (LineDeptViewDto lineDeptViewDto : tmpDeptList) {
                        if (CollUtil.isNotEmpty(finalCalendarDeptMap) && finalCalendarDeptMap.containsKey(lineDeptViewDto.getDeptId())) {
                            CalendarSettingDeptViewDto calendarSettingDeptViewDto = finalCalendarDeptMap.get(lineDeptViewDto.getDeptId());
                            if (Objects.equals(BooleanEnum.NO.getBooleanCode(), calendarSettingDeptViewDto.getWorkStatus())) {
                                workLineIdList.add(lineId);
                            }
                        }
                        if (finalTodayCalendar != null) {
                            if (Objects.equals(BooleanEnum.NO.getBooleanCode(), finalTodayCalendar.getWorkStatus())) {
                                workLineIdList.add(lineId);
                            }
                        }
                    }
                });
            }
        }
        return workLineIdList.stream().distinct().toList();
    }


    /**
     * 获取组警告消息明细
     *
     * @param selectParam 选择参数
     * @param startTime   开始时间
     * @param endTime     结束时间
     * @param afterList   后列表
     * @param noticeUser  通知用户
     * @return {@link MessageAddDto }
     */
    private MessageAddDto getGroupWarningMessageAdd(String tenantId, String selectParam, LocalDateTime startTime, LocalDateTime endTime, List<NoticeCount> afterList,
                                                    List<String> noticeUser, String warningType, String warningCycleUnit, String finishRate) {
        MessageAddDto messageAddDto = new MessageAddDto();
        messageAddDto.setTenantId(tenantId);
        messageAddDto.setMsgType(MsgType.WARNING.getCode());
        messageAddDto.setWarningType(warningType);
        messageAddDto.setTopic(WarningRoleEnum.getNameByCode(warningType));
        messageAddDto.setSelectParams(selectParam);
        StringBuilder content = new StringBuilder();
        String timeSpace = LocalDateTimeUtil.format(startTime, "HH:mm:ss") + "-" + LocalDateTimeUtil.format(endTime, "HH:mm:ss");

        List<String> warningGroup = new ArrayList<>();
        if (CollUtil.isNotEmpty(afterList)) {
            for (NoticeCount yieldAnalysisViewDto : afterList) {
                warningGroup.add(yieldAnalysisViewDto.groupName + "(合格率:" + yieldAnalysisViewDto.rate + "%)");
            }
            content.append("时间段：");
            if (TimeSpace.HOUR.getCode().equals(warningCycleUnit)) {
                content.append(LocalDate.now()).append(" ").append(timeSpace);
            }
            if (TimeSpace.DAY.getCode().equals(warningCycleUnit)) {
                content.append(LocalDate.now());
            }
            content.append("\n");
            content.append("品质异常班组：");
            content.append(StrUtil.join(",", warningGroup));
        }
        messageAddDto.setContent(content.toString());
        StringBuilder dingTalkContent = new StringBuilder();
        warningGroup = new ArrayList<>();
        if (CollUtil.isNotEmpty(afterList)) {
            for (NoticeCount yieldAnalysisViewDto : afterList) {
                warningGroup.add(yieldAnalysisViewDto.groupName + "(合格率:" + yieldAnalysisViewDto.rate + "%)");
            }
            dingTalkContent.append("标题：班组品质率倒").append(finishRate).append("预警");
            dingTalkContent.append("时间段：");
            if (TimeSpace.HOUR.getCode().equals(warningCycleUnit)) {
                dingTalkContent.append(LocalDate.now()).append(" ").append(timeSpace);
            }
            if (TimeSpace.DAY.getCode().equals(warningCycleUnit)) {
                dingTalkContent.append(LocalDate.now());
            }
            dingTalkContent.append("\n");
            dingTalkContent.append("品质异常班组：");
            dingTalkContent.append(StrUtil.join(",", warningGroup));
        }
        messageAddDto.setDingTalkContent(dingTalkContent.toString());
        messageAddDto.setRecipientList(noticeUser);
        messageAddDto.setRecipient(StrUtil.join(",", noticeUser));
        messageAddDto.setChannelList(Arrays.asList(Channel.STATION_MAIL.getCode(), Channel.DING_TALK.getCode()));
        messageAddDto.setChannel(StrUtil.join(",", messageAddDto.getChannelList()));
        return messageAddDto;
    }

    /**
     * 获取组警告消息明细
     *
     * @param selectParam 选择参数
     * @param startTime   开始时间
     * @param endTime     结束时间
     * @param afterList   后列表
     * @param noticeUser  通知用户
     * @return {@link MessageAddDto }
     */
    private MessageAddDto getGroupFinishWarningMessageAdd(String tenantId, String selectParam, LocalDateTime startTime, LocalDateTime endTime, List<NoticeCount> afterList,
                                                          List<String> noticeUser, String warningType, String warningCycleUnit, String finishRate) {
        MessageAddDto messageAddDto = new MessageAddDto();
        messageAddDto.setTenantId(tenantId);
        messageAddDto.setMsgType(MsgType.WARNING.getCode());
        messageAddDto.setWarningType(warningType);
        messageAddDto.setTopic(WarningRoleEnum.getNameByCode(warningType));
        messageAddDto.setSelectParams(selectParam);
        StringBuilder content = new StringBuilder();
        String timeSpace = LocalDateTimeUtil.format(startTime, "HH:mm:ss") + "-" + LocalDateTimeUtil.format(endTime, "HH:mm:ss");

        List<String> warningGroup = new ArrayList<>();
        if (CollUtil.isNotEmpty(afterList)) {
            for (int i = 0; i < afterList.size(); i++) {
                if (i != 0 && i % 2 == 0) {
                    warningGroup.add(afterList.get(i).groupName + "(" + "达成率:" + afterList.get(i).rate + "%" + ")\n");
                } else {
                    warningGroup.add(afterList.get(i).groupName + "(" + "达成率:" + afterList.get(i).rate + "%" + ")");
                }
            }
            content.append("预警时间：");
            if (TimeSpace.HOUR.getCode().equals(warningCycleUnit)) {
                content.append(LocalDate.now()).append(" ").append(timeSpace).append(" ").append("目标达成率:").append(finishRate).append("%");
            }
            if (TimeSpace.DAY.getCode().equals(warningCycleUnit)) {
                content.append(LocalDate.now()).append(" ").append("目标达成率:").append(finishRate).append("%");
            }
            content.append("\n");
            content.append("当前目标达成不达标班组：");
            content.append(StrUtil.join(",", warningGroup));
        }
        messageAddDto.setContent(content.toString());
        StringBuilder dingTalkContent = new StringBuilder();
        warningGroup = new ArrayList<>();
        if (CollUtil.isNotEmpty(afterList)) {
            for (int i = 0; i < afterList.size(); i++) {
                if (i != 0 && i % 2 == 0) {
                    warningGroup.add(afterList.get(i).groupName + "(" + "达成率:" + afterList.get(i).rate + "%" + ")\n");
                } else {
                    warningGroup.add(afterList.get(i).groupName + "(" + "达成率:" + afterList.get(i).rate + "%" + ")");
                }
            }
            dingTalkContent.append("标题：目标达成率未达标班组预警");
            dingTalkContent.append("预警时间：");
            if (TimeSpace.HOUR.getCode().equals(warningCycleUnit)) {
                dingTalkContent.append(LocalDate.now()).append(" ").append(timeSpace).append(" ").append("目标达成率:").append(finishRate).append("%");
            }
            if (TimeSpace.DAY.getCode().equals(warningCycleUnit)) {
                dingTalkContent.append(LocalDate.now()).append(" ").append("目标达成率:").append(finishRate).append("%");
            }
            dingTalkContent.append("\n");
            dingTalkContent.append("当前目标达成不达标班组：");
            dingTalkContent.append("\n");
            dingTalkContent.append(StrUtil.join(",", warningGroup));
        }
        messageAddDto.setDingTalkContent(dingTalkContent.toString());
        messageAddDto.setRecipientList(noticeUser);
        messageAddDto.setRecipient(StrUtil.join(",", noticeUser));
        messageAddDto.setChannelList(Arrays.asList(Channel.STATION_MAIL.getCode(), Channel.DING_TALK.getCode()));
        messageAddDto.setChannel(StrUtil.join(",", messageAddDto.getChannelList()));
        return messageAddDto;
    }

    /**
     * 获取组警告消息明细
     *
     * @param selectParam 选择参数
     * @param startTime   开始时间
     * @param endTime     结束时间
     * @param noticeUser  通知用户
     * @return {@link MessageAddDto }
     */
    private MessageAddDto getGroupWarningMessageAddByLine(String tenantId, String selectParam, LocalDateTime startTime, LocalDateTime endTime, List<String> noticeUser, String warningType, String warningCycleUnit,
                                                          List<OverhaulFlowProcessViewDto> noticeResult, String reworkCount) {
        MessageAddDto messageAddDto = new MessageAddDto();
        messageAddDto.setTenantId(tenantId);
        messageAddDto.setMsgType(MsgType.WARNING.getCode());
        messageAddDto.setWarningType(warningType);
        messageAddDto.setTopic(WarningRoleEnum.getNameByCode(warningType));
        messageAddDto.setSelectParams(selectParam);
        StringBuilder content = new StringBuilder();
        String tmpTimeSpace = LocalDateTimeUtil.format(startTime, "HH:mm:ss") + "-" + LocalDateTimeUtil.format(endTime, "HH:mm:ss");

        List<String> warningGroup = new ArrayList<>();
        if (CollUtil.isNotEmpty(noticeResult)) {
            for (OverhaulFlowProcessViewDto tmpViewDto : noticeResult) {
                warningGroup.add(tmpViewDto.getProcessName() + "(返修数:" + tmpViewDto.getStatisticsCount() + ")");
            }
            content.append("时间段：");
            if (TimeSpace.DAY.getCode().equals(warningCycleUnit)) {
                content.append(LocalDate.now());
            }
            if (TimeSpace.HOUR.getCode().equals(warningCycleUnit)) {
                content.append(LocalDate.now()).append(" ").append(tmpTimeSpace);
            }
            content.append("\n");
            content.append("预警班组：");
            content.append(noticeResult.get(0).getLineName());
            content.append("\n");
            content.append("品质不良前").append(reworkCount).append("工序：");
            content.append(StrUtil.join("\n", warningGroup));
        }
        messageAddDto.setContent(content.toString());
        StringBuilder dingTalkContent = new StringBuilder();
        warningGroup = new ArrayList<>();
        if (CollUtil.isNotEmpty(noticeResult)) {
            for (OverhaulFlowProcessViewDto tmpViewDto : noticeResult) {
                warningGroup.add(tmpViewDto.getProcessName() + "(返修数:" + tmpViewDto.getStatisticsCount() + ")");
            }
            dingTalkContent.append(noticeResult.get(0).getLineName()).append("组工序返工前").append(reworkCount).append("预警\n");
            dingTalkContent.append("时间段：");
            if (TimeSpace.DAY.getCode().equals(warningCycleUnit)) {
                dingTalkContent.append(LocalDate.now());
            }
            if (TimeSpace.HOUR.getCode().equals(warningCycleUnit)) {
                dingTalkContent.append(LocalDate.now()).append(" ").append(tmpTimeSpace);
            }
            dingTalkContent.append("\n");
            dingTalkContent.append("工序品质预警:");
            dingTalkContent.append(StrUtil.join("\n", warningGroup));
        }
        messageAddDto.setDingTalkContent(dingTalkContent.toString());
        messageAddDto.setRecipientList(noticeUser);
        messageAddDto.setRecipient(StrUtil.join(",", noticeUser));
        messageAddDto.setChannelList(Arrays.asList(Channel.STATION_MAIL.getCode(), Channel.DING_TALK.getCode()));
        messageAddDto.setChannel(StrUtil.join(",", messageAddDto.getChannelList()));
        return messageAddDto;
    }

    /**
     * 计算通知标志
     *
     * @param warningRoleViewDto 警告角色视图dto
     */
    private Boolean computeNoticeFlag(WarningRoleViewDto warningRoleViewDto) {
        //预警周期间隔为天
        if (TimeSpace.DAY.getCode().equals(warningRoleViewDto.getWarningCycleUnit())) {
            //获取通知时间点
            LocalTime noticeTime = warningRoleViewDto.getTimeList().stream()
                    .filter(i -> i.getEndTime() != null)
                    .sorted(Comparator.comparing(WarningRoleTimeViewDto::getEndTime, Comparator.reverseOrder()))
                    .map(WarningRoleTimeViewDto::getEndTime).findFirst().orElse(null);
            //如果获取不到通知时间点，则返回true，不进行后续通知
            if (noticeTime == null) {
                return true;
            }
            //通知时间点和当前时间点对比，如果一致则通知
            if (Objects.equals(LocalTime.now().getHour(), noticeTime.getHour())) {
                return false;
            }
        }
        //预警周期为小时
        if (TimeSpace.HOUR.getCode().equals(warningRoleViewDto.getWarningCycleUnit())) {
            //计算所有时间区间的通知时间点
            Set<Integer> hourSet = new HashSet<>();
            for (WarningRoleTimeViewDto viewDto : warningRoleViewDto.getTimeList()) {
                computeNoticeTime(viewDto.getStartTime().atDate(LocalDate.now()), viewDto.getEndTime().atDate(LocalDate.now()), warningRoleViewDto.getWarningCycle(), hourSet);
            }
            return !CollUtil.isNotEmpty(hourSet) || !hourSet.contains(LocalTime.now().getHour());
        }
        return true;
    }


    /**
     * 计算通知时间,递归获取所有的通知时间点
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @param hourSet   小时设置
     */
    private void computeNoticeTime(LocalDateTime startTime, LocalDateTime endTime, Integer warningCycle, Set<Integer> hourSet) {
        LocalDateTime changeTime = LocalDateTimeUtil.offset(startTime, warningCycle, ChronoUnit.HOURS);
        if (changeTime.isAfter(endTime)) {
            hourSet.add(endTime.getHour());
            return;
        }
        hourSet.add(changeTime.getHour());
        computeNoticeTime(changeTime, endTime, warningCycle, hourSet);
    }

}
