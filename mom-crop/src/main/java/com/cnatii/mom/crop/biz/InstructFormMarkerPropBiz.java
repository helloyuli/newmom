package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.InstructFormMarkerProp;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.InstructFormMarkerPropAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormMarkerPropModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormMarkerPropQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormMarkerPropViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪任务主表(布种) 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
public interface InstructFormMarkerPropBiz extends IService<InstructFormMarkerProp> {

    /**
     * 新增裁剪任务主表(布种)信息
     *
     * @param addInstructFormMarkerPropDto 新增裁剪任务主表(布种)信息
     * @return 新增裁剪任务主表(布种)信息
     */
    Boolean add(InstructFormMarkerPropAddDto addInstructFormMarkerPropDto);


    /**
     * 批量新增裁剪任务主表(布种)信息
     *
     * @param addInstructFormMarkerPropDtoList 批量新增裁剪任务主表(布种)信息
     * @return 批量新增裁剪任务主表(布种)信息
     */
    Boolean batchAdd(List<InstructFormMarkerPropAddDto> addInstructFormMarkerPropDtoList);


    /**
     * 更新裁剪任务主表(布种)信息
     *
     * @param modifyInstructFormMarkerPropDto 更新裁剪任务主表(布种)信息
     * @return 更新裁剪任务主表(布种)信息
     */
    Boolean update(InstructFormMarkerPropModifyDto modifyInstructFormMarkerPropDto);


    /**
     * 删除裁剪任务主表(布种)信息
     *
     * @param id 裁剪任务主表(布种)Id
     * @return 删除裁剪任务主表(布种)信息
     */
    Boolean delete(String id);


    /**
     * 根据裁剪任务主表(布种)ID查询裁剪任务主表(布种)信息
     *
     * @param id 裁剪任务主表(布种)ID
     * @return 根据裁剪任务主表(布种)ID查询裁剪任务主表(布种)信息
     */
    InstructFormMarkerProp queryById(String id);


    /**
     * 根据条件查询裁剪任务主表(布种) 信息
     *
     * @param queryInstructFormMarkerPropDto 查询裁剪任务主表(布种)dto
     * @return 裁剪任务主表(布种) 信息
     */
    InstructFormMarkerProp queryByModel(InstructFormMarkerPropQueryDto queryInstructFormMarkerPropDto);


    /**
     * 查询裁剪任务主表(布种)列表（不分页）
     *
     * @param queryInstructFormMarkerPropDto 查询裁剪任务主表(布种)dto
     * @return 裁剪任务主表(布种)列表
     */
    List<InstructFormMarkerProp> queryList(InstructFormMarkerPropQueryDto queryInstructFormMarkerPropDto);


    /**
     * 分页查询裁剪任务主表(布种)列表
     *
     * @param queryInstructFormMarkerPropDto 查询裁剪任务主表(布种)dto
     * @return 裁剪任务主表(布种)列表
     */
    PageInfo<InstructFormMarkerPropViewDto> queryInstructFormMarkerPropPage(InstructFormMarkerPropQueryDto queryInstructFormMarkerPropDto);

    /**
     * 查询统计数数量
     * @param queryDto
     * @return
     */
    int countCustomize(InstructFormMarkerPropQueryDto queryDto);
}
