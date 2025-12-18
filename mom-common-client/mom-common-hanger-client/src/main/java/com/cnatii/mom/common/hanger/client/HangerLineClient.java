package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.HangerLineClientFallback;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 吊挂产线管理 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/line", contextId = "HangerLineClient", fallback = HangerLineClientFallback.class)
public interface HangerLineClient {

    /**
     * @describe 根据状态查询
     * @author sxm
     * @date 2023/12/29 16:47
     **/
    @PostMapping("/queryList")
    List<HangerLineViewDto> queryList(@RequestBody HangerLineQueryDto dto);

    /**
     * @describe 根据状态查询
     * @author sxm
     * @date 2023/12/29 16:47
     **/
    @GetMapping("/queryById/{id}")
    HangerLineViewDto queryById(@PathVariable("id") String id);
}
