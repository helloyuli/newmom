package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.Material;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.MaterialAddDto;
import com.cnatii.mom.common.pdm.dto.modify.MaterialModifyDto;
import com.cnatii.mom.common.pdm.dto.query.MaterialQueryDto;
import com.cnatii.mom.common.pdm.dto.view.MaterialViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * pdm物料档案 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
public interface MaterialBiz extends IService<Material> {

    /**
     * 新增pdm物料档案信息
     *
     * @param addMaterialDto 新增pdm物料档案信息
     * @return 新增pdm物料档案信息
     */
    Boolean add(MaterialAddDto addMaterialDto);


    /**
     * 批量新增pdm物料档案信息
     *
     * @param addMaterialDtoList 批量新增pdm物料档案信息
     * @return 批量新增pdm物料档案信息
     */
    Boolean batchAdd(List<MaterialAddDto> addMaterialDtoList);


    /**
     * 更新pdm物料档案信息
     *
     * @param modifyMaterialDto 更新pdm物料档案信息
     * @return 更新pdm物料档案信息
     */
    Boolean update(MaterialModifyDto modifyMaterialDto);


    /**
     * 删除pdm物料档案信息
     *
     * @param id pdm物料档案Id
     * @return 删除pdm物料档案信息
     */
    Boolean delete(String id);


    /**
     * 根据pdm物料档案ID查询pdm物料档案信息
     *
     * @param id pdm物料档案ID
     * @return 根据pdm物料档案ID查询pdm物料档案信息
     */
    Material queryById(String id);


    /**
     * 根据条件查询pdm物料档案 信息
     *
     * @param queryMaterialDto 查询pdm物料档案dto
     * @return pdm物料档案 信息
     */
    Material queryByModel(MaterialQueryDto queryMaterialDto);


    /**
     * 查询pdm物料档案列表（不分页）
     *
     * @param queryMaterialDto 查询pdm物料档案dto
     * @return pdm物料档案列表
     */
    List<Material> queryList(MaterialQueryDto queryMaterialDto);


    /**
     * 分页查询pdm物料档案列表
     *
     * @param queryMaterialDto 查询pdm物料档案dto
     * @return pdm物料档案列表
     */
    PageInfo<MaterialViewDto> queryMaterialPage(MaterialQueryDto queryMaterialDto);

}
