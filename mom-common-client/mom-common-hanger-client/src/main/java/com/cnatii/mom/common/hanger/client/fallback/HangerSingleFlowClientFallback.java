package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.HangerSingleFlowClient;
import com.cnatii.mom.common.hanger.dto.query.HangerSingleFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerSingleFlowViewDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 裁片上架单件流表
 * </p>
 *
 * @author csy
 * @since 2023-11-29
 */
@Component
public class HangerSingleFlowClientFallback implements HangerSingleFlowClient {

    @Override
    public List<HangerSingleFlowViewDto> queryList(HangerSingleFlowQueryDto querySingleFlowVo) {
        return new ArrayList<>();
    }
}
