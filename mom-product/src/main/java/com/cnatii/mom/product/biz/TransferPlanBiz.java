package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.TransferPlan;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.TransferPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.TransferPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.TransferPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.TransferPlanViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 转款计划表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
public interface TransferPlanBiz extends IService<TransferPlan> {

    /**
     * 新增转款计划表信息
     *
     * @param addTransferPlanDto 新增转款计划表信息
     * @return 新增转款计划表信息
     */
    Boolean add(TransferPlanAddDto addTransferPlanDto);


    /**
     * 批量新增转款计划表信息
     *
     * @param addTransferPlanDtoList 批量新增转款计划表信息
     * @return 批量新增转款计划表信息
     */
    Boolean batchAdd(List<TransferPlanAddDto> addTransferPlanDtoList);


    /**
     * 更新转款计划表信息
     *
     * @param modifyTransferPlanDto 更新转款计划表信息
     * @return 更新转款计划表信息
     */
    Boolean update(TransferPlanModifyDto modifyTransferPlanDto);


    /**
     * 删除转款计划表信息
     *
     * @param id 转款计划表Id
     * @return 删除转款计划表信息
     */
    Boolean delete(String id);


    /**
     * 根据转款计划表ID查询转款计划表信息
     *
     * @param id 转款计划表ID
     * @return 根据转款计划表ID查询转款计划表信息
     */
    TransferPlan queryById(String id);


    /**
     * 根据条件查询转款计划表 信息
     *
     * @param queryTransferPlanDto 查询转款计划表dto
     * @return 转款计划表 信息
     */
    TransferPlan queryByModel(TransferPlanQueryDto queryTransferPlanDto);


    /**
     * 查询转款计划表列表（不分页）
     *
     * @param queryTransferPlanDto 查询转款计划表dto
     * @return 转款计划表列表
     */
    List<TransferPlan> queryList(TransferPlanQueryDto queryTransferPlanDto);


    /**
     * 分页查询转款计划表列表
     *
     * @param queryTransferPlanDto 查询转款计划表dto
     * @return 转款计划表列表
     */
    PageInfo<TransferPlanViewDto> queryTransferPlanPage(TransferPlanQueryDto queryTransferPlanDto);

}
