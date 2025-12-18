package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.add.FabricPickingAddDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingHeaderQueryDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailViewDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingHeaderViewDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 面料领料单 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
public interface FabricPickingService {

    /**
     * 添加领料单
     *
     * @param fabricPickingAddDto
     * @return
     */
    public boolean add(FabricPickingAddDto fabricPickingAddDto);


    /**
     * 添加领料单
     *
     * @param fabricPickingAddDtoList
     * @return
     */
    public boolean addBatch(List<FabricPickingAddDto> fabricPickingAddDtoList);


    public boolean addBatchMaterial(List<FabricPickingAddDto> fabricPickingAddDtoList);


    /**
     * 根据条件查询领料单明细
     *
     * @param cropInfoQueryDto
     * @return
     */
    public List<FabricPickingDetailViewDto> queryFabricPicking(FabricPickingQueryDto cropInfoQueryDto);


    /**
     * 根据条件查询领料单信息
     *
     * @param cropInfoQueryDto
     * @return
     */
    public FabricPickingViewDto queryFabricPickingByInstructForm(FabricPickingQueryDto cropInfoQueryDto);

    /**
     * 分页查询领料单
     * @return
     */
    PageInfo<FabricPickingViewDto> queryPickingAndInstructFormPage(FabricPickingQueryDto queryFabricPickingDto);

    /**
     * 根据id查询打印情况
     * @param id
     * @return
     */
    Object queryPrintById(String id);

    /**
     * 删除面料领料单
     * @param id
     * @return
     */
    Boolean deleteFabricPicking(String id);

    /**
     * 删除批量织物拣选
     *
     * @param idList id列表
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/11 18:51:01
     */
    Boolean deleteBatchFabricPicking(List<String> idList);

    /**
     * 查询汇总面料领料单数据 (分页)
     *
     * @param queryFabricPickingDto 查询织物拣选数据
     * @return {@link PageInfo }<{@link FabricPickingViewDto }>
     * @author lifuhao
     * @date 2025/05/21 16:37:04
     */
    PageInfo<FabricPickingViewDto> querySummaryPickingAndInstructFormPage(FabricPickingQueryDto queryFabricPickingDto);

}
