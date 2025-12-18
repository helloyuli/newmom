package com.cnatii.mom.report.remote;

import com.cnatii.mom.common.report.dto.params.ReportMatingStatisticQueryDto;
import com.cnatii.mom.report.service.DeliveryStatisticItemService;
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
@RequestMapping("/remote/report_delivery_statistic")
public class DeliveryStatisticRemote {
    @Resource
    private DeliveryStatisticItemService itemService;

    /**
     * @param param
     * @return
     */
    @PostMapping("/deliveryStatisticAnalysis")
    public Boolean deliveryStatisticAnalysis(@RequestBody ReportMatingStatisticQueryDto param) {
        itemService.deliveryStatisticAnalysis(param);
        return true;
    }
}
