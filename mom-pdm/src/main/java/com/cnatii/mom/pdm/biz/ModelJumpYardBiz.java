package com.cnatii.mom.pdm.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.pdm.dto.add.ModelJumpYardAddDto;
import com.cnatii.mom.pdm.dto.modify.ModelJumpYardModifyDto;
import com.cnatii.mom.pdm.dto.query.ModelJumpYardQueryDto;
import com.cnatii.mom.pdm.dto.view.ModelJumpYardViewDto;
import com.cnatii.mom.pdm.entity.ModelJumpYard;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 跳码配置主表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
public interface ModelJumpYardBiz extends IService<ModelJumpYard> {

    /**
     * 新增跳码配置主表信息
     *
     * @param addModelJumpYardDto 新增跳码配置主表信息
     * @return 新增跳码配置主表信息
     */
    Boolean add(ModelJumpYardAddDto addModelJumpYardDto);


    /**
     * 批量新增跳码配置主表信息
     *
     * @param addModelJumpYardDtoList 批量新增跳码配置主表信息
     * @return 批量新增跳码配置主表信息
     */
    Boolean batchAdd(List<ModelJumpYardAddDto> addModelJumpYardDtoList);


    /**
     * 更新跳码配置主表信息
     *
     * @param modifyModelJumpYardDto 更新跳码配置主表信息
     * @return 更新跳码配置主表信息
     */
    Boolean update(ModelJumpYardModifyDto modifyModelJumpYardDto);


    /**
     * 删除跳码配置主表信息
     *
     * @param id 跳码配置主表Id
     * @return 删除跳码配置主表信息
     */
    Boolean delete(String id);


    /**
     * 根据跳码配置主表ID查询跳码配置主表信息
     *
     * @param id 跳码配置主表ID
     * @return 根据跳码配置主表ID查询跳码配置主表信息
     */
    ModelJumpYard queryById(String id);


    /**
     * 根据条件查询跳码配置主表 信息
     *
     * @param queryModelJumpYardDto 查询跳码配置主表dto
     * @return 跳码配置主表 信息
     */
    ModelJumpYard queryByModel(ModelJumpYardQueryDto queryModelJumpYardDto);


    /**
     * 查询跳码配置主表列表（不分页）
     *
     * @param queryModelJumpYardDto 查询跳码配置主表dto
     * @return 跳码配置主表列表
     */
    List<ModelJumpYard> queryList(ModelJumpYardQueryDto queryModelJumpYardDto);


    /**
     * 分页查询跳码配置主表列表
     *
     * @param queryModelJumpYardDto 查询跳码配置主表dto
     * @return 跳码配置主表列表
     */
    PageInfo<ModelJumpYardViewDto> queryModelJumpYardPage(ModelJumpYardQueryDto queryModelJumpYardDto);

}
