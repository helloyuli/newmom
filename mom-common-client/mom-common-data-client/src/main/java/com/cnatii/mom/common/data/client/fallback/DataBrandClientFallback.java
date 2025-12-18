package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 品牌表
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Slf4j
@Component
public class DataBrandClientFallback implements DataBrandClient {
    @Override
    public void syncSap(String jobTenantId) {
        // Fallback implementation: 当远程服务不可用时，跳过SAP数据同步
        // 这是有意为之的降级策略，避免同步失败影响主业务流程
        log.warn("DataBrandClient服务不可用，跳过SAP品牌数据同步，jobTenantId: {}", jobTenantId);
    }

    @Override
    public DataBrandViewDto queryById(String brandId) {
        throw new RuntimeException();
    }

    @Override
    public DataBrandViewDto queryByModel(DataBrandQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 查询品牌列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DataBrandViewDto }>
     */
    @Override
    public List<DataBrandViewDto> queryList(DataBrandQueryDto queryDto) {
        throw new RuntimeException();
    }
}
