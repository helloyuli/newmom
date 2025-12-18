package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PreJobClientFallback;
import com.cnatii.mom.common.product.dto.modify.PreJobModifyDto;
import com.cnatii.mom.common.product.dto.query.PreJobQueryDto;
import com.cnatii.mom.common.product.dto.view.PreJobViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 产前任务 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_pre_job", contextId = "PreJobClient", fallback = PreJobClientFallback.class)
public interface PreJobClient {

    @PostMapping("/queryList")
    List<PreJobViewDto> queryList(@RequestBody PreJobQueryDto queryDto);

    @PostMapping("/updatePreJobStatus")
    Boolean updatePreJobStatus(@RequestBody PreJobModifyDto modifyDto);
}
