package com.cnatii.mom.common.system.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.system.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.system.dto.add.UserUsedDailyAddDto;
import com.cnatii.mom.common.system.dto.query.UserUsedDailyUserSummaryQueryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-09-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.system.name}", path = "/remote/userUsedDaily", contextId = "UserUsedDailyClient")
public interface UserUsedDailyClient {
    /**
     * @param
     * @return
     */
    @PostMapping("/queryUserListByDate")
    List<String> queryUserListByDate(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, @RequestBody UserUsedDailyUserSummaryQueryDto queryDto);

    /**
     * @param list
     * @return
     */
    @PostMapping("/batchAdd")
    Boolean batchAdd(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, @RequestBody List<UserUsedDailyAddDto> list);
}
