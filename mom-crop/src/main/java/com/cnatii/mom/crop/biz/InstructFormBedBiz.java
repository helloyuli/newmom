package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.InstructFormBed;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.InstructFormBedAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormBedModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormBedViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪任务床次唛架 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
public interface InstructFormBedBiz extends IService<InstructFormBed> {

    /**
     * 新增裁剪任务床次唛架信息
     *
     * @param addInstructFormBedDto 新增裁剪任务床次唛架信息
     * @return 新增裁剪任务床次唛架信息
     */
    Boolean add(InstructFormBedAddDto addInstructFormBedDto);


    /**
     * 批量新增裁剪任务床次唛架信息
     *
     * @param addInstructFormBedDtoList 批量新增裁剪任务床次唛架信息
     * @return 批量新增裁剪任务床次唛架信息
     */
    Boolean batchAdd(List<InstructFormBedAddDto> addInstructFormBedDtoList);


    /**
     * 更新裁剪任务床次唛架信息
     *
     * @param modifyInstructFormBedDto 更新裁剪任务床次唛架信息
     * @return 更新裁剪任务床次唛架信息
     */
    Boolean update(InstructFormBedModifyDto modifyInstructFormBedDto);


    /**
     * 删除裁剪任务床次唛架信息
     *
     * @param id 裁剪任务床次唛架Id
     * @return 删除裁剪任务床次唛架信息
     */
    Boolean delete(String id);


    /**
     * 根据裁剪任务床次唛架ID查询裁剪任务床次唛架信息
     *
     * @param id 裁剪任务床次唛架ID
     * @return 根据裁剪任务床次唛架ID查询裁剪任务床次唛架信息
     */
    InstructFormBed queryById(String id);


    /**
     * 根据条件查询裁剪任务床次唛架 信息
     *
     * @param queryInstructFormBedDto 查询裁剪任务床次唛架dto
     * @return 裁剪任务床次唛架 信息
     */
    InstructFormBed queryByModel(InstructFormBedQueryDto queryInstructFormBedDto);


    /**
     * 查询裁剪任务床次唛架列表（不分页）
     *
     * @param queryInstructFormBedDto 查询裁剪任务床次唛架dto
     * @return 裁剪任务床次唛架列表
     */
    List<InstructFormBed> queryList(InstructFormBedQueryDto queryInstructFormBedDto);


    /**
     * 分页查询裁剪任务床次唛架列表
     *
     * @param queryInstructFormBedDto 查询裁剪任务床次唛架dto
     * @return 裁剪任务床次唛架列表
     */
    PageInfo<InstructFormBedViewDto> queryInstructFormBedPage(InstructFormBedQueryDto queryInstructFormBedDto);

}
