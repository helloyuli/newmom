package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.product.entity.ModelPart;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 款式基础信息-部位表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Mapper
public interface ModelPartDao extends BaseMapper<ModelPart> {

}
