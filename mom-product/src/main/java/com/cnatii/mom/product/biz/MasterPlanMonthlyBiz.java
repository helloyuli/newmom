package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.product.dto.add.MasterPlanMonthlyAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanMonthlyModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanMonthlyQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanMonthlyViewDto;
import com.cnatii.mom.product.entity.MasterPlanMonthly;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 主计划-月度计划 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
public interface MasterPlanMonthlyBiz extends IService<MasterPlanMonthly> {

    /**
     * 新增主计划-月度计划信息
     *
     * @param addMasterPlanMonthlyDto 新增主计划-月度计划信息
     * @return 新增主计划-月度计划信息
     */
    Boolean add(MasterPlanMonthlyAddDto addMasterPlanMonthlyDto);


    /**
     * 批量新增主计划-月度计划信息
     *
     * @param addMasterPlanMonthlyDtoList 批量新增主计划-月度计划信息
     * @return 批量新增主计划-月度计划信息
     */
    Boolean batchAdd(List<MasterPlanMonthlyAddDto> addMasterPlanMonthlyDtoList);


    /**
     * 更新主计划-月度计划信息
     *
     * @param modifyMasterPlanMonthlyDto 更新主计划-月度计划信息
     * @return 更新主计划-月度计划信息
     */
    Boolean update(MasterPlanMonthlyModifyDto modifyMasterPlanMonthlyDto);


    /**
     * 删除主计划-月度计划信息
     *
     * @param id 主计划-月度计划Id
     * @return 删除主计划-月度计划信息
     */
    Boolean delete(String id);


    /**
     * 根据主计划-月度计划ID查询主计划-月度计划信息
     *
     * @param id 主计划-月度计划ID
     * @return 根据主计划-月度计划ID查询主计划-月度计划信息
     */
    MasterPlanMonthly queryById(String id);


    /**
     * 根据条件查询主计划-月度计划 信息
     *
     * @param queryMasterPlanMonthlyDto 查询主计划-月度计划dto
     * @return 主计划-月度计划 信息
     */
    MasterPlanMonthly queryByModel(MasterPlanMonthlyQueryDto queryMasterPlanMonthlyDto);


    /**
     * 查询主计划-月度计划列表（不分页）
     *
     * @param queryMasterPlanMonthlyDto 查询主计划-月度计划dto
     * @return 主计划-月度计划列表
     */
    List<MasterPlanMonthly> queryList(MasterPlanMonthlyQueryDto queryMasterPlanMonthlyDto);


    /**
     * 分页查询主计划-月度计划列表
     *
     * @param queryMasterPlanMonthlyDto 查询主计划-月度计划dto
     * @return 主计划-月度计划列表
     */
    PageInfo<MasterPlanMonthlyViewDto> queryMasterPlanMonthlyPage(MasterPlanMonthlyQueryDto queryMasterPlanMonthlyDto);

}
