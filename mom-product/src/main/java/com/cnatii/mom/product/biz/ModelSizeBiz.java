package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelSize;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelSizeAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelSizeModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式基础信息-关联尺码 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-26
 */
public interface ModelSizeBiz extends IService<ModelSize> {

    /**
     * 新增款式基础信息-关联尺码信息
     *
     * @param addModelSizeDto 新增款式基础信息-关联尺码信息
     * @return 新增款式基础信息-关联尺码信息
     */
    Boolean add(ModelSizeAddDto addModelSizeDto);


    /**
     * 批量新增款式基础信息-关联尺码信息
     *
     * @param addModelSizeDtoList 批量新增款式基础信息-关联尺码信息
     * @return 批量新增款式基础信息-关联尺码信息
     */
    Boolean batchAdd(List<ModelSizeAddDto> addModelSizeDtoList);


    /**
     * 更新款式基础信息-关联尺码信息
     *
     * @param modifyModelSizeDto 更新款式基础信息-关联尺码信息
     * @return 更新款式基础信息-关联尺码信息
     */
    Boolean update(ModelSizeModifyDto modifyModelSizeDto);


    /**
     * 删除款式基础信息-关联尺码信息
     *
     * @param id 款式基础信息-关联尺码Id
     * @return 删除款式基础信息-关联尺码信息
     */
    Boolean delete(String id);

    /**
     * 批量删除款式基础信息-关联尺码信息
     *
     * @param idList 款式基础信息-关联尺码Id
     * @return 删除款式基础信息-关联尺码信息
     */
    Boolean batchDelete(List<String> idList);


    /**
     * 根据款式基础信息-关联尺码ID查询款式基础信息-关联尺码信息
     *
     * @param id 款式基础信息-关联尺码ID
     * @return 根据款式基础信息-关联尺码ID查询款式基础信息-关联尺码信息
     */
    ModelSize queryById(String id);


    /**
     * 根据条件查询款式基础信息-关联尺码 信息
     *
     * @param queryModelSizeDto 查询款式基础信息-关联尺码dto
     * @return 款式基础信息-关联尺码 信息
     */
    ModelSize queryByModel(ModelSizeQueryDto queryModelSizeDto);


    /**
     * 查询款式基础信息-关联尺码列表（不分页）
     *
     * @param queryModelSizeDto 查询款式基础信息-关联尺码dto
     * @return 款式基础信息-关联尺码列表
     */
    List<ModelSize> queryList(ModelSizeQueryDto queryModelSizeDto);


    /**
     * 分页查询款式基础信息-关联尺码列表
     *
     * @param queryModelSizeDto 查询款式基础信息-关联尺码dto
     * @return 款式基础信息-关联尺码列表
     */
    PageInfo<ModelSizeViewDto> queryModelSizePage(ModelSizeQueryDto queryModelSizeDto);


    Boolean batchUpdate(List<ModelSizeModifyDto> modifySizeDtoLsit);

}
