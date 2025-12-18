package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.InstructFormPrintExtract;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.InstructFormPrintExtractAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormPrintExtractModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintExtractQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintExtractViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁片抽包记录 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-13
 */
public interface InstructFormPrintExtractBiz extends IService<InstructFormPrintExtract> {

    /**
     * 新增裁片抽包记录信息
     *
     * @param addInstructFormPrintExtractDto 新增裁片抽包记录信息
     * @return 新增裁片抽包记录信息
     */
    Boolean add(InstructFormPrintExtractAddDto addInstructFormPrintExtractDto);


    /**
     * 批量新增裁片抽包记录信息
     *
     * @param addInstructFormPrintExtractDtoList 批量新增裁片抽包记录信息
     * @return 批量新增裁片抽包记录信息
     */
    Boolean batchAdd(List<InstructFormPrintExtractAddDto> addInstructFormPrintExtractDtoList);


    /**
     * 更新裁片抽包记录信息
     *
     * @param modifyInstructFormPrintExtractDto 更新裁片抽包记录信息
     * @return 更新裁片抽包记录信息
     */
    Boolean update(InstructFormPrintExtractModifyDto modifyInstructFormPrintExtractDto);


    /**
     * 删除裁片抽包记录信息
     *
     * @param id 裁片抽包记录Id
     * @return 删除裁片抽包记录信息
     */
    Boolean delete(String id);


    /**
     * 根据裁片抽包记录ID查询裁片抽包记录信息
     *
     * @param id 裁片抽包记录ID
     * @return 根据裁片抽包记录ID查询裁片抽包记录信息
     */
    InstructFormPrintExtract queryById(String id);


    /**
     * 根据条件查询裁片抽包记录 信息
     *
     * @param queryInstructFormPrintExtractDto 查询裁片抽包记录dto
     * @return 裁片抽包记录 信息
     */
    InstructFormPrintExtract queryByModel(InstructFormPrintExtractQueryDto queryInstructFormPrintExtractDto);


    /**
     * 查询裁片抽包记录列表（不分页）
     *
     * @param queryInstructFormPrintExtractDto 查询裁片抽包记录dto
     * @return 裁片抽包记录列表
     */
    List<InstructFormPrintExtract> queryList(InstructFormPrintExtractQueryDto queryInstructFormPrintExtractDto);


    /**
     * 分页查询裁片抽包记录列表
     *
     * @param queryInstructFormPrintExtractDto 查询裁片抽包记录dto
     * @return 裁片抽包记录列表
     */
    PageInfo<InstructFormPrintExtractViewDto> queryInstructFormPrintExtractPage(InstructFormPrintExtractQueryDto queryInstructFormPrintExtractDto);

}
