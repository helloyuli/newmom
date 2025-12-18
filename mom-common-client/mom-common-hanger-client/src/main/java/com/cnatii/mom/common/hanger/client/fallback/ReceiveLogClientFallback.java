package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.ReceiveLogClient;
import com.cnatii.mom.common.hanger.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ReceiveLogViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Component
public class ReceiveLogClientFallback implements ReceiveLogClient {

    @Override
    public List<ReceiveLogViewDto> getList(ReceiveLogQueryDto queryDto) {
        return null;
    }

    @Override
    public Integer querySum(String lineId, String articleNo) {
        return null;
    }


}
