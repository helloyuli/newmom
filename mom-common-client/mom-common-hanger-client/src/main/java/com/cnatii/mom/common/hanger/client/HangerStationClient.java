package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.HangerStationClientFallback;
import com.cnatii.mom.common.hanger.dto.query.HangerStationQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerStationViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 吊挂站位管理 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/station", contextId = "HangerStationClient", fallback = HangerStationClientFallback.class)
public interface HangerStationClient {

    /**
     * 清除站点当前用户
     *
     * @param stationCode 车站代码
     * @return {@link String }
     */
    @GetMapping("/clear-station-user")
    String clearStationCurrentUser(String stationCode);


    /**
     * 站位查询列表
     *
     * @param queryStationDto 查询站dto
     * @return {@link List }<{@link HangerStationViewDto }>
     */
    @PostMapping("/queryList")
    List<HangerStationViewDto> queryList(@RequestBody HangerStationQueryDto queryStationDto);
}
