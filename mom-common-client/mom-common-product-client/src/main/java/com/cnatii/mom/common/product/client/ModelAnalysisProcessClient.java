package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelAnalysisProcessClientFallback;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisAddDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessSimpleQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 款式工序法分析工序表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_analysis_process", contextId = "ModelAnalysisProcessClient", fallback = ModelAnalysisProcessClientFallback.class)
public interface ModelAnalysisProcessClient {
    /**
     * 查询列表
     *
     * @param modelIdList 型号id列表
     * @return {@link List }<{@link ModelAnalysisProcessViewDto }>
     */
    @PostMapping("/queryList")
    List<ModelAnalysisProcessViewDto> queryList(@RequestBody List<String> modelIdList);

    /**
     * 查询列表dto(简单的灵活根据条件查询)
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryListDto")
    List<ModelAnalysisProcessViewDto> queryListDto(@RequestBody ModelAnalysisProcessQueryDto queryDto);

    /**
     * 查询款式工序的列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelAnalysisProcessViewDto}>
     */
    @PostMapping("/queryProcessList")
    List<ModelAnalysisProcessViewDto> queryProcessList(@RequestBody ModelAnalysisProcessQueryDto queryDto);

    /**
     * 查询模型
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisProcessViewDto }>
     */
    @PostMapping("/queryModel")
    List<ModelAnalysisProcessViewDto> queryModel(@RequestBody ModelAnalysisQueryDto queryDto);

    /**
     * 人机排位同步工序
     *
     * @param addDto 添加dto
     */
    @PostMapping("/rankSyncProcess")
    void rankSyncProcess(ModelAnalysisAddDto addDto);

    /**
     * 简单查询对应阶段工序列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisProcessViewDto }>
     */
    @PostMapping("/querySimpleList")
    List<ModelAnalysisProcessViewDto> querySimpleList(@RequestBody ModelAnalysisProcessSimpleQueryDto queryDto);

    @PostMapping("/queryAudited")
    List<ModelAnalysisProcessViewDto> queryAudited(@RequestBody ModelAnalysisProcessQueryDto queryDto);

    /**
     *  查询工序工价
     *
     * @param queryDto 查询dto
     * @return {@link Map }<{@link String }, {@link BigDecimal }>
     */
    @PostMapping("/queryProcessWages")
    Map<String, BigDecimal> queryProcessWages(@RequestBody ModelAnalysisProcessQueryDto queryDto);

}
