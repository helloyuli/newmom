package com.cnatii.mom.common.third.client.fallback;

import com.cnatii.mom.common.third.client.ThirdWageClient;
import com.cnatii.mom.common.third.dto.wage.ThirdWageBpPersonSalaryDto;
import com.cnatii.mom.common.third.dto.wage.ThirdWageRoutePriceDto;
import com.cnatii.mom.common.third.dto.wage.ThirdWageApproveViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 工资系统交互
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-27
 */
@Component
public class ThirdWageClientFallback implements ThirdWageClient {

    @Override
    public void pushWageBpPersonSalary(String tenantId, List<ThirdWageBpPersonSalaryDto> list) {
        throw new RuntimeException();
    }

    @Override
    public void deleteWageBpPersonSalary(String tenantId, List<String> idList) {
        throw new RuntimeException();
    }

    @Override
    public Boolean pushWageRoutePrice(String tenantId, List<ThirdWageRoutePriceDto> list) {
        throw new RuntimeException();
    }

    @Override
    public void pushWageDailyOutputPush(List<ThirdWageApproveViewDto> list) {
        throw new RuntimeException();
    }
}
