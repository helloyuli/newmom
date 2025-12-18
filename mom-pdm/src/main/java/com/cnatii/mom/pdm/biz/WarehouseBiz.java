package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.Warehouse;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.WarehouseAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WarehouseModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WarehouseViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 仓库维护表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface WarehouseBiz extends IService<Warehouse> {

    /**
     * 新增仓库维护表信息
     *
     * @param addWarehouseDto 新增仓库维护表信息
     * @return 新增仓库维护表信息
     */
    Boolean add(WarehouseAddDto addWarehouseDto);


    /**
     * 批量新增仓库维护表信息
     *
     * @param addWarehouseDtoList 批量新增仓库维护表信息
     * @return 批量新增仓库维护表信息
     */
    Boolean batchAdd(List<WarehouseAddDto> addWarehouseDtoList);


    /**
     * 更新仓库维护表信息
     *
     * @param modifyWarehouseDto 更新仓库维护表信息
     * @return 更新仓库维护表信息
     */
    Boolean update(WarehouseModifyDto modifyWarehouseDto);


    /**
     * 删除仓库维护表信息
     *
     * @param id 仓库维护表Id
     * @return 删除仓库维护表信息
     */
    Boolean delete(String id);


    /**
     * 根据仓库维护表ID查询仓库维护表信息
     *
     * @param id 仓库维护表ID
     * @return 根据仓库维护表ID查询仓库维护表信息
     */
    Warehouse queryById(String id);


    /**
     * 根据条件查询仓库维护表 信息
     *
     * @param queryWarehouseDto 查询仓库维护表dto
     * @return 仓库维护表 信息
     */
    Warehouse queryByModel(WarehouseQueryDto queryWarehouseDto);


    /**
     * 查询仓库维护表列表（不分页）
     *
     * @param queryWarehouseDto 查询仓库维护表dto
     * @return 仓库维护表列表
     */
    List<Warehouse> queryList(WarehouseQueryDto queryWarehouseDto);


    /**
     * 分页查询仓库维护表列表
     *
     * @param queryWarehouseDto 查询仓库维护表dto
     * @return 仓库维护表列表
     */
    PageInfo<WarehouseViewDto> queryWarehousePage(WarehouseQueryDto queryWarehouseDto);


    int totoalCount();

}
