package com.cnatii.mom.wms.service;

import com.cnatii.mom.wms.vo.input.CropInfoPostVo;
import com.cnatii.mom.wms.vo.output.PickingDetailViewVo;

/**
 * <p>
 * 领料单明细 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
public interface FabricPickingDetailService {

    /**
     * 根据领料单id查询领料单明细和发货明细
     *
     * @param id
     * @return
     */
    public PickingDetailViewVo queryFabricPicking(String id);


}
