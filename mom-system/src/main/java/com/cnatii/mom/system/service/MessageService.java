package com.cnatii.mom.system.service;


import com.cnatii.mom.common.core.vo.EmailPutVo;
import com.cnatii.mom.common.system.dto.add.EmailMessageParameter;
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
public interface MessageService {

    /**
     * 创建通知
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     */
    void createNotice(MessageAddDto addDto);


    /**
     * 添加消息
     *
     * @param addDto 添加dto
     */
    void addMessage(MessageAddDto addDto);


    /**
     * 消息撤回
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    Boolean reCall(MessageModifyDto modifyDto);


    /**
     * 批量删除
     *
     * @param idList id列表
     * @return {@link Boolean }
     */
    Boolean batchDelete(List<String> idList);

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link MessageViewDto }>
     */
    List<MessageViewDto> queryList(MessageQueryDto queryDto);


    /**
     * 分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link MessageViewDto }>
     */
    PageInfo<MessageViewDto> queryPage(MessageQueryDto queryDto);

    /**
     * 通过主键查询对象
     *
     * @param id 身份证件
     * @return {@link MessageViewDto }
     */
    MessageViewDto queryById(String id);

    /**
     * 电子邮件确认
     *
     * @param emailMessageParameter 发送邮件参数
     * @author lifuhao
     * @date 2024/11/27 10:32:34
     */
    void emailConfirm(EmailMessageParameter emailMessageParameter);

}
