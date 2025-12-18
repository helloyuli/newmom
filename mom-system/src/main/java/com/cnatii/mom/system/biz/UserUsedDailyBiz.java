package com.cnatii.mom.system.biz;

import com.cnatii.mom.system.entity.UserUsedDaily;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.system.dto.add.UserUsedDailyAddDto;
import com.cnatii.mom.common.system.dto.query.UserUsedDailyQueryDto;
import com.cnatii.mom.common.system.dto.view.UserUsedDailyViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-09-10
 */
public interface UserUsedDailyBiz extends IService<UserUsedDaily> {


    /**
     * 批量新增信息
     *
     * @param addUserUsedDailyDtoList 批量新增信息
     * @return 批量新增信息
     */
    Boolean batchAdd(List<UserUsedDailyAddDto> addUserUsedDailyDtoList);

    /**
     * 查询列表（不分页）
     *
     * @param queryUserUsedDailyDto 查询dto
     * @return 列表
     */
    List<UserUsedDaily> querySummaryList(UserUsedDailyQueryDto queryUserUsedDailyDto);

    /**
     * 查询列表（不分页）
     *
     * @param queryUserUsedDailyDto 查询dto
     * @return 列表
     */
    List<UserUsedDaily> queryList(UserUsedDailyQueryDto queryUserUsedDailyDto);
    /**
     * 分页查询列表
     *
     * @param queryUserUsedDailyDto 查询dto
     * @return 列表
     */
    PageInfo<UserUsedDailyViewDto> queryUserUsedDailySummaryPage(UserUsedDailyQueryDto queryUserUsedDailyDto);

}
