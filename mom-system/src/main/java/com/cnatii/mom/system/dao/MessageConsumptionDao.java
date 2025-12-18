package com.cnatii.mom.system.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.system.dto.view.MessageConsumptionViewDto;
import com.cnatii.mom.system.entity.MessageConsumption;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 消息消费表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2024-07-03
 */
@Mapper
public interface MessageConsumptionDao extends BaseMapper<MessageConsumption> {

    List<MessageConsumptionViewDto> queryMyMessageList(@Param(Constants.WRAPPER) Wrapper<MessageConsumption> queryWrapper);
}
