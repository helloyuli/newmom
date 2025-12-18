package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.InstructFormBedNum;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.InstructFormBedNumAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormBedNumModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedNumQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormBedNumViewDto;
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
public interface InstructFormBedNumBiz extends IService<InstructFormBedNum> {

    /**
     * 新增裁剪任务床次唛架信息
     *
     * @param addInstructFormBedNumDto 新增裁剪任务床次唛架信息
     * @return 新增裁剪任务床次唛架信息
     */
    Boolean add(InstructFormBedNumAddDto addInstructFormBedNumDto);


    /**
     * 批量新增裁剪任务床次唛架信息
     *
     * @param addInstructFormBedNumDtoList 批量新增裁剪任务床次唛架信息
     * @return 批量新增裁剪任务床次唛架信息
     */
    Boolean batchAdd(List<InstructFormBedNumAddDto> addInstructFormBedNumDtoList);


    /**
     * 更新裁剪任务床次唛架信息
     *
     * @param modifyInstructFormBedNumDto 更新裁剪任务床次唛架信息
     * @return 更新裁剪任务床次唛架信息
     */
    Boolean update(InstructFormBedNumModifyDto modifyInstructFormBedNumDto);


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
    InstructFormBedNum queryById(String id);


    /**
     * 根据条件查询裁剪任务床次唛架 信息
     *
     * @param queryInstructFormBedNumDto 查询裁剪任务床次唛架dto
     * @return 裁剪任务床次唛架 信息
     */
    InstructFormBedNum queryByModel(InstructFormBedNumQueryDto queryInstructFormBedNumDto);


    /**
     * 查询裁剪任务床次唛架列表（不分页）
     *
     * @param queryInstructFormBedNumDto 查询裁剪任务床次唛架dto
     * @return 裁剪任务床次唛架列表
     */
    List<InstructFormBedNum> queryList(InstructFormBedNumQueryDto queryInstructFormBedNumDto);


    /**
     * 分页查询裁剪任务床次唛架列表
     *
     * @param queryInstructFormBedNumDto 查询裁剪任务床次唛架dto
     * @return 裁剪任务床次唛架列表
     */
    PageInfo<InstructFormBedNumViewDto> queryInstructFormBedNumPage(InstructFormBedNumQueryDto queryInstructFormBedNumDto);

}
