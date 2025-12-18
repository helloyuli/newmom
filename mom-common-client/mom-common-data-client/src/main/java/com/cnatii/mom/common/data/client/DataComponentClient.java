package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataComponentClientFallback;
import com.cnatii.mom.common.data.dto.query.DataComponentQueryDto;
import com.cnatii.mom.common.data.dto.view.DataComponentViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 部件 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/component", contextId = "DataComponentClient", fallback = DataComponentClientFallback.class)
public interface DataComponentClient {

    /**
     * 查询
     *
     * @param queryDto
     * @return
     */
    @PostMapping(value = "/queryList")
    List<DataComponentViewDto> queryList(@RequestBody DataComponentQueryDto queryDto);

    /**
     * 通过主键查询部件信息
     *
     * @param id 身份证件
     * @return {@link DataComponentViewDto }
     */
    @GetMapping(value = "/queryById/{id}")
    DataComponentViewDto queryById(@PathVariable(name = "id") String id);
}
