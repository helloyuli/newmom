package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.OnePieceFlowClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 单件流 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-17
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_one_piece_flow", contextId = "OnePieceFlowClient", fallback = OnePieceFlowClientFallback.class)
public interface OnePieceFlowClient {

}
