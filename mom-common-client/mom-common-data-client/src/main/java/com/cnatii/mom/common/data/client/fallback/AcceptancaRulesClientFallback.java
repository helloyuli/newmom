package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.AcceptancaRulesClient;
import com.cnatii.mom.common.data.dto.query.AcceptancaRulesQueryDto;
import com.cnatii.mom.common.data.dto.view.AcceptancaRulesViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 仓储允收规则
 * </p>
 *
 * @author lfh
 * @since 2024-07-05
 */
@Component
public class AcceptancaRulesClientFallback implements AcceptancaRulesClient {

    @Override
    public List<AcceptancaRulesViewDto> queryList(AcceptancaRulesQueryDto acceptancaRulesQueryDto) {
        return null;
    }
}
