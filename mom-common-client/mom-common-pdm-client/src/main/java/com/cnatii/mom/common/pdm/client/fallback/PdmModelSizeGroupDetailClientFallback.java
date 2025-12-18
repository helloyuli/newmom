package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.PdmModelSizeGroupDetailClient;
import com.cnatii.mom.common.pdm.dto.add.ModelSizeGroupDetailAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupDetailViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式细码表
 * </p>
 *
 * @author lfh
 * @since 2024-06-29
 */
@Component
public class PdmModelSizeGroupDetailClientFallback implements PdmModelSizeGroupDetailClient {

    @Override
    public List<ModelSizeGroupDetailViewDto> queryList(ModelSizeGroupDetailQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean batchAdd(List<ModelSizeGroupDetailAddDto> addModelSizeGroupDetailDtoList) {
        throw new RuntimeException();
    }

    @Override
    public Boolean batchDelete(List<String> idList) {
        return false;
    }
}
