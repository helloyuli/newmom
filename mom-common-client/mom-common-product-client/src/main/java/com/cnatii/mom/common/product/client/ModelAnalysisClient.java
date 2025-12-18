package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelAnalysisClientFallback;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 款式工序法分析表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_analysis", contextId = "ModelAnalysisClient", fallback = ModelAnalysisClientFallback.class)
public interface ModelAnalysisClient {

    /**
     * 通过条件查询指定对象
     *
     * @param queryDto 查询dto
     * @return {@link ModelAnalysisViewDto }
     */
    @PostMapping("/queryModel")
    ModelAnalysisViewDto queryModel(@RequestBody ModelAnalysisQueryDto queryDto);

    /**
     * 查询列表
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryList")
    List<ModelAnalysisViewDto> queryList(@RequestBody ModelAnalysisQueryDto queryDto);

    /**
     * 修改工序编排的是否存在人机的状态字段
     *
     * @param modifyDto 修改数据
     */
    @PostMapping("/modifyExistRankFlag")
    void modifyExistRankFlag(@RequestBody ModelAnalysisModifyDto modifyDto);

    /**
     * 批量初始化工价创建任务
     *
     * @param modifyDto 修改数据
     */
    @PostMapping("/batchInitExamine")
    void batchInitExamine(@RequestBody ModelAnalysisModifyDto modifyDto);

    /**
     * 批量初始化工价创建任务(按照款对货号的概念)
     *
     * @param modifyDtoList 修改数据
     */
    @PostMapping("/batchArticleNoInitExamine")
    void batchArticleNoInitExamine(@RequestBody List<ModelAnalysisModifyDto> modifyDtoList);

    /**
     * 批量修改状态
     *
     * @param analysisModifyDtos
     */
    @PostMapping("/updateBatchStatus")
    void updateBatchStatus(@RequestBody List<ModelAnalysisModifyDto> analysisModifyDtos);


    /**
     * 修改工序分析标识
     *
     * @param modifyDto 修改dto
     */
    @PostMapping("/modifyAnalysisFlag")
    void modifyAnalysisFlag(@RequestBody ModelAnalysisModifyDto modifyDto);
}
