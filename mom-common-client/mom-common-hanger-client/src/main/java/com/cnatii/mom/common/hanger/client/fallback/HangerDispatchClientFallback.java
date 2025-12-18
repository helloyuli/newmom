package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.HangerDispatchClient;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 派工工序表
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Component
public class HangerDispatchClientFallback implements HangerDispatchClient {


    @Override
    public List<DispatchViewDto> queryList(DispatchQueryDto queryDto) {
        return List.of();
    }
}
