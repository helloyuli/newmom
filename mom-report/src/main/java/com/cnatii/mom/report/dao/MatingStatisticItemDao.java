package com.cnatii.mom.report.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.report.entity.MatingStatisticItem;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 报工记录表 Dao 接口
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@Mapper
public interface MatingStatisticItemDao extends BaseMapper<MatingStatisticItem> {
}
