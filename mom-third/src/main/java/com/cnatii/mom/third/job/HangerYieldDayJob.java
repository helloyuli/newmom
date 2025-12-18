package com.cnatii.mom.third.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
//import com.anta.ums.client.UmsClient;
//import com.anta.ums.client.consts.ChannelConst;
//import com.anta.ums.client.request.MsgChannelReq;
//import com.anta.ums.client.request.MsgTopicReq;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.data.client.DataBasicInfoConfigClient;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.crop.InspectTypeEnum;
import com.cnatii.mom.common.enums.data.BasicInfoConfigCodeEnum;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.enums.hanger.YieldApproveReportType;
import com.cnatii.mom.common.enums.hanger.YieldApproveStatus;
import com.cnatii.mom.common.enums.system.UmsTopic;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.client.HangerLineDeptClient;
import com.cnatii.mom.common.hanger.client.OutlineSumClient;
import com.cnatii.mom.common.hanger.client.YieldDayClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.query.LineDeptQueryDto;
import com.cnatii.mom.common.hanger.dto.query.OutlineSumQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.LineDeptViewDto;
import com.cnatii.mom.common.hanger.dto.view.OutlineSumViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayDetailDto;
import com.cnatii.mom.common.product.client.ModelAnalysisWagesArticleNoClient;
import com.cnatii.mom.common.product.client.ReportRecordClient;
import com.cnatii.mom.common.product.client.ReportRecordCropClient;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropQueryDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropUnSyncViewDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropViewDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.report.client.*;
import com.cnatii.mom.common.report.dto.add.YieldApproveAddDto;
import com.cnatii.mom.common.report.dto.modify.ReceiveLogSyncProductionDate;
import com.cnatii.mom.common.report.dto.view.HangerReceiveSummaryViewDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveGetUndoneDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveOutLineUndoneDto;
import com.cnatii.mom.common.third.dto.dingtalk.DingTalkRobotMessage;
import com.cnatii.mom.common.third.dto.dingtalk.DingTalkSendLinkParam;
import com.cnatii.mom.third.thirdparty.dingtalk.AtDingTalkClient;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 日产量汇总表统计表
 *
 * @author hcy
 */
@Component
@Slf4j
public class HangerYieldDayJob {
    @Resource
    private YieldDayClient yieldDayClient;
    @Resource
    private ReportRecordClient reportRecordClient;
    @Resource
    private ReportYieldApproveClient reportYieldApproveClient;
    @Resource
    private HangerLineClient lineClient;
    @Resource
    private HangerLineDeptClient lineDeptClient;
    @Resource
    private AccountDeptClient deptClient;
    @Resource
    private HangerReceiveSummaryClient hangerReceiveSummaryClient;
    @Resource
    private YieldApproveSummaryClient yieldApproveSummaryClient;
    @Resource
    private YieldApproveUserSummaryClient yieldApproveUserSummaryClient;
    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;
    @Resource
    private AtDingTalkClient atDingTalkClient;
    @Resource
    private ReportReceiveLogClient reportReceiveLogClient;
//    @Resource
//    private UmsClient umsClient;


    @Resource
    private OutlineSumClient outlineSumClient;
    @Resource
    private ModelAnalysisWagesArticleNoClient modelAnalysisWagesArticleNoClient;
    @Resource
    private ReportRecordCropClient reportRecordCropClient;

    /**
     * 车缝产量汇总重算
     */
    @XxlJob("YieldApproveSummaryInitJobHandler")
    public void YieldApproveSummaryInitJobHandler() {
        String articleNo = XxlJobHelper.getJobParam().trim();
        XxlJobHelper.log("重算货号为:{}的产量汇总", articleNo);
        yieldApproveSummaryClient.initSummary(articleNo);
        yieldApproveUserSummaryClient.initSummary(articleNo);
        XxlJobHelper.handleSuccess();
    }

    /**
     * 车缝产量上报情况钉钉通知
     */
    @XxlJob("YieldApproveSummaryNoticeJobHandler")
    public void YieldApproveSummaryNoticeJobHandler() {
        List<BasicInfoConfigDto> basicInfoConfigList = dataBasicInfoConfigClient.queryListByParentCode(TenantEnum.CHANGTING.getCode(), BasicInfoConfigCodeEnum.HANGEROWNER.getCode());
        if (CollUtil.isEmpty(basicInfoConfigList)) {
            XxlJobHelper.log("没有配置产量负责人，无需通知");
            return;
        }
        //待提交的通知
        List<YieldApproveGetUndoneDto> undoneList = reportYieldApproveClient.getUndoneList(TenantEnum.CHANGTING.getCode());
        if (CollUtil.isEmpty(undoneList)) {
            XxlJobHelper.log("没有未完成的报工，无需通知");
            return;
        }
        Map<String, List<YieldApproveGetUndoneDto>> undoList = undoneList.stream().filter(s -> YieldApproveStatus.INIT.getCode().equals(s.getApproveStatus()))
                .collect(Collectors.groupingBy(YieldApproveGetUndoneDto::getLineName));
        for (String lineName : undoList.keySet()) {
            BasicInfoConfigDto config = basicInfoConfigList.stream().filter(f -> lineName.equals(f.getName())).findFirst().orElse(null);
            if (config == null) {
                XxlJobHelper.log(lineName + "没有配置产量负责人，无需通知");
                return;
            }
            List<YieldApproveGetUndoneDto> yieldApproveGetUndoneDtos = undoList.get(lineName);
            StringBuilder sb = new StringBuilder();
            for (YieldApproveGetUndoneDto yieldApproveGetUndoneDto : yieldApproveGetUndoneDtos) {
                sb.append(yieldApproveGetUndoneDto.getPresentDate().format(DateTimeFormatter.ofPattern("MM月dd日"))).append(";");
            }
            XxlJobHelper.log("产线:{}有未提交的产量数据,日期:{}", lineName, sb.toString());
            try {

                List<String> userList = Arrays.stream(config.getCode().split(";")).toList();
                atDingTalkClient.sendLinkMsg(DingTalkSendLinkParam.builder()
                        .userList(userList)
                        .content(lineName + "有未提交的产量数据,日期:" + sb + "产量,请尽快提交")
                        .title("产量上报提醒")
                        .picUrl("https://gmom.anta.com/#/main")
                        .url("https://gmom.anta.com/#/main")
                        .build());
            } catch (Exception e) {
                XxlJobHelper.log("发送钉钉消息失败：" + e.getMessage());
            }
        }
        //unApproveNotice(undoneList);
    }

    /**
     * 车缝产量上报情况钉钉机器人通知
     */
    @XxlJob("YieldApproveSummaryRobotNoticeJobHandler")
    public void YieldApproveSummaryRobotNoticeJobHandler() {
        BasicInfoConfigDto configDto = dataBasicInfoConfigClient.queryDataByCode(TenantEnum.CHANGTING.getCode(), BasicInfoConfigCodeEnum.SEWINGROBOTBYCT.getCode());
        if (configDto == null) {
            XxlJobHelper.handleFail("没有配置机器人信息，无法推送通知");
            return;
        }
        //未完成的小组
        List<YieldApproveGetUndoneDto> undoneList = reportYieldApproveClient.getUndoneList(TenantEnum.CHANGTING.getCode());
        if (CollUtil.isEmpty(undoneList)) {
            XxlJobHelper.log("没有未完成的报工，无需通知");
            return;
        }
        List<BasicInfoConfigDto> basicInfoConfigList = dataBasicInfoConfigClient.queryListByParentCode(TenantEnum.CHANGTING.getCode(), BasicInfoConfigCodeEnum.HANGEROWNER.getCode());
        if (basicInfoConfigList == null) {
            basicInfoConfigList = new ArrayList<>();
        }
        //未上报的线内小组
        Map<String, List<YieldApproveGetUndoneDto>> undoList = undoneList.stream()
                .filter(s -> YieldApproveStatus.INIT.getCode().equals(s.getApproveStatus())
                        && YieldApproveReportType.IN_LINE.getCode().equals(s.getReportType()))
                .collect(Collectors.groupingBy(YieldApproveGetUndoneDto::getLineName));
        List<String> allUserList = new ArrayList<>();
        StringBuilder sbMessage = new StringBuilder();
        sbMessage.append(undoneList.size()).append(" 条线内报工未完成\n\n");
        //按照小组名称排序
        List<String> list = undoList.keySet().stream().sorted().toList();
        for (String lineName : list) {
            BasicInfoConfigDto config = basicInfoConfigList.stream().filter(f -> lineName.equals(f.getName())).findFirst().orElse(null);
            if (config != null) {
                List<String> userList = Arrays.stream(config.getCode().split(";")).toList();
                allUserList.addAll(userList);
            }
            List<YieldApproveGetUndoneDto> lineUndoneList = undoList.get(lineName);
            StringBuilder sb = new StringBuilder();
            for (YieldApproveGetUndoneDto yieldApproveGetUndoneDto : lineUndoneList) {
                sb.append(yieldApproveGetUndoneDto.getPresentDate().format(DateTimeFormatter.ofPattern("MM月dd日"))).append(";");
            }
            String message = String.format("产线: %s,条数: %d,具体日期:%s", lineName, lineUndoneList.size(), sb + "\n");
            XxlJobHelper.log(message);
            sbMessage.append(message);

        }
        //待审批的数量
        long count = undoneList.stream().filter(s -> YieldApproveStatus.SUBMIT.getCode().equals(s.getApproveStatus()))
                .count();
        if (count != 0) {
            //添加审批人提醒
            List<BasicInfoConfigDto> userData = dataBasicInfoConfigClient.queryListByParentCode(TenantEnum.CHANGTING.getCode(), BasicInfoConfigCodeEnum.HANGERAPPROVEUSERLIST.getCode());
            if (CollUtil.isNotEmpty(userData)) {
                BasicInfoConfigDto config = userData.get(0);
                List<String> userList = Arrays.stream(config.getCode().split(";")).toList();
                allUserList.addAll(userList);
            }
            sbMessage.append("待审核条数:").append(count).append(",请尽快审核");
        }
        if (!sbMessage.isEmpty()) {
            allUserList = allUserList.stream().distinct().toList();
            DingTalkRobotMessage build = new DingTalkRobotMessage().builder()
                    .token(configDto.getExdStr1())
                    .secret(configDto.getExdStr2())
                    .title("产量未上报提醒")
                    .content(sbMessage.toString())
                    .userList(allUserList).build();
            try {
                atDingTalkClient.sendRobotTextMessage(build);
            } catch (Exception e) {
                XxlJobHelper.handleFail("发送钉钉消息失败：" + e.getMessage());
            }

//            MsgTopicReq req = new MsgTopicReq();
//            //设置消息主题编码
//            req.setTopicCode(UmsTopic.DING_TALK_LINK_TEXT.getCode());
//            //设置消息模板参数
//            req.setTempParam("title", "产量未上报提醒");
//            req.setTempParam("content", sbMessage.toString());
//            MsgChannelReq channelReq = new MsgChannelReq(ChannelConst.DING_DING);
//            channelReq.addToIdList(allUserList);
//            req.addChannel(channelReq);
//            //发送消息
//            umsClient.sendMsg(req);
        }

    }

    /**
     * 车缝线外产量上报情况钉钉机器人通知
     */
    @XxlJob("YieldApproveOutLineRobotNoticeJobHandler")
    public void YieldApproveOutLineRobotNoticeJobHandler() {
        BasicInfoConfigDto configDto = dataBasicInfoConfigClient.queryDataByCode(TenantEnum.CHANGTING.getCode(), BasicInfoConfigCodeEnum.SEWINGROBOTBYCT.getCode());
        if (configDto == null) {
            XxlJobHelper.handleFail("没有配置机器人信息，无法推送通知");
            return;
        }
        //未完成的小组
        List<YieldApproveOutLineUndoneDto> outLineUndoneList = reportYieldApproveClient.getOutLineUndoneList(TenantEnum.CHANGTING.getCode());
        if (CollUtil.isEmpty(outLineUndoneList)) {
            XxlJobHelper.log("没有未完成的线外报工，无需通知");
            return;
        }
        List<BasicInfoConfigDto> basicInfoConfigList = dataBasicInfoConfigClient.queryListByParentCode(TenantEnum.CHANGTING.getCode(), BasicInfoConfigCodeEnum.HANGEROWNER.getCode());
        if (basicInfoConfigList == null) {
            basicInfoConfigList = new ArrayList<>();
        }
        //未上报的线内小组
        Map<String, List<YieldApproveOutLineUndoneDto>> undoList = outLineUndoneList.stream()
                .filter(s -> YieldApproveStatus.INIT.getCode().equals(s.getApproveStatus()))
                .collect(Collectors.groupingBy(YieldApproveOutLineUndoneDto::getLineName));
        List<String> allUserList = new ArrayList<>();
        StringBuilder sbMessage = new StringBuilder();
        sbMessage.append(outLineUndoneList.size()).append("个顺序号未完成线外报工\n\n");
        //按照小组名称排序
        List<String> list = undoList.keySet().stream().sorted().toList();
        for (String lineName : list) {
            BasicInfoConfigDto config = basicInfoConfigList.stream().filter(f -> lineName.equals(f.getName())).findFirst().orElse(null);
            if (config != null) {
                List<String> userList = Arrays.stream(config.getCode().split(";")).toList();
                allUserList.addAll(userList);
            }
            List<YieldApproveOutLineUndoneDto> lineUndoneList = undoList.get(lineName);

            Map<String, List<YieldApproveOutLineUndoneDto>> articleNoList = lineUndoneList.stream().collect(Collectors.groupingBy(YieldApproveOutLineUndoneDto::getArticleNo));
            for (String articleNo : articleNoList.keySet()) {
                List<YieldApproveOutLineUndoneDto> undonearticleNoList = articleNoList.get(articleNo);
                StringBuilder sb = new StringBuilder();
                for (YieldApproveOutLineUndoneDto yieldApproveGetUndoneDto : undonearticleNoList) {
                    sb.append(yieldApproveGetUndoneDto.getPrintNextId()).append(";");
                }
                String message = String.format("产线: %s,货号:%s,顺序号数: %d,具体顺序号:%s", lineName, articleNo, undonearticleNoList.size(), sb + "\n");
                XxlJobHelper.log(message);
                sbMessage.append(message);
            }

        }
        if (!sbMessage.isEmpty()) {
            allUserList = allUserList.stream().distinct().toList();
            DingTalkRobotMessage build = new DingTalkRobotMessage().builder()
                    .token(configDto.getExdStr1())
                    .secret(configDto.getExdStr2())
                    .title("产量未上报提醒")
                    .content(sbMessage.toString())
                    .userList(allUserList).build();
            try {
                atDingTalkClient.sendRobotTextMessage(build);
            } catch (Exception e) {
                XxlJobHelper.handleFail("发送钉钉消息失败：" + e.getMessage());
            }
        }

    }


    //待审核的推送提醒
    private void unApproveNotice(List<YieldApproveGetUndoneDto> undoneList) {
        //待审核的通知
        long count = undoneList.stream().filter(s -> YieldApproveStatus.SUBMIT.getCode().equals(s.getApproveStatus()))
                .count();
        if (count == 0) {
            return;
        }
        List<BasicInfoConfigDto> userData = dataBasicInfoConfigClient.queryListByParentCode(TenantEnum.CHANGTING.getCode(), BasicInfoConfigCodeEnum.HANGERAPPROVEUSERLIST.getCode());
        if (CollUtil.isEmpty(userData)) {
            return;
        }
        BasicInfoConfigDto config = userData.get(0);
        List<String> userList = Arrays.stream(config.getCode().split(";")).toList();
        try {
            atDingTalkClient.sendLinkMsg(DingTalkSendLinkParam.builder()
                    .userList(userList)
                    .content("存在" + count + "条待审核的报工,请尽快审核")
                    .title(config.getName())
                    .picUrl(config.getExdStr1())
                    .url(config.getExdStr1())
                    .build());

//            MsgTopicReq req = new MsgTopicReq();
//            //设置消息主题编码
//            req.setTopicCode("MT202412090006");
//            //设置消息模板参数
//            req.setTempParam("message", "存在" + count + "条待审核的报工,请尽快审核");
//            //添加钉钉渠道
//            MsgChannelReq channelReq = new MsgChannelReq(ChannelConst.DING_DING);
//            channelReq.addToIdList(userList);
//            req.addChannel(channelReq);
//            //发送消息
//            umsClient.sendMsg(req);
        } catch (Exception e) {
            XxlJobHelper.log("发送钉钉消息失败：" + e.getMessage());
        }
    }

    /**
     * 初始化吊挂车缝报工数据
     */
    @XxlJob("yieldApproveInitJobHandler")
    public void yieldApproveInitJobHandler() {
        XxlJobHelper.log("开始初始化吊挂车缝报工数据");
        //如果没有指定日期则用当前时间
        LocalDate presentDate = getLocalDate(RedisConstant.YIELDAPPROVEHANGER_INIT);
        if (presentDate == null) {
            return;
        }
        //定时任务跑吊挂同步汇总日产量汇总数据
        List<YieldDayDetailDto> yieldDayViewDtos = yieldDayClient.queryYieldDayByDayDate(YieldDayQueryDto.builder().dayDate(presentDate).build());
        if (CollUtil.isEmpty(yieldDayViewDtos)) {
            XxlJobHelper.handleSuccess("未查询到吊挂产量,无需初始化");
            return;
        }
        yieldDayViewDtos = yieldDayViewDtos.stream().filter(f -> f.getWorkNo() != null).collect(Collectors.toList());

        List<YieldApproveAddDto> approveAddDtos = new ArrayList<>();


        for (YieldDayDetailDto yieldDayViewDto : yieldDayViewDtos) {

            YieldApproveAddDto approveAddDto = YieldApproveAddDto.builder().build();
            //当日总量
            approveAddDto.setDayNum(yieldDayViewDto.getDayNum());
            approveAddDto.setModelId(yieldDayViewDto.getModelId());
            approveAddDto.setModelCode(yieldDayViewDto.getModelCode());
            approveAddDto.setArticleNo(yieldDayViewDto.getArticleNo());
            approveAddDto.setColor(yieldDayViewDto.getColor());
            approveAddDto.setProcessLibId(yieldDayViewDto.getProcessLibId());
            approveAddDto.setProcessLibCode(yieldDayViewDto.getProcessLibCode().trim());
            approveAddDto.setProcessLibName(yieldDayViewDto.getProcessLibName());
            approveAddDto.setLineId(yieldDayViewDto.getProductionLineId());
            approveAddDto.setLineCode(yieldDayViewDto.getProductionLineCode());
            approveAddDto.setLineName(yieldDayViewDto.getProductionLineName());
            approveAddDto.setDeptId(yieldDayViewDto.getProductionDeptId());
            approveAddDto.setDeptCode(yieldDayViewDto.getProductionDeptCode());
            approveAddDto.setDeptName(yieldDayViewDto.getProductionDeptName());

            approveAddDto.setUserId(yieldDayViewDto.getUserId());
            approveAddDto.setUserName(yieldDayViewDto.getUserName());
            //工号
            approveAddDto.setUserWorkCode(yieldDayViewDto.getWorkNo());
            //报工日期使用传过来的时间
            approveAddDto.setPresentDate(yieldDayViewDto.getDayDate());
            //状态默认未审核
            approveAddDto.setApproveStatus(YieldApproveStatus.INIT.getCode());
            //租户
            approveAddDto.setTenantId(yieldDayViewDto.getTenantId());
            //报工类型-->线内报工
            approveAddDto.setReportType(YieldApproveReportType.IN_LINE.getCode());
            approveAddDtos.add(approveAddDto);
        }
        //双件流
        handTwoPieceFlow(approveAddDtos);


        List<HangerReceiveSummaryViewDto> receiveSummaryViewDtos = new ArrayList<>();
        for (List<YieldApproveAddDto> value : approveAddDtos.stream().collect(Collectors.groupingBy(f -> f.getLineId() + "-" + f.getArticleNo())).values()) {
            YieldApproveAddDto fire = value.get(0);
            receiveSummaryViewDtos.add(HangerReceiveSummaryViewDto.builder()
                    .lineId(fire.getLineId())
                    .lineCode(fire.getLineCode())
                    .lineName(fire.getLineName())
                    .articleNo(fire.getArticleNo())
                    .tenantId(fire.getTenantId())
                    .build());
        }
        //更新领裁和扫码的汇总
        hangerReceiveSummaryClient.addOrUpdate(receiveSummaryViewDtos);
        //吊挂报工初始化
        reportYieldApproveClient.batchAdd(approveAddDtos);
        XxlJobHelper.handleSuccess("成功初始化，条数：" + approveAddDtos.size());
    }

    /**
     * 处理双件流
     *
     * @param approveAddDtos
     */
    private void handTwoPieceFlow(List<YieldApproveAddDto> approveAddDtos) {
        //{"code":"货号","name":"产线名称"}
        //双件流
        List<BasicInfoConfigDto> twoPieceFlowList = dataBasicInfoConfigClient.queryListByParentCode(TenantEnum.CHANGTING.getCode(), BasicInfoConfigCodeEnum.HANGERTWOPIECEFLOW.getCode());
        //处理双件流产量
        if (CollUtil.isNotEmpty(twoPieceFlowList)) {
            for (BasicInfoConfigDto configDto : twoPieceFlowList) {
                List<YieldApproveAddDto> list = approveAddDtos.stream()
                        .filter(f -> f.getArticleNo().equals(configDto.getCode()) && f.getLineName().equals(configDto.getName()))
                        .collect(Collectors.toList());
                XxlJobHelper.log("双件流:" + configDto.getCode() + "->" + configDto.getName() + "，数量:" + list.size());
                if (CollUtil.isNotEmpty(list)) {
                    for (YieldApproveAddDto data : list) {
                        data.setPresentNum(data.getDayNum() * 2);
                    }
                }
            }
        }
    }

    /**
     * 初始化线外车缝报工数据
     */
    @XxlJob("yieldApproveOffLineStitchingInitJobHandler")
    public void yieldApproveOffLineStitchingInitJobHandler() {
        XxlJobHelper.log("开始初始化线外车费报工数据");
        //如果没有指定日期则用当前时间
        LocalDate presentDate = getLocalDate(RedisConstant.YIELDAPPROVEOFFLINESTITCHING_INIT);
        if (presentDate == null) {
            return;
        }
        //获取线外报工数据
        List<ReportRecordViewDto> dataList = reportRecordClient.queryList(ReportRecordQueryDto.builder()
                .reportDate(presentDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")))
                .reportType(InspectTypeEnum.HANGER_LINE_OUT.getCode())
                .build());
        if (CollUtil.isEmpty(dataList)) {
            XxlJobHelper.handleSuccess("未查询到线外车缝产量,无需初始化");
            return;
        }
        List<HangerLineViewDto> lineList = lineClient.queryList(HangerLineQueryDto.builder().build());
        List<LineDeptViewDto> lineDeptViewDtos = lineDeptClient.queryList(LineDeptQueryDto.builder().build());

        Map<String, String> deptIdAndLineIdMap = new HashMap<>();
        if (CollUtil.isNotEmpty(lineDeptViewDtos)) {
            deptIdAndLineIdMap = lineDeptViewDtos.stream().collect(Collectors.toMap(LineDeptViewDto::getId, LineDeptViewDto::getHangerLineId, (k1, k2) -> k1));
        }

        List<YieldApproveAddDto> allDataList = new ArrayList<>();
        //先根据产线分组
        Map<String, List<ReportRecordViewDto>> lineGroupMap = dataList.stream()
                .collect(Collectors.groupingBy(f -> f.getTenantId() + "-" + f.getProductLineId() + "-" + f.getProductDeptId()));
        for (Map.Entry<String, List<ReportRecordViewDto>> lineMap : lineGroupMap.entrySet()) {
            //查找产线
            ReportRecordViewDto fireData = lineMap.getValue().get(0);

            HangerLineViewDto line = lineList.stream().filter(f -> f.getId().equals(fireData.getProductLineId())
                            && f.getTenantId().equals(fireData.getTenantId()))
                    .findFirst()
                    .orElse(null);
            if (line == null) {
                //没有产线需要按照班组过滤一边产线,有可能是老厂扫码数据
                String productDeptId = fireData.getProductDeptId();
                String lineId = deptIdAndLineIdMap.getOrDefault(productDeptId, "-");
                line = lineList.stream().filter(f -> f.getId().equals(lineId)).findFirst().orElse(null);
                if (line == null) {
                    //拼接ID
                    String ids = lineMap.getValue().stream().map(ReportRecordViewDto::getId).collect(Collectors.joining(","));
                    XxlJobHelper.log("找不到产线信息，ID：" + fireData.getProductLineId() + ";数据ID:" + ids);
                    log.warn("初始化线外车缝报工找不到产线信息，ID：{}", fireData.getProductLineId() + ";数据ID:" + ids);
                }
            }
            AccountDeptViewDto dept = null;
            if (StrUtil.isNotBlank(fireData.getProductDeptId())) {
                dept = deptClient.getAccountDept(AccountDeptQueryDto.builder().id(fireData.getProductDeptId()).build());
                if (dept == null) {
                    String ids = lineMap.getValue().stream().map(ReportRecordViewDto::getId).collect(Collectors.joining(","));
                    XxlJobHelper.log("找不到部门信息，ID：" + fireData.getProductDeptId() + ";数据ID:" + ids);
                    log.warn("初始化线外车缝报工找不到部门信息，ID：{}", fireData.getProductDeptId() + ";数据ID:" + ids);
                }
            }

            for (ReportRecordViewDto data : lineMap.getValue()) {
                YieldApproveAddDto approveAddDto = YieldApproveAddDto.builder().build();
                //当日总量
                approveAddDto.setSourceId(data.getId());
                approveAddDto.setDayNum(data.getReportCount());
                approveAddDto.setPrintNextId(data.getPrintNextId());
                approveAddDto.setModelId(data.getModelId());
                approveAddDto.setModelCode(data.getModelCode());
                approveAddDto.setArticleNo(data.getArticleNo());
                approveAddDto.setColor(data.getColourDetails());
                approveAddDto.setProcessLibId(data.getProcessLibId());
                approveAddDto.setProcessLibCode(data.getProcessLibCode().trim());
                approveAddDto.setProcessLibName(data.getProcessLibName());
                if (line != null) {
                    approveAddDto.setLineId(line.getId());
                    approveAddDto.setLineCode(line.getLineCode());
                    approveAddDto.setLineName(line.getLineName());
                }
                if (dept != null) {
                    approveAddDto.setDeptId(dept.getId());
                    approveAddDto.setDeptCode(dept.getDeptCode());
                    approveAddDto.setDeptName(dept.getName());
                }
                approveAddDto.setUserId(data.getUserId());
                approveAddDto.setUserName(data.getUserName());
                //工号
                approveAddDto.setUserWorkCode(data.getWorkNo());
                //报工日期使用传过来的时间
                approveAddDto.setPresentDate(presentDate);
                //状态默认未审核
                approveAddDto.setApproveStatus(YieldApproveStatus.INIT.getCode());
                //租户
                approveAddDto.setTenantId(data.getTenantId());
                //报工类型-->线内报工
                approveAddDto.setReportType(YieldApproveReportType.OFF_LINE.getCode());
                allDataList.add(approveAddDto);
            }

        }
        //吊挂报工初始化
        reportYieldApproveClient.batchAdd(allDataList);
        XxlJobHelper.handleSuccess("成功初始化，条数：" + allDataList.size());
    }

    /**
     * 处理线外已上报但又有未提交的顺序号
     */
    @XxlJob("deleteOutLineSubmitPrintNextIdJobHandler")
    public void deleteOutLineSubmitPrintNextIdJobHandler() {
        List<YieldApproveOutLineUndoneDto> yieldApproveOutLineUndoneDtos = reportYieldApproveClient.deleteOutLineSubmitPrintNextId(TenantEnum.CHANGTING.getCode());
        for (YieldApproveOutLineUndoneDto undoneDto : yieldApproveOutLineUndoneDtos) {
            XxlJobHelper.log("删除线外数据：" + undoneDto.getArticleNo() + "--" + undoneDto.getPrintNextId());
        }
        XxlJobHelper.handleSuccess("成功删除条数：" + yieldApproveOutLineUndoneDtos.size());
    }

    /**
     * 自动提交产量
     */
    @XxlJob("autoCommitJobHandler")
    public void autoCommitJobHandler() {
        reportYieldApproveClient.autoCommit();
    }


    /**
     * 同步领裁日志生产日期
     */
    @XxlJob("syncReceiveLogProductionDateJobHandler")
    public void syncReceiveLogProductionDateJobHandler() {
        LocalDate presentDate;
        String param = XxlJobHelper.getJobParam();
        //查看xxljob指定日期
        if (StrUtil.isNotBlank(param)) {
            XxlJobHelper.log("定时任务参数:{}", param);
            presentDate = LocalDate.parse(param.trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        } else {
            presentDate = LocalDate.now().minusDays(1);
        }
        XxlJobHelper.log("执行时间:{}", presentDate);
        reportReceiveLogClient.syncProductionDate(TenantEnum.CHANGTING.getCode(), ReceiveLogSyncProductionDate.builder()
                .tenantId(TenantEnum.CHANGTING.getCode())
                .productionDate(presentDate).build());
    }


    /**
     * 初始化吊挂车缝报工数据(老厂统计)
     */
    @XxlJob("oldFactoryYieldApproveInitJobHandler")
    public void oldFactoryYieldApproveInitJobHandler() {
        XxlJobHelper.log("开始初始化老厂吊挂车缝报工数据");
        //如果没有指定日期则用当前时间
        LocalDate presentDate = getLocalDate(RedisConstant.OLDFACTORYYIELDAPPROVEHANGER_INIT);
        if (presentDate == null) {
            return;
        }

        //定时任务跑老厂 吊挂同步汇总日产量汇总数据
        List<OutlineSumViewDto> outlineSumViewDtos = outlineSumClient.queryList(OutlineSumQueryDto.builder().reportDate(presentDate).build());
        if (CollUtil.isEmpty(outlineSumViewDtos)) {
            XxlJobHelper.handleSuccess("未查询到老厂吊挂产量,无需初始化");
            return;
        }
        outlineSumViewDtos = outlineSumViewDtos.stream().filter(f -> f.getWorkshopCode() != null).collect(Collectors.toList());

        //查询产线信息
        List<HangerLineViewDto> lineList = lineClient.queryList(HangerLineQueryDto.builder().build());
        Map<String, HangerLineViewDto> lineViewDtoMap = lineList.stream().collect(Collectors.toMap(HangerLineViewDto::getId, Function.identity()));

        List<LineDeptViewDto> lineDeptViewDtos = lineDeptClient.queryList(LineDeptQueryDto.builder().build());
        Map<String, LineDeptViewDto> deptIdAndLineIdMap = new HashMap<>();
        if (CollUtil.isNotEmpty(lineDeptViewDtos)) {
            deptIdAndLineIdMap = lineDeptViewDtos.stream().collect(Collectors.toMap(LineDeptViewDto::getDeptId, Function.identity(), (k1, k2) -> k1));
        }

        //查询老厂部门，因为老厂产量表有部分垃圾数据，需要删除
//        List<AccountDeptViewDto> accountDeptViewDtos = deptClient.queryDeptOneList(AccountDeptQueryDto.builder().eqDeptCode("TBC").build());
//        if (CollUtil.isEmpty(accountDeptViewDtos)) {
//            XxlJobHelper.handleSuccess("未查询到老厂班组,无需初始化");
//            return;
//        }
        List<YieldApproveAddDto> approveAddDtos = new ArrayList<>();

        //遍历同步老厂班组数据
        for (OutlineSumViewDto outlineSumViewDto : outlineSumViewDtos) {


            YieldApproveAddDto approveAddDto = YieldApproveAddDto.builder().build();
            //当日总量
            approveAddDto.setDayNum(outlineSumViewDto.getReportNum());
            approveAddDto.setModelId(outlineSumViewDto.getModelId());
            approveAddDto.setModelCode(outlineSumViewDto.getModelCode());
            approveAddDto.setArticleNo(outlineSumViewDto.getArticleNo());
            approveAddDto.setColor(outlineSumViewDto.getColor());
            approveAddDto.setProcessLibId(outlineSumViewDto.getProcessId());
            approveAddDto.setProcessLibCode(outlineSumViewDto.getProcessCode().trim());
            approveAddDto.setProcessLibName(outlineSumViewDto.getProcessName());

            LineDeptViewDto deptViewDto = deptIdAndLineIdMap.get(outlineSumViewDto.getReportDeptId());
            if (deptViewDto != null && lineViewDtoMap.containsKey(deptViewDto.getHangerLineId())) {
                HangerLineViewDto lineViewDto = lineViewDtoMap.get(deptViewDto.getHangerLineId());
                approveAddDto.setLineId(lineViewDto.getId());
                approveAddDto.setLineCode(lineViewDto.getLineCode());
                approveAddDto.setLineName(lineViewDto.getLineName());
                //防止报表的历史数据，部门有部分是空的
                approveAddDto.setDeptName(deptViewDto.getDeptName());
                approveAddDto.setDeptCode(deptViewDto.getDeptCode());
                approveAddDto.setDeptId(deptViewDto.getDeptId());
            } else {
                approveAddDto.setDeptId(outlineSumViewDto.getReportDeptId());
                approveAddDto.setDeptName(outlineSumViewDto.getReportDeptName());
            }

            approveAddDto.setUserId(outlineSumViewDto.getReportPersonId());
            approveAddDto.setUserName(outlineSumViewDto.getReportPersonName());
            //工号
            approveAddDto.setUserWorkCode(outlineSumViewDto.getReportPersonWorkNo());
            //报工日期使用传过来的时间
            approveAddDto.setPresentDate(outlineSumViewDto.getReportDate());
            //状态默认未审核
            approveAddDto.setApproveStatus(YieldApproveStatus.INIT.getCode());
            //租户
            approveAddDto.setTenantId(outlineSumViewDto.getTenantId());
            //报工类型-->线内报工
            approveAddDto.setReportType(YieldApproveReportType.IN_LINE.getCode());
            approveAddDtos.add(approveAddDto);
        }
        //吊挂报工初始化
        reportYieldApproveClient.batchAdd(approveAddDtos);
        XxlJobHelper.handleSuccess("成功初始化，条数：" + approveAddDtos.size());
    }

    /**
     * 初始化配套报工数据
     */
    @XxlJob("recordCropYieldApproveInitJobHandler")
    public void recordCropYieldApproveInitJobHandler() {
        List<ReportRecordCropUnSyncViewDto> syncList = modelAnalysisWagesArticleNoClient.queryReportRecordCropUnSync(TenantEnum.CHANGTING.getCode());
        if (CollUtil.isEmpty(syncList)) {
            XxlJobHelper.handleSuccess("未查询到配套报工已审核产量,无需初始化");
            return;
        }
        StringBuilder sbMessage = new StringBuilder();
        List<BasicInfoConfigDto> cropIgnoreWorkshopCodeList = dataBasicInfoConfigClient.queryListByParentCode(TenantEnum.CHANGTING.getCode(), BasicInfoConfigCodeEnum.CROPIGNOREWORKSHOPCODE.getCode());
        for (ReportRecordCropUnSyncViewDto syncViewDto : syncList) {
            //是否忽略的工段
            if (isIgnore(syncViewDto, cropIgnoreWorkshopCodeList)) {
                continue;
            }
            if (syncViewDto.getPushWagePrice()) {
                Integer num = syncYieldApprove(syncViewDto);
                XxlJobHelper.log("配套报工同步，生产货号:{},工段：{},条数:{}", syncViewDto.getProduceArticleNo()
                        , syncViewDto.getWorkshopName(), num);
            } else {
                //如果需要推送工资价，则不进行初始化
                XxlJobHelper.log("配套工价尚未同步:{},工段：{}", syncViewDto.getArticleNo(), syncViewDto.getWorkshopName());
                sbMessage.append(String.format("货号: %s,工段： %s\n", syncViewDto.getArticleNo(), syncViewDto.getWorkshopName()));
            }
        }
//        String message = sbMessage.toString();
//        if (StringUtils.isNotBlank(message)) {
//            MsgTopicReq req = new MsgTopicReq();
//            //设置消息主题编码
//            req.setTopicCode(UmsTopic.DING_TALK_LINK_TEXT.getCode());
//            //设置消息模板参数
//            req.setTempParam("title", "配套工价尚未同步");
//            req.setTempParam("content", "配套工价尚未同步:\n" + message);
//            MsgChannelReq channelReq = new MsgChannelReq(ChannelConst.DING_DING);
//            List<String> userList = new ArrayList<>();
//            userList.add("2021060790");
//            userList.add("2014050082");
//            userList.add("2023060854");
//            channelReq.addToIdList(userList);
//            req.addChannel(channelReq);
//            //发送消息
//            umsClient.sendMsg(req);
//        }
    }

    private boolean isIgnore(ReportRecordCropUnSyncViewDto syncViewDto, List<BasicInfoConfigDto> cropIgnoreWorkshopCodeList) {
        if (CollUtil.isNotEmpty(cropIgnoreWorkshopCodeList)) {
            //如果工段在忽略列表中，则不进行初始化
            boolean ignore = cropIgnoreWorkshopCodeList.stream()
                    .anyMatch(f -> syncViewDto.getModelCode().equals(f.getCode())
                            && f.getName().contains(syncViewDto.getWorkshopCode()));
            if (ignore) {
                List<ReportRecordCropViewDto> dataList = reportRecordCropClient.queryList(ReportRecordCropQueryDto.builder()
                        .tenantId(syncViewDto.getTenantId())
                        .eqArticleNo(syncViewDto.getArticleNo())
                        .modelId(syncViewDto.getModelId())
                        .workshopId(syncViewDto.getWorkshopId())
                        .auditStatus(YieldApproveStatus.APPROVE.getCode())
                        .build());
                reportRecordCropClient.batchUpdateStatusEnd(dataList.stream().map(ReportRecordCropViewDto::getId).toList());
                XxlJobHelper.log("配套工价同步，工段在忽略列表中，不进行初始化:款号{},工段：{}", syncViewDto.getModelCode(), syncViewDto.getWorkshopCode());
                return true;
            }
        }
        return false;
    }

    private Integer syncYieldApprove(ReportRecordCropUnSyncViewDto syncViewDto) {
        List<ReportRecordCropViewDto> dataList = reportRecordCropClient.queryList(ReportRecordCropQueryDto.builder()
                .tenantId(syncViewDto.getTenantId())
                .eqArticleNo(syncViewDto.getArticleNo())
                .modelId(syncViewDto.getModelId())
                .workshopId(syncViewDto.getWorkshopId())
                .auditStatus(YieldApproveStatus.APPROVE.getCode())
                .build());
        List<YieldApproveAddDto> approveAddDtos = dataList.stream().map(s -> YieldApproveAddDto.builder()
                        .sourceId(s.getId())
                        .dayNum(s.getReportCount())
                        .presentNum(s.getAuditCount())
                        .printNextId(s.getPrintNextId())
                        .modelCode(s.getModelCode())
                        .modelId(s.getModelId())
                        .articleNo(syncViewDto.getProduceArticleNo())
                        .color(s.getColourDetails())
                        .processLibCode(s.getProcessLibCode())
                        .processLibId(s.getProcessLibId())
                        .processLibName(s.getProcessLibName())
                        .approveStatus(YieldApproveStatus.APPROVE.getCode())
                        .deptId(s.getDeptId())
                        .deptCode(syncViewDto.getWageDeptNo())
                        .deptName(syncViewDto.getWageDeptNm())
                        .userId(s.getUserId())
                        .userWorkCode(s.getWorkNo())
                        .userName(s.getUserName())
                        .presentDate(LocalDate.parse(s.getReportDate()))
                        .billDate(s.getAuditTime().toLocalDate())//先改成审核日期，避免审核旧数据又初始化到旧月份
                        .tenantId(s.getTenantId())
                        .reportType(YieldApproveReportType.CROP.getCode())
                        .build())
                .toList();

        //吊挂报工初始化
        reportYieldApproveClient.batchAdd(approveAddDtos);
        reportRecordCropClient.batchUpdateStatusEnd(dataList.stream().map(ReportRecordCropViewDto::getId).toList());
        return approveAddDtos.size();
    }

    /**
     * 吊挂产量处理预警通知
     */
    @XxlJob("yieldBalanceRatingWarningJob")
    public void yieldBalanceRatingWarningJob() {
        //预警日期
        LocalDate dayDate = LocalDate.now();
        String jobParam = XxlJobHelper.getJobParam();
        if (StrUtil.isNotBlank(jobParam)) {
            JSONObject jsonObject = JSONObject.parseObject(jobParam);
            if (jsonObject.containsKey("dayDate")) {
                dayDate = LocalDate.parse(jsonObject.getString("dayDate"));
            }
        }

        //查询配置用户
        List<BasicInfoConfigDto> basicInfoConfigList = dataBasicInfoConfigClient.queryListByParentCode(TenantEnum.CHANGTING.getCode(), BasicInfoConfigCodeEnum.YIELDBALANCERATINGWORKNO.getCode());
        if (CollUtil.isEmpty(basicInfoConfigList)) {
            XxlJobHelper.log("没有配置产量负责人，无需通知");
            return;
        }
        List<String> userWorkNoList = basicInfoConfigList.stream().map(BasicInfoConfigDto::getCode).distinct().toList();

        //获取产量平衡率预警信息
        String content = yieldDayClient.yieldBalanceRatingWarning(dayDate);

        if (StrUtil.isNotBlank(content) && CollUtil.isNotEmpty(userWorkNoList)) {
            try {
                atDingTalkClient.sendTextMsg(content, userWorkNoList);
            } catch (Exception e) {
                XxlJobHelper.log("发送钉钉消息失败：" + e.getMessage());
            }
        }
    }

    /**
     * 获取执行时间
     *
     * @param jobKey key
     * @return 时间
     */
    private static LocalDate getLocalDate(String jobKey) {
        LocalDate presentDate;
        String param = XxlJobHelper.getJobParam();

        //查看xxljob指定日期
        if (StrUtil.isNotBlank(param)) {
            XxlJobHelper.log("定时任务参数:{}", param);
            presentDate = LocalDate.parse(param.trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        } else {
            presentDate = LocalDate.now().minusDays(1);
            String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + jobKey + presentDate.getDayOfYear();
            if (RedisUtils.isExistsObject(redisKey)) {
                XxlJobHelper.handleFail("已经进行过初始化产量数据：" + presentDate);
                return null;
            } else {
                RedisUtils.setCacheObject(redisKey, presentDate, Duration.ofDays(1));
            }

        }
        XxlJobHelper.log("定时任务参数:" + presentDate);
        return presentDate;
    }
}
