package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.InspectionDetails;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.InspectionDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.InspectionDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.InspectionDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.InspectionDetailsViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 巡检管理明细表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
public interface InspectionDetailsBiz extends IService<InspectionDetails> {

    /**
     * 新增巡检管理明细表信息
     *
     * @param addInspectionDetailsDto 新增巡检管理明细表信息
     * @return 新增巡检管理明细表信息
     */
    Boolean add(InspectionDetailsAddDto addInspectionDetailsDto);


    /**
     * 批量新增巡检管理明细表信息
     *
     * @param addInspectionDetailsDtoList 批量新增巡检管理明细表信息
     * @return 批量新增巡检管理明细表信息
     */
    Boolean batchAdd(List<InspectionDetailsAddDto> addInspectionDetailsDtoList);


    /**
     * 更新巡检管理明细表信息
     *
     * @param modifyInspectionDetailsDto 更新巡检管理明细表信息
     * @return 更新巡检管理明细表信息
     */
    Boolean update(InspectionDetailsModifyDto modifyInspectionDetailsDto);


    /**
     * 删除巡检管理明细表信息
     *
     * @param id 巡检管理明细表Id
     * @return 删除巡检管理明细表信息
     */
    Boolean delete(String id);


    /**
     * 根据巡检管理明细表ID查询巡检管理明细表信息
     *
     * @param id 巡检管理明细表ID
     * @return 根据巡检管理明细表ID查询巡检管理明细表信息
     */
    InspectionDetails queryById(String id);


    /**
     * 根据条件查询巡检管理明细表 信息
     *
     * @param queryInspectionDetailsDto 查询巡检管理明细表dto
     * @return 巡检管理明细表 信息
     */
    InspectionDetails queryByModel(InspectionDetailsQueryDto queryInspectionDetailsDto);


    /**
     * 查询巡检管理明细表列表（不分页）
     *
     * @param queryInspectionDetailsDto 查询巡检管理明细表dto
     * @return 巡检管理明细表列表
     */
    List<InspectionDetails> queryList(InspectionDetailsQueryDto queryInspectionDetailsDto);


    /**
     * 分页查询巡检管理明细表列表
     *
     * @param queryInspectionDetailsDto 查询巡检管理明细表dto
     * @return 巡检管理明细表列表
     */
    PageInfo<InspectionDetailsViewDto> queryInspectionDetailsPage(InspectionDetailsQueryDto queryInspectionDetailsDto);

}
