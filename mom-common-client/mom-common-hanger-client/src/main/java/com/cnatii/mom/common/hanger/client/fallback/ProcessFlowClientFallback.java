package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.ProcessFlowClient;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowDeleteSyncDto;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowSyncAddDto;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 款式信息-款式工序流
 * </p>
 *
 * @author WangY
 * @since 2023-11-24
 */
@Component
public class ProcessFlowClientFallback implements ProcessFlowClient {

    @Override
    public Boolean syncProcess(ProcessFlowSyncAddDto processFlowSyncAddDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean deleteSyncProcess(ProcessFlowDeleteSyncDto deleteSyncDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean stageSyncProcess(ProcessFlowSyncAddDto processFlowSyncAddDto) {
        throw new RuntimeException("访问接口异常");
    }
}
