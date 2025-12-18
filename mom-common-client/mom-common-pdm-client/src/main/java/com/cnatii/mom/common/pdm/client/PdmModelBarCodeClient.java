package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.PdmModelBarCodeClientFallback;
import com.cnatii.mom.common.pdm.dto.query.ModelBarcodeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelBarcodeViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


/**
 * 类名称：PdmModelBarCodeClient
 * <p>
 * 描述：pdm 款条码表
 * 创建人: lifuhao
 * 创建时间: 2024/09/23 10:51:43
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_model_barcode", contextId = "PdmModelBarCodeClient", fallback = PdmModelBarCodeClientFallback.class)
public interface PdmModelBarCodeClient {

    @PostMapping("/queryList")
    List<ModelBarcodeViewDto> queryList(@RequestBody ModelBarcodeQueryDto queryModelBarcodeDto);

    @PostMapping("/batchDelete")
    Boolean batchDelete(@RequestBody List<String> idList);
}
