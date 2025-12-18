package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.KanbanMaintainDetailClient;
import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainDetailAddDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainDetailQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainDetailViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 看板数据维护明细
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@Component
public class KanbanMaintainDetailClientFallback implements KanbanMaintainDetailClient {

    @Override
    public List<KanbanMaintainDetailViewDto> queryList(KanbanMaintainDetailQueryDto dto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public void save(List<KanbanMaintainDetailAddDto> detailAddDtoList) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 获取看板每天的目标数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link KanbanMaintainDetailViewDto }>
     */
    @Override
    public List<KanbanMaintainDetailViewDto> queryDayTargetNum(KanbanMaintainDetailQueryDto queryDto) {
        throw new RuntimeException();
    }
}
