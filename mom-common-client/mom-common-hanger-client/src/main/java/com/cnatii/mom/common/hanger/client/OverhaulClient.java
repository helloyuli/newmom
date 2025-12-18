package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.OverhaulClientFallback;
import com.cnatii.mom.common.hanger.dto.query.OverhaulQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 吊挂检修表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/overhaul", contextId = "OverhaulClient", fallback = OverhaulClientFallback.class)
public interface OverhaulClient {
    /**
     * @describe 根据条件查询
     * @author sxm
     * @date 2023/12/29 16:47
     **/
    @PostMapping("/queryList")
    List<OverhaulViewDto> queryList(@RequestBody OverhaulQueryDto queryDto);
}
