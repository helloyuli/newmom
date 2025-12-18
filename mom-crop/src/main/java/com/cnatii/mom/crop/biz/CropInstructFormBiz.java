package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.CropInstructFormAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropInstructFormModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.cnatii.mom.crop.entity.CropInstructForm;
import com.cnatii.mom.crop.vo.query.InstructFormRelationQueryVo;
import com.github.pagehelper.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 裁剪任务单 服务类 (0.3优化 裁剪指令单功能改成裁剪任务单)
 * <p>
 * *******废弃: 裁剪指令单 服务类 ****************
 *
 * @author fyname
 * @since 2023-10-12
 */
public interface CropInstructFormBiz extends IService<CropInstructForm> {

    /**
     * 新增裁剪任务单信息
     *
     * @param addCropCropInstructFormDto 新增裁剪任务单信息
     * @return 新增裁剪任务单信息
     */
    Boolean add(CropInstructFormAddDto addCropCropInstructFormDto);


    /**
     * 批量新增裁剪任务单信息
     *
     * @param addCropCropInstructFormDtoList 批量新增裁剪任务单信息
     * @return 批量新增裁剪任务单信息
     */
    Map<Integer, List<CropInstructForm>> batchAdd(List<CropInstructFormAddDto> addCropCropInstructFormDtoList);


    /**
     * 更新裁剪任务单信息
     *
     * @param modifyCropCropInstructFormDto 更新裁剪任务单信息
     * @return 更新裁剪任务单信息
     */
    Boolean update(CropInstructFormModifyDto modifyCropCropInstructFormDto);


    /**
     * 删除裁剪任务单信息
     *
     * @param id 裁剪任务单Id
     * @return 删除裁剪任务单信息
     */
    Boolean delete(String id);


    /**
     * 根据裁剪任务单ID查询裁剪任务单信息
     *
     * @param id 裁剪任务单ID
     * @return 根据裁剪任务单ID查询裁剪任务单信息
     */
    CropInstructForm queryById(String id);


    /**
     * 根据条件查询裁剪任务单 信息
     *
     * @param queryCropCropInstructFormDto 查询裁剪任务单dto
     * @return 裁剪任务单 信息
     */
    CropInstructForm queryByModel(CropInstructFormQueryDto queryCropCropInstructFormDto);


    /**
     * 查询裁剪任务单列表（不分页）
     *
     * @param queryCropCropInstructFormDto 查询裁剪任务单dto
     * @return 裁剪任务单列表
     */
    List<CropInstructForm> queryList(CropInstructFormQueryDto queryCropCropInstructFormDto);


    /**
     * 分页查询裁剪任务单列表
     *
     * @param queryCropCropInstructFormDto 查询裁剪任务单dto
     * @return 裁剪任务单列表
     */
    PageInfo<CropInstructFormViewDto> queryCropInstructFormPage(CropInstructFormQueryDto queryCropCropInstructFormDto);


    /**
     * 获取所有绑定拉布信息
     *
     * @param queryCropCropInstructFormDto 查询裁剪任务单dto
     * @return
     */
    List<CropInstructForm> queryListSpreader(CropInstructFormQueryDto queryCropCropInstructFormDto);

    /**
     * 查询所有的床次 给分包报工使用
     *
     * @return
     */
    PageInfo<InstructFormRelationViewDto> queryBedNumGroup(InstructFormRelationQueryDto queryDto);

    PageInfo<InstructFormRelationViewDto> queryBedNumGroupNew(InstructFormRelationQueryDto queryDto);

    List<InstructFormRelationViewDto> queryInstructFormList(InstructFormRelationQueryDto queryDto);
}
