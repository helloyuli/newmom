package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataOrderLevelClientFallback;
import com.cnatii.mom.common.data.dto.query.DataOrderLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataOrderLevelViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 订单系数 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/orderLevel", contextId = "DataOrderLevelClient", fallback = DataOrderLevelClientFallback.class)
public interface DataOrderLevelClient {

    /**
     * 根据条件查询订单系数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DataOrderLevelViewDto }>
     */
    @PostMapping("/queryList")
    List<DataOrderLevelViewDto> queryList(@RequestBody DataOrderLevelQueryDto queryDto);

}
