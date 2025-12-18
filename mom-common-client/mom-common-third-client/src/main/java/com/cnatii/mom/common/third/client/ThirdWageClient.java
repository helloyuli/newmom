package com.cnatii.mom.common.third.client;

import com.cnatii.mom.common.third.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.third.client.fallback.ThirdWageClientFallback;
import com.cnatii.mom.common.third.dto.wage.ThirdWageApproveViewDto;
import com.cnatii.mom.common.third.dto.wage.ThirdWageBpPersonSalaryDto;
import com.cnatii.mom.common.third.dto.wage.ThirdWageRoutePriceDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * <p>
 * 工资系统交互
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-27
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.third.name}", path = "/remote/third/wage", contextId = "ThirdWageClient", fallback = ThirdWageClientFallback.class)
public interface ThirdWageClient {
    /**
     * 上传员工工资
     *
     */
    @PostMapping("/pushWageBpPersonSalary")
    void pushWageBpPersonSalary(@RequestParam("tenantId") String tenantId, @RequestBody List<ThirdWageBpPersonSalaryDto> list);
    /**
     * 删除员工工资
     *
     */
    @PostMapping("/deleteWageBpPersonSalary")
    void deleteWageBpPersonSalary(@RequestParam("tenantId") String tenantId, @RequestBody List<String> idList);

    /**
     * 上传工价
     *
     */
    @PostMapping("/pushWageRoutePrice")
    Boolean pushWageRoutePrice(@RequestParam("tenantId") String tenantId, @RequestBody List<ThirdWageRoutePriceDto> list);

    /**
     * 上传报工
     *
     */
    @PostMapping("/pushWageDailyOutputPush")
    void pushWageDailyOutputPush(@RequestBody List<ThirdWageApproveViewDto> list);


}
