package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.RankStationProcessClient;
import com.cnatii.mom.common.hanger.dto.query.RankStationProcessQueryDto;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 人机排位站位工序表
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Component
public class RankStationProcessClientFallback implements RankStationProcessClient {

    /**
     * 删除指定记录
     *
     * @param queryDto 查询dto
     */
    @Override
    public void remove(RankStationProcessQueryDto queryDto) {
        throw new RuntimeException();
    }
}
