package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.HangerLineDeptClientFallback;
import com.cnatii.mom.common.hanger.dto.query.LineDeptQueryDto;
import com.cnatii.mom.common.hanger.dto.view.LineDeptViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


/**
 * <p>
 * 吊挂产线班组详情表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-08-08
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_line_dept", contextId = "HangerLineDeptClient", fallback = HangerLineDeptClientFallback.class)
public interface HangerLineDeptClient {
    @PostMapping("/queryList")
    List<LineDeptViewDto> queryList(@RequestBody LineDeptQueryDto dto);
}
