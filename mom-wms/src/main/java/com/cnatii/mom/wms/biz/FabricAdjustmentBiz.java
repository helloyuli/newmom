package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.FabricAdjustment;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.FabricAdjustmentAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricAdjustmentModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricAdjustmentQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricAdjustmentViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 面料调整单 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
public interface FabricAdjustmentBiz extends IService<FabricAdjustment> {

    /**
     * 新增面料调整单信息
     *
     * @param addFabricAdjustmentDto 新增面料调整单信息
     * @return 新增面料调整单信息
     */
    Boolean add(FabricAdjustmentAddDto addFabricAdjustmentDto);


    /**
     * 批量新增面料调整单信息
     *
     * @param addFabricAdjustmentDtoList 批量新增面料调整单信息
     * @return 批量新增面料调整单信息
     */
    Boolean batchAdd(List<FabricAdjustmentAddDto> addFabricAdjustmentDtoList);


    /**
     * 更新面料调整单信息
     *
     * @param modifyFabricAdjustmentDto 更新面料调整单信息
     * @return 更新面料调整单信息
     */
    Boolean update(FabricAdjustmentModifyDto modifyFabricAdjustmentDto);


    /**
     * 删除面料调整单信息
     *
     * @param id 面料调整单Id
     * @return 删除面料调整单信息
     */
    Boolean delete(String id);


    /**
     * 根据面料调整单ID查询面料调整单信息
     *
     * @param id 面料调整单ID
     * @return 根据面料调整单ID查询面料调整单信息
     */
    FabricAdjustment queryById(String id);


    /**
     * 根据条件查询面料调整单 信息
     *
     * @param queryFabricAdjustmentDto 查询面料调整单dto
     * @return 面料调整单 信息
     */
    FabricAdjustment queryByModel(FabricAdjustmentQueryDto queryFabricAdjustmentDto);


    /**
     * 查询面料调整单列表（不分页）
     *
     * @param queryFabricAdjustmentDto 查询面料调整单dto
     * @return 面料调整单列表
     */
    List<FabricAdjustment> queryList(FabricAdjustmentQueryDto queryFabricAdjustmentDto);


    /**
     * 分页查询面料调整单列表
     *
     * @param queryFabricAdjustmentDto 查询面料调整单dto
     * @return 面料调整单列表
     */
    PageInfo<FabricAdjustmentViewDto> queryFabricAdjustmentPage(FabricAdjustmentQueryDto queryFabricAdjustmentDto);

}
