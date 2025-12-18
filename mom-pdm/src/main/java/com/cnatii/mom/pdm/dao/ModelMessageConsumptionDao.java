package com.cnatii.mom.pdm.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageConsumptionViewDto;
import com.cnatii.mom.pdm.entity.ModelMessageConsumption;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 款式消息消费表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2024-07-08
 */
@Mapper
public interface ModelMessageConsumptionDao extends BaseMapper<ModelMessageConsumption> {

    /**
     * 查询我的互动消息列表
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link ModelMessageConsumptionViewDto }>
     */
    List<ModelMessageConsumptionViewDto> queryMyMessageList(@Param(Constants.WRAPPER) Wrapper<ModelMessageConsumption> queryWrapper);
}
