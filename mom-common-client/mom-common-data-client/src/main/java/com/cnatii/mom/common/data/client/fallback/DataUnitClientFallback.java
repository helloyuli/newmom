package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataUnitClient;
import com.cnatii.mom.common.data.dto.query.DataUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.DataUnitViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 计量单位
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class DataUnitClientFallback implements DataUnitClient {

    @Override
    public void syncSap(String jobTenantId) {
        throw new RuntimeException("同步Sap接口异常");
    }

    @Override
    public List<DataUnitViewDto> queryUnitList(DataUnitQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public DataUnitViewDto queryById(String id) {
        throw new RuntimeException("访问接口异常");
    }
}
