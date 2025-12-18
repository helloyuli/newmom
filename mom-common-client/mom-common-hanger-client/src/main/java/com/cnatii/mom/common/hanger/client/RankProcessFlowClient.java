package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.RankProcessFlowClientFallback;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 人机排位工序流 服务类
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/rankProcessFlow", contextId = "RankProcessFlowClient", fallback = RankProcessFlowClientFallback.class)
public interface RankProcessFlowClient {


    /**
     * 查询人机排位工序流列表（不分页）
     *
     * @param queryDto 查询人机排位工序流vo
     * @return 人机排位工序流列表
     */
    @PostMapping("/queryList")
    List<RankProcessFlowViewDto> queryList(@RequestBody RankProcessFlowQueryDto queryDto);


    /**
     * 查询人机排位工序流列表（分页）
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link RankProcessFlowViewDto }>
     */
    @PostMapping("/queryPage")
    PageInfo<RankProcessFlowViewDto> queryPage(@RequestBody RankProcessFlowQueryDto queryDto);


    /**
     * 删除指定记录
     *
     * @param queryDto 查询dto
     */
    @PostMapping("/remove")
    void remove(@RequestBody RankProcessFlowQueryDto queryDto);


    /**
     * 查询派工详细信息
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DispatchViewDto }>
     */
    @PostMapping("/queryDispatchList")
    List<DispatchViewDto> queryDispatchList(@RequestBody DispatchQueryDto queryDto);
}
