package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.query.FabricPickingHeaderQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingHeaderViewDto;
import com.github.pagehelper.PageInfo;

/**
 * <p>
 * 面料领料单主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-08-09
 */
public interface FabricPickingHeaderService {

    /**
     * 查询面料拣选首页
     *
     * @param queryFabricPickingHeaderDto 查询织物拣选头dto
     * @return {@link PageInfo }<{@link FabricPickingHeaderViewDto }>
     * @author lifuhao
     * @date 2024/08/12 09:50:25
     */
    PageInfo<FabricPickingHeaderViewDto> queryFabricPickingHeaderPage(FabricPickingHeaderQueryDto queryFabricPickingHeaderDto);
}
