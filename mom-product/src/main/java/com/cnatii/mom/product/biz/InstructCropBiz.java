package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.InstructCrop;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.InstructCropAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructCropModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructCropQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructCropViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪指令单主表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
public interface InstructCropBiz extends IService<InstructCrop> {

    /**
     * 新增裁剪指令单主表信息
     *
     * @param addInstructCropDto 新增裁剪指令单主表信息
     * @return 新增裁剪指令单主表信息
     */
    Boolean add(InstructCropAddDto addInstructCropDto);


    /**
     * 批量新增裁剪指令单主表信息
     *
     * @param addInstructCropDtoList 批量新增裁剪指令单主表信息
     * @return 批量新增裁剪指令单主表信息
     */
    Boolean batchAdd(List<InstructCropAddDto> addInstructCropDtoList);


    /**
     * 更新裁剪指令单主表信息
     *
     * @param modifyInstructCropDto 更新裁剪指令单主表信息
     * @return 更新裁剪指令单主表信息
     */
    Boolean update(InstructCropModifyDto modifyInstructCropDto);


    /**
     * 删除裁剪指令单主表信息
     *
     * @param id 裁剪指令单主表Id
     * @return 删除裁剪指令单主表信息
     */
    Boolean delete(String id);


    /**
     * 根据裁剪指令单主表ID查询裁剪指令单主表信息
     *
     * @param id 裁剪指令单主表ID
     * @return 根据裁剪指令单主表ID查询裁剪指令单主表信息
     */
    InstructCrop queryById(String id);


    /**
     * 根据条件查询裁剪指令单主表 信息
     *
     * @param queryInstructCropDto 查询裁剪指令单主表dto
     * @return 裁剪指令单主表 信息
     */
    InstructCrop queryByModel(InstructCropQueryDto queryInstructCropDto);


    /**
     * 查询裁剪指令单主表列表（不分页）
     *
     * @param queryInstructCropDto 查询裁剪指令单主表dto
     * @return 裁剪指令单主表列表
     */
    List<InstructCrop> queryList(InstructCropQueryDto queryInstructCropDto);


    /**
     * 分页查询裁剪指令单主表列表
     *
     * @param queryInstructCropDto 查询裁剪指令单主表dto
     * @return 裁剪指令单主表列表
     */
    PageInfo<InstructCropViewDto> queryInstructCropPage(InstructCropQueryDto queryInstructCropDto);

    /**
     * 查询数据统计
     * @param queryDto
     * @return
     */
    int totalCount(InstructCropQueryDto queryDto);
}
