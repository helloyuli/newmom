package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PreProductionSampleClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 产前样技术 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-10-15
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_pre_production_sample", contextId = "PreProductionSampleClient", fallback = PreProductionSampleClientFallback.class)
public interface PreProductionSampleClient {

}
