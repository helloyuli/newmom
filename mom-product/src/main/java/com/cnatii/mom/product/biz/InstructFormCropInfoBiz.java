package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.InstructFormCropInfoAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructFormCropInfoModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructFormCropInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormCropInfoViewDto;
import com.cnatii.mom.product.entity.InstructForm;
import com.cnatii.mom.product.entity.InstructFormCropInfo;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 工作指令单裁剪信息设置表 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-09-26
 */
public interface InstructFormCropInfoBiz extends IService<InstructFormCropInfo> {

    /**
     * 新增工作指令单裁剪信息设置表信息
     *
     * @param addInstructFormCropInfoDto 新增工作指令单裁剪信息设置表信息
     * @return 新增工作指令单裁剪信息设置表信息
     */
    String add(InstructFormCropInfoAddDto addInstructFormCropInfoDto);


    /**
     * 批量新增工作指令单裁剪信息设置表信息
     *
     * @param addInstructFormCropInfoDtoList 批量新增工作指令单裁剪信息设置表信息
     * @return 批量新增工作指令单裁剪信息设置表信息
     */
    Map<Integer, List<InstructFormCropInfo>> batchAdd(List<InstructFormCropInfoAddDto> addInstructFormCropInfoDtoList);


    /**
     * 更新工作指令单裁剪信息设置表信息
     *
     * @param modifyInstructFormCropInfoDto 更新工作指令单裁剪信息设置表信息
     * @return 更新工作指令单裁剪信息设置表信息
     */
    Boolean update(InstructFormCropInfoModifyDto modifyInstructFormCropInfoDto);


    /**
     * 工作指令单设置作废
     *
     * @param modifyInstructFormCropInfoDto 工作指令单设置作废
     * @return 工作指令单设置作废
     */
    Boolean updateStatus(InstructFormCropInfoModifyDto modifyInstructFormCropInfoDto);


    /**
     * 批量修改工作指令单裁剪信息设置表信息
     *
     * @param addInstructFormCropInfoDtoList 批量修改工作指令单裁剪信息设置表信息
     * @return 批量修改工作指令单裁剪信息设置表信息
     */
    Boolean batchUpdate(List<InstructFormCropInfoAddDto> addInstructFormCropInfoDtoList);


    /**
     * 删除工作指令单裁剪信息设置表信息
     *
     * @param id 工作指令单裁剪信息设置表Id
     * @return 删除工作指令单裁剪信息设置表信息
     */
    Boolean delete(String id);


    /**
     * 根据工作指令单裁剪信息设置表ID查询工作指令单裁剪信息设置表信息
     *
     * @param id 工作指令单裁剪信息设置表ID
     * @return 根据工作指令单裁剪信息设置表ID查询工作指令单裁剪信息设置表信息
     */
    InstructFormCropInfo queryById(String id);


    /**
     * 根据主键修改
     * @param instructFormId
     * @return
     */
    public boolean updateInstructFormCropInfoById(String instructFormId);

    /**
     * 根据工作指令单表ID查询工作指令单表信息
     *
     * @param instructFormId 工作指令单表ID
     * @return 根据工作指令单表ID查询工作指令单表信息
     */
    List<InstructFormCropInfo> queryByInstructFormId(String instructFormId);



    /**
     * 根据条件查询工作指令单裁剪信息设置表 信息
     *
     * @param queryInstructFormCropInfoDto 查询工作指令单裁剪信息设置表dto
     * @return 工作指令单裁剪信息设置表 信息
     */
    InstructFormCropInfo queryByModel(InstructFormCropInfoQueryDto queryInstructFormCropInfoDto);


    /**
     * 查询工作指令单裁剪信息设置表列表（不分页）
     *
     * @param queryInstructFormCropInfoDto 查询工作指令单裁剪信息设置表dto
     * @return 工作指令单裁剪信息设置表列表
     */
    List<InstructFormCropInfo> queryList(InstructFormCropInfoQueryDto queryInstructFormCropInfoDto);


    /**
     * 分页查询工作指令单裁剪信息设置表列表
     *
     * @param queryInstructFormCropInfoDto 查询工作指令单裁剪信息设置表dto
     * @return 工作指令单裁剪信息设置表列表
     */
    PageInfo<InstructFormCropInfoViewDto> queryInstructFormCropInfoPage(InstructFormCropInfoQueryDto queryInstructFormCropInfoDto);

    /**
     * 查询统计数量
     * @param queryDto
     * @return
     */
    long queryCount(InstructFormCropInfoQueryDto queryDto);
}
