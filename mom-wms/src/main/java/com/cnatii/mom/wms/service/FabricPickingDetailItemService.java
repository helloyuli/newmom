package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.add.FabricPickingDetailItemAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingDetailItemModifyDto;

/**
 * <p>
 * 发货单明细 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
public interface FabricPickingDetailItemService {

    /**
     * 添加明细
     *
     * @param fabricPickingDetailItemAddDto
     * @return
     */
    public boolean add(FabricPickingDetailItemAddDto fabricPickingDetailItemAddDto);


    /**
     * 修改明细
     *
     * @param fabricPickingDetailItemAddDto
     * @return
     */
    public boolean update(FabricPickingDetailItemModifyDto fabricPickingDetailItemAddDto);

}
