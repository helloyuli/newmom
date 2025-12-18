package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.client.ModelAnalysisProcessClient;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisAddDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessSimpleQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 款式工序法分析工序表
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Component
public class ModelAnalysisProcessClientFallback implements ModelAnalysisProcessClient {

    @Override
    public List<ModelAnalysisProcessViewDto> queryList(List<String> modelIdList) {
        throw new ServiceException();
    }

    @Override
    public List<ModelAnalysisProcessViewDto> queryListDto(ModelAnalysisProcessQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 查询款式工序的列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelAnalysisProcessViewDto}>
     */
    @Override
    public List<ModelAnalysisProcessViewDto> queryProcessList(ModelAnalysisProcessQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<ModelAnalysisProcessViewDto> queryModel(ModelAnalysisQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 人机排位同步工序
     *
     * @param addDto 添加dto
     */
    @Override
    public void rankSyncProcess(ModelAnalysisAddDto addDto) {
        throw new RuntimeException();
    }

    /**
     * 简单查询对应阶段工序列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisProcessViewDto }>
     */
    @Override
    public List<ModelAnalysisProcessViewDto> querySimpleList(ModelAnalysisProcessSimpleQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<ModelAnalysisProcessViewDto> queryAudited(ModelAnalysisProcessQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Map<String, BigDecimal> queryProcessWages(ModelAnalysisProcessQueryDto queryDto) {
        throw new RuntimeException();
    }
}
