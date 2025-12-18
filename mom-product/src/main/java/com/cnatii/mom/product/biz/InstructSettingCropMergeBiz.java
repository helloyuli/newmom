package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.InstructSettingCropMerge;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.InstructSettingCropMergeAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructSettingCropMergeModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingCropMergeQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingCropMergeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工作指令单裁剪信息合并表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-06-05
 */
public interface InstructSettingCropMergeBiz extends IService<InstructSettingCropMerge> {

    /**
     * 新增工作指令单裁剪信息合并表信息
     *
     * @param addInstructSettingCropMergeDto 新增工作指令单裁剪信息合并表信息
     * @return 新增工作指令单裁剪信息合并表信息
     */
    Boolean add(InstructSettingCropMergeAddDto addInstructSettingCropMergeDto);


    /**
     * 批量新增工作指令单裁剪信息合并表信息
     *
     * @param addInstructSettingCropMergeDtoList 批量新增工作指令单裁剪信息合并表信息
     * @return 批量新增工作指令单裁剪信息合并表信息
     */
    Boolean batchAdd(List<InstructSettingCropMergeAddDto> addInstructSettingCropMergeDtoList);


    /**
     * 更新工作指令单裁剪信息合并表信息
     *
     * @param modifyInstructSettingCropMergeDto 更新工作指令单裁剪信息合并表信息
     * @return 更新工作指令单裁剪信息合并表信息
     */
    Boolean update(InstructSettingCropMergeModifyDto modifyInstructSettingCropMergeDto);


    /**
     * 删除工作指令单裁剪信息合并表信息
     *
     * @param id 工作指令单裁剪信息合并表Id
     * @return 删除工作指令单裁剪信息合并表信息
     */
    Boolean delete(String id);


    /**
     * 根据工作指令单裁剪信息合并表ID查询工作指令单裁剪信息合并表信息
     *
     * @param id 工作指令单裁剪信息合并表ID
     * @return 根据工作指令单裁剪信息合并表ID查询工作指令单裁剪信息合并表信息
     */
    InstructSettingCropMerge queryById(String id);


    /**
     * 根据条件查询工作指令单裁剪信息合并表 信息
     *
     * @param queryInstructSettingCropMergeDto 查询工作指令单裁剪信息合并表dto
     * @return 工作指令单裁剪信息合并表 信息
     */
    InstructSettingCropMerge queryByModel(InstructSettingCropMergeQueryDto queryInstructSettingCropMergeDto);


    /**
     * 查询工作指令单裁剪信息合并表列表（不分页）
     *
     * @param queryInstructSettingCropMergeDto 查询工作指令单裁剪信息合并表dto
     * @return 工作指令单裁剪信息合并表列表
     */
    List<InstructSettingCropMerge> queryList(InstructSettingCropMergeQueryDto queryInstructSettingCropMergeDto);


    /**
     * 分页查询工作指令单裁剪信息合并表列表
     *
     * @param queryInstructSettingCropMergeDto 查询工作指令单裁剪信息合并表dto
     * @return 工作指令单裁剪信息合并表列表
     */
    PageInfo<InstructSettingCropMergeViewDto> queryInstructSettingCropMergePage(InstructSettingCropMergeQueryDto queryInstructSettingCropMergeDto);

}
