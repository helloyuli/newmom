package com.cnatii.mom.pdm.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.pdm.dto.add.ModelJumpYardSizeAddDto;
import com.cnatii.mom.pdm.dto.modify.ModelJumpYardSizeModifyDto;
import com.cnatii.mom.pdm.dto.query.ModelJumpYardSizeQueryDto;
import com.cnatii.mom.pdm.dto.view.ModelJumpYardSizeViewDto;
import com.cnatii.mom.pdm.entity.ModelJumpYardSize;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 跳码配置基础码表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
public interface ModelJumpYardSizeBiz extends IService<ModelJumpYardSize> {

    /**
     * 新增跳码配置基础码表信息
     *
     * @param addModelJumpYardSizeDto 新增跳码配置基础码表信息
     * @return 新增跳码配置基础码表信息
     */
    Boolean add(ModelJumpYardSizeAddDto addModelJumpYardSizeDto);


    /**
     * 批量新增跳码配置基础码表信息
     *
     * @param addModelJumpYardSizeDtoList 批量新增跳码配置基础码表信息
     * @return 批量新增跳码配置基础码表信息
     */
    Boolean batchAdd(List<ModelJumpYardSizeAddDto> addModelJumpYardSizeDtoList);


    /**
     * 更新跳码配置基础码表信息
     *
     * @param modifyModelJumpYardSizeDto 更新跳码配置基础码表信息
     * @return 更新跳码配置基础码表信息
     */
    Boolean update(ModelJumpYardSizeModifyDto modifyModelJumpYardSizeDto);


    /**
     * 删除跳码配置基础码表信息
     *
     * @param id 跳码配置基础码表Id
     * @return 删除跳码配置基础码表信息
     */
    Boolean delete(String id);


    /**
     * 根据跳码配置基础码表ID查询跳码配置基础码表信息
     *
     * @param id 跳码配置基础码表ID
     * @return 根据跳码配置基础码表ID查询跳码配置基础码表信息
     */
    ModelJumpYardSize queryById(String id);


    /**
     * 根据条件查询跳码配置基础码表 信息
     *
     * @param queryModelJumpYardSizeDto 查询跳码配置基础码表dto
     * @return 跳码配置基础码表 信息
     */
    ModelJumpYardSize queryByModel(ModelJumpYardSizeQueryDto queryModelJumpYardSizeDto);


    /**
     * 查询跳码配置基础码表列表（不分页）
     *
     * @param queryModelJumpYardSizeDto 查询跳码配置基础码表dto
     * @return 跳码配置基础码表列表
     */
    List<ModelJumpYardSize> queryList(ModelJumpYardSizeQueryDto queryModelJumpYardSizeDto);


    /**
     * 分页查询跳码配置基础码表列表
     *
     * @param queryModelJumpYardSizeDto 查询跳码配置基础码表dto
     * @return 跳码配置基础码表列表
     */
    PageInfo<ModelJumpYardSizeViewDto> queryModelJumpYardSizePage(ModelJumpYardSizeQueryDto queryModelJumpYardSizeDto);

}
