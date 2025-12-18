package com.cnatii.mom.pdm.dao;

import com.cnatii.mom.pdm.entity.WarehouseArea;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 库区维护表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper
public interface WarehouseAreaDao extends BaseMapper<WarehouseArea> {

    int totoalCount();

}
