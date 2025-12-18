package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.fallback.AgencyNatureClientFallback;
import com.cnatii.mom.common.pdm.dto.query.AgencyNatureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyNatureViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 研发机构属性库 服务类
 * </p>
 *
 * @author csy
 * @since 2025-06-05
 */
@FeignClient(value = "${application.pdm.name}", path = "/remote/pdm_agency_nature", contextId = "AgencyNatureClient", fallback = AgencyNatureClientFallback.class)
public interface AgencyNatureClient {


    @PostMapping("/queryList")
    List<AgencyNatureViewDto> queryList(@RequestBody AgencyNatureQueryDto queryDto);

}
