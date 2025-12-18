package com.cnatii.mom.lower.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.lower.entity.CodeTemplate;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 导入模板表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-09-01
 */
@Mapper
public interface LowerCodeTemplateDao extends BaseMapper<CodeTemplate> {

}
