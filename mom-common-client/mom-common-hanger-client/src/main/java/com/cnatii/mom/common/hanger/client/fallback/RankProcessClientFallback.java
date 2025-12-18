package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.RankProcessClient;
import com.cnatii.mom.common.hanger.dto.query.RankProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 人机排位工序表
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Component
public class RankProcessClientFallback implements RankProcessClient {

    @Override
    public List<RankProcessViewDto> queryList(RankProcessQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
