package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.client.PdmModelSizeGroupClient;
import com.cnatii.mom.common.pdm.dto.add.ModelSizeGroupAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式细码表
 * </p>
 *
 * @author hcy
 * @since 2024-06-29
 */
@Component
public class PdmModelSizeGroupClientFallback implements PdmModelSizeGroupClient {
    @Override
    public RestResult<Object> queryDetailByModelIdAndSize(String param) {
        return null;
    }

    @Override
    public List<ModelSizeGroupViewDto> queryList(ModelSizeGroupQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean batchAdd(List<ModelSizeGroupAddDto> addModelSizeGroupDtoList) {
        throw new RuntimeException();
    }

    @Override
    public Boolean batchDelete(List<String> idList) {
        return false;
    }
}
