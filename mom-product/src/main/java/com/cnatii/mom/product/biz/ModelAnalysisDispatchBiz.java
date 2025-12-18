package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelAnalysisDispatch;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工序派工货号表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
public interface ModelAnalysisDispatchBiz extends IService<ModelAnalysisDispatch> {

    /**
     * 新增工序派工货号表信息
     *
     * @param addModelAnalysisDispatchDto 新增工序派工货号表信息
     * @return 新增工序派工货号表信息
     */
    Boolean add(ModelAnalysisDispatchAddDto addModelAnalysisDispatchDto);


    /**
     * 批量新增工序派工货号表信息
     *
     * @param addModelAnalysisDispatchDtoList 批量新增工序派工货号表信息
     * @return 批量新增工序派工货号表信息
     */
    Boolean batchAdd(List<ModelAnalysisDispatchAddDto> addModelAnalysisDispatchDtoList);


    /**
     * 更新工序派工货号表信息
     *
     * @param modifyModelAnalysisDispatchDto 更新工序派工货号表信息
     * @return 更新工序派工货号表信息
     */
    Boolean update(ModelAnalysisDispatchModifyDto modifyModelAnalysisDispatchDto);


    /**
     * 删除工序派工货号表信息
     *
     * @param id 工序派工货号表Id
     * @return 删除工序派工货号表信息
     */
    Boolean delete(String id);


    /**
     * 根据工序派工货号表ID查询工序派工货号表信息
     *
     * @param id 工序派工货号表ID
     * @return 根据工序派工货号表ID查询工序派工货号表信息
     */
    ModelAnalysisDispatch queryById(String id);


    /**
     * 根据条件查询工序派工货号表 信息
     *
     * @param queryModelAnalysisDispatchDto 查询工序派工货号表dto
     * @return 工序派工货号表 信息
     */
    ModelAnalysisDispatch queryByModel(ModelAnalysisDispatchQueryDto queryModelAnalysisDispatchDto);


    /**
     * 查询工序派工货号表列表（不分页）
     *
     * @param queryModelAnalysisDispatchDto 查询工序派工货号表dto
     * @return 工序派工货号表列表
     */
    List<ModelAnalysisDispatch> queryList(ModelAnalysisDispatchQueryDto queryModelAnalysisDispatchDto);


    /**
     * 分页查询工序派工货号表列表
     *
     * @param queryModelAnalysisDispatchDto 查询工序派工货号表dto
     * @return 工序派工货号表列表
     */
    PageInfo<ModelAnalysisDispatchViewDto> queryModelAnalysisDispatchPage(ModelAnalysisDispatchQueryDto queryModelAnalysisDispatchDto);

}
