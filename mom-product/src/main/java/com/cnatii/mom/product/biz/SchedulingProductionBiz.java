package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.SchedulingProduction;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.SchedulingProductionAddDto;
import com.cnatii.mom.common.product.dto.modify.SchedulingProductionModifyDto;
import com.cnatii.mom.common.product.dto.query.SchedulingProductionQueryDto;
import com.cnatii.mom.common.product.dto.view.SchedulingProductionViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 预排产数量 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
public interface SchedulingProductionBiz extends IService<SchedulingProduction> {

    /**
     * 新增预排产数量信息
     *
     * @param addSchedulingProductionDto 新增预排产数量信息
     * @return 新增预排产数量信息
     */
    Boolean add(SchedulingProductionAddDto addSchedulingProductionDto);


    /**
     * 批量新增预排产数量信息
     *
     * @param addSchedulingProductionDtoList 批量新增预排产数量信息
     * @return 批量新增预排产数量信息
     */
    Boolean batchAdd(List<SchedulingProductionAddDto> addSchedulingProductionDtoList);


    /**
     * 更新预排产数量信息
     *
     * @param modifySchedulingProductionDto 更新预排产数量信息
     * @return 更新预排产数量信息
     */
    Boolean update(SchedulingProductionModifyDto modifySchedulingProductionDto);


    /**
     * 删除预排产数量信息
     *
     * @param id 预排产数量Id
     * @return 删除预排产数量信息
     */
    Boolean delete(String id);


    /**
     * 批量删除
     *
     * @param ids 身份证件
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 15:04:55
     */
    Boolean batchDelete(List<String> ids);


    /**
     * 根据预排产数量ID查询预排产数量信息
     *
     * @param id 预排产数量ID
     * @return 根据预排产数量ID查询预排产数量信息
     */
    SchedulingProduction queryById(String id);


    /**
     * 根据条件查询预排产数量 信息
     *
     * @param querySchedulingProductionDto 查询预排产数量dto
     * @return 预排产数量 信息
     */
    SchedulingProduction queryByModel(SchedulingProductionQueryDto querySchedulingProductionDto);


    /**
     * 查询预排产数量列表（不分页）
     *
     * @param querySchedulingProductionDto 查询预排产数量dto
     * @return 预排产数量列表
     */
    List<SchedulingProduction> queryList(SchedulingProductionQueryDto querySchedulingProductionDto);


    /**
     * 分页查询预排产数量列表
     *
     * @param querySchedulingProductionDto 查询预排产数量dto
     * @return 预排产数量列表
     */
    PageInfo<SchedulingProductionViewDto> querySchedulingProductionPage(SchedulingProductionQueryDto querySchedulingProductionDto);

}
