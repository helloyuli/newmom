package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.MaterialPickingDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.MaterialPickingDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.MaterialPickingDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.MaterialPickingDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.MaterialPickingDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 物料领料明细 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
public interface MaterialPickingDetailBiz extends IService<MaterialPickingDetail> {

    /**
     * 新增物料领料明细信息
     *
     * @param addMaterialPickingDetailDto 新增物料领料明细信息
     * @return 新增物料领料明细信息
     */
    Boolean add(MaterialPickingDetailAddDto addMaterialPickingDetailDto);


    /**
     * 批量新增物料领料明细信息
     *
     * @param addMaterialPickingDetailDtoList 批量新增物料领料明细信息
     * @return 批量新增物料领料明细信息
     */
    Boolean batchAdd(List<MaterialPickingDetailAddDto> addMaterialPickingDetailDtoList);


    /**
     * 更新物料领料明细信息
     *
     * @param modifyMaterialPickingDetailDto 更新物料领料明细信息
     * @return 更新物料领料明细信息
     */
    Boolean update(MaterialPickingDetailModifyDto modifyMaterialPickingDetailDto);


    /**
     * 删除物料领料明细信息
     *
     * @param id 物料领料明细Id
     * @return 删除物料领料明细信息
     */
    Boolean delete(String id);


    /**
     * 根据物料领料明细ID查询物料领料明细信息
     *
     * @param id 物料领料明细ID
     * @return 根据物料领料明细ID查询物料领料明细信息
     */
    MaterialPickingDetail queryById(String id);


    /**
     * 根据条件查询物料领料明细 信息
     *
     * @param queryMaterialPickingDetailDto 查询物料领料明细dto
     * @return 物料领料明细 信息
     */
    MaterialPickingDetail queryByModel(MaterialPickingDetailQueryDto queryMaterialPickingDetailDto);


    /**
     * 查询物料领料明细列表（不分页）
     *
     * @param queryMaterialPickingDetailDto 查询物料领料明细dto
     * @return 物料领料明细列表
     */
    List<MaterialPickingDetail> queryList(MaterialPickingDetailQueryDto queryMaterialPickingDetailDto);


    /**
     * 分页查询物料领料明细列表
     *
     * @param queryMaterialPickingDetailDto 查询物料领料明细dto
     * @return 物料领料明细列表
     */
    PageInfo<MaterialPickingDetailViewDto> queryMaterialPickingDetailPage(MaterialPickingDetailQueryDto queryMaterialPickingDetailDto);

}
