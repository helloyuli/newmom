package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.HangerStationClient;
import com.cnatii.mom.common.hanger.dto.query.HangerStationQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerStationViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 吊挂站位管理
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Component
public class HangerStationClientFallback implements HangerStationClient {

    @Override
    public String clearStationCurrentUser(String stationCode) {
        throw new RuntimeException("clearStationCurrentUser");
    }

    /**
     * 站位查询列表
     *
     * @param queryStationDto 查询站dto
     * @return {@link List }<{@link HangerStationViewDto }>
     */
    @Override
    public List<HangerStationViewDto> queryList(HangerStationQueryDto queryStationDto) {
        throw new RuntimeException();
    }
}