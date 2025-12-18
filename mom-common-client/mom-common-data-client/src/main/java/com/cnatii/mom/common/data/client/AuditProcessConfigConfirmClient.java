package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.AuditProcessConfigConfirmClientFallback;
import com.cnatii.mom.common.data.dto.add.AuditProcessConfigConfirmAddDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigConfirmQueryDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigConfirmViewDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 审核流程配置确认表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/data_audit_process_config_confirm", contextId = "AuditProcessConfigConfirmClient", fallback = AuditProcessConfigConfirmClientFallback.class)
public interface AuditProcessConfigConfirmClient {

    @PostMapping("/queryList")
    List<AuditProcessConfigConfirmViewDto> queryList(@RequestBody AuditProcessConfigConfirmQueryDto queryDto);

    @PostMapping("/saveGetNextStep")
    String saveGetNextStep(@RequestBody AuditProcessConfigConfirmAddDto addDto);

    @PostMapping("/queryAuditProcessList")
    String queryAuditProcessList(@RequestBody AuditProcessConfigConfirmQueryDto queryDto);


    /**
     * 保存并获取下一步处理人
     *
     * @param addDto 新增dto
     * @return {@link AuditProcessConfigConfirmViewDto }
     */
    @PostMapping("/saveGetNexProcessNodes")
    AuditProcessConfigConfirmViewDto saveGetNexProcessNodes(@RequestBody AuditProcessConfigConfirmAddDto addDto);


    /**
     *  删除流程
     *
     * @param id  id
     */
    @DeleteMapping("/deleteProcess{id}")
    void deleteProcess(@PathVariable("id") String id);
}
