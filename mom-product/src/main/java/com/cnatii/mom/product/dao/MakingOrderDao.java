package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.product.entity.MakingOrder;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 生产制单表 Dao 接口
 * </p>
 *
 * @author hucj
 * @since 2025-11-04
 */
@Mapper
public interface MakingOrderDao extends BaseMapper<MakingOrder> {

}
