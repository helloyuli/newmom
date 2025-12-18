package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PrePlanBom;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PrePlanBomAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanBomModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanBomQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanBomViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 产前计划-bom 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
public interface PrePlanBomBiz extends IService<PrePlanBom> {

    /**
     * 新增产前计划-bom信息
     *
     * @param addPrePlanBomDto 新增产前计划-bom信息
     * @return 新增产前计划-bom信息
     */
    Boolean add(PrePlanBomAddDto addPrePlanBomDto);


    /**
     * 批量新增产前计划-bom信息
     *
     * @param addPrePlanBomDtoList 批量新增产前计划-bom信息
     * @return 批量新增产前计划-bom信息
     */
    Boolean batchAdd(List<PrePlanBomAddDto> addPrePlanBomDtoList);


    /**
     * 更新产前计划-bom信息
     *
     * @param modifyPrePlanBomDto 更新产前计划-bom信息
     * @return 更新产前计划-bom信息
     */
    Boolean update(PrePlanBomModifyDto modifyPrePlanBomDto);


    /**
     * 删除产前计划-bom信息
     *
     * @param id 产前计划-bomId
     * @return 删除产前计划-bom信息
     */
    Boolean delete(String id);


    /**
     * 根据产前计划-bomID查询产前计划-bom信息
     *
     * @param id 产前计划-bomID
     * @return 根据产前计划-bomID查询产前计划-bom信息
     */
    PrePlanBom queryById(String id);


    /**
     * 根据条件查询产前计划-bom 信息
     *
     * @param queryPrePlanBomDto 查询产前计划-bomdto
     * @return 产前计划-bom 信息
     */
    PrePlanBom queryByModel(PrePlanBomQueryDto queryPrePlanBomDto);


    /**
     * 查询产前计划-bom列表（不分页）
     *
     * @param queryPrePlanBomDto 查询产前计划-bomdto
     * @return 产前计划-bom列表
     */
    List<PrePlanBom> queryList(PrePlanBomQueryDto queryPrePlanBomDto);


    /**
     * 分页查询产前计划-bom列表
     *
     * @param queryPrePlanBomDto 查询产前计划-bomdto
     * @return 产前计划-bom列表
     */
    PageInfo<PrePlanBomViewDto> queryPrePlanBomPage(PrePlanBomQueryDto queryPrePlanBomDto);

}
