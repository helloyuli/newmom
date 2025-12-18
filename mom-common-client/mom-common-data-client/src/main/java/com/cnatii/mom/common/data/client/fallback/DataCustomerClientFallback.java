package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataCustomerClient;
import com.cnatii.mom.common.data.dto.add.DataSapSyncDto;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 客商档案
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class DataCustomerClientFallback implements DataCustomerClient {
    @Override
    public Boolean syncSap(String jobTenantId, DataSapSyncDto param) {
        return false;
    }

    @Override
    public DataCustomerViewDto queryById(String customerId) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public DataCustomerViewDto queryByModel(DataCustomerQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<DataCustomerViewDto> queryList(DataCustomerQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Map<String, DataCustomerViewDto> queryMapByIds(List<String> ids) {
        throw new RuntimeException("访问接口异常");
    }
}
