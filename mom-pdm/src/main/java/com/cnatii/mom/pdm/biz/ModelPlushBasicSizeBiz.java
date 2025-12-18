package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelPlushBasicSize;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushBasicSizeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPlushBasicSizeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushBasicSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushBasicSizeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式基码充绒量表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-01-06
 */
public interface ModelPlushBasicSizeBiz extends IService<ModelPlushBasicSize> {

    /**
     * 新增款式基码充绒量表信息
     *
     * @param addModelPlushBasicSizeDto 新增款式基码充绒量表信息
     * @return 新增款式基码充绒量表信息
     */
    Boolean add(ModelPlushBasicSizeAddDto addModelPlushBasicSizeDto);


    /**
     * 批量新增款式基码充绒量表信息
     *
     * @param addModelPlushBasicSizeDtoList 批量新增款式基码充绒量表信息
     * @return 批量新增款式基码充绒量表信息
     */
    Boolean batchAdd(List<ModelPlushBasicSizeAddDto> addModelPlushBasicSizeDtoList);


    /**
     * 更新款式基码充绒量表信息
     *
     * @param modifyModelPlushBasicSizeDto 更新款式基码充绒量表信息
     * @return 更新款式基码充绒量表信息
     */
    Boolean update(ModelPlushBasicSizeModifyDto modifyModelPlushBasicSizeDto);


    /**
     * 删除款式基码充绒量表信息
     *
     * @param id 款式基码充绒量表Id
     * @return 删除款式基码充绒量表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式基码充绒量表ID查询款式基码充绒量表信息
     *
     * @param id 款式基码充绒量表ID
     * @return 根据款式基码充绒量表ID查询款式基码充绒量表信息
     */
    ModelPlushBasicSize queryById(String id);


    /**
     * 根据条件查询款式基码充绒量表 信息
     *
     * @param queryModelPlushBasicSizeDto 查询款式基码充绒量表dto
     * @return 款式基码充绒量表 信息
     */
    ModelPlushBasicSize queryByModel(ModelPlushBasicSizeQueryDto queryModelPlushBasicSizeDto);


    /**
     * 查询款式基码充绒量表列表（不分页）
     *
     * @param queryModelPlushBasicSizeDto 查询款式基码充绒量表dto
     * @return 款式基码充绒量表列表
     */
    List<ModelPlushBasicSize> queryList(ModelPlushBasicSizeQueryDto queryModelPlushBasicSizeDto);


    /**
     * 分页查询款式基码充绒量表列表
     *
     * @param queryModelPlushBasicSizeDto 查询款式基码充绒量表dto
     * @return 款式基码充绒量表列表
     */
    PageInfo<ModelPlushBasicSizeViewDto> queryModelPlushBasicSizePage(ModelPlushBasicSizeQueryDto queryModelPlushBasicSizeDto);
}
