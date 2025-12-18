package com.cnatii.mom.report.dao;

import com.cnatii.mom.report.entity.YearProductionDetail;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据 Dao 接口
 * </p>
 *
 * @author sxm
 * @since 2024-04-22
 */
@Mapper
public interface YearProductionDetailDao extends BaseMapper<YearProductionDetail> {

    Integer allCompleteOrderCount();

}
