package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.QuarterlyCapacityClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 开发季度产能表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-10-17
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_quarterly_capacity", contextId = "QuarterlyCapacityClient", fallback = QuarterlyCapacityClientFallback.class)
public interface QuarterlyCapacityClient {

}
