package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataReceiveWarehouseAddDto;
import com.cnatii.mom.common.data.dto.modify.DataReceiveWarehouseModifyDto;
import com.cnatii.mom.common.data.dto.query.DataReceiveWarehouseQueryDto;
import com.cnatii.mom.common.data.dto.view.DataReceiveWarehouseViewDto;
import com.cnatii.mom.data.entity.ReceiveWarehouse;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 收货仓 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface ReceiveWarehouseBiz extends IService<ReceiveWarehouse> {

    /**
     * 新增收货仓信息
     *
     * @param addReceiveWarehouseDto 新增收货仓信息
     * @return 新增收货仓信息
     */
    Boolean add(DataReceiveWarehouseAddDto addReceiveWarehouseDto);


    /**
     * 批量新增收货仓信息
     *
     * @param addReceiveWarehouseDtoList 批量新增收货仓信息
     * @return 批量新增收货仓信息
     */
    Boolean batchAdd(List<DataReceiveWarehouseAddDto> addReceiveWarehouseDtoList);


    /**
     * 更新收货仓信息
     *
     * @param modifyReceiveWarehouseDto 更新收货仓信息
     * @return 更新收货仓信息
     */
    Boolean update(DataReceiveWarehouseModifyDto modifyReceiveWarehouseDto);


    /**
     * 删除收货仓信息
     *
     * @param id 收货仓Id
     * @return 删除收货仓信息
     */
    Boolean delete(String id);


    /**
     * 根据收货仓ID查询收货仓信息
     *
     * @param id 收货仓ID
     * @return 根据收货仓ID查询收货仓信息
     */
    ReceiveWarehouse queryById(String id);


    /**
     * 根据条件查询收货仓 信息
     *
     * @param queryReceiveWarehouseDto 查询收货仓dto
     * @return 收货仓 信息
     */
    ReceiveWarehouse queryByModel(DataReceiveWarehouseQueryDto queryReceiveWarehouseDto);


    /**
     * 查询收货仓列表（不分页）
     *
     * @param queryReceiveWarehouseDto 查询收货仓dto
     * @return 收货仓列表
     */
    List<ReceiveWarehouse> queryList(DataReceiveWarehouseQueryDto queryReceiveWarehouseDto);


    /**
     * 分页查询收货仓列表
     *
     * @param queryReceiveWarehouseDto 查询收货仓dto
     * @return 收货仓列表
     */
    PageInfo<DataReceiveWarehouseViewDto> queryReceiveWarehousePage(DataReceiveWarehouseQueryDto queryReceiveWarehouseDto);

}
