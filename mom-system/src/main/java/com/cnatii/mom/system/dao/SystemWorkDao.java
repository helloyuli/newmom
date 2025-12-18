package com.cnatii.mom.system.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.system.entity.SystemWork;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 系统运行报表 Dao 接口
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
@Mapper
public interface SystemWorkDao extends BaseMapper<SystemWork> {
}
