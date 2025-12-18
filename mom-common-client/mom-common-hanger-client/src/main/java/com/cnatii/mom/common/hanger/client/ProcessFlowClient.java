package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.ProcessFlowClientFallback;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowDeleteSyncDto;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowSyncAddDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 * 款式信息-款式工序流 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-24
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hangerProcessFlow", contextId = "ProcessFlowClient", fallback = ProcessFlowClientFallback.class)
public interface ProcessFlowClient {

    /**
     * 款式工序增加的时候同步到款式工序流
     *
     * @param processFlowSyncAddDto 进程流同步添加dto
     * @return {@link Boolean}
     */
    @PostMapping("/syncProcess")
    Boolean syncProcess(@RequestBody ProcessFlowSyncAddDto processFlowSyncAddDto);

    /**
     * 款式工序删除同步接口
     *
     * @param deleteSyncDto 删除同步dto
     * @return {@link Boolean}
     */
    @PostMapping("/deleteSyncProcess")
    Boolean deleteSyncProcess(@RequestBody ProcessFlowDeleteSyncDto deleteSyncDto);

    /**
     * 分阶段同步工序
     *
     * @param processFlowSyncAddDto 进程流同步添加dto
     * @return {@link Boolean}
     */
    @PostMapping("/stageSyncProcess")
    Boolean stageSyncProcess(@RequestBody ProcessFlowSyncAddDto processFlowSyncAddDto);
}
