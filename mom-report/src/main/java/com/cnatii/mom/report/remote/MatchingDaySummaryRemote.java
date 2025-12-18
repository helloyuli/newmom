package com.cnatii.mom.report.remote;


import com.cnatii.mom.common.report.dto.add.MatchingDaySummaryAddDto;
import com.cnatii.mom.report.biz.MatchingDaySummaryBiz;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/remote/report_matching_day_summary")
public class MatchingDaySummaryRemote {


    @Resource
    private MatchingDaySummaryBiz matchingDaySummaryBiz;


    /**
     * 新增配套日产量报表
     * @param addDto
     * @return
     */
    @PostMapping({"/add"})
    public Boolean add(@RequestBody MatchingDaySummaryAddDto addDto) {
        return matchingDaySummaryBiz.add(addDto);
    }

}
