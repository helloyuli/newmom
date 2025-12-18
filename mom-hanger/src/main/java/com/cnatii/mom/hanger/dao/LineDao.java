package com.cnatii.mom.hanger.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.hanger.entity.Line;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 吊挂产线管理 Dao 接口
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Mapper
public interface LineDao extends BaseMapper<Line> {

}
