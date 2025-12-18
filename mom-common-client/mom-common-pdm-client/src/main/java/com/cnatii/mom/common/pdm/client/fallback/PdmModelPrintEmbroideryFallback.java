package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.PdmModelPrintEmbroideryClient;
import com.cnatii.mom.common.pdm.dto.add.ModelPrintEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPrintEmbroideryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPrintEmbroideryViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式 印绣花
 * </p>
 *
 * @author hcy
 * @since 2024-06-29
 */
@Component
public class PdmModelPrintEmbroideryFallback implements PdmModelPrintEmbroideryClient {

    @Override
    public List<ModelPrintEmbroideryViewDto> queryList(ModelPrintEmbroideryQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean batchAdd(List<ModelPrintEmbroideryAddDto> addModelPrintEmbroideryDtoList) {
        throw new RuntimeException();
    }
}
