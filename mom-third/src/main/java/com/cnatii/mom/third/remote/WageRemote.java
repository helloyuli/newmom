package com.cnatii.mom.third.remote;

import com.cnatii.mom.common.report.dto.view.YieldApproveViewDto;
import com.cnatii.mom.common.third.dto.wage.ThirdWageBpPersonSalaryDto;
import com.cnatii.mom.common.third.dto.wage.ThirdWageRoutePriceDto;
import com.cnatii.mom.third.service.WageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 工资系统调度器
 *
 * @author zhuangwj
 * @date 2023/09/27
 */
@RestController
@RequestMapping("/remote/third/wage")
public class WageRemote {

    private final WageService wageService;

    @Autowired
    public WageRemote(WageService wageService) {
        this.wageService = wageService;
    }

    /**
     * * 上传工价
     */
    @PostMapping("/pushWageRoutePrice")
    public Boolean pushWageRoutePrice(@RequestParam("tenantId") String tenantId, @RequestBody List<ThirdWageRoutePriceDto> list) {
        wageService.pushWageRoutePrice(tenantId, list);
        return true;
    }

    /**
     * * 上传员工工资
     */
    @PostMapping("/pushWageBpPersonSalary")
    public void pushWageBpPersonSalary(@RequestParam("tenantId") String tenantId, @RequestBody List<ThirdWageBpPersonSalaryDto> list) {
        wageService.pushWageBpPersonSalary(tenantId, list);
    }

    /**
     * * 删除员工工资
     */
    @PostMapping("/deleteWageBpPersonSalary")
    public void deleteWageBpPersonSalary(@RequestParam("tenantId") String tenantId, @RequestBody List<String> idList) {
        wageService.deleteWageBpPersonSalary(tenantId, idList);
    }


    /**
     * * 上传报工
     */
    @PostMapping("/pushWageDailyOutputPush")
    public void pushWageDailyOutputPush(@RequestBody List<YieldApproveViewDto> dataList) {
        wageService.pushWageDailyOutput(dataList);
    }


}
