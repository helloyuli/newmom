package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.RankClient;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 人机排位主表
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Component
public class RankClientFallback implements RankClient {

    @Override
    public List<RankViewDto> queryList(RankQueryDto rankQueryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
