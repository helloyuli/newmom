package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.FabricPickingHeader;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.FabricPickingHeaderAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingHeaderModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingHeaderQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingHeaderViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 面料领料单主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-08-09
 */
public interface FabricPickingHeaderBiz extends IService<FabricPickingHeader> {

    /**
     * 新增面料领料单主表信息
     *
     * @param addFabricPickingHeaderDto 新增面料领料单主表信息
     * @return 新增面料领料单主表信息
     */
    Boolean add(FabricPickingHeaderAddDto addFabricPickingHeaderDto);


    FabricPickingHeader addByDto(FabricPickingHeaderAddDto addFabricPickingHeaderDto);

    /**
     * 批量新增面料领料单主表信息
     *
     * @param addFabricPickingHeaderDtoList 批量新增面料领料单主表信息
     * @return 批量新增面料领料单主表信息
     */
    Boolean batchAdd(List<FabricPickingHeaderAddDto> addFabricPickingHeaderDtoList);


    /**
     * 更新面料领料单主表信息
     *
     * @param modifyFabricPickingHeaderDto 更新面料领料单主表信息
     * @return 更新面料领料单主表信息
     */
    Boolean update(FabricPickingHeaderModifyDto modifyFabricPickingHeaderDto);


    /**
     * 删除面料领料单主表信息
     *
     * @param id 面料领料单主表Id
     * @return 删除面料领料单主表信息
     */
    Boolean delete(String id);


    /**
     * 根据面料领料单主表ID查询面料领料单主表信息
     *
     * @param id 面料领料单主表ID
     * @return 根据面料领料单主表ID查询面料领料单主表信息
     */
    FabricPickingHeader queryById(String id);


    /**
     * 根据条件查询面料领料单主表 信息
     *
     * @param queryFabricPickingHeaderDto 查询面料领料单主表dto
     * @return 面料领料单主表 信息
     */
    FabricPickingHeader queryByModel(FabricPickingHeaderQueryDto queryFabricPickingHeaderDto);


    /**
     * 查询面料领料单主表列表（不分页）
     *
     * @param queryFabricPickingHeaderDto 查询面料领料单主表dto
     * @return 面料领料单主表列表
     */
    List<FabricPickingHeader> queryList(FabricPickingHeaderQueryDto queryFabricPickingHeaderDto);


    /**
     * 分页查询面料领料单主表列表
     *
     * @param queryFabricPickingHeaderDto 查询面料领料单主表dto
     * @return 面料领料单主表列表
     */
    PageInfo<FabricPickingHeaderViewDto> queryFabricPickingHeaderPage(FabricPickingHeaderQueryDto queryFabricPickingHeaderDto);
}
