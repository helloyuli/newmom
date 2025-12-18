package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.AuditProcessAppointClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 审核流程配置指定表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-24
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/data_audit_process_appoint", contextId = "AuditProcessAppointClient", fallback = AuditProcessAppointClientFallback.class)
public interface AuditProcessAppointClient {

}
