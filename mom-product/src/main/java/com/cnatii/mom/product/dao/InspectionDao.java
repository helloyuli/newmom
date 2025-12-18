package com.cnatii.mom.product.dao;

import com.cnatii.mom.product.entity.Inspection;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 巡检管理主表 Dao 接口
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@Mapper
public interface InspectionDao extends BaseMapper<Inspection> {

}
