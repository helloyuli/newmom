package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.WarehouseLocation;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.WarehouseLocationAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseLocationModifyDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseLocationQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseLocationViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * WMS仓储库位表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
public interface WarehouseLocationBiz extends IService<WarehouseLocation> {

    /**
     * 新增WMS仓储库位表信息
     *
     * @param addWarehouseLocationDto 新增WMS仓储库位表信息
     * @return 新增WMS仓储库位表信息
     */
    Boolean add(WarehouseLocationAddDto addWarehouseLocationDto);


    /**
     * 批量新增WMS仓储库位表信息
     *
     * @param addWarehouseLocationDtoList 批量新增WMS仓储库位表信息
     * @return 批量新增WMS仓储库位表信息
     */
    Boolean batchAdd(List<WarehouseLocationAddDto> addWarehouseLocationDtoList);


    /**
     * 更新WMS仓储库位表信息
     *
     * @param modifyWarehouseLocationDto 更新WMS仓储库位表信息
     * @return 更新WMS仓储库位表信息
     */
    Boolean update(WarehouseLocationModifyDto modifyWarehouseLocationDto);


    /**
     * 删除WMS仓储库位表信息
     *
     * @param id WMS仓储库位表Id
     * @return 删除WMS仓储库位表信息
     */
    Boolean delete(String id);


    /**
     * 根据WMS仓储库位表ID查询WMS仓储库位表信息
     *
     * @param id WMS仓储库位表ID
     * @return 根据WMS仓储库位表ID查询WMS仓储库位表信息
     */
    WarehouseLocation queryById(String id);


    /**
     * 根据条件查询WMS仓储库位表 信息
     *
     * @param queryWarehouseLocationDto 查询WMS仓储库位表dto
     * @return WMS仓储库位表 信息
     */
    WarehouseLocation queryByModel(WarehouseLocationQueryDto queryWarehouseLocationDto);


    /**
     * 查询WMS仓储库位表列表（不分页）
     *
     * @param queryWarehouseLocationDto 查询WMS仓储库位表dto
     * @return WMS仓储库位表列表
     */
    List<WarehouseLocation> queryList(WarehouseLocationQueryDto queryWarehouseLocationDto);


    /**
     * 分页查询WMS仓储库位表列表
     *
     * @param queryWarehouseLocationDto 查询WMS仓储库位表dto
     * @return WMS仓储库位表列表
     */
    PageInfo<WarehouseLocationViewDto> queryWarehouseLocationPage(WarehouseLocationQueryDto queryWarehouseLocationDto);

    /**
     * 查询最大的库位编码
     *
     * @return 最大的库位编码
     */
    String selectMaxLoactionCode();
}
