package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataSeriesClient;
import com.cnatii.mom.common.data.dto.add.DataSeriesAddDto;
import com.cnatii.mom.common.data.dto.query.DataSeriesQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSeriesViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 系列表
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class DataSeriesClientFallback implements DataSeriesClient {

    @Override
    public Boolean addOrUpdate(List<DataSeriesAddDto> list) {
        throw new RuntimeException();
    }

    @Override
    public Boolean addOrUpdate(String jobTenantId, List<DataSeriesAddDto> list) {
        throw new RuntimeException();
    }

    @Override
    public DataSeriesViewDto queryById(String seriesId) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public DataSeriesViewDto queryByModel(DataSeriesQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 系列查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DataSeriesViewDto }>
     */
    @Override
    public List<DataSeriesViewDto> queryList(DataSeriesQueryDto queryDto) {
        throw new RuntimeException();
    }
}
