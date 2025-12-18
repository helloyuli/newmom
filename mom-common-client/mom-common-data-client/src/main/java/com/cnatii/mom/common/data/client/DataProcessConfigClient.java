package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataProcessConfigClientFallback;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.ProcessConfigViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 流程配置表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/data_process_config", contextId = "DataProcessConfigClient", fallback = DataProcessConfigClientFallback.class)
public interface DataProcessConfigClient {

    @PostMapping("/queryList")
    List<ProcessConfigViewDto> queryList(@RequestBody ProcessConfigQueryDto queryDto);
}
