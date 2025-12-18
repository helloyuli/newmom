package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.HangerLineDeptClient;
import com.cnatii.mom.common.hanger.dto.query.LineDeptQueryDto;
import com.cnatii.mom.common.hanger.dto.view.LineDeptViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 吊挂产线班组详情表
 * </p>
 *
 * @author hcy
 * @since 2024-08-08
 */
@Component
public class HangerLineDeptClientFallback implements HangerLineDeptClient {

    @Override
    public List<LineDeptViewDto> queryList(LineDeptQueryDto dto) {
        throw new RuntimeException();
    }
}
