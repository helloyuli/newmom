package com.cnatii.mom.wms.dao;

import com.cnatii.mom.wms.entity.OutInReceipt;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * WMS出入库汇总 Dao 接口
 * </p>
 *
 * @author lfh
 * @since 2024-06-12
 */
@Mapper
public interface OutInReceiptDao extends BaseMapper<OutInReceipt> {

}
