package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.InstructSettingSortAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructSettingSortModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingSortQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingSortViewDto;
import com.cnatii.mom.product.entity.InstructSettingSort;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工作指令单裁款式设置 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
public interface InstructSettingSortBiz extends IService<InstructSettingSort> {

    /**
     * 新增工作指令单裁款式设置信息
     *
     * @param addInstructSettingSortDto 新增工作指令单裁款式设置信息
     * @return 新增工作指令单裁款式设置信息
     */
    InstructSettingSort add(InstructSettingSortAddDto addInstructSettingSortDto);


    /**
     * 批量新增工作指令单裁款式设置信息
     *
     * @param addInstructSettingSortDtoList 批量新增工作指令单裁款式设置信息
     * @return 批量新增工作指令单裁款式设置信息
     */
    Boolean batchAdd(List<InstructSettingSortAddDto> addInstructSettingSortDtoList);


    /**
     * 更新工作指令单裁款式设置信息
     *
     * @param modifyInstructSettingSortDto 更新工作指令单裁款式设置信息
     * @return 更新工作指令单裁款式设置信息
     */
    Boolean update(InstructSettingSortModifyDto modifyInstructSettingSortDto);


    /**
     * 删除工作指令单裁款式设置信息
     *
     * @param id 工作指令单裁款式设置Id
     * @return 删除工作指令单裁款式设置信息
     */
    Boolean delete(String id);


    /**
     * 根据工作指令单裁款式设置ID查询工作指令单裁款式设置信息
     *
     * @param id 工作指令单裁款式设置ID
     * @return 根据工作指令单裁款式设置ID查询工作指令单裁款式设置信息
     */
    InstructSettingSort queryById(String id);


    /**
     * 根据条件查询工作指令单裁款式设置 信息
     *
     * @param queryInstructSettingSortDto 查询工作指令单裁款式设置dto
     * @return 工作指令单裁款式设置 信息
     */
    InstructSettingSort queryByModel(InstructSettingSortQueryDto queryInstructSettingSortDto);


    /**
     * 查询工作指令单裁款式设置列表（不分页）
     *
     * @param queryInstructSettingSortDto 查询工作指令单裁款式设置dto
     * @return 工作指令单裁款式设置列表
     */
    List<InstructSettingSort> queryList(InstructSettingSortQueryDto queryInstructSettingSortDto);


    /**
     * 分页查询工作指令单裁款式设置列表
     *
     * @param queryInstructSettingSortDto 查询工作指令单裁款式设置dto
     * @return 工作指令单裁款式设置列表
     */
    PageInfo<InstructSettingSortViewDto> queryInstructSettingSortPage(InstructSettingSortQueryDto queryInstructSettingSortDto);

}
