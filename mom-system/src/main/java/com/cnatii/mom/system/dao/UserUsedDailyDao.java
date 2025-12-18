package com.cnatii.mom.system.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.common.system.dto.query.UserUsedDailyUserSummaryQueryDto;
import com.cnatii.mom.common.system.dto.view.UserUsedDailyUserSummaryViewDto;
import com.cnatii.mom.common.system.dto.view.UserUsedMenuViewDto;
import com.cnatii.mom.system.entity.UserUsedDaily;
import com.cnatii.mom.system.vo.export.UserUsedSummaryVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * Dao 接口
 * </p>
 *
 * @author zhuangwj
 * @since 2024-09-10
 */
@Mapper
public interface UserUsedDailyDao extends BaseMapper<UserUsedDaily> {

    /**
     * 查询用户列表
     *
     * @param query
     * @return
     */
    List<String> queryUserListByDate(@Param("query") UserUsedDailyUserSummaryQueryDto query);

    /**
     * 查询用户使用天数汇总
     *
     * @param query
     * @return
     */
    Integer selectUsedDateCount(@Param("query") UserUsedDailyUserSummaryQueryDto query);
    /**
     * 查询用户使用汇总
     *
     * @param query
     * @return
     */
    List<UserUsedDailyUserSummaryViewDto> selectUserCount(@Param("query") UserUsedDailyUserSummaryQueryDto query);
    /**
     * 查询用户类型使用汇总
     *
     * @param query
     * @return
     */
    List<UserUsedDailyUserSummaryViewDto> selectUserTypeCount(@Param("query") UserUsedDailyUserSummaryQueryDto query);

    /**
     * 查询菜单使用详情
     *
     * @param query
     * @return
     */
    List<UserUsedMenuViewDto> selectUseMenuData(@Param("query") UserUsedDailyUserSummaryQueryDto query);

    /**
     * 查询用户菜单功能使用汇总
     *
     * @param query
     * @return
     */
    List<UserUsedSummaryVo> selectUserUseMenuFunction(@Param("query") UserUsedDailyUserSummaryQueryDto query);

    /**
     * 查询用户菜单使用汇总
     *
     * @param query
     * @return
     */
    List<UserUsedSummaryVo> selectUserUseMenu(@Param("query") UserUsedDailyUserSummaryQueryDto query);


    /**
     * 查询功能使用数量
     *
     * @param query
     * @return
     */
    Integer selectUseFunctionCount(@Param("query") UserUsedDailyUserSummaryQueryDto query);
    /**
     * 查询菜单使用数量
     *
     * @param query
     * @return
     */
    Integer selectModuleNameCount(@Param("query") UserUsedDailyUserSummaryQueryDto query);

    /**
     * 查询用户使用人天总数
     *
     * @param query
     * @return
     */
    Integer selectUserDaySummary(@Param("query") UserUsedDailyUserSummaryQueryDto query);

    /**
     * 查询使用总次数
     *
     * @param query
     * @return
     */
    Integer selectClickFrequencySummary(@Param("query") UserUsedDailyUserSummaryQueryDto query);
}
