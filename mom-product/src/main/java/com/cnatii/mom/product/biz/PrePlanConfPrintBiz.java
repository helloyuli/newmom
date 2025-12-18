package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PrePlanConfPrint;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PrePlanConfPrintAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanConfPrintModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanConfPrintQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfPrintViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 产前任务-菲票表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
public interface PrePlanConfPrintBiz extends IService<PrePlanConfPrint> {

    /**
     * 新增 产前任务-菲票表信息
     *
     * @param addPrePlanConfPrintDto 新增 产前任务-菲票表信息
     * @return 新增 产前任务-菲票表信息
     */
    Boolean add(PrePlanConfPrintAddDto addPrePlanConfPrintDto);


    /**
     * 批量新增 产前任务-菲票表信息
     *
     * @param addPrePlanConfPrintDtoList 批量新增 产前任务-菲票表信息
     * @return 批量新增 产前任务-菲票表信息
     */
    Boolean batchAdd(List<PrePlanConfPrintAddDto> addPrePlanConfPrintDtoList);


    /**
     * 更新 产前任务-菲票表信息
     *
     * @param modifyPrePlanConfPrintDto 更新 产前任务-菲票表信息
     * @return 更新 产前任务-菲票表信息
     */
    Boolean update(PrePlanConfPrintModifyDto modifyPrePlanConfPrintDto);


    /**
     * 删除 产前任务-菲票表信息
     *
     * @param id 产前任务-菲票表Id
     * @return 删除 产前任务-菲票表信息
     */
    Boolean delete(String id);


    /**
     * 根据 产前任务-菲票表ID查询 产前任务-菲票表信息
     *
     * @param id 产前任务-菲票表ID
     * @return 根据 产前任务-菲票表ID查询 产前任务-菲票表信息
     */
    PrePlanConfPrint queryById(String id);


    /**
     * 根据条件查询 产前任务-菲票表 信息
     *
     * @param queryPrePlanConfPrintDto 查询 产前任务-菲票表dto
     * @return 产前任务-菲票表 信息
     */
    PrePlanConfPrint queryByModel(PrePlanConfPrintQueryDto queryPrePlanConfPrintDto);


    /**
     * 查询 产前任务-菲票表列表（不分页）
     *
     * @param queryPrePlanConfPrintDto 查询 产前任务-菲票表dto
     * @return 产前任务-菲票表列表
     */
    List<PrePlanConfPrint> queryList(PrePlanConfPrintQueryDto queryPrePlanConfPrintDto);


    /**
     * 分页查询 产前任务-菲票表列表
     *
     * @param queryPrePlanConfPrintDto 查询 产前任务-菲票表dto
     * @return 产前任务-菲票表列表
     */
    PageInfo<PrePlanConfPrintViewDto> queryPrePlanConfPrintPage(PrePlanConfPrintQueryDto queryPrePlanConfPrintDto);

}
