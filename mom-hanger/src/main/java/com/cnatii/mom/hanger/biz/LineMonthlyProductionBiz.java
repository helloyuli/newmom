package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.LineMonthlyProduction;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.LineMonthlyProductionAddDto;
import com.cnatii.mom.common.hanger.dto.modify.LineMonthlyProductionModifyDto;
import com.cnatii.mom.common.hanger.dto.query.LineMonthlyProductionQueryDto;
import com.cnatii.mom.common.hanger.dto.view.LineMonthlyProductionViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂产线月计划产值表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-03-20
 */
public interface LineMonthlyProductionBiz extends IService<LineMonthlyProduction> {

    /**
     * 新增吊挂产线月计划产值表信息
     *
     * @param addLineMonthlyProductionDto 新增吊挂产线月计划产值表信息
     * @return 新增吊挂产线月计划产值表信息
     */
    Boolean add(LineMonthlyProductionAddDto addLineMonthlyProductionDto);


    /**
     * 批量新增吊挂产线月计划产值表信息
     *
     * @param addLineMonthlyProductionDtoList 批量新增吊挂产线月计划产值表信息
     * @return 批量新增吊挂产线月计划产值表信息
     */
    Boolean batchAdd(List<LineMonthlyProductionAddDto> addLineMonthlyProductionDtoList);


    /**
     * 更新吊挂产线月计划产值表信息
     *
     * @param modifyLineMonthlyProductionDto 更新吊挂产线月计划产值表信息
     * @return 更新吊挂产线月计划产值表信息
     */
    Boolean update(LineMonthlyProductionModifyDto modifyLineMonthlyProductionDto);


    /**
     * 删除吊挂产线月计划产值表信息
     *
     * @param id 吊挂产线月计划产值表Id
     * @return 删除吊挂产线月计划产值表信息
     */
    Boolean delete(String id);


    /**
     * 根据吊挂产线月计划产值表ID查询吊挂产线月计划产值表信息
     *
     * @param id 吊挂产线月计划产值表ID
     * @return 根据吊挂产线月计划产值表ID查询吊挂产线月计划产值表信息
     */
    LineMonthlyProduction queryById(String id);


    /**
     * 根据条件查询吊挂产线月计划产值表 信息
     *
     * @param queryLineMonthlyProductionDto 查询吊挂产线月计划产值表dto
     * @return 吊挂产线月计划产值表 信息
     */
    LineMonthlyProduction queryByModel(LineMonthlyProductionQueryDto queryLineMonthlyProductionDto);


    /**
     * 查询吊挂产线月计划产值表列表（不分页）
     *
     * @param queryLineMonthlyProductionDto 查询吊挂产线月计划产值表dto
     * @return 吊挂产线月计划产值表列表
     */
    List<LineMonthlyProduction> queryList(LineMonthlyProductionQueryDto queryLineMonthlyProductionDto);


    /**
     * 分页查询吊挂产线月计划产值表列表
     *
     * @param queryLineMonthlyProductionDto 查询吊挂产线月计划产值表dto
     * @return 吊挂产线月计划产值表列表
     */
    PageInfo<LineMonthlyProductionViewDto> queryLineMonthlyProductionPage(LineMonthlyProductionQueryDto queryLineMonthlyProductionDto);

}
