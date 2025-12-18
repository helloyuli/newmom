package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PrePlanConfJob;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PrePlanConfJobAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanConfJobModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanConfJobQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfJobViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 产前计划-当前计划任务表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
public interface PrePlanConfJobBiz extends IService<PrePlanConfJob> {

    /**
     * 新增产前计划-当前计划任务表信息
     *
     * @param addPrePlanConfJobDto 新增产前计划-当前计划任务表信息
     * @return 新增产前计划-当前计划任务表信息
     */
    Boolean add(PrePlanConfJobAddDto addPrePlanConfJobDto);


    /**
     * 批量新增产前计划-当前计划任务表信息
     *
     * @param addPrePlanConfJobDtoList 批量新增产前计划-当前计划任务表信息
     * @return 批量新增产前计划-当前计划任务表信息
     */
    Boolean batchAdd(List<PrePlanConfJobAddDto> addPrePlanConfJobDtoList);


    /**
     * 更新产前计划-当前计划任务表信息
     *
     * @param modifyPrePlanConfJobDto 更新产前计划-当前计划任务表信息
     * @return 更新产前计划-当前计划任务表信息
     */
    Boolean update(PrePlanConfJobModifyDto modifyPrePlanConfJobDto);


    /**
     * 删除产前计划-当前计划任务表信息
     *
     * @param id 产前计划-当前计划任务表Id
     * @return 删除产前计划-当前计划任务表信息
     */
    Boolean delete(String id);


    /**
     * 根据产前计划-当前计划任务表ID查询产前计划-当前计划任务表信息
     *
     * @param id 产前计划-当前计划任务表ID
     * @return 根据产前计划-当前计划任务表ID查询产前计划-当前计划任务表信息
     */
    PrePlanConfJob queryById(String id);


    /**
     * 根据条件查询产前计划-当前计划任务表 信息
     *
     * @param queryPrePlanConfJobDto 查询产前计划-当前计划任务表dto
     * @return 产前计划-当前计划任务表 信息
     */
    PrePlanConfJob queryByModel(PrePlanConfJobQueryDto queryPrePlanConfJobDto);


    /**
     * 查询产前计划-当前计划任务表列表（不分页）
     *
     * @param queryPrePlanConfJobDto 查询产前计划-当前计划任务表dto
     * @return 产前计划-当前计划任务表列表
     */
    List<PrePlanConfJob> queryList(PrePlanConfJobQueryDto queryPrePlanConfJobDto);


    /**
     * 分页查询产前计划-当前计划任务表列表
     *
     * @param queryPrePlanConfJobDto 查询产前计划-当前计划任务表dto
     * @return 产前计划-当前计划任务表列表
     */
    PageInfo<PrePlanConfJobViewDto> queryPrePlanConfJobPage(PrePlanConfJobQueryDto queryPrePlanConfJobDto);

}
