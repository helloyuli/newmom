package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.Inspection;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.InspectionAddDto;
import com.cnatii.mom.common.product.dto.modify.InspectionModifyDto;
import com.cnatii.mom.common.product.dto.query.InspectionQueryDto;
import com.cnatii.mom.common.product.dto.view.InspectionViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 巡检管理主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
public interface InspectionBiz extends IService<Inspection> {

    /**
     * 新增巡检管理主表信息
     *
     * @param addInspectionDto 新增巡检管理主表信息
     * @return 新增巡检管理主表信息
     */
    String add(InspectionAddDto addInspectionDto);


    /**
     * 批量新增巡检管理主表信息
     *
     * @param addInspectionDtoList 批量新增巡检管理主表信息
     * @return 批量新增巡检管理主表信息
     */
    Boolean batchAdd(List<InspectionAddDto> addInspectionDtoList);


    /**
     * 更新巡检管理主表信息
     *
     * @param modifyInspectionDto 更新巡检管理主表信息
     * @return 更新巡检管理主表信息
     */
    Boolean update(InspectionModifyDto modifyInspectionDto);


    /**
     * 删除巡检管理主表信息
     *
     * @param id 巡检管理主表Id
     * @return 删除巡检管理主表信息
     */
    Boolean delete(String id);


    /**
     * 根据巡检管理主表ID查询巡检管理主表信息
     *
     * @param id 巡检管理主表ID
     * @return 根据巡检管理主表ID查询巡检管理主表信息
     */
    Inspection queryById(String id);


    /**
     * 根据条件查询巡检管理主表 信息
     *
     * @param queryInspectionDto 查询巡检管理主表dto
     * @return 巡检管理主表 信息
     */
    Inspection queryByModel(InspectionQueryDto queryInspectionDto);


    /**
     * 查询巡检管理主表列表（不分页）
     *
     * @param queryInspectionDto 查询巡检管理主表dto
     * @return 巡检管理主表列表
     */
    List<Inspection> queryList(InspectionQueryDto queryInspectionDto);


    /**
     * 分页查询巡检管理主表列表
     *
     * @param queryInspectionDto 查询巡检管理主表dto
     * @return 巡检管理主表列表
     */
    PageInfo<InspectionViewDto> queryInspectionPage(InspectionQueryDto queryInspectionDto);

}
