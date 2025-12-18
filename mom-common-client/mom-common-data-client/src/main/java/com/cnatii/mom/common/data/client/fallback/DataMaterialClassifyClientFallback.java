package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataMaterialClassifyClient;
import com.cnatii.mom.common.data.dto.query.DataMaterialClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialClassifyViewDto;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 面辅料分类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class DataMaterialClassifyClientFallback implements DataMaterialClassifyClient {

    @Override
    public void syncSap(String jobTenantId) {
        throw new RuntimeException("同步Sap接口异常");
    }

    @Override
    public DataMaterialClassifyViewDto queryById(String materialClassifyId) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public DataMaterialClassifyViewDto queryByModel(DataMaterialClassifyQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
