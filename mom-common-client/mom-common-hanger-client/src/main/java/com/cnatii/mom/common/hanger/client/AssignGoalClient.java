package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.AssignGoalClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 吊挂指定打站记录表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-06
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/assignGoal", contextId = "AssignGoalClient", fallback = AssignGoalClientFallback.class)
public interface AssignGoalClient {

}
