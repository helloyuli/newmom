package com.cnatii.mom.pdm.dao;

import com.cnatii.mom.pdm.entity.WarehouseLocal;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 库位维护表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper
public interface WarehouseLocalDao extends BaseMapper<WarehouseLocal> {

    int totoalCount();
}
