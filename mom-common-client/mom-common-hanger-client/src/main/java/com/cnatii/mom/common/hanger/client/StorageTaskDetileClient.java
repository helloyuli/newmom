package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.StorageTaskDetileClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 存储杆呼叫任务从表（任务衣架） 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_storage_task_detile", contextId = "StorageTaskDetileClient", fallback = StorageTaskDetileClientFallback.class)
public interface StorageTaskDetileClient {

}
