package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.PdmModelPlushFillingDetailClient;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushFillingDetailAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushFillingDetailViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式 充绒明细
 * </p>
 *
 * @author hcy
 * @since 2024-06-29
 */
@Component
public class PdmModelPlushFillingDetailFallback implements PdmModelPlushFillingDetailClient {

    @Override
    public List<ModelPlushFillingDetailViewDto> queryList(ModelPlushFillingDetailQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean batchAdd(List<ModelPlushFillingDetailAddDto> addModelPlushFillingDetailDtoList) {
        throw new RuntimeException();
    }
}
