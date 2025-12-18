package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.DataJumpYardClient;
import com.cnatii.mom.common.data.dto.query.DataJumpYardQueryDto;
import com.cnatii.mom.common.data.dto.view.DataJumpYardViewDto;
import org.springframework.stereotype.Component;


@Component
public class DataJumpYardClientFallback implements DataJumpYardClient {


    @Override
    public DataJumpYardViewDto matchJumpYard(DataJumpYardQueryDto queryDto) {
        return null;
    }
}
