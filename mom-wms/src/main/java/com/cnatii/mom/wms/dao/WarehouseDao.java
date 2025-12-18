package com.cnatii.mom.wms.dao;

import com.cnatii.mom.wms.entity.Warehouse;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 * WMS仓库表 Dao 接口
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Mapper
public interface WarehouseDao extends BaseMapper<Warehouse> {
    /**
     * 查询最大的仓库编码
     * @return
     */
    @Select("SELECT MAX(warehouse_code) FROM wms_warehouse")
    String selectMaxWarehouseCoder();
}
