package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.PrePlanSizeClient;
import com.cnatii.mom.common.product.dto.query.PrePlanSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanSizeViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 产前计划-尺码
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Component
public class PrePlanSizeClientFallback implements PrePlanSizeClient {

    @Override
    public List<PrePlanSizeViewDto> queryList(PrePlanSizeQueryDto queryDto) {
        throw new RuntimeException("调用远程接口异常");
    }
}
