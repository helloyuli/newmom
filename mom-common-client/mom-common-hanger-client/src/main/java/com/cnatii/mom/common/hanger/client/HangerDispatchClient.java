package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.HangerDispatchClientFallback;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 派工日志表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_dispatch", contextId = "HangerDispatchClient", fallback = HangerDispatchClientFallback.class)
public interface HangerDispatchClient {

    /**
     * 查询派工记录
     */
    @PostMapping("/queryList")
    List<DispatchViewDto> queryList(@RequestBody DispatchQueryDto queryDto);


}
