package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataComponentClient;
import com.cnatii.mom.common.data.dto.query.DataComponentQueryDto;
import com.cnatii.mom.common.data.dto.view.DataComponentViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 部件
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class DataComponentClientFallback implements DataComponentClient {


    @Override
    public List<DataComponentViewDto> queryList(DataComponentQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 通过主键查询部件信息
     *
     * @param id 身份证件
     * @return {@link DataComponentViewDto }
     */
    @Override
    public DataComponentViewDto queryById(String id) {
        throw new RuntimeException("访问接口异常");
    }
}
