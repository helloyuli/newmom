package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataReceiveWarehouseClientFallback;
import com.cnatii.mom.common.data.dto.query.DataReceiveWarehouseQueryDto;
import com.cnatii.mom.common.data.dto.view.DataReceiveWarehouseViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 收货仓 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/receiveWarehouse", contextId = "DataReceiveWarehouseClient", fallback = DataReceiveWarehouseClientFallback.class)
public interface DataReceiveWarehouseClient {


    /**
     * 通过主键查询收货仓
     *
     * @param id id
     * @return {@link DataReceiveWarehouseViewDto}
     */
    @GetMapping("/queryById/{id}")
    DataReceiveWarehouseViewDto queryById(@PathVariable("id") String id);


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataReceiveWarehouseViewDto}>
     */
    @PostMapping("/queryList")
    List<DataReceiveWarehouseViewDto> queryList(@RequestBody DataReceiveWarehouseQueryDto queryDto);

}
