package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.AuditProcessConfigClientFallback;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 审核流程配置表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-15
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/data_audit_process_config", contextId = "AuditProcessConfigClient", fallback = AuditProcessConfigClientFallback.class)
public interface AuditProcessConfigClient {

    @PostMapping("/queryAuditProcessConfigList")
    public List<AuditProcessConfigViewDto> queryAuditProcessConfigList(@RequestBody AuditProcessConfigQueryDto queryAuditProcessConfigDto);

    @PostMapping(value = "/queryGetFirstStep")
    AuditProcessConfigViewDto queryGetFirstStep(@RequestBody AuditProcessConfigQueryDto queryDto);
}
