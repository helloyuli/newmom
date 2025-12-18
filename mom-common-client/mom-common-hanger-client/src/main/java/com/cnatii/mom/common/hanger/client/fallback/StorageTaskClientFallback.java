package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.StorageTaskClient;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 存储杆呼叫任务主表
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@Component
public class StorageTaskClientFallback implements StorageTaskClient {

    @Override
    public void storageTaskTiredCarrierAllocation() {
        throw new RuntimeException();
    }

}
