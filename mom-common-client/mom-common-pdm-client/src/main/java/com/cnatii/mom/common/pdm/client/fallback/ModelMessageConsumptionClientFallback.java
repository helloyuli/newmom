package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.ModelMessageConsumptionClient;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageConsumptionQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageConsumptionViewDto;
import org.springframework.stereotype.Component;

import java.util.List;


/**
 * <p>
 * 款式消息消费表
 * </p>
 *
 * @author WangY
 * @since 2024-07-08
 */
@Component
public class ModelMessageConsumptionClientFallback implements ModelMessageConsumptionClient {

    @Override
    public List<ModelMessageConsumptionViewDto> queryMyMessageList(ModelMessageConsumptionQueryDto queryDto) {
        throw new RuntimeException();
    }
}
