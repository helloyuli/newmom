package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelProcessLibClientFallback;
import com.cnatii.mom.common.product.dto.query.ModelProcessLibQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 款式信息-工序表 服务类
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/modelProcessLib", contextId = "ModelProcessLibClient", fallback = ModelProcessLibClientFallback.class)
public interface ModelProcessLibClient {

    /**
     * 获取款式下配置的工序
     *
     * @param queryModelProcessLibDto
     * @return
     */
    @PostMapping("/queryList")
    List<ModelProcessLibViewDto> queryList(@RequestBody ModelProcessLibQueryDto queryModelProcessLibDto);

    /**
     * 获取款式下配置的工序(拼装过数据的)
     *
     * @param queryModelProcessLibDto 查询模型进程lib-dto
     * @return {@link List}<{@link ModelProcessLibViewDto}>
     */
    @PostMapping("/queryAllList")
    List<ModelProcessLibViewDto> queryAllList(@RequestBody ModelProcessLibQueryDto queryModelProcessLibDto);
}
