package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.InstructFormPrintAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormPrintModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.crop.entity.InstructFormPrint;
import com.github.pagehelper.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 裁剪指令单打印记录 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-16
 */
public interface InstructFormPrintBiz extends IService<InstructFormPrint> {

    /**
     * 新增裁剪指令单打印记录信息
     *
     * @param addInstructFormPrintDto 新增裁剪指令单打印记录信息
     * @return 新增裁剪指令单打印记录信息
     */
    Boolean add(InstructFormPrintAddDto addInstructFormPrintDto);


    /**
     * 批量新增裁剪指令单打印记录信息
     *
     * @param addInstructFormPrintDtoList 批量新增裁剪指令单打印记录信息
     * @return 批量新增裁剪指令单打印记录信息
     */
    Map<Integer,List<InstructFormPrint>> batchAdd(List<InstructFormPrintAddDto> addInstructFormPrintDtoList);


    /**
     * 批量新增
     * @param addInstructFormPrintDtoList
     * @return
     */
    Boolean batchPrintAdd(List<InstructFormPrintAddDto> addInstructFormPrintDtoList);

    /**
     * 更新裁剪指令单打印记录信息
     *
     * @param modifyInstructFormPrintDto 更新裁剪指令单打印记录信息
     * @return 更新裁剪指令单打印记录信息
     */
    Boolean update(InstructFormPrintModifyDto modifyInstructFormPrintDto);



    /**
     * 批量更新裁剪指令单打印记录信息
     *
     * @param instructFormPrintList 批量更新裁剪指令单打印记录信息
     * @return 批量更新裁剪指令单打印记录信息
     */
    Boolean updateBatchByIds(List<InstructFormPrint> instructFormPrintList);

    /**
     * 删除裁剪指令单打印记录信息
     *
     * @param id 裁剪指令单打印记录Id
     * @return 删除裁剪指令单打印记录信息
     */
    Boolean delete(String id);


    /**
     * 根据裁剪指令单打印记录ID查询裁剪指令单打印记录信息
     *
     * @param id 裁剪指令单打印记录ID
     * @return 根据裁剪指令单打印记录ID查询裁剪指令单打印记录信息
     */
    InstructFormPrint queryById(String id);


    /**
     * 根据条件查询裁剪指令单打印记录 信息
     *
     * @param queryInstructFormPrintDto 查询裁剪指令单打印记录dto
     * @return 裁剪指令单打印记录 信息
     */
    InstructFormPrint queryByModel(InstructFormPrintQueryDto queryInstructFormPrintDto);


    /**
     * 查询裁剪指令单打印记录列表（不分页）
     *
     * @param queryInstructFormPrintDto 查询裁剪指令单打印记录dto
     * @return 裁剪指令单打印记录列表
     */
    List<InstructFormPrint> queryList(InstructFormPrintQueryDto queryInstructFormPrintDto);


    /**
     * 分页查询裁剪指令单打印记录列表
     *
     * @param queryInstructFormPrintDto 查询裁剪指令单打印记录dto
     * @return 裁剪指令单打印记录列表
     */
    PageInfo<InstructFormPrintViewDto> queryInstructFormPrintPage(InstructFormPrintQueryDto queryInstructFormPrintDto);

    Boolean updateStatus(List<String> idList);

}
