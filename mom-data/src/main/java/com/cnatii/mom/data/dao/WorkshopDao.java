package com.cnatii.mom.data.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.data.entity.Workshop;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 工段表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper
public interface WorkshopDao extends BaseMapper<Workshop> {

}
