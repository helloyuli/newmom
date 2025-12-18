package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.PdmModelSamplingTaskClient;
import com.cnatii.mom.common.pdm.client.PdmModelSamplingTaskProocessClient;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskViewDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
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
public class PdmModelSamplingTaskClientFallback implements PdmModelSamplingTaskClient {


    @Override
    public List<ModelSamplingTaskViewDto> queryList(ModelSamplingTaskQueryDto modelSamplingTaskQueryDto) {
        return new ArrayList<>();
    }

    @Override
    public Boolean batchDelete(List<String> idList) {
        return false;
    }

    @Override
    public Boolean updateBatchById(List<ModelSamplingTaskModifyDto> modelSamplingTaskModifyDtos) {
        return false;
    }

    @Override
    public Boolean modelAddSyncTaskBatchAdd(ModelSamplingTaskAddDto taskAddDto) {
        return false;
    }

    @Override
    public Boolean preJobConfirmSyncTaskBatchAdd(List<ModelSamplingTaskAddDto> taskAddDtoList) {
        return false;
    }


    @Override
    public Boolean modelUpdateSyncTaskBatch(ModelSamplingTaskModifyDto modifyDto) {
        return false;
    }
}
