package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.DispatchProcessClientFallback;
import com.cnatii.mom.common.hanger.dto.query.DispatchProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchProcessViewDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 派工工序表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_dispatch_process", contextId = "DispatchProcessClient", fallback = DispatchProcessClientFallback.class)
public interface DispatchProcessClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DispatchViewDto }>
     */
    @PostMapping("/queryDispatchList")
    List<DispatchViewDto> queryDispatchList(@RequestBody DispatchQueryDto queryDto);

    @PostMapping("/queryRankProcessFlowPage")
    PageInfo<RankProcessFlowViewDto> queryRankProcessFlowPage(@RequestBody DispatchQueryDto queryDto);

    /**
     * 查询线外派工工序列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DispatchViewDto }>
     */
    @PostMapping("/queryDispatchProcessList")
    List<DispatchProcessViewDto> queryDispatchProcessList(@RequestBody DispatchProcessQueryDto queryDto);
}
