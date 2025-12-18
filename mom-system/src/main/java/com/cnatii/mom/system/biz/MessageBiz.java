package com.cnatii.mom.system.biz;

import com.cnatii.mom.system.entity.Message;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.common.system.dto.modify.MessageModifyDto;
import com.cnatii.mom.common.system.dto.query.MessageQueryDto;
import com.cnatii.mom.common.system.dto.view.MessageViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 消息通知表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
public interface MessageBiz extends IService<Message> {

    /**
     * 新增消息通知表信息
     *
     * @param addMessageDto 新增消息通知表信息
     * @return 新增消息通知表信息
     */
    Message add(MessageAddDto addMessageDto);


    /**
     * 批量新增消息通知表信息
     *
     * @param addMessageDtoList 批量新增消息通知表信息
     * @return 批量新增消息通知表信息
     */
    Boolean batchAdd(List<MessageAddDto> addMessageDtoList);


    /**
     * 更新消息通知表信息
     *
     * @param modifyMessageDto 更新消息通知表信息
     * @return 更新消息通知表信息
     */
    Boolean update(MessageModifyDto modifyMessageDto);


    /**
     * 删除消息通知表信息
     *
     * @param id 消息通知表Id
     * @return 删除消息通知表信息
     */
    Boolean delete(String id);


    /**
     * 根据消息通知表ID查询消息通知表信息
     *
     * @param id 消息通知表ID
     * @return 根据消息通知表ID查询消息通知表信息
     */
    Message queryById(String id);


    /**
     * 根据条件查询消息通知表 信息
     *
     * @param queryMessageDto 查询消息通知表dto
     * @return 消息通知表 信息
     */
    Message queryByModel(MessageQueryDto queryMessageDto);


    /**
     * 查询消息通知表列表（不分页）
     *
     * @param queryMessageDto 查询消息通知表dto
     * @return 消息通知表列表
     */
    List<Message> queryList(MessageQueryDto queryMessageDto);


    /**
     * 分页查询消息通知表列表
     *
     * @param queryMessageDto 查询消息通知表dto
     * @return 消息通知表列表
     */
    PageInfo<MessageViewDto> queryMessagePage(MessageQueryDto queryMessageDto);

}
