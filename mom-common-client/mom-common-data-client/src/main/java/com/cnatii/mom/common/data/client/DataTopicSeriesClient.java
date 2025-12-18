package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataTopicSeriesClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 主题系列关联表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/topicSeries", contextId = "DataTopicSeriesClient", fallback = DataTopicSeriesClientFallback.class)
public interface DataTopicSeriesClient {

}
