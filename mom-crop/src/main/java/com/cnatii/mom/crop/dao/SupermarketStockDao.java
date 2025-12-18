package com.cnatii.mom.crop.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.crop.entity.SupermarketStock;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 裁片库存表 Dao 接口
 * </p>
 *
 * @author csy
 * @since 2023-11-11
 */
@Mapper
public interface SupermarketStockDao extends BaseMapper<SupermarketStock> {

}
