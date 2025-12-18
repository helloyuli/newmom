package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.NodeOperationRecordClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 打样任务-色组节点操作记录 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-02-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_node_operation_record", contextId = "NodeOperationRecordClient", fallback = NodeOperationRecordClientFallback.class)
public interface NodeOperationRecordClient {

}
