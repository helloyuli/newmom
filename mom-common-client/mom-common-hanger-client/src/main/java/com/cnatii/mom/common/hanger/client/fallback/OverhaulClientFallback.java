package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.OverhaulClient;
import com.cnatii.mom.common.hanger.dto.query.OverhaulQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 吊挂检修表
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Component
public class OverhaulClientFallback implements OverhaulClient {

    @Override
    public List<OverhaulViewDto> queryList(OverhaulQueryDto queryDto) {
        throw new RuntimeException();
    }
}
