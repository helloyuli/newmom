package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.ModelMessageRecordAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageRecordQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageRecordViewDto;

import java.util.List;

/**
 * <p>
 * 款式消息记录表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelMessageRecordService {


    /**
     * 查询消息列表（存在消息层级）
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelMessageRecordViewDto }>
     */
    List<ModelMessageRecordViewDto> queryMessageList(ModelMessageRecordQueryDto queryDto);


    /**
     * 添加一级消息
     *
     * @param addDto 查询dto
     */
    void addParentMessage(ModelMessageRecordAddDto addDto);


    /**
     * 添加二级消息
     *
     * @param addDto 添加dto
     */
    void addSonMessage(ModelMessageRecordAddDto addDto);


    /**
     * 删除父邮件
     *
     * @param pid pid
     */
    void removeParentMessage(String pid);


    /**
     * 已读取
     *
     * @param id 身份证件
     */
    void alreadyRead(String id);


    /**
     * 删除消息
     *
     * @param id 身份证件
     */
    void deleteMessage(String id);
}
