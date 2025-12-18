package com.cnatii.mom.third.job;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.product.client.ModelTemplateClient;
import com.cnatii.mom.common.product.dto.view.ModelTemplateViewDto;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 模板任务
 *
 * @author WangY
 * @date 2024/09/25
 */
@Component
@Slf4j
public class TemplateJob {

    @Resource
    private ModelTemplateClient modelTemplateClient;

    @Resource
    private MessageClient messageClient;
    /**
     * 24小时制版未领用通知脚本
     */
    @XxlJob("/noticeTemplateJobHandler")
    public void noticeTemplateJobHandler(){
        //1. 查出制版完成且没有领用得数据
        List<ModelTemplateViewDto> viewDtoList = modelTemplateClient.queryNotLendList();
        //2. 筛选出超过24小时得数据
        List<ModelTemplateViewDto> noticeList = viewDtoList.stream().filter(i -> LocalDate.now().isAfter(i.getPatternMakeDate().minusDays(1))).toList();
        //3. 进行二次通知
        List<MessageAddDto> messageAddDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(noticeList)) {
            for (ModelTemplateViewDto modelTemplateViewDto : noticeList) {
                MessageAddDto tmpAdd = new MessageAddDto();
                tmpAdd.setTenantId(viewDtoList.get(0).getTenantId());
                tmpAdd.setMsgType(MsgType.NOTICE.getCode());
                tmpAdd.setTopic("制版完成");
                tmpAdd.setContent("由您申请的款号为【"+modelTemplateViewDto.getModelCode()+"】的模具已制作完成，截至目前，该模具已超过24小时未被领取，请及时领取。");
                tmpAdd.setChannelList(CollUtil.toList(Channel.STATION_MAIL.getCode(),Channel.DING_TALK.getCode()));
                tmpAdd.setRecipientList(Arrays.asList(modelTemplateViewDto.getNoticeId().split(",")));
                tmpAdd.setJobNotice(Boolean.TRUE);
                messageAddDtoList.add(tmpAdd);
            }
        }
        if (CollUtil.isNotEmpty(messageAddDtoList)) {
            messageClient.batchAddMessage(messageAddDtoList);
        }
    }
}
