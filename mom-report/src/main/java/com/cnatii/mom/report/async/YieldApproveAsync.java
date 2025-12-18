package com.cnatii.mom.report.async;

import com.cnatii.mom.report.service.YieldApproveManageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * 异步执行方法类
 *
 * @author admin
 */
@RequiredArgsConstructor
@Component
@Slf4j
public class YieldApproveAsync {

    private final YieldApproveManageService yieldApproveManageService;

    /**
     * 异步提交报工
     */
    @Async("asyncTaskExecutor")
    public void syncWageYield() {
        yieldApproveManageService.syncWageYield();
    }

}
