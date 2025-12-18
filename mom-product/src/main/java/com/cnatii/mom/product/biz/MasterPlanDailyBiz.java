package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.product.dto.add.MasterPlanDailyAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanDailyModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanDailyQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanDailyGanttViewDto;
import com.cnatii.mom.product.dto.view.MasterPlanDailyViewDto;
import com.cnatii.mom.product.entity.MasterPlanDaily;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 主计划-日计划 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
public interface MasterPlanDailyBiz extends IService<MasterPlanDaily> {

    /**
     * 新增主计划-日计划信息
     *
     * @param addMasterPlanDailyDto 新增主计划-日计划信息
     * @return 新增主计划-日计划信息
     */
    Boolean add(MasterPlanDailyAddDto addMasterPlanDailyDto);


    /**
     * 批量新增主计划-日计划信息
     *
     * @param addMasterPlanDailyDtoList 批量新增主计划-日计划信息
     * @return 批量新增主计划-日计划信息
     */
    Boolean batchAdd(List<MasterPlanDailyAddDto> addMasterPlanDailyDtoList);


    /**
     * 更新主计划-日计划信息
     *
     * @param modifyMasterPlanDailyDto 更新主计划-日计划信息
     * @return 更新主计划-日计划信息
     */
    Boolean update(MasterPlanDailyModifyDto modifyMasterPlanDailyDto);


    /**
     * 删除主计划-日计划信息
     *
     * @param id 主计划-日计划Id
     * @return 删除主计划-日计划信息
     */
    Boolean delete(String id);


    /**
     * 根据主计划-日计划ID查询主计划-日计划信息
     *
     * @param id 主计划-日计划ID
     * @return 根据主计划-日计划ID查询主计划-日计划信息
     */
    MasterPlanDaily queryById(String id);


    /**
     * 根据条件查询主计划-日计划 信息
     *
     * @param queryMasterPlanDailyDto 查询主计划-日计划dto
     * @return 主计划-日计划 信息
     */
    MasterPlanDaily queryByModel(MasterPlanDailyQueryDto queryMasterPlanDailyDto);


    /**
     * 查询主计划-日计划列表（不分页）
     *
     * @param queryMasterPlanDailyDto 查询主计划-日计划dto
     * @return 主计划-日计划列表
     */
    List<MasterPlanDaily> queryList(MasterPlanDailyQueryDto queryMasterPlanDailyDto);


    /**
     * 分页查询主计划-日计划列表
     *
     * @param queryMasterPlanDailyDto 查询主计划-日计划dto
     * @return 主计划-日计划列表
     */
    PageInfo<MasterPlanDailyViewDto> queryMasterPlanDailyPage(MasterPlanDailyQueryDto queryMasterPlanDailyDto);

    /**
     * 分页查询主计划-日计划列表
     *
     * @param planDailyQueryDto 获取主计划-日计划列表dto
     * @return 主计划-日计划列表
     */
    PageInfo<MasterPlanDailyGanttViewDto> queryMasterPlanGanttDailyPage(MasterPlanDailyQueryDto planDailyQueryDto);
}
