package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.MatingDeliverMeasuresDetailClientFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 配套交接尺码配套明细 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-20
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_mating_deliver_measures_detail", contextId = "MatingDeliverMeasuresDetailClient", fallback = MatingDeliverMeasuresDetailClientFallback.class)
public interface MatingDeliverMeasuresDetailClient {

}
