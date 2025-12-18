package com.cnatii.mom.crop.biz;

import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.crop.entity.InstructFormAllocation;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.InstructFormAllocationAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormAllocationModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormAllocationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormAllocationViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪任务单分配表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-07-19
 */
public interface InstructFormAllocationBiz extends IService<InstructFormAllocation> {

    /**
     * 新增裁剪任务单分配表信息
     *
     * @param addInstructFormAllocationDto 新增裁剪任务单分配表信息
     * @return 新增裁剪任务单分配表信息
     */
    Boolean add(InstructFormAllocationAddDto addInstructFormAllocationDto);


    /**
     * 批量新增裁剪任务单分配表信息
     *
     * @param addInstructFormAllocationDtoList 批量新增裁剪任务单分配表信息
     * @return 批量新增裁剪任务单分配表信息
     */
    Boolean batchAdd(List<InstructFormAllocationAddDto> addInstructFormAllocationDtoList);


    /**
     * 更新裁剪任务单分配表信息
     *
     * @param modifyInstructFormAllocationDto 更新裁剪任务单分配表信息
     * @return 更新裁剪任务单分配表信息
     */
    Boolean update(InstructFormAllocationModifyDto modifyInstructFormAllocationDto);


    /**
     * 删除裁剪任务单分配表信息
     *
     * @param id 裁剪任务单分配表Id
     * @return 删除裁剪任务单分配表信息
     */
    Boolean delete(String id);


    /**
     * 根据裁剪任务单分配表ID查询裁剪任务单分配表信息
     *
     * @param id 裁剪任务单分配表ID
     * @return 根据裁剪任务单分配表ID查询裁剪任务单分配表信息
     */
    InstructFormAllocation queryById(String id);


    /**
     * 根据条件查询裁剪任务单分配表 信息
     *
     * @param queryInstructFormAllocationDto 查询裁剪任务单分配表dto
     * @return 裁剪任务单分配表 信息
     */
    InstructFormAllocation queryByModel(InstructFormAllocationQueryDto queryInstructFormAllocationDto);


    /**
     * 查询裁剪任务单分配表列表（不分页）
     *
     * @param queryInstructFormAllocationDto 查询裁剪任务单分配表dto
     * @return 裁剪任务单分配表列表
     */
    List<InstructFormAllocation> queryList(InstructFormAllocationQueryDto queryInstructFormAllocationDto);


    /**
     * 分页查询裁剪任务单分配表列表
     *
     * @param queryInstructFormAllocationDto 查询裁剪任务单分配表dto
     * @return 裁剪任务单分配表列表
     */
    PageInfo<InstructFormAllocationViewDto> queryInstructFormAllocationPage(InstructFormAllocationQueryDto queryInstructFormAllocationDto);

    /**
     * 查询分页只查实体类
     * @param queryInstructFormAllocationDto
     * @return
     */
    PageInfo<InstructFormAllocation> queryEntityPage(InstructFormAllocationQueryDto queryInstructFormAllocationDto);

    /**
     * 查询分配
     * @param queryCropCropInstructFormDto
     * @return
     */
    PageInfo<InstructFormAllocation> querySelectPage(CropInstructFormQueryDto queryCropCropInstructFormDto);

    /**
     * 查询分配任务关联的裁剪任务
     * @param cropInstructFormQueryDto
     * @return
     */
    List<InstructFormAllocation> queryListAndForm(CropInstructFormQueryDto cropInstructFormQueryDto);

}
