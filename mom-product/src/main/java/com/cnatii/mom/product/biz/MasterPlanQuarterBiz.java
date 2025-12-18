package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.product.dto.add.MasterPlanQuarterAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanQuarterModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterViewDto;
import com.cnatii.mom.product.entity.MasterPlanQuarter;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 主计划-季度计划 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
public interface MasterPlanQuarterBiz extends IService<MasterPlanQuarter> {

    /**
     * 新增主计划-季度计划信息
     *
     * @param addMasterPlanQuarterDto 新增主计划-季度计划信息
     * @return 新增主计划-季度计划信息
     */
    Boolean add(MasterPlanQuarterAddDto addMasterPlanQuarterDto);


    /**
     * 批量新增主计划-季度计划信息
     *
     * @param addMasterPlanQuarterDtoList 批量新增主计划-季度计划信息
     * @return 批量新增主计划-季度计划信息
     */
    Boolean batchAdd(List<MasterPlanQuarterAddDto> addMasterPlanQuarterDtoList);


    /**
     * 更新主计划-季度计划信息
     *
     * @param modifyMasterPlanQuarterDto 更新主计划-季度计划信息
     * @return 更新主计划-季度计划信息
     */
    Boolean update(MasterPlanQuarterModifyDto modifyMasterPlanQuarterDto);


    /**
     * 删除主计划-季度计划信息
     *
     * @param id 主计划-季度计划Id
     * @return 删除主计划-季度计划信息
     */
    Boolean delete(String id);


    /**
     * 根据主计划-季度计划ID查询主计划-季度计划信息
     *
     * @param id 主计划-季度计划ID
     * @return 根据主计划-季度计划ID查询主计划-季度计划信息
     */
    MasterPlanQuarter queryById(String id);


    /**
     * 根据条件查询主计划-季度计划 信息
     *
     * @param queryMasterPlanQuarterDto 查询主计划-季度计划dto
     * @return 主计划-季度计划 信息
     */
    MasterPlanQuarter queryByModel(MasterPlanQuarterQueryDto queryMasterPlanQuarterDto);


    /**
     * 查询主计划-季度计划列表（不分页）
     *
     * @param queryMasterPlanQuarterDto 查询主计划-季度计划dto
     * @return 主计划-季度计划列表
     */
    List<MasterPlanQuarter> queryList(MasterPlanQuarterQueryDto queryMasterPlanQuarterDto);


    /**
     * 分页查询主计划-季度计划列表
     *
     * @param queryMasterPlanQuarterDto 查询主计划-季度计划dto
     * @return 主计划-季度计划列表
     */
    PageInfo<MasterPlanQuarterViewDto> queryMasterPlanQuarterPage(MasterPlanQuarterQueryDto queryMasterPlanQuarterDto);

}
