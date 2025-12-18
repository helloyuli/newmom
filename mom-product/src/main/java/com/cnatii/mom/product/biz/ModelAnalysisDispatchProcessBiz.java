package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelAnalysisDispatchProcess;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchProcessModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchProcessQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchProcessViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工序派工工序表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
public interface ModelAnalysisDispatchProcessBiz extends IService<ModelAnalysisDispatchProcess> {

    /**
     * 新增工序派工工序表信息
     *
     * @param addModelAnalysisDispatchProcessDto 新增工序派工工序表信息
     * @return 新增工序派工工序表信息
     */
    Boolean add(ModelAnalysisDispatchProcessAddDto addModelAnalysisDispatchProcessDto);


    /**
     * 批量新增工序派工工序表信息
     *
     * @param addModelAnalysisDispatchProcessDtoList 批量新增工序派工工序表信息
     * @return 批量新增工序派工工序表信息
     */
    Boolean batchAdd(List<ModelAnalysisDispatchProcessAddDto> addModelAnalysisDispatchProcessDtoList);


    /**
     * 更新工序派工工序表信息
     *
     * @param modifyModelAnalysisDispatchProcessDto 更新工序派工工序表信息
     * @return 更新工序派工工序表信息
     */
    Boolean update(ModelAnalysisDispatchProcessModifyDto modifyModelAnalysisDispatchProcessDto);


    /**
     * 删除工序派工工序表信息
     *
     * @param id 工序派工工序表Id
     * @return 删除工序派工工序表信息
     */
    Boolean delete(String id);


    /**
     * 根据工序派工工序表ID查询工序派工工序表信息
     *
     * @param id 工序派工工序表ID
     * @return 根据工序派工工序表ID查询工序派工工序表信息
     */
    ModelAnalysisDispatchProcess queryById(String id);


    /**
     * 根据条件查询工序派工工序表 信息
     *
     * @param queryModelAnalysisDispatchProcessDto 查询工序派工工序表dto
     * @return 工序派工工序表 信息
     */
    ModelAnalysisDispatchProcess queryByModel(ModelAnalysisDispatchProcessQueryDto queryModelAnalysisDispatchProcessDto);


    /**
     * 查询工序派工工序表列表（不分页）
     *
     * @param queryModelAnalysisDispatchProcessDto 查询工序派工工序表dto
     * @return 工序派工工序表列表
     */
    List<ModelAnalysisDispatchProcess> queryList(ModelAnalysisDispatchProcessQueryDto queryModelAnalysisDispatchProcessDto);


    /**
     * 分页查询工序派工工序表列表
     *
     * @param queryModelAnalysisDispatchProcessDto 查询工序派工工序表dto
     * @return 工序派工工序表列表
     */
    PageInfo<ModelAnalysisDispatchProcessViewDto> queryModelAnalysisDispatchProcessPage(ModelAnalysisDispatchProcessQueryDto queryModelAnalysisDispatchProcessDto);

}
