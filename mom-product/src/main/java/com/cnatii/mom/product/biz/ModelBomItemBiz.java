package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelBomItemAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelBomItemModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelBomItemQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomItemViewDto;
import com.cnatii.mom.product.entity.ModelBomItem;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式BOM-关联明细 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-19
 */
public interface ModelBomItemBiz extends IService<ModelBomItem> {

    /**
     * 新增款式BOM-关联明细信息
     *
     * @param addModelBomItemDto 新增款式BOM-关联明细信息
     * @return 新增款式BOM-关联明细信息
     */
    Boolean add(ModelBomItemAddDto addModelBomItemDto);


    /**
     * 批量新增款式BOM-关联明细信息
     *
     * @param addModelBomItemDtoList 批量新增款式BOM-关联明细信息
     * @return 批量新增款式BOM-关联明细信息
     */
    Boolean batchAdd(List<ModelBomItemAddDto> addModelBomItemDtoList);


    /**
     * 更新款式BOM-关联明细信息
     *
     * @param modifyModelBomItemDto 更新款式BOM-关联明细信息
     * @return 更新款式BOM-关联明细信息
     */
    Boolean update(ModelBomItemModifyDto modifyModelBomItemDto);

    /**
     * 批量新增款式BOM-关联明细信息
     *
     * @param modifyModelBomItemDtoList 批量更新款式BOM-关联明细信息
     * @return 批量更新款式BOM-关联明细信息
     */
    Boolean batchUpdate(List<ModelBomItemModifyDto> modifyModelBomItemDtoList);

    /**
     * 删除款式BOM-关联明细信息
     *
     * @param id 款式BOM-关联明细Id
     * @return 删除款式BOM-关联明细信息
     */
    Boolean delete(String id);


    /**
     * 根据款式BOM-关联明细ID查询款式BOM-关联明细信息
     *
     * @param id 款式BOM-关联明细ID
     * @return 根据款式BOM-关联明细ID查询款式BOM-关联明细信息
     */
    ModelBomItem queryById(String id);


    /**
     * 根据条件查询款式BOM-关联明细 信息
     *
     * @param queryModelBomItemDto 查询款式BOM-关联明细dto
     * @return 款式BOM-关联明细 信息
     */
    ModelBomItem queryByModel(ModelBomItemQueryDto queryModelBomItemDto);


    /**
     * 查询款式BOM-关联明细列表（不分页）
     *
     * @param queryModelBomItemDto 查询款式BOM-关联明细dto
     * @return 款式BOM-关联明细列表
     */
    List<ModelBomItem> queryList(ModelBomItemQueryDto queryModelBomItemDto);


    /**
     * 分页查询款式BOM-关联明细列表
     *
     * @param queryModelBomItemDto 查询款式BOM-关联明细dto
     * @return 款式BOM-关联明细列表
     */
    PageInfo<ModelBomItemViewDto> queryModelBomItemPage(ModelBomItemQueryDto queryModelBomItemDto);

    void deleteByQueryWrapper(QueryWrapper<ModelBomItem> bomItemQueryWrapper);
}
