package com.cnatii.mom.wms.dao;

import com.cnatii.mom.wms.entity.StockReceipt;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * WMS库存表 Dao 接口
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Mapper
public interface StockReceiptDao extends BaseMapper<StockReceipt> {

}
