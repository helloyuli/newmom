package com.cnatii.mom.common.hanger.client.fallback;

import com.cnatii.mom.common.hanger.client.RankProcessFlowClient;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 人机排位工序流
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@Component
public class RankProcessFlowClientFallback implements RankProcessFlowClient {

    /**
     * 查询人机排位工序流列表（不分页）
     *
     * @param queryDto 查询人机排位工序流vo
     * @return 人机排位工序流列表
     */
    @Override
    public List<RankProcessFlowViewDto> queryList(RankProcessFlowQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 查询人机排位工序流列表（分页）
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link RankProcessFlowViewDto }>
     */
    @Override
    public PageInfo<RankProcessFlowViewDto> queryPage(RankProcessFlowQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 删除指定记录
     *
     * @param queryDto 查询dto
     */
    @Override
    public void remove(RankProcessFlowQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 查询派工详细信息
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DispatchViewDto }>
     */
    @Override
    public List<DispatchViewDto> queryDispatchList(DispatchQueryDto queryDto) {
        throw new RuntimeException();
    }
}
