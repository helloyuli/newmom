package com.cnatii.mom.data.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.data.entity.Dictionary;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 数据字典表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper
public interface DataDictionaryDao extends BaseMapper<Dictionary> {

}
