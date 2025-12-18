package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PrePlanSize;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PrePlanSizeAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanSizeModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanSizeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 产前计划-尺码 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
public interface PrePlanSizeBiz extends IService<PrePlanSize> {

    /**
     * 新增产前计划-尺码信息
     *
     * @param addPrePlanSizeDto 新增产前计划-尺码信息
     * @return 新增产前计划-尺码信息
     */
    Boolean add(PrePlanSizeAddDto addPrePlanSizeDto);


    /**
     * 批量新增产前计划-尺码信息
     *
     * @param addPrePlanSizeDtoList 批量新增产前计划-尺码信息
     * @return 批量新增产前计划-尺码信息
     */
    Boolean batchAdd(List<PrePlanSizeAddDto> addPrePlanSizeDtoList);


    /**
     * 更新产前计划-尺码信息
     *
     * @param modifyPrePlanSizeDto 更新产前计划-尺码信息
     * @return 更新产前计划-尺码信息
     */
    Boolean update(PrePlanSizeModifyDto modifyPrePlanSizeDto);


    /**
     * 删除产前计划-尺码信息
     *
     * @param id 产前计划-尺码Id
     * @return 删除产前计划-尺码信息
     */
    Boolean delete(String id);


    /**
     * 根据产前计划-尺码ID查询产前计划-尺码信息
     *
     * @param id 产前计划-尺码ID
     * @return 根据产前计划-尺码ID查询产前计划-尺码信息
     */
    PrePlanSize queryById(String id);


    /**
     * 根据条件查询产前计划-尺码 信息
     *
     * @param queryPrePlanSizeDto 查询产前计划-尺码dto
     * @return 产前计划-尺码 信息
     */
    PrePlanSize queryByModel(PrePlanSizeQueryDto queryPrePlanSizeDto);


    /**
     * 查询产前计划-尺码列表（不分页）
     *
     * @param queryPrePlanSizeDto 查询产前计划-尺码dto
     * @return 产前计划-尺码列表
     */
    List<PrePlanSize> queryList(PrePlanSizeQueryDto queryPrePlanSizeDto);


    /**
     * 分页查询产前计划-尺码列表
     *
     * @param queryPrePlanSizeDto 查询产前计划-尺码dto
     * @return 产前计划-尺码列表
     */
    PageInfo<PrePlanSizeViewDto> queryPrePlanSizePage(PrePlanSizeQueryDto queryPrePlanSizeDto);

}
