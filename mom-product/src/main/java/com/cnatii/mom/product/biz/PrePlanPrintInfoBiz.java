package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PrePlanPrintInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PrePlanPrintInfoAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanPrintInfoModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanPrintInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanPrintInfoViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 产前计划-印绣花信息 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
public interface PrePlanPrintInfoBiz extends IService<PrePlanPrintInfo> {

    /**
     * 新增产前计划-印绣花信息信息
     *
     * @param addPrePlanPrintInfoDto 新增产前计划-印绣花信息信息
     * @return 新增产前计划-印绣花信息信息
     */
    Boolean add(PrePlanPrintInfoAddDto addPrePlanPrintInfoDto);


    /**
     * 批量新增产前计划-印绣花信息信息
     *
     * @param addPrePlanPrintInfoDtoList 批量新增产前计划-印绣花信息信息
     * @return 批量新增产前计划-印绣花信息信息
     */
    Boolean batchAdd(List<PrePlanPrintInfoAddDto> addPrePlanPrintInfoDtoList);


    /**
     * 更新产前计划-印绣花信息信息
     *
     * @param modifyPrePlanPrintInfoDto 更新产前计划-印绣花信息信息
     * @return 更新产前计划-印绣花信息信息
     */
    Boolean update(PrePlanPrintInfoModifyDto modifyPrePlanPrintInfoDto);


    /**
     * 删除产前计划-印绣花信息信息
     *
     * @param id 产前计划-印绣花信息Id
     * @return 删除产前计划-印绣花信息信息
     */
    Boolean delete(String id);


    /**
     * 根据产前计划-印绣花信息ID查询产前计划-印绣花信息信息
     *
     * @param id 产前计划-印绣花信息ID
     * @return 根据产前计划-印绣花信息ID查询产前计划-印绣花信息信息
     */
    PrePlanPrintInfo queryById(String id);


    /**
     * 根据条件查询产前计划-印绣花信息 信息
     *
     * @param queryPrePlanPrintInfoDto 查询产前计划-印绣花信息dto
     * @return 产前计划-印绣花信息 信息
     */
    PrePlanPrintInfo queryByModel(PrePlanPrintInfoQueryDto queryPrePlanPrintInfoDto);


    /**
     * 查询产前计划-印绣花信息列表（不分页）
     *
     * @param queryPrePlanPrintInfoDto 查询产前计划-印绣花信息dto
     * @return 产前计划-印绣花信息列表
     */
    List<PrePlanPrintInfo> queryList(PrePlanPrintInfoQueryDto queryPrePlanPrintInfoDto);


    /**
     * 分页查询产前计划-印绣花信息列表
     *
     * @param queryPrePlanPrintInfoDto 查询产前计划-印绣花信息dto
     * @return 产前计划-印绣花信息列表
     */
    PageInfo<PrePlanPrintInfoViewDto> queryPrePlanPrintInfoPage(PrePlanPrintInfoQueryDto queryPrePlanPrintInfoDto);

}
