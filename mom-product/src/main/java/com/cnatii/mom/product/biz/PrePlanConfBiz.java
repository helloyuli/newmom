package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PrePlanConf;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PrePlanConfAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanConfModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanConfQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 产前计划-计划配置 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
public interface PrePlanConfBiz extends IService<PrePlanConf> {

    /**
     * 新增产前计划-计划配置信息
     *
     * @param addPrePlanConfDto 新增产前计划-计划配置信息
     * @return 新增产前计划-计划配置信息
     */
    Boolean add(PrePlanConfAddDto addPrePlanConfDto);


    /**
     * 批量新增产前计划-计划配置信息
     *
     * @param addPrePlanConfDtoList 批量新增产前计划-计划配置信息
     * @return 批量新增产前计划-计划配置信息
     */
    Boolean batchAdd(List<PrePlanConfAddDto> addPrePlanConfDtoList);


    /**
     * 更新产前计划-计划配置信息
     *
     * @param modifyPrePlanConfDto 更新产前计划-计划配置信息
     * @return 更新产前计划-计划配置信息
     */
    Boolean update(PrePlanConfModifyDto modifyPrePlanConfDto);


    /**
     * 删除产前计划-计划配置信息
     *
     * @param id 产前计划-计划配置Id
     * @return 删除产前计划-计划配置信息
     */
    Boolean delete(String id);


    /**
     * 根据产前计划-计划配置ID查询产前计划-计划配置信息
     *
     * @param id 产前计划-计划配置ID
     * @return 根据产前计划-计划配置ID查询产前计划-计划配置信息
     */
    PrePlanConf queryById(String id);


    /**
     * 根据条件查询产前计划-计划配置 信息
     *
     * @param queryPrePlanConfDto 查询产前计划-计划配置dto
     * @return 产前计划-计划配置 信息
     */
    PrePlanConf queryByModel(PrePlanConfQueryDto queryPrePlanConfDto);


    /**
     * 查询产前计划-计划配置列表（不分页）
     *
     * @param queryPrePlanConfDto 查询产前计划-计划配置dto
     * @return 产前计划-计划配置列表
     */
    List<PrePlanConf> queryList(PrePlanConfQueryDto queryPrePlanConfDto);


    /**
     * 分页查询产前计划-计划配置列表
     *
     * @param queryPrePlanConfDto 查询产前计划-计划配置dto
     * @return 产前计划-计划配置列表
     */
    PageInfo<PrePlanConfViewDto> queryPrePlanConfPage(PrePlanConfQueryDto queryPrePlanConfDto);

}
