package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataSeriesBusinessPieceClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 系列业务板块关联表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/seriesBusinessPiece", contextId = "DataSeriesBusinessPieceClient", fallback = DataSeriesBusinessPieceClientFallback.class)
public interface DataSeriesBusinessPieceClient {

}
