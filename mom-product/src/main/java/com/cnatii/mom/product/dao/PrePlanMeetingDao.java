package com.cnatii.mom.product.dao;

import com.cnatii.mom.product.entity.PrePlanMeeting;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 产前计划会议表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
@Mapper
public interface PrePlanMeetingDao extends BaseMapper<PrePlanMeeting> {

    /**
     * 查询最大的数字会议编号
     *
     * @return {@link Integer }
     */
    Integer selectMaxMeetIntNo();
}
