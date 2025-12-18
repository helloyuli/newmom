package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.DispatchProcessClient;
import com.cnatii.mom.common.hanger.dto.query.DispatchProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchProcessViewDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 派工工序表
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Component
public class DispatchProcessClientFallback implements DispatchProcessClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DispatchViewDto }>
     */
    @Override
    public List<DispatchViewDto> queryDispatchList(DispatchQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public PageInfo<RankProcessFlowViewDto> queryRankProcessFlowPage(DispatchQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<DispatchProcessViewDto> queryDispatchProcessList(DispatchProcessQueryDto queryDto) {

        throw new RuntimeException();
    }
}
