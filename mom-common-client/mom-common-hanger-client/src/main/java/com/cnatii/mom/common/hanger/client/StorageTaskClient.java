package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.StorageTaskClientFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * <p>
 * 存储杆呼叫任务主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_storage_task", contextId = "StorageTaskClient", fallback = StorageTaskClientFallback.class)
public interface StorageTaskClient {

    /**
     * @describe 根据状态查询
     * @author sxm
     * @date 2023/12/29 16:47
     **/
    @PostMapping("/storageTaskTiredCarrierAllocation")
    void storageTaskTiredCarrierAllocation();
}
