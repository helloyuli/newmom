package com.cnatii.mom.data.dao;

import com.cnatii.mom.data.entity.Supplier;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 供应商信息维护 Dao 接口
 * </p>
 *
 * @author lfh
 * @since 2024-05-07
 */
@Mapper
public interface DataSupplierDao extends BaseMapper<Supplier> {

}
