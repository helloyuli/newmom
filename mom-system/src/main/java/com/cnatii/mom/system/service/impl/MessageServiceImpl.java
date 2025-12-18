package com.cnatii.mom.system.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.mail.Mail;
import cn.hutool.extra.mail.MailAccount;
//import com.anta.ums.client.UmsClient;
import com.anta.ums.client.consts.ChannelConst;
import com.anta.ums.client.consts.MailExtConst;
import com.anta.ums.client.entity.RemoteFileBag;
import com.anta.ums.client.request.MsgChannelReq;
import com.anta.ums.client.request.MsgTopicReq;
import com.anta.ums.client.request.UploadFileReq;
import com.anta.ums.client.response.UploadFileResp;
import com.anta.ums.client.utils.JsonUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.data.FileType;
import com.cnatii.mom.common.enums.system.*;
import com.cnatii.mom.common.system.dto.add.EmailMessageParameter;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.common.system.dto.add.MessageConsumptionAddDto;
import com.cnatii.mom.common.system.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.system.dto.modify.MessageModifyDto;
import com.cnatii.mom.common.system.dto.query.MessageQueryDto;
import com.cnatii.mom.common.system.dto.view.MessageViewDto;
import com.cnatii.mom.common.third.client.ThirdAtDingTalkClient;
import com.cnatii.mom.common.third.dto.dingtalk.DingTalkRecallParam;
import com.cnatii.mom.common.third.dto.dingtalk.DingTalkResp;
import com.cnatii.mom.common.third.dto.dingtalk.DingTalkSendTextParam;
import com.cnatii.mom.system.biz.MessageBiz;
import com.cnatii.mom.system.biz.MessageConsumptionBiz;
import com.cnatii.mom.system.biz.WorkFileBiz;
import com.cnatii.mom.system.entity.Message;
import com.cnatii.mom.system.entity.MessageConsumption;
import com.cnatii.mom.system.mapper.MessageMapper;
import com.cnatii.mom.system.service.MessageService;
import com.github.pagehelper.PageInfo;
import com.sun.mail.util.MailSSLSocketFactory;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 消息通知表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@Service
@Slf4j
public class MessageServiceImpl implements MessageService {

    @Resource
    private MessageBiz messageBiz;

    @Resource
    private MessageConsumptionBiz messageConsumptionBiz;

    @Resource
    private ThirdAtDingTalkClient dingTalkClient;

    @Resource
    private AccountUserClient accountUserClient;

//    @Resource
//    private UmsClient umsClient;

    @Resource
    private WorkFileBiz workFileBiz;

    @Value("${mail.host}")
    private String host;

    @Value("${mail.port}")
    private Integer port;

    @Value("${mail.auth}")
    private Boolean auth;

    @Value("${mail.sslenable}")
    private Boolean sslenable;

    @Value("${mail.from}")
    private String from;

    @Value("${mail.username}")
    private String user;

    @Value("${mail.password}")
    private String password;
    @Value("${local.switchFlag:false}")
    private Boolean localSwitchFlag;

    /**
     * 创建通知
     *
     * @param addDto 添加dto
     */
    @Override
    public void createNotice(MessageAddDto addDto) {
        addDto.setMsgType(MsgType.NOTICE.getCode());
        this.addMessage(addDto);
    }

    private void sendUms(MessageAddDto addDto, List<AccountUserViewDto> userList) {
        MsgTopicReq req = new MsgTopicReq();
        //发送钉钉消息
        if (addDto.getChannelList().contains(Channel.DING_TALK.getCode())) {
            List<String> workNoList = userList.stream().map(AccountUserViewDto::getWorkNo).toList();
            //设置消息主题编码
            req.setTopicCode(UmsTopic.DING_TALK_LINK_TEXT.getCode());
            //设置消息模板参数
            req.setTempParam("title", "钉钉消息标题");
            //设置消息模板参数
            req.setTempParam("content", addDto.getContent());
            MsgChannelReq channelReq = new MsgChannelReq(ChannelConst.DING_DING);
            channelReq.addToIdList(workNoList);
            req.addChannel(channelReq);
        }
        if (addDto.getChannelList().contains(Channel.MAIL.getCode())) {
            List<String> emailList = userList.stream().map(AccountUserViewDto::getEmail).filter(StrUtil::isNotBlank).toList();
            if (CollUtil.isNotEmpty(emailList) && !emailList.isEmpty()) {
                //设置消息主题编码
                req.setTopicCode(UmsTopic.CHANG_TING_EMAIL.getCode());
                //设置消息模板参数
                req.setTempParam("title", addDto.getTopic());
                //设置消息模板参数
                req.setTempParam("content", addDto.getContent());
                //添加邮件渠道
                MsgChannelReq channelReq = new MsgChannelReq(ChannelConst.MAIL, emailList);
                req.addChannel(channelReq);
            }
        }
        if (req.getChannelList() != null && !req.getChannelList().isEmpty()) {
            //发送消息
//            umsClient.sendMsg(req);
        }
    }
    private void sendUmsCopyMessage(MessageAddDto addDto, List<AccountUserViewDto> userList) {
        MsgTopicReq req = new MsgTopicReq();
        //发送钉钉消息
        if (addDto.getChannelList().contains(Channel.DING_TALK.getCode())) {
            List<String> workNoList = userList.stream().map(AccountUserViewDto::getWorkNo).toList();
            //设置消息主题编码
            req.setTopicCode(UmsTopic.DING_TALK_LINK_TEXT.getCode());
            //设置消息模板参数
            req.setTempParam("title", "钉钉消息标题");
            //设置消息模板参数
            req.setTempParam("content", addDto.getContent() + ";发送对象：" + String.join(",", workNoList));
            MsgChannelReq channelReq = new MsgChannelReq(ChannelConst.DING_DING);
            //先转发给庄伟杰
            channelReq.addToIdList(List.of("2021060790", "2023060854"));
            //channelReq.addToIdList(workNoList);
            req.addChannel(channelReq);
        }
        if (addDto.getChannelList().contains(Channel.MAIL.getCode())) {
            List<String> emailList = userList.stream().map(AccountUserViewDto::getEmail).filter(StrUtil::isNotBlank).toList();
            if (CollUtil.isNotEmpty(emailList) && !emailList.isEmpty()) {
                //设置消息主题编码
                req.setTopicCode(UmsTopic.CHANG_TING_EMAIL.getCode());
                //设置消息模板参数
                req.setTempParam("title", addDto.getTopic());
                //设置消息模板参数
                req.setTempParam("content", addDto.getContent() + ";发送对象：" + String.join(",", emailList));
                //添加邮件渠道
                //先转发给庄伟杰
                MsgChannelReq channelReq = new MsgChannelReq(ChannelConst.MAIL, List.of("wuweiwei@anta.com", "zhuangweijie@anta.com"));
                //MsgChannelReq channelReq = new MsgChannelReq(ChannelConst.MAIL, emailList);
                req.addChannel(channelReq);
            }
        }
        if (req.getChannelList() != null && !req.getChannelList().isEmpty()) {
            //发送消息
//            umsClient.sendMsg(req);
        }
    }

    /**
     * 添加消息
     *
     * @param addDto 添加dto
     */
    @Override
    public void addMessage(MessageAddDto addDto) {
        if (Boolean.TRUE.equals(localSwitchFlag)) {
            addDto.setChannelList(Collections.singletonList(Channel.STATION_MAIL.getCode()));
        }
        //插入数据
        addDto.setChannel(String.join(",", addDto.getChannelList().stream().map(String::valueOf).toList()));
        addDto.setRecipient(String.join(",", addDto.getRecipientList()));
        addDto.setStatus(MsgStatus.SENT.getCode());
        addDto.setIsAutoFillSpecial(addDto.getJobNotice());
        //获取需要发送的员工
        List<AccountUserViewDto> accountList = accountUserClient.queryList(AccountUserQueryDto.builder()
                .idList(addDto.getRecipientList()).build());
        if (CollUtil.isEmpty(accountList)) {
            log.warn("发送消息获取员工信息失败！请检查员工ID是否正确:{}", addDto.getRecipientList());
            throw new CheckedException("发送消息获取员工信息失败！请检查员工ID是否正确");
        }
        Map<String, AccountUserViewDto> userMap = accountList.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));
        sendUms(addDto, accountList);
        //sendUmsCopyMessage(addDto, accountList);

        //sendMessage(addDto, accountList);
        Message add = messageBiz.add(addDto);
        //存入图片
        if (CollUtil.isNotEmpty(addDto.getImageUrlList())) {
            List<WorkFileAddDto> addList = new ArrayList<>();
            for (String imageUrl : addDto.getImageUrlList()) {
                WorkFileAddDto tmpAdd = new WorkFileAddDto();
                tmpAdd.setLinkId(add.getId());
                tmpAdd.setFileNode(SystemFileNode.MESSAGE.getCode());
                tmpAdd.setFileType(FileType.IMAGE.getCode());
                tmpAdd.setUrl(imageUrl);
                addList.add(tmpAdd);
            }
            if (CollUtil.isNotEmpty(addList)) {
                workFileBiz.batchAdd(addList);
            }
        }
        //如果是站内信，则添加消息消费表记录
        List<MessageConsumptionAddDto> consumptionAddDtoList = new ArrayList<>();
        if (addDto.getChannelList().contains(Channel.STATION_MAIL.getCode())) {
            for (String userId : addDto.getRecipientList()) {
                MessageConsumptionAddDto tmpAdd = new MessageConsumptionAddDto();
                tmpAdd.setMessageId(add.getId());
                tmpAdd.setConsumerId(userId);
                tmpAdd.setTopic(addDto.getTopic());
                if (Boolean.TRUE.equals(addDto.getJobNotice())) {
                    tmpAdd.setTenantId(addDto.getTenantId());
                    tmpAdd.setIsAutoFillSpecial(true);
                }
                if (CollUtil.isNotEmpty(userMap) && userMap.containsKey(userId)) {
                    tmpAdd.setConsumerName(userMap.get(userId).getName());
                }
                tmpAdd.setStatus(MsgStatus.NO_READ.getCode());
                consumptionAddDtoList.add(tmpAdd);
            }
        }
        if (CollUtil.isNotEmpty(consumptionAddDtoList)) {
            messageConsumptionBiz.batchAdd(consumptionAddDtoList);
        }
    }

    private void sendMessage(MessageAddDto addDto, List<AccountUserViewDto> accountList) {
        //发送钉钉消息
        if (addDto.getChannelList().contains(Channel.DING_TALK.getCode())) {
            DingTalkSendTextParam param = new DingTalkSendTextParam();
            param.setContent(addDto.getContent());
            param.setUserList(accountList.stream().map(AccountUserViewDto::getWorkNo).toList());
            DingTalkResp dingTalkResp = dingTalkClient.sendTextMsg(param);
            if (!dingTalkResp.isSuccess()) {
                log.error("发送钉钉消息失败:{}", dingTalkResp.getErrMsg());
                throw new CheckedException("发送钉钉消息失败," + dingTalkResp.getErrMsg());
            }
            addDto.setTaskId(dingTalkResp.getTaskId());
        }
        if (addDto.getChannelList().contains(Channel.MAIL.getCode())) {
            MailAccount account = initMailAccount();
            List<String> emailList = accountList.stream().map(AccountUserViewDto::getEmail).filter(StrUtil::isNotBlank).toList();
            try {
                MailSSLSocketFactory sslSocketFactory = new MailSSLSocketFactory();
                sslSocketFactory.setTrustAllHosts(true);
                account.setCustomProperty("mail.smtp.ssl.socketFactory", sslSocketFactory);
                if (CollUtil.isNotEmpty(emailList) && !emailList.isEmpty()) {
                    Mail.create(account)
                            .setTos(emailList.toArray(new String[0]))
                            .setTitle(addDto.getTopic())
                            .setContent(addDto.getContent())
                            .setHtml(false)
                            .send();
                }
            } catch (GeneralSecurityException e) {
                log.error(e.getMessage(), e);
                throw new ServiceException(e.getMessage());
            }

        }
    }

    private MailAccount initMailAccount() {
        MailAccount account = new MailAccount();
        account.setHost(host);
        account.setPort(port);
        account.setSslEnable(sslenable);
        account.setAuth(auth);
        account.setFrom(from);
        account.setUser(user);
        account.setPass(password);
        return account;
    }


    /**
     * 消息撤回
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean reCall(MessageModifyDto modifyDto) {
        //1. 获取信息的详情
        Message message = messageBiz.queryById(modifyDto.getId());
        if (message == null) {
            throw new CheckedException("消息不存在");
        }
        //钉钉消息撤回
        if (message.getChannel().contains(String.valueOf(Channel.DING_TALK.getCode()))) {
            //2. 撤回钉钉消息
            if (StrUtil.isNotBlank(message.getTaskId())) {
                DingTalkRecallParam param = new DingTalkRecallParam();
                param.setTaskId(message.getTaskId());
                DingTalkResp dingTalkResp = dingTalkClient.reCall(param);
                if (!dingTalkResp.isSuccess()) {
                    log.error("撤回钉钉消息失败:{}", dingTalkResp.getErrMsg());
                }
            }
        }
        //站内信撤回，要删除消息消费表中的数据
        if (message.getChannel().contains(String.valueOf(Channel.STATION_MAIL.getCode()))) {
            messageConsumptionBiz.remove(new LambdaQueryWrapper<MessageConsumption>().eq(MessageConsumption::getMessageId, message.getId()));
        }
        message.setStatus(MsgStatus.RECALL.getCode());
        return messageBiz.updateById(message);
    }

    /**
     * 批量删除
     *
     * @param idList id列表
     * @return {@link Boolean }
     */
    @Override
    public Boolean batchDelete(List<String> idList) {
        List<Message> messages = messageBiz.queryList(MessageQueryDto.builder().idList(idList).build());
        if (CollUtil.isEmpty(messages)) {
            throw new CheckedException("当次批量删除的消息记录存在问题，请查验");
        }
        List<Message> checkList = messages.stream().filter(i -> !i.getStatus().equals(MsgStatus.RECALL.getCode())).toList();
        if (CollUtil.isNotEmpty(checkList)) {
            throw new CheckedException("主题:" + checkList.stream().map(Message::getTopic).collect(Collectors.joining(",")) + " 的消息不是撤回状态，无法删除");
        }
        return messageBiz.remove(new LambdaQueryWrapper<Message>().in(Message::getId, idList));
    }

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link MessageViewDto }>
     */
    @Override
    public List<MessageViewDto> queryList(MessageQueryDto queryDto) {

        List<Message> messages = messageBiz.queryList(queryDto);
        if (CollUtil.isEmpty(messages)) {
            return null;
        }
        List<MessageViewDto> messageViewDtoList = MessageMapper.INSTANCE.entityList2ViewDtoList(messages);
        initListResult(messageViewDtoList);
        return messageViewDtoList;
    }

    /**
     * 分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link MessageViewDto }>
     */
    @Override
    public PageInfo<MessageViewDto> queryPage(MessageQueryDto queryDto) {
        if (CollUtil.isNotEmpty(queryDto.getCreateTimeList())) {
            queryDto.setStartCreateTime(queryDto.getCreateTimeList().get(0));
            queryDto.setEndCreateTime(queryDto.getCreateTimeList().get(1));
        }
        PageInfo<MessageViewDto> pageInfo = messageBiz.queryMessagePage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 通过主键查询对象
     *
     * @param id 身份证件
     * @return {@link MessageViewDto }
     */
    @Override
    public MessageViewDto queryById(String id) {
        Message message = messageBiz.queryById(id);
        if (message == null) {
            return null;
        }
        MessageViewDto messageViewDto = MessageMapper.INSTANCE.entity2ViewDto(message);
        initVoResult(messageViewDto);
        return messageViewDto;
    }

    /**
     * 电子邮件确认发送
     *
     * @param emailMessageParameter 邮件信息参数
     * @author lifuhao
     * @date 2024/11/27 10:53:54
     */
    @Override
    public void emailConfirm(EmailMessageParameter emailMessageParameter) {
//        sendUmsEmail(emailMessageParameter);
        //sendEmail(emailMessageParameter);
    }

    private void sendEmail(EmailMessageParameter emailMessageParameter) {
        InputStream inputStream;
        MailAccount account = initMailAccount();

        try {
            account.setSslEnable(account.isSslEnable());
            //安踏邮件发送需要，别改动，可以抽成配置 zhuangwj
            account.setStarttlsEnable(false);
            account.setCustomProperty("mail.smtp.ssl.trust", "*");
            account.setCustomProperty("mail.smtp.starttls.enable", "false");
            account.setCustomProperty("mail.smtp.starttls.required", "false");
            MailSSLSocketFactory sslSocketFactory = new MailSSLSocketFactory();
            sslSocketFactory.setTrustAllHosts(true);
            account.setCustomProperty("mail.smtp.ssl.socketFactory", sslSocketFactory);
            Mail mail = Mail.create(account)
                    .setTos(emailMessageParameter.getToEmailList().toArray(String[]::new))
                    .setCcs(emailMessageParameter.getCcEmailList().toArray(String[]::new))
                    .setTitle(emailMessageParameter.getSubject())
                    .setContent(emailMessageParameter.getMsg())
                    .setHtml(true);

            if (CollUtil.isNotEmpty(emailMessageParameter.getCourseList())) {
                // 加载xls文档URL
                URL url = new URL(emailMessageParameter.getCourseList().get(0).getFilePath());
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                inputStream = conn.getInputStream();
                // 格式化日期时间为字符串  作为文件名
                String fileName = emailMessageParameter.getCourseList().get(0).getFileName();
                // 获取字节数组
                byte[] bytesPdf = readInputStream(inputStream);
                mail.setFiles(FileUtil.writeBytes(bytesPdf, fileName));
            }
        } catch (Exception e) {
            log.error("发送邮件失败!", e);
            throw new ServiceException("发送邮件失败!");
        }
    }

    /**
     * 发送UMS邮件
     *
     * @param emailMessageParameter 输入流
     * @return {@link byte[] }
     * @author lifuhao
     * @date 2024/11/27 10:53:54
     */
//    public void sendUmsEmail(EmailMessageParameter emailMessageParameter) {
//        try {
//            MsgTopicReq req = new MsgTopicReq();
//            //设置消息主题编码
//            req.setTopicCode(UmsTopic.CHANG_TING_EMAIL.getCode());
//            //设置消息模板参数
//            req.setTempParam("title", emailMessageParameter.getSubject());
//            req.setTempParam("content", emailMessageParameter.getMsg());
//            //添加邮件渠道
//            MsgChannelReq channelReq = new MsgChannelReq(ChannelConst.MAIL, emailMessageParameter.getToEmailList());
//            //消息主题的推送模式设置为批量时，支持发给抄送人，否则为单条发送
//            channelReq.setExtParam(MailExtConst.CC_IDS, String.join(";", emailMessageParameter.getCcEmailList()));
//
//            if (CollUtil.isNotEmpty(emailMessageParameter.getCourseList())) {
//                URL url = new URL(emailMessageParameter.getCourseList().get(0).getFilePath());
//                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
//                InputStream inputStream = conn.getInputStream();
//                // 格式化日期时间为字符串  作为文件名
//                String fileName = emailMessageParameter.getCourseList().get(0).getFileName();
//                // 获取字节数组
//                byte[] bytesPdf = readInputStream(inputStream);
//                //单文件上传，不超过100M
//                UploadFileReq uploadFileReq = new UploadFileReq();
//                uploadFileReq.setByteArray(bytesPdf, fileName);
//                UploadFileResp uploadFileResp = umsClient.uploadFile(uploadFileReq);
//                //设置邮件附件，如果已知附件地址，可不用上传，直接指定
//                if (uploadFileResp != null) {
//                    RemoteFileBag fileBag = new RemoteFileBag();
//                    fileBag.addFile(emailMessageParameter.getCourseList().get(0).getFileName(), uploadFileResp.getUrl());
//                    //注意：fileBag必须Json序列化
//                    channelReq.setExtParam(MailExtConst.ATTACHMENTS, JsonUtil.toJson(fileBag));
//                }
//            }
//            req.addChannel(channelReq);
//            //发送消息
//            umsClient.sendMsg(req);
//        } catch (Exception e) {
//            log.error("消息中心发送邮件失败!", e);
//            throw new ServiceException("发送邮件失败!");
//        }
//    }

    /**
     * 读取输入流  (InputStream转字节数组)
     *
     * @param inputStream 输入流
     * @return {@link byte[] }
     * @author lifuhao
     * @date 2024/07/15 16:55:40
     */
    public static byte[] readInputStream(InputStream inputStream) throws IOException {
        byte[] buffer = new byte[1024];
        int len;
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        while ((len = inputStream.read(buffer)) != -1) {
            bos.write(buffer, 0, len);
        }
        bos.close();
        return bos.toByteArray();
    }

    /**
     * 初始化对象查询结果
     *
     * @param messageViewDto 消息视图dto
     */
    private void initVoResult(MessageViewDto messageViewDto) {
        //通道数据转换
        messageViewDto.setChannelList(Arrays.stream(messageViewDto.getChannel().split(","))
                .toList());
        //收件人列表
        messageViewDto.setRecipientList(Arrays.stream(messageViewDto.getRecipient().split(",")).toList());
    }


    /**
     * 初始化列表查询结果
     */
    private void initListResult(List<MessageViewDto> messageViewDtoList) {
        if (CollUtil.isNotEmpty(messageViewDtoList)) {
            for (MessageViewDto messageViewDto : messageViewDtoList) {
                messageViewDto.setStatusName(MsgStatus.getNameByCode(messageViewDto.getStatus()));
                messageViewDto.setBtnsStatus(messageViewDto.getStatus());
                if (StrUtil.isNotBlank(messageViewDto.getChannel())) {
                    List<String> nameList = new ArrayList<>();
                    String[] split = messageViewDto.getChannel().split(",");
                    messageViewDto.setChannelList(Arrays.stream(split).toList());
                    for (String type : split) {
                        nameList.add(Channel.getNameByCode(Integer.valueOf(type)));
                    }
                    if (CollUtil.isNotEmpty(nameList)) {
                        messageViewDto.setChannelStr(StrUtil.join(",", nameList));
                    }
                }
                if (StrUtil.isNotBlank(messageViewDto.getRecipient())) {
                    messageViewDto.setRecipientList(Arrays.stream(messageViewDto.getRecipient().split(",")).toList());

                }
            }
        }
    }
}
