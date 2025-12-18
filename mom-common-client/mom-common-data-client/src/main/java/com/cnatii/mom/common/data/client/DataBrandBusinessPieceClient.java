package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataBrandBusinessPieceClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 业务板块品牌关联表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/brandBusinessPiece", contextId = "DataBrandBusinessPieceClient", fallback = DataBrandBusinessPieceClientFallback.class)
public interface DataBrandBusinessPieceClient {

}
