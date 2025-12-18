package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.MatingDeliverMeasuresClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 配套交接尺码配套数表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_mating_deliver_measures", contextId = "MatingDeliverMeasuresClient", fallback = MatingDeliverMeasuresClientFallback.class)
public interface MatingDeliverMeasuresClient {

}
