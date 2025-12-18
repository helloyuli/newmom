package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.HangerSingleFlowClientFallback;
import com.cnatii.mom.common.hanger.dto.query.HangerSingleFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerSingleFlowViewDto;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 裁片上架单件流表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-11-29
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/singleFlow", contextId = "HangerSingleFlowClient", fallback = HangerSingleFlowClientFallback.class)
public interface HangerSingleFlowClient {


    /**
     * 查询裁片上架单件流表列表（不分页）
     *
     * @param querySingleFlowVo 查询裁片上架单件流表vo
     * @return 裁片上架单件流表列表
     */
    @PostMapping("/queryList")
    List<HangerSingleFlowViewDto> queryList(@RequestBody @Valid HangerSingleFlowQueryDto querySingleFlowVo);

}
