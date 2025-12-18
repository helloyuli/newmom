package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelAnalysisArticleWorkshopStatus;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleWorkshopStatusAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisArticleWorkshopStatusModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleWorkshopStatusQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleWorkshopStatusViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工价创建货号工段状态表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-03
 */
public interface ModelAnalysisArticleWorkshopStatusBiz extends IService<ModelAnalysisArticleWorkshopStatus> {

    /**
     * 新增工价创建货号工段状态表信息
     *
     * @param addModelAnalysisArticleWorkshopStatusDto 新增工价创建货号工段状态表信息
     * @return 新增工价创建货号工段状态表信息
     */
    Boolean add(ModelAnalysisArticleWorkshopStatusAddDto addModelAnalysisArticleWorkshopStatusDto);


    /**
     * 批量新增工价创建货号工段状态表信息
     *
     * @param addModelAnalysisArticleWorkshopStatusDtoList 批量新增工价创建货号工段状态表信息
     * @return 批量新增工价创建货号工段状态表信息
     */
    Boolean batchAdd(List<ModelAnalysisArticleWorkshopStatusAddDto> addModelAnalysisArticleWorkshopStatusDtoList);


    /**
     * 更新工价创建货号工段状态表信息
     *
     * @param modifyModelAnalysisArticleWorkshopStatusDto 更新工价创建货号工段状态表信息
     * @return 更新工价创建货号工段状态表信息
     */
    Boolean update(ModelAnalysisArticleWorkshopStatusModifyDto modifyModelAnalysisArticleWorkshopStatusDto);


    /**
     * 删除工价创建货号工段状态表信息
     *
     * @param id 工价创建货号工段状态表Id
     * @return 删除工价创建货号工段状态表信息
     */
    Boolean delete(String id);


    /**
     * 根据工价创建货号工段状态表ID查询工价创建货号工段状态表信息
     *
     * @param id 工价创建货号工段状态表ID
     * @return 根据工价创建货号工段状态表ID查询工价创建货号工段状态表信息
     */
    ModelAnalysisArticleWorkshopStatus queryById(String id);


    /**
     * 根据条件查询工价创建货号工段状态表 信息
     *
     * @param queryModelAnalysisArticleWorkshopStatusDto 查询工价创建货号工段状态表dto
     * @return 工价创建货号工段状态表 信息
     */
    ModelAnalysisArticleWorkshopStatus queryByModel(ModelAnalysisArticleWorkshopStatusQueryDto queryModelAnalysisArticleWorkshopStatusDto);


    /**
     * 查询工价创建货号工段状态表列表（不分页）
     *
     * @param queryModelAnalysisArticleWorkshopStatusDto 查询工价创建货号工段状态表dto
     * @return 工价创建货号工段状态表列表
     */
    List<ModelAnalysisArticleWorkshopStatus> queryList(ModelAnalysisArticleWorkshopStatusQueryDto queryModelAnalysisArticleWorkshopStatusDto);


    /**
     * 分页查询工价创建货号工段状态表列表
     *
     * @param queryModelAnalysisArticleWorkshopStatusDto 查询工价创建货号工段状态表dto
     * @return 工价创建货号工段状态表列表
     */
    PageInfo<ModelAnalysisArticleWorkshopStatusViewDto> queryModelAnalysisArticleWorkshopStatusPage(ModelAnalysisArticleWorkshopStatusQueryDto queryModelAnalysisArticleWorkshopStatusDto);

}
