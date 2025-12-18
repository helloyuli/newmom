package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.product.entity.OrderAuditHis;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 销售订单变更记录 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
@Mapper
public interface OrderAuditHisDao extends BaseMapper<OrderAuditHis> {

}
