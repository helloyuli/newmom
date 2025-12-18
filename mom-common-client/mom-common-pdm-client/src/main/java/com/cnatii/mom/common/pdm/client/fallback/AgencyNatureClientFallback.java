package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.AgencyNatureClient;
import com.cnatii.mom.common.pdm.dto.query.AgencyNatureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyNatureViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 研发机构属性库
 * </p>
 *
 * @author csy
 * @since 2025-06-05
 */
@Component
public class AgencyNatureClientFallback implements AgencyNatureClient {

    @Override
    public List<AgencyNatureViewDto> queryList(AgencyNatureQueryDto queryDto) {
        return List.of();
    }
}
