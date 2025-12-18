package com.cnatii.mom.third.dao.zzmes;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesPlanOrderDto;
import com.cnatii.mom.third.entity.zzmes.PlanOrderEntity;
import com.cnatii.mom.third.vo.input.ZZMesPlanOrderParam;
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
public interface PlanOrderDao extends BaseMapper<PlanOrderEntity> {
    /**
     * 根据审核日期查询订单
     */
    List<ThirdZZMesPlanOrderDto> getOrderInfo(@Param("param") ZZMesPlanOrderParam param);

}
