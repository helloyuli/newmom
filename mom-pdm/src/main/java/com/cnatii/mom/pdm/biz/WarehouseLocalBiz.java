package com.cnatii.mom.pdm.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.WarehouseLocalAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WarehouseLocalModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseLocalQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WarehouseLocalViewDto;
import com.cnatii.mom.pdm.entity.WarehouseLocal;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 库位维护表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface WarehouseLocalBiz extends IService<WarehouseLocal> {

    /**
     * 新增库位维护表信息
     *
     * @param addWarehouseLocalDto 新增库位维护表信息
     * @return 新增库位维护表信息
     */
    Boolean add(WarehouseLocalAddDto addWarehouseLocalDto);


    /**
     * 批量新增库位维护表信息
     *
     * @param addWarehouseLocalDtoList 批量新增库位维护表信息
     * @return 批量新增库位维护表信息
     */
    Boolean batchAdd(List<WarehouseLocalAddDto> addWarehouseLocalDtoList);


    /**
     * 更新库位维护表信息
     *
     * @param modifyWarehouseLocalDto 更新库位维护表信息
     * @return 更新库位维护表信息
     */
    Boolean update(WarehouseLocalModifyDto modifyWarehouseLocalDto);


    /**
     * 删除库位维护表信息
     *
     * @param id 库位维护表Id
     * @return 删除库位维护表信息
     */
    Boolean delete(String id);


    /**
     * 根据库位维护表ID查询库位维护表信息
     *
     * @param id 库位维护表ID
     * @return 根据库位维护表ID查询库位维护表信息
     */
    WarehouseLocal queryById(String id);


    /**
     * 根据条件查询库位维护表 信息
     *
     * @param queryWarehouseLocalDto 查询库位维护表dto
     * @return 库位维护表 信息
     */
    WarehouseLocal queryByModel(WarehouseLocalQueryDto queryWarehouseLocalDto);


    /**
     * 查询库位维护表列表（不分页）
     *
     * @param queryWarehouseLocalDto 查询库位维护表dto
     * @return 库位维护表列表
     */
    List<WarehouseLocal> queryList(WarehouseLocalQueryDto queryWarehouseLocalDto);

    /**
     * 查询库位维护表列表（不分页）
     *
     * @param warehouseLocalQuery 查询库位维护表dto
     * @return 库位维护表列表
     */
    List<WarehouseLocal> queryList(WarehouseLocal warehouseLocalQuery);


    /**
     * 分页查询库位维护表列表
     *
     * @param queryWarehouseLocalDto 查询库位维护表dto
     * @return 库位维护表列表
     */
    PageInfo<WarehouseLocalViewDto> queryWarehouseLocalPage(WarehouseLocalQueryDto queryWarehouseLocalDto);

    int totoalCount();
}
