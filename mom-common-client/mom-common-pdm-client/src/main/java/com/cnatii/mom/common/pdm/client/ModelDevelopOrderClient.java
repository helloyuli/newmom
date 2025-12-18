package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.fallback.ModelDevelopOrderClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 开发订单表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-05
 */
@FeignClient(value = "${application.pdm.name}", path = "/remote/pdm_model_develop_order", contextId = "ModelDevelopOrderClient", fallback = ModelDevelopOrderClientFallback.class)
public interface ModelDevelopOrderClient {

}
