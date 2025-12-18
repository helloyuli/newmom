package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataCountryClient;
import com.cnatii.mom.common.data.dto.query.DataCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCountryViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 国家
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class DataCountryClientFallback implements DataCountryClient {
    @Override
    public Boolean syncSap(String jobTenantId) {
        return false;
    }

    @Override
    public DataCountryViewDto queryById(String id) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<DataCountryViewDto> queryList(DataCountryQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
