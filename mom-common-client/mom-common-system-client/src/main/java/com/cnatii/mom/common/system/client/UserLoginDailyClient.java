package com.cnatii.mom.common.system.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.system.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.system.dto.add.SystemWorkAddDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-09-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.system.name}", path = "/remote/userLoginDaily", contextId = "UserLoginDailyClient")
public interface UserLoginDailyClient {
    /**
     * @param addDto
     * @return
     */
    @PostMapping("/init")
    void init(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, @RequestBody SystemWorkAddDto addDto);
}
