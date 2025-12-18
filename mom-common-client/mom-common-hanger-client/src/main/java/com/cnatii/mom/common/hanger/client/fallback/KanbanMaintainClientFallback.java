package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.KanbanMaintainClient;
import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainAddDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 看板数据维护
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@Component
public class KanbanMaintainClientFallback implements KanbanMaintainClient {

    @Override
    public List<KanbanMaintainViewDto> queryList(KanbanMaintainQueryDto dto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean save(List<KanbanMaintainAddDto> addDtoList) {
        throw new RuntimeException("访问接口异常");
    }
}
