package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelAnalysisArticleStatus;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleStatusAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisArticleStatusModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleStatusQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleStatusViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工价创建货号状态表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-06-11
 */
public interface ModelAnalysisArticleStatusBiz extends IService<ModelAnalysisArticleStatus> {

    /**
     * 新增工价创建货号状态表信息
     *
     * @param addModelAnalysisArticleStatusDto 新增工价创建货号状态表信息
     * @return 新增工价创建货号状态表信息
     */
    Boolean add(ModelAnalysisArticleStatusAddDto addModelAnalysisArticleStatusDto);


    /**
     * 批量新增工价创建货号状态表信息
     *
     * @param addModelAnalysisArticleStatusDtoList 批量新增工价创建货号状态表信息
     * @return 批量新增工价创建货号状态表信息
     */
    Boolean batchAdd(List<ModelAnalysisArticleStatusAddDto> addModelAnalysisArticleStatusDtoList);


    /**
     * 更新工价创建货号状态表信息
     *
     * @param modifyModelAnalysisArticleStatusDto 更新工价创建货号状态表信息
     * @return 更新工价创建货号状态表信息
     */
    Boolean update(ModelAnalysisArticleStatusModifyDto modifyModelAnalysisArticleStatusDto);


    /**
     * 删除工价创建货号状态表信息
     *
     * @param id 工价创建货号状态表Id
     * @return 删除工价创建货号状态表信息
     */
    Boolean delete(String id);


    /**
     * 根据工价创建货号状态表ID查询工价创建货号状态表信息
     *
     * @param id 工价创建货号状态表ID
     * @return 根据工价创建货号状态表ID查询工价创建货号状态表信息
     */
    ModelAnalysisArticleStatus queryById(String id);


    /**
     * 根据条件查询工价创建货号状态表 信息
     *
     * @param queryModelAnalysisArticleStatusDto 查询工价创建货号状态表dto
     * @return 工价创建货号状态表 信息
     */
    ModelAnalysisArticleStatus queryByModel(ModelAnalysisArticleStatusQueryDto queryModelAnalysisArticleStatusDto);


    /**
     * 查询工价创建货号状态表列表（不分页）
     *
     * @param queryModelAnalysisArticleStatusDto 查询工价创建货号状态表dto
     * @return 工价创建货号状态表列表
     */
    List<ModelAnalysisArticleStatus> queryList(ModelAnalysisArticleStatusQueryDto queryModelAnalysisArticleStatusDto);


    /**
     * 分页查询工价创建货号状态表列表
     *
     * @param queryModelAnalysisArticleStatusDto 查询工价创建货号状态表dto
     * @return 工价创建货号状态表列表
     */
    PageInfo<ModelAnalysisArticleStatusViewDto> queryModelAnalysisArticleStatusPage(ModelAnalysisArticleStatusQueryDto queryModelAnalysisArticleStatusDto);

    /**
     * 查询各个货号工价的列表
     *
     * @param queryModelAnalysisArticleStatusDto 查询模型分析文章状态dto
     * @return {@link List }<{@link ModelAnalysisArticleStatusViewDto }>
     */
    List<ModelAnalysisArticleStatusViewDto> queryArticleWagesList(ModelAnalysisArticleStatusQueryDto queryModelAnalysisArticleStatusDto);

}
