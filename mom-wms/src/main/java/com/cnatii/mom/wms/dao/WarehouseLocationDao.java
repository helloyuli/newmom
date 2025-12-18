package com.cnatii.mom.wms.dao;

import com.cnatii.mom.wms.entity.WarehouseLocation;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 * WMS仓储库位表 Dao 接口
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Mapper
public interface WarehouseLocationDao extends BaseMapper<WarehouseLocation> {
    /**
     * 查询最大的库位编码
     * @return
     */
    @Select("SELECT MAX(location_code) FROM wms_warehouse_location")
    String selectMaxLoactionCode();
}
