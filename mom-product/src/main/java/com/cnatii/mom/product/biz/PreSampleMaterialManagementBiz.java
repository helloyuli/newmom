package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PreSampleMaterialManagement;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PreSampleMaterialManagementAddDto;
import com.cnatii.mom.common.product.dto.modify.PreSampleMaterialManagementModifyDto;
import com.cnatii.mom.common.product.dto.query.PreSampleMaterialManagementQueryDto;
import com.cnatii.mom.common.product.dto.view.PreSampleMaterialManagementViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 封样物料管理 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
public interface PreSampleMaterialManagementBiz extends IService<PreSampleMaterialManagement> {

    /**
     * 新增封样物料管理信息
     *
     * @param addPreSampleMaterialManagementDto 新增封样物料管理信息
     * @return 新增封样物料管理信息
     */
    Boolean add(PreSampleMaterialManagementAddDto addPreSampleMaterialManagementDto);


    /**
     * 批量新增封样物料管理信息
     *
     * @param addPreSampleMaterialManagementDtoList 批量新增封样物料管理信息
     * @return 批量新增封样物料管理信息
     */
    Boolean batchAdd(List<PreSampleMaterialManagementAddDto> addPreSampleMaterialManagementDtoList);


    /**
     * 更新封样物料管理信息
     *
     * @param modifyPreSampleMaterialManagementDto 更新封样物料管理信息
     * @return 更新封样物料管理信息
     */
    Boolean update(PreSampleMaterialManagementModifyDto modifyPreSampleMaterialManagementDto);


    /**
     * 删除封样物料管理信息
     *
     * @param id 封样物料管理Id
     * @return 删除封样物料管理信息
     */
    Boolean delete(String id);


    /**
     * 根据封样物料管理ID查询封样物料管理信息
     *
     * @param id 封样物料管理ID
     * @return 根据封样物料管理ID查询封样物料管理信息
     */
    PreSampleMaterialManagement queryById(String id);


    /**
     * 根据条件查询封样物料管理 信息
     *
     * @param queryPreSampleMaterialManagementDto 查询封样物料管理dto
     * @return 封样物料管理 信息
     */
    PreSampleMaterialManagement queryByModel(PreSampleMaterialManagementQueryDto queryPreSampleMaterialManagementDto);


    /**
     * 查询封样物料管理列表（不分页）
     *
     * @param queryPreSampleMaterialManagementDto 查询封样物料管理dto
     * @return 封样物料管理列表
     */
    List<PreSampleMaterialManagement> queryList(PreSampleMaterialManagementQueryDto queryPreSampleMaterialManagementDto);


    /**
     * 分页查询封样物料管理列表
     *
     * @param queryPreSampleMaterialManagementDto 查询封样物料管理dto
     * @return 封样物料管理列表
     */
    PageInfo<PreSampleMaterialManagementViewDto> queryPreSampleMaterialManagementPage(PreSampleMaterialManagementQueryDto queryPreSampleMaterialManagementDto);

}
