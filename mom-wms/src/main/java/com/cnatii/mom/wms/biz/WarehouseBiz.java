package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.Warehouse;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.WarehouseAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseModifyDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * WMS仓库表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
public interface WarehouseBiz extends IService<Warehouse> {

    /**
     * 新增WMS仓库表信息
     *
     * @param addWarehouseDto 新增WMS仓库表信息
     * @return 新增WMS仓库表信息
     */
    Boolean add(WarehouseAddDto addWarehouseDto);


    /**
     * 批量新增WMS仓库表信息
     *
     * @param addWarehouseDtoList 批量新增WMS仓库表信息
     * @return 批量新增WMS仓库表信息
     */
    Boolean batchAdd(List<WarehouseAddDto> addWarehouseDtoList);


    /**
     * 更新WMS仓库表信息
     *
     * @param modifyWarehouseDto 更新WMS仓库表信息
     * @return 更新WMS仓库表信息
     */
    Boolean update(WarehouseModifyDto modifyWarehouseDto);


    /**
     * 删除WMS仓库表信息
     *
     * @param id WMS仓库表Id
     * @return 删除WMS仓库表信息
     */
    Boolean delete(String id);


    /**
     * 根据WMS仓库表ID查询WMS仓库表信息
     *
     * @param id WMS仓库表ID
     * @return 根据WMS仓库表ID查询WMS仓库表信息
     */
    Warehouse queryById(String id);


    /**
     * 根据条件查询WMS仓库表 信息
     *
     * @param queryWarehouseDto 查询WMS仓库表dto
     * @return WMS仓库表 信息
     */
    Warehouse queryByModel(WarehouseQueryDto queryWarehouseDto);


    /**
     * 查询WMS仓库表列表（不分页）
     *
     * @param queryWarehouseDto 查询WMS仓库表dto
     * @return WMS仓库表列表
     */
    List<Warehouse> queryList(WarehouseQueryDto queryWarehouseDto);


    /**
     * 分页查询WMS仓库表列表
     *
     * @param queryWarehouseDto 查询WMS仓库表dto
     * @return WMS仓库表列表
     */
    PageInfo<WarehouseViewDto> queryWarehousePage(WarehouseQueryDto queryWarehouseDto);

    /**
     * 获取最大编号
     */
    String queryMaxCode();
}
