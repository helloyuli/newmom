package com.cnatii.mom.product.remote;

import com.cnatii.mom.product.service.ReportGroupPrintService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Coke
 */

@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/reportGroupPrint")
public class ReportGroupPrintRemote {

    private final ReportGroupPrintService reportGroupPrintService;

    /**
     * 统计报工记录数据
     *
     * @param date
     * @return
     */
    @GetMapping(value = "/group")
    public Boolean recordGroup(@RequestParam("date") String date) {
        boolean flag = reportGroupPrintService.recordGroup(date);
        flag = reportGroupPrintService.recordGroupInner(date);
        return flag;
    }

}
