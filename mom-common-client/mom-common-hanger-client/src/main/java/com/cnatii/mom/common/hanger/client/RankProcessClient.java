package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.RankProcessClientFallback;
import com.cnatii.mom.common.hanger.dto.query.RankProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 人机排位工序表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_rank_process", contextId = "RankProcessClient", fallback = RankProcessClientFallback.class)
public interface RankProcessClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link RankProcessViewDto }>
     */
    @PostMapping("/queryList")
    List<RankProcessViewDto> queryList(@RequestBody RankProcessQueryDto queryDto);

}
