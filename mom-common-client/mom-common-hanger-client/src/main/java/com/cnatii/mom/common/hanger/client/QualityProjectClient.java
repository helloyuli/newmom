package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.QualityProjectClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 吊挂检验项目 服务类
 * </p>
 *
 * @author liyang
 * @since 2024-04-28
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_quality_project", contextId = "QualityProjectClient", fallback = QualityProjectClientFallback.class)
public interface QualityProjectClient {

}
