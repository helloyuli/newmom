package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.SchedulingPlanItem;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SchedulingPlanItemAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SchedulingPlanItemModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SchedulingPlanItemQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SchedulingPlanItemViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 排产计划明细表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
public interface SchedulingPlanItemBiz extends IService<SchedulingPlanItem> {

    /**
     * 新增排产计划明细表信息
     *
     * @param addSchedulingPlanItemDto 新增排产计划明细表信息
     * @return 新增排产计划明细表信息
     */
    Boolean add(SchedulingPlanItemAddDto addSchedulingPlanItemDto);


    /**
     * 批量新增排产计划明细表信息
     *
     * @param addSchedulingPlanItemDtoList 批量新增排产计划明细表信息
     * @return 批量新增排产计划明细表信息
     */
    Boolean batchAdd(List<SchedulingPlanItemAddDto> addSchedulingPlanItemDtoList);


    /**
     * 更新排产计划明细表信息
     *
     * @param modifySchedulingPlanItemDto 更新排产计划明细表信息
     * @return 更新排产计划明细表信息
     */
    Boolean update(SchedulingPlanItemModifyDto modifySchedulingPlanItemDto);


    /**
     * 删除排产计划明细表信息
     *
     * @param id 排产计划明细表Id
     * @return 删除排产计划明细表信息
     */
    Boolean delete(String id);


    /**
     * 根据排产计划明细表ID查询排产计划明细表信息
     *
     * @param id 排产计划明细表ID
     * @return 根据排产计划明细表ID查询排产计划明细表信息
     */
    SchedulingPlanItem queryById(String id);


    /**
     * 根据条件查询排产计划明细表 信息
     *
     * @param querySchedulingPlanItemDto 查询排产计划明细表dto
     * @return 排产计划明细表 信息
     */
    SchedulingPlanItem queryByModel(SchedulingPlanItemQueryDto querySchedulingPlanItemDto);


    /**
     * 查询排产计划明细表列表（不分页）
     *
     * @param querySchedulingPlanItemDto 查询排产计划明细表dto
     * @return 排产计划明细表列表
     */
    List<SchedulingPlanItem> queryList(SchedulingPlanItemQueryDto querySchedulingPlanItemDto);


    /**
     * 分页查询排产计划明细表列表
     *
     * @param querySchedulingPlanItemDto 查询排产计划明细表dto
     * @return 排产计划明细表列表
     */
    PageInfo<SchedulingPlanItemViewDto> querySchedulingPlanItemPage(SchedulingPlanItemQueryDto querySchedulingPlanItemDto);

}
