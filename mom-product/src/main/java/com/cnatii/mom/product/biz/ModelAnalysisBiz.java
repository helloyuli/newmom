package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelAnalysis;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式工序法分析表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
public interface ModelAnalysisBiz extends IService<ModelAnalysis> {

    /**
     * 新增款式工序法分析表信息
     *
     * @param addModelAnalysisDto 新增款式工序法分析表信息
     * @return 新增款式工序法分析表信息
     */
    ModelAnalysis add(ModelAnalysisAddDto addModelAnalysisDto);


    /**
     * 批量新增款式工序法分析表信息
     *
     * @param addModelAnalysisDtoList 批量新增款式工序法分析表信息
     * @return 批量新增款式工序法分析表信息
     */
    Boolean batchAdd(List<ModelAnalysisAddDto> addModelAnalysisDtoList);


    /**
     * 更新款式工序法分析表信息
     *
     * @param modifyModelAnalysisDto 更新款式工序法分析表信息
     * @return 更新款式工序法分析表信息
     */
    Boolean update(ModelAnalysisModifyDto modifyModelAnalysisDto);


    /**
     * 删除款式工序法分析表信息
     *
     * @param id 款式工序法分析表Id
     * @return 删除款式工序法分析表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式工序法分析表ID查询款式工序法分析表信息
     *
     * @param id 款式工序法分析表ID
     * @return 根据款式工序法分析表ID查询款式工序法分析表信息
     */
    ModelAnalysis queryById(String id);


    /**
     * 根据条件查询款式工序法分析表 信息
     *
     * @param queryModelAnalysisDto 查询款式工序法分析表dto
     * @return 款式工序法分析表 信息
     */
    ModelAnalysis queryByModel(ModelAnalysisQueryDto queryModelAnalysisDto);


    /**
     * 查询款式工序法分析表列表（不分页）
     *
     * @param queryModelAnalysisDto 查询款式工序法分析表dto
     * @return 款式工序法分析表列表
     */
    List<ModelAnalysis> queryList(ModelAnalysisQueryDto queryModelAnalysisDto);


    /**
     * 分页查询款式工序法分析表列表
     *
     * @param queryModelAnalysisDto 查询款式工序法分析表dto
     * @return 款式工序法分析表列表
     */
    PageInfo<ModelAnalysisViewDto> queryModelAnalysisPage(ModelAnalysisQueryDto queryModelAnalysisDto);


    /**
     * 查询货号维度的款式工序分析数据
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelAnalysisViewDto}>
     */
    PageInfo<ModelAnalysisViewDto> queryArticleList(ModelAnalysisQueryDto queryDto);


    /**
     * 工价创建分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ModelAnalysisViewDto }>
     */
    PageInfo<ModelAnalysisViewDto> queryPriceCreatePage(ModelAnalysisQueryDto queryDto);

    /**
     * 批次工价创建分页查询
     *
     * @param queryModelAnalysisDto 批次工价创建分页查询dto
     * @return {@link PageInfo }<{@link ModelAnalysisViewDto }>
     */
    PageInfo<ModelAnalysisViewDto> queryCropPriceCreatePage(ModelAnalysisQueryDto queryModelAnalysisDto);

    /**
     *  查询版本货号维度的款式工序分析数据
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ModelAnalysisViewDto }>
     */
    PageInfo<ModelAnalysisViewDto> queryVersionArticleList(ModelAnalysisQueryDto queryDto);
}
