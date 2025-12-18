package com.cnatii.mom.pdm.service;


import com.cnatii.mom.common.pdm.dto.query.ModelMessageConsumptionQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageConsumptionViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageRecordViewDto;
import com.cnatii.mom.pdm.vo.output.ModelMessageConsumptionGetVo;
import com.cnatii.mom.pdm.vo.output.ModelMessageRecordGetVo;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

/**
 * <p>
 * 款式消息消费表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-07-08
 */
public interface ModelMessageConsumptionService {

    /**
     * 查询我的交互信息列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelMessageConsumptionViewDto }>
     */
    List<ModelMessageConsumptionViewDto> queryMyMessageList(ModelMessageConsumptionQueryDto queryDto);


    /**
     * 查询我的消息详情
     *
     * @param pid pid
     * @return {@link ModelMessageConsumptionGetVo }
     */
    ModelMessageRecordViewDto queryMyMessageDetail(String pid);
}
