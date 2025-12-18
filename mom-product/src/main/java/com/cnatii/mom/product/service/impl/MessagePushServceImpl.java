package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.account.client.AccountRoleClient;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountRoleQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.product.service.MessagePushServce;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MessagePushServceImpl implements MessagePushServce {

    @Resource
    private  AccountRoleClient accountRoleClient;

    @Resource
    private  AccountUserRoleClient accountUserRoleClient;

    @Resource
    private  MessageClient messageClient;

    @Override
    public  void pushMessage(String content, List<String> roleList, String topic , List<String> userIdList, List<Integer> channelList) {

        //防止列表是固定不可add数据的
        List<String> creatorList = new ArrayList<>();

        //没用户数据返回
        if (CollUtil.isNotEmpty(userIdList) && userIdList.size() > 0){
            creatorList.addAll(userIdList);
        }

        if (roleList != null){
            //查询角色为生管专员、裁剪组长的员工(将订单创建人员带进去过滤一下)
            List<AccountRoleViewDto>  list = accountRoleClient.queryList(AccountRoleQueryDto.builder().nameList(roleList).build());
            if (CollUtil.isNotEmpty(list)){
                List<AccountUserRoleViewDto> userRoleViewDtos = accountUserRoleClient.queryList(AccountUserRoleQueryDto.builder().roleIdList(list.stream().map(AccountRoleViewDto::getId).toList()).userIdList(creatorList).build());
                if (CollUtil.isNotEmpty(userRoleViewDtos)){
                    creatorList.addAll(userRoleViewDtos.stream().map(AccountUserRoleViewDto::getUserId).toList());
                }
            }
        }

        if (CollUtil.isEmpty(creatorList) || creatorList.size() == 0){
            return;
        }

        //推送员工
        List<String> noticeUser = creatorList.stream().distinct().toList();
        //推送唛架到计划部(智行安踏)
        MessageAddDto messageAddDto = new MessageAddDto();
        messageAddDto.setMsgType(MsgType.NOTICE.getCode());
        messageAddDto.setTopic(topic);
        //消息内容
        messageAddDto.setContent(content);
        messageAddDto.setRecipientList(noticeUser);
        //如果开关打开走正常的钉钉、邮件
        messageAddDto.setChannelList(channelList);
        messageClient.addMessage(messageAddDto);
    }


}
