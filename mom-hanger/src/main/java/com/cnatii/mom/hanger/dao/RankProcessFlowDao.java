package com.cnatii.mom.hanger.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.cnatii.mom.hanger.entity.RankProcessFlow;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 人机排位工序流 Dao 接口
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@Mapper
public interface RankProcessFlowDao extends BaseMapper<RankProcessFlow> {

    /**
     * 查询重要工序
     *
     * @param queryWrapper 查询包装器
     * @return {@link RankProcessFlowViewDto }
     */
    RankProcessFlowViewDto queryImportantProcessModel(@Param(Constants.WRAPPER) Wrapper<RankProcessFlow> queryWrapper);
}
