package com.cnatii.mom.system.service;


import com.cnatii.mom.common.system.dto.modify.MessageConsumptionModifyDto;
import com.cnatii.mom.common.system.dto.modify.MessageModifyDto;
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
public interface MessageConsumptionService {


    /**
     * 查询我的信息
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link MessageConsumptionViewDto }>
     */
    List<MessageConsumptionViewDto> queryMyMessage(MessageConsumptionQueryDto queryDto);


    /**
     * 查询我消息页面带分页
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link MessageConsumptionViewDto }>
     */
    PageInfo<MessageConsumptionViewDto> queryMyMessagePage(MessageConsumptionQueryDto queryDto);

    /**
     * 标记已读
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    Boolean pointRead(MessageConsumptionModifyDto modifyDto);


    /**
     * 批量标记已读
     *
     * @param idList id列表
     * @return {@link Boolean }
     */
    Boolean batchPointRead(List<String> idList);


    /**
     * 查询未读消息数量
     *
     * @return {@link List }<{@link MessageConsumptionViewDto }>
     */
    List<MessageConsumptionViewDto> queryNoReadNum();
}
