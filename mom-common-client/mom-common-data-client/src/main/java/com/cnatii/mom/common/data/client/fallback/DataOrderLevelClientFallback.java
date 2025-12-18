package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataOrderLevelClient;
import com.cnatii.mom.common.data.dto.query.DataOrderLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataOrderLevelViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 订单系数
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class DataOrderLevelClientFallback implements DataOrderLevelClient {

    /**
     * 根据条件查询订单系数
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link DataOrderLevelViewDto }>
     */
    @Override
    public List<DataOrderLevelViewDto> queryList(DataOrderLevelQueryDto queryDto) {
        throw new RuntimeException();
    }
}
