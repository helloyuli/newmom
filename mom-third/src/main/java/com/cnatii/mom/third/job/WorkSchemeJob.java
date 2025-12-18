package com.cnatii.mom.third.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.hanger.RankStatus;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.enums.product.DefaultWorkShop;
import com.cnatii.mom.common.enums.product.WorkshopAllocationStatusEnum;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.hanger.client.RankClient;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import com.cnatii.mom.common.product.client.ModelAnalysisProcessClient;
import com.cnatii.mom.common.product.client.ProductModelWorkshopAllocationClient;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessSimpleQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopAllocationQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopAllocationViewDto;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 加工方案定时任务
 *
 * @author WangY
 * @date 2024/10/11
 */
@Component
@Slf4j
public class WorkSchemeJob {

    @Resource
    private ProductModelWorkshopAllocationClient productModelWorkshopAllocationClient;

    @Resource
    private ModelAnalysisProcessClient modelAnalysisProcessClient;

    @Resource
    private MessageClient messageClient;

    @Resource
    private AccountUserRoleClient accountUserRoleClient;

    @Resource
    private RankClient rankClient;


    /**
     * 通知加工方案审核完成，没有维护工序分析的通知任务。
     */
    @XxlJob("noticeWorkSchemeJobHandler")
    public void noticeWorkSchemeJobHandler() {
        //处理时间
        LocalDateTime checkDateTime = LocalDate.now().minusDays(1).atTime(0, 0, 0);
        //查询
        List<ModelWorkshopAllocationViewDto> allocationList = productModelWorkshopAllocationClient.queryList(ModelWorkshopAllocationQueryDto.builder()
                .status(WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode())
                .dataWorkshopCodeList(CollUtil.toList(DefaultWorkShop.MB.getCode(), DefaultWorkShop.CR.getCode(), DefaultWorkShop.PTZXW.getCode()))
                .endConfirmTime(checkDateTime).build());
        if (CollUtil.isEmpty(allocationList)) {
            return;
        }
        //通过款号查询工序分析对应三个工段的键值对
        Map<String, List<ModelAnalysisProcessViewDto>> processMap = null;
        List<String> modelIdList = allocationList.stream().map(ModelWorkshopAllocationViewDto::getModelId).distinct().toList();
        List<ModelAnalysisProcessViewDto> processList = modelAnalysisProcessClient.querySimpleList(ModelAnalysisProcessSimpleQueryDto.builder()
                .modelIdList(modelIdList)
                .stage(AnalysisStage.PROCESS_ANALYSIS.getCode())
                .workshopNameList(CollUtil.toList(DefaultWorkShop.MB.getName(), DefaultWorkShop.CR.getName(), DefaultWorkShop.PTZXW.getName()))
                .build());
        if (CollUtil.isNotEmpty(processList)) {
            processMap = processList.stream().collect(Collectors.groupingBy(i -> i.getModelId() + i.getWorkshopName()));
        }
        //如果在工序分析的键值对中不存在则进行通知
        Map<String, List<ModelAnalysisProcessViewDto>> finalProcessMap = processMap;
        List<MessageAddDto> messageAddDtoList = new ArrayList<>();
        allocationList.stream().filter(i -> (CollUtil.isEmpty(finalProcessMap) || !finalProcessMap.containsKey(i.getModelId() + i.getDataWorkshopName())) && StrUtil.isNotBlank(i.getConfirmUser()))
                .collect(Collectors.groupingBy(ModelWorkshopAllocationViewDto::getConfirmUser)).forEach((userId, tmpList) -> {
                    MessageAddDto messageAddDto = new MessageAddDto();
                    messageAddDto.setMsgType(MsgType.NOTICE.getCode());
                    messageAddDto.setTopic("工序分析维护");
                    //消息内容
                    List<String> noticeUser = new ArrayList<>();
                    noticeUser.add(userId);
                    messageAddDto.setRecipientList(noticeUser);
                    messageAddDto.setChannelList(CollUtil.toList(Channel.MAIL.getCode(), Channel.DING_TALK.getCode()));
                    List<String> content = new ArrayList<>();
                    tmpList.stream().collect(Collectors.groupingBy(ModelWorkshopAllocationViewDto::getModelId)).forEach((modelId, tmpModelList) -> {
                        for (ModelWorkshopAllocationViewDto modelWorkshopAllocationViewDto : tmpModelList) {
                            content.add(modelWorkshopAllocationViewDto.getModelCode() + "款" + modelWorkshopAllocationViewDto.getDataWorkshopName() + "工段未维护工序");
                        }
                    });
                    messageAddDto.setContent(CharSequenceUtil.join(",", content) + ",请及时维护。");
                    messageAddDto.setJobNotice(Boolean.TRUE);
                    messageAddDtoList.add(messageAddDto);
                });
        //进行消息通知
        if (CollUtil.isNotEmpty(messageAddDtoList)) {
            //增加默认通知人：角色：成本核价，成本经理，配套部经理，配套书记员
            List<AccountUserViewDto> userList = accountUserRoleClient.queryUserList(AccountUserRoleQueryDto.builder().roleNameList(CollUtil.toList(RoleEnum.CBH.getName(), RoleEnum.CBJL.getName(),
                    RoleEnum.PTBJL.getName(), RoleEnum.PTBSJY.getName())).build());
            List<String> defaultNoticeUserIdList = null;
            if (CollUtil.isNotEmpty(userList)) {
                defaultNoticeUserIdList = userList.stream().map(AccountUserViewDto::getId).toList();
            }
            //如果可以找到默认通知人，则全部添加到消息通知中
            if (CollUtil.isNotEmpty(defaultNoticeUserIdList)) {
                for (MessageAddDto messageAddDto : messageAddDtoList) {
                    messageAddDto.getRecipientList().addAll(defaultNoticeUserIdList);
                }
            }
            XxlJobHelper.log("加工方案-工序分析维护提醒推送条数：" + messageAddDtoList.size() + ";收件人数：" + messageAddDtoList.stream().mapToInt(i -> i.getRecipientList().size()).sum());
            messageClient.batchAddMessage(messageAddDtoList);
        }
    }

    /**
     * 每天中午12点执行一次
     * 加工方案创建后，第二天中午12点未点击审核通过，智行安踏进行消息推送（未录入每天中午12点消息推送）
     *
     * @author sxm
     * @date 2024/4/22 11:09
     **/
    @XxlJob("modelWorkSchemeMessagePushJobHandler2")
    public void modelWorkSchemeMessagePushJobHandler2() {
        ModelWorkshopAllocationQueryDto allocationQueryDto = ModelWorkshopAllocationQueryDto.builder()
                .startCreateTime(LocalDateTime.now().minusDays(3))
                .statusList(List.of(WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode(),
                        WorkshopAllocationStatusEnum.WAIT_AUDIT.getCode()))
                .build();
        List<ModelWorkshopAllocationViewDto> allocationViewDtos = productModelWorkshopAllocationClient.queryList(allocationQueryDto);

        if (CollUtil.isNotEmpty(allocationViewDtos)) {
            List<String> allModelCode = allocationViewDtos.stream().map(ModelWorkshopAllocationViewDto::getModelCode).distinct().toList();
            List<RankViewDto> rankList = rankClient.queryList(RankQueryDto.builder().modelCodeList(allModelCode)
                    .statusList(List.of(RankStatus.IN_PRODUCTION.getCode(), RankStatus.DONE.getCode())).build());
            List<String> productModelCodeList = CollUtil.isNotEmpty(rankList) ? rankList.stream().map(RankViewDto::getModelCode).distinct().toList() : new ArrayList<>();

            Map<String, List<String>> userMessageMap = new HashMap<>();

            allocationViewDtos.stream()
                    .filter(i -> StrUtil.isNotBlank(i.getAccountUserId()) && StrUtil.isNotBlank(i.getModelCode()))
                    .collect(Collectors.groupingBy(ModelWorkshopAllocationViewDto::getModelCode,
                            Collectors.groupingBy(ModelWorkshopAllocationViewDto::getAccountUserId)))
                    .forEach((modelCode, userIdGroup) -> userIdGroup.forEach((userId, list) -> {
                        list.stream().collect(Collectors.groupingBy(ModelWorkshopAllocationViewDto::getStatus)).forEach((status, tmpList) -> {
                            if ((WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode().equals(status) ||
                                    WorkshopAllocationStatusEnum.WAIT_AUDIT.getCode().equals(status)) &&
                                    !productModelCodeList.contains(modelCode)) {
                                List<String> content = new ArrayList<>();
                                tmpList.forEach(allocationViewDto -> content.add(allocationViewDto.getDataWorkshopName() + "工段:" + WorkshopAllocationStatusEnum.getNameByCode(allocationViewDto.getStatus())));

                                String messageContent;
                                if (WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode().equals(status)) {
                                    messageContent = modelCode + "款" + JSON.toJSONString(content) + ",请检查对应工段是否维护完成。";
                                } else {
                                    messageContent = modelCode + "款" + JSON.toJSONString(content) + ",请及时审核。";
                                }

                                userMessageMap.computeIfAbsent(userId, k -> new ArrayList<>()).add(messageContent);
                            }
                        });
                    }));

            List<MessageAddDto> messageAddDtoList = new ArrayList<>();
            userMessageMap.forEach((userId, messages) -> {
                MessageAddDto messageAddDto = new MessageAddDto();
                messageAddDto.setMsgType(MsgType.NOTICE.getCode());
                messageAddDto.setTopic("加工方案提醒");
                messageAddDto.setRecipientList(List.of(userId));
                messageAddDto.setChannelList(CollUtil.toList(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
                messageAddDto.setContent(CharSequenceUtil.join("\n", messages));
                messageAddDto.setJobNotice(Boolean.TRUE);
                messageAddDtoList.add(messageAddDto);
            });
            XxlJobHelper.log("加工方案通过提醒推送条数：" + messageAddDtoList.size() + ";收件人数：" + messageAddDtoList.stream().mapToInt(i -> i.getRecipientList().size()).sum());
            if (CollUtil.isEmpty(messageAddDtoList)) {
                XxlJobHelper.handleSuccess();
                return;
            }
            messageClient.batchAddMessage(messageAddDtoList);
        }
    }
}
