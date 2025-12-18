package com.cnatii.mom.common.wms.client.fallback;

import com.cnatii.mom.common.wms.client.FabricPickingClient;
import com.cnatii.mom.common.wms.dto.add.FabricPickingAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailViewDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 面料领料单
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Component
public class FabricPickingClientFallback implements FabricPickingClient {

    @Override
    public boolean add(FabricPickingAddDto fabricPickingAddDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public boolean addBatch(List<FabricPickingAddDto> fabricPickingAddDtoList) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<FabricPickingDetailViewDto> queryFabricPicking(FabricPickingQueryDto cropInfoQueryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public FabricPickingViewDto queryFabricPickingByInstructForm(FabricPickingQueryDto cropInfoQueryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<FabricPickingViewDto> queryFabricPickingList(FabricPickingQueryDto cropInfoQueryDto) {
        throw new RuntimeException("访问接口异常");

    }

    @Override
    public boolean batchUpdate(List<FabricPickingModifyDto> modifyDtos) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public void updateUsage(List<FabricPickingModifyDto> modifyDtos) {
        throw new RuntimeException("访问接口异常");
    }

}
