package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.PdmModelPlushFillingClient;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushFillingAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushFillingViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式 充绒
 * </p>
 *
 * @author hcy
 * @since 2024-06-29
 */
@Component
public class PdmModelPlushFillingFallback implements PdmModelPlushFillingClient {

    @Override
    public List<ModelPlushFillingViewDto> queryList(ModelPlushFillingQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean batchAdd(List<ModelPlushFillingAddDto> addModelPlushFillingDtoList) {
        throw new RuntimeException();
    }
}
