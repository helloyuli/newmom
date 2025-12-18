package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.QualityReceiptClientFallback;
import com.cnatii.mom.common.wms.dto.query.QualityReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.QualityReceiptViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * WMS检验单 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_quality_receipt", contextId = "QualityReceiptClient", fallback = QualityReceiptClientFallback.class)
public interface QualityReceiptClient {

    @PostMapping("/queryList")
    List<QualityReceiptViewDto> queryList(@RequestBody QualityReceiptQueryDto queryDto);

}
