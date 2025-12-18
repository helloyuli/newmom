package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataMaterialAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMaterialModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.data.entity.Material;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 物料档案 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface MaterialBiz extends IService<Material> {

    /**
     * 新增物料档案信息
     *
     * @param addMaterialDto 新增物料档案信息
     * @return 新增物料档案信息
     */
    Boolean add(DataMaterialAddDto addMaterialDto);


    /**
     * 批量新增物料档案信息
     *
     * @param addMaterialDtoList 批量新增物料档案信息
     * @return 批量新增物料档案信息
     */
    Boolean batchAdd(List<DataMaterialAddDto> addMaterialDtoList);


    /**
     * 更新物料档案信息
     *
     * @param modifyMaterialDto 更新物料档案信息
     * @return 更新物料档案信息
     */
    Boolean update(DataMaterialModifyDto modifyMaterialDto);


    /**
     * 删除物料档案信息
     *
     * @param id 物料档案Id
     * @return 删除物料档案信息
     */
    Boolean delete(String id);


    /**
     * 根据物料档案ID查询物料档案信息
     *
     * @param id 物料档案ID
     * @return 根据物料档案ID查询物料档案信息
     */
    Material queryById(String id);


    /**
     * 根据条件查询物料档案 信息
     *
     * @param queryMaterialDto 查询物料档案dto
     * @return 物料档案 信息
     */
    Material queryByModel(DataMaterialQueryDto queryMaterialDto);


    /**
     * 查询物料档案列表（不分页）
     *
     * @param queryMaterialDto 查询物料档案dto
     * @return 物料档案列表
     */
    List<Material> queryList(DataMaterialQueryDto queryMaterialDto);


    /**
     * 分页查询物料档案列表
     *
     * @param queryMaterialDto 查询物料档案dto
     * @return 物料档案列表
     */
    PageInfo<DataMaterialViewDto> queryMaterialPage(DataMaterialQueryDto queryMaterialDto);

}
