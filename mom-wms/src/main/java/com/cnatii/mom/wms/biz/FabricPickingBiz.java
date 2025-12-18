package com.cnatii.mom.wms.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.FabricPickingAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingHeaderQueryDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingHeaderViewDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingViewDto;
import com.cnatii.mom.wms.entity.FabricPicking;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 面料领料单 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
public interface FabricPickingBiz extends IService<FabricPicking> {

    /**
     * 新增面料领料单信息
     *
     * @param addFabricPickingDto 新增面料领料单信息
     * @return 新增面料领料单信息
     */
    Boolean add(FabricPickingAddDto addFabricPickingDto);


    /**
     * 批量新增面料领料单信息
     *
     * @param addFabricPickingDtoList 批量新增面料领料单信息
     * @return 批量新增面料领料单信息
     */
    List<FabricPickingAddDto> batchAdd(List<FabricPickingAddDto> addFabricPickingDtoList);


    /**
     * 更新面料领料单信息
     *
     * @param modifyFabricPickingDto 更新面料领料单信息
     * @return 更新面料领料单信息
     */
    Boolean update(FabricPickingModifyDto modifyFabricPickingDto);


    /**
     * 删除面料领料单信息
     *
     * @param id 面料领料单Id
     * @return 删除面料领料单信息
     */
    Boolean delete(String id);


    /**
     * 根据面料领料单ID查询面料领料单信息
     *
     * @param id 面料领料单ID
     * @return 根据面料领料单ID查询面料领料单信息
     */
    FabricPicking queryById(String id);


    /**
     * 根据条件查询面料领料单 信息
     *
     * @param queryFabricPickingDto 查询面料领料单dto
     * @return 面料领料单 信息
     */
    FabricPicking queryByModel(FabricPickingQueryDto queryFabricPickingDto);


    /**
     * 查询面料领料单列表（不分页）
     *
     * @param queryFabricPickingDto 查询面料领料单dto
     * @return 面料领料单列表
     */
    List<FabricPicking> queryList(FabricPickingQueryDto queryFabricPickingDto);


    /**
     * 分页查询面料领料单列表
     *
     * @param queryFabricPickingDto 查询面料领料单dto
     * @return 面料领料单列表
     */
    PageInfo<FabricPickingViewDto> queryFabricPickingPage(FabricPickingQueryDto queryFabricPickingDto);

    PageInfo<FabricPickingViewDto> queryFabricPickingPageCustomized(FabricPickingQueryDto queryDto);
}
