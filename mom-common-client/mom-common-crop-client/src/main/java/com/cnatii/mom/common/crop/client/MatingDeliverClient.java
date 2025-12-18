package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.MatingDeliverClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 配套交接表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_mating_deliver", contextId = "MatingDeliverClient", fallback = MatingDeliverClientFallback.class)
public interface MatingDeliverClient {

}
