package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.product.entity.BiweeklyPlanItemSnapshot;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanItemSnapshotAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanItemSnapshotModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemSnapshotQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemSnapshotViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 双周计划明细表推送副本 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
public interface BiweeklyPlanItemSnapshotBiz extends IService<BiweeklyPlanItemSnapshot> {

    /**
     * 新增双周计划明细表推送副本信息
     *
     * @param addBiweeklyPlanItemSnapshotDto 新增双周计划明细表推送副本信息
     * @return 新增双周计划明细表推送副本信息
     */
    Boolean add(BiweeklyPlanItemSnapshotAddDto addBiweeklyPlanItemSnapshotDto);


    /**
     * 批量新增双周计划明细表推送副本信息
     *
     * @param addBiweeklyPlanItemSnapshotDtoList 批量新增双周计划明细表推送副本信息
     * @return 批量新增双周计划明细表推送副本信息
     */
    Boolean batchAdd(List<BiweeklyPlanItemSnapshotAddDto> addBiweeklyPlanItemSnapshotDtoList);


    /**
     * 更新双周计划明细表推送副本信息
     *
     * @param modifyBiweeklyPlanItemSnapshotDto 更新双周计划明细表推送副本信息
     * @return 更新双周计划明细表推送副本信息
     */
    Boolean update(BiweeklyPlanItemSnapshotModifyDto modifyBiweeklyPlanItemSnapshotDto);


    /**
     * 删除双周计划明细表推送副本信息
     *
     * @param id 双周计划明细表推送副本Id
     * @return 删除双周计划明细表推送副本信息
     */
    Boolean delete(String id);


    Boolean batchDelete(List<String> idList);


    /**
     * 根据双周计划明细表推送副本ID查询双周计划明细表推送副本信息
     *
     * @param id 双周计划明细表推送副本ID
     * @return 根据双周计划明细表推送副本ID查询双周计划明细表推送副本信息
     */
    BiweeklyPlanItemSnapshot queryById(String id);


    /**
     * 根据条件查询双周计划明细表推送副本 信息
     *
     * @param queryBiweeklyPlanItemSnapshotDto 查询双周计划明细表推送副本dto
     * @return 双周计划明细表推送副本 信息
     */
    BiweeklyPlanItemSnapshot queryByModel(BiweeklyPlanItemSnapshotQueryDto queryBiweeklyPlanItemSnapshotDto);


    /**
     * 查询双周计划明细表推送副本列表（不分页）
     *
     * @param queryBiweeklyPlanItemSnapshotDto 查询双周计划明细表推送副本dto
     * @return 双周计划明细表推送副本列表
     */
    List<BiweeklyPlanItemSnapshot> queryList(BiweeklyPlanItemSnapshotQueryDto queryBiweeklyPlanItemSnapshotDto);


    /**
     * 分页查询双周计划明细表推送副本列表
     *
     * @param queryBiweeklyPlanItemSnapshotDto 查询双周计划明细表推送副本dto
     * @return 双周计划明细表推送副本列表
     */
    PageInfo<BiweeklyPlanItemSnapshotViewDto> queryBiweeklyPlanItemSnapshotPage(BiweeklyPlanItemSnapshotQueryDto queryBiweeklyPlanItemSnapshotDto);

}
