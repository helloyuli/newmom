package com.cnatii.mom.wms.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.FabricPickingDetailAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingDetailModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailViewDto;
import com.cnatii.mom.wms.entity.FabricPickingDetail;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 领料单明细 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
public interface FabricPickingDetailBiz extends IService<FabricPickingDetail> {

    /**
     * 新增领料单明细信息
     *
     * @param addFabricPickingDetailDto 新增领料单明细信息
     * @return 新增领料单明细信息
     */
    Boolean add(FabricPickingDetailAddDto addFabricPickingDetailDto);


    /**
     * 批量新增领料单明细信息
     *
     * @param addFabricPickingDetailDtoList 批量新增领料单明细信息
     * @return 批量新增领料单明细信息
     */
    Boolean batchAdd(List<FabricPickingDetailAddDto> addFabricPickingDetailDtoList);


    /**
     * 更新领料单明细信息
     *
     * @param modifyFabricPickingDetailDto 更新领料单明细信息
     * @return 更新领料单明细信息
     */
    Boolean update(FabricPickingDetailModifyDto modifyFabricPickingDetailDto);


    /**
     * 删除领料单明细信息
     *
     * @param id 领料单明细Id
     * @return 删除领料单明细信息
     */
    Boolean delete(String id);


    /**
     * 根据领料单明细ID查询领料单明细信息
     *
     * @param id 领料单明细ID
     * @return 根据领料单明细ID查询领料单明细信息
     */
    FabricPickingDetail queryById(String id);


    /**
     * 根据条件查询领料单明细 信息
     *
     * @param queryFabricPickingDetailDto 查询领料单明细dto
     * @return 领料单明细 信息
     */
    FabricPickingDetail queryByModel(FabricPickingDetailQueryDto queryFabricPickingDetailDto);


    /**
     * 查询领料单明细列表（不分页）
     *
     * @param queryFabricPickingDetailDto 查询领料单明细dto
     * @return 领料单明细列表
     */
    List<FabricPickingDetail> queryList(FabricPickingDetailQueryDto queryFabricPickingDetailDto);


    /**
     * 分页查询领料单明细列表
     *
     * @param queryFabricPickingDetailDto 查询领料单明细dto
     * @return 领料单明细列表
     */
    PageInfo<FabricPickingDetailViewDto> queryFabricPickingDetailPage(FabricPickingDetailQueryDto queryFabricPickingDetailDto);

}
