package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.PdmModelNodeExplainClient;
import com.cnatii.mom.common.pdm.dto.add.ModelNodeExplainAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelNodeExplainQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelNodeExplainViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式设计说明
 * </p>
 *
 * @author hcy
 * @since 2024-06-29
 */
@Component
public class PdmModelNodeExplainFallback implements PdmModelNodeExplainClient {

    @Override
    public List<ModelNodeExplainViewDto> queryList(ModelNodeExplainQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean batchAdd(List<ModelNodeExplainAddDto> addModelNodeExplainDtoList) {
        throw new RuntimeException();
    }
}
