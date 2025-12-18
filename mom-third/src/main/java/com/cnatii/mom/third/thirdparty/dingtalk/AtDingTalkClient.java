package com.cnatii.mom.third.thirdparty.dingtalk;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.nacos.common.codec.Base64;
import com.cnatii.mom.common.core.constant.CacheConstants;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.log.dto.ThirdApiLogEntity;
import com.cnatii.mom.common.log.service.EsThirdApiLogService;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.third.dto.dingtalk.DingTalkRecallParam;
import com.cnatii.mom.common.third.dto.dingtalk.DingTalkResp;
import com.cnatii.mom.common.third.dto.dingtalk.DingTalkRobotMessage;
import com.cnatii.mom.common.third.dto.dingtalk.DingTalkSendLinkParam;
import com.cnatii.mom.third.mapper.DingTalkMapper;
import com.cnatii.mom.third.thirdparty.ApiFlagConstant;
import com.cnatii.mom.third.thirdparty.dingtalk.config.DingTalkProperties;
import com.dingtalk.api.DefaultDingTalkClient;
import com.dingtalk.api.DingTalkClient;
import com.dingtalk.api.request.OapiGettokenRequest;
import com.dingtalk.api.request.OapiMessageCorpconversationAsyncsendV2Request;
import com.dingtalk.api.request.OapiMessageCorpconversationRecallRequest;
import com.dingtalk.api.request.OapiRobotSendRequest;
import com.dingtalk.api.response.OapiGettokenResponse;
import com.dingtalk.api.response.OapiMessageCorpconversationAsyncsendV2Response;
import com.dingtalk.api.response.OapiMessageCorpconversationRecallResponse;
import com.dingtalk.api.response.OapiRobotSendResponse;
import com.taobao.api.ApiException;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.net.URLEncoder;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @className: AtDingTalkClient
 * @description: 钉钉工具类
 * @author: zhuangwj
 * @date: 2024/3/12
 **/
@Component
@Slf4j
@EnableConfigurationProperties(DingTalkProperties.class)
public class AtDingTalkClient {

    @Resource
    DingTalkProperties dingTalkProperties;

    @Resource
    private EsThirdApiLogService esThirdApiLogService;

    private String getToken() throws ApiException {
        if (RedisUtils.isExistsObject(GlobalConstants.GLOBAL_REDIS_KEY + CacheConstants.MESSAGE_DING_TOKEN_KEY)) {
            return RedisUtils.getCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + CacheConstants.MESSAGE_DING_TOKEN_KEY);
        }
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/gettoken");
        OapiGettokenRequest request = new OapiGettokenRequest();
        request.setAppkey(dingTalkProperties.getAppKey());
        request.setAppsecret(dingTalkProperties.getAppSecret());
        request.setHttpMethod("GET");
        OapiGettokenResponse response = client.execute(request);
        RedisUtils.setCacheObject(GlobalConstants.GLOBAL_REDIS_KEY + CacheConstants.MESSAGE_DING_TOKEN_KEY, response.getAccessToken(), Duration.ofHours(1));
        return response.getAccessToken();
    }

    /**
     * 发送链接消息
     *
     * @param param
     * @return
     * @throws ApiException
     */
    public DingTalkResp sendLinkMsg(DingTalkSendLinkParam param) throws ApiException {

        if (CommonStringUtils.isEmpty(param.getTitle())) {
            throw new IllegalArgumentException("title不能为空");
        }
        if (CommonStringUtils.isEmpty(param.getContent())) {
            throw new IllegalArgumentException("content不能为空");
        }
        if (CommonStringUtils.isEmpty(param.getUrl())) {
            throw new IllegalArgumentException("url不能为空");
        }
        if (CommonStringUtils.isEmpty(param.getPicUrl())) {
            throw new IllegalArgumentException("picUrl不能为空");
        }

        OapiMessageCorpconversationAsyncsendV2Request.Msg msg = new OapiMessageCorpconversationAsyncsendV2Request.Msg();
        msg.setMsgtype("link");
        msg.setLink(new OapiMessageCorpconversationAsyncsendV2Request.Link());
        msg.getLink().setTitle(param.getTitle());
        msg.getLink().setText(param.getContent());
        msg.getLink().setMessageUrl(param.getUrl());
        msg.getLink().setPicUrl(param.getPicUrl());
        return sendMsg(param.getUserList(), msg);
    }

    public DingTalkResp reCall(DingTalkRecallParam param) throws ApiException {
        if (StrUtil.isBlank(param.getTaskId())) {
            throw new IllegalArgumentException("taskId不能为空");
        }
        String token = getToken();
        String url = "https://oapi.dingtalk.com/topapi/message/corpconversation/recall";
        DingTalkClient client = new DefaultDingTalkClient(url);
        OapiMessageCorpconversationRecallRequest request = new OapiMessageCorpconversationRecallRequest();
        request.setAgentId(dingTalkProperties.getAgentId());
        request.setMsgTaskId(Long.valueOf(param.getTaskId()));
        ThirdApiLogEntity thirdApiLogEntity = new ThirdApiLogEntity(ApiFlagConstant.ATDINGTALK_FLAG).setUrl(url)
                .setMethod("reCall");
        thirdApiLogEntity.setRequestTime(LocalDateTime.now()).setRequestMessage(JSON.toJSONString(request));
        OapiMessageCorpconversationRecallResponse rsp = client.execute(request, token);
        thirdApiLogEntity.setResponseMessage(JSON.toJSONString(rsp));
        if (rsp.isSuccess()) {
            esThirdApiLogService.infoLog(thirdApiLogEntity);
        } else {
            thirdApiLogEntity.setMessage(rsp.getErrmsg());
            esThirdApiLogService.infoLog(thirdApiLogEntity);
        }
        return DingTalkMapper.INSTANCE.recall2DingTalkResp(rsp);
    }


    /**
     * 发送文本消息
     *
     * @param content
     * @param userList
     * @return
     * @throws ApiException
     */
    public DingTalkResp sendTextMsg(String content, List<String> userList) throws ApiException {

        if (StrUtil.isBlank(content)) {
            throw new IllegalArgumentException("content不能为空");
        }
        OapiMessageCorpconversationAsyncsendV2Request.Msg msg = new OapiMessageCorpconversationAsyncsendV2Request.Msg();
        msg.setMsgtype("text");
        msg.setText(new OapiMessageCorpconversationAsyncsendV2Request.Text());
        msg.getText().setContent(content);

        return sendMsg(userList, msg);
    }

    /**
     * 发送markdown消息
     *
     * @param title
     * @param content
     * @param userList
     * @return
     * @throws ApiException
     */
    public DingTalkResp sendMarkdownMsg(String title, String content, List<String> userList) throws ApiException {

        if (CommonStringUtils.isEmpty(title)) {
            throw new IllegalArgumentException("title不能为空");
        }
        if (CommonStringUtils.isEmpty(content)) {
            throw new IllegalArgumentException("content不能为空");
        }
        OapiMessageCorpconversationAsyncsendV2Request.Msg msg = new OapiMessageCorpconversationAsyncsendV2Request.Msg();
        msg.setMsgtype("markdown");
        msg.setMarkdown(new OapiMessageCorpconversationAsyncsendV2Request.Markdown());
        msg.getMarkdown().setText(content);
        msg.getMarkdown().setTitle(title);
        return sendMsg(userList, msg);
    }

    /**
     * 发送actionCard消息
     *
     * @param title
     * @param content
     * @param singleTitle
     * @param singleUrl
     * @param userList
     * @return
     * @throws ApiException
     */
    public DingTalkResp sendActionCardMsg(String title, String content, String singleTitle, String singleUrl,
                                          List<String> userList) throws ApiException {

        if (CommonStringUtils.isEmpty(title)) {
            throw new IllegalArgumentException("title不能为空");
        }
        if (CommonStringUtils.isEmpty(content)) {
            throw new IllegalArgumentException("content不能为空");
        }
        OapiMessageCorpconversationAsyncsendV2Request.Msg msg = new OapiMessageCorpconversationAsyncsendV2Request.Msg();
        msg.setMsgtype("action_card");
        msg.setActionCard(new OapiMessageCorpconversationAsyncsendV2Request.ActionCard());
        msg.getMarkdown().setText(content);
        msg.getMarkdown().setTitle(title);
        msg.getActionCard().setSingleTitle(singleTitle);
        msg.getActionCard().setSingleUrl(singleUrl);
        return sendMsg(userList, msg);
    }

    private DingTalkResp sendMsg(List<String> userList, OapiMessageCorpconversationAsyncsendV2Request.Msg msg)
            throws ApiException {
        if (CollectionUtils.isEmpty(userList)) {
            throw new IllegalArgumentException("userList不能为空");
        }
        if (userList.size() > 100) {
            throw new IllegalArgumentException("userList最多100人");
        }
        if (null == msg) {
            throw new IllegalArgumentException("msg不能为空");
        }
        String token = getToken();
        String url = "https://oapi.dingtalk.com/topapi/message/corpconversation/asyncsend_v2";
        DingTalkClient client = new DefaultDingTalkClient(url);
        OapiMessageCorpconversationAsyncsendV2Request request = new OapiMessageCorpconversationAsyncsendV2Request();
        request.setAgentId(dingTalkProperties.getAgentId());
        request.setUseridList(String.join(",", userList));
        request.setToAllUser(false);
        request.setMsg(msg);
        ThirdApiLogEntity thirdApiLogEntity = new ThirdApiLogEntity(ApiFlagConstant.ATDINGTALK_FLAG).setUrl(url)
                .setMethod("sendMsg");
        thirdApiLogEntity.setRequestTime(LocalDateTime.now()).setRequestMessage(JSON.toJSONString(request));
        OapiMessageCorpconversationAsyncsendV2Response rsp = client.execute(request, token);
        thirdApiLogEntity.setResponseMessage(JSON.toJSONString(rsp));
        if (rsp.isSuccess()) {
            esThirdApiLogService.infoLog(thirdApiLogEntity);
        } else {
            thirdApiLogEntity.setMessage(rsp.getErrmsg());
            esThirdApiLogService.infoLog(thirdApiLogEntity);
        }
        return DingTalkMapper.INSTANCE.AsyncsendVo2DingTalkResp(rsp);
    }

    private DingTalkResp sendCustomRobotGroupMessage(DingTalkRobotMessage message, OapiRobotSendRequest req) throws Exception {
        Long timestamp = System.currentTimeMillis();
        String stringToSign = timestamp + "\n" + message.getSecret();
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(message.getSecret().getBytes("UTF-8"), "HmacSHA256"));
        byte[] signData = mac.doFinal(stringToSign.getBytes("UTF-8"));
        String sign = URLEncoder.encode(new String(Base64.encodeBase64(signData)), "UTF-8");

        // sign字段和timestamp字段必须拼接到请求URL上，否则会出现 310000 的错误信息
        DingTalkClient client = new DefaultDingTalkClient(
                "https://oapi.dingtalk.com/robot/send?sign=" + sign + "&timestamp=" + timestamp);

        // 定义 @ 对象
        if (CollectionUtils.isNotEmpty(message.getUserList())) {
            OapiRobotSendRequest.At at = new OapiRobotSendRequest.At();
            at.setAtUserIds(message.getUserList().stream().distinct().toList());
            req.setAt(at);
        }
        ThirdApiLogEntity thirdApiLogEntity = new ThirdApiLogEntity(ApiFlagConstant.ATDINGTALK_FLAG)
                .setUrl("https://oapi.dingtalk.com/robot/send")
                .setMethod("sendMsg");
        thirdApiLogEntity.setRequestTime(LocalDateTime.now()).setRequestMessage(JSON.toJSONString(req));
        OapiRobotSendResponse rsp = client.execute(req, message.getToken());
        thirdApiLogEntity.setResponseMessage(JSON.toJSONString(rsp));
        if (rsp.isSuccess()) {
            esThirdApiLogService.infoLog(thirdApiLogEntity);
        } else {
            thirdApiLogEntity.setMessage(rsp.getErrmsg());
            esThirdApiLogService.infoLog(thirdApiLogEntity);
        }
        return DingTalkMapper.INSTANCE.RobotSendVo2DingTalkResp(rsp);
    }

    /**
     * 发送机器人消息
     *
     * @param message
     * @return
     * @throws Exception
     */
    public DingTalkResp sendRobotTextMessage(DingTalkRobotMessage message) throws Exception {
        if (CommonStringUtils.isEmpty(message.getContent())) {
            throw new IllegalArgumentException("content不能为空");
        }

        OapiRobotSendRequest req = new OapiRobotSendRequest();
        /**
         * 发送文本消息
         */
        // 定义文本内容
        OapiRobotSendRequest.Text text = new OapiRobotSendRequest.Text();
        text.setContent(message.getContent());

        // 设置消息类型
        req.setMsgtype("text");
        req.setText(text);
        return sendCustomRobotGroupMessage(message, req);
    }

    /**
     * 发送机器人Markdown消息
     *
     * @param message
     * @return
     * @throws Exception
     */
    public DingTalkResp sendRobotMarkdownMessage(DingTalkRobotMessage message) throws Exception {
        if (CommonStringUtils.isEmpty(message.getTitle())) {
            throw new IllegalArgumentException("title不能为空");
        }
        if (CommonStringUtils.isEmpty(message.getContent())) {
            throw new IllegalArgumentException("content不能为空");
        }
        OapiRobotSendRequest req = new OapiRobotSendRequest();
        // 定义文本内容
        OapiRobotSendRequest.Markdown markdown = new OapiRobotSendRequest.Markdown();
        markdown.setTitle(message.getTitle());
        markdown.setText(message.getContent());
        // 设置消息类型
        req.setMsgtype("markdown");
        req.setMarkdown(markdown);
        return sendCustomRobotGroupMessage(message, req);
    }

    /**
     * 发送机器人链接消息
     *
     * @param message
     * @return
     * @throws Exception
     */

    public DingTalkResp sendRobotLinkMessage(DingTalkRobotMessage message) throws Exception {

        if (CommonStringUtils.isEmpty(message.getTitle())) {
            throw new IllegalArgumentException("title不能为空");
        }
        if (CommonStringUtils.isEmpty(message.getContent())) {
            throw new IllegalArgumentException("content不能为空");
        }
        if (CommonStringUtils.isEmpty(message.getUrl())) {
            throw new IllegalArgumentException("url不能为空");
        }
        if (CommonStringUtils.isEmpty(message.getPicUrl())) {
            throw new IllegalArgumentException("picUrl不能为空");
        }
        OapiRobotSendRequest req = new OapiRobotSendRequest();
        // 定义文本内容
        OapiRobotSendRequest.Link link = new OapiRobotSendRequest.Link();
        link.setTitle(message.getTitle());
        link.setText(message.getContent());
        link.setPicUrl(message.getPicUrl());
        link.setMessageUrl(message.getUrl());
        // 设置消息类型
        req.setMsgtype("link");
        req.setLink(link);
        return sendCustomRobotGroupMessage(message, req);
    }

}
