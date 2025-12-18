package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PatchManage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PatchManageAddDto;
import com.cnatii.mom.common.product.dto.modify.PatchManageModifyDto;
import com.cnatii.mom.common.product.dto.query.PatchManageQueryDto;
import com.cnatii.mom.common.product.dto.view.PatchManageViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 补片管理表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-09-13
 */
public interface PatchManageBiz extends IService<PatchManage> {

    /**
     * 新增补片管理表信息
     *
     * @param addPatchManageDto 新增补片管理表信息
     * @return 新增补片管理表信息
     */
    Boolean add(PatchManageAddDto addPatchManageDto);


    /**
     * 批量新增补片管理表信息
     *
     * @param addPatchManageDtoList 批量新增补片管理表信息
     * @return 批量新增补片管理表信息
     */
    Boolean batchAdd(List<PatchManageAddDto> addPatchManageDtoList);


    /**
     * 更新补片管理表信息
     *
     * @param modifyPatchManageDto 更新补片管理表信息
     * @return 更新补片管理表信息
     */
    Boolean update(PatchManageModifyDto modifyPatchManageDto);


    /**
     * 删除补片管理表信息
     *
     * @param id 补片管理表Id
     * @return 删除补片管理表信息
     */
    Boolean delete(String id);


    /**
     * 根据补片管理表ID查询补片管理表信息
     *
     * @param id 补片管理表ID
     * @return 根据补片管理表ID查询补片管理表信息
     */
    PatchManage queryById(String id);


    /**
     * 根据条件查询补片管理表 信息
     *
     * @param queryPatchManageDto 查询补片管理表dto
     * @return 补片管理表 信息
     */
    PatchManage queryByModel(PatchManageQueryDto queryPatchManageDto);


    /**
     * 查询补片管理表列表（不分页）
     *
     * @param queryPatchManageDto 查询补片管理表dto
     * @return 补片管理表列表
     */
    List<PatchManage> queryList(PatchManageQueryDto queryPatchManageDto);


    /**
     * 分页查询补片管理表列表
     *
     * @param queryPatchManageDto 查询补片管理表dto
     * @return 补片管理表列表
     */
    PageInfo<PatchManageViewDto> queryPatchManagePage(PatchManageQueryDto queryPatchManageDto);

}
