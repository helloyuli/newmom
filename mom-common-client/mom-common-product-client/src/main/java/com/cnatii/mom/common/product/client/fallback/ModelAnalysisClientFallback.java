package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ModelAnalysisClient;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式工序法分析表
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Component
public class ModelAnalysisClientFallback implements ModelAnalysisClient {

    /**
     * 通过条件查询指定对象
     *
     * @param queryDto 查询dto
     * @return {@link ModelAnalysisViewDto }
     */
    @Override
    public ModelAnalysisViewDto queryModel(ModelAnalysisQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * @param queryDto
     * @return
     */
    @Override
    public List<ModelAnalysisViewDto> queryList(ModelAnalysisQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 修改工序编排的是否存在人机的状态字段
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void modifyExistRankFlag(ModelAnalysisModifyDto modifyDto) {
        throw new RuntimeException();
    }

    /**
     * 批量初始化工价创建任务
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void batchInitExamine(ModelAnalysisModifyDto modifyDto) {
        throw new RuntimeException();
    }

    /**
     * 批量初始化工价创建任务(按照款对货号的概念)
     *
     * @param modifyDtoList 修改数据
     */
    @Override
    public void batchArticleNoInitExamine(List<ModelAnalysisModifyDto> modifyDtoList) {
        throw new RuntimeException();
    }

    /**
     * 批量修改状态
     *
     * @param analysisModifyDtos 修改数据
     */
    @Override
    public void updateBatchStatus(List<ModelAnalysisModifyDto> analysisModifyDtos) {
        throw new RuntimeException();
    }

    @Override
    public void modifyAnalysisFlag(ModelAnalysisModifyDto modifyDto) {
        throw new RuntimeException();
    }
}
