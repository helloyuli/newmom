package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.InstructSettingSortClientFallback;
import com.cnatii.mom.common.product.dto.query.InstructSettingSortQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingSortViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

/**
 * <p>
 * 工作指令单裁款式设置 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_instruct_setting_sort", contextId = "InstructSettingSortClient", fallback = InstructSettingSortClientFallback.class)
public interface InstructSettingSortClient {

    /**
     * 查询列表
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryList")
    public List<InstructSettingSortViewDto> queryList(InstructSettingSortQueryDto queryDto);
}
