package com.cnatii.mom.report.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.report.entity.MatingStatistic;
import com.cnatii.mom.report.entity.MatingStatisticMain;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 报工记录表 Dao 接口
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@Mapper
public interface MatingStatisticMainDao extends BaseMapper<MatingStatisticMain> {
    MatingStatistic queryMatingStatistic(@Param("modelId") String modelId);

}
