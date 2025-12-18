package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.InstructFormAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructFormModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructFormQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormViewDto;
import com.cnatii.mom.product.entity.InstructForm;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工作指令单表 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
public interface InstructFormBiz extends IService<InstructForm> {

    /**
     * 新增工作指令单表信息
     *
     * @param addInstructFormDto 新增工作指令单表信息
     * @return 新增工作指令单表信息
     */
    String add(InstructFormAddDto addInstructFormDto);


    /**
     * 批量新增工作指令单表信息
     *
     * @param addInstructFormDtoList 批量新增工作指令单表信息
     * @return 批量新增工作指令单表信息
     */
    Boolean batchAdd(List<InstructFormAddDto> addInstructFormDtoList);


    /**
     * 更新工作指令单表信息
     *
     * @param modifyInstructFormDto 更新工作指令单表信息
     * @return 更新工作指令单表信息
     */
    Boolean update(InstructFormModifyDto modifyInstructFormDto);


    /**
     * 工作指令单作废
     *
     * @param modifyInstructFormDto 工作指令单作废
     * @return 工作指令单作废
     */
    Boolean updateStatus(InstructFormModifyDto modifyInstructFormDto);


    /**
     * 删除工作指令单表信息
     *
     * @param id 工作指令单表Id
     * @return 删除工作指令单表信息
     */
    Boolean delete(String id);


    /**
     * 根据工作指令单表ID查询工作指令单表信息
     *
     * @param id 工作指令单表ID
     * @return 根据工作指令单表ID查询工作指令单表信息
     */
    InstructForm queryById(String id);


    /**
     * 根据条件查询工作指令单表 信息
     *
     * @param queryInstructFormDto 查询工作指令单表dto
     * @return 工作指令单表 信息
     */
    InstructForm queryByModel(InstructFormQueryDto queryInstructFormDto);


    /**
     * 查询工作指令单表列表（不分页）
     *
     * @param queryInstructFormDto 查询工作指令单表dto
     * @return 工作指令单表列表
     */
    List<InstructForm> queryList(InstructFormQueryDto queryInstructFormDto);


    /**
     * 分页查询工作指令单表列表
     *
     * @param queryInstructFormDto 查询工作指令单表dto
     * @return 工作指令单表列表
     */
    List<InstructForm> queryInstructForm(InstructFormQueryDto queryInstructFormDto);

    /**
     * 分页查询工作指令单表列表
     *
     * @param queryInstructFormDto 查询工作指令单表dto
     * @return 工作指令单表列表
     */
    PageInfo<InstructFormViewDto> queryInstructFormPage(InstructFormQueryDto queryInstructFormDto);


}
