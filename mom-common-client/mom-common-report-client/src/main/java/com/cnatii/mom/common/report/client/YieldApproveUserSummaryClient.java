package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 * 吊挂产量上报表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/yieldApproveUserSummary", contextId = "yieldApproveSummaryUserClient")
public interface YieldApproveUserSummaryClient {
    /**
     * 初始化摘要
     *
     * @param articleNo 文章编号
     */
    @PostMapping("/initSummary")
    void initSummary(@RequestBody String articleNo);

}
