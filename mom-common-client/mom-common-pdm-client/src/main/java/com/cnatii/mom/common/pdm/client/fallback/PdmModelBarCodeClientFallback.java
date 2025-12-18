package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.PdmModelBarCodeClient;
import com.cnatii.mom.common.pdm.dto.query.ModelBarcodeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelBarcodeViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式条码
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
@Component
public class PdmModelBarCodeClientFallback implements PdmModelBarCodeClient {


    @Override
    public List<ModelBarcodeViewDto> queryList(ModelBarcodeQueryDto queryModelBarcodeDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean batchDelete(List<String> idList) {
        throw new RuntimeException();
    }
}
