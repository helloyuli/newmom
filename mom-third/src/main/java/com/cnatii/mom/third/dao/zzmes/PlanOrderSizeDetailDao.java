package com.cnatii.mom.third.dao.zzmes;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.third.entity.zzmes.PlanOrderSizeDetailEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-23
 */
@Mapper
@InterceptorIgnore(tenantLine = "true")
public interface PlanOrderSizeDetailDao extends BaseMapper<PlanOrderSizeDetailEntity> {
    /**
     * 查询计划订单尺码明细列表
     *
     * @param detailIdList 明细ID列表
     * @return 计划订单尺码明细列表
     */
    List<PlanOrderSizeDetailEntity> qryPlanOrderSizeDetailList(@Param("detailIdList") List<Long> detailIdList);
}
