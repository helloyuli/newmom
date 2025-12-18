package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.add.WarehouseAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseModifyDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * WMS仓库表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
public interface WarehouseService {

    /**
     *  仓库信息新增
     * @param addDto
     * @return
     */
    Boolean add(WarehouseAddDto addDto);

    /**
     *  根据条件分页查询WMS仓库表列表
     * @param queryWarehouseDto
     * @return
     */
    PageInfo<WarehouseViewDto> queryWarehousePage(WarehouseQueryDto queryWarehouseDto);

    /**
     *  导出仓库详情数据
     * @param queryVo2Dto
     * @param response
     */
    void export(WarehouseQueryDto queryVo2Dto, HttpServletResponse response);

    /**
     * 批量删除库区
     *
     * @param idList
     * @param userId
     * @return
     */
    Boolean removeBatchByIds(List idList,String userId);

    /**
     * 根据主键删除仓库
     *
     * @param id 要删除的仓库主键
     * @param userId 操作人id
     * @return
     */
    Boolean delete(String id,String userId);

    /**
     * 修改仓库信息
     * @param modifyDto
     * @return
     */
    Boolean update(WarehouseModifyDto modifyDto);
}
