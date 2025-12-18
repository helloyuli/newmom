package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.InstructFormCropSortAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructFormCropSortModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructFormCropSortQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.product.entity.InstructFormCropSort;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工作指令单裁剪顺序信息表 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
public interface InstructFormCropSortBiz extends IService<InstructFormCropSort> {

    /**
     * 新增工作指令单裁剪顺序信息表信息
     *
     * @param addInstructFormCropSortDto 新增工作指令单裁剪顺序信息表信息
     * @return 新增工作指令单裁剪顺序信息表信息
     */
    Boolean add(InstructFormCropSortAddDto addInstructFormCropSortDto);


    /**
     * 批量新增工作指令单裁剪顺序信息表信息
     *
     * @param addInstructFormCropSortDtoList 批量新增工作指令单裁剪顺序信息表信息
     * @return 批量新增工作指令单裁剪顺序信息表信息
     */
    Boolean batchAdd(List<InstructFormCropSortAddDto> addInstructFormCropSortDtoList);


    /**
     * 更新工作指令单裁剪顺序信息表信息
     *
     * @param modifyInstructFormCropSortDto 更新工作指令单裁剪顺序信息表信息
     * @return 更新工作指令单裁剪顺序信息表信息
     */
    Boolean update(InstructFormCropSortModifyDto modifyInstructFormCropSortDto);



    /**
     * 工作指令单裁剪顺序作废
     *
     * @param modifyInstructFormCropSortDto 工作指令单裁剪顺序作废
     * @return 工作指令单裁剪顺序作废
     */
    Boolean updateStatus(InstructFormCropSortModifyDto modifyInstructFormCropSortDto);


    /**
     * 工作指令单裁剪顺序作废
     *
     * @param instructFormCropInfoId 工作指令单裁剪顺序作废
     * @return 工作指令单裁剪顺序作废
     */
    Boolean updateInstructFormCropSortById(String instructFormCropInfoId);

    /**
     * 工作指令单裁剪顺序作废
     *
     * @param instructFormCropSortList 工作指令单裁剪顺序作废
     * @return 工作指令单裁剪顺序作废
     */
    Boolean updateBatchByIds(List<InstructFormCropSort> instructFormCropSortList);



    /**
     * 删除工作指令单裁剪顺序信息表信息
     *
     * @param id 工作指令单裁剪顺序信息表Id
     * @return 删除工作指令单裁剪顺序信息表信息
     */
    Boolean delete(String id);


    /**
     * 根据工作指令单裁剪顺序信息表ID查询工作指令单裁剪顺序信息表信息
     *
     * @param id 工作指令单裁剪顺序信息表ID
     * @return 根据工作指令单裁剪顺序信息表ID查询工作指令单裁剪顺序信息表信息
     */
    InstructFormCropSort queryById(String id);


    /**
     * 根据条件查询工作指令单裁剪顺序信息表 信息
     *
     * @param queryInstructFormCropSortDto 查询工作指令单裁剪顺序信息表dto
     * @return 工作指令单裁剪顺序信息表 信息
     */
    InstructFormCropSort queryByModel(InstructFormCropSortQueryDto queryInstructFormCropSortDto);


    /**
     * 查询工作指令单裁剪顺序信息表列表（不分页）
     *
     * @param queryInstructFormCropSortDto 查询工作指令单裁剪顺序信息表dto
     * @return 工作指令单裁剪顺序信息表列表
     */
    List<InstructFormCropSort> queryList(InstructFormCropSortQueryDto queryInstructFormCropSortDto);



    /**
     * 查询工作指令单裁剪顺序信息表列表（不分页）
     *
     * @param instructFormCropSortQueryDtoList 查询工作指令单裁剪顺序信息表dto
     * @return 工作指令单裁剪顺序信息表列表
     */
    List<InstructFormCropSort> queryBatchList(List<InstructFormCropSortQueryDto> instructFormCropSortQueryDtoList);


    /**
     * 分页查询工作指令单裁剪顺序信息表列表
     *
     * @param queryInstructFormCropSortDto 查询工作指令单裁剪顺序信息表dto
     * @return 工作指令单裁剪顺序信息表列表
     */
    PageInfo<InstructFormCropSortViewDto> queryInstructFormCropSortPage(InstructFormCropSortQueryDto queryInstructFormCropSortDto);


    /**
     * 分页查询工作指令单裁剪顺序信息表列表
     *
     * @param queryInstructFormCropSortDto 查询工作指令单裁剪顺序信息表dto
     * @return 工作指令单裁剪顺序信息表列表
     */
    PageInfo<InstructFormCropSortViewDto> queryCropSortPlanPage(InstructFormCropSortQueryDto queryInstructFormCropSortDto);

    /**
     * 通过款式主键查询各个款式的数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link InstructFormCropSort }>
     */
    List<InstructFormCropSort> querySumQualityByModelId(InstructFormCropSortQueryDto queryDto);
}
