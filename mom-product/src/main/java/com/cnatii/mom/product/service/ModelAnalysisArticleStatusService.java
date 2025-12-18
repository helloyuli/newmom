package com.cnatii.mom.product.service;


import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleStatusAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisArticleStatusModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleStatusQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;

/**
 * <p>
 * 工价创建货号状态表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-06-11
 */
public interface ModelAnalysisArticleStatusService {

    /**
     * 修复历史数据
     */
    Boolean fixHistoryData();

    Boolean update(ModelAnalysisArticleStatusModifyDto modifyDto);


    /**
     * 批量确认
     *
     * @param addDto 添加dto
     */
    void batchConfirm(ModelAnalysisArticleStatusAddDto addDto);


    /**
     * 提交审计
     *
     * @param addDto 添加dto
     */
    void submitAudit(ModelAnalysisArticleStatusAddDto addDto);

    /**
     * 批量提交确认
     *
     * @param addDto 添加dto
     */
    void batchSubmitConfirm(ModelAnalysisArticleStatusAddDto addDto);


    /**
     * 提交确认
     *
     * @param addDto 添加dto
     */
    void submitConfirm(ModelAnalysisArticleStatusAddDto addDto);

    /**
     * 批量审核
     *
     * @param addDto 添加dto
     */
    void batchAudit(ModelAnalysisArticleStatusAddDto addDto);


    /**
     * 工序备注通知
     *
     * @param queryDto 查询dto
     */
    void noticeMemoProcess(ModelAnalysisProcessQueryDto queryDto);


    /**
     * 工价创建反审核
     *
     * @param addDto 添加dto
     */
    void counterAudit(ModelAnalysisArticleStatusAddDto addDto);

    /**
     *  同安-工价创建提交确认
     *
     * @param addDto 新增dto
     */
    void taSubmitConfirm(ModelAnalysisArticleStatusAddDto addDto);

    /**
     * 同安-工价创建提交审核
     *
     * @param addDto 新增dto
     */
    void taSubmitAudit(ModelAnalysisArticleStatusAddDto addDto);

    /**
     *  同安-工价创建审核进度
     *
     * @param articleStatusId 工价创建状态表主键
     * @return {@link Object }
     */
    Object taReviewProgress(String articleStatusId);

    /**
     * 同安-工价创建反审核
     *
     * @param addDto 新增dto
     */
    void taCounterAudit(ModelAnalysisArticleStatusAddDto addDto);

    /**
     *  工序备注通知（版本）
     *
     * @param queryDto 查询dto
     */
    void noticeMemoVersionProcess(ModelAnalysisProcessQueryDto queryDto);
}
