package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelDetailSize;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelDetailSizeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelDetailSizeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDetailSizeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式细码表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelDetailSizeBiz extends IService<ModelDetailSize> {

    /**
     * 新增款式细码表信息
     *
     * @param addModelDetailSizeDto 新增款式细码表信息
     * @return 新增款式细码表信息
     */
    Boolean add(ModelDetailSizeAddDto addModelDetailSizeDto);


    /**
     * 批量新增款式细码表信息
     *
     * @param addModelDetailSizeDtoList 批量新增款式细码表信息
     * @return 批量新增款式细码表信息
     */
    Boolean batchAdd(List<ModelDetailSizeAddDto> addModelDetailSizeDtoList);


    /**
     * 更新款式细码表信息
     *
     * @param modifyModelDetailSizeDto 更新款式细码表信息
     * @return 更新款式细码表信息
     */
    Boolean update(ModelDetailSizeModifyDto modifyModelDetailSizeDto);


    /**
     * 删除款式细码表信息
     *
     * @param id 款式细码表Id
     * @return 删除款式细码表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式细码表ID查询款式细码表信息
     *
     * @param id 款式细码表ID
     * @return 根据款式细码表ID查询款式细码表信息
     */
    ModelDetailSize queryById(String id);


    /**
     * 根据条件查询款式细码表 信息
     *
     * @param queryModelDetailSizeDto 查询款式细码表dto
     * @return 款式细码表 信息
     */
    ModelDetailSize queryByModel(ModelDetailSizeQueryDto queryModelDetailSizeDto);


    /**
     * 查询款式细码表列表（不分页）
     *
     * @param queryModelDetailSizeDto 查询款式细码表dto
     * @return 款式细码表列表
     */
    List<ModelDetailSize> queryList(ModelDetailSizeQueryDto queryModelDetailSizeDto);


    /**
     * 分页查询款式细码表列表
     *
     * @param queryModelDetailSizeDto 查询款式细码表dto
     * @return 款式细码表列表
     */
    PageInfo<ModelDetailSizeViewDto> queryModelDetailSizePage(ModelDetailSizeQueryDto queryModelDetailSizeDto);

    Boolean batchDelete(List<String> idList);
}
