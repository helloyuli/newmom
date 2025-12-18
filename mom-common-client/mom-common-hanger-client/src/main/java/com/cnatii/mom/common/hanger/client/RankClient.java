package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.RankClientFallback;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 人机排位主表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hangerRank", contextId = "RankClient", fallback = RankClientFallback.class)
public interface RankClient {

    /**
     * 查询列表
     *
     * @param rankQueryDto 查询dto
     * @return {@link List }<{@link RankViewDto }>
     */
    @PostMapping("/queryList")
    List<RankViewDto> queryList(@RequestBody RankQueryDto rankQueryDto);
}
