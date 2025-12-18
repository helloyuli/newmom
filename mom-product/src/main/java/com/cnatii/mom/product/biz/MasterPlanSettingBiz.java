package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.product.dto.add.MasterPlanSettingAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanSettingModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanSettingQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanSettingViewDto;
import com.cnatii.mom.product.entity.MasterPlanSetting;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 主计划-预排设置 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
public interface MasterPlanSettingBiz extends IService<MasterPlanSetting> {

    /**
     * 新增主计划-预排设置信息
     *
     * @param addDto 新增主计划-预排设置信息
     * @return 新增主计划-预排设置信息
     */
    Boolean saveSetting(MasterPlanSettingAddDto addDto);

    /**
     * 新增主计划-预排设置信息
     *
     * @param addMasterPlanSettingDto 新增主计划-预排设置信息
     * @return 新增主计划-预排设置信息
     */
    Boolean add(MasterPlanSettingAddDto addMasterPlanSettingDto);


    /**
     * 批量新增主计划-预排设置信息
     *
     * @param addMasterPlanSettingDtoList 批量新增主计划-预排设置信息
     * @return 批量新增主计划-预排设置信息
     */
    Boolean batchAdd(List<MasterPlanSettingAddDto> addMasterPlanSettingDtoList);


    /**
     * 更新主计划-预排设置信息
     *
     * @param modifyMasterPlanSettingDto 更新主计划-预排设置信息
     * @return 更新主计划-预排设置信息
     */
    Boolean update(MasterPlanSettingModifyDto modifyMasterPlanSettingDto);


    /**
     * 删除主计划-预排设置信息
     *
     * @param id 主计划-预排设置Id
     * @return 删除主计划-预排设置信息
     */
    Boolean delete(String id);


    /**
     * 根据主计划-预排设置ID查询主计划-预排设置信息
     *
     * @param id 主计划-预排设置ID
     * @return 根据主计划-预排设置ID查询主计划-预排设置信息
     */
    MasterPlanSetting queryById(String id);


    /**
     * 根据条件查询主计划-预排设置 信息
     *
     * @param queryMasterPlanSettingDto 查询主计划-预排设置dto
     * @return 主计划-预排设置 信息
     */
    MasterPlanSetting queryByModel(MasterPlanSettingQueryDto queryMasterPlanSettingDto);


    /**
     * 查询主计划-预排设置列表（不分页）
     *
     * @param queryMasterPlanSettingDto 查询主计划-预排设置dto
     * @return 主计划-预排设置列表
     */
    List<MasterPlanSetting> queryList(MasterPlanSettingQueryDto queryMasterPlanSettingDto);


    /**
     * 分页查询主计划-预排设置列表
     *
     * @param queryMasterPlanSettingDto 查询主计划-预排设置dto
     * @return 主计划-预排设置列表
     */
    PageInfo<MasterPlanSettingViewDto> queryMasterPlanSettingPage(MasterPlanSettingQueryDto queryMasterPlanSettingDto);

}
