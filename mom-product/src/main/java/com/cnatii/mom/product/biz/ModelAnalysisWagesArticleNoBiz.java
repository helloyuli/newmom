package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelAnalysisWagesArticleNo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisWagesArticleNoAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisWagesArticleNoModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisWagesArticleNoQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisWagesArticleNoViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工序工价提交货号记录表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-19
 */
public interface ModelAnalysisWagesArticleNoBiz extends IService<ModelAnalysisWagesArticleNo> {

    /**
     * 新增工序工价提交货号记录表信息
     *
     * @param addModelAnalysisWagesArticleNoDto 新增工序工价提交货号记录表信息
     * @return 新增工序工价提交货号记录表信息
     */
    Boolean add(ModelAnalysisWagesArticleNoAddDto addModelAnalysisWagesArticleNoDto);


    /**
     * 批量新增工序工价提交货号记录表信息
     *
     * @param addModelAnalysisWagesArticleNoDtoList 批量新增工序工价提交货号记录表信息
     * @return 批量新增工序工价提交货号记录表信息
     */
    Boolean batchAdd(List<ModelAnalysisWagesArticleNoAddDto> addModelAnalysisWagesArticleNoDtoList);


    /**
     * 更新工序工价提交货号记录表信息
     *
     * @param modifyModelAnalysisWagesArticleNoDto 更新工序工价提交货号记录表信息
     * @return 更新工序工价提交货号记录表信息
     */
    Boolean update(ModelAnalysisWagesArticleNoModifyDto modifyModelAnalysisWagesArticleNoDto);


    /**
     * 删除工序工价提交货号记录表信息
     *
     * @param id 工序工价提交货号记录表Id
     * @return 删除工序工价提交货号记录表信息
     */
    Boolean delete(String id);


    /**
     * 根据工序工价提交货号记录表ID查询工序工价提交货号记录表信息
     *
     * @param id 工序工价提交货号记录表ID
     * @return 根据工序工价提交货号记录表ID查询工序工价提交货号记录表信息
     */
    ModelAnalysisWagesArticleNo queryById(String id);


    /**
     * 根据条件查询工序工价提交货号记录表 信息
     *
     * @param queryModelAnalysisWagesArticleNoDto 查询工序工价提交货号记录表dto
     * @return 工序工价提交货号记录表 信息
     */
    ModelAnalysisWagesArticleNo queryByModel(ModelAnalysisWagesArticleNoQueryDto queryModelAnalysisWagesArticleNoDto);


    /**
     * 查询工序工价提交货号记录表列表（不分页）
     *
     * @param queryModelAnalysisWagesArticleNoDto 查询工序工价提交货号记录表dto
     * @return 工序工价提交货号记录表列表
     */
    List<ModelAnalysisWagesArticleNo> queryList(ModelAnalysisWagesArticleNoQueryDto queryModelAnalysisWagesArticleNoDto);


    /**
     * 分页查询工序工价提交货号记录表列表
     *
     * @param queryModelAnalysisWagesArticleNoDto 查询工序工价提交货号记录表dto
     * @return 工序工价提交货号记录表列表
     */
    PageInfo<ModelAnalysisWagesArticleNoViewDto> queryModelAnalysisWagesArticleNoPage(ModelAnalysisWagesArticleNoQueryDto queryModelAnalysisWagesArticleNoDto);

}
