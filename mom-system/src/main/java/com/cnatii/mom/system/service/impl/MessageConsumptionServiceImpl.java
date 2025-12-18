package com.cnatii.mom.system.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.data.FileType;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgStatus;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.pdm.client.ModelMessageConsumptionClient;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageConsumptionQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageConsumptionViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.dto.modify.MessageConsumptionModifyDto;
import com.cnatii.mom.common.system.dto.modify.MessageModifyDto;
import com.cnatii.mom.common.system.dto.query.MessageConsumptionQueryDto;
import com.cnatii.mom.common.system.dto.query.MessageQueryDto;
import com.cnatii.mom.common.system.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.system.dto.view.MessageConsumptionViewDto;
import com.cnatii.mom.system.biz.MessageBiz;
import com.cnatii.mom.system.biz.MessageConsumptionBiz;
import com.cnatii.mom.system.biz.WorkFileBiz;
import com.cnatii.mom.system.entity.Message;
import com.cnatii.mom.system.entity.MessageConsumption;
import com.cnatii.mom.system.entity.WorkFile;
import com.cnatii.mom.system.mapper.MessageConsumptionMapper;
import com.cnatii.mom.system.service.MessageConsumptionService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 消息消费表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-07-03
 */
@Service
public class MessageConsumptionServiceImpl implements MessageConsumptionService {

    @Resource
    private MessageConsumptionBiz biz;

    @Resource
    private MessageBiz messageBiz;

    @Resource
    private WorkFileBiz workFileBiz;

    @Resource
    private ModelMessageConsumptionClient modelMessageConsumptionClient;

    /**
     * 查询我的信息
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link MessageConsumptionViewDto }>
     */
    @Override
    public List<MessageConsumptionViewDto> queryMyMessage(MessageConsumptionQueryDto queryDto) {
        queryDto.setConsumerId(LoginHelper.getUserId());
        //创建时间区间
        if (CollUtil.isNotEmpty(queryDto.getCreateTimeList())) {
            queryDto.setStartCreateTime(queryDto.getCreateTimeList().get(0));
            queryDto.setEndCreateTime(queryDto.getCreateTimeList().get(1));
        }
        List<MessageConsumptionViewDto> viewList = biz.queryMyMessageList(queryDto);
        if (CollUtil.isEmpty(viewList)) {
            return null;
        }
        initListResult(viewList);
        return viewList;
    }

    /**
     * 查询我消息页面带分页
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link MessageConsumptionViewDto }>
     */
    @Override
    public PageInfo<MessageConsumptionViewDto> queryMyMessagePage(MessageConsumptionQueryDto queryDto) {
        queryDto.setConsumerId(LoginHelper.getUserId());
        //创建时间区间
        if (CollUtil.isNotEmpty(queryDto.getCreateTimeList())) {
            queryDto.setStartCreateTime(queryDto.getCreateTimeList().get(0));
            queryDto.setEndCreateTime(queryDto.getCreateTimeList().get(1));
        }
        PageInfo<MessageConsumptionViewDto> pageInfo = biz.queryMyMessagePage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }


    /**
     * 标记已读
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean pointRead(MessageConsumptionModifyDto modifyDto) {
        MessageConsumption message = biz.queryById(modifyDto.getId());
        if (MsgStatus.READ.getCode().equals(message.getStatus())) {
            throw new CheckedException("当前记录已经是已读状态了");
        }
        message.setStatus(MsgStatus.READ.getCode());
        return biz.updateById(message);
    }

    /**
     * 批量标记已读
     *
     * @param idList id列表
     * @return {@link Boolean }
     */
    @Override
    public Boolean batchPointRead(List<String> idList) {
        List<MessageConsumption> messages = biz.queryList(MessageConsumptionQueryDto.builder().idList(idList).build());
        if (CollUtil.isEmpty(messages)) {
            throw new CheckedException("当次批量标记已读的消息记录存在问题，请查验");
        }
        List<MessageConsumption> checkList = messages.stream().filter(i -> !MsgStatus.NO_READ.getCode().equals(i.getStatus())).toList();
        if (CollUtil.isNotEmpty(checkList)) {
            throw new CheckedException("主题:" + checkList.stream().map(MessageConsumption::getTopic).collect(Collectors.joining(",")) + " 的消息不是未读状态，无法标记已读");
        }
        return biz.update(new LambdaUpdateWrapper<MessageConsumption>()
                .set(MessageConsumption::getStatus, MsgStatus.READ.getCode()).in(MessageConsumption::getId, idList));
    }

    /**
     * 查询未读消息数量
     *
     * @return {@link List }<{@link MessageConsumptionViewDto }>
     */
    @Override
    public List<MessageConsumptionViewDto> queryNoReadNum() {
        List<MessageConsumption> messageConsumptions = biz.queryList(MessageConsumptionQueryDto.builder().consumerId(LoginHelper.getUserId()).build());

        //查询交互消息
        List<ModelMessageConsumptionViewDto> talkMessageList = modelMessageConsumptionClient.queryMyMessageList(ModelMessageConsumptionQueryDto.builder().build());


        List<MessageConsumptionViewDto> returnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(talkMessageList)) {
            MessageConsumptionViewDto viewDto = new MessageConsumptionViewDto();
            viewDto.setMsgType(MsgType.TALK.getCode());
            viewDto.setMsgTypeName(MsgType.TALK.getName());
            viewDto.setNoReadNum(talkMessageList.stream().filter(i->MsgStatus.NO_READ.getCode().equals(i.getStatus())).count());
            returnList.add(viewDto);
        }else {
            MessageConsumptionViewDto viewDto = new MessageConsumptionViewDto();
            viewDto.setMsgType(MsgType.TALK.getCode());
            viewDto.setMsgTypeName(MsgType.TALK.getName());
            viewDto.setNoReadNum(0L);
            returnList.add(viewDto);
        }
        if (CollUtil.isNotEmpty(messageConsumptions)) {
            List<String> messageIdList = messageConsumptions.stream().map(MessageConsumption::getMessageId).distinct().toList();
            Map<Integer, List<String>> messageMap = null;
            if (CollUtil.isNotEmpty(messageIdList)) {
                List<Message> messages = messageBiz.queryList(MessageQueryDto.builder().idList(messageIdList).build());
                if (CollUtil.isNotEmpty(messages)) {
                    messageMap = messages.stream().collect(Collectors.groupingBy(Message::getMsgType, Collectors.mapping(Message::getId, Collectors.toList())));
                }
            }

            if (CollUtil.isNotEmpty(messageMap)) {
                messageMap.forEach((type, mssageIdList)->{
                    MessageConsumptionViewDto viewDto = new MessageConsumptionViewDto();
                    viewDto.setMsgType(type);
                    viewDto.setMsgTypeName(MsgType.getNameByCode(type));
                    viewDto.setNoReadNum(messageConsumptions.stream()
                            .filter(i->mssageIdList.contains(i.getMessageId()) && MsgStatus.NO_READ.getCode().equals(i.getStatus())).count());
                    returnList.add(viewDto);
                });
            }

        }else {
            MessageConsumptionViewDto viewDto = new MessageConsumptionViewDto();
            viewDto.setMsgType(MsgType.WARNING.getCode());
            viewDto.setMsgTypeName(MsgType.WARNING.getName());
            viewDto.setNoReadNum(0L);
            returnList.add(viewDto);

            viewDto = new MessageConsumptionViewDto();
            viewDto.setMsgType(MsgType.NOTICE.getCode());
            viewDto.setMsgTypeName(MsgType.NOTICE.getName());
            viewDto.setNoReadNum(0L);
            returnList.add(viewDto);
        }
        return returnList;
    }


    /**
     * 初始化列表查询结果
     *
     * @param viewList 视图列表
     */
    private void initListResult(List<MessageConsumptionViewDto> viewList){
        if (CollUtil.isNotEmpty(viewList)) {

            List<String> messageIdList = viewList.stream().map(MessageConsumptionViewDto::getMessageId).distinct().toList();
            Map<String, List<String>> fileMap = null;
            if (CollUtil.isNotEmpty(messageIdList)) {
                List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().linkIdList(messageIdList).fileType(FileType.IMAGE.getCode()).build());
                if (CollUtil.isNotEmpty(workFiles)) {
                    fileMap = workFiles.stream().collect(Collectors.groupingBy(WorkFile::getLinkId, Collectors.mapping(WorkFile::getUrl, Collectors.toList())));
                }
            }

            for (MessageConsumptionViewDto viewDto : viewList) {
                viewDto.setStatusName(MsgStatus.getNameByCode(viewDto.getStatus()));
                viewDto.setBtnsStatus(viewDto.getStatus());
                viewDto.setMsgTypeName(MsgType.getNameByCode(viewDto.getMsgType()));
                if (StrUtil.isNotBlank(viewDto.getChannel())) {
                    List<String> nameList = new ArrayList<>();
                    String[] split = viewDto.getChannel().split(",");
                    for (String type : split) {
                        nameList.add(Channel.getNameByCode(Integer.valueOf(type)));
                    }
                    if (CollUtil.isNotEmpty(nameList)) {
                        viewDto.setChannelStr(StrUtil.join(",", nameList));
                    }
                }
                if (CollUtil.isNotEmpty(fileMap) && fileMap.containsKey(viewDto.getMessageId())) {
                    viewDto.setImageUrl(fileMap.get(viewDto.getMessageId()));
                }
                if (StrUtil.isNotBlank(viewDto.getSelectParams())) {
                    JSONObject paramObj = JSONUtil.parseObj(viewDto.getSelectParams());
                    viewDto.setSelectParamsMap(paramObj);
                }
            }
        }
    }
}
