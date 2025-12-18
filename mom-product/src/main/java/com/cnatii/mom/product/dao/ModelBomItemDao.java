package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.product.entity.ModelBomItem;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 款式BOM-关联明细 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2023-09-19
 */
@Mapper
public interface ModelBomItemDao extends BaseMapper<ModelBomItem> {

}
