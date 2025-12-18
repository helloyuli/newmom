package com.cnatii.mom.wms.dao;

import com.cnatii.mom.wms.entity.InReceipt;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * WMS入库单主表 Dao 接口
 * </p>
 *
 * @author lfh
 * @since 2024-04-18
 */
@Mapper
public interface InReceiptDao extends BaseMapper<InReceipt> {

}
