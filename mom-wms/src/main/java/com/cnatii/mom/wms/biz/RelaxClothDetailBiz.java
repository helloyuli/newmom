package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.RelaxClothDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.RelaxClothDetailAddDto;
import com.cnatii.mom.common.wms.dto.modify.RelaxClothDetailModifyDto;
import com.cnatii.mom.common.wms.dto.query.RelaxClothDetailQueryDto;
import com.cnatii.mom.common.wms.dto.view.RelaxClothDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * WMS松布管理明细 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
public interface RelaxClothDetailBiz extends IService<RelaxClothDetail> {

    /**
     * 新增WMS松布管理明细信息
     *
     * @param addRelaxClothDetailDto 新增WMS松布管理明细信息
     * @return 新增WMS松布管理明细信息
     */
    Boolean add(RelaxClothDetailAddDto addRelaxClothDetailDto);


    /**
     * 批量新增WMS松布管理明细信息
     *
     * @param addRelaxClothDetailDtoList 批量新增WMS松布管理明细信息
     * @return 批量新增WMS松布管理明细信息
     */
    Boolean batchAdd(List<RelaxClothDetailAddDto> addRelaxClothDetailDtoList);


    /**
     * 更新WMS松布管理明细信息
     *
     * @param modifyRelaxClothDetailDto 更新WMS松布管理明细信息
     * @return 更新WMS松布管理明细信息
     */
    Boolean update(RelaxClothDetailModifyDto modifyRelaxClothDetailDto);


    /**
     * 删除WMS松布管理明细信息
     *
     * @param id WMS松布管理明细Id
     * @return 删除WMS松布管理明细信息
     */
    Boolean delete(String id);


    /**
     * 根据WMS松布管理明细ID查询WMS松布管理明细信息
     *
     * @param id WMS松布管理明细ID
     * @return 根据WMS松布管理明细ID查询WMS松布管理明细信息
     */
    RelaxClothDetail queryById(String id);


    /**
     * 根据条件查询WMS松布管理明细 信息
     *
     * @param queryRelaxClothDetailDto 查询WMS松布管理明细dto
     * @return WMS松布管理明细 信息
     */
    RelaxClothDetail queryByModel(RelaxClothDetailQueryDto queryRelaxClothDetailDto);


    /**
     * 查询WMS松布管理明细列表（不分页）
     *
     * @param queryRelaxClothDetailDto 查询WMS松布管理明细dto
     * @return WMS松布管理明细列表
     */
    List<RelaxClothDetail> queryList(RelaxClothDetailQueryDto queryRelaxClothDetailDto);


    /**
     * 分页查询WMS松布管理明细列表
     *
     * @param queryRelaxClothDetailDto 查询WMS松布管理明细dto
     * @return WMS松布管理明细列表
     */
    PageInfo<RelaxClothDetailViewDto> queryRelaxClothDetailPage(RelaxClothDetailQueryDto queryRelaxClothDetailDto);

}
