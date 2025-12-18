package com.cnatii.mom.report.remote;

import com.cnatii.mom.report.service.YieldApproveUserSummaryService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 吊挂产量上报数据汇总
 *
 * @author zhuangwj
 * @date 2023/12/23
 */
@RestController
@Slf4j
@RequestMapping("/remote/yieldApproveUserSummary")
public class YieldApproveUserSummaryRemote {

    @Resource
    private YieldApproveUserSummaryService service;

    /**
     * @param
     * @return
     */
    @PostMapping("/initSummary")
    void initSummary(@RequestBody String articleNo) {
        service.initSummary(articleNo);
    }
}
