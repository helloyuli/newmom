package com.cnatii.mom.wms.dao;

import com.cnatii.mom.wms.entity.WarehouseArea;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 * WMS仓储库区表 Dao 接口
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Mapper
public interface WarehouseAreaDao extends BaseMapper<WarehouseArea> {

    /**
     * 查询最大的库区编码
     * @return
     */
    @Select("SELECT MAX(area_code) FROM wms_warehouse_area")
    String selectMaxAreaCode();
}
