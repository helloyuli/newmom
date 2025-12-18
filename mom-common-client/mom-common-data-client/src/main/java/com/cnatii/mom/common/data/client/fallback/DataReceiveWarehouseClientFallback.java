package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataReceiveWarehouseClient;
import com.cnatii.mom.common.data.dto.query.DataReceiveWarehouseQueryDto;
import com.cnatii.mom.common.data.dto.view.DataReceiveWarehouseViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 收货仓
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class DataReceiveWarehouseClientFallback implements DataReceiveWarehouseClient {

    /**
     * 通过主键查询收货仓
     *
     * @param id id
     * @return {@link DataReceiveWarehouseViewDto}
     */
    @Override
    public DataReceiveWarehouseViewDto queryById(String id) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<DataReceiveWarehouseViewDto> queryList(DataReceiveWarehouseQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
