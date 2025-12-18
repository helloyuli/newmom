package com.cnatii.mom.system.biz;

import com.cnatii.mom.system.entity.MessageConsumption;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.system.dto.add.MessageConsumptionAddDto;
import com.cnatii.mom.common.system.dto.modify.MessageConsumptionModifyDto;
import com.cnatii.mom.common.system.dto.query.MessageConsumptionQueryDto;
import com.cnatii.mom.common.system.dto.view.MessageConsumptionViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 消息消费表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-07-03
 */
public interface MessageConsumptionBiz extends IService<MessageConsumption> {

    /**
     * 新增消息消费表信息
     *
     * @param addMessageConsumptionDto 新增消息消费表信息
     * @return 新增消息消费表信息
     */
    Boolean add(MessageConsumptionAddDto addMessageConsumptionDto);


    /**
     * 批量新增消息消费表信息
     *
     * @param addMessageConsumptionDtoList 批量新增消息消费表信息
     * @return 批量新增消息消费表信息
     */
    Boolean batchAdd(List<MessageConsumptionAddDto> addMessageConsumptionDtoList);


    /**
     * 更新消息消费表信息
     *
     * @param modifyMessageConsumptionDto 更新消息消费表信息
     * @return 更新消息消费表信息
     */
    Boolean update(MessageConsumptionModifyDto modifyMessageConsumptionDto);


    /**
     * 删除消息消费表信息
     *
     * @param id 消息消费表Id
     * @return 删除消息消费表信息
     */
    Boolean delete(String id);


    /**
     * 根据消息消费表ID查询消息消费表信息
     *
     * @param id 消息消费表ID
     * @return 根据消息消费表ID查询消息消费表信息
     */
    MessageConsumption queryById(String id);


    /**
     * 根据条件查询消息消费表 信息
     *
     * @param queryMessageConsumptionDto 查询消息消费表dto
     * @return 消息消费表 信息
     */
    MessageConsumption queryByModel(MessageConsumptionQueryDto queryMessageConsumptionDto);


    /**
     * 查询消息消费表列表（不分页）
     *
     * @param queryMessageConsumptionDto 查询消息消费表dto
     * @return 消息消费表列表
     */
    List<MessageConsumption> queryList(MessageConsumptionQueryDto queryMessageConsumptionDto);


    /**
     * 分页查询消息消费表列表
     *
     * @param queryMessageConsumptionDto 查询消息消费表dto
     * @return 消息消费表列表
     */
    PageInfo<MessageConsumptionViewDto> queryMessageConsumptionPage(MessageConsumptionQueryDto queryMessageConsumptionDto);

    /**
     * 查询我消息列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link MessageConsumptionViewDto }>
     */
    List<MessageConsumptionViewDto> queryMyMessageList(MessageConsumptionQueryDto queryDto);

    /**
     * 分页查询我消息列表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link MessageConsumptionViewDto }>
     */
    PageInfo<MessageConsumptionViewDto> queryMyMessagePage(MessageConsumptionQueryDto queryDto);

}
