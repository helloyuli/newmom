package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.PdmModelSamplingTaskProocessClient;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskProocessModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskProocessViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式打样任务流程配置表
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
@Component
public class PdmModelSamplingTaskProocessClientFallback implements PdmModelSamplingTaskProocessClient {

    @Override
    public void syncTaskProocess(String dataProocessConfigId) {
        throw new RuntimeException();
    }

    @Override
    public List<ModelSamplingTaskProocessViewDto> queryList(ModelSamplingTaskProocessQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean batchUpdate(List<ModelSamplingTaskProocessModifyDto> modelSamplingTaskProocessModifyDtoList) {
        throw new RuntimeException();
    }
}
