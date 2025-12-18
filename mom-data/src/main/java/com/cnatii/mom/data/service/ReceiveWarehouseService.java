package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataReceiveWarehouseAddDto;
import com.cnatii.mom.common.data.dto.modify.DataReceiveWarehouseModifyDto;
import com.cnatii.mom.common.data.dto.query.DataReceiveWarehouseQueryDto;
import com.cnatii.mom.common.data.dto.view.DataReceiveWarehouseViewDto;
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
public interface ReceiveWarehouseService {


    /**
     * 收货仓列表查询
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataReceiveWarehouseViewDto}>
     */
    List<DataReceiveWarehouseViewDto> queryList(DataReceiveWarehouseQueryDto queryDto);


    /**
     * 收货仓分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataReceiveWarehouseViewDto}>
     */
    PageInfo<DataReceiveWarehouseViewDto> queryPage(DataReceiveWarehouseQueryDto queryDto);


    /**
     * 创建仓库
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean createWareHouse(DataReceiveWarehouseAddDto addDto);

    /**
     * 修改收货仓
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean modifyWareHouse(DataReceiveWarehouseModifyDto modifyDto);
}
