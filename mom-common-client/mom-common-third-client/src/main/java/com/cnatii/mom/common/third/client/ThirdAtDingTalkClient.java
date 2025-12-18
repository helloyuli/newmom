package com.cnatii.mom.common.third.client;

import com.cnatii.mom.common.third.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.third.dto.dingtalk.*;
import com.taobao.api.ApiException;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 * 发送链接消息
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-27
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.third.name}", path = "/remote/third/atDingTalk", contextId = "ThirdAtDingTalkClient")
public interface ThirdAtDingTalkClient {
    /**
     * 发送机器人消息
     *
     * @param message
     * @return
     * @throws Exception
     */
    @PostMapping("/sendRobotTextMessage")
    DingTalkResp sendRobotTextMessage(@RequestBody DingTalkRobotMessage message);

    /**
     * 发送机器人Markdown消息
     *
     * @param message
     * @return
     * @throws Exception
     */
    @PostMapping("/sendRobotMarkdownMessage")
    DingTalkResp sendRobotMarkdownMessage(@RequestBody DingTalkRobotMessage message);

    /**
     * 发送机器人链接消息
     *
     * @param message
     * @return
     * @throws Exception
     */
    @PostMapping("/sendRobotLinkMessage")
    DingTalkResp sendRobotLinkMessage(@RequestBody DingTalkRobotMessage message);

    /**
     * 获取订单
     *
     * @param param
     * @return
     */
    @PostMapping("/sendLinkMsg")
    DingTalkResp sendLinkMsg(@RequestBody DingTalkSendLinkParam param);

    /**
     * 发送文本消息
     *
     * @param param 参数
     * @return {@link DingTalkResp }
     * @throws ApiException api异常
     */
    @PostMapping("/sendTextMsg")
    DingTalkResp sendTextMsg(@RequestBody DingTalkSendTextParam param);


    /**
     * 消息通知撤回
     *
     * @param param 参数
     * @return {@link DingTalkResp }
     * @throws ApiException api异常
     */
    @PostMapping("/reCall")
    DingTalkResp reCall(@RequestBody DingTalkRecallParam param);
}
