package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.PdmModelDetailBarCodeClient;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailBarcodeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDetailBarcodeViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 款式条码明细
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
@Component
public class PdmModelDetailBarCodeClientFallback implements PdmModelDetailBarCodeClient {

    @Override
    public List<ModelDetailBarcodeViewDto> queryList(ModelDetailBarcodeQueryDto queryModelDetailBarcodeDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean batchDelete(List<String> idList) {
        throw new RuntimeException();
    }
}
