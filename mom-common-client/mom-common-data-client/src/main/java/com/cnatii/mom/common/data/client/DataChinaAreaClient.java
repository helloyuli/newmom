package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataChinaAreaClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 中国城市四级信息表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-12
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/chinaArea", contextId = "DataChinaAreaClient", fallback = DataChinaAreaClientFallback.class)
public interface DataChinaAreaClient {

}
