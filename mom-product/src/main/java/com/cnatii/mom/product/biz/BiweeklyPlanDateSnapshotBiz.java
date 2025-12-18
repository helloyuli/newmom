package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.BiweeklyPlanDateSnapshot;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanDateSnapshotAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanDateSnapshotModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanDateSnapshotQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanDateSnapshotViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 双周计划日期关联表推送副本 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
public interface BiweeklyPlanDateSnapshotBiz extends IService<BiweeklyPlanDateSnapshot> {

    /**
     * 新增双周计划日期关联表推送副本信息
     *
     * @param addBiweeklyPlanDateSnapshotDto 新增双周计划日期关联表推送副本信息
     * @return 新增双周计划日期关联表推送副本信息
     */
    Boolean add(BiweeklyPlanDateSnapshotAddDto addBiweeklyPlanDateSnapshotDto);


    /**
     * 批量新增双周计划日期关联表推送副本信息
     *
     * @param addBiweeklyPlanDateSnapshotDtoList 批量新增双周计划日期关联表推送副本信息
     * @return 批量新增双周计划日期关联表推送副本信息
     */
    Boolean batchAdd(List<BiweeklyPlanDateSnapshotAddDto> addBiweeklyPlanDateSnapshotDtoList);


    /**
     * 更新双周计划日期关联表推送副本信息
     *
     * @param modifyBiweeklyPlanDateSnapshotDto 更新双周计划日期关联表推送副本信息
     * @return 更新双周计划日期关联表推送副本信息
     */
    Boolean update(BiweeklyPlanDateSnapshotModifyDto modifyBiweeklyPlanDateSnapshotDto);


    /**
     * 删除双周计划日期关联表推送副本信息
     *
     * @param id 双周计划日期关联表推送副本Id
     * @return 删除双周计划日期关联表推送副本信息
     */
    Boolean delete(String id);


    /**
     * 根据双周计划日期关联表推送副本ID查询双周计划日期关联表推送副本信息
     *
     * @param id 双周计划日期关联表推送副本ID
     * @return 根据双周计划日期关联表推送副本ID查询双周计划日期关联表推送副本信息
     */
    BiweeklyPlanDateSnapshot queryById(String id);


    /**
     * 根据条件查询双周计划日期关联表推送副本 信息
     *
     * @param queryBiweeklyPlanDateSnapshotDto 查询双周计划日期关联表推送副本dto
     * @return 双周计划日期关联表推送副本 信息
     */
    BiweeklyPlanDateSnapshot queryByModel(BiweeklyPlanDateSnapshotQueryDto queryBiweeklyPlanDateSnapshotDto);


    /**
     * 查询双周计划日期关联表推送副本列表（不分页）
     *
     * @param queryBiweeklyPlanDateSnapshotDto 查询双周计划日期关联表推送副本dto
     * @return 双周计划日期关联表推送副本列表
     */
    List<BiweeklyPlanDateSnapshot> queryList(BiweeklyPlanDateSnapshotQueryDto queryBiweeklyPlanDateSnapshotDto);


    /**
     * 分页查询双周计划日期关联表推送副本列表
     *
     * @param queryBiweeklyPlanDateSnapshotDto 查询双周计划日期关联表推送副本dto
     * @return 双周计划日期关联表推送副本列表
     */
    PageInfo<BiweeklyPlanDateSnapshotViewDto> queryBiweeklyPlanDateSnapshotPage(BiweeklyPlanDateSnapshotQueryDto queryBiweeklyPlanDateSnapshotDto);

    Boolean batchDelete(List<String> list);
}
