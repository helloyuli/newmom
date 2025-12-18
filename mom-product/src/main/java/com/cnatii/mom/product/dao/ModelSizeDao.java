package com.cnatii.mom.product.dao;

import com.cnatii.mom.product.entity.ModelSize;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 款式基础信息-关联尺码 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2023-09-26
 */
@Mapper
public interface ModelSizeDao extends BaseMapper<ModelSize> {

}
