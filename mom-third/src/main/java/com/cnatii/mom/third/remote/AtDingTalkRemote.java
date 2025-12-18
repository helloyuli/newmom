package com.cnatii.mom.third.remote;

import com.cnatii.mom.common.third.dto.dingtalk.*;
import com.cnatii.mom.third.thirdparty.dingtalk.AtDingTalkClient;
import com.taobao.api.ApiException;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 智行安踏
 *
 * @author zhuangwj
 * @date 2023/09/27
 */
@RestController
@RequestMapping("/remote/third/atDingTalk")
public class AtDingTalkRemote {
    @Resource
    private AtDingTalkClient atDingTalkClient;

    /**
     * 发送机器人消息
     *
     * @param message
     * @return
     * @throws Exception
     */
    @PostMapping("/sendRobotTextMessage")
    public DingTalkResp sendRobotTextMessage(@RequestBody DingTalkRobotMessage message) throws Exception {
        return atDingTalkClient.sendRobotTextMessage(message);
    }

    /**
     * 发送机器人Markdown消息
     *
     * @param message
     * @return
     * @throws Exception
     */
    @PostMapping("/sendRobotMarkdownMessage")
    public DingTalkResp sendRobotMarkdownMessage(@RequestBody DingTalkRobotMessage message) throws Exception {
        return atDingTalkClient.sendRobotMarkdownMessage(message);
    }

    /**
     * 发送机器人链接消息
     *
     * @param message
     * @return
     * @throws Exception
     */
    @PostMapping("/sendRobotLinkMessage")
    public DingTalkResp sendRobotLinkMessage(@RequestBody DingTalkRobotMessage message) throws Exception {
        return atDingTalkClient.sendRobotLinkMessage(message);
    }

    /**
     * 发送链接消息
     *
     * @param param
     * @return
     */
    @PostMapping("/sendLinkMsg")
    public DingTalkResp sendLinkMsg(@RequestBody DingTalkSendLinkParam param) throws ApiException {
        return atDingTalkClient.sendLinkMsg(param);
    }

    /**
     * 发送文本消息
     *
     * @param param 参数
     * @return {@link DingTalkResp }
     * @throws ApiException api异常
     */
    @PostMapping("/sendTextMsg")
    public DingTalkResp sendTextMsg(@RequestBody DingTalkSendTextParam param) throws ApiException {
        return atDingTalkClient.sendTextMsg(param.getContent(), param.getUserList());
    }


    /**
     * 消息通知撤回
     *
     * @param param 参数
     * @return {@link DingTalkResp }
     * @throws ApiException api异常
     */
    @PostMapping("/reCall")
    public DingTalkResp reCall(@RequestBody DingTalkRecallParam param) throws ApiException {
        return atDingTalkClient.reCall(param);
    }

}
