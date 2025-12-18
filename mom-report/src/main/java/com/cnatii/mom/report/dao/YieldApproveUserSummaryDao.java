package com.cnatii.mom.report.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.report.entity.YieldApproveUserSummary;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 吊挂产量上报汇总表 Dao 接口
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
@Mapper
public interface YieldApproveUserSummaryDao extends BaseMapper<YieldApproveUserSummary> {
    /**
     * 获取初始化汇总表
     *
     * @param articleNo 物料号
     * @return
     */
    List<YieldApproveUserSummary> getInitYieldApproveUserSummary(@Param("articleNo") String articleNo);
}
