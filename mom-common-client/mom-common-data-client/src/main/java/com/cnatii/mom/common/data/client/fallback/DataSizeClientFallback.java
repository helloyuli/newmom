package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 尺码表
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class DataSizeClientFallback implements DataSizeClient {

    @Override
    public List<String> getAllSizeNameBySort() {
        throw new RuntimeException();
    }

    @Override
    public List<DataSizeViewDto> queryTestList(String tenantId, String jobTenantId, DataSizeQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public void syncSap(String jobTenantId) {
        throw new RuntimeException();
    }

    /**
     * 查询尺码列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataSizeViewDto}>
     */
    @Override
    public List<DataSizeViewDto> querySizeList(DataSizeQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Map<String, DataSizeViewDto> queryMapByIds(List<String> ids) {
        throw new RuntimeException();
    }
}
