package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.PdmModelBarCodeClientFallback;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailBarcodeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDetailBarcodeViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


/**
 * 类名称：PdmModelDetailBarCodeClient
 * <p>
 * 描述：pdm 款式条码明细
 * 创建人: lifuhao
 * 创建时间: 2024/09/23 10:51:43
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_model_detail_barcode", contextId = "PdmModelDetailBarCodeClient", fallback = PdmModelBarCodeClientFallback.class)
public interface PdmModelDetailBarCodeClient {

    @PostMapping("/queryList")
    List<ModelDetailBarcodeViewDto> queryList(@RequestBody ModelDetailBarcodeQueryDto queryModelDetailBarcodeDto);

    @PostMapping("/batchDelete")
    Boolean batchDelete(@RequestBody List<String> idList);
}
