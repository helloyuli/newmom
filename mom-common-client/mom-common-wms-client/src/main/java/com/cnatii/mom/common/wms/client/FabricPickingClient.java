package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.FabricPickingClientFallback;
import com.cnatii.mom.common.wms.dto.add.FabricPickingAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailViewDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 面料领料单 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/fabric_picking", contextId = "FabricPickingClient", fallback = FabricPickingClientFallback.class)
public interface FabricPickingClient {

    /**
     * 添加领料单
     *
     * @param fabricPickingAddDto
     * @return
     */
    @PostMapping("/add")
    boolean add(@RequestBody FabricPickingAddDto fabricPickingAddDto);

    /**
     * 批量添加领料单
     *
     * @param fabricPickingAddDtoList
     * @return
     */
    @PostMapping("/addBatch")
    boolean addBatch(@RequestBody List<FabricPickingAddDto> fabricPickingAddDtoList);


    /**
     * 根据 裁剪单号和裁次 查询领料单明细
     *
     * @param cropInfoQueryDto
     * @return
     */
    @PostMapping("/queryFabricPicking")
    List<FabricPickingDetailViewDto> queryFabricPicking(@RequestBody FabricPickingQueryDto cropInfoQueryDto);

    /**
     * 用指令表查询织物分拣
     *
     * @param cropInfoQueryDto 作物信息查询dto
     * @return {@link FabricPickingViewDto }
     */
    @PostMapping("/queryFabricPickingByInstructForm")
    public FabricPickingViewDto queryFabricPickingByInstructForm(@RequestBody FabricPickingQueryDto cropInfoQueryDto);

    /**
     * 查询布料领料单
     *
     * @param cropInfoQueryDto 作物信息查询dto
     * @return {@link List }<{@link FabricPickingViewDto }>
     */
    @PostMapping("/queryFabricPickingList")
    List<FabricPickingViewDto> queryFabricPickingList(@RequestBody FabricPickingQueryDto cropInfoQueryDto);

    /**
     * 添加领料单
     *
     * @param modifyDtos
     * @return
     */
    @PostMapping("/batchUpdate")
    boolean batchUpdate(@RequestBody List<FabricPickingModifyDto> modifyDtos);

    /**
     * 更新使用情况
     *
     * @param modifyDtos 修改dto
     */
    @PostMapping("/updateUsage")
    void updateUsage(@RequestBody List<FabricPickingModifyDto> modifyDtos);

}
