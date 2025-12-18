package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.add.WarehouseAreaAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseAreaModifyDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseAreaViewDto;
import com.cnatii.mom.wms.entity.WarehouseArea;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * WMS仓储库区表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
public interface WarehouseAreaService {

    /**
     *  生成WMS仓储库区表vo
     * @param addDto
     * @return
     */
    Boolean add(WarehouseAreaAddDto addDto);

    /**
     *  查询WMS仓储库区表vo
     * @param queryWarehouseAreaDto
     * @return
     */
    PageInfo<WarehouseAreaViewDto> queryWarehouseAreaPage(WarehouseAreaQueryDto queryWarehouseAreaDto);

    /**
     *  库区信息导出
     * @param queryVo2Dto
     * @param response
     */
    void export(WarehouseAreaQueryDto queryVo2Dto, HttpServletResponse response);

    /**
     * 批量删除库区信息
     *
     * @param idList
     * @param userId
     * @return
     */
    Boolean removeBatchByIds(List<String> idList,String userId);

    /**
     * 删除库区信息
     *
     * @param id
     * @param userId
     * @return
     */
    Boolean delete(String id,String userId);

    /**
     * 修改库区信息
     * @param modifyDto
     * @return
     */
    Boolean update(WarehouseAreaModifyDto modifyDto);

    /**
     *  查询库区信息
     *
     * @param queryWarehouseAreaDto 查询条件
     * @return {@link List }<{@link WarehouseArea }>
     */
    List<WarehouseArea> queryAreaList(WarehouseAreaQueryDto queryWarehouseAreaDto);
}
