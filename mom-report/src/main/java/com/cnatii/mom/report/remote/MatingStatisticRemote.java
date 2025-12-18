package com.cnatii.mom.report.remote;

import com.cnatii.mom.common.report.dto.params.ReportMatingStatisticQueryDto;
import com.cnatii.mom.report.service.MatingStatisticItemService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 调度器
 *
 * @author zhuangwj
 * @date 2023/11/24
 */
@RestController
@RequestMapping("/remote/report_mating_statistic")
public class MatingStatisticRemote {
    @Resource
    private MatingStatisticItemService service;

    /**
     * @param param
     * @return
     */
    @PostMapping("/matingStatisticAnalysis")
    public Boolean matingStatisticAnalysis(@RequestBody ReportMatingStatisticQueryDto param) {
        service.matingStatisticItemAnalysis(param);
        return true;
    }
}
