package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PrePlanInspect;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PrePlanInspectAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanInspectModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanInspectQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanInspectViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 封样品检 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
public interface PrePlanInspectBiz extends IService<PrePlanInspect> {

    /**
     * 新增封样品检信息
     *
     * @param addPrePlanInspectDto 新增封样品检信息
     * @return 新增封样品检信息
     */
    Boolean add(PrePlanInspectAddDto addPrePlanInspectDto);


    /**
     * 批量新增封样品检信息
     *
     * @param addPrePlanInspectDtoList 批量新增封样品检信息
     * @return 批量新增封样品检信息
     */
    Boolean batchAdd(List<PrePlanInspectAddDto> addPrePlanInspectDtoList);


    /**
     * 更新封样品检信息
     *
     * @param modifyPrePlanInspectDto 更新封样品检信息
     * @return 更新封样品检信息
     */
    Boolean update(PrePlanInspectModifyDto modifyPrePlanInspectDto);


    /**
     * 删除封样品检信息
     *
     * @param id 封样品检Id
     * @return 删除封样品检信息
     */
    Boolean delete(String id);


    /**
     * 根据封样品检ID查询封样品检信息
     *
     * @param id 封样品检ID
     * @return 根据封样品检ID查询封样品检信息
     */
    PrePlanInspect queryById(String id);


    /**
     * 根据条件查询封样品检 信息
     *
     * @param queryPrePlanInspectDto 查询封样品检dto
     * @return 封样品检 信息
     */
    PrePlanInspect queryByModel(PrePlanInspectQueryDto queryPrePlanInspectDto);


    /**
     * 查询封样品检列表（不分页）
     *
     * @param queryPrePlanInspectDto 查询封样品检dto
     * @return 封样品检列表
     */
    List<PrePlanInspect> queryList(PrePlanInspectQueryDto queryPrePlanInspectDto);


    /**
     * 分页查询封样品检列表
     *
     * @param queryPrePlanInspectDto 查询封样品检dto
     * @return 封样品检列表
     */
    PageInfo<PrePlanInspectViewDto> queryPrePlanInspectPage(PrePlanInspectQueryDto queryPrePlanInspectDto);

}
