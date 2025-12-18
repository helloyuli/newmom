package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.WarehouseArea;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.WarehouseAreaAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseAreaModifyDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseAreaViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * WMS仓储库区表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
public interface WarehouseAreaBiz extends IService<WarehouseArea> {

    /**
     * 新增WMS仓储库区表信息
     *
     * @param addWarehouseAreaDto 新增WMS仓储库区表信息
     * @return 新增WMS仓储库区表信息
     */
    Boolean add(WarehouseAreaAddDto addWarehouseAreaDto);


    /**
     * 批量新增WMS仓储库区表信息
     *
     * @param addWarehouseAreaDtoList 批量新增WMS仓储库区表信息
     * @return 批量新增WMS仓储库区表信息
     */
    Boolean batchAdd(List<WarehouseAreaAddDto> addWarehouseAreaDtoList);


    /**
     * 更新WMS仓储库区表信息
     *
     * @param modifyWarehouseAreaDto 更新WMS仓储库区表信息
     * @return 更新WMS仓储库区表信息
     */
    Boolean update(WarehouseAreaModifyDto modifyWarehouseAreaDto);


    /**
     * 删除WMS仓储库区表信息
     *
     * @param id WMS仓储库区表Id
     * @return 删除WMS仓储库区表信息
     */
    Boolean delete(String id);


    /**
     * 根据WMS仓储库区表ID查询WMS仓储库区表信息
     *
     * @param id WMS仓储库区表ID
     * @return 根据WMS仓储库区表ID查询WMS仓储库区表信息
     */
    WarehouseArea queryById(String id);


    /**
     * 根据条件查询WMS仓储库区表 信息
     *
     * @param queryWarehouseAreaDto 查询WMS仓储库区表dto
     * @return WMS仓储库区表 信息
     */
    WarehouseArea queryByModel(WarehouseAreaQueryDto queryWarehouseAreaDto);


    /**
     * 查询WMS仓储库区表列表（不分页）
     *
     * @param queryWarehouseAreaDto 查询WMS仓储库区表dto
     * @return WMS仓储库区表列表
     */
    List<WarehouseArea> queryList(WarehouseAreaQueryDto queryWarehouseAreaDto);


    /**
     * 分页查询WMS仓储库区表列表
     *
     * @param queryWarehouseAreaDto 查询WMS仓储库区表dto
     * @return WMS仓储库区表列表
     */
    PageInfo<WarehouseAreaViewDto> queryWarehouseAreaPage(WarehouseAreaQueryDto queryWarehouseAreaDto);

    /**
     * 查询最大的库区编码
     */
    String selectMaxAreaCode();
}
